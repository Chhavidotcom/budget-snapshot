package com.nextwork.budgetsnapshot;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class FinanceController {

    private final List<Transaction> transactions = new ArrayList<>();
    private long nextId = 1;

    @GetMapping("/transactions")
    public List<Transaction> getTransactions() {
        return transactions;
    }

    @PostMapping("/transactions")
    public Transaction addTransaction(@RequestBody NewTransaction request) {
        BigDecimal amount = new BigDecimal(request.getAmount())
                .setScale(2, RoundingMode.HALF_EVEN);

        Transaction transaction = new Transaction(
                nextId++,
                request.getDescription(),
                request.getCategory(),
                request.getType(),
                amount
        );

        transactions.add(transaction);
        return transaction;
    }

    @GetMapping("/summary")
    public Summary getSummary() {
        BigDecimal income = totalFor(TransactionType.INCOME);
        BigDecimal expenses = totalFor(TransactionType.EXPENSE);
        return new Summary(income, expenses, income.subtract(expenses));
    }

    private BigDecimal totalFor(TransactionType type) {
        return transactions.stream()
                .filter(transaction -> transaction.getType() == type)
                .map(Transaction::amountValue)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .setScale(2, RoundingMode.HALF_EVEN);
    }

    public enum TransactionType {
        INCOME,
        EXPENSE
    }

    public static class NewTransaction {
        private String description;
        private String category;
        private TransactionType type;
        private String amount;

        public NewTransaction() {
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public String getCategory() {
            return category;
        }

        public void setCategory(String category) {
            this.category = category;
        }

        public TransactionType getType() {
            return type;
        }

        public void setType(TransactionType type) {
            this.type = type;
        }

        public String getAmount() {
            return amount;
        }

        public void setAmount(String amount) {
            this.amount = amount;
        }
    }

    public static class Transaction {
        private final long id;
        private final String description;
        private final String category;
        private final TransactionType type;
        private final BigDecimal amount;

        public Transaction(long id, String description, String category,
                           TransactionType type, BigDecimal amount) {
            this.id = id;
            this.description = description;
            this.category = category;
            this.type = type;
            this.amount = amount;
        }

        public long getId() {
            return id;
        }

        public String getDescription() {
            return description;
        }

        public String getCategory() {
            return category;
        }

        public TransactionType getType() {
            return type;
        }

        public String getAmount() {
            return amount.toPlainString();
        }

        BigDecimal amountValue() {
            return amount;
        }
    }

    public static class Summary {
        private final String income;
        private final String expenses;
        private final String balance;

        public Summary(BigDecimal income, BigDecimal expenses, BigDecimal balance) {
            this.income = income.toPlainString();
            this.expenses = expenses.toPlainString();
            this.balance = balance.toPlainString();
        }

        public String getIncome() {
            return income;
        }

        public String getExpenses() {
            return expenses;
        }

        public String getBalance() {
            return balance;
        }
    }
}