package com.example.Configs;

import java.util.Map;
 

import javax.sql.DataSource;

import org.flywaydb.core.Flyway;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.example.Logging.FlywayLogging;

 
import jakarta.annotation.PostConstruct;
 

@Component("flywayInitializer")
public class FlywayInitialization {

    private  final Map<String,DataSource> physicalDataSources;
     
    
    private FlywayInitialization( @Qualifier("physicalDatasource") Map<String,DataSource> dataSources){
        this.physicalDataSources=dataSources;

    }

    @PostConstruct
    public void Orchestrate(){

        physicalDataSources.forEach((name,datasource)->{
       
            Flyway.configure()
                    .dataSource(datasource)
                    .locations("classpath:db/migrations")
                    .baselineOnMigrate(true)
                    .callbacks(new FlywayLogging(name))  
                    .load()
                    .migrate();
        });

        
       

    }


    
}
