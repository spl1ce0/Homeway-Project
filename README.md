# Homeaway From Home! (HomeWay)

[![Java](https://img.shields.io/badge/Java-17%2B%20%2F%2021-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![Mooshak](https://img.shields.io/badge/Mooshak-100%2F100%20Points-success?style=for-the-badge&logo=checkmarx&logoColor=white)](https://mooshak.dcc.fc.up.pt/)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg?style=for-the-badge)](https://opensource.org/licenses/MIT)

A student accommodation, lifestyle, and service discovery management system built in Java. Developed for the **Algorithms and Data Structures (AED)** curriculum at **NOVA School of Science and Technology (NOVA FCT)**, this project implements a complete domain management system strictly built on top of a custom, hand-crafted generic data structures library with zero reliance on `java.util` collections.

---

## Table of Contents
- [Overview](#overview)
- [Academic Context & Constraints](#academic-context--constraints)
- [Domain Model & Business Logic](#domain-model--business-logic)
  - [Services](#services)
  - [Student Profiles & Behaviors](#student-profiles--behaviors)
  - [Rating & Review System](#rating--review-system)
  - [Geographic Coordinates & Distance](#geographic-coordinates--distance)
  - [Custom String Processing (KMP Tag Search)](#custom-string-processing-kmp-tag-search)
- [Architecture & Design Patterns](#architecture--design-patterns)
- [Custom Data Structures Library](#custom-data-structures-library)
- [Complexity Analysis](#complexity-analysis)
  - [Space Complexity](#space-complexity)
  - [Time Complexity Table](#time-complexity-table)
- [CLI Commands Reference](#cli-commands-reference)
- [Project Structure](#project-structure)
- [Getting Started & Testing](#getting-started--testing)
  - [Prerequisites](#prerequisites)
  - [Compilation & Execution](#compilation--execution)
  - [Running Integration Tests](#running-integration-tests)
- [Authors](#authors)
- [License](#license)

---

## Overview

**Homeaway From Home (HomeWay)** simulates an urban ecosystem designed to assist university students living away from home (modeled around the Lisbon Metropolitan Area, encompassing Almada, Monte da Caparica, and Costa da Caparica).

The platform manages:
1. **Geographic Bounding Boxes**: Definable rectangular geographic areas with coordinate bounds, persisted across sessions via binary object serialization.
2. **Multi-Category Services**: Lodging accommodations, dining venues, and cultural/leisure centers with pricing, capacity, and student discount modeling.
3. **Student Behavioral Archetypes**: Modeling different spending habits, mobility constraints, and location tracking histories (`Bookish`, `Outgoing`, and `Thrifty`).
4. **Evaluations & Reputation**: Dynamic rating system calculating rounded rolling averages, maintaining tie-breaker order based on last update timestamp.
5. **Personalized Recommendations & Proximity Search**: Manhattan-distance ranking, profile-tailored recommendations, and custom substring tag filtering.

---

## Academic Context & Constraints

This application was developed as part of the **Algorithms and Data Structures (AED)** course (2nd Year, BSc in Computer Science and Engineering — *Licenciatura em Engenharia Informática*, NOVA FCT).

The project was subject to strict academic and performance requirements:
- **Zero `java.util` Collections**: No built-in Java data structures (e.g., `ArrayList`, `HashMap`, `TreeMap`, `LinkedList`) were permitted. All abstract data types (lists, stacks, queues, hash tables, balanced binary search trees) had to be designed and implemented from scratch with generic type parameters.
- **Pure Low-Level String Processing**: For review keyword filtering (`tag` command), standard `java.lang.String` methods (such as `.contains()`, `.indexOf()`, `.toLowerCase()`, `.split()`) were forbidden. The system implements a custom **Knuth-Morris-Pratt (KMP)** algorithm operating directly on primitive `char[]` arrays.
- **Persistence & Serialization**: Full geographic state serialization to secondary storage (`.ser` binary files) using Java Object Streams without compromising custom collection integrity.
- **Strict Complexity Bounds**: Core operations were optimized for amortized $\mathcal{O}(1)$ hash lookups, $\mathcal{O}(\log n)$ balanced tree updates, and efficient bucketed ranking retrievals.

---

## Domain Model & Business Logic

```mermaid
classDiagram
    class Homeway {
        <<interface>>
        +bounds()
        +save()
        +load()
        +service()
        +student()
        +go()
        +move()
        +star()
        +ranking()
        +ranked()
        +tag()
        +find()
    }

    class Bounds {
        <<interface>>
        +isInside(lat, lon)
        +addService(service)
        +addStudent(student)
        +evalService(name, score, desc)
        +getRelevantService(student, type)
    }

    class Service {
        <<interface>>
        +getName()
        +getType()
        +getLoc()
        +getPrice()
        +getAverageEval()
        +findTag(tag)
    }

    class Student {
        <<interface>>
        +getName()
        +getType()
        +getCountry()
        +getLocation()
        +getHome()
    }

    Homeway <|.. HomewayClass
    Bounds <|.. BoundsClass
    HomewayClass o-- BoundsClass

    Service <|.. AbstractService
    AbstractService <|-- LodgingClass
    AbstractService <|-- EatingClass
    AbstractService <|-- LeisureClass

    Student <|.. AbstractStudent
    AbstractStudent <|-- BookishStudentClass
    AbstractStudent <|-- OutgoingStudentClass
    AbstractStudent <|-- ThriftyStudentClass

    BoundsClass o-- Service
    BoundsClass o-- Student
```

### Services
Each service has a unique name, geographic coordinates $(lat, lon)$, base price, and an initial default score of 4 stars:
- **Lodging**: Represents student residences and apartments. Includes monthly room cost and maximum student capacity. Tracks currently resident students.
- **Eating**: Represents student canteens and restaurants. Includes daily student menu price and seating capacity. Tracks students currently dining.
- **Leisure**: Represents cultural venues, cinemas, and recreation. Includes ticket price and percentage student discount ($0 \le discount \le 100\%$).

### Student Profiles & Behaviors
- **Bookish Students**: Concerned with academic life and culture. They maintain an ordered history of visited leisure locations.
- **Outgoing Students**: Active explorers. They maintain an ordered history of all locations visited (residences, eating spots, and leisure venues).
- **Thrifty Students**: Budget-conscious students living strictly on a budget:
  - Do not store visited location histories.
  - Automatically track the cheapest lodging and eating services discovered.
  - If instructed to go (`go`) to a dining service more expensive than their known minimum, they are flagged as distracted: `"<student> is distracted!"`.
  - Reject moving (`move`) to a new home unless the new lodging is strictly cheaper than their current residence.

### Rating & Review System
- Services accumulate star ratings ($1 \dots 5$) accompanied by textual descriptions.
- The service score is dynamically calculated as the rounded rolling average: $\text{round}\left(\frac{\sum \text{stars}}{\text{count}}\right)$.
- When ratings are updated, the service is repositioned within sorted collections, maintaining tie-breaker precedence according to the timestamp/order of the last evaluation update.

### Geographic Coordinates & Distance
- Coordinates $(latitude, longitude)$ are handled as scaled 64-bit integers ($real \times 10^9$) to avoid floating-point inaccuracies.
- Distance between any two points $l_1 = (lat_1, lon_1)$ and $l_2 = (lat_2, lon_2)$ is computed using the **Manhattan Distance**:
  $$d(l_1, l_2) = |lat_1 - lat_2| + |lon_1 - lon_2|$$

### Custom String Processing (KMP Tag Search)
The `tag` command filters services whose review comments contain a specific keyword. To comply with course constraints prohibiting `java.lang.String` manipulation:
1. Review strings are represented and traversed as `char[]` arrays.
2. The **Knuth-Morris-Pratt (KMP)** algorithm computes the Longest Prefix Suffix (LPS) table for $\mathcal{O}(N + M)$ pattern matching.
3. Case-insensitivity is achieved via ASCII character arithmetic (`ch + 32`).
4. Whole-word boundary checking ensures substring matches do not produce false positives inside larger alphanumeric tokens.

---

## Architecture & Design Patterns

The architecture separates concerns across clear abstraction layers:
- **Facade Pattern**: [`Homeway`](src/homeway/Homeway.java) interface provides a single decoupled entry point for the CLI to interact with the domain model, coordinating bounding areas, serialization, and error translation.
- **Iterator Pattern**: Extensible collection traversal through custom generic iterators ([`TwoWayIterator`](src/dataStructures/TwoWayIterator.java), [`FilterIterator`](src/dataStructures/FilterIterator.java), [`InOrderIterator`](src/dataStructures/InOrderIterator.java), [`KeysIterator`](src/dataStructures/KeysIterator.java), [`ValuesIterator`](src/dataStructures/ValuesIterator.java)).
- **Strategy / Comparator Pattern**: Decoupled ordering strategies ([`ServicesComparator`](src/homeway/ServicesComparator.java), [`RankedServicesComparator`](src/homeway/RankedServicesComparator.java), [`CheaperComparator`](src/homeway/CheaperComparator.java), [`StudentsComparator`](src/homeway/StudentsComparator.java)).
- **Predicate Filtering**: Custom functional filtering via [`Predicate<E>`](src/dataStructures/Predicate.java) for country filters ([`IsFromCountry`](src/homeway/IsFromCountry.java)) and tag searches ([`ServiceHasTag`](src/homeway/ServiceHasTag.java)).

---

## Custom Data Structures Library

All data structures in `dataStructures/` are implemented from scratch with generic type parameters:

| Data Structure | Description | Complexity (Avg) | Complexity (Worst) |
|---|---|:---:|:---:|
| **`AVLSortedMap<K, V>`** | Self-balancing AVL search tree map | $\mathcal{O}(\log n)$ | $\mathcal{O}(\log n)$ |
| **`RBSortedMap<K, V>`** | Balanced Red-Black Tree sorted map with rotations & color flips | $\mathcal{O}(\log n)$ | $\mathcal{O}(\log n)$ |
| **`BSTSortedMap<K, V>`** | Standard Binary Search Tree map | $\mathcal{O}(\log n)$ | $\mathcal{O}(n)$ |
| **`SepChainHashTable<K, V>`** | Hash table with Separate Chaining & dynamic rehashing | $\mathcal{O}(1)$ | $\mathcal{O}(n)$ |
| **`ClosedHashTable<K, V>`** | Hash table with Open Addressing / Closed Hashing | $\mathcal{O}(1)$ | $\mathcal{O}(n)$ |
| **`SortedDoublyLinkedList<E>`** | Sorted doubly-linked list with bidirectional iterators | $\mathcal{O}(n)$ | $\mathcal{O}(n)$ |
| **`DoublyLinkedList<E>`** | Generic doubly-linked list with head/tail pointers | $\mathcal{O}(1)$ ins/del | $\mathcal{O}(1)$ ins/del |
| **`SinglyLinkedList<E>`** | Generic singly-linked list | $\mathcal{O}(1)$ prepend | $\mathcal{O}(n)$ access |
| **`ListInArray<E>`** | Dynamically resizing array-backed list | $\mathcal{O}(1)$ amortized | $\mathcal{O}(n)$ copy |
| **`QueueInList<E>`** | FIFO queue backed by a linked list | $\mathcal{O}(1)$ | $\mathcal{O}(1)$ |
| **`StackWithListInArray<E>`** | LIFO stack backed by dynamic array | $\mathcal{O}(1)$ amortized | $\mathcal{O}(n)$ |

---

## Complexity Analysis

### Space Complexity
Let $S$ denote the number of registered services and $E$ denote the number of registered students.
$$\text{Space Complexity} = \mathcal{O}(4S + 3E) = \mathcal{O}(S + E)$$

### Time Complexity Table

| Command | Involved Classes | Best Case | Worst Case | Complexity Rationale |
|---|---|:---:|:---:|---|
| **`bounds`** | `HomewayClass`, `BoundsClass` | $\mathcal{O}(1)$ | $\mathcal{O}(1)$ | Area initialization and boundary coordinate validation |
| **`save`** | `HomewayClass`, `BoundsClass` | $\mathcal{O}(1)$ | $\mathcal{O}(S + E)$ | Object serialization iterates over all stored services and students |
| **`load`** | `HomewayClass`, `BoundsClass` | $\mathcal{O}(1)$ | $\mathcal{O}(S + E)$ | Object deserialization reads all stored entities from disk |
| **`service`** | `HomewayClass`, `BoundsClass`, `AbstractService` | $\mathcal{O}(1)$ | $\mathcal{O}(S)$ | Insertion into `SortedDoublyLinkedList` (`allRankedServices`) |
| **`student`** | `HomewayClass`, `BoundsClass`, `AbstractStudent`, `LodgingClass` | $\mathcal{O}(\log E)$ | $\mathcal{O}(E)$ | $\mathcal{O}(\log E)$ insert into `RBSortedMap`, $\mathcal{O}(E)$ when hash table rehashes |
| **`leave`** | `HomewayClass`, `BoundsClass`, `AbstractStudent`, `LodgingClass` | $\mathcal{O}(\log E)$ | $\mathcal{O}(E)$ | Removing from `RBSortedMap` and registration order index |
| **`students`** | `HomewayClass`, `BoundsClass`, `AbstractStudent` | $\mathcal{O}(E)$ | $\mathcal{O}(E)$ | Traversal of student records (alphabetical or country-filtered) |
| **`go`** | `HomewayClass`, `BoundsClass`, `AbstractStudent`, `EatingClass` | $\mathcal{O}(1)$ | $\mathcal{O}(V)$ | $\mathcal{O}(1)$ hash lookups; $\mathcal{O}(V)$ updating visited services for outgoing students |
| **`move`** | `HomewayClass`, `BoundsClass`, `AbstractStudent`, `LodgingClass` | $\mathcal{O}(R)$ | $\mathcal{O}(R + V)$ | Resident removal from source lodging ($R$) and history update ($V$) |
| **`users`** | `HomewayClass`, `BoundsClass`, `ServiceWithCapacity` | $\mathcal{O}(U)$ | $\mathcal{O}(U)$ | Iteration over the $U$ occupants currently inside the service |
| **`where`** | `HomewayClass`, `BoundsClass`, `AbstractStudent` | $\mathcal{O}(1)$ | $\mathcal{O}(E)$ | Direct hash table lookup of student record |
| **`visited`** | `HomewayClass`, `BoundsClass`, `StudentWithVisitedServices` | $\mathcal{O}(V)$ | $\mathcal{O}(V)$ | Traversal of student's recorded visited list |
| **`star`** | `HomewayClass`, `BoundsClass`, `AbstractService` | $\mathcal{O}(1)$ | $\mathcal{O}(S)$ | Relocating service within `allRankedServices` and type-rating buckets |
| **`ranking`** | `HomewayClass`, `BoundsClass`, `AbstractService` | $\mathcal{O}(S)$ | $\mathcal{O}(S)$ | In-order traversal of `allRankedServices` list |
| **`ranked`** | `HomewayClass`, `BoundsClass`, `RankedServicesComparator` | $\mathcal{O}(H)$ | $\mathcal{O}(S)$ | Iterating through bucket $H$ of specified type and star rating |
| **`tag`** | `HomewayClass`, `BoundsClass`, `ServiceHasTag` | $\mathcal{O}(S)$ | $\mathcal{O}(S \cdot L)$ | KMP search across review descriptions for all registered services |
| **`find`** | `HomewayClass`, `BoundsClass`, `CheaperComparator`, `ServicesComparator` | $\mathcal{O}(S)$ | $\mathcal{O}(S)$ | Comparing registered services by price or rating |

---

## CLI Commands Reference

| Command & Syntax | Description | Possible Error Messages / Feedback |
|---|---|---|
| `bounds <lat1> <lon1> <lat2> <lon2> <name>` | Defines a new rectangular bounding box | `Invalid bounds.`<br>`Bounds already exists. Please load it!` |
| `save` | Serializes the active bounding box and state to `<name>.ser` | `System bounds not defined.` |
| `load <name>` | Deserializes an existing bounding area from disk | `Bounds <name> does not exists.`<br>`System bounds not defined.` |
| `service <type> <lat> <lon> <price> <value> <name>` | Adds a service (`lodging`, `eating`, `leisure`) | `Invalid service type!`<br>`Invalid location!`<br>`Invalid <type> price!`<br>`Invalid discount price!`<br>`Invalid capacity!`<br>`<name> already exists!` |
| `services` | Lists all registered services in insertion order | `No services yet!` |
| `student <type> <name> <country> <lodging>` | Registers a new student (`bookish`, `outgoing`, `thrifty`) | `Invalid student type!`<br>`lodging <name> does not exist!`<br>`lodging <name> is full!`<br>`<name> already exists!` |
| `students [all\|country]` | Lists students alphabetically (`all`) or in registration order (`country`) | `No students yet!`<br>`No students from <country>!` |
| `leave <name>` | Removes a student from the system | `<name> does not exist!` |
| `go <studentName> <serviceName>` | Moves a student to an eating or leisure location | `Unknown <serviceName>!`<br>`<studentName> does not exist!`<br>`<serviceName> is not a valid service!`<br>`Already there!`<br>`eating <name> is full!` |
| `move <studentName> <lodgingName>` | Relocates a student to a new residence | `lodging <name> does not exist!`<br>`<studentName> does not exist!`<br>`That is <studentName>'s home!`<br>`lodging <name> is full!`<br>`Move is not acceptable for <name>!` |
| `users [>\|<] <serviceName>` | Lists students at a service (oldest-to-newest `>` or newest-to-oldest `<`) | `This order does not exists!`<br>`<serviceName> does not exist!`<br>`<serviceName> does not control student entry and exit!`<br>`No students on <serviceName>!` |
| `where <studentName>` | Displays current coordinates and location of a student | `<studentName> does not exist!` |
| `visited <studentName>` | Lists locations stored in a student's history | `<studentName> does not exist!`<br>`<studentName> is thrifty!`<br>`<studentName> has not visited any locations!` |
| `star <score> <serviceName> <comment>` | Submits a star rating ($1 \dots 5$) and review comment | `Invalid evaluation!`<br>`<serviceName> does not exist!` |
| `ranking` | Lists all services in descending order of average rating | `No services in the system.` |
| `ranked <type> <score> <studentName>` | Lists services of `<type>` and `<score>` closest to `<studentName>` (Manhattan Distance) | `Invalid stars!`<br>`<studentName> does not exist!`<br>`Invalid service type!`<br>`No <type> services!`<br>`No <type> services with average!` |
| `tag <word>` | Lists services containing `<word>` in review descriptions (KMP matching) | `There are no services with this tag!` |
| `find <studentName> <serviceType>` | Finds the optimal service for `<studentName>` (highest rating or cheapest) | `Invalid service type!`<br>`<studentName> does not exist!`<br>`No <serviceType> services!` |
| `help` | Prints available CLI commands | Displays command manual |
| `exit` | Saves current bounds and terminates program | `Bye!` |

---

## Project Structure

```
projeto2fase/
├── README.md                           # Comprehensive project documentation
├── LICENSE                             # MIT License
├── .gitignore                          # Git ignore definitions
├── AED_2025_26_TP_v2.pdf               # Official course assignment specification
├── src/
│   ├── Main.java                       # CLI driver and command loop
│   ├── Tests.java                      # Automated test harness for Mooshak test suites
│   ├── dataStructures/                 # Hand-crafted generic data structures
│   │   ├── AVLSortedMap.java           # Self-balancing AVL tree
│   │   ├── RBSortedMap.java            # Red-Black balanced search tree
│   │   ├── BSTSortedMap.java           # Binary search tree
│   │   ├── SepChainHashTable.java      # Separate chaining hash table
│   │   ├── ClosedHashTable.java        # Open addressing hash table
│   │   ├── DoublyLinkedList.java       # Doubly linked list
│   │   ├── SinglyLinkedList.java       # Singly linked list
│   │   ├── SortedDoublyLinkedList.java # Sorted doubly linked list
│   │   ├── ListInArray.java            # Resizable array list
│   │   ├── QueueInList.java            # Queue ADT
│   │   ├── StackWithListInArray.java   # Stack ADT
│   │   ├── Iterators / Comparators     # Custom iterator and comparator strategies
│   │   └── exceptions/                 # Data structure exception definitions
│   └── homeway/                        # Domain logic and business entities
│       ├── Homeway.java                # Facade interface
│       ├── HomewayClass.java           # Facade implementation & serialization
│       ├── Bounds.java                 # Bounding area interface
│       ├── BoundsClass.java            # Geographic bounds & multi-index management
│       ├── AbstractService.java        # Service base class & KMP text search
│       ├── LodgingClass.java           # Accommodation service
│       ├── EatingClass.java            # Dining service
│       ├── LeisureClass.java           # Cultural / leisure service
│       ├── AbstractStudent.java        # Student base model
│       ├── BookishStudentClass.java    # Bookish profile
│       ├── OutgoingStudentClass.java   # Outgoing profile
│       ├── ThriftyStudentClass.java    # Thrifty profile
│       ├── EvaluationClass.java        # Star evaluation & description
│       └── exceptions/                 # Domain exception classes
└── tests_TP_all/                       # Official Mooshak I/O test cases (18 suites)
    ├── input1 ... input18
    └── output1 ... output18
```

---

## Getting Started & Testing

### Prerequisites
- **Java Development Kit (JDK)**: Version 17 or higher (tested on OpenJDK 21).

### Compilation & Execution

1. **Compile the source code**:
   ```bash
   mkdir -p out/production/projeto2fase
   javac -d out/production/projeto2fase $(find src -name "*.java" ! -path "src/Main/*" ! -name "Tests*.java")
   ```

2. **Run the interactive CLI**:
   ```bash
   java -cp out/production/projeto2fase Main
   ```

### Running Integration Tests
To verify all 18 official Mooshak test cases:

```bash
# Execute test suite runner
rm -f *.ser
for i in $(seq 1 18); do
    java -cp out/production/projeto2fase Main < tests_TP_all/input$i > /tmp/out$i
    diff -u tests_TP_all/output$i /tmp/out$i && echo "Test $i: PASSED" || echo "Test $i: FAILED"
done
rm -f *.ser /tmp/out*
```

---

## Authors

- **Miguel Fialho Félix** — *Student nº 71658*, NOVA School of Science and Technology
- **Marcelo Aires Moreira** — *Student nº 70341*, NOVA School of Science and Technology

---

## License
This project is open-source and available under the [MIT License](LICENSE).
