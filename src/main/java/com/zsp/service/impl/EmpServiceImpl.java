package com.zsp.service.impl;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zsp.mapper.EmpMapper;
import com.zsp.model.entity.Emp;
import com.zsp.model.vo.EmpSexCountVo;
import com.zsp.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

@Service
@Slf4j
@Transactional
public class EmpServiceImpl extends ServiceImpl<EmpMapper, Emp> implements EmpService {


    @Override
    public List<Emp> getBySex(String sex) {
        log.warn("=======EmpServiceImpl================= getBySex(String sex)=============");
        return baseMapper.getListBySex(sex);
    }

    @Override
    public List<Emp> getByName(String name) {
        log.warn("=======EmpServiceImpl================= getByName(String name)=============");
        return baseMapper.getListByName(name);
    }

    @Override
    public List<Emp> getListByCondition2(Wrapper<Emp> wrapper) {
        log.warn("=======EmpServiceImpl================= getListByCondition2=============");
        return baseMapper.getListByCondition2(wrapper);
    }

    @Override
    public List<Emp> getListByCondition1(Wrapper<Emp> wrapper) {
        log.warn("=======EmpServiceImpl================= getListByCondition1=============");
        return baseMapper.getListByCondition1(wrapper);
    }

    @Override
    public List<EmpSexCountVo> getListByCondition3(Wrapper<Emp> wrapper) {
        log.warn("=======EmpServiceImpl================= getListByCondition3=============");
        return baseMapper.getListByCondition3(wrapper);
    }

    @Override
    public Emp getEmpById(Integer empId) {
        log.warn("=======EmpServiceImpl================= getEmpById(Integer empId)=============");
        Emp result = baseMapper.selectById(empId);
        return result;
    }
}
