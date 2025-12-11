package com.example.board.controller;

import com.example.board.model.User;
import com.example.board.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    private Connection conn; // 🔴 연결 누수 위험

    // 🔴 SQL Injection 취약점
    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password) {
        try {
            conn = DriverManager.getConnection("jdbc:h2:mem:testdb", "sa", "");
            Statement stmt = conn.createStatement();

            // 🔴 SQL Injection!
            String sql = "SELECT * FROM users WHERE username='" + username +
                    "' AND password='" + password + "'";
            ResultSet rs = stmt.executeQuery(sql);

            if (rs.next()) {
                return "Login successful!"; // 🟡 토큰 없음
            }
            return "Login failed";

        } catch (Exception e) {
            e.printStackTrace(); // 🔴 스택 트레이스 노출
            return "Error: " + e.getMessage(); // 🔴 에러 정보 노출
        }
        // 🔴 리소스 해제 안됨 (finally 블록 없음)
    }

    // 🔴 인증 없이 모든 사용자 조회
    @GetMapping("/all")
    public List<User> getAllUsers() {
        return userService.findAll(); // 🔴 비밀번호 포함 반환
    }

    // 🔴 Path Traversal 취약점
    @GetMapping("/profile/{userId}")
    public User getProfile(@PathVariable String userId) {
        // 🔴 입력 검증 없음
        Long id = Long.parseLong(userId); // 🔴 NumberFormatException 가능
        return userService.findById(id);
    }

    // 🔴 Mass Assignment 취약점
    @PostMapping("/register")
    public User register(@RequestBody User user) {
        // 🔴 role 필드를 클라이언트가 조작 가능
        return userService.save(user);
    }

    // 🔴 IDOR (Insecure Direct Object Reference)
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        // 🔴 권한 체크 없음
        userService.delete(id);
        return "Deleted";
    }
}
