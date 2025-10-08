package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Controller
public class Requerimiento {

    @GetMapping("/")
    public String mostrarPaginaFormulario() {
        return "datos";  
    }

    @PostMapping("/resultado")
    public String procesarFormulario(
            @RequestParam("nombre") String nombreUsuario,
            @RequestParam("apellido") String apellidoUsuario,
            @RequestParam("fechaNacimiento") String fechaNacimientoStr,
            Model modelo) {

        LocalDate fechaNacimiento = LocalDate.parse(fechaNacimientoStr, DateTimeFormatter.ISO_DATE);
        String claveGenerada = crearClave(nombreUsuario, apellidoUsuario, fechaNacimiento);

        modelo.addAttribute("claveGenerada", claveGenerada);

        return "clave";  
    }

    private String crearClave(String nombre, String apellido, LocalDate fecha) {
        String primerasDosLetras = nombre.length() >= 2 ? nombre.substring(0, 2) : nombre;
        String primeraLetraApellido = apellido.isEmpty() ? "" : apellido.substring(0, 1);
        String anio = String.valueOf(fecha.getYear());
        String ultimosDosAnos = anio.substring(anio.length() - 2);
        int mes = fecha.getMonthValue();
        int dia = fecha.getDayOfMonth();

        String clave = primerasDosLetras.toUpperCase()
                + primeraLetraApellido.toUpperCase()
                + ultimosDosAnos
                + String.format("%02d", mes)
                + String.format("%02d", dia);

        return clave;
    }
}
