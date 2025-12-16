package com.blog.blogapplication.model;

import java.time.LocalDateTime;

public record Article(
        Integer id,
        String title,
        String slug,
        LocalDateTime publishedOn){

}
