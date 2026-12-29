# MessBill_java_AscentLabs
# Mess Bill Splitter

Java console app (`MessBillApp.java`) to track shared mess expenses, compute net balances, and print a settlement breakdown.

## Features
- Stores a `List<Expense>` with payer, amount, and note
- Tracks balances using a `HashMap<String, Double>`
- Greedy who-owes-whom settlement summary

## Compile & Run
```bash
javac MessBillApp.java
java MessBillApp
