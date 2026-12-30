<div align="center">

# ☕ Java SE 17 — Part 4: Essential Java Libraries

### Master Strings, StringBuilder, equality, arrays, the Math API & the Date-Time API and prepare for the OCP 1Z0-829 certification

**Source code for the video course by _ADC with Mounir_**

[![Java](https://img.shields.io/badge/Java-SE%2017-58A6FF?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/projects/jdk/17/)
[![YouTube](https://img.shields.io/badge/Watch%20on-YouTube-FF0000?style=for-the-badge&logo=youtube&logoColor=white)](https://tinyurl.com/java17fundamental)

</div>

---

## 📖 About this repository

This repository contains **all the code examples** shown in **Part 4 — Essential Java Libraries** of the *Java SE 17 Full Course* on the **ADC with Mounir** YouTube channel.

Every folder matches one video. Open the folder, follow along with the video, run the code, break it, fix it — that is the fastest way to really learn Java.

All examples are built around the same **streaming-platform project** as the rest of the course (`Content`, `Movie`, `Series`, `Episode`, `User`, `Subscription`, `ContentType`…), so every API call has a real job: cleaning a catalog entry, building a title, comparing two shows, sorting ratings, or scheduling a release.

---

## 🎯 Who is this for?

| | Profile | How to use this repo |
|---|---|---|
| 🟢 | **Learners who finished Parts 1 to 3** — comfortable with variables, operators, `if`, `switch` and loops | Follow the folders in order, one video at a time |
| 🔵 | **Developers coming from JavaScript, Python, C# or Kotlin** | Jump to the topics you need — Java's immutable `String`, `StringBuilder`, `==` versus `equals()`, arrays and `java.time` have their own rules |
| 🟠 | **OCP 1Z0-829 candidates** | Focus on the 🎓 exam traps and practice questions in each video — concatenation order, `substring()` indexes, immutability, equality and date math are heavily tested |

---

## 🗂️ Course content

| # | Folder | Video topic | What you'll learn | Status |
|:-:|---|---|---|:-:|
| 1 | `Part_4_1_Essential_Java_Libraries` | **Shaping text with Java Strings** | Concatenation with `+` (left to right), immutability, `length()`, `charAt()`, `indexOf()`, `substring()`, case and `equals()` / `equalsIgnoreCase()`, `startsWith()` / `contains()` / `replace()`, `strip()` / `trim()`, `indent()` / `stripIndent()`, `isEmpty()` / `isBlank()`, `format()` / `formatted()`, method chaining | ✅ |
| 2 | `Part_4_2_Essential_Java_Libraries` | **Editing text in place with StringBuilder** | Why `String +=` in a loop wastes objects, mutability and chaining (methods return the same builder), the three constructors and capacity, `length()` / `charAt()` / `indexOf()` / `substring()`, `append()`, `insert()`, `delete()` / `deleteCharAt()`, `replace()`, `reverse()`, `toString()` | ✅ |
| 3 | `Part_4_3_Essential_Java_Libraries` | **Telling same objects from equal values** | `==` on references vs `equals()`, why `StringBuilder` doesn't override `equals()`, why `String == StringBuilder` does not compile, the string pool, compile-time constants vs runtime Strings (`trim()`, `+=`), `new String()`, `intern()` | ✅ |
| 4 | `Part_4_4_Essential_Java_Libraries` | **Storing many values with Java arrays** | Creating arrays (default values, `{ }`, anonymous arrays), where the brackets go (`int[] a, b` vs `int a[], b`), varargs, arrays of objects and `ArrayStoreException`, `length` and indexes, `Arrays.sort()`, `Arrays.binarySearch()`, `Arrays.compare()`, `Arrays.mismatch()`, `Arrays.equals()`, multidimensional and asymmetric arrays | ✅ |
| 5 | `Part_4_5_Essential_Java_Libraries` | **Crunching numbers with the Math class** | `Math.max()` / `Math.min()` (the widest type wins), `Math.round()` (`long` from a `double`, `int` from a `float`, halves round up), `Math.ceil()` / `Math.floor()` (always a `double`), `Math.pow()`, `Math.random()` and a range of whole numbers, return types and the casts they need | ✅ |
| 6 | `Part_4_6_Essential_Java_Libraries` | **Mastering dates, times and time zones** | `LocalDate` / `LocalTime` / `LocalDateTime` / `ZonedDateTime` with `now()` and `of()` (months start at 1), time zone offsets, `plus`/`minus` methods (immutable: assign the result), `Period` and `Duration` (and which class accepts which), `ChronoUnit.between()`, `Instant`, daylight saving time | ✅ |
| 7 | NO LABS (see the video) | **Chapter Review & Practice Questions** | Summary, exam essentials and OCP-style practice questions | ✅ |

> ✅ Available · 🔜 Coming soon — the repo is updated as new videos are released.

---

## 🎓 OCP 1Z0-829 objectives covered

- **Handling date, time, text, numeric and boolean values**
  - Use primitives and wrapper classes including Math API, parentheses, type promotion, and casting to evaluate arithmetic and boolean expressions
  - Manipulate text, including text blocks, using String and StringBuilder classes
  - Manipulate date, time, duration, period, instant and time-zone objects using Date-Time API
- **Working with Arrays and Collections**
  - Create Java arrays, List, Set, Map, and Deque collections, and add, remove, update, retrieve and sort their elements

---

## 🛠️ Prerequisites

- **JDK 17** installed ([Eclipse Temurin](https://adoptium.net/) or [Oracle JDK](https://www.oracle.com/java/technologies/downloads/#java17))
- A code editor — the course uses **VS Code** with the *Extension Pack for Java*, but any IDE works (IntelliJ IDEA, Eclipse…)
- The **basics of Java syntax**: variables and primitive types (covered in [Part 1](https://github.com/adcwithmounir/Java17_Part_1_Fundamentals_Core_Syntax)), operators (covered in [Part 2](https://github.com/adcwithmounir/Java17_Part_2_Expressions_Computations)) and control flow (covered in [Part 3](https://github.com/adcwithmounir/Java17_Part_3_Control_Flow_Conditionals))

Check your installation:

```bash
javac -version   # should print 17.x
java  -version   # should print 17.x
```

---

## 🚀 Getting started

```bash
# 1. Clone the repository
git clone https://github.com/adcwithmounir/Java17_Part_4_Essential_Java_Libraries.git
cd Java17_Part_4_Essential_Java_Libraries

# 2. Open the folder of the video you are watching
cd Part_4_1_Essential_Java_Libraries
```

Each folder is independent. You can open it directly in VS Code, or compile and run from the terminal:

```bash
# Compile all the classes of the folder
javac *.java

# Run the class that has the main method (no .class extension!)
java CatalogCleaner
```

---

## 📺 Watch the course

| Resource | Link |
|---|---|
| 📃 Part 4 playlist | [Java SE 17 (Part 4) Essential Java Libraries](https://www.youtube.com/playlist?list=PLU7JGnzE_Pyw) |
| 📃 Part 1 playlist (start here if you're new) | [tinyurl.com/java17fundamental](https://tinyurl.com/java17fundamental) |
| 📃 All the course playlists | [youtube.com/@ADCWithMounir/playlists](https://www.youtube.com/@ADCWithMounir/playlists) |
| 💻 Source code (this repo) | [github.com/adcwithmounir/Java17_Part_4_Essential_Java_Libraries](https://github.com/adcwithmounir/Java17_Part_4_Essential_Java_Libraries) |

---

## 🧭 Course roadmap

This repository is **Part 4** of a complete Java SE 17 course. Each part has its own repository.

| Part | Topic | Status |
|:-:|---|:-:|
| 1 | [Java Fundamentals / Core Syntax](https://github.com/adcwithmounir/Java17_Part_1_Fundamentals_Core_Syntax) | ✅ |
| 2 | [Expressions & Computations](https://github.com/adcwithmounir/Java17_Part_2_Expressions_Computations) | ✅ |
| 3 | [Control Flow & Conditionals](https://github.com/adcwithmounir/Java17_Part_3_Control_Flow_Conditionals) | ✅ |
| 4 | [Essential Java Libraries](https://github.com/adcwithmounir/Java17_Part_4_Essential_Java_Libraries) | ✅ |
| 5 | [Functions & Parameters](https://github.com/adcwithmounir/Java17_Part_5_Functions_Parameters) | ✅ |
| 6 | [Object-Oriented Basics](https://github.com/adcwithmounir/Java17_Part_6_Object_Oriented_Basics) | ✅ |
| 7 | [Interfaces & Abstract Types](https://github.com/adcwithmounir/Java17_Part_7_Interfaces_Abstract_Types) | ✅ |
| 8 | [Functional Programming](https://github.com/adcwithmounir/Java17_Part_8_Functional_Programming) | ✅ |
| 9 | [Data Structures & Type Safety](https://github.com/adcwithmounir/Java17_Part_9_Data_Structures_Type_Safety) | ✅ |
| 10 | [Data Processing Pipelines](https://github.com/adcwithmounir/Java17_Part_10_Data_Processing_Pipelines) | ✅ |
| 11 | [Error Handling & i18n](https://github.com/adcwithmounir/Java17_Part_11_Error_Handling_I18n) | ✅ |
| 12 | [Java Module System (JPMS)](https://github.com/adcwithmounir/Java17_Part_12_Java_Module_System) | ✅ |
| 13 | [Multithreading & Parallelism](https://github.com/adcwithmounir/Java17_Part_13_Multithreading_Parallelism) | ✅ |
| 14 | [File & Stream Operations](https://github.com/adcwithmounir/Java17_Part_14_File_Stream_Operations) | ✅ |
| 15 | [Database Connectivity](https://github.com/adcwithmounir/Java17_Part_15_Database_Connectivity) | ✅ |

> ✅ Available · 🚧 In progress · 🔜 Coming soon

---

## 📚 Recommended reading

This course is inspired by, and complements, the official study guide:

> **OCP Oracle Certified Professional Java SE 17 Developer Study Guide: Exam 1Z0-829**
> Scott Selikoff & Jeanne Boyarsky — Sybex

The course does not replace the book. All code, explanations and practice questions in this repository are original.

---

## 🤝 Contributing

Found a typo, a bug, or have an idea for a better example?
Feel free to [open an issue](https://github.com/adcwithmounir/Java17_Part_4_Essential_Java_Libraries/issues) or submit a pull request. Questions about the videos are welcome in the YouTube comments too.

---

## 📄 License

This project is licensed under the [MIT License](./LICENSE) — use the code freely to learn and practice.

---

<div align="center">

**⭐ If this repository helps you learn Java, give it a star — it helps other learners find it!**

Made with ☕ by **ADC with Mounir**

</div>
