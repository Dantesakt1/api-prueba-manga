package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;

@RestController
@RequestMapping("/api/venta")
@CrossOrigin("*")

public class VentaController {

    @Autowired
    private KafkaTemplate<String,String> kafkaTemplate;
    
    @PostMapping("/{id}/{cantidad}")
    public String grabarVenta(@PathVariable Long id, @PathVariable int cantidad) {
        //generar logica para almacenar la venta
        //llama a un metodo en kafka
        String mensaje = id+":"+ cantidad;
        kafkaTemplate.send("venta",mensaje);
        return "Venta Generada";
    }
        
}
