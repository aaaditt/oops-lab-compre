# Lab 5 — StringTokenizer, StringBuffer & 2D Arrays

> **Goal:** split text into words, build/modify strings efficiently, and arrange data in a matrix.

---

## 1. StringTokenizer — split a string into tokens

```java
import java.util.StringTokenizer;

StringTokenizer st = new StringTokenizer("Stop spam now");          // default delimiter: whitespace
StringTokenizer st2 = new StringTokenizer("a,b;c", ",;");           // custom delimiters (each char)

while (st.hasMoreTokens()) {
    String word = st.nextToken();
}
st.countTokens();   // tokens REMAINING (decreases as you call nextToken)
```

| Method | Does |
|---|---|
| `hasMoreTokens()` | any tokens left? |
| `nextToken()` | return next token |
| `countTokens()` | how many are left |

> Modern alternative: `str.split(" ")` → returns an array. Use StringTokenizer when the lab asks for it.

---

## 2. StringBuffer — a **mutable** string

`String` is immutable → `s = s + x` in a loop creates a new object every time.
`StringBuffer` changes **itself in place**.

```java
StringBuffer sb = new StringBuffer("Hello");
sb.append(" World");      // Hello World
sb.insert(0, ">> ");      // >> Hello World
sb.reverse();             // dlroW olleH >>
sb.deleteCharAt(0);
sb.delete(0, 3);          // remove [0,3)
sb.replace(0, 2, "XY");
sb.setCharAt(0, 'Z');
sb.length();
sb.toString();            // back to String
```

### String vs StringBuffer vs StringBuilder

| | String | StringBuffer | StringBuilder |
|---|---|---|---|
| Mutable? | ❌ | ✅ | ✅ |
| Thread-safe? | ✅ (immutable) | ✅ synchronized | ❌ |
| Speed | slow for repeated changes | medium | fastest |
| Has `reverse()` | ❌ | ✅ | ✅ |

**Exam trap:** `sb1.equals(sb2)` on StringBuffers compares **references**, not content! Use `sb1.toString().equals(sb2.toString())`.

---

## 3. 2D arrays (matrices)

```java
int[][] m = new int[2][4];         // 2 rows, 4 columns
int[][] g = { {1,2,3}, {4,5,6} };  // initialiser

m.length        // number of ROWS (2)
m[0].length     // number of COLUMNS in row 0 (4)

for (int i = 0; i < m.length; i++) {          // rows
    for (int j = 0; j < m[i].length; j++) {   // columns
        System.out.print(m[i][j] + " ");
    }
    System.out.println();                     // newline after each row
}
```

### ⭐ 1D index → 2D position (the SeatingChart trick)
For a string filled **row by row** into `rows × cols`:
```
char at position k  →  row = k / cols,  col = k % cols
cell (i, j)         →  k = i * cols + j
```
"ABCDEFGH", 2×4:
```
A B C D      ← k = 0..3   (i = 0)
E F G H      ← k = 4..7   (i = 1)
```
Always check `rows * cols == label.length()` (or at least `>=`) to avoid `StringIndexOutOfBoundsException`.

### Jagged arrays
```java
int[][] jag = new int[3][];   // rows can have DIFFERENT lengths
jag[0] = new int[1];
jag[1] = new int[4];
```

---

## 🧪 Lab questions → files

| Q | Concept | File |
|---|---|---|
| 1 | StringTokenizer + StringBuffer.reverse() on each word | `Lab5Q1SMSFilter.java` |
| 2 | string → 2D char matrix | `Lab5Q2SeatingChart.java` |
| D1 | StringTokenizer delimiters & countTokens | `Lab5D1Tokenizer.java` |
| D2 | StringBuffer methods, equals trap | `Lab5D2StringBuffer.java` |
| D3 | matrix: transpose, row sums, 1D→2D, jagged | `Lab5D3Matrix.java` |

---

## ✅ Check yourself

<details><summary>1. <code>st.countTokens()</code> after calling <code>nextToken()</code> once on "a b c"?</summary>

**2** — it counts tokens *remaining*.
</details>

<details><summary>2. Why is StringBuffer preferred over String when building a string in a loop?</summary>

String is immutable, so each `+` makes a new object. StringBuffer modifies one object in place.
</details>

<details><summary>3. For a 3×5 matrix stored row-wise from a 1D string, where does index 11 go?</summary>

row = 11 / 5 = **2**, col = 11 % 5 = **1**.
</details>

<details><summary>4. <code>new StringBuffer("a").equals(new StringBuffer("a"))</code>?</summary>

**false** — StringBuffer does not override `equals()`.
</details>
