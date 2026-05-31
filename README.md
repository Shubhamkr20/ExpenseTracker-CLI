# 💰 Expense Tracker CLI Application (Kotlin)

A **Command Line Interface (CLI) based Expense Tracker** built using **Kotlin**.  
This project allows users to manage expenses by adding, deleting, viewing, filtering, and analyzing spending data.

The project is designed to demonstrate **basic to intermediate Kotlin concepts** and is suitable for **technical interviews**.

---

## 📌 Features

### Core Features
- ➕ Add an expense
- 🗑️ Delete an expense by index
- 📋 View all expenses
- 💵 Calculate total expense
- 🏷️ Filter expenses by category
- 📆 Monthly expense summary

### Bonus Features
- ⭐ Show **Top 3 Expense Categories**
- 🔝 Show **Highest Single Expense**
- 📄 Export expense report to a file

---

## 🛠️ Technologies Used

- Kotlin
- JDK 17+
- IntelliJ IDEA
- Git & GitHub
- Command Line Interface (CLI)

---

## 📂 Project Structure
src/main/kotlin
│
├── Expense.kt
├── ExpenseCategory.kt
├── ExpenseMananger.kt
└── Main.kt


---

## 🧱 Class Design

### 1️⃣ ExpenseCategory (Enum Class)

```kotlin
enum class ExpenseCategory {
    FOOD,
    TRANSPORT,
    SHOPPING,
    BILLS,
    ENTERTAINMENT,
    OTHER
}
Explanation
Enum restricts category values to predefined constants
Prevents invalid input
Improves type safety and readability

2️⃣ Expense (Data Class)
data class Expense(
    val amount: Double,
    val category: ExpenseCategory,
    val description: String,
    val date: String
)
Explanation
Represents a single expense record
Uses data class to automatically generate:
toString()
equals()
hashCode()
3️⃣ ExpenseMananger (Business Logic Class)
class ExpenseMananger {
    private val expenses = mutableListOf<Expense>()
}
Responsibilities
Store expenses
Perform calculations
Filter data
Generate summaries
Handle bonus features
4️⃣ Main.kt (Main Function / Entry Point)
fun main() {
    val manager = ExpenseMananger()
    while (true) {
        // menu + user input
    }
}
Explanation
Acts as the starting point of the application
Displays menu options
Accepts user input using readLine()
Calls methods from ExpenseMananger
Uses an infinite loop until user selects Exit
📊 Data Structures Used
Data Structure	Purpose
MutableList<Expense>	Store all expenses
List<Expense>	Store filtered expenses
Map<String, List<Expense>>	Monthly grouping
Map<ExpenseCategory, List<Expense>>	Category grouping
⚙️ Algorithm Complexity (Interview Focus)
➕ Add Expense
Operation: expenses.add(expense)
Time Complexity: O(1)
Reason: Appending to list
🗑️ Delete Expense
Operation: expenses.removeAt(index)
Time Complexity: O(n)
Reason: Elements shift after deletion
📋 View Expenses
Operation: Iteration using forEach
Time Complexity: O(n)
💵 Total Expense
Operation: sumOf { it.amount }
Time Complexity: O(n)
🏷️ Filter by Category
Operation: filter { it.category == category }
Time Complexity: O(n)
📆 Monthly Summary
Operation: groupBy { it.date.substring(0,7) }
Time Complexity: O(n)
⭐ Top 3 Categories (Bonus)
Operation: Group → count → sort → take(3)
Time Complexity: O(n log n)
🔝 Highest Expense (Bonus)
Operation: maxByOrNull { it.amount }
Time Complexity: O(n)
📄 Export to File (Bonus)
Operation: Write all expenses to file
Time Complexity: O(n)
▶️ Sample Menu Output
Expense Tracker
1. Add Expense
2. Delete Expense
3. View Expense
4. Total Expense
5. Filter by Category
6. Monthly Summary
7. Top Categories
8. Highest Expense
9. Export to File
0. Exit
🧠 Concepts Demonstrated
Kotlin classes and data classes
Enum usage
Mutable collections
Lambda expressions
Exception handling
Grouping and filtering
CLI-based interaction
Algorithm complexity analysis
🚀 Future Improvements
Validate date format
Persistent storage (database or file)
Edit expense functionality
Currency selection
Android or Web UI version
👨