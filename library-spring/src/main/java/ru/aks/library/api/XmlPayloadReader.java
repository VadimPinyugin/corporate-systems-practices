package ru.aks.library.api;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.xml.sax.InputSource;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.StringReader;

final class XmlPayloadReader {
    private XmlPayloadReader() { }

    static CategoryPayload category(String xml) {
        Element root = root(xml, "category");
        return new CategoryPayload(value(root, "name"), value(root, "description"));
    }

    static BookPayload book(String xml) {
        Element root = root(xml, "book");
        try {
            return new BookPayload(value(root, "title"), value(root, "authorName"), value(root, "isbn"),
                    Integer.valueOf(value(root, "publishedYear")), Long.valueOf(value(root, "categoryId")));
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Поля publishedYear и categoryId должны быть числами");
        }
    }

    private static Element root(String xml, String expectedName) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
            factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            factory.setExpandEntityReferences(false);
            Document document = factory.newDocumentBuilder().parse(new InputSource(new StringReader(xml)));
            Element root = document.getDocumentElement();
            if (!expectedName.equals(root.getTagName())) {
                throw new IllegalArgumentException("Корневым элементом должен быть <" + expectedName + ">");
            }
            return root;
        } catch (IllegalArgumentException exception) {
            throw exception;
        } catch (Exception exception) {
            throw new IllegalArgumentException("Некорректный XML-документ");
        }
    }

    private static String value(Element root, String name) {
        var nodes = root.getElementsByTagName(name);
        if (nodes.getLength() != 1 || nodes.item(0).getTextContent().isBlank()) {
            throw new IllegalArgumentException("Элемент <" + name + "> обязателен");
        }
        return nodes.item(0).getTextContent().trim();
    }
}
