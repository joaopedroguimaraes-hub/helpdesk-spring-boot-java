# Helpdesk API RESTful

## Sobre o Projeto
O **Helpdesk** é uma API RESTful desenvolvida em Java e Spring Boot para gestão de suporte técnico e atendimento de chamados. O projeto foi estruturado com foco em organização de código, escalabilidade e facilidade de manutenção, centralizando o cadastro de técnicos, clientes e chamados com consistência do início ao fim da requisição.

## Arquitetura e Organização
O sistema utiliza **arquitetura em camadas** para separar as responsabilidades da aplicação:

* **Controllers (Recursos):** expõem os endpoints HTTP e recebem as requisições.
* **Services (Serviços):** concentram as regras de negócio e os fluxos principais.
* **Repositories (Repositórios):** realizam a comunicação com o banco de dados.
* **DTOs (Data Transfer Objects):** estruturam os dados trafegados nas requisições e respostas sem expor diretamente as entidades do domínio.

## Funcionalidades e Regras de Negócio
* **Operações de CRUD:** cadastro, consulta, atualização e remoção de **técnicos** e **clientes**.
* **Validação de dados:** verificação das entradas da API para impedir registros inválidos ou incompletos.
* **Tratamento global de exceções:** padronização das respostas de erro com mensagens claras e códigos HTTP adequados.
* **Integridade referencial:** bloqueio da exclusão de técnicos ou clientes que possuam chamados associados, preservando o histórico de atendimentos.
