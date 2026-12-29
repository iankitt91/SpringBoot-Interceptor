package org.example.config;

import org.example.interceptor.AuthenticationInterceptor;
import org.example.interceptor.AuthorizationInterceptor;
import org.example.interceptor.LoggingInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    public LoggingInterceptor loggingInterceptor;
    public AuthenticationInterceptor authenticationInterceptor;
    public AuthorizationInterceptor authorizationInterceptor;
    public WebConfig(LoggingInterceptor loggingInterceptor,AuthenticationInterceptor authenticationInterceptor,AuthorizationInterceptor authorizationInterceptor){
        this.loggingInterceptor = loggingInterceptor;
        this.authenticationInterceptor = authenticationInterceptor;
        this.authorizationInterceptor = authorizationInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry){
        registry.addInterceptor(loggingInterceptor).order(3);

        registry.addInterceptor(authenticationInterceptor)
                .addPathPatterns("/api/**")
                .excludePathPatterns("/api/auth/login","/api/public/**").order(1);

        registry.addInterceptor(authorizationInterceptor).order(2);

    }
}
