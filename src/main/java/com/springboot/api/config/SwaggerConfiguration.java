package com.springboot.api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


// 스웨거로 명세 관리 하자 명세 . swag on me


@Configuration
// @EnableSwagger2 는 이제 필요 없으므로 과감히 지웁니다!
public class SwaggerConfiguration {

    @Bean
    public OpenAPI api() {
        return new OpenAPI()
                .info(new Info()
                        .title("Spring Boot Open API Test with Swagger") // 책의 설정 유지
                        .description("설명 부분") // 책의 설정 유지
                        .version("1.0.0")); // 책의 설정 유지
    }
}