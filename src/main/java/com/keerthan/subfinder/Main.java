package com.keerthan.subfinder;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) throws IOException {
        Files.readAllLines(Path.of("data/sample.csv")).stream()
                .skip(1)                          // skip the header row
                .filter(line -> !line.isBlank())  // ignore empty lines
                .map(Main::parse)                 // text -> Transaction
                .forEach(System.out::println);    // print each one
    }

    static Transaction parse(String line) {
        String[] parts = line.split(",");
        return new Transaction(
                LocalDate.parse(parts[0]),
                parts[1],
                new BigDecimal(parts[2]));
    }
}