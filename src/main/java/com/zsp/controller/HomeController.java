package com.zsp.controller;

import com.zsp.model.entity.MyImage2;
import com.zsp.util.MyResponse;
import com.zsp.util.MyResponse3;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RequestMapping("/home")
@RestController
@Slf4j
@CrossOrigin
public class HomeController {
    @GetMapping("/banner")
    public MyResponse3<List<MyImage2>> getImages() {
        log.warn("=======HomeController=============getImages=====");
        MyResponse3<List<MyImage2>> result = new MyResponse3<>();
        List<MyImage2> list = new ArrayList<>();
        list.add(new MyImage2("1","https://picsum.photos/800/400?random=1"));
        list.add(new MyImage2("2","https://picsum.photos/800/400?random=2"));
        list.add(new MyImage2("3","https://picsum.photos/800/400?random=3"));
        list.add(new MyImage2("4","https://picsum.photos/800/400?random=4"));
        result.setObj(list);
        return result;
    }

    //一个参数
    @GetMapping("/byId")
    public MyResponse<List<MyImage2>> byId(@RequestParam("id") int id) {
        log.warn("=======HomeController=============byId=====");
        MyResponse<List<MyImage2>> result = new MyResponse<>();
        List<MyImage2> list = new ArrayList<>();
        list.add(new MyImage2("1","https://picsum.photos/800/400?random=1"));
        list.add(new MyImage2("2","https://picsum.photos/800/400?random=2"));
        list.add(new MyImage2("3","https://picsum.photos/800/400?random=3"));
        list.add(new MyImage2("4","https://picsum.photos/800/400?random=4"));
        list.add(new MyImage2("5","https://picsum.photos/800/400?random=3"));
        list.add(new MyImage2("6","https://picsum.photos/800/400?random=4"));
        list.add(new MyImage2("7","https://picsum.photos/800/400?random=3"));
        list.add(new MyImage2("8","https://picsum.photos/800/400?random=4"));
        list.add(new MyImage2("9","https://picsum.photos/800/400?random=3"));
        list.add(new MyImage2("10","https://picsum.photos/800/400?random=4"));

        //过滤集合，获得对应的子集合
        List<MyImage2> list2 = list.stream().filter((img)->Integer.parseInt(img.getId())>id).collect(Collectors.toList());
        result.setObj(list2);
        result.setCode(1);
        return result;
    }

    //多个参数
    /*
    *
    {
    "id":1,
    "imgUrl":"400"
    }
    **/
    @GetMapping("/byMore")
    public MyResponse3<List<MyImage2>> byMoreCondition(@ModelAttribute MyImage2  image) {
        log.warn("=======HomeController=============byMoreCondition=====");
        MyResponse3<List<MyImage2>> result = new MyResponse3<>();
        List<MyImage2> list = new ArrayList<>();
        list.add(new MyImage2("1","https://picsum.photos/800/400?random=1"));
        list.add(new MyImage2("2","https://picsum.photos/800/400?random=2"));
        list.add(new MyImage2("3","https://picsum.photos/800/400?random=3"));
        list.add(new MyImage2("4","https://picsum.photos/800/400?random=4"));
        list.add(new MyImage2("5","https://picsum.photos/800/700?random=3"));
        list.add(new MyImage2("6","https://picsum.photos/800/700?random=4"));
        list.add(new MyImage2("7","https://picsum.photos/800/600?random=3"));
        list.add(new MyImage2("8","https://picsum.photos/800/500?random=4"));
        list.add(new MyImage2("9","https://picsum.photos/800/200?random=3"));
        list.add(new MyImage2("10","https://picsum.photos/800/300?random=4"));

        //过滤集合，获得对应的子集合(传入一个子的url，只要对应对象中，包含即可)
        List<MyImage2> list2 = list.stream().filter((img) -> img.getImgUrl().contains(image.getImgUrl())).collect(Collectors.toList());
        result.setObj(list2);
        return result;
    }

    @PostMapping("/byMore2")
    public MyResponse<List<MyImage2>> byMoreCondition2(@RequestBody MyImage2  image) {
        log.warn("=======HomeController=============byMoreCondition2=====");
        MyResponse<List<MyImage2>> result = new MyResponse<>();
        List<MyImage2> list = new ArrayList<>();
        list.add(new MyImage2("1","https://picsum.photos/800/400?random=1"));
        list.add(new MyImage2("2","https://picsum.photos/800/400?random=2"));
        list.add(new MyImage2("3","https://picsum.photos/800/400?random=3"));
        list.add(new MyImage2("4","https://picsum.photos/800/400?random=4"));
        list.add(new MyImage2("5","https://picsum.photos/800/700?random=3"));
        list.add(new MyImage2("6","https://picsum.photos/800/700?random=4"));
        list.add(new MyImage2("7","https://picsum.photos/800/600?random=3"));
        list.add(new MyImage2("8","https://picsum.photos/800/500?random=4"));
        list.add(new MyImage2("9","https://picsum.photos/800/200?random=3"));
        list.add(new MyImage2("10","https://picsum.photos/800/300?random=4"));

        //过滤集合，获得对应的子集合(传入一个子的url，只要对应对象中，包含即可)
        List<MyImage2> list2 = list.stream().filter((img) -> img.getImgUrl().contains(image.getImgUrl())).collect(Collectors.toList());
        result.setObj(list2);
        result.setCode(1);
        return result;
    }
}
