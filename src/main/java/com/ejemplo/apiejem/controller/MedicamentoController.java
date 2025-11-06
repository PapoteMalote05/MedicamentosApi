package com.ejemplo.apiejem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ejemplo.apiejem.model.Medicamento;
import com.ejemplo.apiejem.service.MedicamentoServicio;
@RestController
@RequestMapping("/api/medicamento")
public class MedicamentoController {
	 @Autowired
	    private MedicamentoServicio medicamentoService;

	    // Método GET para obtener lista de personas
	    @GetMapping
	    public List<Medicamento> mostrar() {
	        return medicamentoService.mostrarMedicamentos();
	    }

	    // Método POST para agregar persona nueva
	    @PostMapping
	    public Medicamento agregar(@RequestBody Medicamento medicamento) {
	        return 	medicamentoService.agregarMedicamentos(medicamento);
	    }
}
