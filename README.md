# ACM Learn — Zero to Hero: OOP Lab Compre Prep

**Saturday 5 Dec · 10:00 – 12:00 · Google Meet**
Course: CSF213 / ECOM213 / MACF212 — Object Oriented Programming (Java)

Each `labNN-*` folder has:
- `notes.md` — the concepts, to show (Markdown preview: `Ctrl+Shift+V` in VS Code)
- `LabNQx*.java` — full solution to each lab question (runnable, tested against the handout's sample I/O)
- `LabND1…, D2…` — one small demo per concept (run each while explaining; a few crash ON PURPOSE to show the error)
- **Check yourself** questions at the bottom of each `notes.md` — great for polls / asking the audience

Quick revision for juniors after the session → [`CHEATSHEET.md`](CHEATSHEET.md)

---

## ⏱️ Run-sheet (120 min)

| Time | Min | Folder | Show / do | Must-hit points |
|---|---|---|---|---|
| 10:00 | 5 | — | Intro, how the compre looks, how to run files | "Every lab = fields → constructor → methods → main with Scanner" |
| 10:05 | 6 | `lab01-control-flow` | D1, D2, D4 (bug → fix); Q1, Q3 | integer division, switch fall-through, **nextInt+nextLine bug** |
| 10:11 | 10 | `lab02-classes-objects` | Live-code **Q1 MovieTicket**; D1, D3 | constructor rules, `this`, static vs instance, pass-by-value |
| 10:21 | 10 | `lab03-objects-strings` | D1; Q1 Laptop (UML → code); Q2 | access modifiers table, `==` vs `equals`, immutability |
| 10:31 | 10 | `lab04-arrays` | D1; D2 (crash → fix); Q2 Car showroom | **`new Car[n]` creates nulls**, find-min pattern |
| 10:41 | 10 | `lab05-tokenizer-buffer-2d` | Q1; D2; Q2 | StringTokenizer loop, String vs StringBuffer vs StringBuilder, `k/cols, k%cols` |
| 10:51 | 4 | — | ☕ Questions so far | |
| 10:55 | 8 | `lab06-arraylist` | Q1; D1; D2 (crash) | add vs set, 0-based "3rd" = index 2, `remove(int)` vs `remove(Object)` |
| 11:03 | 8 | `lab07-linkedlist` | Q1 menu; **D2 speed race** | ArrayList vs LinkedList table, menu template |
| 11:11 | 15 | `lab08-listiterator-inheritance` | D1 cursor; Q2; D2; Q3; D3 | cursor *between* elements, `super`, **overloading vs overriding** |
| 11:26 | 15 | `lab09-interfaces-comparable-comparator` | Q1; D1; **Q2 compareTo**; Q3; D3 | abstract class vs interface, **Comparable vs Comparator**, don't `(int)(a-b)` doubles |
| 11:41 | 12 | `lab10-exceptions` | D1 crash; Q1; D2; Q2; D3 | hierarchy, checked vs unchecked, catch order, **throw vs throws** |
| 11:53 | 7 | `CHEATSHEET.md` | Exam tips + open Q&A | |

**If running late:** skip the demos for Labs 1, 5, 6 — the notes cover them. **Never skip** Labs 8–10 (heaviest theory).

---

## ▶️ Running a file

You need a **JDK 11 or newer** (`java -version` to check).

- **Quickest:** `cd lab04-arrays` then `java Lab4Q2CarShowroom.java` — single-file launch: compiles + runs in one step, no `.class` files left behind.
- **Classic way (what the lab machines use):** `javac Lab4Q2CarShowroom.java` then `java Lab4Q2CarShowroom`.
- **VS Code / IntelliJ:** open this folder, open a `.java` file, click **Run** above `main`.

Start with each folder's `notes.md`, then read the `LabNQx` solutions, then run the `LabND` demos (a few crash on purpose — read the comments).

All class names are unique across folders and there are no `package` lines, so nothing clashes.

---

## 🎯 Exam-day tips (say these at the end)

1. **Read the expected output first** — match labels/format exactly (`printf("%.2f")` for 2 decimals).
2. Write the class skeleton (fields + constructor + empty methods) **before** logic — partial marks.
3. Put `sc.nextLine()` after every `nextInt()/nextDouble()` that's followed by a `nextLine()`.
4. Positions in questions are **1-based** ("3rd movie"); Java indexes are **0-based**.
5. Handle the edge cases the question mentions: empty list, not found, invalid index → print a message, don't crash.
6. Compile early, compile often. One missing `}` costs more time than you think.
