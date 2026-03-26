#  Zone Management System 

## 📌 Overview:

The **Zone Management System** is a simple Java-based console application that allows users to manage zones efficiently. It supports basic CRUD (Create, Read, Update, Delete) operations using an in-memory list.

---

## ✨ Features:

* ➕ Add a new Zone
* 📋 View all Zones
* ✏️ Update existing Zone details
* ❌ Delete a Zone
* 🔍 Search Zone by ID (internally used)

---

## 🏗️ Project Structure:

```
ZoneManagementSystem/
│
├── Zone.java          // Model class
├── ZoneManager.java  // Business logic
└── Main.java         // Entry point (UI)
```

---

## 🧩 Classes Description:

### 🔹 Zone.java

Represents a Zone entity with:

* `id` (int)
* `name` (String)
* `description` (String)

Includes:

* Constructor
* Getters
* Setters
* `toString()` method for display

---

### 🔹 ZoneManager.java:

Handles all zone operations:

* `addZone()` → Adds a new zone
* `viewZones()` → Displays all zones
* `findZoneById()` → Searches zone by ID
* `updateZone()` → Updates zone details
* `deleteZone()` → Removes a zone

Uses `ArrayList<Zone>` for storage.

---

### 🔹 Main.java:

User interface (console-based):

* Displays menu
* Takes user input using `Scanner`
* Calls appropriate methods from `ZoneManager`

---

## ⚙️ How to Run?

### 1️⃣ Compile the program:

```bash
javac Zone.java ZoneManager.java Main.java
```

### 2️⃣ Run the program:

```bash
java Main
```

---

## 📋 Menu Example:

```
=== Zone Management System ===
1. Add Zone
2. View Zones
3. Update Zone
4. Delete Zone
5. Exit
```

---

## 🖥️ Sample Output:

```
Enter Zone ID: 1
Enter Zone Name: North Zone
Enter Description: Covers northern region
Zone added successfully!

Zone ID: 1, Name: North Zone, Description: Covers northern region
```

---

## 🚀 Future Enhancements:

* 💾 File or Database storage (MySQL / SQLite)
* 🔐 User authentication system
* 🌐 GUI using JavaFX or Swing
* 🔎 Advanced search & filtering

---

## 🛠️ Technologies Used:

* Java
* ArrayList (Collections Framework)
* Scanner (User Input)

---

## 🔥Author:

[**Bhavisha Ghatwal**](https://github.com/BhavishaGhatwal-10/Group-Management)

* Object-Oriented
