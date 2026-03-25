package com.exemplo.livros.controllers;

import com.exemplo.livros.entities.Livro;
import com.exemplo.livros.services.LivroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping(value = "/livros")
public class LivroController {

    @Autowired
    private LivroService service;

    @PostMapping
    public Livro insert(@RequestBody Livro obj) {
        return service.insert(obj);
    }

    @GetMapping
    public List<Livro> findAll() {
        return service.findAll();
    }

    @GetMapping(value = "/{id}")
    public Livro findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @DeleteMapping(value = "/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}