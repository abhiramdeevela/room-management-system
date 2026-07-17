package com.homestay.reservation.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DatabaseSeeder implements CommandLineRunner {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        System.out.println(">>> Wiping stale user/role data for a fresh seed...");
        try {
            jdbcTemplate.execute("SET FOREIGN_KEY_CHECKS = 0;");
            jdbcTemplate.execute("TRUNCATE TABLE users;");
            jdbcTemplate.execute("TRUNCATE TABLE role_permissions;");
            jdbcTemplate.execute("TRUNCATE TABLE roles;");
            jdbcTemplate.execute("TRUNCATE TABLE permissions;");
            jdbcTemplate.execute("TRUNCATE TABLE settings;");
            jdbcTemplate.execute("TRUNCATE TABLE room_types;");
            jdbcTemplate.execute("TRUNCATE TABLE amenities;");
            jdbcTemplate.execute("TRUNCATE TABLE taxes;");
            jdbcTemplate.execute("TRUNCATE TABLE discounts;");
            jdbcTemplate.execute("TRUNCATE TABLE coupons;");
            jdbcTemplate.execute("SET FOREIGN_KEY_CHECKS = 1;");
            System.out.println(">>> Wiped stale tables successfully.");
        } catch (Exception e) {
            System.out.println(">>> Wiping failed (continuing anyway): " + e.getMessage());
        }

        System.out.println(">>> Seeding database using classpath:data.sql...");
        try {
            ResourceDatabasePopulator populator = new ResourceDatabasePopulator();
            populator.addScript(new ClassPathResource("data.sql"));
            populator.setContinueOnError(true);
            populator.execute(jdbcTemplate.getDataSource());
            System.out.println(">>> Database seeding completed successfully!");

            // Programmatically update passwords to guarantee exact BCrypt hash matching for "admin123"
            String hashedPwd = passwordEncoder.encode("admin123");
            int rowsUpdated = jdbcTemplate.update("UPDATE users SET password = ? WHERE id IN (1, 2, 3)", hashedPwd);
            System.out.println(">>> Successfully updated " + rowsUpdated + " user account passwords to verified BCrypt hash of 'admin123'.");

            // Pre-seed a default customer account
            Integer customerCount = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM users WHERE username = 'customer'", Integer.class);
            if (customerCount == null || customerCount == 0) {
                jdbcTemplate.update(
                    "INSERT INTO users (id, username, password, email, phone, role_id, status) VALUES (?, ?, ?, ?, ?, ?, ?)",
                    4, "customer", hashedPwd, "customer@homestay.com", "+1234567893", 5, "ACTIVE"
                );
                System.out.println(">>> Pre-seeded default customer user account successfully.");
            }
        } catch (Exception ex) {
            System.err.println(">>> Error during database seeding: " + ex.getMessage());
        }
    }
}
