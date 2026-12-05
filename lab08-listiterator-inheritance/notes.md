# Lab 8 — ListIterator, Inheritance (`extends`, `super`) & Overriding

> **Goal:** move a cursor through a list with `ListIterator`; reuse code via **inheritance**, and call parent members with `super`.

---

# Part A — ListIterator

## 1. The cursor model ⭐

A ListIterator's cursor sits **between** elements, never *on* one.

```
 list:      Buy groceries   Finish lab report   Call plumber
 cursor:  ^               ^                   ^              ^
        pos 0           pos 1               pos 2          pos 3
```
- `next()` → returns the element to the **right**, moves cursor right.
- `previous()` → returns the element to the **left**, moves cursor left.
- `next()` then `previous()` returns the **same** element twice.

## 2. Methods

| Method | Does | Rule |
|---|---|---|
| `hasNext()` / `hasPrevious()` | anything to the right/left? | check before moving! |
| `next()` / `previous()` | move + return element | throws `NoSuchElementException` at the boundary |
| `nextIndex()` / `previousIndex()` | index of element to the right/left | |
| `add(x)` | inserts **at the cursor** (before what `next()` would return) | allowed any time |
| `set(x)` | replaces the **last element returned** by next/previous | ❌ `IllegalStateException` if nothing returned yet, or right after add/remove |
| `remove()` | removes the **last element returned** | ❌ same rule; can't call twice in a row |

```java
List<String> tasks = new ArrayList<>(...);
ListIterator<String> it = tasks.listIterator();
if (it.hasNext()) System.out.println(it.next());
it.add("Pay electricity bill");     // goes after the one we just passed
```

### Iterator vs ListIterator
| Iterator | ListIterator |
|---|---|
| any Collection | **List** only |
| forward only | forward **and** backward |
| `remove()` | `remove()`, `add()`, `set()`, indexes |

---

# Part B — Inheritance

## 3. `extends` — IS-A relationship

```java
class ElectronicDevice {                 // parent / superclass / base
    protected String brand;
    protected boolean powerStatus;
    void displayStatus() { ... }
}

class Smartphone extends ElectronicDevice {   // child / subclass / derived
    private String operatingSystem;            // child ADDS its own fields
    void showDetails() {
        super.displayStatus();                 // reuse parent method
        System.out.println("Operating System: " + operatingSystem);
    }
}
```
"A Smartphone **is an** ElectronicDevice" → gets all its non-private members for free.

### Types of inheritance in Java
| Type | Allowed with classes? |
|---|---|
| Single (A ← B) | ✅ |
| Multilevel (A ← B ← C) | ✅ |
| Hierarchical (A ← B, A ← C) | ✅ |
| **Multiple (A, B ← C)** | ❌ — use **interfaces** (Lab 9) |

Why no multiple? **Diamond problem**: if both parents define `show()`, which one does the child get?

- Every class secretly extends **`Object`** (gives `toString`, `equals`, `hashCode`).
- `private` members are **not inherited** (not accessible) → use `protected` or getters.
- Constructors are **not inherited**.

## 4. `super` — three uses

| Use | Example | Note |
|---|---|---|
| Call parent constructor | `super(brand, status);` | must be **first line** of child constructor |
| Call parent method | `super.displayInfo();` | esp. when overridden |
| Access parent field | `super.balance` | when child has a field with the same name |

**Constructor chaining:** creating a child **always** runs the parent constructor first. If you don't write `super(...)`, Java inserts `super()` (no-arg) automatically → **compile error if the parent has no no-arg constructor!**

## 5. Method overriding ⭐

Child redefines a parent method with the **same signature**.

```java
class Account { void displayAccountInfo() { ... } }

class CheckingAccount extends Account {
    @Override                          // compiler checks you really override (catches typos)
    void displayAccountInfo() {
        super.displayAccountInfo();    // parent's version first
        System.out.println("Overdraft Limit: " + overdraftLimit);
    }
}
```

### Overloading vs Overriding (asked EVERY year)

| | Overloading | Overriding |
|---|---|---|
| Where | same class | parent ↔ child |
| Signature | **different** params | **same** params |
| Return type | can differ | same (or subtype) |
| Access | any | **can't be more restrictive** (public → private ❌) |
| Resolved | compile time (static polymorphism) | **runtime** (dynamic polymorphism) |
| `static`/`private`/`final` methods | can overload | **cannot** override |

### Runtime polymorphism (dynamic method dispatch)
```java
Account a = new CheckingAccount(...);   // parent reference, child object  (upcasting)
a.displayAccountInfo();                  // runs CheckingAccount's version — decided at RUNTIME
```
The **object type** picks the overridden method; the **reference type** decides what you're *allowed* to call.

### `final` keyword
| On | Means |
|---|---|
| variable | constant |
| method | can't be overridden |
| class | can't be extended (e.g. `String`) |

---

## 🧪 Lab questions → files

| Q | Concept | File |
|---|---|---|
| 1 | ListIterator menu: next/previous/add/set/remove | `Lab8Q1TodoManager.java` |
| 2 | `extends` + `super.method()` (no overriding) | `Lab8Q2Smartphone.java` |
| 3 | overriding + `super.method()` + `super(...)` | `Lab8Q3CheckingAccount.java` |
| D1 | cursor walk, set/add, IllegalStateException | `Lab8D1CursorWalk.java` |
| D2 | constructor order, multilevel | `Lab8D2ConstructorOrder.java` |
| D3 | overriding, runtime polymorphism, overloading | `Lab8D3Polymorphism.java` |

---

## ✅ Check yourself

<details><summary>1. List [A, B, C]. <code>it.next(); it.next(); it.previous();</code> returns?</summary>

`B` — after two nexts cursor is between B and C; previous returns B.
</details>

<details><summary>2. Calling <code>it.set("X")</code> right after creating the iterator?</summary>

`IllegalStateException` — no element has been returned yet.
</details>

<details><summary>3. Parent has only <code>Parent(int x)</code>. Child constructor has no <code>super(...)</code>. What happens?</summary>

**Compile error** — Java inserts `super()`, but Parent has no no-arg constructor.
</details>

<details><summary>4. <code>Account a = new CheckingAccount(); a.displayAccountInfo();</code> — whose method runs?</summary>

**CheckingAccount's** — runtime polymorphism uses the actual object's type.
</details>

<details><summary>5. Can you override a static method?</summary>

No — a same-signature static method in the child **hides** the parent's; it's not polymorphic.
</details>
