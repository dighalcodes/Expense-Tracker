package com.dighal.exp.service;

import com.dighal.exp.model.DefaultCategories;
import com.dighal.exp.model.Expense;
import com.dighal.exp.repository.ExpenseRepository;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;

/**
 * Builds the list of categories a user can choose from: the built-in
 * defaults plus every custom category already used in saved expenses.
 */
public class CategoryService {

    private final ExpenseRepository repository;

    public CategoryService(ExpenseRepository repository) {
        this.repository = Objects.requireNonNull(repository, "repository must not be null");
    }

    /**
     * @return a sorted, unmodifiable set of all available categories
     */
    public Set<String> getAllCategories() {
        Set<String> categories = new TreeSet<>(DefaultCategories.DEFAULTS);

        List<Expense> expenses = repository.findAll();
        if (expenses != null) {
            for (Expense expense : expenses) {
                categories.add(expense.getCategory());
            }
        }

        return Collections.unmodifiableSet(categories);
    }
}