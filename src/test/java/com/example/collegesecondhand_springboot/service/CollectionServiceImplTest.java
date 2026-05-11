package com.example.collegesecondhand_springboot.service;

import com.example.collegesecondhand_springboot.mapper.CollectionMapper;
import com.example.collegesecondhand_springboot.service.impl.CollectionServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CollectionServiceImplTest {

    @Mock
    private CollectionMapper collectionMapper;

    @InjectMocks
    private CollectionServiceImpl collectionService;

    private com.example.collegesecondhand_springboot.entity.Collection testCollection;
    private String testSid;
    private String testGid;
    private String testGname;

    @BeforeEach
    void setUp() {
        testSid = "123";
        testGid = "456";
        testGname = "测试商品";

        testCollection = new com.example.collegesecondhand_springboot.entity.Collection();
        testCollection.setSid(123);
        testCollection.setGid(456);
        testCollection.setGname("测试商品");
        testCollection.setGbuyprice("100");
        testCollection.setGsellprice("80");
        testCollection.setGphoto("photo.jpg");
        testCollection.setGdescribe("商品描述");
        testCollection.setGaudit("1");
        testCollection.setGstatus("0");
        testCollection.setSELLusername("卖家用户名");
    }

    @Test
    void findCollection_ShouldReturnList_WhenRecordsExist() {
        // Arrange
        List<com.example.collegesecondhand_springboot.entity.Collection> expectedList = Arrays.asList(testCollection);
        when(collectionMapper.findCollection(eq(testSid), eq(testGname)))
                .thenReturn(expectedList);

        // Act
        List<com.example.collegesecondhand_springboot.entity.Collection> result = collectionService.findCollection(testSid, testGname);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(testCollection, result.get(0));
        verify(collectionMapper, times(1)).findCollection(testSid, testGname);
    }

    @Test
    void findCollection_ShouldReturnEmptyList_WhenNoRecords() {
        // Arrange
        when(collectionMapper.findCollection(eq(testSid), eq(testGname)))
                .thenReturn(Collections.emptyList());

        // Act
        List<com.example.collegesecondhand_springboot.entity.Collection> result = collectionService.findCollection(testSid, testGname);

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(collectionMapper, times(1)).findCollection(testSid, testGname);
    }

    @Test
    void getSidTotal_ShouldReturnCount_WhenCalled() {
        // Arrange
        int expectedCount = 5;
        when(collectionMapper.getSidTotal(eq(testSid), eq(testGname)))
                .thenReturn(expectedCount);

        // Act
        int result = collectionService.getSidTotal(testSid, testGname);

        // Assert
        assertEquals(expectedCount, result);
        verify(collectionMapper, times(1)).getSidTotal(testSid, testGname);
    }

    @Test
    void getSidTotal_ShouldReturnZero_WhenNoRecords() {
        // Arrange
        when(collectionMapper.getSidTotal(eq(testSid), eq(testGname)))
                .thenReturn(0);

        // Act
        int result = collectionService.getSidTotal(testSid, testGname);

        // Assert
        assertEquals(0, result);
        verify(collectionMapper, times(1)).getSidTotal(testSid, testGname);
    }

    @Test
    void findMyCollection_ShouldReturnTrue_WhenCollectionExists() {
        // 根据你的实现，findMyCollection 返回 Boolean
        // 修正：这里应该是返回 true
        when(collectionMapper.findMyCollection(eq(testSid), eq(testGid)))
                .thenReturn(true);

        // Act
        Boolean result = collectionService.findMyCollection(testSid, testGid);

        // Assert
        assertTrue(result);
        verify(collectionMapper, times(1)).findMyCollection(testSid, testGid);
    }

    @Test
    void findMyCollection_ShouldReturnFalse_WhenCollectionDoesNotExist() {
        // 修正：这里应该返回 false
        when(collectionMapper.findMyCollection(eq(testSid), eq(testGid)))
                .thenReturn(null);

        // Act
        Boolean result = collectionService.findMyCollection(testSid, testGid);

        // Assert
        assertFalse(result);
        verify(collectionMapper, times(1)).findMyCollection(testSid, testGid);
    }

    @Test
    void insertCollection_ShouldReturnTrue_WhenInsertSucceeds() {
        // Arrange
        when(collectionMapper.insertCollection(eq(testSid), eq(testGid)))
                .thenReturn(true);

        // Act
        Boolean result = collectionService.insertCollection(testSid, testGid);

        // Assert
        assertTrue(result);
        verify(collectionMapper, times(1)).insertCollection(testSid, testGid);
    }

    @Test
    void insertCollection_ShouldReturnFalse_WhenMapperThrowsException() {
        // Arrange
        when(collectionMapper.insertCollection(eq(testSid), eq(testGid)))
                .thenThrow(new RuntimeException("数据库错误"));

        // Act
        Boolean result = collectionService.insertCollection(testSid, testGid);

        // Assert
        assertFalse(result);
        verify(collectionMapper, times(1)).insertCollection(testSid, testGid);
    }

    @Test
    void insertCollection_ShouldReturnFalse_WhenMapperReturnsFalse() {
        // Arrange
        when(collectionMapper.insertCollection(eq(testSid), eq(testGid)))
                .thenReturn(false);

        // Act
        Boolean result = collectionService.insertCollection(testSid, testGid);

        // Assert
        assertFalse(result);
        verify(collectionMapper, times(1)).insertCollection(testSid, testGid);
    }

    @Test
    void deleteCollection_ShouldReturnDeletedCount_WhenCalled() {
        // Arrange
        long sid = 123L;
        long gid = 456L;
        int expectedCount = 1;
        when(collectionMapper.deleteCollection(eq(sid), eq(gid)))
                .thenReturn(expectedCount);

        // Act
        Integer result = collectionService.deleteCollection(sid, gid);

        // Assert
        assertEquals(expectedCount, result);
        verify(collectionMapper, times(1)).deleteCollection(sid, gid);
    }

    @Test
    void deleteCollection_ShouldReturnZero_WhenNoRecordDeleted() {
        // Arrange
        long sid = 123L;
        long gid = 456L;
        when(collectionMapper.deleteCollection(eq(sid), eq(gid)))
                .thenReturn(0);

        // Act
        Integer result = collectionService.deleteCollection(sid, gid);

        // Assert
        assertEquals(0, result);
        verify(collectionMapper, times(1)).deleteCollection(sid, gid);
    }

    @Test
    void findCollection_ShouldHandleNullParameters() {
        // Arrange
        List<com.example.collegesecondhand_springboot.entity.Collection> expectedList = Arrays.asList(testCollection);
        when(collectionMapper.findCollection(isNull(), isNull()))
                .thenReturn(expectedList);

        // Act
        List<com.example.collegesecondhand_springboot.entity.Collection> result = collectionService.findCollection(null, null);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        verify(collectionMapper, times(1)).findCollection(null, null);
    }

    @Test
    void getSidTotal_ShouldHandleEmptyStringParameters() {
        // Arrange
        int expectedCount = 0;
        when(collectionMapper.getSidTotal(eq(""), eq("")))
                .thenReturn(expectedCount);

        // Act
        int result = collectionService.getSidTotal("", "");

        // Assert
        assertEquals(expectedCount, result);
        verify(collectionMapper, times(1)).getSidTotal("", "");
    }

    @Test
    void insertCollection_ShouldReturnFalse_WhenParametersAreNull() {
        // Arrange
        when(collectionMapper.insertCollection(isNull(), isNull()))
                .thenThrow(new RuntimeException("参数为空"));

        // Act
        Boolean result = collectionService.insertCollection(null, null);

        // Assert
        assertFalse(result);
        verify(collectionMapper, times(1)).insertCollection(null, null);
    }
}