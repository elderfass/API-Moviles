package com.example.demo.controler;

import java.util.List; // ¡Importante!

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.Contacto;

@RestController
@RequestMapping("/api/contactos")
@CrossOrigin(origins = "*")
public class ContactoApi {

    @GetMapping
    public List<Contacto> getContactos() {
        return Contacto.obtenerTodos();
    }

    @PostMapping
    public void postContacto(@RequestBody Contacto nuevo) {
        Contacto.agregarAInternalList(nuevo);
    }
}