package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.validation.Valid;

@Controller
public class IndexController {

    @Autowired
    FechasService fechasService;

    @GetMapping("/")
    public String showForm(Model model) {
        model.addAttribute("formInfo", new FormInfo());
        return "formView";
    }
    
    @PostMapping("/myForm/submit")
    public String showFormSubmit(@Valid FormInfo formInfo, BindingResult bindingResult, Model model,
        @RequestParam(value = "action", required = false) String action) {

        if (bindingResult.hasErrors()) {
            // volver al formulario si hay errores de validación
            return "formView";
        }

        // action contendrá el valor del botón pulsado (CONTAR, BISIESTOS o ENERO)
        String boton = action != null ? action : "";
        String resultado;
        try {
            resultado = fechasService.seleccionarBoton(boton, formInfo.getDate1(), formInfo.getDate2());
        } catch (IllegalArgumentException e) {
            resultado = "Error: " + e.getMessage();
        }

        model.addAttribute("resultado", resultado);
        return "formSubmitView";
    }
    
}


// APUNTES
// el @Scope("session") se añade en el service
// un service es la logica de negocio, vemos lo que pide el cliente, metodos