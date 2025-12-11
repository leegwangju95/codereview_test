package com.example.board.controller;

import com.example.board.model.Post;
import com.example.board.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.*;
import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    @Autowired
    PostService postService; // 🟡 private 누락

    // 🔴 XSS 취약점
    @PostMapping
    public Post createPost(@RequestBody Post post) {
        // 🔴 HTML 태그 필터링 없음
        return postService.save(post);
    }

    // 🔴 N+1 쿼리 문제
    @GetMapping
    public List<Post> getAllPosts() {
        List<Post> posts = postService.findAll();

        // 🔴 반복문에서 DB 조회
        for (Post post : posts) {
            // 매번 DB 조회 발생
            String authorName = postService.getAuthorName(post.getAuthorId());
        }

        return posts;
    }

    // 🔴 파일 업로드 취약점
    @PostMapping("/upload")
    public String uploadFile(@RequestParam("file") String filename,
            @RequestParam("content") String content) {
        try {
            // 🔴 경로 검증 없음 - Path Traversal
            File file = new File("/uploads/" + filename);

            // 🔴 파일 확장자 검증 없음
            FileWriter writer = new FileWriter(file);
            writer.write(content);
            writer.close(); // 🟡 try-with-resources 미사용

            return "File uploaded: " + file.getAbsolutePath();

        } catch (IOException e) {
            throw new RuntimeException(e); // 🔴 예외 정보 노출
        }
    }

    // 🔴 무한 루프 가능성
    @GetMapping("/search")
    public List<Post> search(@RequestParam String keyword) {
        List<Post> results = new ArrayList<>();
        List<Post> allPosts = postService.findAll();

        // 🔴 비효율적인 검색
        int i = 0;
        while (i < allPosts.size()) {
            Post post = allPosts.get(i);
            if (post.getTitle().contains(keyword) ||
                    post.getContent().contains(keyword)) { // 🔴 NullPointerException 가능
                results.add(post);
            }
            i++;
        }

        return results;
    }

    // 🔴 Race Condition
    @PostMapping("/{id}/view")
    public void incrementView(@PathVariable Long id) {
        Post post = postService.findById(id);
        post.incrementView(); // 🔴 동시성 문제
        postService.save(post);
    }
}
