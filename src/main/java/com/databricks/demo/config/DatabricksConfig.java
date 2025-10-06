package com.databricks.demo.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;

@Configuration
public class DatabricksConfig {

    @Bean(name = "databricksDataSource")
    @ConfigurationProperties(prefix = "databricks.datasource")
    public DataSource databricksDataSource() {
        return DataSourceBuilder.create().build();
    }

    @Bean(name = "databricksJdbcTemplate")
    public JdbcTemplate databricksJdbcTemplate(
            @Qualifier("databricksDataSource") DataSource dataSource) {
        return new JdbcTemplate(dataSource);
    }
}
