package com.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

class GreetingService {
    public void greet() { System.out.println("Bean loaded from Spring IoC container"); }
}

public class IoCDemo {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        context.getBean("greetingService", GreetingService.class).greet();
    }
}
