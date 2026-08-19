# Home Away from Home (HomeWay)

[![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![Maven](https://img.shields.io/badge/Maven-3.8%2B-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white)](https://maven.apache.org/)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg?style=for-the-badge)](https://opensource.org/licenses/MIT)

A student accommodation, lifestyle, and service discovery management system built in Java. Developed as part of the **Algorithms and Data Structures (AED)** curriculum, this project implements a complete domain system on top of custom, hand-crafted generic data structures (without relying on `java.util` collections).

---

## 📌 Table of Contents
- [Overview](#-overview)
- [Architecture & Design](#-architecture--design)
- [Custom Data Structures](#-custom-data-structures)
- [CLI Commands](#-cli-commands)
- [Project Structure](#-project-structure)
- [Getting Started](#-getting-started)
  - [Prerequisites](#prerequisites)
  - [Building with Maven](#building-with-maven)
  - [Running the Application](#running-the-application)
  - [Running Tests](#running-tests)
- [Authors & License](#-authors--license)

---

## 📖 Overview

**Home Away from Home** simulates an ecosystem for university students living abroad or away from home:
- **Geographic Bounding**: Define, load, and save geographic areas with coordinate validation.
- **Services Management**: Register and manage three types of services:
  - 🏠 **Lodging**: Accommodations with capacity constraints and pricing.
  - 🍽️ **Eating**: Dining services with menu pricing and maximum capacity.
  - 🎯 **Leisure**: Recreational venues and entertainment services.
- **Student Profiling**: Support for various student profiles (`Bookish`, `Thrifty`, `Outgoing`) with unique preferences, visit tracking, and relocation constraints.
- **Reviews & Ratings**: System for rating services with numerical scores (stars) and textual descriptions.
- **Search & Recommendation**: Tag-based filtering, proximity-based ranked search, and personalized service matching.

---

## 🏗 Architecture & Design

The project is structured with clean Object-Oriented principles and design patterns:
- **Facade Pattern**: [`Homeway`](src/homeway/Homeway.java) interface provides a unified, decoupled entry point to all domain subsystems.
- **Iterator Pattern**: Custom implementations (`Iterator`, `TwoWayIterator`, `FilterIterator`, `InOrderIterator`) for traversing custom collections.
- **Polymorphism & Inheritance**: Abstract base models (`AbstractStudent`, `AbstractService`) with specialized subclasses handling distinct business rules.
- **Predicate & Comparator Strategy**: Extensible sorting and filtering via custom functional interfaces.

---

## ⚡ Custom Data Structures

All data collections in the project are implemented from scratch in the `dataStructures` package:

| Data Structure | Description | Complexity (Avg) |
|---|---|:---:|
| **`AVLSortedMap<K, V>`** | Self-balancing AVL Tree sorted dictionary | $\mathcal{O}(\log n)$ |
| **`RBSortedMap<K, V>`** | Red-Black Tree balanced binary search tree | $\mathcal{O}(\log n)$ |
| **`BSTSortedMap<K, V>`** | Standard Binary Search Tree map | $\mathcal{O}(\log n)$ |
| **`SepChainHashTable<K, V>`** | Hash table with Separate Chaining collision resolution | $\mathcal{O}(1)$ |
| **`ClosedHashTable<K, V>`** | Hash table with Open Addressing / Closed Hashing | $\mathcal{O}(1)$ |
| **`SortedDoublyLinkedList<E>`** | Sorted doubly-linked list with bidirectional iterators | $\mathcal{O}(n)$ |
| **`DoublyLinkedList<E>`** | Generic doubly-linked list | $\mathcal{O}(1)$ ins/del |
| **`SinglyLinkedList<E>`** | Generic singly-linked list | $\mathcal{O}(1)$ prepend |
| **`QueueInList<E>`** | FIFO queue backed by linked list | $\mathcal{O}(1)$ |
| **`StackWithListInArray<E>`** | LIFO stack backed by dynamic array | $\mathcal{O}(1)$ amortized |

---

## 💻 CLI Commands

The application provides an interactive command line interface:

| Command | Description |
|---|---|
| `bounds <lat1> <lon1> <lat2> <lon2> <name>` | Defines a new geographic bounding rectangle |
| `save` | Saves the current bounds and state to a text file |
| `load <name>` | Loads bounds and state from a file |
| `service <type> <lat> <lon> <price> <capacity> <name>` | Adds a new service (`lodging`, `eating`, `leisure`) |
| `services` | Lists all registered services in order of registration |
| `student <type> <id> <name> <country> <lodging>` | Registers a new student |
| `students [country]` | Lists students alphabetically (optionally filtered by country) |
| `leave <id>` | Removes a student from the system |
| `go <id> <serviceName>` | Moves a student to an eating or leisure venue |
| `move <id> <lodgingName>` | Relocates a student to a new lodging |
| `users <serviceName>` | Lists all students currently present at a service |
| `star <id> <serviceName> <score> <comment>` | Submits a star rating and review for a service |
| `where <id>` | Locates a student's current position / residence |
| `visited <id>` | Lists all locations visited by a student |
| `ranking <type>` | Displays services ordered by star ratings |
| `ranked <type> <score> <id>` | Lists services of a given score closest to a student |
| `tag <word>` | Finds services containing a keyword in their reviews |
| `find <id> <type>` | Finds the optimal service for a student based on their profile |
| `help` | Displays available commands |
| `exit` | Terminates the application |

---

## 📂 Project Structure

```
├── pom.xml                   # Maven project configuration
├── README.md                 # Project documentation
├── .gitignore                # Git ignore rules
├── src/
│   ├── Main.java             # CLI entry point and command loop
│   ├── Tests.java            # JUnit 4 integration test suite runner
│   ├── dataStructures/       # Custom generic data structures package
│   │   ├── AVLSortedMap.java
│   │   ├── RBSortedMap.java
│   │   ├── BSTSortedMap.java
│   │   ├── SepChainHashTable.java
│   │   ├── DoublyLinkedList.java
│   │   ├── exceptions/
│   │   └── ...
│   └── homeway/              # Domain logic & business models
│       ├── Homeway.java      # Facade interface
│       ├── HomewayClass.java # Facade implementation
│       ├── AbstractStudent.java
│       ├── AbstractService.java
│       ├── exceptions/
│       └── ...
└── tests_TP_all/             # Input/Output integration test fixtures
    ├── input1 ... input18
    └── output1 ... output18
```

---

## 🚀 Getting Started

### Prerequisites
- **Java Development Kit (JDK)**: 17 or higher
- **Apache Maven**: 3.8+ (optional, for CLI build) or any standard IDE (IntelliJ IDEA, Eclipse, VS Code)

### Building with Maven
```bash
# Compile project
mvn clean compile

# Package into executable JAR
mvn package
```

### Running the Application
```bash
# Run directly from compiled classes
java -cp target/classes Main

# Or run the packaged JAR
java -jar target/home-away-from-home-1.0.0.jar
```

### Running Tests
The repository includes 18 full integration test cases matching expected input/output behaviors:
```bash
mvn test
```

---

## 📄 License
This project is open-source and available under the [MIT License](LICENSE).
