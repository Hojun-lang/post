package com.ohgiraffers.noticeboard.dto;

public class ResponsePost {

    public Long id;
    public String title;
    public String content;
    public String writer;

    public ResponsePost(Long id, String title, String content, String writer) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.writer = writer;
    }

    public ResponsePost(long id, String title, String content) {
        this.id = id;
        this.title = title;
        this.content = content;
    }


}
