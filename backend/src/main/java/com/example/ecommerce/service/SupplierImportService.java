package com.example.ecommerce.service;

import com.example.ecommerce.model.Product;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.math.BigDecimal;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class SupplierImportService {

    private final HttpClient http = HttpClient.newHttpClient();

    /**
     * Fetches a supplier product page and attempts to map common meta tags to a Product.
     * This is a lightweight prototype: it looks for Open Graph tags and common price meta.
     */
    public Optional<Product> fetchProductFromUrl(String url) {
        try {
            HttpRequest req = HttpRequest.newBuilder().uri(URI.create(url)).GET().build();
            HttpResponse<String> resp = http.send(req, HttpResponse.BodyHandlers.ofString());
            String body = resp.body();

            String title = extractMeta(body, "og:title").or(() -> extractMeta(body, "twitter:title")).orElse("Imported product");
            String desc = extractMeta(body, "og:description").or(() -> extractMeta(body, "description")).orElse("");
            String image = extractMeta(body, "og:image").or(() -> extractMeta(body, "twitter:image")).orElse("");
            String priceStr = extractMeta(body, "product:price:amount").or(() -> extractPriceFromBody(body)).orElse("0");
            String currency = extractMeta(body, "product:price:currency").orElse("USD");

            BigDecimal price = BigDecimal.ZERO;
            try { price = new BigDecimal(priceStr.replaceAll("[^0-9.\\-]","")); } catch (Exception ignored) {}

            Product p = new Product();
            p.setTitle(title);
            p.setDescription(desc);
            p.setImageUrl(image);
            p.setPrice(price);
            p.setCurrency(currency);
            p.setInventory(0);
            return Optional.of(p);
        } catch (IOException | InterruptedException e) {
            return Optional.empty();
        }
    }

    private Optional<String> extractMeta(String html, String key) {
        // match meta property="og:title" content="..." or name="description"
        Pattern p = Pattern.compile("<meta[^>]+(?:(property|name)=[\'\"]" + Pattern.quote(key) + "[\'\"][^>]*content=[\'\"]([^\"']+)[\'\"][^>]*>|content=[\'\"]([^\"']+)[\'\"][^>]*(?:(property|name)=[\'\"]" + Pattern.quote(key) + "[\'\"]))", Pattern.CASE_INSENSITIVE);
        Matcher m = p.matcher(html);
        if (m.find()) {
            for (int i = 2; i <= 3; i++) {
                if (m.group(i) != null) return Optional.of(m.group(i));
            }
        }
        return Optional.empty();
    }

    private Optional<String> extractPriceFromBody(String html) {
        // naive search for $ followed by digits
        Pattern p = Pattern.compile("\\$\\s*([0-9]+(?:\\.[0-9]{1,2})?)");
        Matcher m = p.matcher(html);
        if (m.find()) return Optional.of(m.group(1));
        return Optional.empty();
    }
}
