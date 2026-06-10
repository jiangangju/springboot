package com.zsp.config;

import com.zsp.converter.StringToGenderEnumConverter;
import com.zsp.converter.StringToUserConverter;
import com.zsp.intercepter.LoginInterceptor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.format.FormatterRegistry;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import javax.annotation.Resource;

@Configuration//标记这个类是一个配置类，spring启动时会自动加载
public class MyConfig implements WebMvcConfigurer {
    @Value("${user.image.path}")
    String imagePath;
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        WebMvcConfigurer.super.addResourceHandlers(registry);
        //registry.addResourceHandler("虚拟目录").addResourceLocations("路径");
        registry.addResourceHandler("/image/**") //配置虚拟目录
                .addResourceLocations("file:/"+imagePath);//项目的真实目录

        // 以classpath开头，等价于项目的resources目录
        // 以file:/ 开头， 代表本地文件路径
    }

    @Override  //添加自定义类型转换器
    public void addFormatters(FormatterRegistry registry) {
        // 注册自定义转换器
        registry.addConverter(new StringToUserConverter());
        registry.addConverter(new StringToGenderEnumConverter());
    }
    @Resource
    private LoginInterceptor loginInterceptor;

    //
//    @Override  //注册拦截器
//    public void addInterceptors(InterceptorRegistry registry) {
//        registry.addInterceptor(loginInterceptor)
//                .addPathPatterns("/**")          // 拦截所有接口
//                .excludePathPatterns("/admin/login2","/admin/login","/comm/captcha");  // 放行登录接口
//    }

    // 处理跨域访问
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOriginPatterns("*")
                .allowCredentials(true)
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                // 关键：必须暴露 token 头
                .exposedHeaders("token", "mytoken","Authorization");
    }


}
