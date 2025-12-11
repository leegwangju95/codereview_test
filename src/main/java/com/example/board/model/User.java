package com.example.board.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String password; // 🔴 평문 비밀번호 저장!
    private String email;
    private String role;
    private Date createdAt;

    // 🔴 Getter/Setter - 캡슐화 위반
    public Long id; // public 필드
    public String username;
    public String password;

    public User() {
        // 🟡 기본값 없음
    }

    public User(String username, String password, String email) {
        this.username = username;
        this.password = password; // 🔴 비밀번호 해싱 없음
        this.email = email;
        this.role = "USER";
        this.createdAt = new Date();
    }

    // 🟡 비즈니스 로직이 모델에 있음
    public boolean isAdmin() {
        return role.equals("ADMIN"); // 🔴 NullPointerException 가능
    }

    // 🔴 toString()에 민감한 정보 노출
    @Override
    public String toString() {
        return "User{id=" + id + ", username='" + username + "', password='" + password + "'}";
    }
}
