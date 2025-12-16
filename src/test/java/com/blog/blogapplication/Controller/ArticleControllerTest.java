package com.blog.blogapplication.Controller;

import com.blog.blogapplication.model.Article;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArticleControllerTest {
    ArticleController controller;
    @BeforeEach
    void setUp(){
        controller = new ArticleController();
    }
    @Test
    void shouldReturnAllArticles(){
        assertEquals(3,controller.findAll().spliterator().getExactSizeIfKnown());

    }
    @Test
    void shouldFindArticleWithValidId(){
        Article acrticle = controller.findById(1);
        assertNotNull(acrticle);
    }
}