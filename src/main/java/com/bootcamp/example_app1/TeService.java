package com.bootcamp.example_app1;

import org.springframework.stereotype.Service;

@Service
public class TeService  implements BebidaService{
    @Override
    public String preparar() {
        return "Preparando un té verde";
    }
}
