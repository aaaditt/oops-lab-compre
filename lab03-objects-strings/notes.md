# Lab 3 — Encapsulation, Comparing Objects & Strings

> **Goal:** design a class from a **class diagram** (Laptop), compare two objects, and do string processing.

---

## 1. Reading a UML class diagram

```
------------------------
|        Laptop        |   ← class name
------------------------
| - brand : String     |   ← fields   ( - = private )
| - processor : String |
| - price : double     |
------------------------
| + upgrade(String)    |   ← methods  ( + = public )
| + discount(double)   |
| + display() : void   |   ← ": void" = return type
------------------------
```

| Symbol | Access modifier |
|---|---|
| `-` | `private` |
| `+` | `public` |
| `#` | `protected` |
| `~` | default (package) |

---

## 2. Access modifiers

| Modifier | Same class | Same package | Subclass (other pkg) | Everywhere |
|---|---|---|---|---|
| `private` | ✅ | ❌ | ❌ | ❌ |
| *(default)* | ✅ | ✅ | ❌ | ❌ |
| `protected` | ✅ | ✅ | ✅ | ❌ |
| `public` | ✅ | ✅ | ✅ | ✅ |

---

## 3. Encapsulation (getters & setters)

**Hide data (`private`), expose controlled access (`public` methods).**

```java
class Laptop {
    private double price;
    public double getPrice() { return price; }          // getter
    public void setPrice(double price) {                // setter can VALIDATE
        if (price >= 0) this.price = price;
    }
}
```
Why? The object protects its own rules — nobody can set `price = -500` from outside.

---

## 4. Comparing objects

```java
Laptop cheaper = (l1.getPrice() < l2.getPrice()) ? l1 : l2;   // ternary picks an object
cheaper.display();
```
- `l1 == l2` → compares **references** (same object in memory?), NOT contents.
- To compare contents, compare fields (or override `equals()`).

---

## 5. Strings — the essentials

**Strings are immutable**: every "modifying" method returns a **new** String.
```java
String s = "hello";
s.toUpperCase();          // result thrown away! s is still "hello"
s = s.toUpperCase();      // ✅ now s = "HELLO"
```

### `==` vs `.equals()`
```java
String a = "hi";
String b = "hi";               // same literal → same object from the String pool
String c = new String("hi");   // forced NEW object on heap
a == b        // true  (same pooled object)
a == c        // false (different objects)
a.equals(c)   // true  (same characters)  ← ALWAYS use this for content
a.equalsIgnoreCase("HI")  // true
```

### Must-know methods

| Method | Example | Result |
|---|---|---|
| `length()` | `"Hello".length()` | 5 |
| `charAt(i)` | `"Hello".charAt(1)` | `'e'` |
| `substring(b)` / `substring(b, e)` | `"Hello".substring(1, 3)` | `"el"` (e excluded) |
| `indexOf(x)` | `"Hello".indexOf('l')` | 2 (−1 if absent) |
| `toUpperCase()` / `toLowerCase()` | | |
| `trim()` | `"  hi ".trim()` | `"hi"` |
| `contains(s)` | `"Hello".contains("ell")` | true |
| `startsWith(s)` / `endsWith(s)` | `"Hiabc".endsWith("abc")` | true |
| `replace(a, b)` | `"aXa".replace('a','b')` | `"bXb"` |
| `split(regex)` | `"a,b,c".split(",")` | `["a","b","c"]` |
| `compareTo(s)` | `"apple".compareTo("banana")` | negative |
| `toCharArray()` | | `char[]` |
| `String.valueOf(x)` | `String.valueOf(42)` | `"42"` |
| `Integer.parseInt(s)` | `Integer.parseInt("42")` | 42 |

---

## 🧪 Lab questions → files

| Q | Concept | File |
|---|---|---|
| 1 | class from UML, private fields, compare objects | `Lab3Q1Laptop.java` |
| 2 | `endsWith` + case-insensitive (toLowerCase) | `Lab3Q2EndsWith.java` |
| D1 | == vs equals, immutability | `Lab3D1StringEquality.java` |
| D2 | String methods tour, vowels, palindrome | `Lab3D2StringMethods.java` |
| D3 | encapsulation: private + validating setter | `Lab3D3Encapsulation.java` |

**Q2 idea:** lowercase both, then check `a.endsWith(b) || b.endsWith(a)`.

---

## ✅ Check yourself

<details><summary>1. <code>new String("x") == new String("x")</code>?</summary>

**false** — two distinct objects. `.equals()` would be true.
</details>

<details><summary>2. <code>"Hello".substring(1, 4)</code>?</summary>

`"ell"` — begin index included, end index excluded.
</details>

<details><summary>3. Why make fields private if we then add getters/setters anyway?</summary>

Control: setters can validate, fields can be made read-only (getter but no setter), and the internal representation can change without breaking callers.
</details>

<details><summary>4. After <code>String s="abc"; s.concat("d");</code> what is <code>s</code>?</summary>

`"abc"` — strings are immutable; the result of concat was discarded.
</details>
