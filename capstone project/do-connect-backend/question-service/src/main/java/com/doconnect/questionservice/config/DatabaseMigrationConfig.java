package com.doconnect.questionservice.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

@Configuration
public class DatabaseMigrationConfig {

    @Bean
    public CommandLineRunner questionSchemaMigration(JdbcTemplate jdbcTemplate) {
        return args -> jdbcTemplate.execute(
                "ALTER TABLE questions ADD COLUMN IF NOT EXISTS rejected BOOLEAN DEFAULT FALSE NOT NULL"
        );
    }
}
