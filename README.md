# Hash Table Analysis Project

## COMP47500 – Advanced Data Structures in Java

### Assignment 4 – Hash Tables

---

## Project Overview

This project implements a **custom Hash Table data structure in Java** to efficiently store and retrieve product information using unique identifiers. The system demonstrates how hashing can be used in real-world applications such as **product indexing systems, e-commerce platforms, and inventory management systems**.

The implementation supports the fundamental hash table operations including **insertion, searching, deletion, and collision handling**. In addition, the project includes **experimental evaluation and performance testing** to analyse how the hash table behaves with increasing dataset sizes.

The system uses **separate chaining** to resolve collisions, ensuring that multiple elements mapping to the same index can be stored without data loss.

---

## Objectives

The main objectives of this project are:

* Implement a **custom hash table data structure**
* Support core operations such as **insert, search, and delete**
* Handle collisions using **separate chaining**
* Perform **experimental evaluation using different dataset sizes**
* Analyse **collision behaviour and performance**
* Demonstrate understanding of **object-oriented design principles**

---

## Technologies Used

* **Java**
* **Eclipse IDE**
* **GitHub**
* **UML Diagrams (Class Diagram and Activity Diagram)**

---

## Project Structure

```
HashTableAnalysisProject
│
├── Product.java
├── HashNode.java
├── HashTable.java
│
├── Main.java
├── HashTableTestCases.java
│
├── ExperimentRunner.java
├── CollisionExperiment.java
├── LargeDatasetExperiment.java
│
└── HashTableStructureDemo.java
```

---

## Class Descriptions

### Product.java

Represents the product data stored in the hash table.
Each product contains an **ID, name, and price**.

### HashNode.java

Represents a node within the hash table bucket.
Each node stores:

* key (product ID)
* value (Product object)
* reference to the next node

This structure allows implementation of **separate chaining** for collision handling.

### HashTable.java

Implements the core hash table functionality.
Key operations include:

* insert()
* search()
* delete()
* hashFunction()
* printTableStructure()
* getCollisions()

### Main.java

Demonstrates the basic functionality of the hash table including insertion, searching, and deletion.

### HashTableTestCases.java

Contains test cases that validate the correctness of the implementation.

### ExperimentRunner.java

Runs performance experiments to evaluate the efficiency of the hash table with different dataset sizes.

### CollisionExperiment.java

Analyses the number of collisions that occur when inserting large numbers of elements into the hash table.

### LargeDatasetExperiment.java

Tests the scalability of the hash table using very large datasets.

### HashTableStructureDemo.java

Displays the internal bucket structure of the hash table to visualise how elements are stored and how collisions are resolved.

---

## Hash Table Design

The system uses a **hash function** to map keys to indices in the table.

```
index = key % tableSize
```

Collisions are handled using **Separate Chaining**, where each index stores a linked list of nodes.

---

## Experimental Evaluation

The system performs experiments with different dataset sizes such as:

* 1,000 elements
* 10,000 elements
* 50,000 elements
* 100,000 elements
* 500,000 elements

Performance metrics measured include:

* insertion time
* collision count
* scalability behaviour

These experiments help analyse how hashing performs under increasing data volumes.

---

## UML Design

The system design includes:

* **UML Class Diagram**
* **UML Activity Diagram**

The class diagram illustrates relationships between system components including `Product`, `HashNode`, and `HashTable`.

The activity diagram represents the execution flow of the program including product insertion, searching, deletion, and experimental evaluation.

---

## How to Run the Project

1. Open the project in **Eclipse IDE**
2. Navigate to the `src/hashproject` folder
3. Run the following classes:

* `Main.java` → basic demonstration
* `HashTableTestCases.java` → run test cases
* `ExperimentRunner.java` → run performance experiments
* `CollisionExperiment.java` → analyse collisions
* `LargeDatasetExperiment.java` → test large dataset performance
* `HashTableStructureDemo.java` → display hash table structure

---

## Learning Outcomes

Through this project, the following concepts were explored:

* Hash table implementation
* Collision resolution techniques
* Performance analysis of data structures
* Object-oriented system design
* Experimental evaluation of algorithms

---

