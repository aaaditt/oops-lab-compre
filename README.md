# OOP Lab Compre Prep — Labs 1–10

**ACM Learn · Zero to Hero** · CSF213 / ECOM213 / MACF212 — Object Oriented Programming (Java)

Notes, full solutions and small runnable demos for every lab, to revise for the lab comprehensive exam.

## What's in each `labNN-*` folder

- `notes.md`: the concepts, tables and traps for that lab, plus **Check yourself** questions at the bottom.
- `LabNQx*.java`: a full solution to each lab question, tested against the handout's sample input/output.
- `LabND*.java`: one small demo per concept. A few crash **on purpose** to show the error; read the comments.

Other files:
- [`WALKTHROUGH.md`](WALKTHROUGH.md): every solution explained step by step, in the order you'd write it in the exam.
- [`CHEATSHEET.md`](CHEATSHEET.md): one-page revision.
- Summary guide online: https://acm-oop-lab-compre.vercel.app

## Labs

| Folder | Topics |
|---|---|
| `lab01-control-flow` | Scanner, if/else, loops, switch, the `nextInt` + `nextLine` bug |
| `lab02-classes-objects` | classes, constructors, `this`, static vs instance, pass-by-value |
| `lab03-objects-strings` | UML, access modifiers, encapsulation, `==` vs `equals`, String methods |
| `lab04-arrays` | arrays, passing arrays to methods, arrays of objects, min/max pattern |
| `lab05-tokenizer-buffer-2d` | StringTokenizer, StringBuffer, 2D arrays |
| `lab06-arraylist` | ArrayList operations, lists of objects, search/filter |
| `lab07-linkedlist` | LinkedList, ArrayList vs LinkedList, menu-driven programs |
| `lab08-listiterator-inheritance` | ListIterator, `extends`, `super`, overriding, polymorphism |
| `lab09-interfaces-comparable-comparator` | interfaces, abstract classes, Comparable, Comparator |
| `lab10-exceptions` | try/catch/finally, throw vs throws, custom exceptions |

## How to study

1. Read the folder's `notes.md`.
2. Read the `LabNQ` solutions alongside [`WALKTHROUGH.md`](WALKTHROUGH.md).
3. Run the `LabND` demos and predict the output before you run each one.
4. **Close the solution and write it again from scratch.** At minimum, do Lab 7 Q1 (menu program) and Lab 9 Q2 (Comparable).

## Running a file

You need a **JDK 11 or newer** (`java -version` to check).

- **Quickest:** `cd lab04-arrays` then `java Lab4Q2CarShowroom.java`. This compiles and runs in one step.
- **Classic way (as on the lab machines):** `javac Lab4Q2CarShowroom.java` then `java Lab4Q2CarShowroom`.
- **VS Code / IntelliJ:** open this folder, open a `.java` file, and click **Run** above `main`.

There are no `package` lines and all class names are unique, so files don't clash.

## Exam-day tips

1. **Read the expected output first.** Match labels and format exactly (`printf("%.2f")` for 2 decimals).
2. Write the class skeleton (fields, constructor, empty methods) **before** the logic. It earns partial marks.
3. Put `sc.nextLine()` after every `nextInt()` / `nextDouble()` that is followed by a `nextLine()`.
4. Positions in questions are **1-based** ("3rd movie"); Java indexes are **0-based**.
5. Handle the edge cases the question mentions (empty list, not found, invalid index): print a message, don't crash.
6. Compile early, compile often.
