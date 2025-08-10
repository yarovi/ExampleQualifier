package com.bootcamp.example_app1;

import org.springframework.stereotype.Service;

@Service
public class CafeService implements BebidaService{

    @Override
    public String preparar() {
        return "Preparando un café americano";
    }
}
