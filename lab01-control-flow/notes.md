# Lab 1 — Control Flow, Input & Output

> **Goal:** write logic-driven programs using `if/else`, loops, `switch`, and `Scanner` input.

---

## 1. Anatomy of a Java program

```java
import java.util.Scanner;          // bring in a class from a package

public class Hello {               // file MUST be named Hello.java
    public static void main(String[] args) {   // entry point
        System.out.println("Hi");  // print + newline
    }
}
```

| Piece | Meaning |
|---|---|
| `public` | visible everywhere (JVM needs to call `main`) |
| `static` | belongs to the class → JVM can call it **without creating an object** |
| `void` | returns nothing |
| `String[] args` | command-line arguments |

**Exam trap:** the `public` class name must match the file name exactly (case-sensitive).

---

## 2. Primitive data types

| Type | Size | Example | Default (as field) |
|---|---|---|---|
| `byte` | 1 B | `byte b = 10;` | 0 |
| `short` | 2 B | `short s = 300;` | 0 |
| `int` | 4 B | `int n = 7;` | 0 |
| `long` | 8 B | `long big = 9000000000L;` | 0L |
| `float` | 4 B | `float f = 3.5f;` ← **needs `f`** | 0.0f |
| `double` | 8 B | `double d = 3.5;` | 0.0 |
| `char` | 2 B | `char c = 'A';` (single quotes) | `'\u0000'` |
| `boolean` | — | `boolean ok = true;` | false |

- **Local variables have NO default value** — using one before assigning is a compile error.
- `String` is **not** primitive — it's a class (reference type).

### Type casting
```java
int i = 10;
double d = i;          // widening: automatic
double x = 9.78;
int y = (int) x;       // narrowing: explicit cast → 9 (truncates, doesn't round)
int a = 7, b = 2;
System.out.println(a / b);          // 3   ← integer division!
System.out.println((double) a / b); // 3.5
```

---

## 3. Reading input with `Scanner`

```java
Scanner sc = new Scanner(System.in);
int n       = sc.nextInt();
double d    = sc.nextDouble();
String word = sc.next();       // reads ONE word (stops at space)
String line = sc.nextLine();   // reads the WHOLE line
```

### ⚠️ The classic `nextInt()` + `nextLine()` bug
```java
int age = sc.nextInt();        // user types "20⏎" → reads 20, leaves "⏎" in buffer
String name = sc.nextLine();   // reads the leftover "⏎" → name = ""  😱
```
**Fix:** add an extra `sc.nextLine();` after `nextInt()` to eat the newline.

---

## 4. if / else if / else

```java
if (guess == fav)       System.out.println("Correct!");
else if (guess < fav)   System.out.println("Too low!");
else                    System.out.println("Too high!");
```
- Comparing **numbers** → `==`. Comparing **Strings** → `.equals()` (see Lab 3).

---

## 5. Loops

```java
for (int i = 1; i <= 10; i++) { ... }   // known number of iterations

int i = 1;
while (i <= 10) { ...; i++; }             // checks BEFORE each run (may run 0 times)

int j = 1;
do { ...; j++; } while (j <= 10);         // checks AFTER → runs AT LEAST once  (note the ; )
```
- `break` → exit the loop immediately. `continue` → skip to next iteration.

---

## 6. switch-case

```java
switch (day) {
    case 1: System.out.println("Monday"); break;
    case 2: System.out.println("Tuesday"); break;
    ...
    default: System.out.println("Invalid input");
}
```
- **Forgetting `break` → fall-through**: execution continues into the next case!
- Works with `int`, `char`, `String`, enums. **Not** with `double`, `float`, `long`, `boolean`.

---

## 🧪 Lab questions → files

| Q | Concept | File |
|---|---|---|
| 1 | if / else-if / else | `Lab1Q1GuessNumber.java` |
| 2 | for / while / do-while | `Lab1Q2MultiplicationTable.java` |
| 3 | switch-case | `Lab1Q3DayOfWeek.java` |
| D1 | casting, integer division, concat order | `Lab1D1Casting.java` |
| D2 | switch fall-through | `Lab1D2SwitchFallThrough.java` |
| D3 | break / continue / do-while runs once | `Lab1D3BreakContinue.java` |
| D4 | nextInt + nextLine bug (interactive) | `Lab1D4NextLineBug.java` |

---

## ✅ Check yourself

<details><summary>1. What does <code>System.out.println(5 / 2 * 2.0);</code> print?</summary>

`4.0` — `5/2` is integer division = `2`, then `2 * 2.0 = 4.0`.
</details>

<details><summary>2. Minimum times a do-while body runs? A while body?</summary>

do-while: **1**. while: **0**.
</details>

<details><summary>3. What happens if you remove all <code>break</code>s and input 6 in the day switch?</summary>

Prints Saturday, Sunday, *and* "Invalid input" — fall-through runs every case below the match.
</details>

<details><summary>4. Why can <code>main</code> be called without an object?</summary>

It's `static` — it belongs to the class itself, not to any instance.
</details>
