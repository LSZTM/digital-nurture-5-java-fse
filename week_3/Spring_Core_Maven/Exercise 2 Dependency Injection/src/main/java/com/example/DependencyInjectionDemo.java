package com.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.*;

interface CustomerRepository { String findCustomer(); }
@Component class CustomerRepositoryImpl implements CustomerRepository { public String findCustomer() { return "Customer found using dependency injection"; } }
@Component class CustomerService { @Autowired CustomerRepository repository; String display() { return repository.findCustomer(); } }
@Configuration @ComponentScan("com.example") class AppConfig { }
public class DependencyInjectionDemo { public static void main(String[] args) { ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class); System.out.println(context.getBean(CustomerService.class).display()); } }
