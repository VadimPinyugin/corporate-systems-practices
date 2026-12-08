<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
    <xsl:output method="html" encoding="UTF-8"/>
    <xsl:template match="/">
        <html lang="ru"><head><title>REST API — категория</title><link rel="stylesheet" href="/assets/app.css"/></head><body>
        <header><a href="/">Библиотечный каталог</a><nav><a href="/api/books?format=xml">Книги XML</a><a href="/api/categories?format=xml">Все категории XML</a></nav></header>
        <main><h1><xsl:value-of select="category/name"/></h1><section class="panel"><dl><dt>Описание</dt><dd><xsl:value-of select="category/description"/></dd></dl><p><a class="button" href="/api/books?format=xml">Перейти к списку книг</a></p></section></main></body></html>
    </xsl:template>
</xsl:stylesheet>
