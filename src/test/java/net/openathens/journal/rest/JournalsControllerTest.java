package net.openathens.journal.rest;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

@SpringBootTest
@AutoConfigureMockMvc
class JournalsControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void happyPath() throws Exception {
        MvcResult mvcResult =
            mockMvc.perform(get("/api/v1/articles-fetch/all")).andExpect(status().isOk()).andReturn();

        String content = mvcResult.getResponse().getContentAsString();

        System.out.println(content);
        assertTrue(content.contains("author"));
        assertTrue(content.contains("Dr. Sarah Thompson"));
        assertTrue(content.contains("2022-06-30T11:41:20"));
    }
}