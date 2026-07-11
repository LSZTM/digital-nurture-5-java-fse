package com.cognizant;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class LoadCountryFromXml {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("country.xml");
        Object country = context.getBean("country");
        System.out.println("Country loaded from Spring XML: " + country);
    }
}
