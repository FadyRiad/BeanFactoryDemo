package com.fady;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.FileSystemXmlApplicationContext;

public class Main {

    public static void main(String[] args) {

//        BeanFactory factory = new XmlBeanFactory(new ClassPathResource("beans.xml"));
//        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");

        AbstractApplicationContext context = new FileSystemXmlApplicationContext("D:\\Spring\\own_projects\\Youtube-course\\BeanFactoryDemo\\src\\main\\resources\\beans.xml");

        context.registerShutdownHook();

        Employee emp = (Employee) context.getBean("emp");

        emp.printName();

    }
}