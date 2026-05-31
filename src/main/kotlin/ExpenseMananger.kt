import java.lang.Exception

class ExpenseMananger {
    private val expenses=mutableListOf<Expense>()

    //Add Expense function
    fun addExpense(expense: Expense){
        expenses.add(expense)
    }

    //Delete Expense function
    fun deleteExpense(index: Int){
        try {
            expenses.removeAt(index)
        }catch (e: Exception){
            println("Invalid index.Cannot delete expense")
        }

    }


    //View all expenses function
    fun viewExpenses(){
        if (expenses.isEmpty()){
            println("No expenses found.")
            return
        }
        expenses.forEachIndexed { index, expense -> println("$index->$expense")
        }
    }

    //Total expense function
    fun getTotalExpense(): Double{
        return expenses.sumOf { it.amount }
    }


    //Filter expenses by Category
    fun getExpenseCategory(category: ExpenseCategory): List<Expense>{
        return expenses.filter { it.category==category }
    }

    //Monthly spending category
    fun monthlySummary(){
        val grouped=expenses.groupBy { it.date.substring(0,7) }
        println("Monthly Summary")
        grouped.forEach { (month,list) ->
            val total=list.sumOf { it.amount }
            println("$month->$total")
        }
    }

    //---------------BONUS-------------------
    //---------------TOP 3 CATEGORIES-----------
    fun topCategories(){
        val result=expenses
            .groupBy { it.category }
            .mapValues { it.value.size}
            .toList()
            .sortedByDescending { it.second }
            .take(3)
        println("Top  categories")
        result.forEach { println("${it.first}->${it.second} expenses") }

    }

    //---------------Highest single expense--------------
    fun highestExpense():Expense?{
        return expenses.maxByOrNull { it.amount }

    }

    //-------------Export to file----------
    fun exportToFile(){
        val fileContent=buildString {
            append("Expense Report\n")
            append("==================\n")
            expenses.forEach { append("${it.date} | ${it.amount} | ${it.category} | ${it.description}") }
            append("\nTotal: RS${getTotalExpense()}")
        }
        java.io.File("expense.report.txt").writeText(fileContent)
        println("Expoted to expense.report.txt")
    }




}