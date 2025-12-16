package com.blog.blogapplication.service;

public class SimpleSlugService implements SlugService {
    public String slugify(String input) {
        return input.
                toLowerCase()
                .replaceAll("[^a-zA-Z0-9]", "")
                .replaceAll("-", "-");
    }

}
