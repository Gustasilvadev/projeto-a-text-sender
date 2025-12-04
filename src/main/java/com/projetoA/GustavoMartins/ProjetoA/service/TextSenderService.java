package com.projetoA.GustavoMartins.ProjetoA.service;

import com.projetoA.GustavoMartins.ProjetoA.config.MQConfig;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TextSenderService {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    /**
     * Envia o texto para a fila e espera síncronamente pela resposta.
     * @param text O texto a ser transformado.
     * @return O texto em MAIÚSCULAS retornado pelo Projeto B.
     */
    public String sendForUppercase(String text) {
        System.out.println("Serviço A (Sender) enviando requisição: " + text);

        // convertSendAndReceive faz o Request/Reply: envia a mensagem e espera a resposta
        Object response = rabbitTemplate.convertSendAndReceive(
                MQConfig.EXCHANGE_NAME, // O exchange
                MQConfig.QUEUE_NAME,    // A routing key (nome da fila)
                text
        );

        if (response != null) {
            return (String) response;
        }
        return "Erro: Sem resposta do processador.";
    }
}