package tn.foresttech.controller;

import tn.foresttech.service.FeedCollectorService;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/ingestion")
public class IngestionController {
    private final FeedCollectorService collector;
    public IngestionController(FeedCollectorService collector) { this.collector = collector; }

    @PostMapping("/run")
    public Map<String, Object> run() {
        int imported = collector.collectAll();
        return Map.of("message", "Collection completed", "importedArticles", imported);
    }
}
