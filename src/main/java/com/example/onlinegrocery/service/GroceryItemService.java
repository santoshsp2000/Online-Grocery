package com.example.onlinegrocery.service;

import com.example.onlinegrocery.entity.GroceryItem;
import com.example.onlinegrocery.exception.ResourceNotFoundException;
import com.example.onlinegrocery.repository.GroceryItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GroceryItemService {

    private final GroceryItemRepository repository;

    public GroceryItem create(GroceryItem item) {
        return repository.save(item);
    }

    public GroceryItem getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item not found with id " + id));
    }

    public List<GroceryItem> getAll() {
        return repository.findAll();
    }

    public GroceryItem update(Long id, GroceryItem updatedItem) {
        GroceryItem item = getById(id);
        item.setName(updatedItem.getName());
        item.setCategory(updatedItem.getCategory());
        item.setPrice(updatedItem.getPrice());
        item.setQuantity(updatedItem.getQuantity());
        return repository.save(item);
    }

    public void delete(Long id) {
        repository.delete(getById(id));
    }
}