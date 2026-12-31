package tn.foresttech.config;

import tn.foresttech.model.*;
import tn.foresttech.repository.*;
import tn.foresttech.service.ClassificationService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner initialize(FeedSourceRepository sources, ArticleRepository articles,
                                 ClassificationService classifier) {
        return args -> {
            if (sources.count() == 0) {
                saveSource(sources, "ScienceDaily – Forests", "https://www.sciencedaily.com/rss/earth_climate/forests.xml",
                        "Research news about forests and forestry.");
                saveSource(sources, "NASA Earth Observatory", "https://earthobservatory.nasa.gov/feeds/earth-observatory.rss",
                        "Earth observation stories and satellite imagery.");
            }
            if (articles.count() == 0) {
                sample(articles, classifier, "How satellite imagery helps monitor forest change",
                    "Earth observation and remote sensing technologies help researchers monitor forest cover and land-use changes.",
                    "Remote Sensing", "Demo Research Bulletin", "https://example.org/demo/satellite-forest-monitoring", 1);
                sample(articles, classifier, "New approaches to forest fire early warning",
                    "Researchers are exploring wildfire risk monitoring, weather observations and forest fire detection systems.",
                    "Forest Fires", "Demo Forestry News", "https://example.org/demo/forest-fire-warning", 2);
                sample(articles, classifier, "Biodiversity monitoring with camera traps",
                    "Camera traps and digital observation tools support wildlife and biodiversity monitoring in forest habitats.",
                    "Biodiversity", "Demo Ecology Journal", "https://example.org/demo/biodiversity-camera-traps", 3);
                sample(articles, classifier, "IoT sensors for forest microclimate monitoring",
                    "Connected sensors can collect temperature, humidity and soil moisture data for environmental monitoring.",
                    "IoT & Sensors", "Demo Smart Forest", "https://example.org/demo/iot-forest-sensors", 4);
                sample(articles, classifier, "Forest restoration and climate resilience",
                    "Forest management and reforestation projects can improve ecosystem resilience under climate change.",
                    "Climate Change", "Demo Climate Review", "https://example.org/demo/forest-restoration", 5);
                sample(articles, classifier, "Sustainable forestry and ecosystem conservation",
                    "Sustainable forest management combines conservation, monitoring and responsible use of forest resources.",
                    "Forest Management", "Demo Forestry Review", "https://example.org/demo/sustainable-forestry", 6);
            }
        };
    }

    private void saveSource(FeedSourceRepository repo, String name, String url, String description) {
        FeedSource s = new FeedSource(); s.setName(name); s.setUrl(url); s.setDescription(description); s.setEnabled(true); repo.save(s);
    }

    private void sample(ArticleRepository repo, ClassificationService classifier, String title, String description,
                        String category, String source, String url, int daysAgo) {
        Article a = new Article(); a.setTitle(title); a.setDescription(description); a.setContent(description);
        a.setCategory(category); a.setSourceName(source); a.setUrl(url);
        a.setPublishedAt(Instant.now().minus(daysAgo, ChronoUnit.DAYS));
        a.setCollectedAt(Instant.now());
        a.setContentHash("demo-" + daysAgo + "-" + Integer.toString(title.hashCode()).replace("-", "x"));
        repo.save(a);
    }
}
