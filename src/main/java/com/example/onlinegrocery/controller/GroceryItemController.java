package com.example.onlinegrocery.controller;

import com.example.onlinegrocery.entity.GroceryItem;
import com.example.onlinegrocery.service.GroceryItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/items")
@RequiredArgsConstructor
public class GroceryItemController {

    private final GroceryItemService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GroceryItem create(@RequestBody GroceryItem item) {
        return service.create(item);
    }

    @GetMapping("/{id}")
    public GroceryItem getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping
    public List<GroceryItem> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public GroceryItem update(@PathVariable Long id, @RequestBody GroceryItem item) {
        return service.update(id, item);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}