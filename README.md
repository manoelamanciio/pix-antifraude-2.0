# PIX Antifraude 2.0

### Sistema de simulação de transações PIX com validação de contatos favoritos e mecanismos de prevenção a fraudes.

![Java](https://img.shields.io/badge/Java-25-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1.1-brightgreen)
![MySQL](https://img.shields.io/badge/MySQL-Database-blue)
![JPA](https://img.shields.io/badge/Spring%20Data%20JPA-ORM-green)
![Status](https://img.shields.io/badge/Status-Em%20desenvolvimento-yellow)

## Sobre o projeto

O **PIX Antifraude 2.0** é um projeto de desenvolvimento de software que propõe uma solução de simulação de transações PIX com mecanismos adicionais de validação e segurança.

A proposta é implementar verificações relacionadas aos contatos favoritos do pagador e do destinatário, permitindo que determinadas operações dependam de confirmações antes de serem concluídas dentro do ambiente simulado.

O sistema também contará com gerenciamento de usuários, múltiplas chaves PIX, histórico de transações e registro das decisões tomadas durante cada operação.

O objetivo é desenvolver uma aplicação organizada em camadas, aplicando conceitos de orientação a objetos, persistência de dados, regras de negócio, validações e boas práticas de desenvolvimento.

## Objetivos

- Implementar um fluxo de transações PIX simulado com validações adicionais.
- Verificar a relação de contatos favoritos entre pagador e destinatário.
- Implementar confirmações independentes para os participantes.
- Permitir o cadastro e gerenciamento de múltiplas chaves PIX por usuário.
- Preservar o histórico das transações.
- Registrar as decisões e os estados de cada operação.
- Aplicar uma arquitetura organizada e escalável.

## Tecnologias utilizadas

### Backend

- Java 25
- Spring Boot 4.1.1
- Spring Data JPA
- Hibernate
- Maven
- Jakarta Validation
- Lombok

### Banco de dados

- MySQL

### Ferramentas de desenvolvimento

- IntelliJ IDEA
- Git
- GitHub
- Postman

## Regras de negócio

Uma das principais funcionalidades do projeto será a validação independente dos contatos favoritos entre os participantes.

| Destinatário é favorito do pagador? | Pagador é favorito do destinatário? | Comportamento |
|---|---|---|
| Sim | Sim | Transação pode seguir automaticamente |
| Não | Sim | Solicita confirmação do pagador |
| Sim | Não | Solicita aprovação do destinatário |
| Não | Não | Solicita confirmação do pagador e aprovação do destinatário |

### Confirmação do pagador

Quando o destinatário não estiver na lista de favoritos do pagador, o sistema apresentará o alerta:

> Este contato não está salvo na sua lista de favoritos, deseja realizar o pix?

O pagador poderá confirmar ou cancelar a operação.

### Aprovação do destinatário

Quando o pagador não estiver na lista de favoritos do destinatário, será apresentada a seguinte mensagem:

> Este contato não está na sua lista de contatos favoritos. Você deseja receber este PIX?

O destinatário poderá aceitar ou recusar a operação.

### Resultado da operação

A transação simulada somente será concluída quando todas as validações e confirmações necessárias forem atendidas.

Caso o pagador cancele ou o destinatário recuse, a operação será encerrada sem crédito do valor.

## Funcionalidades planejadas

- [x] Estrutura inicial do projeto Spring Boot.
- [x] Modelagem inicial da entidade Usuario.
- [x] Modelagem inicial da entidade PixTransaction.
- [x] Modelagem inicial da entidade ContatoFavorito.
- [x] Criação da entidade ChavePix.
- [x] Relacionamento de um usuário com múltiplas chaves PIX.
- [x] Criação dos repositórios iniciais.
- [x] Consultas iniciais utilizando Spring Data JPA.
- [x] Definição da exclusão lógica de usuários.
- [ ] Implementação dos serviços de usuários.
- [ ] Cadastro, consulta e exclusão de chaves PIX.
- [ ] Gerenciamento de contatos favoritos.
- [ ] Implementação das validações de segurança.
- [ ] Fluxo de confirmação do pagador.
- [ ] Fluxo de aprovação do destinatário.
- [ ] Controle dos estados das transações.
- [ ] Preservação dos dados históricos das chaves utilizadas.
- [ ] Implementação de testes automatizados.
- [ ] Documentação da API com Swagger/OpenAPI.
- [ ] Integração com frontend.
- [ ] Autenticação e autorização.
- [ ] Deploy da aplicação.

## Arquitetura do projeto

O backend está sendo desenvolvido utilizando uma arquitetura em camadas, separando responsabilidades para facilitar a manutenção e evolução do sistema.

```text
src/main/java/com/antifraude/pix/antifraude
│
├── controller
│   └── Endpoints da aplicação
│
├── dto
│   └── Objetos de transferência de dados
│
├── model
│   ├── Usuario
│   ├── ChavePix
│   ├── PixTransaction
│   ├── ContatoFavorito
│   ├── StatusPix
│   └── StatusAprovacao
│
├── repository
│   ├── UsuarioRepository
│   ├── ChavePixRepository
│   ├── PixTransactionRepository
│   └── ContatoFavoritoRepository
│
└── service
    └── Regras de negócio e processamento
```

## Modelagem de dados

As principais entidades do sistema são:

**Usuario**
- Identificação do usuário.
- Nome e e-mail.
- Status da conta (ativa ou inativa).
- Relacionamento com suas chaves PIX.

**ChavePix**
- Identificação da chave.
- Valor da chave PIX.
- Usuário proprietário.

Um usuário poderá possuir várias chaves PIX, enquanto cada chave pertencerá a um único usuário.

**PixTransaction**
- Pagador.
- Destinatário.
- Valor.
- Status da transação.
- Data de criação.
- Status da confirmação do pagador.
- Status da aprovação do destinatário.

**ContatoFavorito**
- Usuário proprietário da lista.
- Contato adicionado aos favoritos.

## Preservação do histórico

O projeto adotará a exclusão lógica de usuários.

Quando uma conta for desativada:

- O cadastro do usuário será preservado.
- Seu identificador continuará disponível para consulta histórica.
- Suas chaves PIX ativas serão removidas.
- Novas operações serão bloqueadas.
- As transações anteriores continuarão disponíveis para consulta.

Cada transação também deverá preservar os dados das chaves PIX utilizadas no momento da operação, evitando que alterações posteriores comprometam o histórico.

## Segurança e integridade

O desenvolvimento considera mecanismos para:

- Impedir o cadastro de chaves PIX duplicadas.
- Validar a existência e a situação dos usuários.
- Evitar operações com contas inativas.
- Controlar as confirmações dos participantes.
- Preservar registros históricos.
- Manter a consistência dos dados durante as operações.

## Importante

Este projeto é exclusivamente educacional e demonstrativo.

Não realiza transferências financeiras reais, não se conecta ao SPI do Banco Central e não substitui os mecanismos oficiais de segurança das instituições financeiras.

As transações e os créditos apresentados serão simulados internamente pela aplicação.

## Desenvolvedor

**Manoel Amancio da Silva Neto**

Desenvolvedor Full Stack em formação, com foco em Java, Spring Boot, APIs REST, React.js e banco de dados.

Este projeto faz parte da minha evolução prática em desenvolvimento de software, com foco na construção de soluções completas, organização de código e aplicação de regras de negócio.

- GitHub: [manoelamanciio](https://github.com/manoelamanciio)
- Projeto: [PIX Antifraude 2.0](https://github.com/manoelamanciio/pix-antifraude-2.0)

---

*Projeto em desenvolvimento. Novas funcionalidades e melhorias serão adicionadas progressivamente.*
