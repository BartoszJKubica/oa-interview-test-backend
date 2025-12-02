package net.openathens.journal.persistence;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

import java.util.List;

import org.junit.jupiter.api.Test;

import net.openathens.journal.types.transfer.JournalTO;

class InMemoryDBTest {

    InMemoryDB target;

    @Test
    void happyPath() {
        target = new InMemoryDB();

        List<JournalTO> journalTOS = target.fetchAll();

        assertThat(journalTOS.size(), is(3));
        assertThat(journalTOS.getFirst().getAuthor(), is("Dr. Sarah Thompson"));
    }

    //TODO: exceptional cases
}