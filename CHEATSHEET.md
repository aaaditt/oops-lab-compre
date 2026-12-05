# OOP Lab Compre — One-Page Cheat Sheet

## Program skeleton
```java
import java.util.*;
public class Main {                                   // file = Main.java
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); sc.nextLine();          // eat newline before nextLine!
        String line = sc.nextLine();
        Thing t = new Thing(line, n);
        t.display();
    }
}
class Thing {
    private String name; private int qty;
    Thing(String name, int qty) { this.name = name; this.qty = qty; }
    void display() { System.out.printf("%s: %d%n", name, qty); }
}
```

## Top traps
| Trap | Fix |
|---|---|
| `7/2` = 3 | `(double) 7 / 2` |
| `float f = 3.5;` error | `3.5f` |
| switch without `break` → fall-through | add `break` |
| `nextInt()` then `nextLine()` reads "" | extra `sc.nextLine()` |
| `s1 == s2` on Strings | `s1.equals(s2)` |
| `s.toUpperCase();` does nothing | `s = s.toUpperCase();` |
| `new Car[3]` → 3 **nulls** | `cars[i] = new Car(...)` in a loop |
| `arr.length` / `str.length()` / `list.size()` | three different things |
| `list.remove(2)` on `List<Integer>` removes **index** | `remove(Integer.valueOf(2))` |
| remove inside for-each → `ConcurrentModificationException` | `Iterator.remove()` |
| `return (int)(a.gpa - b.gpa)` | `Double.compare(a.gpa, b.gpa)` |
| interface method without `public` | add `public` |
| `catch(Exception)` before `catch(ArithmeticException)` | child first |
| parent has no no-arg constructor | call `super(args)` first line |

## Constructors
- Same name as class, **no return type**. Default given **only if you write none**.
- `this(...)` / `super(...)` must be the **first** statement.
- Child creation always runs **parent constructor first**.

## Access modifiers
| | class | package | subclass | world |
|---|---|---|---|---|
| private | ✅ | | | |
| default | ✅ | ✅ | | |
| protected | ✅ | ✅ | ✅ | |
| public | ✅ | ✅ | ✅ | ✅ |

## String / StringBuffer / StringBuilder
| | String | StringBuffer | StringBuilder |
|---|---|---|---|
| mutable | ❌ | ✅ | ✅ |
| thread-safe | ✅ | ✅ | ❌ |
| fastest edits | | | ✅ |

`StringTokenizer st = new StringTokenizer(s, " ,"); while (st.hasMoreTokens()) st.nextToken();`

## 2D from 1D: `row = k / cols`, `col = k % cols`, `k = i*cols + j`

## Collections
| op | ArrayList / LinkedList |
|---|---|
| add end / at i | `add(x)` / `add(i, x)` |
| replace | `set(i, x)` |
| delete | `remove(i)` / `remove(obj)` |
| find | `contains(x)`, `indexOf(x)` (-1) |
| LinkedList only | `addFirst/Last`, `removeFirst/Last`, `getFirst/Last` |

| | ArrayList | LinkedList |
|---|---|---|
| get(i) | **O(1)** | O(n) |
| insert/delete front/middle | O(n) shift | **O(1)** relink |

**ListIterator:** cursor sits *between* elements. `next()/previous()` move; `add()` inserts at cursor; `set()/remove()` act on the **last returned** element (else `IllegalStateException`).

## Inheritance
- `class B extends A` (one parent only). Multiple inheritance → **interfaces**.
- `super.method()`, `super.field`, `super(args)`.
- `final` var = constant, method = no override, class = no extend.

| Overloading | Overriding |
|---|---|
| same class | parent ↔ child |
| different params | same signature |
| compile time | **runtime** (dynamic dispatch) |
| static/private/final OK | static/private/final **can't** |

`Parent p = new Child(); p.m();` → **Child's** `m()` runs.

## Interface vs Abstract class
| | interface | abstract class |
|---|---|---|
| multiple | ✅ `implements A, B` | ❌ |
| fields | `public static final` | any |
| constructors | ❌ | ✅ |
| methods | abstract (+ default/static) | abstract + concrete |

## Comparable vs Comparator
| | Comparable | Comparator |
|---|---|---|
| method | `compareTo(T o)` | `compare(T a, T b)` |
| lives | inside the class | separate class / lambda |
| orders | one (natural) | many |
| sort | `Collections.sort(list)` | `Collections.sort(list, new XComparator())` |

Return **negative** → first arg first. Descending → swap operands.

## Exceptions
```
Throwable → Error (don't catch)
          → Exception → IOException…            CHECKED (catch or declare)
                      → RuntimeException →       UNCHECKED
                         Arithmetic, NullPointer, ArrayIndexOutOfBounds,
                         StringIndexOutOfBounds, NumberFormat, IllegalArgument, InputMismatch
```
- `finally` **always** runs (even after `return`), except `System.exit()`.
- **throw** = raise an object now (`throw new X("msg")`). **throws** = declare in signature (`throws X, Y`).
- Custom: `class MyEx extends Exception { MyEx(String m){ super(m); } }`
- `10/0` → ArithmeticException; `10.0/0` → `Infinity`.
