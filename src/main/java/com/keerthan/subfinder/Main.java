package com.keerthan.subfinder;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.time.temporal.ChronoUnit;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) throws IOException {
        Map<String, List<Transaction>> groups =
                Files.readAllLines(Path.of("data/sample.csv")).stream()
                        .skip(1)
                        .filter(line -> !line.isBlank())
                        .map(Main::parse)
                        .collect(Collectors.groupingBy(Transaction::description));

        groups.forEach((merchant, payments) -> {
            if (payments.size() > 1) {
                payments.sort(Comparator.comparing(Transaction::date));

                boolean monthly = true;
                for (int i = 1; i < payments.size(); i++) {
                    long gap = ChronoUnit.DAYS.between(
                            payments.get(i - 1).date(),
                            payments.get(i).date());
                    if (gap < 27 || gap > 33) {
                        monthly = false;
                    }
                }

                if (monthly) {
                    BigDecimal total = payments.stream()
                            .map(Transaction::amount)
                            .reduce(BigDecimal.ZERO, BigDecimal::add);
                    System.out.println(merchant + ": monthly, " + payments.size()
                            + " payments, total Rs " + total);
                    BigDecimal first = payments.get(0).amount();
                    BigDecimal latest = payments.get(payments.size() - 1).amount();
                    if (latest.compareTo(first) > 0) {
                        System.out.println("  Price went up: Rs " + first + " -> Rs " + latest);
                    }
                }
            }
        });
    }

    static Transaction parse(String line) {
        String[] parts = line.split(",");
        return new Transaction(
                LocalDate.parse(parts[0]),
                parts[1],
                new BigDecimal(parts[2]));
    }
}