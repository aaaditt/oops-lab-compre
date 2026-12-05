# Code Walkthrough — Labs 1–10

How to read this: each lab has three parts.

1. **Explain the notes**: what to say while scrolling `notes.md` (preview it with `Ctrl+Shift+V`).
2. **Build the solution**: each lab question explained **in the order you'd write it in the exam**, not top to bottom: data class first (fields → constructor → methods), then `main`.
3. **Run it**: only at the end, as proof.

Cue words: **SAY** = what to say · **ASK** = question for the chat · **RUN** = command to type (from inside the lab folder: `cd labXX-...`).

> **The golden rule (repeat it every lab):** read the expected output → write the class (fields → constructor → methods) → write `main` (Scanner → create objects → call methods) → compile → match the output exactly.

Repo: https://github.com/aaaditt/oops-lab-compre · Summary guide: https://acm-oop-lab-compre.vercel.app

---

## LAB 1 — Control flow, Scanner, if / loops / switch

### A. Explain the notes (`lab01-control-flow/notes.md`)

**§1 Anatomy of a Java program**
- **SAY:** "Every program you write in the compre starts with this skeleton. Let's read `public static void main` word by word:"
  - `public`: the JVM is outside your class, so it must be able to see `main`.
  - `static`: the JVM calls `main` *before any object exists*, so `main` must belong to the class itself, not to an object.
  - `void`: `main` returns nothing.
  - `String[] args`: command-line arguments. You'll never use them in the lab, but you must write them.
- **SAY:** "Trap: the `public` class name must match the file name exactly. `public class Hello` must be in `Hello.java`, with the same capital letters."

**§2 Primitive types + casting**
- **SAY:** "There are 8 primitives; the rest are objects. Two traps:"
  - `float f = 3.5;` doesn't compile, because `3.5` is a double. Write `3.5f`.
  - `7 / 2` is `3`, because int ÷ int throws away the decimals. For `3.5`, cast first: `(double) 7 / 2`.
- **SAY:** "Local variables have no default value; fields do. Use a local variable before assigning it and you get a compile error."
- **ASK:** "What does `System.out.println(5 / 2 * 2.0)` print?" → `4.0` (`5/2` is 2 first).

**§3 Scanner + the nextLine bug ⭐**
- **SAY:** "`next()` reads one word, `nextLine()` reads the whole line, and `nextInt()`/`nextDouble()` read a number."
- **SAY:** "THE bug: when you type `20` and press Enter, `nextInt()` takes 20 but leaves the Enter behind. The next `nextLine()` sees that Enter and returns an empty string. Fix: an extra `sc.nextLine();` right after the `nextInt()`."
- **RUN:** `java Lab1D4NextLineBug.java`: type a number, then a name. The name comes out empty. Uncomment the fix line (`Ctrl+/`) and run again; now it works. Re-comment it afterwards.

**§4–§6 if / loops / switch**
- **SAY (if):** "Numbers compare with `==`; Strings NEVER do. That's Lab 3."
- **SAY (loops):**
  - `for`: you know how many times.
  - `while`: checks first, so it may run 0 times.
  - `do-while`: checks last, so it runs at least once. Note the semicolon after `while(...)`.
- **SAY (switch):** "Every case needs `break`. Without it, Java *falls through* and runs the next cases too. `default` is the 'else'. switch works on int, char and String, but NOT on double or boolean."
- **RUN:** `java Lab1D1Casting.java` (integer division and casting) and `java Lab1D2SwitchFallThrough.java` (what happens with no break).

### B. Build the solutions

#### Q1 — `Lab1Q1GuessNumber.java`
**Step 1. The constant**
```java
final int FAVOURITE = 7;
```
- **SAY:** "`final` means it can't be changed later. The name is in CAPS by convention for constants."

**Step 2. Read input**
```java
Scanner sc = new Scanner(System.in);
int guess = sc.nextInt();
```
- **SAY:** "Three things you always need: `import java.util.Scanner;` at the top, `new Scanner(System.in)`, then a read method that matches the type."

**Step 3. Three-way decision**
```java
if (guess == FAVOURITE) ... else if (guess < FAVOURITE) ... else ...
```
- **SAY:** "Exactly one branch runs. The order matters: check equality first, then low, and `else` catches everything left, which is high."
- **SAY:** "Copy the output messages EXACTLY from the question. Graders compare the text."

**RUN:** `java Lab1Q1GuessNumber.java` → try `3`, then `7`.

#### Q2 — `Lab1Q2MultiplicationTable.java`
- **SAY:** "The same table three ways, so you can compare the loops side by side:"
  - `for (int i = 1; i <= 10; i++)`: the three parts are start, condition and step.
  - `while`: the same three parts, but spread out. The counter is declared before the loop, `j++` is inside it, and if you forget `j++` it loops forever.
  - `do { } while (k <= 10);`: the body comes first, then the check, then a semicolon.
- **SAY:** "Inside the println, `(n * i)` is in brackets. Without them, `"=" + n * i` still works because `*` happens before `+`, but `"=" + n + i` would glue the digits together as text."

#### Q3 — `Lab1Q3DayOfWeek.java`
```java
String day;
switch (num) { case 1: day = "Monday"; break; ... default: day = null; }
if (day == null) System.out.println("Invalid input");
```
- **SAY:** "We store the result in `day`, then print once at the end. The `default` case handles 0, 8 and -5."
- **ASK:** "Remove every `break` and input 6: what prints?" → Saturday, Sunday, *and* invalid (fall-through).

**RUN:** `java Lab1Q3DayOfWeek.java` → `3`, then `9`.

---

## LAB 2 — Classes, objects, constructors

### A. Explain the notes

**§1 Class vs object**
- **SAY:** "A class is the blueprint, like a cookie cutter. An object is an actual cookie made with `new`. `MovieTicket t = new MovieTicket(...)`: `t` isn't the object itself, it's a *reference* (an arrow) to the object living on the heap."

**§2 Instance vs static**
- **SAY:** "An instance variable gets one copy per object: every ticket has its own movie name. A static variable has ONE copy shared by everyone, like a counter of how many tickets exist."
- **SAY:** "A static method can't use instance fields or `this`, because there's no object to ask. That's why `main` can't call a non-static method directly without creating an object first."
- **RUN:** `java Lab2D1StaticVsInstance.java`: the static count is shared and the names are per object.

**§3 Constructors ⭐**
- **SAY:** "A constructor has the same name as the class and NO return type, not even void. It runs automatically when you call `new`."
- **SAY:** "Rule: Java gives you a free empty constructor ONLY if you write none. Write any constructor and the free one disappears, so `new BankAccount()` becomes a compile error."
- **SAY (why `this`):** "In `BankAccount(String accountHolder)` the parameter has the same name as the field, so it *hides* the field. `accountHolder = accountHolder` assigns the parameter to itself and the field stays null. `this.accountHolder` means *this object's* field."
- **ASK:** "A class has only `Point(int x, int y)`. Does `new Point()` compile?" → No.

**§4 Methods + pass-by-value**
- **SAY:** "Overloading means the same name with different parameters. A different return type alone doesn't count."
- **SAY:** "Java is ALWAYS pass-by-value:"
  - "Pass an int and the method gets a copy, so changes don't come back."
  - "Pass an object and the method gets a copy of the *arrow*. Both arrows point at the same object, so changing its fields IS visible to the caller. But pointing the copy at a new object doesn't affect the caller."
- **RUN:** `java Lab2D3PassByValue.java` (and `Lab2D2Overloading.java` if there's time).

**§5 printf**
- **SAY:** "`%.2f` gives 2 decimals, `%d` an int, `%s` a string, `%n` a newline. Whenever the output shows `750.00`, you need printf."

### B. Build the solution — `Lab2Q1MovieTicket.java` (live-code this one)

**Step 1. The class and its fields (data first)**
```java
class MovieTicket {
    private String movieName;
    private int numTickets;
    private double ticketPrice;
```
- **SAY:** "Read the question: what does a ticket *have*? A name, a count and a price, so those are the fields. They're private so nobody outside can mess with them."
- **SAY:** "No `public` on this class, because a file can have only one public class (the one with main)."

**Step 2. The constructor**
```java
MovieTicket(String movieName, int numTickets, double ticketPrice) {
    this.movieName = movieName; ...
}
```
- **SAY:** "There's one parameter per field, and `this.field = parameter` for each. You'll write this pattern 50 times, so make it automatic."

**Step 3. Behaviour methods**
```java
double calculateTotal() { return numTickets * ticketPrice; }
void displayDetails() { ... System.out.printf("Total Amount: %.2f%n", calculateTotal()); }
```
- **SAY:**
  - "`calculateTotal` *returns* a value, so its return type is double and it uses `return`."
  - "`displayDetails` *prints*, so it's void."
  - "Methods in the same class call each other directly: `calculateTotal()` with no object in front."

**Step 4. main**
```java
String name = sc.nextLine();      // movie names can have spaces
int tickets = sc.nextInt();
double price = sc.nextDouble();
MovieTicket ticket = new MovieTicket(name, tickets, price);
ticket.displayDetails();
```
- **SAY:** "We use nextLine for the name because 'The Dark Knight' has spaces. It's read FIRST, before any nextInt, so the nextLine bug can't happen."
- **SAY:** "`new` runs the constructor, and `ticket.displayDetails()` asks that object to print itself."

**RUN:** `java Lab2Q1MovieTicket.java` → `Inception` / `3` / `250` → `Total Amount: 750.00`.

**Q2 `Lab2Q2BankInterest.java`** follows the identical pattern: 4 fields, a constructor, `calculateInterest()` returning `(principal * rate * time) / 100`, and `displayDetails()`. **SAY:** "Same skeleton, different nouns. That's the point: once you have the pattern, every class question is the same."

---

## LAB 3 — UML, access modifiers, encapsulation, Strings

### A. Explain the notes

**§1 UML class diagram**
- **SAY:** "The compre may give you a diagram instead of text. The box has three parts: the class name, the fields, then the methods. `-` means private and `+` means public. `price : double` means a field called price of type double, so the name comes first and the type after the colon. Translate it to Java line by line."

**§2 Access modifiers table**
- **SAY:** "From most closed to most open: private (only this class), default with no keyword (same package), protected (package plus subclasses), public (everyone)."

**§3 Encapsulation**
- **SAY:** "Make the data private and give access through methods. Why bother? A setter can *validate*: `if (price >= 0)`. Nobody can set a price of -500 from outside."
- **RUN:** `java Lab3D3Encapsulation.java`.

**§4 Comparing objects**
- **SAY:** "`l1 == l2` asks 'are these the SAME object in memory?', not 'do they have the same values?'. To compare contents, compare fields."

**§5 Strings ⭐**
- **SAY:** "Strings are immutable. `s.toUpperCase();` on its own does nothing: it builds a new string and throws it away. You must write `s = s.toUpperCase();`."
- **SAY:** "`==` vs `equals`: two identical literals share one object from the String pool, so `==` happens to be true. But `new String("hi")` is a separate object, so `==` is false while `equals` is true. RULE: always use `equals` for Strings."
- **RUN:** `java Lab3D1StringEquality.java`.
- **ASK:** `String a = "hi"; String c = new String("hi"); a == c?` → false.
- **SAY (methods table):** "Know `charAt`, `substring(b, e)` (e is excluded), `indexOf` (-1 if not found), `length()` (with brackets), `equalsIgnoreCase`, `endsWith`, `split`."

### B. Build the solutions

#### Q1 — `Lab3Q1Laptop.java`
**Step 1. The diagram becomes the class**
```java
class Laptop {
    private String brand; private String processor; private double price;
    public Laptop(String brand, String processor, double price) { this.brand = brand; ... }
```
- **SAY:** "Each `-` line in the diagram becomes a private field, and each `+` line becomes a public method."

**Step 2. Methods that CHANGE the object**
```java
public void upgrade(String newProcessor) { processor = newProcessor; }
public void discount(double percent) { price = price - (price * percent / 100); }
```
- **SAY:** "No `this` is needed here, because the parameter name is different from the field."
- **SAY:** "Discount: 10% off 60000 is 60000 − 6000. Write the formula on paper first."

**Step 3. A getter, so main can compare**
```java
public double getPrice() { return price; }
```
- **SAY:** "`price` is private, so main can't read `l1.price`. The getter is the controlled door."

**Step 4. main: a helper method + the ternary**
```java
Laptop l1 = readLaptop(sc, 1);
...
Laptop cheaper = (l1.getPrice() <= l2.getPrice()) ? l1 : l2;
cheaper.display();
```
- **SAY:** "`readLaptop` avoids writing the same 6 input lines twice. It's `static` because it's called from static `main` without an object. It *returns* a new Laptop."
- **SAY:** "The ternary is `condition ? valueIfTrue : valueIfFalse`, and here the 'value' is a whole object."

**RUN:** `java Lab3Q1Laptop.java` → Dell i5 60000 / HP i3 50000 / upgrade i7, discount 10 / upgrade i5, discount 5 → Dell 54000.0, HP 47500.0, so HP is cheaper.

#### Q2 — `Lab3Q2EndsWith.java`
```java
String x = a.toLowerCase(); String y = b.toLowerCase();
return x.endsWith(y) || y.endsWith(x);
```
- **SAY:** "'Ignoring case' means we make both lowercase first. Notice we SAVE the result, because Strings are immutable."
- **SAY:** "We check both directions with `||`, because we don't know which one is longer."
- **SAY:** "If they ban endsWith, `endOtherManual` does it with `substring(x.length() - y.length())`: take the tail with the same length as the short string and compare it with `.equals`."

**RUN:** `java Lab3Q2EndsWith.java` → `Hiabc` / `abc` → true.

---

## LAB 4 — Arrays and arrays of objects

### A. Explain the notes

**§1 Basics**
- **SAY:**
  - "`new int[5]` makes 5 slots, all 0. Indexes run from 0 to 4, and `arr[5]` crashes with ArrayIndexOutOfBounds."
  - "`arr.length` has NO brackets, because it's a field. `str.length()` HAS brackets, because it's a method. `list.size()` is for ArrayList."
  - "Default values: 0 for numbers, false for boolean, **null for objects**. Remember that null; it's the next trap."
- **SAY:** "Printing an array directly gives garbage like `[I@1b6d…`. Use `Arrays.toString(arr)`."
- **RUN:** `java Lab4D1ArrayBasics.java`.

**§2 Passing arrays**
- **SAY:** "The method gets a copy of the *reference*, so it works on the SAME array. If the method changes `arr[0]`, the caller sees the change."

**§3 Array of objects ⭐⭐ (the most-asked trap)**
- **SAY:** "`Car[] cars = new Car[3];` creates the ARRAY, which is 3 empty parking spots, all null. It does NOT create any cars. Calling `cars[0].calcTotal()` throws a NullPointerException."
- **RUN:** `java Lab4D2NullObjects.java` → it crashes. Point at the line in the stack trace, uncomment the FIX lines, and run again. Re-comment afterwards.
- **SAY:** "So it's always two steps: make the array, then `cars[i] = new Car(...)` inside a loop."

**§4 Find min/max pattern**
- **SAY:** "Assume the first one is the smallest. Loop from index 1, and whenever you find a smaller one, remember it. The same pattern works for max, longest name and highest marks."
- **RUN:** `java Lab4D3MinMaxSecond.java`, which includes second-largest (track two variables).

### B. Build the solutions

#### Q1 — `Lab4Q1CountKey.java`
**Step 1. Read n, then n values**
```java
int n = sc.nextInt();
int[] arr = new int[n];
for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
```
- **SAY:** "Size first, then create the array, then fill it with a loop. This 3-line block appears in half the compre questions."

**Step 2. Pass the array AND the key to a method**
```java
static void countOccurrences(int[] arr, int key) {
    int count = 0;
    for (int x : arr) if (x == key) count++;
    System.out.println("The number of times " + key + " occurs ... " + count);
}
```
- **SAY:**
  - "The parameter type is `int[]`, with brackets. The call passes the name only: `countOccurrences(arr, key)`."
  - "It's `static` because main is static and calls it directly."
  - "for-each `for (int x : arr)`: x is each value in turn. We use it because we don't need the index."
  - "This is the counter pattern: start at 0, and `++` when the condition matches."

**RUN:** `java Lab4Q1CountKey.java` → `8` / `1 2 5 2 2 3 2 4` / `2` → 4.

#### Q2 — `Lab4Q2CarShowroom.java`
**Step 1. The Car class**
```java
private float baseCost, exciseDuty, salesTax;
private float total, grandTotal;
void calcTotal() { total = baseCost + exciseDuty + salesTax; }
void calcGrandTotal() { grandTotal = total * 0.9f; }
```
- **SAY:** "The question says float, so we use float, and literals need `f`: `0.9f`. Writing `* 0.9` makes it a double and causes a compile error for 'possible lossy conversion'."
- **SAY:** "A 10% discount means multiply by 0.9."
- **SAY:** "`calcTotal` must run BEFORE `calcGrandTotal`, because grand total uses total."

**Step 2. static `findMinGrandTotal(Car[] cars)`**
- **SAY:** "This method is static because it isn't about ONE car, it's about the whole array. It's the min pattern from the notes, returning the Car object itself."
- **SAY:** "Inside class Car, we can read `cars[i].grandTotal` directly even though it's private, because private means 'private to the class', not 'private to the object'."

**Step 3. main: the two-step array**
```java
Car[] cars = new Car[n];                 // n nulls
for (...) { read id, base, excise, tax; cars[i] = new Car(id, base, excise, tax); }
```
- **SAY:** "Here is the trap from the notes, done correctly."
- **SAY:** "In printf, `%%` prints a literal % sign."

**RUN:** `java Lab4Q2CarShowroom.java` with 2–3 cars → the car with the minimum grand total is printed.

---

## LAB 5 — StringTokenizer, StringBuffer, 2D arrays

### A. Explain the notes

**§1 StringTokenizer**
- **SAY:** "It chops a string into words (tokens). The loop is always: `while (st.hasMoreTokens()) { String w = st.nextToken(); }`. Ask 'any more?', then 'give me the next one'."
- **SAY:** "With a second argument like `","`, each character in it is a separator. `countTokens()` counts what's LEFT, so it goes down as you read."
- **RUN:** `java Lab5D1Tokenizer.java`.

**§2 StringBuffer ⭐**
- **SAY:** "String is immutable, so `s = s + x` in a loop creates a new object every time. StringBuffer is *mutable*: `append`, `insert`, `reverse` and `delete` change the same object."
- **SAY (table):** "There are three classes: String is immutable; StringBuffer is mutable and thread-safe; StringBuilder is mutable, not thread-safe, and fastest. String has NO reverse(), so you go through a StringBuffer."
- **SAY (trap):** "`sb1.equals(sb2)` compares references. Convert with `toString()` first."
- **RUN:** `java Lab5D2StringBuffer.java`.

**§3 2D arrays ⭐**
- **SAY:** "`new int[2][4]` is 2 rows and 4 columns. `m.length` is the rows, and `m[0].length` is the columns."
- **SAY:** "Printing uses a nested loop: the outer loop goes over rows, the inner over columns, with `println()` after each row."
- **SAY (the trick):** "Laying a string out row by row: character k goes to row `k / cols` and column `k % cols`. With 'ABCDEFGH' in 2×4, k = 5 ('F') goes to row 5/4 = 1, column 5%4 = 1."
- **RUN:** `java Lab5D3Matrix.java`.

### B. Build the solutions

#### Q1 — `Lab5Q1SMSFilter.java`
```java
StringTokenizer st = new StringTokenizer(text);
StringBuffer result = new StringBuffer();
while (st.hasMoreTokens()) {
    String word = st.nextToken();
    StringBuffer sb = new StringBuffer(word);
    result.append(sb.reverse());
    if (st.hasMoreTokens()) result.append(" ");
}
return result.toString();
```
- **SAY:**
  - "Step 1: the tokenizer splits on spaces. Step 2: an EMPTY buffer to build the answer."
  - "For each word: wrap it in a StringBuffer, because only StringBuffer has reverse. Reverse it and append it to the result."
  - "`if (st.hasMoreTokens())` adds a space only BETWEEN words, never after the last one. That's the same trick as the arrows in Lab 7."
  - "Return `toString()` because the method returns a String, not a StringBuffer."

**RUN:** `java Lab5Q1SMSFilter.java` → `Stop spam` → `potS maps`.

#### Q2 — `Lab5Q2SeatingChart.java`
**Step 1. Validate in main first**
```java
if (rows * cols != labels.length()) print error; else ...
```
- **SAY:** "If rows × cols is bigger than the string, `charAt` would crash. Check before building."

**Step 2. The constructor fills the 2D array**
```java
seats = new char[rows][cols];
int k = 0;
for (i...) for (j...) seats[i][j] = labels.charAt(k++);
```
- **SAY:** "k walks through the string while i and j walk through the grid. `k++` uses k and THEN increments it. Equivalent: `labels.charAt(i * cols + j)`."

**Step 3. display(): the nested print loop**
- **SAY:** "`seats.length` gives the rows and `seats[i].length` the columns. Print a space after each seat and a newline after each row."

**RUN:** `java Lab5Q2SeatingChart.java` → `ABCDEFGH` / `2` / `4`; then rerun with `3` / `3` to show the validation error.

---

## LAB 6 — ArrayList

### A. Explain the notes

**§1 Why ArrayList**
- **SAY:** "An array has a fixed size. ArrayList grows by itself and comes with add, remove, contains and so on."
- **SAY:** "It holds objects ONLY. `ArrayList<int>` is illegal; write `ArrayList<Integer>`. Java converts automatically (autoboxing): `nums.add(5)` boxes 5 into an Integer."
- **SAY:** "`import java.util.ArrayList;`, or you get a compile error."

**§2 Core operations table ⭐**
- **SAY:** "Go down the table. These are the five that get confused:"
  - `add(x)` appends at the end; `add(i, x)` INSERTS and shifts the others right.
  - `set(i, x)` REPLACES; the size doesn't change.
  - `remove(2)` removes by index; `remove("Titanic")` removes by value.
- **SAY:** "Positions in questions are 1-based: '3rd movie' is index 2, and 'last' is `size() - 1`."
- **SAY (Integer trap):** "With an `ArrayList<Integer>`, `remove(1)` removes INDEX 1, not the value 1. For the value, use `remove(Integer.valueOf(1))`."
- **RUN:** `java Lab6D1RemoveTrap.java`.

**§3 Iterating**
- **SAY:** "Use an index loop when you need i, and for-each when you don't. NEVER remove inside a for-each: it throws ConcurrentModificationException."
- **RUN:** `java Lab6D2SafeRemoval.java` → it crashes on purpose, then shows the safe ways.

**§4 ArrayList of objects**
- **SAY:** "`contains(new CartItem(...))` is false even with identical values, because it compares references unless you override equals. So we search BY FIELD in a loop. That's Q2."

### B. Build the solutions

#### Q1 — `Lab6Q1MovieList.java`
- **SAY:** "This question is a checklist (a→g). In the exam, write one comment per part first, then fill each one in."

**Step 1. Create the list**
```java
ArrayList<String> movies = new ArrayList<>();
```
- **SAY:** "`<String>` is the element type. The empty `<>` on the right copies it from the left. No size needed."

**Step 2. (a) add five, (b) print**
- **SAY:** "`System.out.println(movies)` prints `[A, B, C]` for free. No loop needed unless the format is different."

**Step 3. (c) remove the 3rd**
```java
movies.remove(2);
```
- **ASK:** "[Inception, Avengers, Interstellar, Titanic, Joker]: which one does remove(2) delete?" → Interstellar.

**Step 4. (d) add at the 1st position**
```java
movies.add(0, "Avatar");
```
- **SAY:** "This inserts and everyone shifts right. Nothing is lost."

**Step 5. (e) replace the last**
```java
movies.set(movies.size() - 1, "Parasite");
```
- **SAY:** "Three different spellings of 'how many': arrays use `.length`, Strings `.length()`, ArrayList `.size()`."

**Step 6. (f) search**
```java
if (movies.contains(name)) ...
```
- **SAY:** "`contains` uses equals, so it's case-sensitive. `indexOf` gives the position, or -1."

**RUN:** `java Lab6Q1MovieList.java` → `Joker` → "not present", because step 5 replaced it. The output proves set worked.

#### Q2 — `Lab6Q2ShoppingCart.java`
**Step 1. The CartItem class (at the bottom)**
- **SAY:** "Private fields, a constructor with `this.x = x`, and getters. `getTotal()` is a *computed* getter returning `quantity * price`. We don't store the total, so it can never go out of sync."

**Step 2. Fill the list**
```java
cart.add(new CartItem("Laptop", 1, 45000.0));
```
- **SAY:** "This creates the object and stores it in one line."

**Step 3. Display: for-each + printf**
- **SAY:** "`for (CartItem item : cart)` reads as 'for each item in cart'. `%-12s` means 12 wide and left-aligned; `%10.1f` means 10 wide with 1 decimal. That's how you get a neat table."

**Step 4. Search: the found pattern ⭐**
```java
CartItem found = null;
for (CartItem item : cart)
    if (item.getProductName().equalsIgnoreCase(target)) { found = item; break; }
if (found != null) ... else "not found"
```
- **SAY:** "MEMORISE this: null, loop, save, break, then check after the loop. Printing 'not found' inside the loop would print it once for every non-matching item."
- **ASK:** "Why not `cart.contains("Mouse")`?" → The list holds CartItems, not Strings.

**Step 5. Filter quantity > 2**
- **SAY:** "It's a loop with an if inside: filter = loop + condition + print."

**RUN:** `java Lab6Q2ShoppingCart.java` → `mouse` in lowercase works; `Tablet` gives not found.

---

## LAB 7 — LinkedList + the menu template

### A. Explain the notes

**§1 How it's stored**
- **SAY:** "ArrayList is one long block of memory. LinkedList is separate boxes (nodes), each pointing to the next and the previous one. To get item 5000 you have to walk 5000 arrows; to insert at the front you just re-point two arrows."

**§2 ArrayList vs LinkedList table ⭐ (viva favourite)**
- **SAY:** "In short: reading by index is fast in ArrayList. Inserting or removing at the start or middle is fast in LinkedList. Both implement `List`, so they share the SAME methods, and your code barely changes."
- **RUN:** `java Lab7D2SpeedRace.java` (about 5 s), and the numbers prove the table.

**§3 Extra methods**
- **SAY:** "LinkedList adds `addFirst`/`addLast`, `getFirst`/`getLast` and `removeFirst`/`removeLast`, because it's also a queue."

**§4 Menu template ⭐**
- **SAY:** "This is the most reusable thing today. We'll see it inside Q1 right now."
- **SAY (validation checklist):** "When the question says 'display appropriate messages', it means three cases: empty, not found and invalid index. Each one is worth marks."

### B. Build the solution — `Lab7Q1ShoppingCart.java`

**Step 1. A class that wraps a private list**
```java
class ShoppingCart { private LinkedList<String> items = new LinkedList<>(); ... }
```
- **SAY:** "The list is a field. main never touches it directly; it calls `addItem`, `removeItem` and so on. That's encapsulation again."

**Step 2. addItem: validate first, act after**
```java
if (item.trim().isEmpty()) { print error; return; }
items.add(item);
```
- **SAY:** "`trim()` means a string of only spaces counts as empty too. `return` in a void method means 'stop here'. That's the early-exit pattern."

**Step 3. removeItem: three cases**
```java
if (items.size()==0) "empty" else if (items.contains(item)) items.remove(item) else "not found"
```
- **SAY:** "Error cases first, real work last."

**Step 4. updateItem: bounds check + set**
```java
else if (index < 0 || index >= items.size()) "Invalid position"
String old = items.set(index, newName);
```
- **SAY:** "Valid indexes are 0 to size-1. Without this check you get IndexOutOfBoundsException and a crash. Bonus: `set` returns the old value."

**Step 5. displayCart: arrows between items**
```java
for (i...) { print(items.get(i)); if (i < items.size()-1) print(" -> "); }
```
- **SAY:** "The arrow goes only between items, not after the last one."

**Step 6. main: THE MENU ⭐**
```java
int choice;
do {
    print menu; choice = sc.nextInt(); sc.nextLine();
    switch (choice) { case 1: ... break; ... case 5: "terminated"; break; default: "invalid"; }
} while (choice != 5);
```
- **SAY:** "Point at each piece:"
  - "do-while, because the menu must show at least once."
  - "`choice` is declared OUTSIDE the loop, because the `while` at the bottom needs to see it."
  - "There's a `break` in every case, the Lab 1 trap. `default` catches invalid input."
  - "`sc.nextLine()` after `nextInt()` is the Lab 1 nextLine bug again. Without it, the item name would be empty."
  - "Case 3: the user types a 1-based position and we pass `pos - 1`."

**RUN:** `java Lab7Q1ShoppingCart.java`, then type:
1. `2`, `Milk`, `Bread` (the initial items).
2. `1`, `Eggs` (add).
3. `3`, `5`, `Butter` → invalid position.
4. `3`, `1`, `Butter` (update).
5. `4` (display).
6. `2`, `Cheese` → not found.
7. `5` (exit).

---

## LAB 8 — ListIterator + inheritance

### A. Explain the notes

**Part A §1 The cursor model ⭐**
- **SAY:** "The cursor sits BETWEEN elements, like the blinking cursor in Word. `next()` jumps right over an element and returns it; `previous()` jumps left and returns it. So `next()` then `previous()` gives the SAME element twice."
- **ASK:** "[A, B, C]: next, next, previous. What's returned last?" → B.

**§2 The methods table**
- **SAY:** "There are two rules to remember:"
  - "`add` is allowed any time and inserts at the cursor."
  - "`set` and `remove` act on the LAST element returned by next or previous. Call them before any next, or right after add or remove, and you get IllegalStateException."
- **SAY:** "Iterator only goes forward and works on any collection. ListIterator goes both ways, works only on Lists, and adds `add`/`set`."
- **RUN:** `java Lab8D1CursorWalk.java`, which ends with an IllegalStateException on purpose.

**Part B §3 extends**
- **SAY:** "`extends` means IS-A: a Smartphone IS AN ElectronicDevice, so it inherits all its non-private members."
- **SAY:** "Java allows single, multilevel and hierarchical inheritance, but NOT multiple inheritance with classes. That's the diamond problem: if two parents both have `show()`, which one does the child get? Interfaces solve it in Lab 9."
- **SAY:** "Every class secretly extends Object. Private members and constructors are NOT inherited."

**§4 super ⭐**
- **SAY:** "`super` has three uses:"
  - "`super(...)` calls the parent constructor, and it must be the FIRST line."
  - "`super.method()` calls the parent's version of a method."
  - "`super.field` reads the parent's field."
- **SAY:** "Constructor chaining: creating a child ALWAYS runs the parent constructor first. If you don't write `super(...)`, Java inserts `super()`. If the parent has no no-arg constructor, that's a compile error."
- **RUN:** `java Lab8D2ConstructorOrder.java` → the prints go grandparent → parent → child.

**§5 Overriding + overloading vs overriding table ⭐⭐ (asked every year)**
- **SAY:** "Overloading is the same class, a different parameter list, decided at compile time. Overriding is parent vs child, the SAME signature, decided at runtime."
- **SAY:** "Overriding can't reduce access (public can't become private), and static, private and final methods can't be overridden."
- **SAY (polymorphism):** "`Account a = new CheckingAccount();` puts a parent reference on a child object. `a.displayAccountInfo()` runs the CHILD's version. The object decides WHICH method runs; the reference decides WHAT you're allowed to call."
- **SAY (final):** "A final variable is a constant, a final method can't be overridden, and a final class can't be extended. String is final."
- **RUN:** `java Lab8D3Polymorphism.java`.

### B. Build the solutions

#### Q1 — `Lab8Q1TodoManager.java`
**Step 1. The fields**
```java
private List<String> tasks = new ArrayList<>();
private ListIterator<String> it;
private boolean canModify = false;
```
- **SAY:** "There's an interface type on the left and an ArrayList object on the right; Lab 9 explains why. `canModify` is our own flag, because set and remove are only legal right after next or previous."

**Step 2. resetCursor(): create the iterator AFTER the initial adds**
- **SAY:** "If you change the list directly after creating the iterator, the iterator throws ConcurrentModificationException. So every later change goes THROUGH the iterator: `it.add`, `it.set`, `it.remove`."

**Step 3. next()/previous(): guard with hasNext**
```java
if (it.hasNext()) { print(it.next()); canModify = true; } else "Already at the end"
```

**Step 4. add/set/remove follow the rules from the notes**
- `it.add(task)`: then `canModify = false`.
- `set`: check `canModify` first, then `it.set(task)`.
- `remove`: check `canModify`, then `it.remove()`, then `canModify = false`, because you can't remove twice.

**RUN:** `java Lab8Q1TodoManager.java`, then type:
1. `3`, then the three tasks: Buy groceries, Finish lab report, Call plumber.
2. `4`, `Fix` → "move first".
3. `1` (next).
4. `4`, `Buy milk` (set).
5. `1` (next).
6. `3`, `Pay bill` (add).
7. `6` (display).
8. `7` (exit).

#### Q2 — `Lab8Q2Smartphone.java`
- **Parent:** **SAY:** "The fields are `protected` so the child can use them. `(powerStatus ? "ON" : "OFF")` is the ternary, a one-line if."
- **Child constructor:** `super(brand, powerStatus); this.operatingSystem = os;`. **SAY:** "The parent initialises its own fields, and the child initialises only its new one."
- **ASK:** "Delete the `super(...)` line. What happens?" → Compile error, because the parent has no no-arg constructor.
- **showDetails():** `super.displayStatus();` + OS line. **SAY:** "This reuses code instead of copy-pasting it. The names are different, so this is NOT overriding."

#### Q3 — `Lab8Q3CheckingAccount.java`
```java
@Override void displayAccountInfo() { super.displayAccountInfo(); print overdraft; }
```
- **SAY:** "Same name and same params in the child: that's overriding. `@Override` makes the compiler check it, so a typo gives an error instead of silently making a new method. `super.displayAccountInfo()` runs the parent's part first, and then we add one line."
- **main:** `Account ref = acc; ref.displayAccountInfo();` → the child's version runs. That's runtime polymorphism.

**RUN:** `java Lab8Q3CheckingAccount.java` → the overdraft line appears both times.

---

## LAB 9 — Interfaces, Comparable, Comparator

### A. Explain the notes

**§1 Interface + rules table**
- **SAY:** "An interface is a contract: method headings only, ending in a semicolon. Its methods are automatically `public abstract`, and its variables are automatically `public static final` (constants). You can't `new` an interface."
- **SAY:** "The implementing class must define EVERY method, and they must be `public`. Leave out `public` and you get 'attempting to assign weaker access privileges', a classic exam compile error."
- **SAY:** "Order: `class X extends Parent implements A, B`, with extends first."
- **SAY (diamond):** "Interfaces have no bodies, so two interfaces declaring the same method don't clash. The class writes the single implementation."
- **RUN:** `java Lab9D1InterfaceRules.java`.

**§2 Abstract class vs interface ⭐**
- **SAY:**
  - "An abstract class can have fields, constructors and real methods, and you can extend only ONE. Use it for 'is-a' with shared code."
  - "An interface has constants plus abstract (and default) methods, and you can implement MANY. Use it for 'can-do'."
- **RUN:** `java Lab9D2AbstractClass.java`.

**§3 Interface as a type**
- **SAY:** "`Playable p = new GamingConsole();` works, but `p.connectController()` doesn't compile. The reference type limits what you can call, the same rule as Lab 8."

**§4–6 Comparable vs Comparator ⭐⭐**
- **SAY:** "`Collections.sort` doesn't know how to compare YOUR objects, so you teach it, in one of two ways:"
  - "Comparable goes INSIDE the class: `compareTo(other)` takes 1 parameter and gives ONE natural order."
  - "Comparator goes OUTSIDE, in a separate class: `compare(a, b)` takes 2 parameters, and you can have as many orders as you want, even for classes you can't edit."
- **SAY (contract):** "Return negative if this/a goes first, 0 if equal, positive if it goes after. Use `Double.compare` / `Integer.compare`. For descending, swap the arguments."
- **SAY (bug):** "NEVER `(int)(a - b)` with doubles. 3.9 − 3.6 = 0.3, which becomes 0, so Java treats them as 'equal'."
- **RUN:** `java Lab9D3SortingWays.java`, which shows the broken order from the cast bug.

### B. Build the solutions

#### Q1 — `Lab9Q1GamingConsole.java`
- **Interfaces:** `interface Playable { void playGame(String gameName); }`. **SAY:** "This is just the heading and a semicolon."
- **Class:** `class GamingConsole implements Playable, Connectable` with `public void playGame(...)`. **SAY:** "One class implements TWO interfaces: Java's multiple inheritance. Each method must be `public`. The class can also add its own methods (`updateSoftware`)."

**RUN:** → Fortnite / Wireless / 2.1.

#### Q2 — `Lab9Q2StudentSort.java` ⭐
**Step 1. The header**
```java
class Student implements Comparable<Student>
```
- **SAY:** "This reads as 'a Student can be compared with another Student'."

**Step 2. compareTo**
```java
public int compareTo(Student other) { return Double.compare(this.gpa, other.gpa); }
```
- **SAY:** "That's ascending. For descending: `Double.compare(other.gpa, this.gpa)`."

**Step 3. toString**
- **SAY:** "With toString overridden, `println(s)` prints a readable line instead of `Student@1b6d3586`."

**Step 4. main**
- **SAY:** "The input is 'Emma 101 3.8' on one line. `next()` reads one word, then `nextInt()` and `nextDouble()`. Then `Collections.sort(students)` with no second argument, so it uses compareTo."

**RUN:** 3 → `Emma 101 3.8` / `Liam 102 3.5` / `Olivia 103 3.9` → Liam, Emma, Olivia.

#### Q3 — `Lab9Q3VehicleSort.java`
- **SAY:** "Vehicle implements NOTHING. The sort orders live in separate classes:"
```java
class PriceComparator implements Comparator<Vehicle> {
    public int compare(Vehicle a, Vehicle b) { return Double.compare(a.getPrice(), b.getPrice()); }
}
class ModelComparator implements Comparator<Vehicle> {
    public int compare(Vehicle a, Vehicle b) { return a.getModel().compareTo(b.getModel()); }
}
Collections.sort(vehicles, new PriceComparator());
```
- **SAY:**
  - "Strings already know alphabetical order through their own `compareTo`."
  - "You need `import java.util.Comparator`. Comparable is in java.lang, so it needs no import."
  - "Pass a different comparator object and you get a different order."
- **ASK:** "Sort students by name sometimes and by roll number other times: Comparable or Comparator?" → Comparator.

---

## LAB 10 — Exceptions

### A. Explain the notes

**§1 What is an exception**
- **RUN first:** `java Lab10D1Crash.java`. **SAY:** "That's an uncaught exception. The program died, and the line after it never ran. Read a stack trace from the top: the exception type, the message, then the file and line number."

**§2 Hierarchy ⭐**
- **SAY:** "Throwable has two branches. Error (out of memory, stack overflow) you don't catch. Exception splits into two:"
  - "CHECKED exceptions, like IOException, are outside-world problems. The compiler FORCES you to catch them or declare `throws`."
  - "UNCHECKED exceptions extend RuntimeException: NPE, ArrayIndexOutOfBounds, Arithmetic, NumberFormat, InputMismatch. These are programming bugs, and the compiler doesn't force anything."

**§3 Common exceptions table**
- **SAY:** "Go down the table, one line each. Fun one: `10 / 0` throws ArithmeticException, but `10.0 / 0` gives Infinity with no exception."
- **RUN:** `java Lab10D3CommonExceptions.java`.

**§4 try / catch / finally**
- **SAY:**
  - "Put the risky code in `try` and the handling in `catch`. `finally` ALWAYS runs, even after a `return`; only `System.exit()` skips it."
  - "Catch blocks are checked top to bottom. A CHILD must come before its PARENT: `catch (Exception e)` first makes the rest unreachable, which is a compile error."
  - "Multi-catch: `catch (A | B e)`."
- **RUN:** `java Lab10D2FinallyFlow.java`.
- **ASK:** "`try { return 1; } finally { print F }`: does F print?" → Yes, before returning.

**§5 throw vs throws ⭐⭐**
- **SAY:** "`throw` (no s) is in the BODY. It creates an exception object with `new` and fires it now. `throws` (with an s) is in the SIGNATURE: a warning label listing what might be thrown. One throw at a time; throws can list several."

**§6 Custom exceptions**
- **SAY:** "`class InsufficientFundsException extends Exception`, and the constructor calls `super(msg)`. Because it extends Exception and not RuntimeException, it's CHECKED, so the compiler forces callers to handle it."
- **RUN:** `java Lab10D4CustomException.java`. Optionally `java Lab10D5InputRetry.java`: type letters when it asks for a number and watch it retry instead of crashing.

### B. Build the solutions

#### Q1 — `Lab10Q1CharacterExtractor.java`
```java
Character getCharacter(String text, int position) {
    try { return text.charAt(position); }
    catch (StringIndexOutOfBoundsException e) { System.out.println("Error: Position out of range."); return null; }
}
```
- **SAY:**
  - "Put ONLY the risky line in try, and catch the SPECIFIC exception that `charAt` throws."
  - "The return type is `Character`, not `char`. char is a primitive and can't be null; Character is the wrapper class and can. On error we return null, and main checks `if (ch != null)`."
  - "'Program continues normally.' is the proof that it didn't crash."

**RUN:** twice: `Hello` / `1` → e; `Hello` / `10` → the error, then the program continues.

#### Q2 — `Lab10Q2StringProcessor.java` ⭐
**Step 1. The signature with throws**
```java
static String processString(String[] words, int index)
        throws NullPointerException, ArrayIndexOutOfBoundsException
```

**Step 2. The body with throw**
```java
if (index < 0) throw new IllegalArgumentException("Index cannot be negative.");
String word = words[index];                       // index 5 -> Java throws AIOOBE itself
if (word == null) throw new NullPointerException("String value is null.");
return word.toUpperCase();
```
- **SAY:**
  - "The negative check comes BEFORE `words[index]`. Otherwise Java would throw its own exception first, with the wrong message."
  - "We don't check index 5 ourselves, because the array access throws by itself."

**Step 3. The caller: try INSIDE the loop, several catches**
- **SAY:**
  - "The try is inside the loop, so one failure doesn't stop the rest. All four indexes get tested."
  - "`e.getMessage()` gives back the text we passed to `new`."
  - "Order: specific catches; a general `Exception` would go last."

**RUN:** → HELLO / null error / negative error / out of range.

---

## Wrap-up (say this)
- "Everything is in the repo: https://github.com/aaaditt/oops-lab-compre. Each folder has notes.md (theory), LabNQ (full solutions) and LabND (small demos, some crash on purpose)."
- "Don't just read the solutions. Close them and re-type Lab 7 Q1 (menu) and Lab 9 Q2 (Comparable) from scratch. If you can write those two, you can write anything in the compre."
- "Summary guide + cheat sheet: https://acm-oop-lab-compre.vercel.app"
- Exam tips: match the output exactly · skeleton first for partial marks · nextLine after nextInt · 1-based vs 0-based · edge-case messages · compile often.
