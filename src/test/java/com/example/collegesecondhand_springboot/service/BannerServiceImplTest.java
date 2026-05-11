package com.example.collegesecondhand_springboot.service;

import com.example.collegesecondhand_springboot.entity.Banner;
import com.example.collegesecondhand_springboot.exception.ServiceException;
import com.example.collegesecondhand_springboot.mapper.BannerMapper;
import com.example.collegesecondhand_springboot.service.impl.BannerServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataAccessException;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BannerServiceImplTest {

    @Mock
    private BannerMapper bannerMapper;

    @InjectMocks
    private BannerServiceImpl bannerService;

    private Banner testBanner;
    private List<Banner> bannerList;

    @BeforeEach
    void setUp() {
        // 根据你的Banner实体类创建测试数据
        testBanner = new Banner();
        testBanner.setBid(1);
        testBanner.setTitle("测试横幅标题");
        testBanner.setImageUrl("test.jpg");
        testBanner.setStatus(1);

        Banner banner1 = new Banner();
        banner1.setBid(1);
        banner1.setTitle("横幅1");
        banner1.setImageUrl("banner1.jpg");
        banner1.setStatus(1);

        Banner banner2 = new Banner();
        banner2.setBid(2);
        banner2.setTitle("横幅2");
        banner2.setImageUrl("banner2.jpg");
        banner2.setStatus(0);

        bannerList = Arrays.asList(banner1, banner2);
    }

    @Test
    void getAllBanner_ShouldReturnAllBanners() {
        // 准备
        when(bannerMapper.getAllBanner()).thenReturn(bannerList);

        // 执行
        List<Banner> result = bannerService.getAllBanner();

        // 验证
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("横幅1", result.get(0).getTitle());
        verify(bannerMapper, times(1)).getAllBanner();
    }

    @Test
    void getAllBannerByAdmin_ShouldReturnAllBannersForAdmin() {
        // 准备
        when(bannerMapper.getAllBannerByAdmin()).thenReturn(bannerList);

        // 执行
        List<Banner> result = bannerService.getAllBannerByAdmin();

        // 验证
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(bannerMapper, times(1)).getAllBannerByAdmin();
    }

    @Test
    void getAllTotal_ShouldReturnTotalCount() {
        // 准备
        when(bannerMapper.getAllTotal()).thenReturn(5);

        // 执行
        Integer result = bannerService.getAllTotal();

        // 验证
        assertEquals(5, result);
        verify(bannerMapper, times(1)).getAllTotal();
    }

    @Test
    void insertBanner_ShouldReturnTrue_WhenInsertSuccess() {
        // 准备
        when(bannerMapper.insertBanner(any(Banner.class))).thenReturn(true);

        // 执行
        boolean result = bannerService.insertBanner(testBanner);

        // 验证
        assertTrue(result);
        verify(bannerMapper, times(1)).insertBanner(testBanner);
    }

    @Test
    void insertBanner_ShouldThrowServiceException_WhenDataAccessExceptionOccurs() {
        // 准备
        when(bannerMapper.insertBanner(any(Banner.class)))
                .thenThrow(new DataAccessException("Database error") {});

        // 执行和验证
        ServiceException exception = assertThrows(ServiceException.class, () -> {
            bannerService.insertBanner(testBanner);
        });

        assertEquals("600", exception.getCode());
        assertEquals("创建横幅失败，请稍后重试", exception.getMessage());
        verify(bannerMapper, times(1)).insertBanner(testBanner);
    }

    @Test
    void deleteBanner_ShouldReturnOne_WhenDeleteSuccess() {
        // 准备
        Long bannerId = 1L;
        when(bannerMapper.deleteBanner(bannerId)).thenReturn(1);

        // 执行
        Integer result = bannerService.deleteBanner(bannerId);

        // 验证
        assertEquals(1, result);
        verify(bannerMapper, times(1)).deleteBanner(bannerId);
    }

    @Test
    void deleteBanner_ShouldThrowRuntimeException_WhenExceptionOccurs() {
        // 准备
        Long bannerId = 1L;
        when(bannerMapper.deleteBanner(bannerId))
                .thenThrow(new RuntimeException("Database error"));

        // 执行和验证
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            bannerService.deleteBanner(bannerId);
        });

        assertTrue(exception.getMessage().contains("删除失败"));
        verify(bannerMapper, times(1)).deleteBanner(bannerId);
    }

    @Test
    void updateBannerStatus_ShouldReturnTrue_WhenUpdateSuccess() {
        // 准备
        // 注意：你的接口参数是String类型，但实体类中是Integer
        String bannerId = "1";
        String status = "0";
        when(bannerMapper.updateBannerStatus(bannerId, status)).thenReturn(true);

        // 执行
        boolean result = bannerService.updateBannerStatus(bannerId, status);

        // 验证
        assertTrue(result);
        verify(bannerMapper, times(1)).updateBannerStatus(bannerId, status);
    }

    @Test
    void updateBannerStatus_ShouldThrowServiceException_WhenDataAccessExceptionOccurs() {
        // 准备
        String bannerId = "1";
        String status = "0";
        when(bannerMapper.updateBannerStatus(bannerId, status))
                .thenThrow(new DataAccessException("Database error") {});

        // 执行和验证
        ServiceException exception = assertThrows(ServiceException.class, () -> {
            bannerService.updateBannerStatus(bannerId, status);
        });

        assertEquals("600", exception.getCode());
        assertEquals("创建横幅失败，请稍后重试", exception.getMessage());
        verify(bannerMapper, times(1)).updateBannerStatus(bannerId, status);
    }

    // 边界条件测试
    @Test
    void deleteBanner_WithNullId_ShouldThrowException() {
        // 准备
        when(bannerMapper.deleteBanner(null))
                .thenThrow(new RuntimeException("ID不能为空"));

        // 执行和验证
        assertThrows(RuntimeException.class, () -> {
            bannerService.deleteBanner(null);
        });
    }

    @Test
    void getAllBanner_ShouldReturnEmptyList_WhenNoBannersExist() {
        // 准备
        when(bannerMapper.getAllBanner()).thenReturn(Arrays.asList());

        // 执行
        List<Banner> result = bannerService.getAllBanner();

        // 验证
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(bannerMapper, times(1)).getAllBanner();
    }

    @Test
    void getAllTotal_ShouldReturnZero_WhenNoBanners() {
        // 准备
        when(bannerMapper.getAllTotal()).thenReturn(0);

        // 执行
        Integer result = bannerService.getAllTotal();

        // 验证
        assertEquals(0, result);
        verify(bannerMapper, times(1)).getAllTotal();
    }

    // 测试insertBanner时的空值处理
    @Test
    void insertBanner_ShouldHandleNullValues() {
        // 准备
        Banner nullBanner = null;
        when(bannerMapper.insertBanner(null))
                .thenThrow(new DataAccessException("Banner不能为空") {});

        // 执行和验证
        assertThrows(ServiceException.class, () -> {
            bannerService.insertBanner(nullBanner);
        });
    }
}