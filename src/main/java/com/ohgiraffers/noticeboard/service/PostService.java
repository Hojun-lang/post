package com.ohgiraffers.noticeboard.service;

import com.ohgiraffers.noticeboard.dto.RequestPost;
import com.ohgiraffers.noticeboard.dto.ResponsePost;
import com.ohgiraffers.noticeboard.model.Post;
import com.ohgiraffers.noticeboard.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PostService {

    private final PostRepository postRepository;

    @Autowired
    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    @Transactional
    public ResponsePost createPost(RequestPost requestPost) {
        System.out.println("dd");
        Post post = new Post(requestPost.title, requestPost.content, requestPost.writer);
        Post savedPost = postRepository.save(post);
        System.out.println("ss");
        return new ResponsePost(savedPost.getId(),
                savedPost.getTitle(),
                savedPost.getContent(),
                savedPost.getWriter());
    }
}
