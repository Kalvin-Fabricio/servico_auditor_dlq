# servico_auditor_dlq

## Arquitetura Escolhida

O projeto foi organizado seguindo a ideia da arquitetura hexagonal, porque o serviço precisa lidar com duas partes externas: a fila de mensagens e o banco de dados.
A ideia principal foi separar o que é regra e fluxo da aplicação dos detalhes técnicos, como SQS, H2, JPA e consumo da DLQ.

A estrutura ficou dividida principalmente em:

- core: objetos principais do domínio;
- application: serviços e portas da aplicação;
- infrastructure: parte técnica, como fila, banco, DTOs, mappers e repositories.

## Justificativa

Essa arquitetura faz sentido para o projeto porque a mensagem chega pela DLQ, é convertida para um objeto interno, passa pelo serviço da aplicação e depois é registrada no banco, com essa separação, o código fica mais organizado e cada classe tem uma responsabilidade mais clara, a regra principal não precisa ficar misturada diretamente com a fila ou com o banco.

Mesmo não sendo o serviço principal, a arquitetura hexagonal deixa o projeto mais limpo e mais fácil de manter.

O serviço consegue consumir mensagens da DLQ e registrar o erro no banco de dados, salvando o conteúdo original da mensagem junto com informações como fila, status, horário e severidade, desse jeito o projeto fica coerente com a proposta de separar entrada, fluxo da aplicação, domínio e persistência.
