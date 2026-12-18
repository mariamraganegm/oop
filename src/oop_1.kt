class BankAccount(val accountId: String, var balance: Double=0.0){

    constructor() : this("", 0.0)

    init {
        println("Account $accountId created with balance: ${balance.toInt()}")
    }

    fun deposit(amount: Double) {
        balance += amount
        println("Deposited ${amount.toInt()} -> New balance: ${balance.toInt()}")
    }

    fun withDraw(amount: Double){
        if (amount <=balance){
            balance-=amount
            println("WithDraw ${amount.toInt()} -> New balance:${balance.toInt()}")
        }else{
            println("Error: Insufficient balance to withdraw ${amount.toInt()}")
        }
    }
}
fun main() {
    val myAccount = BankAccount("ACC-101", 1000.0)
    myAccount.deposit(500.0)
    myAccount.withDraw(400.0)
    myAccount.withDraw(2000.0)
}