package com.example.collegesecondhand_springboot.service;

import com.example.collegesecondhand_springboot.entity.GoodsCategory;
import com.example.collegesecondhand_springboot.mapper.CategoryMapper;
import com.example.collegesecondhand_springboot.service.impl.CategoryServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * CategoryServiceImpl 单元测试
 */
@ExtendWith(MockitoExtension.class)
class CategoryServiceImplTest {

    @Mock
    private CategoryMapper categoryMapper;

    @InjectMocks
    private CategoryServiceImpl categoryService;

    private GoodsCategory electronics;
    private GoodsCategory books;
    private GoodsCategory dailySupplies;
    private List<GoodsCategory> mockCategories;

    @BeforeEach
    void setUp() {
        // 准备测试数据 - 根据实体类结构
        electronics = new GoodsCategory();
        electronics.setCategoryId(1);
        electronics.setCategoryName("电子产品");

        books = new GoodsCategory();
        books.setCategoryId(2);
        books.setCategoryName("书籍教材");

        dailySupplies = new GoodsCategory();
        dailySupplies.setCategoryId(3);
        dailySupplies.setCategoryName("生活用品");

        mockCategories = Arrays.asList(electronics, books, dailySupplies);
    }

    @Test
    @DisplayName("测试 findAllCategory - 正常情况，返回所有分类")
    void findAllCategory_ShouldReturnAllCategories_WhenCategoriesExist() {
        // 准备：模拟Mapper返回数据
        when(categoryMapper.findAll()).thenReturn(mockCategories);

        // 执行
        List<GoodsCategory> result = categoryService.findAllCategory();

        // 验证
        assertNotNull(result, "返回结果不应为null");
        assertEquals(3, result.size(), "应返回3个分类");

        // 验证第一个分类
        GoodsCategory firstCategory = result.get(0);
        assertEquals(Integer.valueOf(1), firstCategory.getCategoryId());
        assertEquals("电子产品", firstCategory.getCategoryName());

        // 验证第二个分类
        GoodsCategory secondCategory = result.get(1);
        assertEquals(Integer.valueOf(2), secondCategory.getCategoryId());
        assertEquals("书籍教材", secondCategory.getCategoryName());

        // 验证第三个分类
        GoodsCategory thirdCategory = result.get(2);
        assertEquals(Integer.valueOf(3), thirdCategory.getCategoryId());
        assertEquals("生活用品", thirdCategory.getCategoryName());

        // 验证方法调用
        verify(categoryMapper, times(1)).findAll();
        verifyNoMoreInteractions(categoryMapper);
    }

    @Test
    @DisplayName("测试 findAllCategory - 空列表情况")
    void findAllCategory_ShouldReturnEmptyList_WhenNoCategoriesExist() {
        // 准备：模拟返回空列表
        when(categoryMapper.findAll()).thenReturn(Collections.emptyList());

        // 执行
        List<GoodsCategory> result = categoryService.findAllCategory();

        // 验证
        assertNotNull(result, "返回结果不应为null");
        assertTrue(result.isEmpty(), "应返回空列表");
        assertEquals(0, result.size(), "列表大小应为0");

        verify(categoryMapper, times(1)).findAll();
    }

    @Test
    @DisplayName("测试 findAllCategory - 单个分类")
    void findAllCategory_ShouldReturnSingleCategory_WhenOnlyOneExists() {
        // 准备：模拟返回单个分类
        GoodsCategory singleCategory = new GoodsCategory();
        singleCategory.setCategoryId(99);
        singleCategory.setCategoryName("测试分类");

        when(categoryMapper.findAll()).thenReturn(Collections.singletonList(singleCategory));

        // 执行
        List<GoodsCategory> result = categoryService.findAllCategory();

        // 验证
        assertNotNull(result);
        assertEquals(1, result.size());

        GoodsCategory actual = result.get(0);
        assertEquals(Integer.valueOf(99), actual.getCategoryId());
        assertEquals("测试分类", actual.getCategoryName());

        verify(categoryMapper, times(1)).findAll();
    }

    @Test
    @DisplayName("测试 findAllCategory - 分类顺序验证")
    void findAllCategory_ShouldReturnCategoriesInMapperOrder() {
        // 准备
        when(categoryMapper.findAll()).thenReturn(mockCategories);

        // 执行
        List<GoodsCategory> result = categoryService.findAllCategory();

        // 验证顺序
        assertEquals(Integer.valueOf(1), result.get(0).getCategoryId());
        assertEquals(Integer.valueOf(2), result.get(1).getCategoryId());
        assertEquals(Integer.valueOf(3), result.get(2).getCategoryId());
    }

    @Test
    @DisplayName("测试 findAllCategory - 包含null元素的列表")
    void findAllCategory_ShouldHandleNullInList() {
        // 准备：列表包含null元素
        List<GoodsCategory> listWithNull = Arrays.asList(electronics, null, dailySupplies);
        when(categoryMapper.findAll()).thenReturn(listWithNull);

        // 执行
        List<GoodsCategory> result = categoryService.findAllCategory();

        // 验证
        assertNotNull(result);
        assertEquals(3, result.size());
        assertNotNull(result.get(0));
        assertNull(result.get(1)); // 第二个元素为null
        assertNotNull(result.get(2));

        // 验证非null元素的属性
        assertEquals(Integer.valueOf(1), result.get(0).getCategoryId());
        assertEquals(Integer.valueOf(3), result.get(2).getCategoryId());
    }

    @Test
    @DisplayName("测试 findAllCategory - 验证Mapper调用次数")
    void findAllCategory_ShouldCallMapperExactlyOnce() {
        // 准备
        when(categoryMapper.findAll()).thenReturn(mockCategories);

        // 执行
        categoryService.findAllCategory();

        // 验证方法被调用一次
        verify(categoryMapper, times(1)).findAll();

        // 清理验证
        reset(categoryMapper);

        // 再次验证
        verifyNoInteractions(categoryMapper);
    }

    @Test
    @DisplayName("测试 findAllCategory - 异常情况模拟")
    void findAllCategory_ShouldThrowException_WhenMapperFails() {
        // 准备：模拟Mapper抛出异常
        String errorMessage = "数据库连接失败";
        when(categoryMapper.findAll()).thenThrow(new RuntimeException(errorMessage));

        // 执行和验证
        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> categoryService.findAllCategory()
        );

        assertEquals(errorMessage, exception.getMessage());
        verify(categoryMapper, times(1)).findAll();
    }

    @Test
    @DisplayName("测试 findAllCategory - 边界情况：大量数据")
    void findAllCategory_ShouldHandleLargeData() {
        // 准备：创建大量数据
        GoodsCategory category = new GoodsCategory();
        category.setCategoryId(999);
        category.setCategoryName("重复分类");

        List<GoodsCategory> largeList = Collections.nCopies(1000, category);
        when(categoryMapper.findAll()).thenReturn(largeList);

        // 执行
        List<GoodsCategory> result = categoryService.findAllCategory();

        // 验证
        assertEquals(1000, result.size());

        GoodsCategory firstItem = result.get(0);
        assertEquals(Integer.valueOf(999), firstItem.getCategoryId());
        assertEquals("重复分类", firstItem.getCategoryName());

        // 验证所有元素相同
        for (GoodsCategory item : result) {
            assertEquals(Integer.valueOf(999), item.getCategoryId());
            assertEquals("重复分类", item.getCategoryName());
        }
    }

    @Test
    @DisplayName("测试 Service 初始化和依赖注入")
    void testServiceInitialization() {
        assertNotNull(categoryService, "Service 应该被正确初始化");
        assertNotNull(categoryMapper, "Mapper 应该被正确注入");
    }

    @Test
    @DisplayName("测试 GoodsCategory 对象创建和属性设置")
    void testGoodsCategoryObjectCreation() {
        // 测试实体类的getter和setter
        GoodsCategory category = new GoodsCategory();

        // 设置值
        Integer expectedId = 123;
        String expectedName = "测试名称";

        category.setCategoryId(expectedId);
        category.setCategoryName(expectedName);

        // 验证getter返回值
        assertEquals(expectedId, category.getCategoryId());
        assertEquals(expectedName, category.getCategoryName());

        // 验证toString方法（如果有@Data注解）
        String toStringResult = category.toString();
        assertTrue(toStringResult.contains("123"));
        assertTrue(toStringResult.contains("测试名称"));
    }

    @Test
    @DisplayName("测试 findAllCategory - 分类名称特殊字符")
    void findAllCategory_ShouldHandleSpecialCharactersInCategoryName() {
        // 准备：包含特殊字符的分类
        GoodsCategory specialCategory = new GoodsCategory();
        specialCategory.setCategoryId(999);
        specialCategory.setCategoryName("特殊@分类#测试&商品*");

        when(categoryMapper.findAll()).thenReturn(Collections.singletonList(specialCategory));

        // 执行
        List<GoodsCategory> result = categoryService.findAllCategory();

        // 验证
        assertEquals(1, result.size());
        assertEquals("特殊@分类#测试&商品*", result.get(0).getCategoryName());
    }

    @Test
    @DisplayName("测试 findAllCategory - 长分类名称")
    void findAllCategory_ShouldHandleLongCategoryName() {
        // 准备：长分类名称
        String longName = "这是一个非常长的分类名称，用来测试边界情况和字符串处理能力，看看系统是否能正确处理超长的分类名称字符串";

        GoodsCategory longNameCategory = new GoodsCategory();
        longNameCategory.setCategoryId(100);
        longNameCategory.setCategoryName(longName);

        when(categoryMapper.findAll()).thenReturn(Collections.singletonList(longNameCategory));

        // 执行
        List<GoodsCategory> result = categoryService.findAllCategory();

        // 验证
        assertEquals(longName, result.get(0).getCategoryName());
    }

    @Test
    @DisplayName("测试 findAllCategory - 多次调用")
    void findAllCategory_ShouldWorkCorrectly_WhenCalledMultipleTimes() {
        // 准备
        when(categoryMapper.findAll()).thenReturn(mockCategories);

        // 第一次调用
        List<GoodsCategory> result1 = categoryService.findAllCategory();
        assertEquals(3, result1.size());

        // 第二次调用
        List<GoodsCategory> result2 = categoryService.findAllCategory();
        assertEquals(3, result2.size());

        // 验证被调用2次
        verify(categoryMapper, times(2)).findAll();
    }
}