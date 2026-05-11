package com.example.collegesecondhand_springboot.controller;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;

import com.example.collegesecondhand_springboot.common.Result;

import com.example.collegesecondhand_springboot.utils.TencentCOSUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.net.URLEncoder;


/**
 * 文件上传相关接口
 */
@RestController
@RequestMapping("/file")
public class FileController {

//    @Value("${files.upload.path}")
//    private String fileUploadPath;

    @Autowired
    private TencentCOSUtil tencentCOSUtil;

    private String port="localhost";
    //private String port="可换成你的服务器IP地址";   //服务器接口

    /**
     * 文件上传接口
     * @param file 前端传递过来的文件
     * @description 将原有的本地上传改为了腾讯cos云储存
     * @return
     * @throws IOException
     */
    @PostMapping("/upload")
    public Result upload(@RequestParam("file") MultipartFile file) throws IOException {
//        String originalFilename = file.getOriginalFilename();
//        String type = FileUtil.extName(originalFilename);
//
//        // 定义一个文件唯一的标识码
//        String uuid = IdUtil.fastSimpleUUID();
//        String fileUUID = uuid + StrUtil.DOT + type;
//
//        File uploadFile = new File(fileUploadPath + fileUUID);
//        // 判断配置的文件目录是否存在，若不存在则创建一个新的文件目录
//        File parentFile = uploadFile.getParentFile();
//        if(!parentFile.exists()) {
//            parentFile.mkdirs();
//        }
//        String url;
//        // 上传文件到磁盘
//        file.transferTo(uploadFile);
//        // 数据库若不存在重复文件，则不删除刚才上传的文件
//        url = "http://"+port+":9090/file/download/" + fileUUID;



        String url = tencentCOSUtil.upLoadFile(file);


        return Result.success(url);
    }

    /**
     * 改用cos储存废除该接口
     * 文件下载接口   http://localhost:9090/file/download/{fileUUID}
     * @param fileUUID
     * @param response
     * @throws IOException
     */
    /*@GetMapping("/download/{fileUUID}")
    public void download(@PathVariable String fileUUID, HttpServletResponse response) throws IOException {
        // 根据文件的唯一标识码获取文件
        File uploadFile = new File(fileUploadPath + fileUUID);
        // 设置输出流的格式
        ServletOutputStream os = response.getOutputStream();
        response.addHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(fileUUID, "UTF-8"));
        response.setContentType("application/octet-stream");

        // 读取文件的字节流
        os.write(FileUtil.readBytes(uploadFile));
        os.flush();
        os.close();
    }*/
}
