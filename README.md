# 📨 ProjetoA-Sender: Microserviço Cliente RabbitMQ (Porta 8501)

Este é o microserviço remetente (`Sender`) da arquitetura de comunicação assíncrona Request/Reply. Sua principal função é atuar como interface HTTP, receber uma string de texto e enviá-la à fila do RabbitMQ para processamento pelo Projeto B.

## ⚙️ Funcionalidade

1.  Recebe uma requisição HTTP GET na porta 8501.
2.  Utiliza o `RabbitTemplate.convertSendAndReceive()` para enviar a mensagem para a fila `provac2GustavoMartins`.
3.  Bloqueia a thread e aguarda síncronamente pela resposta do Projeto B.
4.  Retorna a string processada (em MAIÚSCULAS) como resposta HTTP.


## 🧪 Como Testar

Após iniciar os Projetos A (porta 8501) e B (porta 8500), teste a comunicação via browser ou cURL:

```bash
http://localhost:8501/convert?text=flamengo%20campeao%20da%20libertadores%20e%20do%20brasileirao