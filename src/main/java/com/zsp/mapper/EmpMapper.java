package com.zsp.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.zsp.model.entity.Emp;
import com.zsp.model.vo.EmpSexCountVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface EmpMapper extends BaseMapper<Emp> {
    @Select("select * from t_emp where emp_sex=#{sex}")
    List<Emp> getListBySex(@Param("sex") String sex);

    List<Emp> getListByName(String name);


    @Select("select * from t_emp ${ew.customSqlSegment}")
    List<Emp> getListByCondition1(@Param(Constants.WRAPPER)Wrapper<Emp> wrapper);

    List<Emp> getListByCondition2(@Param(Constants.WRAPPER)Wrapper<Emp> wrapper);


    @Select("select count(1) as sex_count ,emp_sex from t_emp group by emp_sex")
    List<EmpSexCountVo> listSexCount();

    @Select("select ${ew.sqlSelect} from t_emp ${ew.customSqlSegment}")
    List<EmpSexCountVo> getListByCondition3(@Param(Constants.WRAPPER)Wrapper<Emp> wrapper);


}
