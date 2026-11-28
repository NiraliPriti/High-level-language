# Java-Basics: DSA + Java, JavaScript & Python Interview Q&A

A structured repository of **Data Structures & Algorithms solutions in Java** and a **question-and-answer bank for Java, JavaScript and Python**, built for technical interview preparation.

Every DSA solution includes complexity analysis, an optimized approach and runnable test cases. Every Q&A entry gives a short answer first, then a deeper explanation with code.

---

## 📑 Table of Contents

1. [What's Inside](#-whats-inside)
2. [Repository Structure](#-repository-structure)
3. [DSA Progress Dashboard](#-dsa-progress-dashboard)
4. [Interview Q&A Index](#-interview-qa-index)
5. [Code Standards](#-code-standards)
6. [Core Technical Focus](#-core-technical-focus)
7. [How to Use This Repo](#-how-to-use-this-repo)

---

## 📦 What's Inside

| Section | Language | Content |
| :--- | :---: | :--- |
| **DSA Solutions** | Java | Arrays, strings, linked lists, trees, graphs, recursion, sorting, DP, greedy |
| **Concurrency** | Java | Threads, synchronization, executors and common interview scenarios |
| **Interview Q&A** | Java | OOP, Collections, JVM and memory, exceptions, Java 8+ features, multithreading |
| **Interview Q&A** | JavaScript | Closures, scope, `this`, prototypes, promises and async/await, event loop, ES6+ |
| **Interview Q&A** | Python | Data types, mutability, OOP, decorators and generators, comprehensions, common pitfalls |

---

## 🛠️ Repository Structure

```text
📁 Java-Basics/
├── 📁 dsa/
│   ├── 📁 arrays/
│   ├── 📁 strings/
│   ├── 📁 linked_list/
│   ├── 📁 trees/
│   ├── 📁 graphs/
│   ├── 📁 recursion/
│   ├── 📁 sorting/
│   ├── 📁 dynamic_programming/
│   └── 📁 greedy/
├── 📁 concurrency/                 # Java multithreading and synchronization
├── 📁 interview_qa/
│   ├── 📄 java.md                  # Java questions & answers
│   ├── 📄 javascript.md            # JavaScript questions & answers
│   └── 📄 python.md                # Python questions & answers
└── 📄 README.md
```

---

## 📊 DSA Progress Dashboard

| Topic | Problem | LeetCode # | Solution | Complexity | Difficulty |
| :--- | :--- | :---: | :--- | :--- | :---: |
| Arrays | Two Sum | 1 | [TwoSum.java](dsa/arrays/TwoSum.java) | O(N) time / O(N) space | 🟢 Easy |
| Arrays | Container With Most Water | 11 | [ContainerWater.java](dsa/arrays/ContainerWater.java) | O(N) time / O(1) space | 🟡 Medium |
| Linked List | Reverse Linked List | 206 | [ReverseList.java](dsa/linked_list/ReverseList.java) | O(N) time / O(1) space | 🟢 Easy |
| Strings | Longest Substring Without Repeating Characters | 3 | [LongestSubstring.java](dsa/strings/LongestSubstring.java) | O(N) time / O(K) space | 🟡 Medium |
| Trees | Maximum Depth of Binary Tree | 104 | [MaxDepthBinaryTree.java](dsa/trees/MaxDepthBinaryTree.java) | O(N) time / O(H) space | 🟢 Easy |

> *K = size of the character set / window, H = height of the tree.*

---

## ❓ Interview Q&A Index

Each file follows the same format:

> **Q. Question**
> **Short answer:** 1–2 lines you could say out loud in an interview.
> **Explanation:** the details, with a code example where useful.

| Language | File | Topics Covered |
| :--- | :--- | :--- |
| ☕ Java | [java.md](interview_qa/java.md) | OOP pillars, `equals()` vs `==`, `HashMap` internals, `String` immutability, checked vs unchecked exceptions, streams and lambdas, garbage collection, `synchronized` vs `volatile` |
| 🟨 JavaScript | [javascript.md](interview_qa/javascript.md) | `var`/`let`/`const`, hoisting, closures, `this` binding, prototypal inheritance, event loop, promises, `async/await`, debounce vs throttle |
| 🐍 Python | [python.md](interview_qa/python.md) | Lists vs tuples, mutable vs immutable, `*args`/`**kwargs`, decorators, generators, shallow vs deep copy, `is` vs `==`, list comprehensions |

---

## 💡 Code Standards

Every DSA class file follows these conventions:

1. **Naive → optimized:** a brute-force version (commented out) sits above the optimized solution, so the improvement in reasoning is visible.
2. **Complexity in Javadoc:** time and space complexity are documented in the class header, with a one-line justification.
3. **Generics where relevant:** custom data structures use `<T>` for compile-time type safety.
4. **Runnable `main`:** each file includes at least three test cases covering a normal case, a boundary case and an edge or negative case (empty input, single element, duplicates, null).

Q&A entries follow these conventions:

1. **Answer first:** a short, interview-ready answer comes before the explanation.
2. **Runnable examples:** code snippets are small enough to copy and run.
3. **Pitfalls noted:** common mistakes and follow-up questions are listed at the end of each entry.

---

## 🎯 Core Technical Focus

* **Java Collections Framework:** `ArrayList`, `HashMap`, `HashSet`, `PriorityQueue`, and when to choose each.
* **Memory efficiency:** primitives (`int`, `char`) versus wrapper objects (`Integer`, `Character`) and their cost at scale.
* **Language fundamentals across Java, JavaScript and Python:** typing, mutability, scope, and how each language handles concurrency and asynchrony.
* **Complexity thinking:** being able to justify why an approach is O(N) rather than just stating it.

---

## 🚀 How to Use This Repo

1. **Practising DSA:** pick a topic from the dashboard, try the problem yourself, then compare with the solution.
2. **Revising for interviews:** read the "Short answer" lines in `interview_qa/` first, then open the explanation for anything you can't answer from memory.
3. **Running a solution:**
   ```bash
   javac dsa/arrays/TwoSum.java
   java -cp dsa/arrays TwoSum
   ```

---

## 🗺️ Roadmap

- [ ] Add more graph problems (BFS, DFS, Dijkstra)
- [ ] Add dynamic programming set (knapsack, LCS, LIS)
- [ ] Grow each Q&A file to 50+ questions
- [ ] Add a "Common mistakes" section per language
