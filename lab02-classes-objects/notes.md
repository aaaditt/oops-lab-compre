# Lab 2 — Classes, Objects, Constructors & Methods

> **Goal:** model real things (a movie ticket, a bank account) as **classes**, create **objects**, and give them **behaviour** through methods.

---

## 1. Class vs Object

- **Class** = blueprint (cookie-cutter). Says *what data* and *what actions* a thing has.
- **Object** = an actual instance built from the blueprint (the cookie). Lives on the **heap**.

```java
class MovieTicket {                 // blueprint
    String movieName;               // instance variables (fields / state)
    int numTickets;
    double ticketPrice;

    double calculateTotal() {       // method (behaviour)
        return numTickets * ticketPrice;
    }
}

MovieTicket t = new MovieTicket();  // 't' is a REFERENCE to an object on the heap
```

---

## 2. Instance vs static (class) variables

| | Instance variable | Static variable |
|---|---|---|
| Declared | `int count;` | `static int count;` |
| Copies | one **per object** | **one shared** by all objects |
| Accessed via | `obj.count` | `ClassName.count` |
| Typical use | name, balance, price | counter of objects created, constants |

- A **static method** can't use instance variables or `this` directly — there's no object!

---

## 3. Constructors

A special method that **initialises** a new object.
- Same name as the class, **no return type** (not even `void`).
- Runs automatically on `new`.

```java
class BankAccount {
    String accountHolder;
    double principal;

    // parameterised constructor
    BankAccount(String accountHolder, double principal) {
        this.accountHolder = accountHolder;   // this.field = parameter
        this.principal = principal;
    }
}
```

### Key rules
| Rule | Detail |
|---|---|
| **Default constructor** | Java gives you a free no-arg constructor **only if you write none** |
| Write any constructor → | free default disappears. `new BankAccount()` now = **compile error** |
| **Overloading** | multiple constructors with different parameter lists |
| `this(...)` | call another constructor of the same class — must be the **first line** |

### Why `this`?
When the parameter has the same name as the field, the parameter **shadows** the field.
```java
BankAccount(String accountHolder) {
    accountHolder = accountHolder;       // ❌ assigns param to itself — field stays null
    this.accountHolder = accountHolder;  // ✅
}
```

---

## 4. Methods

```java
returnType name(paramType p1, paramType p2) { ... return value; }
```
- `void` → returns nothing. Otherwise **must** `return` a value of that type.
- **Method overloading**: same name, different parameter list (type/number/order). Return type alone is **not** enough.

### Java is ALWAYS pass-by-value
- Primitive passed → a **copy** of the value. Changing it inside the method doesn't affect the caller.
- Object passed → a **copy of the reference**. Both point to the same object, so **changing the object's fields IS visible** to the caller. Reassigning the parameter (`p = new X()`) is **not**.

---

## 5. Formatting output

```java
System.out.printf("Total Amount: %.2f%n", 750.0);   // Total Amount: 750.00
String s = String.format("%-10s|%5d", "Tom", 42);  // left-pad / right-pad
```
| Specifier | For |
|---|---|
| `%d` | int/long |
| `%f`, `%.2f` | double/float (2 decimals) |
| `%s` | String (or anything — calls toString) |
| `%n` | newline |

---

## 🧪 Lab questions → files

| Q | Concept | File |
|---|---|---|
| 1 | class + constructor + methods | `Lab2Q1MovieTicket.java` |
| 2 | same pattern, simple interest | `Lab2Q2BankInterest.java` |
| D1 | static vs instance, this(...) chaining | `Lab2D1StaticVsInstance.java` |
| D2 | method overloading | `Lab2D2Overloading.java` |
| D3 | pass-by-value (primitive vs object) | `Lab2D3PassByValue.java` |

**Pattern you'll reuse in EVERY lab:**
1. Declare fields.
2. Constructor sets them with `this.x = x`.
3. A `calculate...()` method returns a computed value.
4. A `display...()` method prints.
5. `main` (in a separate tester/main class) reads input with `Scanner`, does `new`, calls methods.

---

## ✅ Check yourself

<details><summary>1. A class has only <code>Point(int x, int y)</code>. Does <code>new Point()</code> compile?</summary>

**No.** Once you write any constructor, Java stops providing the default no-arg one.
</details>

<details><summary>2. Can a constructor have a return type?</summary>

No. If you write `void MovieTicket()`, it becomes an ordinary **method** that happens to share the class name — not a constructor.
</details>

<details><summary>3. Ten objects are created. How many copies of a <code>static int count</code> exist?</summary>

**One** — static fields are shared by the whole class.
</details>

<details><summary>4. <code>void change(int x){ x = 99; }</code> — after <code>int a=5; change(a);</code> what is <code>a</code>?</summary>

Still **5**. Java passes a copy of the primitive.
</details>
