# Logistica

Serviço de logística do sistema iCompras, desenvolvido em Spring Boot, com integração a Apache Kafka para comunicação assíncrona entre microserviços.

## Visão Geral
Este serviço é responsável por processar e publicar eventos relacionados ao envio de pedidos, como atualização de status e código de rastreio. Utiliza Kafka para garantir escalabilidade e desacoplamento entre sistemas.

## Principais Funcionalidades
- API REST para operações logísticas (expansível)
- Publicação de eventos de envio de pedidos via Kafka
- Serialização dos eventos em JSON
- Configuração flexível de tópicos e servidores Kafka

## Estrutura do Projeto
- `src/main/java/logistica/model/AtualizacaoEnvioPedido.java`: Record que representa o evento de atualização de envio de pedido.
- `src/main/java/logistica/publisher/EnvioPedidoPublisher.java`: Componente responsável por publicar eventos no Kafka.
- `src/main/java/logistica/config/KafkaConfig.java`: Configuração dos beans Kafka e ObjectMapper.
- `pom.xml`: Gerenciamento de dependências Maven.

## Comunicação e Integração
### Kafka
- **Produtor:** O serviço publica mensagens no tópico configurado (`icompras.config.kafka.topics.pedidos-enviados`).
- **Formato da mensagem:** JSON, serializado a partir do objeto `AtualizacaoEnvioPedido`.
- **Chave da mensagem:** "dados"
- **Exemplo de mensagem:**
```json
{
  "codigo": 123,
  "status": "ENVIADO",
  "codigoRastreio": "ABCD1234"
}
```
- **Configuração do servidor:**
  - `spring.kafka.bootstrap-servers=localhost:9092`

### Expansão
O serviço pode ser facilmente expandido para consumir eventos de outros tópicos, adicionar novas operações REST ou integrar com outros sistemas.

## Dependências
- spring-boot-starter-web
- spring-kafka
- lombok
- spring-boot-starter-test
- spring-kafka-test

## Como Executar
1. Certifique-se que o Apache Kafka está em execução (pode usar Docker).
2. Configure o arquivo `application.properties` com o endereço do broker e o nome do tópico.
3. Execute:
   ```sh
   mvn spring-boot:run
   ```

## Testes
Execute os testes automatizados:
```sh
mvn test
```

## Exemplo de Uso
Para publicar um evento de envio de pedido:
```java
AtualizacaoEnvioPedido evento = new AtualizacaoEnvioPedido(123L, StatusPedido.ENVIADO, "ABCD1234");
envioPedidoPublisher.enviar(evento);
```

## Observações
- O serviço utiliza boas práticas de serialização (ObjectMapper customizado).
- O desacoplamento via Kafka permite que outros microserviços consumam os eventos publicados sem dependência direta.
- O código está preparado para evoluir com novos tipos de eventos e integrações.


