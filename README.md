# Entrega Aí - Marketplace de Delivery

O **Entrega Aí** é uma plataforma de marketplace para delivery, desenvolvida para conectar estabelecimentos comerciais, entregadores e clientes finais. O sistema automatiza o fluxo desde a escolha do prato até a logística de entrega, eliminando falhas de comunicação e agilizando o processo de venda e distribuição.

**Problema que resolve:** Estabelecimentos pequenos e médios muitas vezes dependem de anotações manuais ou chats de mensagens poluídos para gerir pedidos e entregas. Isso gera erros em pedidos e falta de rastreabilidade. O Entrega Aí centraliza essa operação, oferecendo uma vitrine digital para o cliente, um painel de controle para o dono e, futuramente, uma gestão de rotas para o entregador.

## Universidade
* **Universidade:** Universidade Federal do Tocantins (UFT) - Campus Palmas
* **Curso:** Ciência da Computação
* **Disciplina:** Projeto de Sistemas
* **Semestre:** 1º semestre de 2026
* **Professor:** Edeílson Milhomem
* **Integrante:** Vitória Maria Reis Fontana

## Escopo do Projeto
O objetivo do **Entrega Aí** é criar um ecossistema completo de delivery:
* **Cliente:** Possui autonomia para navegar entre restaurantes, consultar cardápios e realizar pedidos.
* **Dono do Restaurante:** Gerencia seu cardápio em tempo real e monitora a fila de produção.
* **Entregador (Próxima Fase):** Terá acesso aos pedidos prontos para entrega e gestão de coletas.

## Produto Mínimo Viável (MVP)
**Foco:** Validar o fluxo "end-to-end" entre Cliente e Restaurante, garantindo que o pedido seja registrado, produzido e atualizado corretamente no banco de dados.

### Funcionalidades (MVP Atual)
* **Autenticação Multiperfil:** Login único com redirecionamento para Dono ou Cliente.
* **Auto-Cadastro:** Criação de contas para novos usuários.
* **Configuração do Estabelecimento:** Cadastro de dados básicos do restaurante.
* **Gestão de Cardápio (CRUD):** Adição, edição e exclusão de produtos (nome, preço, descrição).
* **Vitrine Digital:** Listagem dinâmica de restaurantes parceiros para o cliente.
* **Realização de Pedido:** Processamento de compra direto para o banco de dados.
* **Gestão de Status:** Dono altera o status do pedido (Pendente, Preparando, Pronto).
* **Histórico de Compras:** Cliente acompanha o status de seus pedidos em tempo real.

### Próximas Iterações (Roadmap)
* **Módulo do Entregador:** Criação do perfil de Entregador para aceitar e finalizar entregas.
* **Atribuição de Entrega:** Logística para vincular um entregador disponível a um pedido pronto.
* **Taxas de Entrega:** Cálculo automático de frete baseado na localização.

## User Stories

### Cliente
* **US01:** Como cliente, quero me cadastrar e logar na plataforma para acessar os restaurantes disponíveis.
* **US02:** Como cliente, quero navegar pela lista de restaurantes para escolher onde realizar meu pedido.
* **US03:** Como cliente, quero selecionar um produto e finalizar o pedido.
* **US04:** Como cliente, quero acompanhar o status do meu pedido até que ele chegue ao meu endereço.

### Dono do Restaurante
* **US05:** Como dono, quero criar uma conta para disponibilizar meus serviços na plataforma.
* **US06:** Como dono, quero gerenciar meu cardápio para manter as ofertas atualizadas.
* **US07:** Como dono, quero receber os pedidos e atualizar o status de produção (Ex: "Pronto para Coleta").

### Entregador (Futuro)
* **US08:** Como entregador, quero visualizar pedidos disponíveis para entrega na região de Palmas.
* **US09:** Como entregador, quero atualizar o status para "Em Trânsito" e "Entregue" para finalizar o ciclo do pedido.

## Tecnologias Utilizadas
* **Linguagem:** Java 21
* **Framework:** Spring Boot 3
* **Banco de Dados:** MySQL
* **Persistência:** Spring Data JPA
* **Frontend:** Thymeleaf + Bootstrap 5