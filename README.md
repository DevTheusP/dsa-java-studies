# DSA Studies — Cormen (CLRS)

Implementações de algoritmos e estruturas de dados em Java, seguindo o livro
**Introduction to Algorithms** (Cormen, Leiserson, Rivest, Stein).

O objetivo é consolidar tanto os fundamentos de DSA quanto as boas práticas de Java
(Generics, Interfaces, testes com JUnit 5).

---

## Estrutura do Repositório

```
dsa-studies/
├── src/
│   ├── main/java/com/persch/dsa/
│   │   ├── sorting/        # Algoritmos de ordenação
│   │   ├── structures/     # Pilha, Fila, Lista Encadeada, Hash
│   │   ├── trees/          # BST, Red-Black Tree
│   │   └── graphs/         # BFS, DFS, Dijkstra, Bellman-Ford...
│   └── test/java/com/persch/dsa/
├── docs/
│   ├── dsa/                # Notas sobre algoritmos e estruturas
│   └── java/               # Notas sobre conceitos de Java
└── README.md
```

---

## Trilha de Implementação

### Fase 1 — Fundamentos e Ordenação Básica (Cap. 1–4)
- [x] Insertion Sort
- [ ] Busca Linear e Busca Binária
- [ ] Merge Sort
- [ ] Problema do Subarranjo Máximo (Maximum Subarray)

### Fase 2 — Ordenação Rápida e Fila de Prioridades (Cap. 6–8)
- [ ] Max-Heap e Min-Heap
- [ ] Fila de Prioridade (Priority Queue)
- [ ] Heap Sort
- [ ] Quick Sort (pivô fixo e randomizado)
- [ ] Counting Sort
- [ ] Radix Sort
- [ ] Bucket Sort

### Fase 3 — Estruturas Elementares e Hash (Cap. 10–11)
- [ ] Pilha (Stack)
- [ ] Fila (Queue)
- [ ] Lista Duplamente Encadeada
- [ ] Tabela Hash com Encadeamento (Chaining)
- [ ] Tabela Hash com Endereçamento Aberto (Linear Probing)

### Fase 4 — Árvores (Cap. 12–13)
- [ ] Árvore de Busca Binária (BST)
- [ ] Travessias (In-order, Pre-order, Post-order)
- [ ] Árvore Red-Black

### Fase 5 — Programação Dinâmica e Algoritmos Gulosos (Cap. 15–16)
- [ ] Corte de Hastes (Rod Cutting)
- [ ] Maior Subsequência Comum (LCS)
- [ ] Mochila Fracionária (Fractional Knapsack)
- [ ] Codificação de Huffman

### Fase 6 — Grafos (Cap. 22–24)
- [ ] Representação (Lista e Matriz de Adjacência)
- [ ] Busca em Largura (BFS)
- [ ] Busca em Profundidade (DFS)
- [ ] Ordenação Topológica
- [ ] Union-Find (Disjoint Set)
- [ ] Kruskal (Árvore Geradora Mínima)
- [ ] Prim (Árvore Geradora Mínima)
- [ ] Dijkstra (Caminhos Mais Curtos)
- [ ] Bellman-Ford (Caminhos Mais Curtos)

### Fase 7 — Extras
- [ ] B-Trees
- [ ] KMP (Knuth-Morris-Pratt)

---

## Notas de Estudo

- [Interfaces em Java](docs/java/interfaces.md)
- [Generics em Java](docs/java/generics.md)
- [Insertion Sort](docs/dsa/sorting/insertion-sort.md)