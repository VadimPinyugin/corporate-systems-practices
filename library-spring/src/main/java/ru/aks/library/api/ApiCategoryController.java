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
import ru.aks.library.entity.Category;
import ru.aks.library.service.CategoryService;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class ApiCategoryController {
    private final CategoryService categoryService;

    public ApiCategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<ApiCategory> listJson() {
        return categoryService.findAll().stream().map(ApiCategory::from).toList();
    }

    @GetMapping(produces = MediaType.APPLICATION_XML_VALUE)
    public ResponseEntity<String> listXml() {
        return xml(XmlResponseWriter.categories(categoryService.findAll().stream().map(ApiCategory::from).toList()));
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ApiCategory getJson(@PathVariable Long id) {
        return ApiCategory.from(categoryService.findById(id));
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_XML_VALUE)
    public ResponseEntity<String> getXml(@PathVariable Long id) {
        return xml(XmlResponseWriter.category(ApiCategory.from(categoryService.findById(id))));
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiCategory> createJson(@Valid @RequestBody CategoryPayload payload) {
        Category created = categoryService.save(payload.applyTo(new Category()));
        return ResponseEntity.created(URI.create("/api/categories/" + created.getId())).body(ApiCategory.from(created));
    }

    @PostMapping(consumes = MediaType.APPLICATION_XML_VALUE, produces = MediaType.APPLICATION_XML_VALUE)
    public ResponseEntity<String> createXml(@RequestBody String body) {
        Category created = categoryService.save(XmlPayloadReader.category(body).applyTo(new Category()));
        return ResponseEntity.created(URI.create("/api/categories/" + created.getId()))
                .contentType(MediaType.APPLICATION_XML).body(XmlResponseWriter.category(ApiCategory.from(created)));
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ApiCategory updateJson(@PathVariable Long id, @Valid @RequestBody CategoryPayload payload) {
        return ApiCategory.from(categoryService.save(payload.applyTo(categoryService.findById(id))));
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_XML_VALUE, produces = MediaType.APPLICATION_XML_VALUE)
    public ResponseEntity<String> updateXml(@PathVariable Long id, @RequestBody String body) {
        return xml(XmlResponseWriter.category(ApiCategory.from(
                categoryService.save(XmlPayloadReader.category(body).applyTo(categoryService.findById(id))))));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        categoryService.delete(id);
        return ResponseEntity.noContent().build();
    }

    private ResponseEntity<String> xml(String body) {
        return ResponseEntity.ok().contentType(MediaType.APPLICATION_XML).body(body);
    }
}
