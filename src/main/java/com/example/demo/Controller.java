package com.example.demo;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class Controller {

    private final Service service;

    @PostMapping("/write")
    public ResponseEntity<Entity> write(RequestDto requestDto) {
        Entity write = service.write(requestDto.getName());
        return ResponseEntity.ok(write);
    }

}
