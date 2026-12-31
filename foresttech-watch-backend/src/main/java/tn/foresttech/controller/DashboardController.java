package tn.foresttech.controller;

import tn.foresttech.repository.ArticleRepository;
import tn.foresttech.repository.FeedSourceRepository;
import tn.foresttech.service.ArticleService;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {
    private final ArticleService articles;
    private final ArticleRepository articleRepository;
    private final FeedSourceRepository sources;

    public DashboardController(ArticleService articles, ArticleRepository articleRepository, FeedSourceRepository sources) {
        this.articles = articles; this.articleRepository = articleRepository; this.sources = sources;
    }

    @GetMapping("/stats")
    public Map<String, Object> stats() {
        Map<String, Long> byCategory = new TreeMap<>();
        for (String category : articles.categories()) byCategory.put(category, articles.countByCategory(category));
        return Map.of(
            "totalArticles", articles.count(),
            "totalSources", sources.count(),
            "activeSources", sources.findByEnabledTrue().size(),
            "byCategory", byCategory,
            "latestArticles", articles.latest()
        );
    }
}
