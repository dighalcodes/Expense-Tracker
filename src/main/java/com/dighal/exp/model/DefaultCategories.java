package com.dighal.exp.model;

import java.util.Set;

public final class DefaultCategories {
    public static final Set<String> DEFAULTS = Set.of(
            "food",
            "travel",
            "bills",
            "shopping"
    );

    private DefaultCategories() {
        throw new AssertionError("Utility class should not be instantiated");
    }

    
}