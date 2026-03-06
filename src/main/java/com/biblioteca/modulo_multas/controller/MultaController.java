package com.biblioteca.modulo_multas.controller;

import com.biblioteca.modulo_multas.model.Multa;
import com.biblioteca.modulo_multas.service.MultaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;



@Controller
@RequestMapping("/multas")
@RequiredArgsConstructor
public class MultaController {

    private final MultaService service;

    @GetMapping
    public String listar(Model model){
        model.addAttribute("multas", service.listar());
        return "multas";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model){
        model.addAttribute("multa", new Multa());
        return "form-multa";
    }

    @PostMapping("/guardar")
    public String guardar(Multa multa){
        service.guardar(multa);
        return "redirect:/multas";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model){
        model.addAttribute("multa", service.buscar(id));
        return "form-multa";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id){
        service.eliminar(id);
        return "redirect:/multas";
    }

    @GetMapping("/pagar/{id}")
    public String pagar(@PathVariable Long id){
        service.pagar(id);
        return "redirect:/multas";
    }
}