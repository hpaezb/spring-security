package com.hpaez.api.inventario.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.orm.jpa.JpaVendorAdapter;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import java.util.HashMap;

@Configuration
public class JpaCommonConfig {

    @Bean
    JpaVendorAdapter jpaVendorAdapter() {
        return new HibernateJpaVendorAdapter();
    }

    @Bean
    EntityManagerFactoryBuilder entityManagerFactoryBuilder(JpaVendorAdapter adapter) {
        return new EntityManagerFactoryBuilder(adapter, new HashMap<>(), null);
    }
}
