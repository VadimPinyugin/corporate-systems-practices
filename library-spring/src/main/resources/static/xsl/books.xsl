<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
    <xsl:output method="html" encoding="UTF-8"/>
    <xsl:template match="/">
        <html lang="ru"><head><title>REST API — книги</title><link rel="stylesheet" href="/assets/app.css"/></head><body>
        <header><a href="/">Библиотечный каталог</a><nav><a class="active" href="/api/books?format=xml">Книги XML</a><a href="/api/categories?format=xml">Категории XML</a><a href="/api/books?format=json">JSON</a></nav></header>
        <main><h1>Книги REST API</h1><p>XML-ответ преобразован браузером с помощью XSL.</p>
        <section class="panel"><table><thead><tr><th>Название</th><th>Автор</th><th>ISBN</th><th>Год</th><th>Категория</th></tr></thead><tbody>
        <xsl:for-each select="books/book"><tr><td><a><xsl:attribute name="href">/api/books/<xsl:value-of select="id"/>?format=xml</xsl:attribute><xsl:value-of select="title"/></a></td><td><xsl:value-of select="authorName"/></td><td><xsl:value-of select="isbn"/></td><td><xsl:value-of select="publishedYear"/></td><td><a><xsl:attribute name="href">/api/categories/<xsl:value-of select="categoryId"/>?format=xml</xsl:attribute><xsl:value-of select="categoryName"/></a></td></tr></xsl:for-each>
        </tbody></table></section></main></body></html>
    </xsl:template>
</xsl:stylesheet>
