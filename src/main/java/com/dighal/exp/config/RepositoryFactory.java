package com.dighal.exp.config;

import com.dighal.exp.repository.ExpenseRepository;
import com.dighal.exp.repository.JsonExpenseRepository;

import java.nio.file.Path;

/**
 * Single place where the application's storage is wired up.
 * Commands ask for an {@link ExpenseRepository} here and never learn
 * which implementation, file name, or JSON settings sit behind it.
 */
public final class RepositoryFactory {

    private static final Path DATA_FILE = Path.of("expenses.json");

    private RepositoryFactory() {
        throw new AssertionError("Utility class should not be instantiated");
    }

    /**
     * @return a repository backed by the default JSON data file
     */
    public static ExpenseRepository createDefault() {
        return new JsonExpenseRepository(DATA_FILE, JacksonConfig.createObjectMapper());
    }
}