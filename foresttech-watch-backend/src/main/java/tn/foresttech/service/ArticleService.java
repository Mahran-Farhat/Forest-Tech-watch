package tn.foresttech.service;

import tn.foresttech.model.Article;
import tn.foresttech.repository.ArticleRepository;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import java.time.Instant;

@Service
public class ArticleService {
    private final ArticleRepository repository;

    public ArticleService(ArticleRepository repository) {
        this.repository = repository;
    }

    public Page<Article> search(String keyword, String category, String source,
                                Instant from, Instant to, int page, int size) {
        Specification<Article> spec = (root, query, cb) -> cb.conjunction();

        if (keyword != null && !keyword.isBlank()) {
            String pattern = "%" + keyword.toLowerCase() + "%";
            spec = spec.and((root, query, cb) -> cb.or(
                cb.like(cb.lower(root.get("title")), pattern),
                cb.like(cb.lower(root.get("description")), pattern),
                cb.like(cb.lower(root.get("content")), pattern)
            ));
        }
        if (category != null && !category.isBlank())
            spec = spec.and((root, query, cb) -> cb.equal(root.get("category"), category));
        if (source != null && !source.isBlank())
            spec = spec.and((root, query, cb) -> cb.equal(root.get("sourceName"), source));
        if (from != null)
            spec = spec.and((root, query, cb) -> cb.greaterThanOrEqualTo(root.get("publishedAt"), from));
        if (to != null)
            spec = spec.and((root, query, cb) -> cb.lessThanOrEqualTo(root.get("publishedAt"), to));

        Pageable pageable = PageRequest.of(Math.max(page, 0), Math.min(Math.max(size, 1), 100),
                Sort.by(Sort.Direction.DESC, "publishedAt"));
        return repository.findAll(spec, pageable);
    }

    public Article get(Long id) {
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Article not found: " + id));
    }

    public java.util.List<Article> latest() { return repository.findTop8ByOrderByPublishedAtDesc(); }
    public long count() { return repository.count(); }
    public long countByCategory(String category) { return repository.countByCategory(category); }
    public java.util.List<String> categories() {
        return repository.findAll().stream().map(Article::getCategory).distinct().sorted().toList();
    }
    public java.util.List<String> sources() {
        return repository.findAll().stream().map(Article::getSourceName).filter(s -> s != null).distinct().sorted().toList();
    }
}
