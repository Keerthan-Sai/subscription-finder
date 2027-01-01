# Subscription Finder

A Java tool that finds monthly subscriptions in a list of transactions and flags price rises.

## Why
Small recurring payments are easy to forget.

## Features
- Groups payments by merchant
- Detects monthly charges (gaps of 27 to 33 days)
- Shows the total spent on each
- Flags when the latest price is higher than the first

## Sample output
```
UPI-SPOTIFY: monthly, 3 payments, total Rs 627
  Price went up: Rs 199 -> Rs 229
```

## Limitations
Works only with the simple CSV format in `data/sample.csv`. Real bank statements are not supported yet.

## Tech
Java 25, Maven

## How to run
Open the project in IntelliJ IDEA and run `Main`.

All data in this repository is made up.