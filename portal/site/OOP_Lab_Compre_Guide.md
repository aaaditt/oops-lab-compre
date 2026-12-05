# OOP Lab Compre — Zero to Hero Guide (Labs 1–10)

**ACM Learn · Zero to Hero** · CSF213 / ECOM213 / MACF212 — Object Oriented Programming (Java)

Everything you need for the OOP lab comprehensive exam: the concepts from every lab, the traps that cost marks, and quick self-check questions at the end of each section. A one-page cheat sheet is at the bottom.

## Contents

- [Lab 1 — Control Flow, Input & Output](#lab-1--control-flow-input--output)
- [Lab 2 — Classes, Objects, Constructors & Methods](#lab-2--classes-objects-constructors--methods)
- [Lab 3 — Encapsulation, Comparing Objects & Strings](#lab-3--encapsulation-comparing-objects--strings)
- [Lab 4 — Arrays, Passing Arrays to Methods & Arrays of Objects](#lab-4--arrays-passing-arrays-to-methods--arrays-of-objects)
- [Lab 5 — StringTokenizer, StringBuffer & 2D Arrays](#lab-5--stringtokenizer-stringbuffer--2d-arrays)
- [Lab 6 — ArrayList](#lab-6--arraylist)
- [Lab 7 — LinkedList & Menu-Driven Programs](#lab-7--linkedlist--menu-driven-programs)
- [Lab 8 — ListIterator, Inheritance (`extends`, `super`) & Overriding](#lab-8--listiterator-inheritance-extends-super--overriding)
- [Lab 9 — Interfaces, Multiple Inheritance, Comparable & Comparator](#lab-9--interfaces-multiple-inheritance-comparable--comparator)
- [Lab 10 — Exception Handling](#lab-10--exception-handling)
- [One-page cheat sheet](#one-page-cheat-sheet)
- [Exam-day tips](#exam-day-tips)

### How to read the self-check questions
Each lab ends with **Check yourself** questions. Try to answer before reading the answer below each question.

---

## Lab 1 — Control Flow, Input & Output

> **Goal:** write logic-driven programs using `if/else`, loops, `switch`, and `Scanner` input.

---

### 1. Anatomy of a Java program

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

### 2. Primitive data types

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

#### Type casting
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

### 3. Reading input with `Scanner`

```java
Scanner sc = new Scanner(System.in);
int n       = sc.nextInt();
double d    = sc.nextDouble();
String word = sc.next();       // reads ONE word (stops at space)
String line = sc.nextLine();   // reads the WHOLE line
```

#### ⚠️ The classic `nextInt()` + `nextLine()` bug
```java
int age = sc.nextInt();        // user types "20⏎" → reads 20, leaves "⏎" in buffer
String name = sc.nextLine();   // reads the leftover "⏎" → name = ""  😱
```
**Fix:** add an extra `sc.nextLine();` after `nextInt()` to eat the newline.

---

### 4. if / else if / else

```java
if (guess == fav)       System.out.println("Correct!");
else if (guess < fav)   System.out.println("Too low!");
else                    System.out.println("Too high!");
```
- Comparing **numbers** → `==`. Comparing **Strings** → `.equals()` (see Lab 3).

---

### 5. Loops

```java
for (int i = 1; i <= 10; i++) { ... }   // known number of iterations

int i = 1;
while (i <= 10) { ...; i++; }             // checks BEFORE each run (may run 0 times)

int j = 1;
do { ...; j++; } while (j <= 10);         // checks AFTER → runs AT LEAST once  (note the ; )
```
- `break` → exit the loop immediately. `continue` → skip to next iteration.

---

### 6. switch-case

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

### ✅ Check yourself

**Q1.** What does `System.out.println(5 / 2 * 2.0);` print?

**A:** `4.0` — `5/2` is integer division = `2`, then `2 * 2.0 = 4.0`.

**Q2.** Minimum times a do-while body runs? A while body?

**A:** do-while: **1**. while: **0**.

**Q3.** What happens if you remove all `break`s and input 6 in the day switch?

**A:** Prints Saturday, Sunday, *and* "Invalid input" — fall-through runs every case below the match.

**Q4.** Why can `main` be called without an object?

**A:** It's `static` — it belongs to the class itself, not to any instance.

---

## Lab 2 — Classes, Objects, Constructors & Methods

> **Goal:** model real things (a movie ticket, a bank account) as **classes**, create **objects**, and give them **behaviour** through methods.

---

### 1. Class vs Object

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

### 2. Instance vs static (class) variables

| | Instance variable | Static variable |
|---|---|---|
| Declared | `int count;` | `static int count;` |
| Copies | one **per object** | **one shared** by all objects |
| Accessed via | `obj.count` | `ClassName.count` |
| Typical use | name, balance, price | counter of objects created, constants |

- A **static method** can't use instance variables or `this` directly — there's no object!

---

### 3. Constructors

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

#### Key rules
| Rule | Detail |
|---|---|
| **Default constructor** | Java gives you a free no-arg constructor **only if you write none** |
| Write any constructor → | free default disappears. `new BankAccount()` now = **compile error** |
| **Overloading** | multiple constructors with different parameter lists |
| `this(...)` | call another constructor of the same class — must be the **first line** |

#### Why `this`?
When the parameter has the same name as the field, the parameter **shadows** the field.
```java
BankAccount(String accountHolder) {
    accountHolder = accountHolder;       // ❌ assigns param to itself — field stays null
    this.accountHolder = accountHolder;  // ✅
}
```

---

### 4. Methods

```java
returnType name(paramType p1, paramType p2) { ... return value; }
```
- `void` → returns nothing. Otherwise **must** `return` a value of that type.
- **Method overloading**: same name, different parameter list (type/number/order). Return type alone is **not** enough.

#### Java is ALWAYS pass-by-value
- Primitive passed → a **copy** of the value. Changing it inside the method doesn't affect the caller.
- Object passed → a **copy of the reference**. Both point to the same object, so **changing the object's fields IS visible** to the caller. Reassigning the parameter (`p = new X()`) is **not**.

---

### 5. Formatting output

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

### ✅ Check yourself

**Q1.** A class has only `Point(int x, int y)`. Does `new Point()` compile?

**A:** **No.** Once you write any constructor, Java stops providing the default no-arg one.

**Q2.** Can a constructor have a return type?

**A:** No. If you write `void MovieTicket()`, it becomes an ordinary **method** that happens to share the class name — not a constructor.

**Q3.** Ten objects are created. How many copies of a `static int count` exist?

**A:** **One** — static fields are shared by the whole class.

**Q4.** `void change(int x){ x = 99; }` — after `int a=5; change(a);` what is `a`?

**A:** Still **5**. Java passes a copy of the primitive.

---

## Lab 3 — Encapsulation, Comparing Objects & Strings

> **Goal:** design a class from a **class diagram** (Laptop), compare two objects, and do string processing.

---

### 1. Reading a UML class diagram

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

### 2. Access modifiers

| Modifier | Same class | Same package | Subclass (other pkg) | Everywhere |
|---|---|---|---|---|
| `private` | ✅ | ❌ | ❌ | ❌ |
| *(default)* | ✅ | ✅ | ❌ | ❌ |
| `protected` | ✅ | ✅ | ✅ | ❌ |
| `public` | ✅ | ✅ | ✅ | ✅ |

---

### 3. Encapsulation (getters & setters)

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

### 4. Comparing objects

```java
Laptop cheaper = (l1.getPrice() < l2.getPrice()) ? l1 : l2;   // ternary picks an object
cheaper.display();
```
- `l1 == l2` → compares **references** (same object in memory?), NOT contents.
- To compare contents, compare fields (or override `equals()`).

---

### 5. Strings — the essentials

**Strings are immutable**: every "modifying" method returns a **new** String.
```java
String s = "hello";
s.toUpperCase();          // result thrown away! s is still "hello"
s = s.toUpperCase();      // ✅ now s = "HELLO"
```

#### `==` vs `.equals()`
```java
String a = "hi";
String b = "hi";               // same literal → same object from the String pool
String c = new String("hi");   // forced NEW object on heap
a == b        // true  (same pooled object)
a == c        // false (different objects)
a.equals(c)   // true  (same characters)  ← ALWAYS use this for content
a.equalsIgnoreCase("HI")  // true
```

#### Must-know methods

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

### ✅ Check yourself

**Q1.** `new String("x") == new String("x")`?

**A:** **false** — two distinct objects. `.equals()` would be true.

**Q2.** `"Hello".substring(1, 4)`?

**A:** `"ell"` — begin index included, end index excluded.

**Q3.** Why make fields private if we then add getters/setters anyway?

**A:** Control: setters can validate, fields can be made read-only (getter but no setter), and the internal representation can change without breaking callers.

**Q4.** After `String s="abc"; s.concat("d");` what is `s`?

**A:** `"abc"` — strings are immutable; the result of concat was discarded.

---

## Lab 4 — Arrays, Passing Arrays to Methods & Arrays of Objects

> **Goal:** store many values/objects, pass them to methods, and search them (count, min, max).

---

### 1. Array basics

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

#### Reading n values from the user
```java
int n = sc.nextInt();
int[] a = new int[n];
for (int i = 0; i < n; i++) a[i] = sc.nextInt();
```

#### Enhanced for-loop (for-each)
```java
for (int x : a) System.out.print(x + " ");   // read-only walk; no index available
```

---

### 2. Passing arrays to methods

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

### 3. ⭐ Array of objects — the TWO-step trap

```java
Car[] cars = new Car[3];     // step 1: creates 3 EMPTY slots (all null). NO Car objects yet!
cars[0].calcTotal();         // 💥 NullPointerException

for (int i = 0; i < 3; i++)
    cars[i] = new Car(...);  // step 2: create each object
```
> `new Car[3]` creates the **array**, not the cars. This is asked **constantly**.

---

### 4. Find min / max object — the pattern

```java
Car min = cars[0];                       // assume first is smallest
for (int i = 1; i < cars.length; i++)
    if (cars[i].getGrandTotal() < min.getGrandTotal())
        min = cars[i];
min.display();
```
Same pattern for max, second-largest (track two variables), longest name, etc.

---

### 5. Useful helpers in `java.util.Arrays`

```java
Arrays.sort(a);                       // ascending
Arrays.toString(a);                   // "[2, 5, 5, 8]"  ← printing `a` directly gives [I@1b6d3586
Arrays.fill(a, 0);
int[] b = Arrays.copyOf(a, a.length);
```

---

### ✅ Check yourself

**Q1.** `String[] s = new String[3]; System.out.println(s[0].length());`

**A:** **NullPointerException** — `s[0]` is `null`.

**Q2.** `arr.length` vs `str.length()`?

**A:** Arrays: `length` is a **field**. Strings: `length()` is a **method**. (ArrayList: `size()`.)

**Q3.** Method does `arr[0] = 99;` — does the caller see it?

**A:** **Yes** — the method got a copy of the reference, pointing to the same array.

**Q4.** How to find the second largest in one pass?

**A:** Keep `first` and `second`. If `x > first`: `second = first; first = x;` else if `x > second && x != first`: `second = x`.

---

## Lab 5 — StringTokenizer, StringBuffer & 2D Arrays

> **Goal:** split text into words, build/modify strings efficiently, and arrange data in a matrix.

---

### 1. StringTokenizer — split a string into tokens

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

### 2. StringBuffer — a **mutable** string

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

#### String vs StringBuffer vs StringBuilder

| | String | StringBuffer | StringBuilder |
|---|---|---|---|
| Mutable? | ❌ | ✅ | ✅ |
| Thread-safe? | ✅ (immutable) | ✅ synchronized | ❌ |
| Speed | slow for repeated changes | medium | fastest |
| Has `reverse()` | ❌ | ✅ | ✅ |

**Exam trap:** `sb1.equals(sb2)` on StringBuffers compares **references**, not content! Use `sb1.toString().equals(sb2.toString())`.

---

### 3. 2D arrays (matrices)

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

#### ⭐ 1D index → 2D position (the SeatingChart trick)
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

#### Jagged arrays
```java
int[][] jag = new int[3][];   // rows can have DIFFERENT lengths
jag[0] = new int[1];
jag[1] = new int[4];
```

---

### ✅ Check yourself

**Q1.** `st.countTokens()` after calling `nextToken()` once on "a b c"?

**A:** **2** — it counts tokens *remaining*.

**Q2.** Why is StringBuffer preferred over String when building a string in a loop?

**A:** String is immutable, so each `+` makes a new object. StringBuffer modifies one object in place.

**Q3.** For a 3×5 matrix stored row-wise from a 1D string, where does index 11 go?

**A:** row = 11 / 5 = **2**, col = 11 % 5 = **1**.

**Q4.** `new StringBuffer("a").equals(new StringBuffer("a"))`?

**A:** **false** — StringBuffer does not override `equals()`.

---

## Lab 6 — ArrayList

> **Goal:** use a **resizable** list to add, remove, update and search data — including lists of your own objects.

---

### 1. Why ArrayList over arrays?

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

#### Wrapper classes & autoboxing
`int↔Integer`, `double↔Double`, `char↔Character`, `boolean↔Boolean`...
```java
nums.add(5);            // autoboxing: int 5 → Integer
int x = nums.get(0);    // unboxing: Integer → int
```

---

### 2. Core operations (all asked in the lab)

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

#### ⚠️ remove(int) vs remove(Object) with Integer lists
```java
ArrayList<Integer> n = new ArrayList<>(Arrays.asList(10, 20, 30));
n.remove(1);                    // removes INDEX 1 → [10, 30]
n.remove(Integer.valueOf(10));  // removes VALUE 10 → [30]
```

---

### 3. Iterating

```java
for (int i = 0; i < list.size(); i++) System.out.println(list.get(i));  // index loop
for (String m : list) System.out.println(m);                            // for-each
```
**Never remove inside a for-each** → `ConcurrentModificationException`. Use an `Iterator` and `it.remove()`, or `list.removeIf(...)`.

---

### 4. ArrayList of objects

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

### ✅ Check yourself

**Q1.** List is [A, B, C, D]. After `add(1,"X")` then `remove(3)`?

**A:** [A, X, B, C, D] → remove index 3 (C) → **[A, X, B, D]**.

**Q2.** Can you write `ArrayList&lt;int&gt;`?

**A:** **No** — generics need objects. Use `ArrayList<Integer>`.

**Q3.** Difference between `set(i, x)` and `add(i, x)`?

**A:** `set` **replaces** (size unchanged). `add` **inserts** and shifts (size + 1).

**Q4.** Why does printing an `ArrayList&lt;CartItem&gt;` show `CartItem@1b6d3586`?

**A:** CartItem doesn't override `toString()`. Override it to print meaningful text.

---

## Lab 7 — LinkedList & Menu-Driven Programs

> **Goal:** use `LinkedList` for dynamic data, and build a **menu-driven** program with add / remove / update / display.

---

### 1. How a LinkedList is stored

```
 head                                    tail
 [Milk | •]──►[Bread | •]──►[Eggs | •]──►null      (Java's is actually DOUBLY linked: each node also points back)
```
- Each **node** holds data + link(s) to neighbours. Not contiguous in memory.
- Insert/delete at the ends = just relink → **O(1)**.
- `get(i)` must walk from an end → **O(n)**.

---

### 2. ArrayList vs LinkedList ⭐ (frequent viva/theory question)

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

### 3. LinkedList-specific methods

```java
LinkedList<String> cart = new LinkedList<>();
cart.add("Milk");          // end
cart.addFirst("Bread");    // start
cart.addLast("Eggs");      // end
cart.getFirst(); cart.getLast();
cart.removeFirst(); cart.removeLast();
```

---

### 4. ⭐ The menu-driven template (reuse for Lab 7, Lab 8 and any compre question)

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

#### Validation checklist (the lab asks for "appropriate messages")
- **Empty cart** before remove/update/display → `if (cart.isEmpty())`.
- **Item not found** on remove → `cart.remove(name)` returns `false`.
- **Bad index** on update → check `0 <= idx < size()` (otherwise `IndexOutOfBoundsException`).

---

### ✅ Check yourself

**Q1.** Which is faster for `get(5000)` on 10,000 elements?

**A:** **ArrayList** — direct index. LinkedList has to walk ~5000 nodes.

**Q2.** What does `list.remove("Bread")` return if "Bread" isn't there?

**A:** `false` (no exception).

**Q3.** Why put `sc.nextLine()` right after reading the menu choice?

**A:** `nextInt()` leaves the newline in the buffer; the next `nextLine()` (item name) would read an empty string.

**Q4.** Name 2 methods LinkedList has that ArrayList doesn't.

**A:** `addFirst`, `addLast`, `removeFirst`, `getFirst`, `peek`, `poll`, `push`, `pop`...

---

## Lab 8 — ListIterator, Inheritance (`extends`, `super`) & Overriding

> **Goal:** move a cursor through a list with `ListIterator`; reuse code via **inheritance**, and call parent members with `super`.

---

### Part A — ListIterator

### 1. The cursor model ⭐

A ListIterator's cursor sits **between** elements, never *on* one.

```
 list:      Buy groceries   Finish lab report   Call plumber
 cursor:  ^               ^                   ^              ^
        pos 0           pos 1               pos 2          pos 3
```
- `next()` → returns the element to the **right**, moves cursor right.
- `previous()` → returns the element to the **left**, moves cursor left.
- `next()` then `previous()` returns the **same** element twice.

### 2. Methods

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

#### Iterator vs ListIterator
| Iterator | ListIterator |
|---|---|
| any Collection | **List** only |
| forward only | forward **and** backward |
| `remove()` | `remove()`, `add()`, `set()`, indexes |

---

### Part B — Inheritance

### 3. `extends` — IS-A relationship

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

#### Types of inheritance in Java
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

### 4. `super` — three uses

| Use | Example | Note |
|---|---|---|
| Call parent constructor | `super(brand, status);` | must be **first line** of child constructor |
| Call parent method | `super.displayInfo();` | esp. when overridden |
| Access parent field | `super.balance` | when child has a field with the same name |

**Constructor chaining:** creating a child **always** runs the parent constructor first. If you don't write `super(...)`, Java inserts `super()` (no-arg) automatically → **compile error if the parent has no no-arg constructor!**

### 5. Method overriding ⭐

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

#### Overloading vs Overriding (asked EVERY year)

| | Overloading | Overriding |
|---|---|---|
| Where | same class | parent ↔ child |
| Signature | **different** params | **same** params |
| Return type | can differ | same (or subtype) |
| Access | any | **can't be more restrictive** (public → private ❌) |
| Resolved | compile time (static polymorphism) | **runtime** (dynamic polymorphism) |
| `static`/`private`/`final` methods | can overload | **cannot** override |

#### Runtime polymorphism (dynamic method dispatch)
```java
Account a = new CheckingAccount(...);   // parent reference, child object  (upcasting)
a.displayAccountInfo();                  // runs CheckingAccount's version — decided at RUNTIME
```
The **object type** picks the overridden method; the **reference type** decides what you're *allowed* to call.

#### `final` keyword
| On | Means |
|---|---|
| variable | constant |
| method | can't be overridden |
| class | can't be extended (e.g. `String`) |

---

### ✅ Check yourself

**Q1.** List [A, B, C]. `it.next(); it.next(); it.previous();` returns?

**A:** `B` — after two nexts cursor is between B and C; previous returns B.

**Q2.** Calling `it.set("X")` right after creating the iterator?

**A:** `IllegalStateException` — no element has been returned yet.

**Q3.** Parent has only `Parent(int x)`. Child constructor has no `super(...)`. What happens?

**A:** **Compile error** — Java inserts `super()`, but Parent has no no-arg constructor.

**Q4.** `Account a = new CheckingAccount(); a.displayAccountInfo();` — whose method runs?

**A:** **CheckingAccount's** — runtime polymorphism uses the actual object's type.

**Q5.** Can you override a static method?

**A:** No — a same-signature static method in the child **hides** the parent's; it's not polymorphic.

---

## Lab 9 — Interfaces, Multiple Inheritance, Comparable & Comparator

> **Goal:** use interfaces as **contracts**, achieve multiple inheritance, and **sort objects** naturally (Comparable) or in custom ways (Comparator).

---

### Part A — Interfaces

### 1. What is an interface?

A **contract**: "any class that implements me promises to have these methods."

```java
interface Playable {
    void playGame(String gameName);          // implicitly public abstract
}
interface Connectable {
    void connectController(String type);
}

class GamingConsole implements Playable, Connectable {   // ✅ MULTIPLE interfaces
    public void playGame(String g) { ... }               // MUST be public
    public void connectController(String t) { ... }
}
```

#### Rules
| Rule | Detail |
|---|---|
| Methods | `public abstract` by default (Java 8+ also allows `default` and `static` methods with bodies) |
| Variables | always `public static final` (constants) |
| Objects | **can't** do `new Playable()` |
| Implementing | class must implement **all** abstract methods, else it must be declared `abstract` |
| Visibility | implementing methods **must be `public`** (can't reduce visibility) — common compile error! |
| Multiple | a class can `implements A, B, C`; an interface can `extends` many interfaces |
| Order | `class X extends Parent implements A, B` (extends first) |

#### Why does this solve the diamond problem?
Interfaces (traditionally) have **no method bodies**, so two interfaces declaring the same method don't conflict — the class supplies the one implementation.

### 2. Abstract class vs Interface ⭐

| | Abstract class | Interface |
|---|---|---|
| Keyword | `abstract class` / `extends` | `interface` / `implements` |
| Multiple inheritance | ❌ one only | ✅ many |
| Method bodies | abstract **and** concrete | abstract (+ `default`/`static` since Java 8) |
| Fields | any kind | only `public static final` constants |
| Constructors | ✅ yes | ❌ no |
| Use for | "is-a" with shared code | "can-do" capability |

### 3. Interface as a type (polymorphism)
```java
Playable p = new GamingConsole();   // reference of interface type
p.playGame("Fortnite");             // ✅
p.connectController("Wireless");    // ❌ compile error — Playable doesn't know this method
```

---

### Part B — Sorting objects

`Collections.sort(list)` doesn't know how to compare *your* objects. You tell it — two ways:

### 4. Comparable — the **natural** order (inside the class)

```java
class Student implements Comparable<Student> {
    double gpa;
    @Override
    public int compareTo(Student other) {
        return Double.compare(this.gpa, other.gpa);   // ascending by GPA
    }
}
Collections.sort(students);    // uses compareTo
```

#### compareTo contract
| Return | Meaning |
|---|---|
| **negative** | `this` comes **before** `other` |
| **0** | equal |
| **positive** | `this` comes **after** `other` |

- Ascending numbers: `Double.compare(this.x, o.x)` / `Integer.compare(...)`.
- **Descending**: swap → `Double.compare(o.x, this.x)`.
- Strings: `this.name.compareTo(o.name)` (already a Comparable).
- ⚠️ `return (int)(this.gpa - o.gpa);` is **WRONG** for doubles: 3.9 − 3.6 = 0.3 → `(int)` = 0 → "equal"!

### 5. Comparator — **custom / multiple** orders (outside the class)

```java
class PriceComparator implements Comparator<Vehicle> {
    @Override
    public int compare(Vehicle a, Vehicle b) {
        return Double.compare(a.price, b.price);
    }
}
class ModelComparator implements Comparator<Vehicle> {
    public int compare(Vehicle a, Vehicle b) {
        return a.model.compareTo(b.model);
    }
}
Collections.sort(vehicles, new PriceComparator());
Collections.sort(vehicles, new ModelComparator());
```

Java 8 shortcuts (nice to know, not required):
```java
vehicles.sort((a, b) -> Double.compare(a.price, b.price));   // lambda
vehicles.sort(Comparator.comparing(v -> v.model));
```

### 6. Comparable vs Comparator ⭐

| | Comparable | Comparator |
|---|---|---|
| Package | `java.lang` | `java.util` |
| Method | `compareTo(T o)` — **1** param | `compare(T a, T b)` — **2** params |
| Where | **inside** the class being sorted | **separate** class (or lambda) |
| How many orders | **one** natural order | **any number** |
| Modifies class? | yes | no (works even on classes you can't edit) |
| Sort call | `Collections.sort(list)` | `Collections.sort(list, comparator)` |

---

### ✅ Check yourself

**Q1.** Implementing an interface method without `public` — what happens?

**A:** **Compile error**: "attempting to assign weaker access privileges".

**Q2.** A variable declared in an interface is implicitly…?

**A:** `public static final`.

**Q3.** How do you sort by GPA **descending** with Comparable?

**A:** `return Double.compare(other.gpa, this.gpa);`

**Q4.** You need to sort Students by name sometimes and roll number other times. Comparable or Comparator?

**A:** **Comparator** — one class per ordering (Comparable gives just one natural order).

**Q5.** Can an interface extend another interface? Can it implement one?

**A:** It can **extend** (even multiple). It can never **implement**.

---

## Lab 10 — Exception Handling

> **Goal:** handle runtime errors with `try / catch / finally`, create them with `throw`, and declare them with `throws` — so the program **doesn't crash**.

---

### 1. What is an exception?

An **event that disrupts normal flow** at runtime. If nobody catches it → the program **terminates abnormally** and prints a stack trace.

```java
String s = "Hello";
s.charAt(10);    // 💥 StringIndexOutOfBoundsException — program dies here
System.out.println("never printed");
```

### 2. Hierarchy ⭐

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

### 3. Common runtime exceptions — what triggers each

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

### 4. try / catch / finally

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

#### Rules
- Catch blocks are checked **top to bottom**; first match wins.
- **Child before parent!** `catch (Exception e)` before `catch (ArithmeticException e)` → **compile error** (unreachable).
- Multi-catch: `catch (NullPointerException | ArithmeticException e)`.
- `try` needs at least one `catch` **or** a `finally`.
- `finally` is skipped only by `System.exit()` (or JVM crash).

#### Exception object methods
| Method | Returns |
|---|---|
| `e.getMessage()` | the message string |
| `e.toString()` | class name + message |
| `e.printStackTrace()` | prints full trace |

---

### 5. `throw` vs `throws` ⭐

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

### 6. Custom exceptions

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

### ✅ Check yourself

**Q1.** What prints? `try { return 1; } finally { System.out.println("F"); }`

**A:** `F` is printed, **then** 1 is returned. finally runs even after `return`.

**Q2.** `catch(Exception e){} catch(ArithmeticException e){}` compiles?

**A:** **No** — the second catch is unreachable (parent caught first).

**Q3.** Is `NullPointerException` checked or unchecked?

**A:** **Unchecked** (subclass of RuntimeException).

**Q4.** `System.out.println(5.0 / 0);`?

**A:** `Infinity` — floating-point division by zero does **not** throw.

**Q5.** Difference between throw and throws in one line?

**A:** `throw` actually raises an exception object; `throws` declares in the signature that a method might.

---

## One-page cheat sheet

### Program skeleton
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

### Top traps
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

### Constructors
- Same name as class, **no return type**. Default given **only if you write none**.
- `this(...)` / `super(...)` must be the **first** statement.
- Child creation always runs **parent constructor first**.

### Access modifiers
| | class | package | subclass | world |
|---|---|---|---|---|
| private | ✅ | | | |
| default | ✅ | ✅ | | |
| protected | ✅ | ✅ | ✅ | |
| public | ✅ | ✅ | ✅ | ✅ |

### String / StringBuffer / StringBuilder
| | String | StringBuffer | StringBuilder |
|---|---|---|---|
| mutable | ❌ | ✅ | ✅ |
| thread-safe | ✅ | ✅ | ❌ |
| fastest edits | | | ✅ |

`StringTokenizer st = new StringTokenizer(s, " ,"); while (st.hasMoreTokens()) st.nextToken();`

### 2D from 1D: `row = k / cols`, `col = k % cols`, `k = i*cols + j`

### Collections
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

### Inheritance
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

### Interface vs Abstract class
| | interface | abstract class |
|---|---|---|
| multiple | ✅ `implements A, B` | ❌ |
| fields | `public static final` | any |
| constructors | ❌ | ✅ |
| methods | abstract (+ default/static) | abstract + concrete |

### Comparable vs Comparator
| | Comparable | Comparator |
|---|---|---|
| method | `compareTo(T o)` | `compare(T a, T b)` |
| lives | inside the class | separate class / lambda |
| orders | one (natural) | many |
| sort | `Collections.sort(list)` | `Collections.sort(list, new XComparator())` |

Return **negative** → first arg first. Descending → swap operands.

### Exceptions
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

---

## Exam-day tips

1. **Read the expected output first.** Match labels and format exactly (`printf("%.2f")` for 2 decimals).
2. Write the class skeleton (fields, constructor, empty methods) **before** the logic. It earns partial marks.
3. Put `sc.nextLine()` after every `nextInt()` / `nextDouble()` that is followed by a `nextLine()`.
4. Positions in questions are **1-based** ("3rd movie"); Java indexes are **0-based**.
5. Handle the edge cases the question mentions (empty list, not found, invalid index): print a message, don't crash.
6. Compile early, compile often. One missing `}` costs more time than you think.

---
*Prepared for ACM Learn — Zero to Hero, OOP Lab Compre session.*
