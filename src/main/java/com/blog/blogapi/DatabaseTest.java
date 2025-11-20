package com.blog.blogapi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class DatabaseTest implements CommandLineRunner {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public void run(String... args) throws Exception {
        try {
            Integer result = jdbcTemplate.queryForObject("SELECT 1", Integer.class);
            System.out.println("✅ Connexion Supabase OK ! Résultat = " + result);
        } catch (Exception e) {
            System.out.println("❌ ERREUR : Impossible de se connecter à Supabase !");
            e.printStackTrace();
        }
    }
}
