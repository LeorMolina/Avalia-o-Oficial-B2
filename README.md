# 🚗 Sistema de Propriedade de Veículos (POO)

Este repositório contém a solução desenvolvida para a **Avaliação Oficial B2** da disciplina de **Linguagem Orientada a Objetos** do curso de Análise e Desenvolvimento de Sistemas da Faculdade Anhanguera.

O projeto consiste em um sistema de gerenciamento de posse de veículos, aplicando conceitos fundamentais de Orientação a Objetos como encapsulamento, associação e manipulação de listas.

## 📋 Sobre o Projeto

O objetivo do software é manter um cadastro de pessoas e veículos, permitindo a associação de propriedade (1:N). O sistema garante que um veículo pertença a uma única pessoa por vez, mas permite a transferência de titularidade.

**Professor:** Robson Martins  
**Instituição:** Anhanguera Educacional

## 🚀 Funcionalidades

[cite_start]O sistema é controlado via terminal (Console) e oferece as seguintes opções [cite: 64-69]:

1.  **Cadastrar Pessoa:** Registra um novo proprietário (CPF e Nome).
2.  **Associar Novo Veículo a Pessoa:** Adiciona um carro/moto a um proprietário existente, validando o CPF.
3.  **Listar Pessoas e Veículos:** Exibe o relatório completo de proprietários e seus respectivos bens.
4.  [cite_start]**Transferir Veículo:** Realiza a mudança de posse de um veículo de um CPF de origem para um CPF de destino através do número do chassi[cite: 80, 81].
5.  **Sair:** Encerra a execução.

## 🛠️ Tecnologias e Restrições

[cite_start]De acordo com as regras da avaliação, o projeto foi desenvolvido utilizando:

* **Java** (JDK padrão).
* **Paradigma:** Orientação a Objetos puro.
* [cite_start]**Estruturas de Dados:** `ArrayList` (ou `HashMap`) para gerenciamento de coleções[cite: 54, 56].
* **Restrição:** Não foram utilizados frameworks externos ou bibliotecas não abordadas na ementa da disciplina.

## 📂 Estrutura de Classes

[cite_start]A modelagem do sistema seguiu o diagrama proposto na avaliação[cite: 46]:

* `Pessoa`: Classe que representa o proprietário. Contém uma lista `ArrayList<Veiculo>`.
* `Veiculo`: Classe que representa o bem (Chassi, Modelo, Ano).
* `Principal`: Classe controladora contendo o método `main`, o menu interativo e as listas globais de registros.

## ▶️ Como Executar

Certifique-se de ter o [Java JDK](https://www.oracle.com/java/technologies/downloads/) instalado.

1. Clone o repositório:
   ```bash
   git clone [https://github.com/seu-usuario/nome-do-repositorio.git](https://github.com/seu-usuario/nome-do-repositorio.git)