# Generics em Java

## O problema que eles resolvem

Sem Generics, você teria que criar uma classe de ordenação para cada tipo:
`InsertionSortInt`, `InsertionSortString`, `InsertionSortDouble`...

Com Generics, você escreve a lógica **uma vez** e ela funciona para qualquer tipo.

---

## Sintaxe básica

O `T` é um **parâmetro de tipo** — um "coringa" que será substituído pelo tipo
real quando você instanciar a classe.

```java
// T é o parâmetro de tipo (poderia ser qualquer nome, mas T é convencional)
public class InsertionSort<T> {
    public void sort(T[] array) { ... }
}

// Na hora de usar, você informa o tipo real
InsertionSort<Integer> sorter = new InsertionSort<>();
InsertionSort<String>  sorter = new InsertionSort<>();
```

---

## Bounded Type Parameters (`extends`)

No projeto, usamos `<T extends Comparable<T>>`. Isso é uma **restrição**.

```java
public interface Sorter<T extends Comparable<T>> {
    void sort(T[] array);
}
```

**Por que essa restrição é necessária?**

Para ordenar, o algoritmo precisa comparar dois elementos: `A > B`?
Sem a restrição, o compilador não saberia se `T` tem um método de comparação.
Com `extends Comparable<T>`, você garante que `T` sempre terá o método
`.compareTo()`, que retorna:

| Retorno | Significado |
|---|---|
| Negativo | `this` é menor que o argumento |
| Zero | São iguais |
| Positivo | `this` é maior que o argumento |

```java
// Dentro do InsertionSort, podemos usar .compareTo() com segurança
while (j >= 0 && array[j].compareTo(key) > 0) {
    // array[j] é maior que key → mover para frente
}
```

---

## Quem já implementa `Comparable`?

Os tipos mais comuns do Java já implementam `Comparable` nativamente:

- `Integer`, `Double`, `Float`, `Long`
- `String`
- `Character`
- `LocalDate`, `LocalDateTime`

Ou seja, o seu `InsertionSort<T>` já funciona com todos esses tipos sem nenhuma
configuração extra.

---

## Criando seu próprio tipo comparável

Se você quiser ordenar uma classe customizada (ex: um `Node` de árvore), basta
implementar `Comparable`:

```java
public class Node implements Comparable<Node> {
    int value;

    @Override
    public int compareTo(Node other) {
        return Integer.compare(this.value, other.value);
    }
}

// Agora isso funciona:
Sorter<Node> sorter = new InsertionSort<>();
```

---

## No projeto

Generics com bounded type aparecem em:
- `Sorter<T extends Comparable<T>>` — a interface base de todos os sorts


À medida que avançar no Cormen, os mesmos Generics vão aparecer nas
árvores (`BST<T>`, `RedBlackTree<T>`) e nas estruturas elementares
(`Stack<T>`, `LinkedList<T>`).