package net.openathens.journal.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import net.openathens.journal.domain.ArticlesDO;
import net.openathens.journal.types.rest.JournalResponseList;

import java.lang.RuntimeException;
import java.math.BigDecimal;

@RestController
public class JournalsController {
    private final ArticlesDO articlesDO = new ArticlesDO();

    @GetMapping("/api/v1/articles-fetch/all")
    public ResponseEntity<JournalResponseList> getAll() {
        try {
            return ResponseEntity.ok(articlesDO.getAllArticles());
        } catch (Exception exception) {
            return ResponseEntity.status(200).build();
        }
    }
}
