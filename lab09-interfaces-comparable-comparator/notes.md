# Lab 9 — Interfaces, Multiple Inheritance, Comparable & Comparator

> **Goal:** use interfaces as **contracts**, achieve multiple inheritance, and **sort objects** naturally (Comparable) or in custom ways (Comparator).

---

# Part A — Interfaces

## 1. What is an interface?

A **contract**: "any class that implements me promises to have these methods."

```java
interface Playable {
    void playGame(String gameName);          // implicitly public abstract
}
interface Connectable {
    void connectController(String type);
}

class GamingConsole implements Playable, Connectable {   // ✅ MULTIPLE interfaces
    public void playGame(String g) { ... }               // MUST be public
    public void connectController(String t) { ... }
}
```

### Rules
| Rule | Detail |
|---|---|
| Methods | `public abstract` by default (Java 8+ also allows `default` and `static` methods with bodies) |
| Variables | always `public static final` (constants) |
| Objects | **can't** do `new Playable()` |
| Implementing | class must implement **all** abstract methods, else it must be declared `abstract` |
| Visibility | implementing methods **must be `public`** (can't reduce visibility) — common compile error! |
| Multiple | a class can `implements A, B, C`; an interface can `extends` many interfaces |
| Order | `class X extends Parent implements A, B` (extends first) |

### Why does this solve the diamond problem?
Interfaces (traditionally) have **no method bodies**, so two interfaces declaring the same method don't conflict — the class supplies the one implementation.

## 2. Abstract class vs Interface ⭐

| | Abstract class | Interface |
|---|---|---|
| Keyword | `abstract class` / `extends` | `interface` / `implements` |
| Multiple inheritance | ❌ one only | ✅ many |
| Method bodies | abstract **and** concrete | abstract (+ `default`/`static` since Java 8) |
| Fields | any kind | only `public static final` constants |
| Constructors | ✅ yes | ❌ no |
| Use for | "is-a" with shared code | "can-do" capability |

## 3. Interface as a type (polymorphism)
```java
Playable p = new GamingConsole();   // reference of interface type
p.playGame("Fortnite");             // ✅
p.connectController("Wireless");    // ❌ compile error — Playable doesn't know this method
```

---

# Part B — Sorting objects

`Collections.sort(list)` doesn't know how to compare *your* objects. You tell it — two ways:

## 4. Comparable — the **natural** order (inside the class)

```java
class Student implements Comparable<Student> {
    double gpa;
    @Override
    public int compareTo(Student other) {
        return Double.compare(this.gpa, other.gpa);   // ascending by GPA
    }
}
Collections.sort(students);    // uses compareTo
```

### compareTo contract
| Return | Meaning |
|---|---|
| **negative** | `this` comes **before** `other` |
| **0** | equal |
| **positive** | `this` comes **after** `other` |

- Ascending numbers: `Double.compare(this.x, o.x)` / `Integer.compare(...)`.
- **Descending**: swap → `Double.compare(o.x, this.x)`.
- Strings: `this.name.compareTo(o.name)` (already a Comparable).
- ⚠️ `return (int)(this.gpa - o.gpa);` is **WRONG** for doubles: 3.9 − 3.6 = 0.3 → `(int)` = 0 → "equal"!

## 5. Comparator — **custom / multiple** orders (outside the class)

```java
class PriceComparator implements Comparator<Vehicle> {
    @Override
    public int compare(Vehicle a, Vehicle b) {
        return Double.compare(a.price, b.price);
    }
}
class ModelComparator implements Comparator<Vehicle> {
    public int compare(Vehicle a, Vehicle b) {
        return a.model.compareTo(b.model);
    }
}
Collections.sort(vehicles, new PriceComparator());
Collections.sort(vehicles, new ModelComparator());
```

Java 8 shortcuts (nice to know, not required):
```java
vehicles.sort((a, b) -> Double.compare(a.price, b.price));   // lambda
vehicles.sort(Comparator.comparing(v -> v.model));
```

## 6. Comparable vs Comparator ⭐

| | Comparable | Comparator |
|---|---|---|
| Package | `java.lang` | `java.util` |
| Method | `compareTo(T o)` — **1** param | `compare(T a, T b)` — **2** params |
| Where | **inside** the class being sorted | **separate** class (or lambda) |
| How many orders | **one** natural order | **any number** |
| Modifies class? | yes | no (works even on classes you can't edit) |
| Sort call | `Collections.sort(list)` | `Collections.sort(list, comparator)` |

---

## 🧪 Lab questions → files

| Q | Concept | File |
|---|---|---|
| 1 | 2 interfaces → 1 class (multiple inheritance) | `Lab9Q1GamingConsole.java` |
| 2 | Comparable, sort by GPA ascending | `Lab9Q2StudentSort.java` |
| 3 | 2 Comparators (price, model) | `Lab9Q3VehicleSort.java` |
| D1 | interface constants, default methods, interface refs | `Lab9D1InterfaceRules.java` |
| D2 | abstract class | `Lab9D2AbstractClass.java` |
| D3 | 4 ways to sort + the (int)(a-b) bug | `Lab9D3SortingWays.java` |

---

## ✅ Check yourself

<details><summary>1. Implementing an interface method without <code>public</code> — what happens?</summary>

**Compile error**: "attempting to assign weaker access privileges".
</details>

<details><summary>2. A variable declared in an interface is implicitly…?</summary>

`public static final`.
</details>

<details><summary>3. How do you sort by GPA <b>descending</b> with Comparable?</summary>

`return Double.compare(other.gpa, this.gpa);`
</details>

<details><summary>4. You need to sort Students by name sometimes and roll number other times. Comparable or Comparator?</summary>

**Comparator** — one class per ordering (Comparable gives just one natural order).
</details>

<details><summary>5. Can an interface extend another interface? Can it implement one?</summary>

It can **extend** (even multiple). It can never **implement**.
</details>
