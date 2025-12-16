package com.blog.blogapplication.Repository;

import com.blog.blogapplication.model.Article;
import com.blog.blogapplication.service.SimpleSlugService;
import com.blog.blogapplication.service.SlugService;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ArticleRepository {
    private final SlugService slugService;
    private final List<Article> articles;
    public ArticleRepository(SlugService slugService){
        this.slugService = slugService;
//        this.slugService = new SimpleSlugService();
        articles = List.of(
                new Article(1,"Hello", slugService.slugify("Welcome to my Blog"), LocalDateTime.now()),
                new Article(2, "Spring DI", slugService.slugify("Spring Demo DI"), LocalDateTime.now()),
                new Article(3, "Spring MVC", slugService.slugify("Spring MVC DI"), LocalDateTime.now())
        );
    }
    public List<Article> findAll(){
        return articles;
    }
    public Article findById(Integer id){
        return articles.stream().filter(article -> article.id().equals(id)).findFirst().orElse(null);
    }
}
