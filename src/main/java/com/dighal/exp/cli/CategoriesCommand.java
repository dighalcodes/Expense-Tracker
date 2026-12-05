package com.dighal.exp.cli;

import com.dighal.exp.config.JacksonConfig;
import com.dighal.exp.config.RepositoryFactory;
import com.dighal.exp.repository.ExpenseRepository;
import com.dighal.exp.repository.JsonExpenseRepository;
import com.dighal.exp.service.CategoryService;

import picocli.CommandLine.Command;

import java.nio.file.Path;
import java.util.Set;
import java.util.concurrent.Callable;

/**
 * Lists every category available to the user: the built-in defaults plus
 * any custom categories already used in saved expenses.
 */
@Command(name = "categories", description = "List all available expense categories.")
public class CategoriesCommand implements Callable<Integer> {

    @Override
    public Integer call() {
        ExpenseRepository repository = RepositoryFactory.createDefault();
        CategoryService service = new CategoryService(repository);

        Set<String> categories = service.getAllCategories();

        System.out.println("Available Categories: " + String.join(", ", categories));
        return 0;
    }
}