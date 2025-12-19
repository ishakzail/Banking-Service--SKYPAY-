package Entites;

import Enums.TransactionType;

public class Transaction {

    int amount;
    int balance;
    String date;
    TransactionType type;

    public Transaction(String date, int amount, TransactionType type, int balance)
    {
        this.date = date;
        this.amount = amount;
        this.type = type;
        this.balance = balance;
    }


    public String getDate()
    {
        return date;
    }

    int getAmount()
    {
        return this.amount;
    }

    int getBalance()
    {
        return this.balance;
    }

    void setBalance(int balance)
    {
        this.balance = balance;
    }

    public TransactionType getType()
    {
        return type;
    }

}
