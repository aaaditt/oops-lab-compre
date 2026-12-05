# Lab 4 — Arrays, Passing Arrays to Methods & Arrays of Objects

> **Goal:** store many values/objects, pass them to methods, and search them (count, min, max).

---

## 1. Array basics

```java
int[] arr = new int[5];            // 5 slots, all 0 (default)
int[] nums = {5, 2, 5, 8};         // declare + initialise
arr.length                          // 5  ← a FIELD, no ()   (String uses length() — a method!)
arr[0] = 10;                        // index 0 .. length-1
arr[5] = 1;                         // 💥 ArrayIndexOutOfBoundsException
```

| Element type | Default value |
|---|---|
| `int`, `long`, ... | 0 |
| `double` | 0.0 |
| `boolean` | false |
| `char` | `'\u0000'` |
| any object (`String`, `Car`) | **null** |

### Reading n values from the user
```java
int n = sc.nextInt();
int[] a = new int[n];
for (int i = 0; i < n; i++) a[i] = sc.nextInt();
```

### Enhanced for-loop (for-each)
```java
for (int x : a) System.out.print(x + " ");   // read-only walk; no index available
```

---

## 2. Passing arrays to methods

```java
static int countKey(int[] arr, int key) {
    int count = 0;
    for (int x : arr) if (x == key) count++;
    return count;
}
// call:
int c = countKey(a, 5);
```
- The method receives a **copy of the reference** → it works on the **same array**.
  Changing `arr[i]` inside the method changes the caller's array.

---

## 3. ⭐ Array of objects — the TWO-step trap

```java
Car[] cars = new Car[3];     // step 1: creates 3 EMPTY slots (all null). NO Car objects yet!
cars[0].calcTotal();         // 💥 NullPointerException

for (int i = 0; i < 3; i++)
    cars[i] = new Car(...);  // step 2: create each object
```
> `new Car[3]` creates the **array**, not the cars. This is asked **constantly**.

---

## 4. Find min / max object — the pattern

```java
Car min = cars[0];                       // assume first is smallest
for (int i = 1; i < cars.length; i++)
    if (cars[i].getGrandTotal() < min.getGrandTotal())
        min = cars[i];
min.display();
```
Same pattern for max, second-largest (track two variables), longest name, etc.

---

## 5. Useful helpers in `java.util.Arrays`

```java
Arrays.sort(a);                       // ascending
Arrays.toString(a);                   // "[2, 5, 5, 8]"  ← printing `a` directly gives [I@1b6d3586
Arrays.fill(a, 0);
int[] b = Arrays.copyOf(a, a.length);
```

---

## 🧪 Lab questions → files

| Q | Concept | File |
|---|---|---|
| 1 | array input, pass array to function, count key | `Lab4Q1CountKey.java` |
| 2 | array of objects, calc methods, find min | `Lab4Q2CarShowroom.java` |
| D1 | defaults, printing, arrays are references | `Lab4D1ArrayBasics.java` |
| D2 | null slots in object arrays (crashes on purpose) | `Lab4D2NullObjects.java` |
| D3 | min / max / avg / second largest / reverse | `Lab4D3MinMaxSecond.java` |

**Q2 formulas:** `total = baseCost + exciseDuty + salesTax`, `grandTotal = total * 0.9` (10% off).

---

## ✅ Check yourself

<details><summary>1. <code>String[] s = new String[3]; System.out.println(s[0].length());</code></summary>

**NullPointerException** — `s[0]` is `null`.
</details>

<details><summary>2. <code>arr.length</code> vs <code>str.length()</code>?</summary>

Arrays: `length` is a **field**. Strings: `length()` is a **method**. (ArrayList: `size()`.)
</details>

<details><summary>3. Method does <code>arr[0] = 99;</code> — does the caller see it?</summary>

**Yes** — the method got a copy of the reference, pointing to the same array.
</details>

<details><summary>4. How to find the second largest in one pass?</summary>

Keep `first` and `second`. If `x > first`: `second = first; first = x;` else if `x > second && x != first`: `second = x`. See `Lab4D3MinMaxSecond.java`.
</details>
