package com.dighal.exp.repository;

import com.dighal.exp.model.Expense;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class JsonExpenseRepository implements ExpenseRepository {
    private final Path filePath;
    private final ObjectMapper mapper;

    public JsonExpenseRepository(Path filePath, ObjectMapper mapper) {
        this.filePath = Objects.requireNonNull(filePath, "file must not be null");
        this.mapper = Objects.requireNonNull(mapper, "mapper must not be null");
        ensureFileExists();
    }

    private void ensureFileExists() {
        try {
            Path parent = filePath.getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
            if (Files.notExists(filePath) || Files.size(filePath) == 0) {
                Files.writeString(filePath, "[]");
            }
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to initialize storage file " + filePath, e);
        }
    }

    private List<Expense> readAll() {
        try {
            return mapper.readValue(filePath.toFile(), new TypeReference<List<Expense>>() {
            });
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to read expenses from " + filePath, e);
        }
    }

    private void writeAll(List<Expense> expenses) {
        try {
            mapper.writeValue(filePath.toFile(), expenses);
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to write expenses to " + filePath, e);
        }
    }

    @Override
    public void save(Expense expense) {
        Objects.requireNonNull(expense, "expense must not be null");
        List<Expense> expenses = readAll();

        for (int i = 0; i < expenses.size(); i++) {
            if (expenses.get(i).getId().equals(expense.getId())) {
                expenses.set(i, expense);
                writeAll(expenses);
                return;
            }
        }
        expenses.add(expense);
        writeAll(expenses);
    }

    @Override
    public List<Expense> findAll() {
        return readAll();
    }

    @Override
    public Optional<Expense> findById(String id) {
        Objects.requireNonNull(id, "id must not be null");
        return readAll().stream()
                .filter(expense -> id.equals(expense.getId()))
                .findFirst();
    }

    @Override
    public boolean delete(String id) {
        Objects.requireNonNull(id, "id must not be null");
        List<Expense> expenses = readAll();
        boolean removed = expenses.removeIf(expense -> id.equals(expense.getId()));
        if (removed) {
            writeAll(expenses);
        }
        return removed;
    }
}
