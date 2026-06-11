# Java Collections

## What is Collection Framework?

A framework that provides classes and interfaces to store and manipulate groups of objects.

## Collection Hierarchy

* List
* Set
* Queue
* Map

## List

### ArrayList

Features:

* Ordered
* Allows duplicates
* Fast retrieval

```java
ArrayList<String> names = new ArrayList<>();
names.add("Java");
```

### LinkedList

Features:

* Fast insertion and deletion
* Slower random access

```java
LinkedList<String> names = new LinkedList<>();
```

## Set

### HashSet

Features:

* No duplicate elements
* Unordered

```java
HashSet<String> set = new HashSet<>();
```

## Map

### HashMap

Features:

* Key-value pairs
* One null key allowed
* Fast lookup

```java
HashMap<Integer, String> map = new HashMap<>();

map.put(1, "Vivek");
map.put(2, "Java");
```

## ArrayList vs LinkedList

| Feature | ArrayList | LinkedList |
| ------- | --------- | ---------- |
| Access  | Fast      | Slow       |
| Insert  | Slow      | Fast       |
| Delete  | Slow      | Fast       |

## HashMap vs Hashtable

HashMap:

* Not synchronized
* Faster

Hashtable:

* Synchronized
* Slower

## Interview Questions

1. Difference between List and Set?
2. Difference between ArrayList and LinkedList?
3. How does HashMap work internally?
4. What is hashing?
5. What is load factor?
