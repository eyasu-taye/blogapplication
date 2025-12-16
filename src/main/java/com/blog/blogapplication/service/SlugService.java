package com.blog.blogapplication.service;

import org.springframework.stereotype.Service;

@Service
public interface SlugService {
    String slugify(String input);
}
