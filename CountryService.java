package com.example.service;

import com.example.entity.Country;
import com.example.repository.CountryRepository;

import java.util.List;

public class CountryService {
    @Service
    @RequiredArgsConstructor
    public class CountryService {
        private final CountryRepository repo;

        public List<Country> getAll() { return repo.findAll(); }
    }

}
