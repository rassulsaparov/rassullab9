package com.example.service;

import com.example.entity.Item;
import com.example.repository.ItemRepository;

import java.util.List;

public class IitemService {

    @Service
    @RequiredArgsConstructor
    public class ItemService {
        private final ItemRepository repo;

        public List<Item> getAll() {
            return repo.findAll();
        }
    }
}
