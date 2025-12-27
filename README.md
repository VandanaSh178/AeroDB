🚀 AeroDB — Java Database Storage Engine

AeroDB is a high-performance, bare-metal database storage engine built from scratch in pure Java, designed to mirror the internal architecture of industrial-grade databases like PostgreSQL and MySQL — without implementing SQL.

AeroDB focuses entirely on disk I/O, paging, memory management, and indexing, providing a strong low-level foundation for building higher-level database systems.

📘 Introduction

AeroDB is a low-level storage engine written in pure Java with zero external database dependencies.

It answers the fundamental question behind database internals:

How do we efficiently access terabytes of data using only gigabytes of RAM?

AeroDB provides a minimal yet industrial-grade storage foundation for:

Record storage

Page-based disk files

B+ Tree indexing

Buffer pool memory management

Custom binary serialization

Efficient disk interaction using Java NIO

This project is ideal for:

Learning database internals

Systems research

Academic DBMS labs

Building custom databases, key–value stores, or query engines

✨ Features

Pure Java implementation

No JDBC

No external databases (SQLite, H2, etc.)

Paged on-disk file architecture

Fixed 4KB block size

Custom binary serialization

Integers

Fixed-size & variable-length strings

Record pointers and offsets

Heap File with Slotted Page design

Supports variable-length records

Efficient space reuse inside pages

Disk-aware B+ Tree index

O(log N) record lookups

Page-aligned tree nodes

Buffer Pool Manager

LRU eviction policy

Dirty-page tracking

Flush-on-eviction for durability

Designed to scale beyond available RAM

🧠 Architecture Overview
1️⃣ Disk I/O & Paging

AeroDB organizes all data into fixed-size 4KB pages, aligned with common operating system page sizes.

Core Concepts:

FileChannel + ByteBuffer

Efficient, low-level disk access

Minimizes unnecessary data copies

Page Abstraction

Uniform interface for all disk reads and writes

Custom Binary Encoding

Integers

Strings

Page IDs and slot offsets

2️⃣ Heap Files (Slotted Pages)

AeroDB uses a heap-organized file structure with slotted pages:

Records stored without global ordering

Each page contains:

Header metadata

Slot directory

Record data region

Supports variable-length records

Efficient space utilization and deletion handling

This design ensures:

Predictable disk access patterns

Minimal fragmentation

Fast record insertion and lookup

3️⃣ Indexing — B+ Tree

To avoid expensive full-file scans, AeroDB includes a disk-optimized B+ Tree index:

Self-balancing tree with O(log N) search, insert, and delete

Each node fits exactly one 4KB page

Internal nodes store navigation keys

Leaf nodes store record pointers (PageID + SlotID)

Minimizes random disk seeks

This enables indexing at database scale, not just in memory.

4️⃣ Memory Management — Buffer Pool

Disk access is the slowest part of any database system.
AeroDB includes a custom Buffer Pool Manager to cache pages in RAM.

Key Features:

LRU eviction policy

Implemented using a HashMap + Doubly Linked List

Pin / Unpin semantics

Prevents eviction of pages currently in use

Dirty page tracking

Modified pages written back safely

Flush-on-eviction

Ensures durability

This allows AeroDB to scale well beyond the limits of physical memory.

🛠️ Tech Stack
Component	Technology
Language	Java
Build Tool	Gradle
Disk I/O	java.nio.channels.FileChannel
Memory	java.nio.ByteBuffer
Indexing	Custom B+ Tree
Dependencies	Zero external DB libraries
