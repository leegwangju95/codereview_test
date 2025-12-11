package com.example.board.service;

import com.example.board.model.User;
import com.example.board.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // 🔴 비밀번호 해싱 없음
    public User save(User user) {
        // 🔴 중복 체크 없음
        return userRepository.save(user);
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public User findById(Long id) {
        // 🔴 Optional 처리 없음
        return userRepository.findById(id).get(); // 🔴 NoSuchElementException 가능
    }

    public void delete(Long id) {
        userRepository.deleteById(id);
    }

    // 🔴 메모리 누수 위험
    private static List<User> cache; // 🔴 static 변수에 계속 쌓임

    public List<User> getCachedUsers() {
        if (cache == null) {
            cache = findAll();
        }
        return cache; // 🔴 캐시 무효화 없음
    }
}
