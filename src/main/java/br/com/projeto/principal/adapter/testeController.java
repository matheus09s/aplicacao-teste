package br.com.projeto.principal.adapter;

import org.springframework.web.bind.annotation.RestController;

@RestController
public class testeController implements ItesteController {

    @Override
    public String hello() {
        return "Bem-vindo a minha aplicação Spring Boot!";
    }
}
