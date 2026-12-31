package tn.foresttech.service;

import org.springframework.stereotype.Service;
import java.util.Map;

@Service
public class ClassificationService {
    private final Map<String, String[]> rules = Map.of(
        "Forest Fires", new String[]{"wildfire", "forest fire", "burned area", "fire danger", "incendie"},
        "Biodiversity", new String[]{"biodiversity", "species", "wildlife", "habitat", "fauna", "flora"},
        "Remote Sensing", new String[]{"satellite", "sentinel", "landsat", "remote sensing", "earth observation"},
        "Climate Change", new String[]{"climate", "drought", "warming", "temperature", "precipitation"},
        "IoT & Sensors", new String[]{"sensor", "internet of things", "iot", "monitoring station"},
        "Forest Management", new String[]{"forestry", "forest management", "reforestation", "conservation"}
    );

    public String classify(String text) {
        String value = text == null ? "" : text.toLowerCase();
        for (var entry : rules.entrySet()) {
            for (String keyword : entry.getValue()) {
                if (value.contains(keyword)) return entry.getKey();
            }
        }
        return "General";
    }
}
