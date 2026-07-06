package com.example.Configs;

 
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.sql.SQLException;
 

import javax.sql.DataSource;

import org.apache.shardingsphere.driver.api.yaml.YamlShardingSphereDataSourceFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.DependsOn;
import org.springframework.context.annotation.Primary;
import org.springframework.core.io.ClassPathResource;
 

import lombok.extern.slf4j.Slf4j;
@Slf4j
@Configuration
public class ShardingSphereDatasourceConfigs {
    
    @Bean(name = "dataSource")
    @Primary
    @DependsOn("flywayInitializer")
    public DataSource dataSource() throws IOException,SQLException{

    ClassPathResource resource = new ClassPathResource("sharding.yml");

        Path tempFile = Files.createTempFile("sharding-", ".yml");

        try (InputStream inputStream = resource.getInputStream()) {
            Files.copy(inputStream, tempFile, StandardCopyOption.REPLACE_EXISTING);
        }

        tempFile.toFile().deleteOnExit();

        

        return YamlShardingSphereDataSourceFactory.createDataSource(tempFile.toFile());

        }







 






}
