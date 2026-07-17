# Angular Compiler

<div align="center">

## A Simplified Angular Compiler Using ANTLR4

Faculty of Information Technology — Damascus University

[![Java Version](https://img.shields.io/badge/Java-17%2B-orange.svg?style=flat-square)](https://www.oracle.com/java/)
[![ANTLR Version](https://img.shields.io/badge/ANTLR-4-blue.svg?style=flat-square)](https://www.antlr.org/)
[![License](https://img.shields.io/badge/License-Educational-green.svg?style=flat-square)](#-license)

</div>

---

## 📌 About The Project

**Angular Compiler** is a university project developed for the **Compilers course** at the Faculty of Information Technology, Damascus University.

The project implements a simplified compiler for a subset of the **Angular language** using **ANTLR4**. It demonstrates the main phases of compiler construction, starting from source code analysis until generating executable web files.

The compiler applies fundamental compiler concepts including:

- Lexical Analysis
- Syntax Analysis
- Parse Tree Generation
- Abstract Syntax Tree (AST) Construction
- AST Traversal using Visitor Pattern
- Symbol Table Generation
- Code Generation
- Error Detection and Reporting

The goal of this project is to understand and apply compiler design principles by building a simplified Angular compiler rather than supporting the complete Angular framework.

---

## 🖥️ Project Interface

<div align="center">

<table>
<tr>

<td>
<img src="docs/Screenshot 2026-07-17 161205.png" width="280" height="350" style="object-fit:cover; border-radius: 6px;"/>
</td>

<td>
<img src="docs/Screenshot 2026-07-17 161219.png" width="280" height="350" style="object-fit:cover; border-radius: 6px;"/>
</td>

<td>
<img src="docs/Screenshot 2026-07-17 161224.png" width="280" height="350" style="object-fit:cover; border-radius: 6px;"/>
</td>

</tr>
</table>

</div>

---

## 🚀 Compiler Workflow

```
Angular Source Code
        │
        ▼
Lexical Analysis (Lexer)
        │
        ▼
Syntax Analysis (Parser)
        │
        ▼
Parse Tree
        │
        ▼
Abstract Syntax Tree (AST)
        │
        ▼
AST Visitor Processing
        │
        ▼
Symbol Table Generation
        │
        ▼
Code Generation
        │
        ▼
HTML + CSS + JavaScript Files
        │
        ▼
Angular-like Web Interface
```

---

## ✨ Features

- ANTLR4 grammar for a subset of Angular
- Custom Lexer and Parser
- Parse Tree generation
- Abstract Syntax Tree construction
- Visitor Pattern implementation
- Symbol Table management with nested scopes
- Semantic analysis support
- Compiler error detection and reporting
- AST printing and visualization
- Symbol Table printing
- Code generation from AST
- Generation of HTML, CSS, and JavaScript files

---

## 🧩 Supported Angular Constructs

The implemented grammar supports a simplified subset of Angular, including:

- Import statements
- Component decorators
- Class declarations
- Variable declarations
- HTML elements
- Self-closing HTML tags
- Component templates
- Basic Angular syntax structures
- Component metadata

---

## ⚙️ Code Generation

After completing the analysis and processing phases, the compiler performs **Code Generation**.

The generated output consists of:

- **HTML files** for the generated structure
- **CSS files** for styling
- **JavaScript files** for behavior implementation

These generated files can be executed directly in a web browser, producing an interface that represents the compiled Angular component.

The generated result demonstrates how high-level Angular-like code can be transformed into executable web resources.

---

## 🏗️ Project Architecture

```
src/
│
├── Antlr/
│   └── Generated ANTLR Lexer & Parser
│
├── AST/
│   └── Abstract Syntax Tree Classes
│
├── Visitor/
│   └── AST Visitor Implementations
│
├── SymbolTable/
│   └── Symbol Table Management
│
├── Code_Generation/
│   └── HTML, CSS, JavaScript Generation
│
├── Exceptions/
│   └── Custom Compiler Exceptions
│
└── Main.java
```

---

## 🛠️ Technologies Used

| Technology              | Purpose                     |
| ----------------------- | --------------------------- |
| Java                    | Compiler Implementation     |
| ANTLR4                  | Lexer and Parser Generation |
| IntelliJ IDEA           | Development Environment     |
| HTML / CSS / JavaScript | Generated Output            |

---

## 📄 Project Resources

### 🔗 Source Code

[GitHub Repository](https://github.com/leenrabbou/Angular-Compiler)

---

### 📑 Project Report

[Project Report](docs/Compiler%20Report%20-%20final.pdf)

---

### 📊 Project Presentation

[Project Presentation](docs/مشروع%20مترجمات2024-2025.pdf)

---

## 📂 Repository Structure

```
Angular-Compiler/
│
├── src/
├── tests/
├── gen-files/
│
├── docs/
├── README.md
└── .gitignore
```

---

## ▶️ How To Run

### Requirements

- Java JDK 17+
- IntelliJ IDEA
- ANTLR4 configured

### Steps

1. Clone the repository:

```bash
git clone https://github.com/leenrabbou/Angular-Compiler.git
```

2. Open the project using IntelliJ IDEA.

3. Configure ANTLR4 libraries.

4. Run:

```
Main.java
```

5. The compiler will process the Angular source code and generate the corresponding web files.

---

## 📊 Compiler Output

The compiler produces:

- Lexer Tokens
- Parse Tree
- Abstract Syntax Tree (AST)
- Symbol Table
- Generated HTML/CSS/JavaScript files

Example:

```
Angular Source Code

        ↓

Lexer Tokens

        ↓

Parse Tree

        ↓

AST

        ↓

Symbol Table

        ↓

Generated Web Files

        ↓

Running Web Interface
```

---

## 🎓 Course Information

**Course:** Compilers  
**Faculty:** Faculty of Information Technology  
**University:** Damascus University  
**Academic Year:** 2024–2025

---

## 📜 License

This project was developed for educational purposes as part of the **Compilers course** at Damascus University.
