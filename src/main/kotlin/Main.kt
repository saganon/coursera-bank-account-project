package org.playground

var accountBalance = (1..1000).random()

val money = (1..1000).random()

var output = 0

var accountType = ""

var isSystemOpen = true

var option = 0

fun withdraw(amount: Int): Int {
    accountBalance -= amount
    println("You successfully withdrew $amount dollars. The current balance is $accountBalance dollars.")
    return amount
}

fun debitWithdraw(amount: Int): Int {
    if (accountBalance == 0) {
        println("Can't withdraw, no money on this account!")
        return accountBalance
    } else if (amount > accountBalance) {
        println("Not enough money on this account! The current balance is $accountBalance dollars.")
        return 0
    } else {
        return withdraw(amount)
    }
}

fun deposit(amount: Int): Int {
    accountBalance += amount
    println("You successfully deposited $amount dollars. The current balance is $accountBalance dollars.")
    return amount
}

fun creditDeposit(amount: Int): Int {
    if (accountBalance == 0) {
        println("This account is completely paid off! Do not deposit money!")
        return accountBalance
    } else if (accountBalance + amount > 0) {
        println(
            "Deposit failed, you tried to pay off an amount greater than the credit balance. The checking balance is $accountBalance dollars",
        )
        return 0
    } else if (amount == -accountBalance) {
        accountBalance = 0
        println("You have paid off this account!")
        return amount
    } else {
        return deposit(amount)
    }
}

fun transfer(mode: String) {
    val transferAmount: Int

    when (mode) {
        "withdraw" -> {
            transferAmount = if (accountType == "debit") {
                debitWithdraw(money)
            } else {
                withdraw(money)
            }
            println("The amount you withdrew is $transferAmount dollars.")
        }
        "deposit" -> {
            transferAmount = if (accountType == "credit") {
                creditDeposit(money)
            } else {
                deposit(money)
            }
            println("The amount you deposited is $transferAmount dollars.")
        }
        else -> return
    }
}

// TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    println("Welcome to your banking system.")
    println("What type of account would you like to create?")
    println("1. Debit account")
    println("2. Credit account")
    println("3. Checking account")

    val userChoice = (1..5).random()

    while (accountType == "") {
        println("Choose an option (1, 2 or 3)")
        println(userChoice)
        accountType =
            when (userChoice) {
                1 -> "debit"
                2 -> "credit"
                3 -> "checking"
                else -> break
            }
    }

    while (isSystemOpen) {
        println("What would you like to do?")
        println("1. Check bank account balance")
        println("2. Withdraw money")
        println("3. Deposit money")
        println("4. Close the app")
        println("Which option do you choose? (1, 2, 3 or 4)")

        option = (1..5).random()
        println("The selected option is $option.")

        when (option) {
            1 -> println("The current balance is $accountBalance dollars.")
            2 -> transfer(mode = "withdraw")
            3 -> transfer(mode = "deposit")
            4 -> {
                isSystemOpen = false
                println("The system is closed")
            }
            else -> break
        }
    }
}
