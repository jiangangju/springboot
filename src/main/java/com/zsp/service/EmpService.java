package com.zsp.service;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zsp.model.entity.Emp;
import com.zsp.model.vo.EmpSexCountVo;

import java.util.List;

/**
 * @author: java-张绍鹏
 * addr: 江苏南京
 * tel:137 7663 2257 张老师  （微信同号）
 * @user: Thinkpad
 * @date: 2026/5/28 - 8:52
 * @Description: 简单描述一下Java类
 * projectName:springboot0528
 */
public interface EmpService extends IService<Emp> {
    List<Emp> getBySex(String sex);
    List<Emp> getByName(String name);
    List<Emp> getListByCondition2(Wrapper<Emp> wrapper);
    List<Emp> getListByCondition1(Wrapper<Emp> wrapper);

    //
    List<EmpSexCountVo> getListByCondition3(Wrapper<Emp> wrapper);

    Emp getEmpById(Integer empId);
}
