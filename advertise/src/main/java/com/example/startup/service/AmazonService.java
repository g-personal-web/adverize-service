package com.example.advertize.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AmazonService {

    private static final long CACHE_TTL_SECONDS = 300; // 5 minutes

    private final ObjectMapper mapper = new ObjectMapper();
    private final StringRedisTemplate redis;

    public AmazonService(StringRedisTemplate redis) {
        this.redis = redis;
    }

    private boolean paapiEnabled() {
        String v = System.getenv("PAAPI_ENABLED");
        return v != null && (v.equalsIgnoreCase("1") || v.equalsIgnoreCase("true"));
    }

    public Map<String, Object> searchItems(String q) {
        String key = "search:" + q;
        Map<String,Object> cached = readCacheAsMap(key);
        if (cached != null) return cached;

        if (paapiEnabled()) {
            Map<String,Object> resp = Map.of("error","PA-API integration enabled but not implemented","doc","/docs/amazon_integration.md");
            writeCache(key, resp);
            return resp;
        }

        // Mock response for development/demo
        Map<String,Object> item = new HashMap<>();
        item.put("asin","B000EXAMPLE");
        item.put("title","Example Product for: " + q);
        item.put("image","https://via.placeholder.com/300x300.png?text=Example");
        item.put("price","$19.99");
        item.put("detailUrl","https://www.amazon.com/dp/B000EXAMPLE?tag=yourtag-20");

        Map<String,Object> resp = new HashMap<>();
        resp.put("query", q);
        resp.put("results", List.of(item));
        resp.put("source","mock");

        writeCache(key, resp);
        return resp;
    }

    public Map<String, Object> getItem(String asin) {
        String key = "item:" + asin;
        Map<String,Object> cached = readCacheAsMap(key);
        if (cached != null) return cached;

        if (paapiEnabled()) {
            Map<String,Object> resp = Map.of("error","PA-API integration enabled but not implemented","doc","/docs/amazon_integration.md");
            writeCache(key, resp);
            return resp;
        }

        Map<String,Object> detail = new HashMap<>();
        detail.put("asin", asin);
        detail.put("title", "Example Product " + asin);
        detail.put("description", "This is a stubbed product detail. Replace with PA-API data.");
        detail.put("images", List.of("https://via.placeholder.com/600x400.png?text="+asin));
        detail.put("price", "$19.99");
        detail.put("detailUrl", "https://www.amazon.com/dp/"+asin+"?tag=yourtag-20");
        detail.put("source","mock");

        writeCache(key, detail);
        return detail;
    }

    private Map<String,Object> readCacheAsMap(String key) {
        try {
            String s = redis.opsForValue().get(key);
            if (s == null) return null;
            return mapper.readValue(s, new TypeReference<Map<String,Object>>(){});
        } catch (Exception e) {
            // swallow and treat as cache miss
            return null;
        }
    }

    private void writeCache(String key, Object value) {
        try {
            String s = mapper.writeValueAsString(value);
            redis.opsForValue().set(key, s, Duration.ofSeconds(CACHE_TTL_SECONDS));
        } catch (Exception e) {
            // ignore cache write failures
        }
    }
}
