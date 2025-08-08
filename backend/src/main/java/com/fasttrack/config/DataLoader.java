package com.fasttrack.config;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.io.InputStream;

@Component
public class DataLoader implements ApplicationRunner {
    @PersistenceContext
    private EntityManager entityManager;

    @Value("${app.load.sql.data:false}")
    private boolean shouldLoad;

    @Override
    @Transactional
    public void run(ApplicationArguments args) throws Exception {
        if (shouldLoad) {
            InputStream is = getClass().getClassLoader().getResourceAsStream("pre-data.sql");
            if (is != null) {
                String sql = new String(is.readAllBytes());
                for (String statement : sql.split(";")) {
                    if (!statement.trim().isEmpty()) {
                        entityManager.createNativeQuery(statement).executeUpdate();
                    }
                }
                is.close();
            }
        }
    }
}
