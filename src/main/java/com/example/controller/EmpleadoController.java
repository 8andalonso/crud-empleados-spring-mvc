package com.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.entities.Empleado;
import com.example.services.EmpleadoServiceImpl;
import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/empleados")
@RequiredArgsConstructor

public class EmpleadoController {
	
	private final EmpleadoServiceImpl EmpleadoService;
	
	
	@GetMapping("/listar")
	public String listarEmpleados(Model model) {
		
		
		model.addAttribute("empleados", EmpleadoService.getAllEmpleados());
		return "ListadoEmpleado";
	}
	
	// Método para mostrar el formulario de creación de un nuevo empleado
	@GetMapping("/alta")
	public String mostrarFormularioCreacion(Model model) {
		model.addAttribute("empleado", new Empleado());
		return "FormularioEmpleado";
	}
}
