package com.practice;

import com.practice.db.DatabaseConnection;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean(initMethod = "init", destroyMethod = "cleanUp")
    public DatabaseConnection databaseConnection() {
        return new DatabaseConnection();
    }
}
