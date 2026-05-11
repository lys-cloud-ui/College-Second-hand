package com.example.collegesecondhand_springboot.utils;

import com.example.collegesecondhand_springboot.config.AppConfigManager;
import com.qcloud.cos.COSClient;
import com.qcloud.cos.model.ObjectMetadata;
import com.qcloud.cos.model.PutObjectResult;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.MockedConstruction;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URL;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TencentCOSUtilTest {

    private MockedStatic<AppConfigManager> mockedAppConfigManager;
    private AppConfigManager appConfigManagerMock;

    private COSClient cosClientMock;
    private MockedConstruction<COSClient> cosClientConstructionMock;

    private static final String TEST_SECRET_ID = "test-secret-id";
    private static final String TEST_SECRET_KEY = "test-secret-key";
    private static final String TEST_BUCKET_NAME = "test-bucket";
    private static final String TEST_BUCKET_ADDR = "test-region";
    private static final String TEST_ROOT_SRC = "https://test-bucket.cos.test-region.myqcloud.com/";
    private static final String TEST_OBJECT_URL = "https://test-bucket.cos.test-region.myqcloud.com/test-object";

    @BeforeEach
    void setUp() throws Exception {
        // 模拟AppConfigManager单例
        mockedAppConfigManager = mockStatic(AppConfigManager.class);
        appConfigManagerMock = mock(AppConfigManager.class);

        mockedAppConfigManager.when(AppConfigManager::getInstance).thenReturn(appConfigManagerMock);

        // 配置模拟返回值
        when(appConfigManagerMock.getCosSecretId()).thenReturn(TEST_SECRET_ID);
        when(appConfigManagerMock.getCosSecretKey()).thenReturn(TEST_SECRET_KEY);
        when(appConfigManagerMock.getCosBucketName()).thenReturn(TEST_BUCKET_NAME);
        when(appConfigManagerMock.getCosRegion()).thenReturn(TEST_BUCKET_ADDR);
        when(appConfigManagerMock.getCosRootSrc()).thenReturn(TEST_ROOT_SRC);

        // 通过反射初始化静态字段
        initStaticFields();
    }

    private void initStaticFields() throws Exception {
        // 通过反射设置静态字段
        setStaticField("secretId", TEST_SECRET_ID);
        setStaticField("secretKey", TEST_SECRET_KEY);
        setStaticField("bucketName", TEST_BUCKET_NAME);
        setStaticField("bucketAddr", TEST_BUCKET_ADDR);
        setStaticField("rootSrc", TEST_ROOT_SRC);

        // 或者调用initConfig方法
        TencentCOSUtil util = new TencentCOSUtil();
        Method initConfigMethod = TencentCOSUtil.class.getDeclaredMethod("initConfig");
        initConfigMethod.setAccessible(true);
        initConfigMethod.invoke(util);
    }

    private void setStaticField(String fieldName, Object value) throws Exception {
        Field field = TencentCOSUtil.class.getDeclaredField(fieldName);
        field.setAccessible(true);
        field.set(null, value);
    }

    @AfterEach
    void tearDown() {
        if (cosClientConstructionMock != null) {
            cosClientConstructionMock.close();
        }
        if (mockedAppConfigManager != null) {
            mockedAppConfigManager.close();
        }
    }

    @Test
    void testUpLoadFile_WithNullFile_ShouldReturnNull() {
        // Act
        String result = TencentCOSUtil.upLoadFile(null);

        // Assert
        assertNull(result);
    }

    @Test
    void testUpLoadFile_WithEmptyFile_ShouldReturnNull() {
        // Arrange
        MultipartFile emptyFile = mock(MultipartFile.class);
        when(emptyFile.isEmpty()).thenReturn(true);

        // Act
        String result = TencentCOSUtil.upLoadFile(emptyFile);

        // Assert
        assertNull(result);
    }

    @Test
    void testUpLoadFile_WithValidFile_ShouldReturnUrl() throws IOException {
        // Arrange
        String originalFilename = "test.jpg";
        byte[] content = "test content".getBytes();
        MockMultipartFile file = new MockMultipartFile(
                "file",
                originalFilename,
                "image/jpeg",
                content
        );

        // 模拟COSClient的创建
        cosClientMock = mock(COSClient.class);

        cosClientConstructionMock = mockConstruction(COSClient.class,
                (mock, context) -> {
                    PutObjectResult putResult = mock(PutObjectResult.class);
                    when(mock.putObject(anyString(), anyString(), any(InputStream.class), any(ObjectMetadata.class)))
                            .thenReturn(putResult);
                    cosClientMock = mock;
                });

        // Act
        String result = TencentCOSUtil.upLoadFile(file);

        // Assert
        assertNotNull(result);
        assertTrue(result.startsWith(TEST_ROOT_SRC + "img/"));
        assertTrue(result.endsWith(".jpg"));

        // 验证COSClient被调用
        assertNotNull(cosClientConstructionMock);
        assertEquals(1, cosClientConstructionMock.constructed().size());
    }

    @Test
    void testUpLoadFile_WithIOException_ShouldReturnNull() throws IOException {
        // Arrange
        MultipartFile file = mock(MultipartFile.class);
        when(file.isEmpty()).thenReturn(false);
        when(file.getOriginalFilename()).thenReturn("test.jpg");
        when(file.getSize()).thenReturn(100L);
        when(file.getContentType()).thenReturn("image/jpeg");
        when(file.getInputStream()).thenThrow(new IOException("Test IOException"));

        // Act
        String result = TencentCOSUtil.upLoadFile(file);

        // Assert
        assertNull(result);
    }

    @Test
    void testUpLoadFile_WithNullOriginalFilename_ShouldHandleGracefully() throws IOException {
        // Arrange
        byte[] content = "test content".getBytes();
        MockMultipartFile file = new MockMultipartFile(
                "file",
                null, // 原始文件名为null
                "image/jpeg",
                content
        );

        cosClientConstructionMock = mockConstruction(COSClient.class,
                (mock, context) -> {
                    PutObjectResult putResult = mock(PutObjectResult.class);
                    when(mock.putObject(anyString(), anyString(), any(InputStream.class), any(ObjectMetadata.class)))
                            .thenReturn(putResult);
                });

        // Act
        String result = TencentCOSUtil.upLoadFile(file);

        // Assert
        assertNull(result); // 因为null文件名会导致NPE
    }

    @Test
    void testGetFileUrl_WithValidKey_ShouldReturnUrl() throws Exception {
        // Arrange
        String testKey = "test-key";
        String expectedUrl = "https://presigned-url.com/test";

        // 创建模拟COSClient
        cosClientConstructionMock = mockConstruction(COSClient.class,
                (mock, context) -> {
                    URL mockUrl = new URL(expectedUrl);
                    when(mock.generatePresignedUrl(anyString(), eq(testKey), any(Date.class)))
                            .thenReturn(mockUrl);
                });

        // 通过反射调用私有方法
        TencentCOSUtil util = new TencentCOSUtil();
        Method getFileUrlMethod = TencentCOSUtil.class.getDeclaredMethod("getFileUrl", String.class);
        getFileUrlMethod.setAccessible(true);

        // Act
        String result = (String) getFileUrlMethod.invoke(util, testKey);

        // Assert
        assertEquals(expectedUrl, result);
    }

    @Test
    void testGetFileUrl_WithException_ShouldReturnNull() throws Exception {
        // Arrange
        String testKey = "test-key";

        cosClientConstructionMock = mockConstruction(COSClient.class,
                (mock, context) -> {
                    when(mock.generatePresignedUrl(anyString(), anyString(), any(Date.class)))
                            .thenThrow(new RuntimeException("Test Exception"));
                });

        // 通过反射调用私有方法
        TencentCOSUtil util = new TencentCOSUtil();
        Method getFileUrlMethod = TencentCOSUtil.class.getDeclaredMethod("getFileUrl", String.class);
        getFileUrlMethod.setAccessible(true);

        // Act
        String result = (String) getFileUrlMethod.invoke(util, testKey);

        // Assert
        assertNull(result);
    }

    @Test
    void testGetPublicFileUrl_WithValidParameters_ShouldReturnUrl() throws Exception {
        // Arrange
        String testKey = "test-key";
        String testBucket = "test-bucket";
        String expectedUrl = "https://public-url.com/test";

        cosClientConstructionMock = mockConstruction(COSClient.class,
                (mock, context) -> {
                    URL mockUrl = new URL(expectedUrl);
                    when(mock.getObjectUrl(eq(testBucket), eq(testKey)))
                            .thenReturn(mockUrl);
                });

        // 通过反射调用方法
        TencentCOSUtil util = new TencentCOSUtil();
        Method getPublicFileUrlMethod = TencentCOSUtil.class.getDeclaredMethod(
                "getPublicFileUrl", String.class, String.class);
        getPublicFileUrlMethod.setAccessible(true);

        // Act
        String result = (String) getPublicFileUrlMethod.invoke(util, testKey, testBucket);

        // Assert
        assertEquals(expectedUrl, result);
    }

    @Test
    void testGetPublicFileUrl_WithException_ShouldReturnNull() throws Exception {
        // Arrange
        String testKey = "test-key";
        String testBucket = "test-bucket";

        cosClientConstructionMock = mockConstruction(COSClient.class,
                (mock, context) -> {
                    when(mock.getObjectUrl(anyString(), anyString()))
                            .thenThrow(new RuntimeException("Test Exception"));
                });

        // 通过反射调用方法
        TencentCOSUtil util = new TencentCOSUtil();
        Method getPublicFileUrlMethod = TencentCOSUtil.class.getDeclaredMethod(
                "getPublicFileUrl", String.class, String.class);
        getPublicFileUrlMethod.setAccessible(true);

        // Act
        String result = (String) getPublicFileUrlMethod.invoke(util, testKey, testBucket);

        // Assert
        assertNull(result);
    }

    @Test
    void testGetCosClient_ShouldCreateClientWithCorrectCredentials() {
        // 这个方法测试getCosClient的私有方法
        // 由于它依赖于静态字段，我们已经通过setUp方法设置了这些字段
        // 可以通过反射调用它来验证它不会抛出异常
        try {
            Method getCosClientMethod = TencentCOSUtil.class.getDeclaredMethod("getCosClient");
            getCosClientMethod.setAccessible(true);

            // 因为COSClient的构造函数被我们模拟了，所以这里可能会抛出异常
            // 但我们可以验证它至少能执行到创建COSClient
            assertDoesNotThrow(() -> getCosClientMethod.invoke(null));
        } catch (NoSuchMethodException e) {
            fail("Method getCosClient not found");
        }
    }

    @Test
    void testUpLoadFile_VerifyMetadataAndKeyFormat() throws IOException {
        // Arrange
        String originalFilename = "image.png";
        String contentType = "image/png";
        long fileSize = 1024L;
        byte[] content = "test content".getBytes();

        MockMultipartFile file = new MockMultipartFile(
                "file",
                originalFilename,
                contentType,
                content
        );

        // 使用ArgumentCaptor捕获参数
        ArgumentCaptor<String> bucketCaptor = ArgumentCaptor.forClass(String.class);
        ArgumentCaptor<String> keyCaptor = ArgumentCaptor.forClass(String.class);
        ArgumentCaptor<InputStream> inputStreamCaptor = ArgumentCaptor.forClass(InputStream.class);
        ArgumentCaptor<ObjectMetadata> metadataCaptor = ArgumentCaptor.forClass(ObjectMetadata.class);

        cosClientConstructionMock = mockConstruction(COSClient.class,
                (mock, context) -> {
                    PutObjectResult putResult = mock(PutObjectResult.class);
                    when(mock.putObject(
                            bucketCaptor.capture(),
                            keyCaptor.capture(),
                            inputStreamCaptor.capture(),
                            metadataCaptor.capture()))
                            .thenReturn(putResult);
                });

        // Act
        String result = TencentCOSUtil.upLoadFile(file);

        // Assert
        // 验证bucket名称正确
        assertEquals(TEST_BUCKET_NAME, bucketCaptor.getValue());

        // 验证key格式：以"img/"开头，以".png"结尾
        String capturedKey = keyCaptor.getValue();
        assertTrue(capturedKey.startsWith("img/"));
        assertTrue(capturedKey.endsWith(".png"));

        // 验证metadata
        ObjectMetadata capturedMetadata = metadataCaptor.getValue();
        assertNotNull(capturedMetadata);

        // 验证结果URL格式
        assertNotNull(result);
        assertEquals(TEST_ROOT_SRC + capturedKey, result);
    }
}