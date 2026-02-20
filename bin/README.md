# 📦 Sistema de Gerenciamento de Entregas

Um sistema interativo de terminal (Console) desenvolvido em Java para o gerenciamento de rotas e entregas logísticas. Este projeto aplica conceitos fundamentais de Programação Orientada a Objetos (POO) para resolver desafios diários de operações de transporte.

## 🚀 Funcionalidades

- **Cadastro de Entregas:** Permite registrar novas entregas com código de rastreio exclusivo e endereço de destino.
- **Associação de Motoristas:** Vincula o motorista responsável à entrega no momento do cadastro.
- **Relatório de Acompanhamento (Read):** Lista todas as entregas ativas, exibindo destino, motorista encarregado e a situação atual.
- **Atualização de Status (Update):** Modifica o andamento operacional da entrega (ex: de "Pendente" para "Em Rota" ou "Entregue") através de busca dinâmica.
- **Cancelamento/Exclusão (Delete):** Remove entregas do sistema de forma segura utilizando o código de rastreio.

## 🛠️ Tecnologias e Conceitos Aplicados

- **Linguagem:** Java (Core)
- **Estruturas de Dados Dinâmicas:** Uso de `ArrayList` e `List` para gerenciamento de dados em memória.
- **Interatividade:** Implementação de menus em loop (`while`) e captura de dados via teclado com a classe `Scanner`.
- **Pilares da POO:**
  - Criação e Instanciação de Classes (`Entregas`, `Motorista`, `Sistema`).
  - Encapsulamento (proteção de dados com modificadores `private` e métodos `Getters`).
  - Associação de Objetos (Relacionamento direto onde uma "Entrega" tem um "Motorista").

## ⚙️ Como executar o projeto

1. Certifique-se de ter o [Java JDK](https://www.oracle.com/java/technologies/downloads/) instalado na sua máquina.
2. Baixe os arquivos fonte deste repositório (`Sistema.java`, `Entregas.java` e `Motorista.java`).
3. Abra o terminal na pasta onde os arquivos foram salvos e compile o código com o comando:
   ```bash
   javac Sistema.java Entregas.java Motorista.java