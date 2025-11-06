package com.ejemplo.apiejem.service;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import com.ejemplo.apiejem.model.Medicamento;
@Service
public class MedicamentoServicio {
	private List<Medicamento> Medicamentos=new ArrayList<>();
	
    public List<Medicamento> mostrarMedicamentos() {
        return Medicamentos;
    }
    
    public Medicamento agregarMedicamentos(Medicamento m) {
    	Medicamentos.add(m);
    	return m;
    }    
}
