package br.com.danielbattisti.main.controller;

import jakarta.websocket.server.PathParam;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/")
public class PrimeiraController {

    @GetMapping("/primeiroMetodo/{nome}")
    public String primeiroMetodo(@PathVariable String nome){
        return "Primeiro Metodo do " + nome;
    }

    @GetMapping("/primeiroMetodoQuery")
    public String segundoMetodo(@RequestParam Map<String,String> id){
        return "Primeiro Metodo com o id " + id.entrySet();
    }

}
