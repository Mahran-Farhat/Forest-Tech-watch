package tn.foresttech.service;

import com.rometools.rome.feed.synd.*;
import com.rometools.rome.io.*;
import tn.foresttech.model.*;
import tn.foresttech.repository.*;
import org.jsoup.Jsoup;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.InputStream;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.*;
import java.util.Date;

@Service
public class FeedCollectorService {
    private final FeedSourceRepository sources;
    private final ArticleRepository articles;
    private final ContentCleanerService cleaner;
    private final ClassificationService classifier;

    public FeedCollectorService(FeedSourceRepository sources, ArticleRepository articles,
                                ContentCleanerService cleaner, ClassificationService classifier) {
        this.sources = sources; this.articles = articles; this.cleaner = cleaner; this.classifier = classifier;
    }

    @Transactional
    public int collectAll() {
        int added = 0;
        for (FeedSource source : sources.findByEnabledTrue()) {
            try {
                added += collect(source);
                source.setLastFetchedAt(Instant.now());
                sources.save(source);
            } catch (Exception ex) {
                System.err.println("RSS collection failed for " + source.getName() + ": " + ex.getMessage());
            }
        }
        return added;
    }

    private int collect(FeedSource source) throws Exception {
        URI uri = URI.create(source.getUrl());
        if (!("http".equalsIgnoreCase(uri.getScheme()) || "https".equalsIgnoreCase(uri.getScheme()))
                || uri.getHost() == null) throw new IllegalArgumentException("Only HTTP(S) feed URLs are accepted");

        URLConnection connection = uri.toURL().openConnection();
        connection.setConnectTimeout(7000);
        connection.setReadTimeout(12000);
        connection.setRequestProperty("User-Agent", "ForestTechWatch/1.0 (educational demo)");
        int added = 0;
        try (InputStream input = connection.getInputStream()) {
            SyndFeed feed = new SyndFeedInput().build(new XmlReader(input));
            for (SyndEntry entry : feed.getEntries()) {
                String link = entry.getLink();
                String title = cleaner.clean(entry.getTitle());
                if (link == null || title.isBlank() || articles.existsByUrl(link)) continue;

                String description = entry.getDescription() == null ? "" :
                        cleaner.clean(entry.getDescription().getValue());
                String content = description;
                if (entry.getContents() != null && !entry.getContents().isEmpty()) {
                    content = cleaner.clean(entry.getContents().get(0).getValue());
                }
                String hash = sha256((title + "|" + source.getName()).toLowerCase());
                if (articles.existsByContentHash(hash)) continue;

                Article article = new Article();
                article.setTitle(title);
                article.setDescription(description);
                article.setContent(content);
                article.setUrl(link);
                article.setSourceName(source.getName());
                article.setAuthor(entry.getAuthor());
                Date published = entry.getPublishedDate() != null ? entry.getPublishedDate() : entry.getUpdatedDate();
                article.setPublishedAt(published == null ? Instant.now() : published.toInstant());
                article.setCategory(classifier.classify(title + " " + description + " " + content));
                article.setContentHash(hash);
                if (entry.getEnclosures() != null && !entry.getEnclosures().isEmpty())
                    article.setImageUrl(entry.getEnclosures().get(0).getUrl());
                articles.save(article);
                added++;
            }
        }
        return added;
    }

    private String sha256(String input) throws Exception {
        byte[] bytes = MessageDigest.getInstance("SHA-256").digest(input.getBytes(StandardCharsets.UTF_8));
        StringBuilder result = new StringBuilder();
        for (byte b : bytes) result.append(String.format("%02x", b));
        return result.toString();
    }
}
