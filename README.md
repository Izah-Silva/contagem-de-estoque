# 🧵 Desafio: Sistema de Contagem de Estoque com Threads

Este desafio propõe o desenvolvimento de um **sistema de controle de estoque concorrente**, onde múltiplos funcionários podem acessar simultaneamente o estoque de uma loja para **adicionar** ou **remover** itens.  
O objetivo é garantir que o valor final do estoque seja **consistente**, evitando problemas de **race condition** (condições de corrida).

---

## 🧠 Contexto

O estoque é representado por um número inteiro que indica a **quantidade de itens disponíveis**.  
Como vários usuários podem modificar o estoque ao mesmo tempo, é necessário implementar **mecanismos de sincronização** para evitar inconsistências nos cálculos.

---

## 🎯 Objetivos do Desafio

1. **Criar uma classe `Estoque`**:
   - Possuir um atributo `quantidade` representando o número de itens disponíveis.
   - Implementar métodos:
     - `adicionar(int quantidade)` → incrementa o estoque.
     - `remover(int quantidade)` → decrementa o estoque.
   - Caso seja solicitado remover mais itens do que há disponível, exibir uma **mensagem de erro**.

2. **Simular acessos concorrentes**:
   - Criar várias *threads* que executam operações de **adição** e **remoção** simultaneamente.

3. **Evitar problemas de concorrência**:
   - Garantir que o valor final do estoque permaneça correto mesmo com múltiplos acessos simultâneos.
   - Utilizar mecanismos como `synchronized`, `Lock` ou classes de `java.util.concurrent` (por exemplo, `AtomicInteger`).

4. **Exibir o resultado final**:
   - Após todas as threads finalizarem, mostrar o **valor final do estoque** no console.

---

## 💡 Dicas de Implementação (opcional)

- Use a classe `Thread` ou `ExecutorService` para criar e gerenciar as threads.
- Explore diferentes abordagens de sincronização:
  - `synchronized` (métodos ou blocos)
  - `ReentrantLock`
  - `AtomicInteger`
- Teste o programa com **diferentes quantidades de threads** e **operações** para validar a consistência do estoque.

---

## 📈 Exemplo de Saída Esperada

```text
Adicionando 5 itens ao estoque.
Removendo 2 itens do estoque.
Tentando remover 10 itens... Quantidade insuficiente!
Estoque final: 3 itens.
