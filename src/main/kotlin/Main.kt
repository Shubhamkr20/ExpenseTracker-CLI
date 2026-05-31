fun main(){
    val manager=ExpenseMananger()
    while (true){
        println("Expense Tracker")
        println("1.Add Expense")
        println("2.Delete Expense")
        println("3.View Expense")
        println("4.Total Expense")
        println("5.Filter by Category")
        println("6.Monthly Summary")
        println("7.Top Categories(Bonus)")
        println("8.Highest Expense(Bonus)")
        println("9.Export to File(Bonus)")
        println("0.Exit")
        println("Enter choice")
        when(readLine()?.toIntOrNull()){
            //-----------ADD-----------
            1->{
                print("Enter Amount: ")
                val amount=readLine()?.toDoubleOrNull()?:0.0
                print("Enter category (FOOD,TRANSPORT,SHOPPING,BILLS,ENTERTAINMENT,OTHER: ")
                val categoryInput=readLine()?.uppercase()
                val category=try {
                    ExpenseCategory.valueOf(categoryInput?:"OTHER")
                }catch (e: Exception){
                    ExpenseCategory.OTHER
                }
                println("Enter Description")
                val desc=readLine()?:""

                print("Enter date in format YYYY-MM-DD")
                val date=readLine()?: ""

                manager.addExpense(Expense(amount,category,desc,date))
                println("Expenses added ")

            }
            //------------DELETE------------------
            2->{
                print("Enter index to delete")
                val index=readLine()?.toIntOrNull()?:-1
                manager.deleteExpense(index)
            }
            //----------------View Expenses---------
            3->{
                manager.viewExpenses()
            }
            //------------------Total Expense-------------
            4->{
                println("Total Expense:Rs ${manager.getTotalExpense()}")
            }
            //---------------Filter expense by category-------------
            5->{
                print("Enter category")
                val cat=readLine()?.uppercase()
                val category=try {
                    ExpenseCategory.valueOf(cat?:"OTHER")
                }catch (e: Exception){
                    ExpenseCategory.OTHER

                }
                val filtered=manager.getExpenseCategory(category)
                println("Filtered Expenses")
                filtered.forEach { println(it) }



            }
            //------------Monthly Summary------------
            6->{
                manager.monthlySummary()

            }
            //-----------------Top Categories---------------
            7->{
                manager.topCategories()
            }
            8->{
                val exp=manager.highestExpense()
                println("Highest expense $exp")
            }
            9->{
                manager.exportToFile()
            }



            //---------Exit---------
            0->{
                println("Existing")
                return
            }
            else -> println("Invalid choice")
        }

    }
}