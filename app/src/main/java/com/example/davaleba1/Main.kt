package com.example.davaleba1

fun main() {
    println("\n═══════════════════════════════════════════════")
    println("    sabanko sistemis testireba")
    println("═══════════════════════════════════════════════\n")

    // ობიექტების შექმნა
    val acc1 = SavingsAccount("S101", "giorgi g.")
    val acc2 = VIPAccount("V202", "mariami a.")

    // ტესტირება - Savings Account
    println("📌 shenmnaxveli angarishis testireba (S101):\n")
    acc1.deposit(1000.0)
    println()
    acc1.withdraw(300.0)
    println()
    acc1.withdraw(600.0)
    println()
    acc1.printInfo()

    println("\n")

    // ტესტირება - VIP Account
    println("📌 VIP angarishis testireba (V202):\n")
    acc2.deposit(1000.0)
    println()
    acc2.withdraw(50.0)
    println()
    acc2.printInfo()

    println("\n")

    // პოლიმორფიზმის დემონსტრირება
    println("═══════════════════════════════════════════════")
    println("  polimorfizmi ")
    println("═══════════════════════════════════════════════\n")

    val accounts: List<Account> = listOf(acc1, acc2)

    println("50 laris damateba:\n")
    for (account in accounts) {
        account.deposit(50.0)
        println()
    }

    println("\n saboloo info kvela angarishis:\n")
    for (account in accounts) {
        account.printInfo()
        println()
    }
}



open class Account(
    val accountNumber: String,
    var ownerName: String
) {
    private var balance: Double = 0.0

    fun getBalance(): Double {
        return balance
    }

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            println("✓ angarishze $accountNumber charicxulia: $amount lari. axali balansi: $balance lari")
        } else {
            println("✗ shecdoma: tanxa unda ikos dadebiti")
        }
    }

    open fun withdraw(amount: Double) {
        if (amount > 0 && balance >= amount) {
            balance -= amount
            println("✓ angarishidan $accountNumber gamotanilia: $amount lari. danrchenil balansi: $balance lari")
        } else {
            if (amount <= 0) {
                println("✗ shecdoma: tanxa unda ikos dadebiti")
            } else {
                println("✗ operacia ver shesrulda: arasakmarisi balansi: $balance lari")
            }
        }
    }

    fun printInfo() {
        println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━")
        println("angarishis nomeri: $accountNumber")
        println("mflobeli: $ownerName")
        println("balansi: $balance lari")
        println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━")
    }
}

class SavingsAccount(
    accountNumber: String,
    ownerName: String
) : Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        if (amount > 500) {
            println("✗ shecdoma: shemnaxveli angarishidan ert tranzaqciashi max 500 laris gamotanaa shesadzlebeli")
            println("  tqven cdilobt gamoitanot: $amount lari")
        } else {
            super.withdraw(amount)
        }
    }
}


class VIPAccount(
    accountNumber: String,
    ownerName: String,
    private val transactionFee: Double = 2.0
) : Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        val totalAmount = amount + transactionFee

        if (amount > 0 && getBalance() >= totalAmount) {
            super.withdraw(totalAmount)
            println("  (gamotanis sakomisio: $transactionFee lari)")
        } else {
            if (amount <= 0) {
                println("✗ shecdoma: tanxa unda ikos dadebiti")
            } else {
                println("✗ operacia ver shesrulda: arasakmarisi balansi")
                println("  sachiro tanxa : $totalAmount lari")
                println("  mimdinare balansi: ${getBalance()} lari")
            }
        }
    }
}


