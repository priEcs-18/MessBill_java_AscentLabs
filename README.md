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
## Changes & Sample Run
- Case-insensitive member matching (`trim().toLowerCase(Locale.ROOT)`) so `Cool bhidu` and `cool bhidu` map to the same person
- Rejects unknown payers instead of adding them to settlement
- Balances sum to `0.00` with no self-owes

### Sample Output
Rejected unknown payer: Stranger (Rejected test)
Accepted total: 26000.00 | Per head: 6500.00 | Balance sum: 0.00
 - Priyansh paid 20000.00 (Mess groceries)
 - Cool bhidu paid 3000.00 (Monthly bill)
 - apun ka bhai paid 3000.00 (House generic bill)
Cool bhidu owes Priyansh 3500.00
apun ka bhai owes Priyansh 3500.00
srk owes Priyansh 6500.00
