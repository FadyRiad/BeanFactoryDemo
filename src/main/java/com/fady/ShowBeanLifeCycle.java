package com.fady;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.config.BeanPostProcessor;

public class ShowBeanLifeCycle implements InitializingBean , DisposableBean , BeanPostProcessor {

    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("Bean is initialized!");
    }

    @Override
    public void destroy() throws Exception {
        System.out.println("Bean is disposed!");
    }

    @Override
    public Object postProcessBeforeInitialization(Object bean, String beanName) throws BeansException {
        System.out.println("in post process before initialization and bean is "+ beanName);
        return bean;
    }

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
        System.out.println("in post process after initialization and bean is "+ beanName);
        return bean;
    }
}
