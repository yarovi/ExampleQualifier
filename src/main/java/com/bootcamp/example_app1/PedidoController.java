package com.bootcamp.example_app1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/api")
public class PedidoController {
/*
    @Autowired
    @Qualifier("cafeService")
    private BebidaService bebidaService;

    @GetMapping("/pedido")
    public String hacerPedido(){
        return bebidaService.preparar();
    }
    */
}
