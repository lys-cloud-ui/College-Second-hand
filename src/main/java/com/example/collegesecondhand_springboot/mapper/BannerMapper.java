package com.example.collegesecondhand_springboot.mapper;

import com.example.collegesecondhand_springboot.entity.Banner;
import java.util.List;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

/**
 * @author 李永盛
 * @version v1.0
 * @className BannerMapper
 * @description
 * @date 2025/11/11 10:10
 **/
@Mapper
public interface BannerMapper {

  //sql->查询所有轮播图（学生）
  @Select("SELECT * FROM banner WHERE status = 1 ")
  List<Banner> getAllBanner();
  //sql->查询所有轮播图（管理）
  @Select("SELECT * FROM banner")
  List<Banner> getAllBannerByAdmin();
  //sql->查询所有轮播图数量
  @Select("SELECT count(*) FROM banner WHERE status = 1")
  Integer getAllTotal();
  //sql->增加轮播图
  @Insert("INSERT INTO banner(title,image_url) "
      + "VALUES (#{title},#{imageUrl})")
  boolean insertBanner(Banner banner);
  //sql->删除轮播图
  @Delete("DELETE FROM banner WHERE Bid=#{Bid}")
  Integer deleteBanner(@Param("Bid") Long Bid);

  //sql->修改banner状态(管理员用户修改banner状态)
  @Update("UPDATE banner SET status=#{status} WHERE Bid=#{Bid}")
  Boolean updateBannerStatus(@Param("Bid") String Bid,@Param("status") String status);
}
