package com.example.demo;

import lombok.RequiredArgsConstructor;

@org.springframework.stereotype.Service
@RequiredArgsConstructor
public class Service {
    private final Repository repository;

    public Entity write(String name) {
        return repository.save(Entity.create(name));
    }

}
