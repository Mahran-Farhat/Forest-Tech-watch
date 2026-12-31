package tn.foresttech.service;

import org.jsoup.Jsoup;
import org.springframework.stereotype.Service;

@Service
public class ContentCleanerService {
    public String clean(String html) {
        if (html == null || html.isBlank()) return "";
        return Jsoup.parse(html).text().replaceAll("\\s+", " ").trim();
    }
}
