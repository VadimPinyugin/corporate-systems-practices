package ru.aks.library.api;

import java.util.List;

final class XmlResponseWriter {
    private static final String HEADER = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n";

    private XmlResponseWriter() { }

    static String categories(List<ApiCategory> categories) {
        StringBuilder xml = start("/xsl/categories.xsl").append("<categories>");
        for (ApiCategory category : categories) {
            xml.append(categoryElement(category));
        }
        return xml.append("</categories>").toString();
    }

    static String category(ApiCategory category) {
        return start("/xsl/category.xsl").append(categoryElement(category)).toString();
    }

    static String books(List<ApiBook> books) {
        StringBuilder xml = start("/xsl/books.xsl").append("<books>");
        for (ApiBook book : books) {
            xml.append(bookElement(book));
        }
        return xml.append("</books>").toString();
    }

    static String book(ApiBook book) {
        return start("/xsl/book.xsl").append(bookElement(book)).toString();
    }

    private static StringBuilder start(String stylesheet) {
        return new StringBuilder(HEADER)
                .append("<?xml-stylesheet type=\"text/xsl\" href=\"")
                .append(stylesheet)
                .append("\"?>\n");
    }

    private static String categoryElement(ApiCategory category) {
        return "<category><id>" + category.id() + "</id><name>" + escape(category.name())
                + "</name><description>" + escape(category.description()) + "</description></category>";
    }

    private static String bookElement(ApiBook book) {
        return "<book><id>" + book.id() + "</id><title>" + escape(book.title())
                + "</title><authorName>" + escape(book.authorName()) + "</authorName><isbn>"
                + escape(book.isbn()) + "</isbn><publishedYear>" + book.publishedYear()
                + "</publishedYear><categoryId>" + book.categoryId() + "</categoryId><categoryName>"
                + escape(book.categoryName()) + "</categoryName></book>";
    }

    private static String escape(String value) {
        return value.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                .replace("\"", "&quot;").replace("'", "&apos;");
    }
}
