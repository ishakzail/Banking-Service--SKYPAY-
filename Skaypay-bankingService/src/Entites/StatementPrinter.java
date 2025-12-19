package Entites;

import Enums.TransactionType;

import java.util.List;

public class StatementPrinter {
    private static final String HEADER = "DATE       |  AMOUNT  |  BALANCE";

    public void print(List<Transaction> transactions)
    {
        System.out.println(HEADER);
        for (Transaction transaction : transactions)
        {
            printLine(transaction);
        }

    }

    public void printLine(Transaction transaction)
    {
        String amount = formatAmount(transaction);
        System.out.printf("%s |   %s  |  %d%n",
                transaction.getDate(),
                amount,
                transaction.getBalance());
    }

    private String formatAmount(Transaction transaction)
    {
        int amount = transaction.getAmount();
        if (transaction.getType() == TransactionType.INITIAL) {
            return String.format("%d", amount);
        }
        String sign = transaction.getType() == TransactionType.DEPOSIT ? "+" : "-";
        return String.format("%s%d", sign, amount);
    }
}
