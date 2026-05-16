# Projeto de Padrões de Projeto - E-commerce

Trabalho da disciplina de Arquitetura de Software. É uma aplicação simples em Java (sem framework) que simula o checkout de uma loja online no terminal. O objetivo é mostrar 4 padrões de projeto funcionando juntos em um fluxo real.

## Problema

Quando o cliente finaliza a compra, o sistema precisa: calcular o frete, montar o pedido, processar o pagamento e atualizar o status. Os serviços de pagamento e frete variam conforme o país do cliente (Brasil ou exterior).

## Padrões usados

- **Builder** (`ConstrutorDePedido`): monta o pedido passo a passo, com validações.
- **Abstract Factory** (`FabricaDeProvedor` + `FabricaNacional` / `FabricaInternacional`): cria o conjunto certo de pagamento e frete para cada país.
- **Adapter** (`AdaptadorDeFrete`): encaixa uma API de frete antiga (que devolve centavos como int) na interface nova do sistema.
- **Facade** (`FachadaCheckout`): esconde todos os passos do checkout atrás de um único método.

## Estrutura

```
src/main/java/ecommerce/
  Main.java              -> ponto de entrada
  dominio/               -> classes de negócio (Produto, Carrinho, Pedido, etc.)
  builder/               -> ConstrutorDePedido
  factory/               -> fábricas e interfaces de pagamento/frete
  adapter/               -> API antiga e o adaptador
  facade/                -> FachadaCheckout
```

## Como executar

Precisa só do JDK instalado (`java` e `javac`).

```bash
javac -d out $(find src/main/java -name "*.java")
java -cp out ecommerce.Main
```

## Saída esperada

Imprime no terminal um resumo do pedido com ID, cliente, status, provedor, subtotal, frete, total e dados do recibo.
