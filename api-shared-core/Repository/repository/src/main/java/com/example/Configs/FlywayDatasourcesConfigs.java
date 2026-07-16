package com.example.Configs;

import java.util.HashMap;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.zaxxer.hikari.HikariDataSource;

 

@Configuration
public class FlywayDatasourcesConfigs {

    private static String DRIVER_CLASS="com.mysql.cj.jdbc.Driver";

   

    @Bean(name = "physicalDatasource")
    public Map<String,DataSource> physicalDataSources(){

        Map<String,DataSource> dataSources= new HashMap<>();

        dataSources.put("sharduser0",createDataSource(
            "jdbc:mysql://localhost:3306/sharduser0",
            "dev_abhi",
            "abhi@26"
        ));

        dataSources.put("sharduser1",createDataSource(
            "jdbc:mysql://localhost:3306/sharduser1",
            "dev_abhi",
            "abhi@26"
        ));


        


        return dataSources;


    }


    public  DataSource createDataSource(String url,String name,String password){

        HikariDataSource ds =new HikariDataSource();

        ds.setJdbcUrl(url);
        ds.setUsername(name);
        ds.setPassword(password);
        ds.setDriverClassName(DRIVER_CLASS);


        return ds;

    }

    
}
