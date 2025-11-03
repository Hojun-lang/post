package com.ohgiraffers.noticeboard.controller;

import com.ohgiraffers.noticeboard.dto.RequestPost;
import com.ohgiraffers.noticeboard.dto.ResponsePost;
import com.ohgiraffers.noticeboard.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/noticeboard")
public class PostController {


    private final PostService postService;

    @Autowired
    public PostController(PostService postService) {
        this.postService = postService;
    }

    @PostMapping("/create")
    public ResponsePost createPost(@RequestBody RequestPost requestPost) {
        return postService.createPost(requestPost);
    }


}
