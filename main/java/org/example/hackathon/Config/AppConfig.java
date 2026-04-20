package org.example.hackathon.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.spring6.templateresolver.SpringResourceTemplateResolver;
import org.thymeleaf.spring6.view.ThymeleafViewResolver;

@Configuration
@EnableWebMvc
@ComponentScan(basePackages = "org.example.hackathon")
public class AppConfig {

    @Bean
    public SpringResourceTemplateResolver resolver() {
        SpringResourceTemplateResolver r = new SpringResourceTemplateResolver();
        r.setPrefix("/WEB-INF/views/");
        r.setSuffix(".html");
        r.setCharacterEncoding("UTF-8");
        return r;
    }

    @Bean
    public SpringTemplateEngine engine() {
        SpringTemplateEngine e = new SpringTemplateEngine();
        e.setTemplateResolver(resolver());
        return e;
    }

    @Bean
    public ThymeleafViewResolver viewResolver() {
        ThymeleafViewResolver v = new ThymeleafViewResolver();
        v.setTemplateEngine(engine());
        v.setCharacterEncoding("UTF-8");
        return v;
    }

    // Bean Validator - Bắt buộc để Validation hoạt động
    @Bean
    public LocalValidatorFactoryBean validator() {
        return new LocalValidatorFactoryBean();
    }
}