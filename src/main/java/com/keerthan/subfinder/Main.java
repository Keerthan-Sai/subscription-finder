package com.keerthan.subfinder;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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
                BigDecimal total = payments.stream()
                        .map(Transaction::amount)
                        .reduce(BigDecimal.ZERO, BigDecimal::add);
                System.out.println(merchant + ": " + payments.size()
                        + " payments, total Rs " + total);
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