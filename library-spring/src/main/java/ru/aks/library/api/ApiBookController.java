package ru.aks.library.api;

import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.aks.library.entity.Book;
import ru.aks.library.service.BookService;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/books")
public class ApiBookController {
    private final BookService bookService;

    public ApiBookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<ApiBook> listJson() {
        return bookService.findAll().stream().map(ApiBook::from).toList();
    }

    @GetMapping(produces = MediaType.APPLICATION_XML_VALUE)
    public ResponseEntity<String> listXml() {
        return xml(XmlResponseWriter.books(bookService.findAll().stream().map(ApiBook::from).toList()));
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ApiBook getJson(@PathVariable Long id) {
        return ApiBook.from(bookService.findById(id));
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_XML_VALUE)
    public ResponseEntity<String> getXml(@PathVariable Long id) {
        return xml(XmlResponseWriter.book(ApiBook.from(bookService.findById(id))));
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiBook> createJson(@Valid @RequestBody BookPayload payload) {
        Book created = bookService.save(payload.applyTo(new Book()), payload.categoryId());
        return ResponseEntity.created(URI.create("/api/books/" + created.getId())).body(ApiBook.from(created));
    }

    @PostMapping(consumes = MediaType.APPLICATION_XML_VALUE, produces = MediaType.APPLICATION_XML_VALUE)
    public ResponseEntity<String> createXml(@RequestBody String body) {
        BookPayload payload = XmlPayloadReader.book(body);
        Book created = bookService.save(payload.applyTo(new Book()), payload.categoryId());
        return ResponseEntity.created(URI.create("/api/books/" + created.getId()))
                .contentType(MediaType.APPLICATION_XML).body(XmlResponseWriter.book(ApiBook.from(created)));
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ApiBook updateJson(@PathVariable Long id, @Valid @RequestBody BookPayload payload) {
        return ApiBook.from(bookService.save(payload.applyTo(bookService.findById(id)), payload.categoryId()));
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_XML_VALUE, produces = MediaType.APPLICATION_XML_VALUE)
    public ResponseEntity<String> updateXml(@PathVariable Long id, @RequestBody String body) {
        BookPayload payload = XmlPayloadReader.book(body);
        return xml(XmlResponseWriter.book(ApiBook.from(
                bookService.save(payload.applyTo(bookService.findById(id)), payload.categoryId()))));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        bookService.delete(id);
        return ResponseEntity.noContent().build();
    }

    private ResponseEntity<String> xml(String body) {
        return ResponseEntity.ok().contentType(MediaType.APPLICATION_XML).body(body);
    }
}
