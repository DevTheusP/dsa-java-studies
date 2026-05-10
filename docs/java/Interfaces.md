# Interfaces em Java

## O problema que elas resolvem

Imagine que você vai implementar 7 algoritmos de ordenação diferentes.
Sem interfaces, cada classe teria um nome de método diferente: `insertionSort()`,
`doMerge()`, `runQuick()`... O código que usa esses algoritmos precisaria saber
exatamente qual classe está usando em cada momento.

Com uma interface, você define um **contrato**: todo algoritmo de ordenação
**deve** ter um método `sort(T[] array)`. Quem usa não precisa saber qual
algoritmo está por baixo.

---

## Como funciona

Uma interface define **o que** um objeto deve fazer, mas não **como**.
A implementação fica nas classes que a utilizam.

```java
// O contrato — só define o "o quê"
public interface Sorter<T extends Comparable<T>> {
    void sort(T[] array);
}

// A implementação — define o "como"
public class InsertionSort<T extends Comparable<T>> implements Sorter<T> {
    @Override
    public void sort(T[] array) {
        // lógica do insertion sort aqui
    }
}
```

---

## Polimorfismo na prática

O maior benefício aparece quando você usa a **interface como tipo da variável**,
não a classe concreta:

```java
// Usando a interface como tipo
Sorter<Integer> sorter = new InsertionSort<>();
sorter.sort(array);

// Amanhã, para trocar o algoritmo, só muda essa linha:
Sorter<Integer> sorter = new MergeSort<>();
// O resto do código não precisa mudar nada.
```

Isso é chamado de **polimorfismo**: o mesmo código (`sorter.sort()`) se comporta
de formas diferentes dependendo de qual objeto está por baixo.

---

## No projeto

A interface `Sorter<T>` está em:
```
src/main/java/com/persch/dsa/sorting/Sorter.java
```


## Regras importantes

| Conceito | Detalhe |
|---|---|
| Métodos | São `public abstract` por padrão (não precisam dessa declaração explícita) |
| Atributos | São `public static final` por padrão (constantes) |
| Herança | Uma classe pode implementar **várias** interfaces ao mesmo tempo |
| `implements` | Palavra-chave usada pela classe para "assinar" o contrato |

---

## Analogia

Pense em uma tomada elétrica. A interface é o **padrão da tomada** (3 pinos, por
exemplo). Qualquer aparelho que seguir esse padrão pode ser plugado, seja uma
geladeira, um computador ou um liquidificador. Quem usa a tomada não precisa saber
o que está plugado — só precisa saber que o padrão é compatível.