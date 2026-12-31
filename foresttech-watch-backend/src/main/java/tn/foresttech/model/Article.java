package tn.foresttech.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "articles", indexes = {
    @Index(name = "idx_article_published", columnList = "publishedAt"),
    @Index(name = "idx_article_category", columnList = "category")
})
public class Article {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 1000)
    private String title;
    @Column(length = 4000)
    private String description;
    @Column(columnDefinition = "TEXT")
    private String content;
    @Column(nullable = false, length = 2000, unique = true)
    private String url;
    private String author;
    private String imageUrl;
    private String category = "General";
    private String sourceName;
    private Instant publishedAt;
    private Instant collectedAt = Instant.now();
    @Column(length = 64, unique = true)
    private String contentHash;

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getSourceName() { return sourceName; }
    public void setSourceName(String sourceName) { this.sourceName = sourceName; }
    public Instant getPublishedAt() { return publishedAt; }
    public void setPublishedAt(Instant publishedAt) { this.publishedAt = publishedAt; }
    public Instant getCollectedAt() { return collectedAt; }
    public void setCollectedAt(Instant collectedAt) { this.collectedAt = collectedAt; }
    public String getContentHash() { return contentHash; }
    public void setContentHash(String contentHash) { this.contentHash = contentHash; }
}
