package com.zsp.test;

//import com.baomidou.mybatisplus.generator.AutoGenerator;
//import com.baomidou.mybatisplus.generator.config.DataSourceConfig;
//import com.baomidou.mybatisplus.generator.config.GlobalConfig;
//import com.baomidou.mybatisplus.generator.config.PackageConfig;
//import com.baomidou.mybatisplus.generator.config.StrategyConfig;
//import com.baomidou.mybatisplus.generator.config.rules.NamingStrategy;


public class Demo {
//    public static void main(String[] args) {
//        String url = "jdbc:mysql://localhost:3306/angong?userSSL=true&useUnicode=true&characterEncoding=UTF8&serverTimezone=Asia/Shanghai";
//        String password = "ok";
//        String userName = "root";
//        AutoGenerator mpg = new AutoGenerator();
////1、全局配置
//        GlobalConfig gc = new GlobalConfig();
////String projectPath = System.getProperty("user.dir");
//        String projectPath = "d:\\autoCode\\";
//        gc.setOutputDir(projectPath); //生成路径(一般都是生成在此项目的src/main/java下面)
//        gc.setAuthor("zhangshaopeng"); //设置作者（改）
//        gc.setOpen(false);
//        gc.setFileOverride(true); //第二次生成会把第一次生成的覆盖掉
//        gc.setServiceName("%sService"); //生成的service接口名字首字母是否为I，这样设置就没有
//        gc.setBaseResultMap(true); //生成resultMap
//        mpg.setGlobalConfig(gc);
////2、数据源配置（改，数据库，用户名，密码，驱动）
//        DataSourceConfig dsc = new DataSourceConfig();
//        dsc.setUrl(url);
//        dsc.setDriverName("com.mysql.cj.jdbc.Driver");
//        dsc.setUsername(userName);
//        dsc.setPassword(password);
//        mpg.setDataSource(dsc);//设置数据源  执行main方法
//
//// 3、包配置
//        PackageConfig pc = new PackageConfig();
////pc.setModuleName("sys");//设置模型名(没有模块就删除)（可能改）
//        pc.setParent("com.zsp");//设置基础包（改）
//        mpg.setPackageInfo(pc);
//// 4、策略配置
//        StrategyConfig strategy = new StrategyConfig();
//        strategy.setNaming(NamingStrategy.underline_to_camel);
//        strategy.setColumnNaming(NamingStrategy.underline_to_camel);
//        //使用模板（改）
//
//        strategy.setSuperControllerClass("com.zsp.controller.BaseController" );
//        strategy.setSuperEntityClass("com.zsp.model.entity.BaseEntity");
//
////strategy.setTablePrefix("t_"); // 表名前缀，后面可以删除（改）
//        strategy.setEntityLombokModel(true); //使用lombok
//        strategy.setInclude(new String[]{"t_card", "t_dept","t_emp"}); // 逆向工程使用的表（改） 如果要生成多个,这里可以传入String[]
//        mpg.setStrategy(strategy);
////5、执行
//        mpg.execute();
//    }
}