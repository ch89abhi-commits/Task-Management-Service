package com.example.Configs;
 
import org.springframework.beans.factory.config.BeanFactoryPostProcessor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
 

@Configuration
public class JpaConfigs {
    
    @Bean
    public static BeanFactoryPostProcessor jpaStarup(){

         return beanFactory -> {
            if (beanFactory.containsBeanDefinition("entityManagerFactory")) {
                beanFactory.getBeanDefinition("entityManagerFactory")
                        .setDependsOn("dataSource");
            }
         };
    }
}
