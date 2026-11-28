package com.dighal.exp.repository;

import com.dighal.exp.model.Expense;

import java.util.List;
import java.util.Optional;

/**
 * Storage contract for {@link Expense} records.
 * <p>
 * Implementations must not throw checked exceptions. Storage failures
 * (for example, file I/O errors) are wrapped in an unchecked exception such
 * as {@link java.io.UncheckedIOException}, so callers never depend on how
 * the data is stored.
 */
public interface ExpenseRepository {

    /**
     * Saves the expense using insert-or-replace semantics: if an expense with
     * the same id already exists it is replaced, otherwise the expense is added.
     *
     * @param expense the expense to save, must not be {@code null}
     */
    void save(Expense expense);

    /**
     * Returns all stored expenses.
     *
     * @return the list of expenses, empty if none exist, never {@code null}
     */
    List<Expense> findAll();

    /**
     * Finds an expense by its exact id.
     *
     * @param id the full expense id, must not be {@code null}
     * @return the matching expense, or an empty {@code Optional} if none exists
     */
    Optional<Expense> findById(String id);

    /**
     * Deletes the expense with the given id.
     *  
     * @param id the full expense id, must not be {@code null}
     * @return {@code true} if an expense was removed, {@code false} if no expense had that id
     */
    boolean delete(String id);
}