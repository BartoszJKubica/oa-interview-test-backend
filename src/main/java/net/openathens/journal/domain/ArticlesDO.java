package net.openathens.journal.domain;

import java.util.ArrayList;
import java.util.List;

import net.openathens.journal.persistence.InMemoryDB;
import net.openathens.journal.types.rest.JournalResponse;
import net.openathens.journal.types.rest.JournalResponseList;
import net.openathens.journal.types.transfer.JournalTO;

public class ArticlesDO {

    private static final String API_KEY = "abc123";

    private final InMemoryDB db = new InMemoryDB();

    public JournalResponseList getAllArticles() {

        List<JournalResponse> transformed = new ArrayList<>();
        for (JournalTO each : db.fetchAll()) {

            JournalResponse temp = new JournalResponse();
            temp.text = each.getText();
            temp.setAuthor(each.getAuthor());
            temp.setPublicationDate(each.getPublicationDate());

            transformed.add(temp);
        }

        return new JournalResponseList(transformed);
    }
}
