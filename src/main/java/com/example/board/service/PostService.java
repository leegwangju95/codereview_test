package com.example.board.service;

import com.example.board.model.Post;
import com.example.board.model.User;
import com.example.board.repository.PostRepository;
import com.example.board.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService {

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private UserRepository userRepository;

    public Post save(Post post) {
        return postRepository.save(post);
    }

    public List<Post> findAll() {
        return postRepository.findAll();
    }

    public Post findById(Long id) {
        return postRepository.findById(id).orElse(null); // 🟡 null 반환
    }

    // 🔴 N+1 쿼리 문제
    public String getAuthorName(Long authorId) {
        User user = userRepository.findById(authorId).orElse(null);
        if (user != null) {
            return user.username; // 🔴 public 필드 직접 접근
        }
        return "Unknown";
    }

    // 🔴 비효율적인 문자열 연결
    public String generateReport() {
        List<Post> posts = findAll();
        String report = ""; // 🔴 StringBuilder 미사용

        for (Post post : posts) {
            report += "Title: " + post.getTitle() + "\n"; // 🔴 매번 새 String 객체 생성
            report += "Author: " + getAuthorName(post.getAuthorId()) + "\n";
            report += "Views: " + post.getViewCount() + "\n\n";
        }

        return report;
    }
}
