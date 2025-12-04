package com.projetoA.GustavoMartins.ProjetoA.controller;

import com.projetoA.GustavoMartins.ProjetoA.service.TextSenderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TextController {

    @Autowired
    private TextSenderService sender;

    @GetMapping("/convert")
    public String convertText(@RequestParam String text) {
        System.out.println("Requisição HTTP recebida no Serviço A.");

        // Chama o serviço RabbitMQ e espera a resposta
        String response = sender.sendForUppercase(text);

        return "Texto Original: " + text + "\n" +
                "Resultado do Microserviço B: " + response;
    }
}