package com.hospital.session13_01.config;

import java.util.Locale;
import java.util.Properties;

import javax.sql.DataSource;

import org.hibernate.SessionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.orm.jpa.hibernate.HibernateTransactionManager;
import org.springframework.orm.jpa.hibernate.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.util.StringUtils;

@Configuration
@EnableTransactionManagement
public class HibernateConfig {

    @Bean
    public LocalSessionFactoryBean sessionFactory(DataSource dataSource, Environment environment) {
        // Bean trung tâm để Hibernate quét Entity và tạo SessionFactory.
        LocalSessionFactoryBean sessionFactoryBean = new LocalSessionFactoryBean();
        sessionFactoryBean.setDataSource(dataSource);
        sessionFactoryBean.setPackagesToScan("com.hospital.session13_01.entity");

        Properties props = new Properties();

        // Dialect giúp Hibernate sinh SQL đúng theo hệ quản trị CSDL.
        String dialect = resolveDialect(environment);
        if (StringUtils.hasText(dialect)) {
            props.put("hibernate.dialect", dialect);
        }

        // hbm2ddl.auto quyết định việc tự tạo/cập nhật bảng từ Entity.
        props.put("hibernate.hbm2ddl.auto", environment.getProperty("app.hibernate.ddl-auto", "update"));
        props.put("hibernate.show_sql", environment.getProperty("app.hibernate.show-sql", "true"));
        props.put("hibernate.format_sql", environment.getProperty("app.hibernate.format-sql", "true"));

        sessionFactoryBean.setHibernateProperties(props);
        return sessionFactoryBean;
    }

    @Bean
    public HibernateTransactionManager transactionManager(SessionFactory sessionFactory) {
        // Quản lý transaction cho Session của Hibernate.
        HibernateTransactionManager transactionManager = new HibernateTransactionManager();
        transactionManager.setSessionFactory(sessionFactory);
        return transactionManager;
    }

    private String resolveDialect(Environment environment) {
        // Cho phép ghi đè trực tiếp app.hibernate.dialect nếu muốn.
        String explicitDialect = environment.getProperty("app.hibernate.dialect");
        if (StringUtils.hasText(explicitDialect)) {
            return explicitDialect;
        }

        // Chọn nhanh dialect theo app.database (mysql hoặc postgresql).
        String databaseType = environment.getProperty("app.database", "mysql");
        String normalized = databaseType.toLowerCase(Locale.ROOT);

        if ("postgresql".equals(normalized) || "postgres".equals(normalized)) {
            return "org.hibernate.dialect.PostgreSQLDialect";
        }
        return "org.hibernate.dialect.MySQLDialect";
    }
}


