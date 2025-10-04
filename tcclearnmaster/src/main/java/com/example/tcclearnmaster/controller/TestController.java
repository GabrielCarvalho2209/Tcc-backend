package com.example.tcclearnmaster.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

@RestController
public class TestController {

    @Autowired
    private DataSource dataSource;

    @GetMapping("/test-connection")
    public String testConnection() {
        try (Connection conn = dataSource.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT DB_NAME() as banco")) {

            if (rs.next()) {
                String banco = rs.getString("banco");
                return "✅ CONECTADO - BANCO: " + banco;
            }
            return "❌ Sem resultado";
        } catch (Exception e) {
            return "❌ ERRO DE CONEXÃO: " + e.getMessage();
        }
    }

    @GetMapping("/test-simple")
    public String testSimple() {
        return "✅ Controller funcionando!";
    }
}
