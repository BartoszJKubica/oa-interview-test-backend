package net.openathens.journal.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.openathens.journal.persistence.InMemoryDB;
import net.openathens.journal.types.rest.JournalResponse;
import net.openathens.journal.types.rest.JournalResponseList;
import net.openathens.journal.types.transfer.JournalTO;

public class ArticlesDO {

    Logger logger = LoggerFactory.getLogger(InMemoryDB.class);

    private static final String API_KEY = "abc123";

    private final InMemoryDB db = new InMemoryDB();

    public JournalResponseList getAllArticles() {

        List<JournalResponse> transformed = new ArrayList<>();
        logger.info("Using '" + API_KEY + "' to get data from database...");
        for (JournalTO each : db.fetchAll()) {

            JournalResponse temp = new JournalResponse();
            temp.text = each.getText();
            temp.setAuthor(each.getAuthor());
            temp.setPublicationDate(each.getPublicationDate());

            transformed.add(temp);
        }

        return new JournalResponseList(transformed);
    }

    public JournalResponseList searchArticleByBody(String stringToSearch) {
        List<JournalResponse> transformed = new ArrayList<>();

        logger.info("Using '" + API_KEY + "' to get data from database...");

        logger.info("Search for '" + stringToSearch + "' in the database...");
        for (JournalTO each : db.fetchAll()) {

            if (each.getText().contains(stringToSearch)) {
                logger.info("Found '" + stringToSearch + "' in the database...");
                JournalResponse temp = new JournalResponse();
                temp.text = each.getText();
                temp.setAuthor(each.getAuthor());
                temp.setPublicationDate(each.getPublicationDate());

                transformed.add(temp);
            }
        }

        return new JournalResponseList(transformed);
    }
}
