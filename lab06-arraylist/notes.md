# Lab 6 — ArrayList

> **Goal:** use a **resizable** list to add, remove, update and search data — including lists of your own objects.

---

## 1. Why ArrayList over arrays?

| Array | ArrayList |
|---|---|
| Fixed size | **Grows/shrinks** automatically |
| Primitives or objects | **Objects only** (`Integer`, not `int`) |
| `arr.length` | `list.size()` |
| `arr[i]` | `list.get(i)` |
| No built-in add/remove | `add`, `remove`, `contains`, `indexOf`... |

```java
import java.util.ArrayList;

ArrayList<String> movies = new ArrayList<>();   // <String> = generic type (diamond <> infers it)
ArrayList<Integer> nums = new ArrayList<>();    // wrapper class, not int
```

### Wrapper classes & autoboxing
`int↔Integer`, `double↔Double`, `char↔Character`, `boolean↔Boolean`...
```java
nums.add(5);            // autoboxing: int 5 → Integer
int x = nums.get(0);    // unboxing: Integer → int
```

---

## 2. Core operations (all asked in the lab)

| Task | Code |
|---|---|
| add at end | `list.add("Joker")` |
| add at position | `list.add(0, "Avatar")` → shifts others right |
| get | `list.get(i)` |
| **update / replace** | `list.set(i, "Parasite")` (returns old value) |
| remove by index | `list.remove(2)` → 3rd element |
| remove by value | `list.remove("Titanic")` (first match; returns boolean) |
| search | `list.contains("Titanic")`, `list.indexOf("Titanic")` (−1 if absent) |
| size / empty | `list.size()`, `list.isEmpty()` |
| clear | `list.clear()` |
| print | `System.out.println(list)` → `[A, B, C]` (toString built-in) |

**Positions are 0-based:** "3rd movie" = index **2**, "last" = index `size() - 1`.

### ⚠️ remove(int) vs remove(Object) with Integer lists
```java
ArrayList<Integer> n = new ArrayList<>(Arrays.asList(10, 20, 30));
n.remove(1);                    // removes INDEX 1 → [10, 30]
n.remove(Integer.valueOf(10));  // removes VALUE 10 → [30]
```

---

## 3. Iterating

```java
for (int i = 0; i < list.size(); i++) System.out.println(list.get(i));  // index loop
for (String m : list) System.out.println(m);                            // for-each
```
**Never remove inside a for-each** → `ConcurrentModificationException`. Use an `Iterator` and `it.remove()`, or `list.removeIf(...)`.

---

## 4. ArrayList of objects

```java
class CartItem { String productName; int quantity; double price; ... }

ArrayList<CartItem> cart = new ArrayList<>();
cart.add(new CartItem("Laptop", 1, 45000));

// search by a field
for (CartItem c : cart)
    if (c.getProductName().equalsIgnoreCase(target)) { ...found... }

// filter
for (CartItem c : cart)
    if (c.getQuantity() > 2) c.display();
```
> `cart.contains(new CartItem("Laptop",1,45000))` is **false** unless you override `equals()` — it compares references by default. Search **by field** instead.

---

## 🧪 Lab questions → files

| Q | Concept | File |
|---|---|---|
| 1 | add / add(index) / remove / set / contains on `ArrayList<String>` | `Lab6Q1MovieList.java` |
| 2 | `ArrayList<CartItem>`, search & filter by field | `Lab6Q2ShoppingCart.java` |
| D1 | remove(int) vs remove(Object), set vs add | `Lab6D1RemoveTrap.java` |
| D2 | removing while looping (crashes on purpose) | `Lab6D2SafeRemoval.java` |
| D3 | Collections.sort/reverse/max, toString | `Lab6D3SortAndToString.java` |

---

## ✅ Check yourself

<details><summary>1. List is [A, B, C, D]. After <code>add(1,"X")</code> then <code>remove(3)</code>?</summary>

[A, X, B, C, D] → remove index 3 (C) → **[A, X, B, D]**.
</details>

<details><summary>2. Can you write <code>ArrayList&lt;int&gt;</code>?</summary>

**No** — generics need objects. Use `ArrayList<Integer>`.
</details>

<details><summary>3. Difference between <code>set(i, x)</code> and <code>add(i, x)</code>?</summary>

`set` **replaces** (size unchanged). `add` **inserts** and shifts (size + 1).
</details>

<details><summary>4. Why does printing an <code>ArrayList&lt;CartItem&gt;</code> show <code>CartItem@1b6d3586</code>?</summary>

CartItem doesn't override `toString()`. Override it to print meaningful text.
</details>
