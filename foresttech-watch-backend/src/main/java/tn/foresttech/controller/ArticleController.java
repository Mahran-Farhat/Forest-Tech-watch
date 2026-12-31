package tn.foresttech.controller;

import tn.foresttech.model.Article;
import tn.foresttech.service.ArticleService;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.Map;

@RestController
@RequestMapping("/api/articles")
public class ArticleController {
    private final ArticleService service;
    public ArticleController(ArticleService service) { this.service = service; }

    @GetMapping
    public Page<Article> search(
        @RequestParam(required=false) String keyword,
        @RequestParam(required=false) String category,
        @RequestParam(required=false) String source,
        @RequestParam(required=false) @DateTimeFormat(iso=DateTimeFormat.ISO.DATE_TIME) Instant from,
        @RequestParam(required=false) @DateTimeFormat(iso=DateTimeFormat.ISO.DATE_TIME) Instant to,
        @RequestParam(defaultValue="0") int page,
        @RequestParam(defaultValue="12") int size) {
        return service.search(keyword, category, source, from, to, page, size);
    }

    @GetMapping("/{id}") public Article get(@PathVariable Long id) { return service.get(id); }

    @GetMapping("/meta/categories") public java.util.List<String> categories() { return service.categories(); }
    @GetMapping("/meta/sources") public java.util.List<String> sources() { return service.sources(); }
}
