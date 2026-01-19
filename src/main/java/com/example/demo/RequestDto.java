package com.example.demo;

import lombok.Getter;

@Getter
public class RequestDto {

    private String name;

    public RequestDto(String name) {
        this.name = name;
    }

    public static RequestDto create(String name) {
        return new RequestDto(name);
    }
}
