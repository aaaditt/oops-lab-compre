# Lab 7 — LinkedList & Menu-Driven Programs

> **Goal:** use `LinkedList` for dynamic data, and build a **menu-driven** program with add / remove / update / display.

---

## 1. How a LinkedList is stored

```
 head                                    tail
 [Milk | •]──►[Bread | •]──►[Eggs | •]──►null      (Java's is actually DOUBLY linked: each node also points back)
```
- Each **node** holds data + link(s) to neighbours. Not contiguous in memory.
- Insert/delete at the ends = just relink → **O(1)**.
- `get(i)` must walk from an end → **O(n)**.

---

## 2. ArrayList vs LinkedList ⭐ (frequent viva/theory question)

| | ArrayList | LinkedList |
|---|---|---|
| Internal | dynamic **array** | **doubly linked** nodes |
| `get(i)` random access | **fast** O(1) | slow O(n) |
| insert/delete at **start/middle** | slow (shift elements) | **fast** (relink) once there |
| insert/delete at end | fast (amortised) | fast |
| Memory | less | more (stores links) |
| Extra methods | — | `addFirst`, `addLast`, `removeFirst`, `getFirst`, `peek`, `poll`, `push`, `pop` (also a Queue/Deque) |
| Use when | lots of **reading** by index | lots of **inserting/removing** |

Both implement the `List` interface → **same core methods**: `add`, `remove`, `set`, `get`, `contains`, `indexOf`, `size`.

---

## 3. LinkedList-specific methods

```java
LinkedList<String> cart = new LinkedList<>();
cart.add("Milk");          // end
cart.addFirst("Bread");    // start
cart.addLast("Eggs");      // end
cart.getFirst(); cart.getLast();
cart.removeFirst(); cart.removeLast();
```

---

## 4. ⭐ The menu-driven template (reuse for Lab 7, Lab 8 and any compre question)

```java
Scanner sc = new Scanner(System.in);
int choice;
do {
    System.out.println("1. Add  2. Remove  3. Update  4. Display  5. Exit");
    System.out.print("Enter choice: ");
    choice = sc.nextInt();
    sc.nextLine();                         // eat newline before reading names!
    switch (choice) {
        case 1: ...; break;
        case 2: ...; break;
        case 3: ...; break;
        case 4: ...; break;
        case 5: System.out.println("Program terminated."); break;
        default: System.out.println("Invalid choice");
    }
} while (choice != 5);
```

### Validation checklist (the lab asks for "appropriate messages")
- **Empty cart** before remove/update/display → `if (cart.isEmpty())`.
- **Item not found** on remove → `cart.remove(name)` returns `false`.
- **Bad index** on update → check `0 <= idx < size()` (otherwise `IndexOutOfBoundsException`).

---

## 🧪 Lab questions → files

| Q | Concept | File |
|---|---|---|
| 1 | `LinkedList<String>` + menu (add/remove/update/display) | `Lab7Q1ShoppingCart.java` |
| D1 | addFirst/Last, queue & stack | `Lab7D1LinkedListMethods.java` |
| D2 | ArrayList vs LinkedList speed race | `Lab7D2SpeedRace.java` |

> The lab's sample output shows a trailing `null` after the cart — that's a formatting artifact in the handout; don't reproduce it.
> The handout's sample run is out of order (it displays "Whole Eggs (12)" before the update happens), so it doesn't pin down whether the update index is 0- or 1-based. Our solution asks for a **1-based position** and converts with `pos - 1` — in the exam, **just state which convention you use** in the prompt text.

---

## ✅ Check yourself

<details><summary>1. Which is faster for <code>get(5000)</code> on 10,000 elements?</summary>

**ArrayList** — direct index. LinkedList has to walk ~5000 nodes.
</details>

<details><summary>2. What does <code>list.remove("Bread")</code> return if "Bread" isn't there?</summary>

`false` (no exception).
</details>

<details><summary>3. Why put <code>sc.nextLine()</code> right after reading the menu choice?</summary>

`nextInt()` leaves the newline in the buffer; the next `nextLine()` (item name) would read an empty string.
</details>

<details><summary>4. Name 2 methods LinkedList has that ArrayList doesn't.</summary>

`addFirst`, `addLast`, `removeFirst`, `getFirst`, `peek`, `poll`, `push`, `pop`...
</details>
