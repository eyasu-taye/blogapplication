package com.blog.blogapplication.Controller;

import com.blog.blogapplication.Repository.ArticleRepository;
import com.blog.blogapplication.model.Article;
import jdk.jfr.Frequency;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/articles")
public class ArticleController {
    private final ArticleRepository articleRepository;

    public ArticleController(ArticleRepository articleRepository) {
//            this.articleRepository = new ArticleRepository();
        this.articleRepository = articleRepository;
    }

    @GetMapping
    public List<Article> findAll(){
        return articleRepository.findAll();
    }

    @GetMapping("/{id}")
    public Article findById(@PathVariable Integer id){
        return articleRepository.findById(id);
    }
}
