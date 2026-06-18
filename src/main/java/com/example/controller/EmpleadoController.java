package com.example.controller;

import java.util.logging.Logger;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.entities.Empleado;
import com.example.services.EmpleadoServiceImpl;
import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/empleados")
@RequiredArgsConstructor

public class EmpleadoController {
	
	private static final Logger LOG = Logger.getLogger(EmpleadoController.class.getName());
	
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
		
		return "FormularioEmpleado"; }
	
	@PostMapping("/guardar")
		
		public String guardarEmpleado(@ModelAttribute Empleado empleado, 
				@RequestParam String numerosTelefonos,
				@RequestParam String direccionesCorreo ) {
			
			LOG.info("Guardando empleado: " + empleado);
			LOG.info(empleado.toString());
			LOG.info("Números de teléfono: " + numerosTelefonos);
			LOG.info("Direcciones de correo: " + direccionesCorreo);
			
			EmpleadoService.saveEmpleado(empleado);
			return "redirect:/empleados/listar";
		
	}
}
