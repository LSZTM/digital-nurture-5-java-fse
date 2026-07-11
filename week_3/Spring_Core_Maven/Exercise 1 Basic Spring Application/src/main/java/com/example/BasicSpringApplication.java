package com.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.*;

class MessageService {
    String getMessage() { return "Basic Spring Application configured"; }
}

@Configuration
class AppConfig {
    @Bean MessageService messageService() { return new MessageService(); }
}

public class BasicSpringApplication {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        System.out.println(context.getBean(MessageService.class).getMessage());
    }
}
