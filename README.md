# Entrega Aí - Marketplace de Delivery

O **Entrega Aí** é uma plataforma de marketplace para delivery, desenvolvida para conectar estabelecimentos comerciais a clientes finais. O sistema automatiza o fluxo desde a escolha do prato pelo cliente até a gestão da produção pelo dono do restaurante, eliminando falhas de comunicação e agilizando o processo de venda.

**Problema que resolve:** Estabelecimentos pequenos e médios muitas vezes dependem de anotações manuais ou chats de mensagens poluídos para gerir pedidos. Isso gera erros em pedidos, esquecimentos e falta de histórico de vendas. O Entrega Aí centraliza essa operação, oferecendo uma vitrine digital para o cliente e um painel de controle eficiente para o dono.

## Universidade
* **Universidade:** Universidade Federal do Tocantins (UFT) - Campus Palmas
* **Curso:** Ciência da Computação
* **Disciplina:** Projeto de Sistemas
* **Semestre:** 1º semestre de 2026
* **Professor:** Edeílson Milhomem
* **Integrante:** Vitória Maria Reis Fontana

## Escopo do Projeto
O objetivo do **Entrega Aí** é criar um ecossistema bilateral de delivery:
* **Cliente:** Possui autonomia para navegar entre diferentes restaurantes, consultar preços, descrições e realizar o pedido de forma independente através da plataforma.
* **Dono do Restaurante:** Gerencia a identidade do seu estabelecimento, controla seu cardápio em tempo real e monitora a fila de produção através de um painel administrativo exclusivo.

## Produto Mínimo Viável (MVP)
**Foco:** Entregar um fluxo "end-to-end" funcional, onde um cliente consiga realizar um cadastro, escolher um produto de um restaurante real e o dono receba e processe esse pedido.

### Funcionalidades (MVP Final)
* **Autenticação Multiperfil:** Login único com redirecionamento automático baseado no tipo de usuário.
* **Auto-Cadastro:** Permite que novos clientes e novos donos de restaurantes criem suas contas.
* **Configuração do Estabelecimento:** Donos podem cadastrar o nome, categoria e localização do restaurante.
* **Gestão de Cardápio (CRUD):** Adição, edição, listagem e exclusão de produtos com preço e descrição.
* **Vitrine Digital (Marketplace):** Listagem dinâmica de todos os restaurantes parceiros para o cliente.
* **Realização de Pedido:** Processamento de compra direto do cardápio para o banco de dados.
* **Gestão de Status:** Dono altera o status do pedido (Pendente, Preparando, Saiu para Entrega).
* **Histórico de Compras:** Cliente visualiza seus pedidos realizados e o status de cada um.

### Fora do escopo do MVP
* Integração real com gateways de pagamento (Cartão/Pix).
* Geolocalização via GPS em tempo real.
* Sistema de avaliações e comentários.

## User Stories

### Cliente
* **US01:** Como cliente, quero me cadastrar e logar na plataforma para acessar os restaurantes disponíveis.
* **US02:** Como cliente, quero navegar pela lista de restaurantes para escolher onde realizar meu pedido.
* **US03:** Como cliente, quero selecionar um produto e finalizar o pedido para recebê-lo em meu endereço.
* **US04:** Como cliente, quero ver o status dos meus pedidos para saber se já saíram para entrega.

### Dono do Restaurante
* **US05:** Como dono, quero criar uma conta para disponibilizar meus serviços na plataforma.
* **US06:** Como dono, quero cadastrar os dados do meu restaurante para que os clientes me encontrem.
* **US07:** Como dono, quero gerenciar meu cardápio (itens, preços e descrições) para manter as ofertas atualizadas.
* **US08:** Como dono, quero receber os pedidos e atualizar o status de produção para que o cliente seja informado.

## Tecnologias Utilizadas
* **Linguagem:** Java 21
* **Framework:** Spring Boot 3
* **Banco de Dados:** MySQL
* **Persistência:** Spring Data JPA
* **Frontend:** Thymeleaf + Bootstrap 5

## Como Executar
1. Clone o repositório.
2. Configure o banco de dados no arquivo `application.properties`.
3. Execute o projeto via IntelliJ ou terminal com `./mvnw spring-boot:run`.
4. Acesse `http://localhost:8080/login`.