package com.restaurant.bai1.config;

import nz.net.ultraq.thymeleaf.layoutdialect.LayoutDialect;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.view.InternalResourceViewResolver;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.spring6.templateresolver.SpringResourceTemplateResolver;
import org.thymeleaf.spring6.view.ThymeleafViewResolver;

@Configuration
@EnableWebMvc
@ComponentScan(basePackages = "com.restaurant")
public class AppConfig {

    @Bean
    public LayoutDialect layoutDialect() {
        return new LayoutDialect();
    }
    @Bean
    public SpringTemplateEngine templateEngine() {
        SpringTemplateEngine templateEngine = new SpringTemplateEngine();
        templateEngine.addDialect(layoutDialect());
        templateEngine.setTemplateResolver(templateResolver());
        templateEngine.setEnableSpringELCompiler(true);
        return templateEngine;
    }
    @Bean
    public SpringResourceTemplateResolver templateResolver() {
        SpringResourceTemplateResolver templateResolver = new SpringResourceTemplateResolver();
        templateResolver.setPrefix("/WEB-INF/templates/");
        templateResolver.setSuffix(".html");
        return templateResolver;
    }
    @Bean
    public ThymeleafViewResolver viewResolver() {
        ThymeleafViewResolver viewResolver = new ThymeleafViewResolver();
        viewResolver.setTemplateEngine(templateEngine());
        viewResolver.setCharacterEncoding("UTF-8");
        return viewResolver;
    }

//    Sai lầm 1: Sai hậu tố (Suffix). * Lỗi: resolver.setSuffix(".jsp");
//    Giải thích: Thymeleaf là Template Engine dành cho file HTML. Việc để đuôi .jsp
//    sẽ khiến Spring đi tìm các file Java Server Pages, trong khi các file giao diện mới lại là .html.
//
//    Sai lầm 2: Sai tiền tố (Prefix) và thiếu dấu gạch chéo.
//    Lỗi: resolver.setPrefix("/WEB-INF/views");
//    Giải thích: Thứ nhất, theo yêu cầu hệ thống mới, file template phải nằm trong /WEB-INF/templates/.
//    Thứ hai, thiếu dấu / ở cuối đường dẫn (phải là /views/ hoặc /templates/) sẽ khiến việc ghép chuỗi
//    bị sai (ví dụ: tìm file /WEB-INF/viewshome.html thay vì /WEB-INF/views/home.html).
//
//    Sai lầm 3 (Điểm bổ sung): Thiếu cấu hình ThymeleafViewResolver. Chỉ có TemplateResolver là chưa đủ để "dịch" view name thành giao diện hoàn chỉnh.
}