package com.anotando.anotando.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.http.CacheControl;
import org.springframework.web.servlet.config.annotation.*;

import java.time.Duration;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    // Rotas do React: recarregar a página em /notas continua funcionando
    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        registry.addViewController("/notas").setViewName("forward:/index.html");
    }

    // Os arquivos do Vite têm hash no nome, então podem ficar em cache
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/assets/**")
                .addResourceLocations("classpath:/static/assets/")
                .setCacheControl(CacheControl.maxAge(Duration.ofDays(365)).immutable());
    }
}
