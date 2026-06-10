package com.zsp.controller;

import com.zsp.model.entity.MyImage;
import com.zsp.util.MyResponse;
import com.zsp.util.MyResponse2;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/temp")
@Slf4j
@CrossOrigin
public class TempController {


    //  temp/img_list
    @GetMapping("/img_list")
    public MyResponse<List<String>> getImageList(){
        log.warn("========TempController=============getImageList()======");
        MyResponse<List<String>> result = new MyResponse<>();
        List<String> list =new ArrayList<>();
        list.add("aaa1.jpg");
        list.add("bbb1.jpg");
        list.add("ccc1.jpg");
        list.add("ddd1.jpg");
        result.setObj(list);
        return result;
    }

    @GetMapping("/img_list2")
    public MyResponse2<List<MyImage>> getImageList2(){
        log.warn("========TempController=============getImageList2()======");
        MyResponse2<List<MyImage>> result = new MyResponse2<>();
        List<MyImage> list =new ArrayList<>();
        list.add(new MyImage(1,"aaa.jpg","images/aaa.jpg","http://www.baidu.com"));
        list.add(new MyImage(2,"bbb.jpg","images/bbb.jpg","http://www.baidu.com"));
        list.add(new MyImage(3,"ccc.jpg","images/ccc.jpg","http://www.baidu.com"));
        list.add(new MyImage(4,"ddd.jpg","images/ddd.jpg","http://www.baidu.com"));
        result.setData(list);
        return result;
    }
}
