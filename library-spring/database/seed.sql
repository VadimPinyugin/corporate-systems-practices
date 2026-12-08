INSERT INTO categories (name, description) VALUES
    ('Научная фантастика', 'Художественные произведения о технологиях и будущем'),
    ('Программирование', 'Книги по разработке программного обеспечения'),
    ('История', 'Исследования и популярные книги об исторических событиях');

INSERT INTO books (title, author_name, isbn, published_year, category_id) VALUES
    ('Чистый код', 'Роберт Мартин', '978-5-00169-743-2', 2022,
        (SELECT id FROM categories WHERE name = 'Программирование')),
    ('Дюна', 'Фрэнк Герберт', '978-5-17-090429-2', 2021,
        (SELECT id FROM categories WHERE name = 'Научная фантастика')),
    ('Краткая история времени', 'Стивен Хокинг', '978-5-17-118786-1', 2023,
        (SELECT id FROM categories WHERE name = 'История'));
