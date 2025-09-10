package com.smhrd.board.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

//@Configuration : 특정 class 파일 또는 리소스 접근, 보안설정 등을 정의하는 기능
@Configuration
public class ResourceConfig implements WebMvcConfigurer {

    // @Value : application.properties에 설정한 변수를 접근하는 기능
    @Value("${save.path}")
    private String savePath;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {

        // 외부에서 요청 : http://localhost:8089/save/cat.jpg
        registry.addResourceHandler("/save/**")
        // -> 실제경로와 연결 : C:/save/cat.jpg
                .addResourceLocations( "file:///" + savePath );
    }
}
