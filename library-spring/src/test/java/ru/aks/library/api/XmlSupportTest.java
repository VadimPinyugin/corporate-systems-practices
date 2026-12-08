package ru.aks.library.api;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class XmlSupportTest {
    @Test
    void createsXmlWithStylesheetInstructionAndEscapedData() {
        String xml = XmlResponseWriter.books(List.of(
                new ApiBook(7L, "A & B", "Автор", "123", 2024, 2L, "Тест")));

        assertTrue(xml.startsWith("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n<?xml-stylesheet"));
        assertTrue(xml.contains("href=\"/xsl/books.xsl\""));
        assertTrue(xml.contains("<title>A &amp; B</title>"));
    }

    @Test
    void readsXmlBookPayload() {
        BookPayload payload = XmlPayloadReader.book("""
                <book><title>Книга</title><authorName>Автор</authorName><isbn>123</isbn>
                <publishedYear>2020</publishedYear><categoryId>3</categoryId></book>
                """);

        assertEquals("Книга", payload.title());
        assertEquals(2020, payload.publishedYear());
        assertEquals(3L, payload.categoryId());
    }
}
