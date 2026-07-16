package com.example.Configs;
 
import org.springframework.beans.factory.config.BeanFactoryPostProcessor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
 
// changing the auto configuraiton of the beanautodatasource creation as per the applicaiton properties 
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
