package com.zsp;

import com.baomidou.mybatisplus.test.autoconfigure.MybatisPlusTest;
import com.zsp.mapper.EmpMapper;
import com.zsp.model.entity.Emp;
import com.zsp.model.vo.EmpSexCountVo;
import com.zsp.service.EmpService;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;

@MybatisPlusTest//主要用于测试h2数据库的
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE) // 关键
public class MyBatisPlusTest {
    @Autowired
    private EmpMapper empMapper;

    @Test
    void testInsert() {
        List<Emp> emps = empMapper.selectList(null);
        emps.forEach(System.out::println);
    }

    @Test
    void test001() {
        List<EmpSexCountVo> emps = empMapper.listSexCount();
        emps.forEach(System.out::println);
    }
}
