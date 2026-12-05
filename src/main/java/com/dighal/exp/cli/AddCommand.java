package com.dighal.exp.cli;

import com.dighal.exp.config.RepositoryFactory;

import picocli.CommandLine.Spec;

import com.dighal.exp.model.Expense;
import com.dighal.exp.repository.ExpenseRepository;

import com.dighal.exp.util.IdGenerator;

import picocli.CommandLine.Command;
import picocli.CommandLine.Model.CommandSpec;
import picocli.CommandLine.Option;
import picocli.CommandLine.ParameterException;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.Callable;
import java.math.BigDecimal;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Command(name = "add", description = "adds your expense record")
public class AddCommand implements Callable<Integer> {

    @Spec
    private CommandSpec spec;

    @Option(names = { "-a",
            "--amnt" }, paramLabel = "amount", required = true, description = "adds the amount you spent on a specific category")
    private BigDecimal amount;

    @Option(names = { "-c",
            "--cat" }, paramLabel = "category", required = true, description = "adds the category where your money was spent on")
    private String category;

    @Option(names = { "-d", "--desc" }, paramLabel = "description", description = "details about the expense")
    private String description;

    @Option(names = { "-dt",
            "--date" }, paramLabel = "dd-MM-yyyy", converter = LocalDateConverter.class, description = "Date in dd-MM-yyyy format (default: today).")
    private LocalDate date = LocalDate.now();

    @Override
    public Integer call() {
        ExpenseRepository repository = RepositoryFactory.createDefault();

        Set<String> existingIds = new HashSet<>();
        List<Expense> expenses = repository.findAll();
        if (expenses != null) {
            for (Expense expense : expenses) {
                existingIds.add(expense.getId());
            }
        }
        final LocalDateTime createdAt = LocalDateTime.now();
        String id = IdGenerator.generateUnique(existingIds);
        Expense expense;
        try {
            expense = new Expense(id, amount, category, date, createdAt, description);
            
        } catch (IllegalArgumentException e) {
            throw new ParameterException(spec.commandLine(), e.getMessage());
        }
        repository.save(expense);
        System.out.println("Expense added successfully (ID: " + id + ")");
        return 0;
    }
}
