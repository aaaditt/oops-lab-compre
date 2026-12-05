# Lab 10 — Exception Handling

> **Goal:** handle runtime errors with `try / catch / finally`, create them with `throw`, and declare them with `throws` — so the program **doesn't crash**.

---

## 1. What is an exception?

An **event that disrupts normal flow** at runtime. If nobody catches it → the program **terminates abnormally** and prints a stack trace.

```java
String s = "Hello";
s.charAt(10);    // 💥 StringIndexOutOfBoundsException — program dies here
System.out.println("never printed");
```

## 2. Hierarchy ⭐

```
                 Throwable
              /             \
          Error            Exception
   (OutOfMemoryError,     /           \
    StackOverflowError)  IOException,   RuntimeException  ← UNCHECKED
     don't catch these   SQLException     ├─ ArithmeticException
                         ← CHECKED        ├─ NullPointerException
                                          ├─ IndexOutOfBoundsException
                                          │    ├─ ArrayIndexOutOfBoundsException
                                          │    └─ StringIndexOutOfBoundsException
                                          ├─ IllegalArgumentException
                                          │    └─ NumberFormatException
                                          ├─ ClassCastException
                                          └─ InputMismatchException (Scanner)
```

| | Checked | Unchecked |
|---|---|---|
| Extends | `Exception` (not Runtime) | `RuntimeException` |
| Checked by | **compiler** — must catch or declare `throws` | nobody — optional |
| Cause | outside world (file missing, network) | **programming bugs** |
| Examples | `IOException`, `FileNotFoundException` | NPE, AIOOBE, ArithmeticException |

## 3. Common runtime exceptions — what triggers each

| Code | Exception |
|---|---|
| `10 / 0` | `ArithmeticException` (but `10.0 / 0` = `Infinity`, no exception!) |
| `arr[5]` on length 5 | `ArrayIndexOutOfBoundsException` |
| `"Hi".charAt(5)` | `StringIndexOutOfBoundsException` |
| `list.get(9)` on small list | `IndexOutOfBoundsException` |
| `String s = null; s.length();` | `NullPointerException` |
| `Integer.parseInt("abc")` | `NumberFormatException` |
| `sc.nextInt()` when user types "abc" | `InputMismatchException` |

---

## 4. try / catch / finally

```java
try {
    // risky code
} catch (StringIndexOutOfBoundsException e) {
    System.out.println("Error: Position out of range.");
} catch (Exception e) {                      // general catch LAST
    System.out.println("Something else: " + e.getMessage());
} finally {
    // ALWAYS runs — exception or not, even after return. Use for cleanup (close files/scanner).
}
```

### Rules
- Catch blocks are checked **top to bottom**; first match wins.
- **Child before parent!** `catch (Exception e)` before `catch (ArithmeticException e)` → **compile error** (unreachable).
- Multi-catch: `catch (NullPointerException | ArithmeticException e)`.
- `try` needs at least one `catch` **or** a `finally`.
- `finally` is skipped only by `System.exit()` (or JVM crash).

### Exception object methods
| Method | Returns |
|---|---|
| `e.getMessage()` | the message string |
| `e.toString()` | class name + message |
| `e.printStackTrace()` | prints full trace |

---

## 5. `throw` vs `throws` ⭐

| | `throw` | `throws` |
|---|---|---|
| What | **creates/raises** an exception **now** | **declares** that a method **might** throw |
| Where | inside method body | in method **signature** |
| Followed by | an **object**: `throw new X("msg");` | **class names**: `throws X, Y` |
| How many | one at a time | can list several |

```java
static String processString(String[] words, int index)
        throws NullPointerException, ArrayIndexOutOfBoundsException {   // declare
    if (index < 0)
        throw new IllegalArgumentException("Index cannot be negative.");   // raise
    if (words[index] == null)                // may itself throw AIOOBE for index >= length
        throw new NullPointerException("String value is null.");
    return words[index].toUpperCase();
}
```

> For **unchecked** exceptions, `throws` is optional (documentation only). For **checked** ones, it's **mandatory** unless you catch them.

---

## 6. Custom exceptions

```java
class InsufficientFundsException extends Exception {     // extends Exception → checked
    InsufficientFundsException(String msg) { super(msg); }
}

void withdraw(double amt) throws InsufficientFundsException {
    if (amt > balance) throw new InsufficientFundsException("Balance too low");
    balance -= amt;
}
```

---

## 🧪 Lab questions → files

| Q | Concept | File |
|---|---|---|
| 1 | try/catch `StringIndexOutOfBoundsException` | `Lab10Q1CharacterExtractor.java` |
| 2 | `throw` + `throws`, multiple catches | `Lab10Q2StringProcessor.java` |
| D1 | uncaught exception = crash | `Lab10D1Crash.java` |
| D2 | try → catch → finally order with return | `Lab10D2FinallyFlow.java` |
| D3 | common exceptions, multi-catch, catch order | `Lab10D3CommonExceptions.java` |
| D4 | custom checked exception | `Lab10D4CustomException.java` |
| D5 | retry on bad input | `Lab10D5InputRetry.java` |

---

## ✅ Check yourself

<details><summary>1. What prints? <code>try { return 1; } finally { System.out.println("F"); }</code></summary>

`F` is printed, **then** 1 is returned. finally runs even after `return`.
</details>

<details><summary>2. <code>catch(Exception e){} catch(ArithmeticException e){}</code> compiles?</summary>

**No** — the second catch is unreachable (parent caught first).
</details>

<details><summary>3. Is <code>NullPointerException</code> checked or unchecked?</summary>

**Unchecked** (subclass of RuntimeException).
</details>

<details><summary>4. <code>System.out.println(5.0 / 0);</code>?</summary>

`Infinity` — floating-point division by zero does **not** throw.
</details>

<details><summary>5. Difference between throw and throws in one line?</summary>

`throw` actually raises an exception object; `throws` declares in the signature that a method might.
</details>
