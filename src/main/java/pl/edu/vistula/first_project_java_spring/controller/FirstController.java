package pl.edu.vistula.first_project_java_spring.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.time.LocalDateTime;

@Controller
public class FirstController {

    @GetMapping("/")
    @ResponseBody  // BU ÇOK ÖNEMLİ! Ekleyin
    public String hello() {
        return "Hello Vistula, in my first Spring controller.";
    }

    @GetMapping("/greeting")
    public String greeting(Model model) {
        model.addAttribute("message", "Welcome to Vistula University!");
        model.addAttribute("currentDate", LocalDateTime.now());
        return "greeting";
    }
}