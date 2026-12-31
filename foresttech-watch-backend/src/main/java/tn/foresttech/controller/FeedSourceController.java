package tn.foresttech.controller;

import jakarta.validation.Valid;
import tn.foresttech.model.FeedSource;
import tn.foresttech.repository.FeedSourceRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/sources")
public class FeedSourceController {
    private final FeedSourceRepository repository;
    public FeedSourceController(FeedSourceRepository repository) { this.repository = repository; }

    @GetMapping public List<FeedSource> all() { return repository.findAll(); }
    @PostMapping public FeedSource create(@Valid @RequestBody FeedSource source) { source.setLastFetchedAt(null); return repository.save(source); }
    @PutMapping("/{id}") public FeedSource update(@PathVariable Long id, @Valid @RequestBody FeedSource input) {
        FeedSource source = repository.findById(id).orElseThrow();
        source.setName(input.getName()); source.setUrl(input.getUrl());
        source.setDescription(input.getDescription()); source.setEnabled(input.isEnabled());
        return repository.save(source);
    }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { repository.deleteById(id); }
}
