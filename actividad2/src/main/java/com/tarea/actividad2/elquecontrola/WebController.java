package com.tarea.actividad2.elquecontrola; 

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class WebController {

    
    @GetMapping("/")
    public String home() {
        
        return "inicio"; 
    }

   
    @GetMapping("/pruebas")
    public String pruebas() {
        
        return "index"; 
    }
}