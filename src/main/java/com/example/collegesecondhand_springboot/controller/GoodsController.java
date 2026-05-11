package com.example.collegesecondhand_springboot.controller;

import com.example.collegesecondhand_springboot.common.Constants;
import com.example.collegesecondhand_springboot.common.Result;
import com.example.collegesecondhand_springboot.entity.Goods;
import com.example.collegesecondhand_springboot.exception.ServiceException;
import com.example.collegesecondhand_springboot.service.GoodsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/goods")
public class GoodsController extends BaseController<Goods>{
    @Autowired
    private GoodsService goodsService;

    //查询
    @GetMapping("/getGoods")
    public List<Goods> getGoods() {
        return goodsService.findAll();
    }

    //根据sid查询数据
    @GetMapping("/getSidGoods")
    public Map<String, Object> getSidGoods(@RequestParam("Sid") String Sid,@RequestParam("Gstatus") String Gstatus,@RequestParam("Gname") String Gname) {

        List<Goods> data = goodsService.getSidGoods(Sid,Gstatus,Gname);
        Integer total = goodsService.getSidTotal(Sid,Gstatus,Gname);
        Map<String, Object> res = new HashMap<>();
        res.put("data", data);
        res.put("total", total);
        return res;
    }

    //根据id查询数据
    @GetMapping("/getOneGoods")
    public Goods findOne(@RequestParam("Gid") Integer Gid){
        return goodsService.findOne(Gid);
    }

    //增加
    @PostMapping("/insertGoods")
    public Result addGoods(@RequestBody Goods goods) {
        return executeApi(()-> {
            if (goodsService.insertGoods(goods)) {
                return goods;
            } else {
                throw new ServiceException(Constants.CODE_600, "后台异常");//自定义异常
            }
        },"添加成功");
    }

    //修改商品状态
    @PutMapping("/updateGoodsGstatus")
    public Result updateGoodsGstatus(@RequestParam("Gid") String Gid,@RequestParam("Gstatus") String Gstatus){
        if(goodsService.updateGoodsGstatus(Gid,Gstatus))
        {
            return Result.success("交易成功");
        }
        else
        {
            throw new ServiceException(Constants.CODE_600, "后台异常");//自定义异常
        }
    }


    //管理员修改
    @PutMapping("/updateGoods")
    public Result updateGoods(@RequestBody Goods goods){
        if("0".equals(goods.getGaudit()))
        {
            goods.setGstatus("0");
        }
        else if("1".equals(goods.getGaudit()))
        {
            goods.setGstatus("1");
        }
        if(goodsService.updateGoods(goods))
        {
            return Result.success("修改成功");
        }
        else
        {
            throw new ServiceException(Constants.CODE_600, "后台异常");//自定义异常
        }
    }
    //学生用户修改
    @PutMapping("/updateStudentGoods")
    public Result updateStudentGoods(@RequestBody Goods goods){
        if(goodsService.updateStudentGoods(goods))
        {
            return Result.success("修改成功");
        }
        else
        {
            throw new ServiceException(Constants.CODE_600, "后台异常");//自定义异常
        }
    }

    //删除
    @DeleteMapping("/deleteGoods/{Gid}")
    public Result deleteGoods(@PathVariable("Gid") Long Gid){
        Integer status = goodsService.deleteGoods(Gid);
        if(status==1){
            return Result.success("删除成功");
        }else {
            return Result.error();
        }
    }
    //批量删除
    @PostMapping("/deleteGoods/batch")
    public Integer deleteGoodsBatch(@RequestBody List<Integer> Gids){
        return goodsService.deleteGoodsBatch(Gids);
    }

    //学生分页查询
    // 接口路径：/user/page?pageNum=1&pageSize=10
    // @RequestParam接受
    // limit第一个参数 = (pageNum - 1) * pageSize
    // pageSize
    @GetMapping("/getGoodsPage")
    public Map<String, Object> getGoodsPage(@RequestParam Integer pageNum,
                                           @RequestParam Integer pageSize,
                                           @RequestParam String Gname) {
        pageNum = (pageNum - 1) * pageSize;
        List<Goods> data = goodsService.getGoodsPage(pageNum, pageSize, Gname);
        Integer total = goodsService.getTotal(Gname);
        Map<String, Object> res = new HashMap<>();
        res.put("data", data);
        res.put("total", total);
        return res;
    }

    //管理员分页查询
    // 接口路径：/user/page?pageNum=1&pageSize=10
    // @RequestParam接受
    // limit第一个参数 = (pageNum - 1) * pageSize
    // pageSize
    @GetMapping("/getAdminGoodsPage")
    public Map<String, Object> getAdminGoodsPage(@RequestParam Integer pageNum,
                                            @RequestParam Integer pageSize,
                                            @RequestParam String Gname) {
        pageNum = (pageNum - 1) * pageSize;
        List<Goods> data = goodsService.getAdminGoodsPage(pageNum, pageSize, Gname);
        Integer total = goodsService.getAdminTotal(Gname);
        Map<String, Object> res = new HashMap<>();
        res.put("data", data);
        res.put("total", total);
        return res;
    }

    //查询总商品数
    @GetMapping("/getGoodsAllTotal")
    public int getAllTotal(){
        return goodsService.getAllTotal();
    }

    //查询某个分类的所有商品
    @GetMapping("/getGoodsByCategory")
    public Result getGoodsByCategory(@RequestParam Integer categoryId) {
        List<Goods> goodsList = goodsService.findByCategoryId(categoryId);
        return Result.success(goodsList);
    }


    @Override
    protected Result postProcess(Goods  result, String successMsg) {
        log.info("商品操作成功: {}", result);
        String resultString = (result != null) ? result.toString() : null;
        return Result.success(successMsg, resultString);
    }
}
