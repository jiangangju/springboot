package com.zsp.controller;

import com.wf.captcha.SpecCaptcha;
import com.wf.captcha.utils.CaptchaUtil;
import com.zsp.model.entity.MyImage;
import com.zsp.service.ImageService;
import com.zsp.util.MyResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/comm")
@Slf4j
@CrossOrigin
public class CaptchaController {
    @Autowired
    ImageService imageService;

    @Value("${user.host.url}")
    String url;

    // /comm/captcha
    @GetMapping("/captcha")
    public MyResponse<Map<String,String>> captcha(HttpServletRequest request, HttpServletResponse response) throws Exception {
        log.warn("==========CaptchaController==================captcha==========");
        MyResponse<Map<String,String>> result = new MyResponse<>();
        Map<String,String> map = new HashMap<>();
        //获得验证码
        SpecCaptcha specCaptcha = new SpecCaptcha(130, 48, 1);

        String img = specCaptcha.toBase64();// 图片的64位字符
        String text = specCaptcha.text();//获得验证码的内容

        map.put("text",text);
        map.put("img",img);

        result.setObj(map);
        return result;
    }
    //  /comm/img/list
    @GetMapping("/img/list")
    public MyResponse<List<MyImage>> getImageList() {
        log.warn("==========CaptchaController==================getImageList==========");
        MyResponse<List<MyImage>> result = new MyResponse<>();
        List<MyImage> list = imageService.list();
        //改造
        for (MyImage myImage : list) {
            myImage.setImgPath(url+myImage.getImgPath());
        }
        list.forEach(System.out::println);
        result.setObj(list);
        return result;
    }
}