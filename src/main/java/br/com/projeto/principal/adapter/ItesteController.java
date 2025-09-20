package br.com.projeto.principal.adapter;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/")
public interface ItesteController {

    @GetMapping("hello")
    String hello();
}
