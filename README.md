# Hands On - Programação Orientada a Objetos em Java

## Descrição

Este projeto contém exercícios práticos utilizando Programação Orientada a Objetos (POO) em Java.

Os exercícios utilizam coleções da linguagem Java, como:

* ArrayList
* HashSet
* HashMap
* Queue

Além disso, o projeto possui dois sistemas completos:

* Sistema de Biblioteca
* Sistema de Pedidos de Lanchonete

---

# Tecnologias Utilizadas

* Java
* IDE de sua preferência (IntelliJ, Eclipse, VS Code, NetBeans)

---

# Estrutura dos Exercícios

## 1. Lista de Compras

Programa que:

* Cria uma lista de compras usando `ArrayList`
* Adiciona produtos
* Exibe os produtos cadastrados
* Mostra a quantidade total

---

## 2. Média de Notas

Programa que:

* Armazena notas em `ArrayList<Double>`
* Calcula a média da turma
* Informa se a média foi maior ou igual a 7

---

## 3. Presença de Alunos

Programa que:

* Utiliza `HashSet<String>`
* Remove automaticamente nomes repetidos
* Exibe os alunos presentes
* Mostra a quantidade de alunos

---

## 4. Cadastro de Alunos

Programa que:

* Utiliza `HashMap<Integer, String>`
* Cadastra matrícula e nome
* Busca alunos pela matrícula
* Remove alunos
* Lista todos os cadastrados

---

## 5. Fila de Clientes

Programa que:

* Utiliza `Queue<String>`
* Adiciona clientes na fila
* Mostra o próximo atendimento
* Remove clientes atendidos
* Exibe a fila atualizada

---

# Sistema de Biblioteca

## Funcionalidades

O sistema permite:

```text
1 - Cadastrar livro
2 - Listar livros
3 - Emprestar livro
4 - Devolver livro
0 - Sair
```

## Classe Livro

A classe `Livro` possui:

* Código
* Título
* Autor
* Disponibilidade

## Regras

* Um livro só pode ser emprestado se estiver disponível
* Ao emprestar, o status muda para indisponível
* Ao devolver, o status volta para disponível

## Coleção Utilizada

```java
ArrayList<Livro>
```

---

# Sistema de Pedidos da Lanchonete

## Funcionalidades

```text
1 - Cadastrar pedido
2 - Listar pedidos
3 - Atualizar status
4 - Buscar pedido
5 - Mostrar valor total
0 - Sair
```

## Classe Pedido

A classe `Pedido` possui:

* Número do pedido
* Nome do cliente
* Item pedido
* Valor
* Status

## Status Disponíveis

```java
PENDENTE
PREPARANDO
FINALIZADO
```

## Coleção Utilizada

```java
ArrayList<Pedido>
```

---

# Como Executar

1. Abra o projeto na IDE.
2. Compile os arquivos Java.
3. Execute a classe principal desejada.

Exemplo:

```text
Biblioteca.java
```

ou

```text
SistemaLanchonete.java
```

---

# Autor
Gabriella Letícia Oliveira das Chagas
Projeto desenvolvido para prática de Programação Orientada a Objetos em Java.
