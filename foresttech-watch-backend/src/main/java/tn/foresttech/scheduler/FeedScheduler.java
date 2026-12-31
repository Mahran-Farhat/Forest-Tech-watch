package tn.foresttech.scheduler;

import tn.foresttech.service.FeedCollectorService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class FeedScheduler {
    private final FeedCollectorService collector;
    @Value("${app.collection.enabled:false}")
    private boolean enabled;

    public FeedScheduler(FeedCollectorService collector) { this.collector = collector; }

    @Scheduled(fixedDelayString = "${app.collection.interval-ms:3600000}")
    public void scheduledCollection() {
        if (enabled) collector.collectAll();
    }
}
