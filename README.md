# 🏦 MySimpleBank-CLI

Este projeto é uma simulação de um sistema bancário desenvolvido em Java para praticar os pilares da **Programação Orientada a Objetos (POO)**. 

## 🎯 Objetivo
O desafio consistiu em criar uma hierarquia de contas bancárias com diferentes comportamentos para saques, depósitos e exibição de extratos, utilizando classes abstratas e polimorfismo.

## 🛠️ Funcionalidades
- **Conta Corrente:** Gestão de saldo comum com contagem de transações.
- **Conta Especial:** Possui um limite de crédito adicional. O extrato exibe o saldo total disponível (saldo + limite).
- **Segurança:** Implementação de método para alteração de senha com validação da senha anterior.
- **Interface CLI:** Menu interativo via console para criação de múltiplas contas e realização de operações em lote.

## 💻 Conceitos Aplicados
* **Herança:** Reutilização de código da superclasse `ContaBancaria`.
* **Polimorfismo:** Uso de um único array para gerenciar diferentes tipos de contas.
* **Classes e Métodos Abstratos:** Definição de contratos obrigatórios para as subclasses.
* **Encapsulamento:** Proteção dos atributos sensíveis da conta.

## 🚀 Como executar
1. Certifique-se de ter o **JDK** instalado.
2. Clone o repositório.
3. Execute a classe `TesteContas.java`.
