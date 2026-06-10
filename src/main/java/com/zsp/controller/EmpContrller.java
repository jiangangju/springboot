package com.zsp.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.zsp.model.entity.Emp;
import com.zsp.model.vo.EmpSexCountVo;
import com.zsp.service.EmpService;
import com.zsp.util.MyResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/emp")
@Slf4j
@CrossOrigin
public class EmpContrller {
    @Autowired
    EmpService empService;

    @GetMapping("/sex")
    public MyResponse<List<Emp>> getListBySex(@RequestParam(value = "sex",defaultValue = "男") String sex){
        log.info("===========EmpContrller=============getListBySex()================");
        MyResponse<List<Emp>> result = new MyResponse<>();
        result.setObj(empService.getBySex(sex));
        return result;
    }

    //   /emp/name
    @GetMapping("/name")
    public MyResponse<List<Emp>> getListByName(@RequestParam(value = "name",defaultValue = "李") String name){
        log.info("===========EmpContrller=============getListByName()================");
        MyResponse<List<Emp>> result = new MyResponse<>();
        result.setObj(empService.getByName(name));
        return result;
    }
    // /emp/list

    @GetMapping("/list")
    public MyResponse<List<Emp>> getList(){
        log.info("===========EmpContrller=============getList()================");
        MyResponse<List<Emp>> result = new MyResponse<>();
        result.setObj(empService.list());
        return result;
    }

     //   /emp/getEmpById
    @GetMapping("/getEmpById")
    public MyResponse<Emp> getEmpById(@RequestParam(value = "empId",defaultValue = "0") Integer empId){
        log.info("===========EmpContrller=============getEmpById()================");
        MyResponse<Emp> result = new MyResponse<>();
        Emp emp = empService.getEmpById(empId);
        result.setObj(emp);
        return result;
    }

    @GetMapping("/onePage")
    public MyResponse<PageInfo> onePage(
            @RequestParam(value = "pageNum",defaultValue = "1") int no,
            @RequestParam(value = "size",defaultValue = "5") int size){
        log.info("===========EmpContrller=============onePage()================");
        MyResponse<PageInfo> result = new MyResponse<>();
        PageHelper.startPage(no,size);
        List<Emp> list = empService.list();
        PageInfo<Emp> info = new PageInfo<>(list);
        result.setObj(info);
        return result;
    }

    @GetMapping("/delete/{id}")
    public MyResponse<String> delete(@PathVariable("id") int id){
        log.info("===========EmpContrller=============delete()================");
        MyResponse<String> result = new MyResponse<>();
        boolean op = empService.removeById(id);//通过Id删除
        if(op){
            result.setObj("执行成功");
        }else{
            result.setObj("执行失败") ;
        }
        return result;
    }

    // /emp/update2
    @PutMapping("/update2")
    public MyResponse<String> update2(@RequestBody Emp emp){
        log.info("===========EmpContrller=============update2()================");
        MyResponse<String> result = new MyResponse<>();

        boolean op = empService.updateById(emp);
        if(op){
            result.setObj("执行成功");
        }else{
            result.setObj("执行失败") ;
        }
        return result;
    }

    // /emp/deleteById
    @DeleteMapping("/deleteById")
    public MyResponse<String> deleteById(@RequestBody Emp emp){
        log.info("===========EmpContrller=============deleteById()================");
        MyResponse<String> result = new MyResponse<>();

        boolean op = empService.removeById(emp.getEmpId());
        if(op){
            result.setObj("执行成功");
        }else{
            result.setObj("执行失败") ;
        }
        return result;
    }






    @GetMapping("/update")
    public MyResponse<String> update(){
        log.info("===========EmpContrller=============update()================");
        MyResponse<String> result = new MyResponse<>();
        Emp emp = new Emp();
        emp.setEmpId(16);
        emp.setEmpNo("aaaa")
                .setEmpName("asaaa")
                .setEmpDeptId(1)
                .setEmpSex("女")
                .setEmpEducation("本科")
                .setEmpEmail("aa@156.com")
                .setEmpPhone("111")
                .setEmpEntryTime(new Date());
        boolean op = empService.saveOrUpdate(emp);//根据主键进行判断，如果主键存在--》update
        if(op){
            result.setObj("执行成功");
        }else{
            result.setObj("执行失败") ;
        }
        return result;
    }
    @GetMapping("/insert")
    public MyResponse<String> insert(){
        log.info("===========EmpContrller=============insert()================");
        MyResponse<String> result = new MyResponse<>();
        Emp emp = new Emp();
        emp.setEmpNo("aaaa")
                .setEmpName("asaaa")
                .setEmpDeptId(1)
                .setEmpSex("女")
                .setEmpEducation("本科")
                .setEmpEmail("aa@156.com")
                .setEmpPhone("111")
                .setEmpEntryTime(new Date());
        boolean op = empService.saveOrUpdate(emp);//根据主键进行判断，如果主键存在--》update ，如果主键不存在，insert
        if(op){
            result.setObj("执行成功");
        }else{
            result.setObj("执行失败") ;
        }
        return result;
    }
    // /emp/insert2
    @PostMapping("/insert2")
    public MyResponse<String> insert2(@RequestBody Emp emp){
        log.info("===========EmpContrller=============insert2()================");
        MyResponse<String> result = new MyResponse<>();
        emp.setEmpId(null);
        boolean op = empService.saveOrUpdate(emp);//根据主键进行判断，如果主键存在--》update ，如果主键不存在，insert
        if(op){
            result.setSuccess(true);
            result.setMsg("执行成功");
            result.setObj("执行成功");
        }else{
            result.setSuccess(false);
            result.setMsg("执行失败");
            result.setObj("执行失败") ;
        }
        return result;
    }
    @GetMapping("/list2")
    public MyResponse<List<Emp>> getList2(){
        log.info("===========EmpContrller=============getList2()================");
        MyResponse<List<Emp>> result = new MyResponse<>();
        QueryWrapper<Emp> wrapper = new QueryWrapper<>();
        //wrapper.eq("列名"，值)
//        wrapper.eq("emp_sex","男")
//                .ge("emp_id",5);
         // 等价，默认不写连接条件，就是and，并且
//        wrapper.eq("emp_sex","男")
//                .and(w->w.ge("emp_id",5));

        wrapper.eq("emp_sex","男")
                .or() //或者的关系
                .ge("emp_id",5)
                .orderByDesc("emp_sex")
                .orderByDesc("emp_id")
                .select("emp_id","emp_name");
        //result.setObj(empService.list(wrapper));
        result.setObj(empService.getListByCondition2(wrapper));
        return result;
    }

    @GetMapping("/list3") //分组
    public MyResponse<Object> getList3(){
        log.info("===========EmpContrller=============getList3()================");
        MyResponse<Object> result = new MyResponse<>();
        QueryWrapper<Emp> wrapper = new QueryWrapper<>();
        //wrapper.eq("列名"，值)
        wrapper.groupBy("emp_sex");
        wrapper.select("count(1) as my_count","emp_sex");
        result.setObj(empService.listMaps(wrapper));
        return result;
    }

    @GetMapping("/list4") //分组
    public MyResponse<List<EmpSexCountVo>> getList4(){
        log.info("===========EmpContrller=============getList3()================");
        MyResponse<List<EmpSexCountVo>> result = new MyResponse<>();
        QueryWrapper<Emp> wrapper = new QueryWrapper<>();
        //wrapper.eq("列名"，值)
        wrapper.groupBy("emp_sex");
        wrapper.select("count(1) as sex_count","emp_sex");
        result.setObj(empService.getListByCondition3(wrapper));
        return result;
    }
}
