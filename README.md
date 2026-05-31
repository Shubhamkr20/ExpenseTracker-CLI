# Expense Tracker CLI Application (Kotlin)

## 📌 Project Overview
This is a **Command Line Interface (CLI) Expense Tracker** application built using **Kotlin**.  
It allows users to manage daily expenses by adding, deleting, viewing, and analyzing expenses via the terminal.

---

## 🧱 Project Structure & Design Decisions

### 1️⃣ ExpenseCategory (Enum)

**Why Enum is Used**
- Restricts expense categories to predefined values
- Prevents invalid user input
- Improves type safety and readability

```kotlin
enum class ExpenseCategory {
    FOOD,
    TRANSPORT,
    SHOPPING,
    BILLS,
    ENTERTAINMENT,
    OTHER
}
```

---

### 2️⃣ Expense (Data Class)

**Why Data Class is Used**
- Designed for holding data
- Automatically provides `toString()`, `equals()`, and `hashCode()`
- Makes debugging and printing easier

```kotlin
data class Expense(
    val amount: Double,
    val category: ExpenseCategory,
    val description: String,
    val date: String
)
```

---

### 3️⃣ ExpenseManager (Business Logic Layer)

**Why ExpenseManager Exists**
- Separates business logic from user interface
- Manages expense storage and operations
- Follows single-responsibility principle

```kotlin
class ExpenseManager {
    private val expenses = mutableListOf<Expense>()
}
```

---

### 4️⃣ Main Function (CLI Layer)

**Purpose**
- Handles user interaction
- Reads inputs from terminal
- Calls methods from `ExpenseManager`
- Keeps UI logic separate from business logic

---

## 🔧 Core Functionalities

### ➕ Add Expense
Adds a new expense to the list.

**Time Complexity:** O(1)

---

### ❌ Delete Expense
Deletes an expense using index with error handling.

**Time Complexity:** O(n)

---

### 📄 View Expenses
Displays all expenses with index numbers.

**Time Complexity:** O(n)

---

### 💰 Total Expense
Calculates total spending using Kotlin `sumOf`.

**Time Complexity:** O(n)

---

### 🔍 Filter by Category
Filters expenses using `filter` and lambda expressions.

**Time Complexity:** O(n)

---

### 📊 Monthly Summary
Groups expenses by month (`YYYY-MM`) using `groupBy`.

**Time Complexity:** O(n)

---

## 🛠 Data Structures Used
- `MutableList<Expense>` – stores expenses dynamically
- `Enum` – restricts category values
- Kotlin collection operations (`filter`, `groupBy`, `sumOf`)

---

## 🧠 Algorithm Complexity Summary

| Operation | Time Complexity |
|----------|----------------|
| Add Expense | O(1) |
| Delete Expense | O(n) |
| View Expenses | O(n) |
| Total Expense | O(n) |
| Filter by Category | O(n) |
| Monthly Summary | O(n) |

---

## 🧠 Interview Summary
> “I designed this project using enums, data classes, collections, and functional programming to build a clean and maintainable Kotlin CLI application.”

---

## 👨‍💻 Author
**Shubham Kumar**