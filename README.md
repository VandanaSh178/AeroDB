# 🚀 AeroDB

**AeroDB** is a low-level, high-performance **Java database storage engine** built from scratch to replicate the internal architecture of industrial-grade databases like **PostgreSQL** and **MySQL** — **without implementing SQL**.

It focuses exclusively on **disk storage, paging, memory management, and indexing**, serving as a foundational layer for building custom databases or query engines.

---

## 📌 Problem Statement

> **How can we efficiently work with terabytes of data using only gigabytes of RAM?**

AeroDB addresses this by implementing:
- Page-based disk storage
- A memory buffer pool to cache hot pages
- Disk-aware indexing for fast lookups

---

## ✨ Key Features

- ✅ Pure Java implementation (no JDBC, no external databases)
- ✅ Fixed-size **4KB page-based storage**
- ✅ Heap files using **slotted-page architecture**
- ✅ Custom binary serialization
- ✅ Disk-backed **B+ Tree index (O(log N))**
- ✅ **LRU-based Buffer Pool** with dirty-page tracking
- ✅ Designed to scale beyond available memory

---

## 🧱 System Architecture
            ┌─────────────┐
            │ Query Layer │   (Not implemented)
            └──────▲──────┘
                   │
    ┌──────────────┴──────────────┐
    │          AeroDB Core         │
    │                              │
    │  ┌──────────┐  ┌─────────┐  │
    │  │ B+ Tree  │  │ HeapFile│  │
    │  └────▲─────┘  └────▲────┘  │
    │       │               │     │
    │  ┌────┴────────────────┴──┐ │
    │  │       Buffer Pool       │ │
    │  └──────────▲─────────────┘ │
    │             │               │
    │        ┌────┴─────┐          │
    │        │ Disk I/O │          │
    │        └──────────┘          │
    └──────────────────────────────┘

    
---

## 🗄️ Disk Storage Model

### Page-Based Storage
- All data is stored in **fixed-size 4KB pages**
- Disk offset calculation:


### Heap Files (Slotted Pages)
- Records stored without global ordering
- Each page contains:
- Page header
- Slot directory
- Record data region
- Supports variable-length records with efficient space reuse

---

## 🌳 Indexing — B+ Tree

To avoid full table scans, AeroDB includes a **disk-optimized B+ Tree index**:

- Self-balancing structure
- **O(log N)** search, insert, and delete
- Each node fits exactly **one 4KB page**
- Internal nodes store navigation keys
- Leaf nodes store `(PageId, SlotId)` pointers
- Optimized to minimize disk seeks

---

## 🧠 Memory Management — Buffer Pool

AeroDB uses a custom **Buffer Pool Manager** to reduce disk I/O:

- **LRU eviction policy**
- Pin / Unpin semantics
- Dirty-page tracking
- Flush-on-eviction for durability

This enables AeroDB to manage datasets far larger than available RAM.

---

## 🛠️ Tech Stack

| Component | Technology |
|---------|-----------|
| Language | Java |
| Build Tool | Gradle |
| Disk I/O | `FileChannel`, `ByteBuffer` |
| Storage | Heap Files (Slotted Pages) |
| Indexing | Custom B+ Tree |
| Dependencies | None (Zero external DB libraries) |

---

## 🎯 Project Scope

AeroDB intentionally **does not implement SQL**.

Its goal is to:
- Expose database internals
- Provide a low-level storage foundation
- Enable future layers such as:
- SQL engines
- Query planners
- Key–value stores

---

## 🧪 Project Status

- Core storage engine implemented
- Heap files and slotted pages functional
- B+ Tree indexing operational
- Buffer pool active and extensible

---

## 📄 Resume-Ready Summary

> **Built AeroDB, a Java-based database storage engine implementing heap files, slotted pages, B+ Tree indexing, and an LRU buffer pool to efficiently manage disk-resident data beyond available RAM.**

---

## 📚 Learning Value

AeroDB is ideal for:
- DBMS coursework
- Systems programming practice
- Understanding real-world database internals

---

⭐ If you’re interested in database internals, feel free to explore or fork the project.


