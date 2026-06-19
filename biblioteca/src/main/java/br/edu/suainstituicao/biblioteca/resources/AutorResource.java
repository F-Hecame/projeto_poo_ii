package br.edu.suainstituicao.biblioteca.resources;

import br.edu.suainstituicao.biblioteca.entities.Autor;
import br.edu.suainstituicao.biblioteca.services.AutorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/autores")
public class AutorResource {

    private final AutorService service;

    public AutorResource(AutorService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Autor>> findAll() {
        List<Autor> list = service.findAll();
        return ResponseEntity.ok().body(list); // Retorna 200 OK
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<Autor> findById(@PathVariable Long id) {
        Autor obj = service.findById(id);
        return ResponseEntity.ok().body(obj);
    }

    @PostMapping
    public ResponseEntity<Autor> insert(@RequestBody Autor obj) {
        obj = service.insert(obj);
        return ResponseEntity.status(HttpStatus.CREATED).body(obj); // Retorna 201 Created
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<Autor> update(@PathVariable Long id, @RequestBody Autor obj) {
        obj = service.update(id, obj);
        return ResponseEntity.ok().body(obj); // Retorna 200 OK
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build(); // Retorna 204 No Content
    }
}