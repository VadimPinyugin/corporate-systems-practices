<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
    <xsl:output method="html" encoding="UTF-8"/>
    <xsl:template match="/">
        <html lang="ru"><head><title>REST API — книга</title><link rel="stylesheet" href="/assets/app.css"/></head><body>
        <header><a href="/">Библиотечный каталог</a><nav><a href="/api/books?format=xml">Все книги XML</a><a href="/api/categories?format=xml">Категории XML</a></nav></header>
        <main><h1><xsl:value-of select="book/title"/></h1><section class="panel"><dl><dt>Автор</dt><dd><xsl:value-of select="book/authorName"/></dd><dt>ISBN</dt><dd><xsl:value-of select="book/isbn"/></dd><dt>Год издания</dt><dd><xsl:value-of select="book/publishedYear"/></dd><dt>Категория</dt><dd><a><xsl:attribute name="href">/api/categories/<xsl:value-of select="book/categoryId"/>?format=xml</xsl:attribute><xsl:value-of select="book/categoryName"/></a></dd></dl></section></main></body></html>
    </xsl:template>
</xsl:stylesheet>
