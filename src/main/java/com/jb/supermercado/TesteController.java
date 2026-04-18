package com.jb.supermercado;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TesteController {

    @GetMapping("/hello")
    public String saudacao() {
        return "O sistema do supermercado está online!";
    }
}
