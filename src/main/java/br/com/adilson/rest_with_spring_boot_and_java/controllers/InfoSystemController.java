package br.com.adilson.rest_with_spring_boot_and_java.controllers;

import br.com.adilson.rest_with_spring_boot_and_java.model.Greeting;
import br.com.adilson.rest_with_spring_boot_and_java.model.InfoSystem;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class InfoSystemController {
    private static final String template = "HelpDesk versão 1.0.0.2026.0";
    @RequestMapping("/info")
    public InfoSystem Info() {
        return new InfoSystem(String.format(template));
    }
}
