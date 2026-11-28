package com.dighal.exp;

import com.dighal.exp.config.JacksonConfig;
import com.dighal.exp.model.Expense;
import com.dighal.exp.repository.ExpenseRepository;
import com.dighal.exp.repository.JsonExpenseRepository;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalDateTime;

/** Throwaway manual test for Day 04. Delete after use. */
public class Scratch {

	private static final Path FILE = Path.of("scratch-data", "expenses.json");

	public static void main(String[] args) throws IOException {
		ObjectMapper mapper = JacksonConfig.createObjectMapper();

		// Start clean so the "file is auto-created" path is really tested
		Files.deleteIfExists(FILE);

		// 1. Auto-creation
		ExpenseRepository repo = new JsonExpenseRepository(FILE, mapper);
		check("file auto-created", Files.exists(FILE));
		check("fresh file is empty list", repo.findAll().isEmpty());

		// 2. Save + find + date format on disk
		Expense a = expense("aaaaaaa", "20.50", "food", "Lunch");
		repo.save(a);
		check("one expense after save", repo.findAll().size() == 1);
		check("findById finds it", repo.findById("aaaaaaa").isPresent());
		check("findById misses unknown id", repo.findById("zzzzzzz").isEmpty());
		check("date stored as dd-MM-yyyy", Files.readString(FILE).contains("09-10-2026"));

		// 3. Replace, not duplicate
		repo.save(expense("aaaaaaa", "99.99", "food", "Changed"));
		check("still one expense after re-save", repo.findAll().size() == 1);
		check("amount was replaced",
				repo.findById("aaaaaaa").orElseThrow().getAmount()
						.compareTo(new BigDecimal("99.99")) == 0);

		// 4. Second record, null description allowed
		repo.save(expense("bbbbbbb", "15.00", "travel", null));
		check("two expenses", repo.findAll().size() == 2);

		// 5. Delete
		check("delete existing returns true", repo.delete("aaaaaaa"));
		check("delete again returns false", !repo.delete("aaaaaaa"));
		check("one expense left", repo.findAll().size() == 1);

		// 6. Zero-byte file is repaired on construction
		Files.writeString(FILE, "");
		new JsonExpenseRepository(FILE, mapper);
		check("empty file repaired to []", Files.readString(FILE).trim().equals("[]"));

		// 7. Corrupt file fails loudly
		Files.writeString(FILE, "{{ not json");
		ExpenseRepository broken = new JsonExpenseRepository(FILE, mapper);
		try {
			broken.findAll();
			check("corrupt file throws", false);
		} catch (UncheckedIOException e) {
			check("corrupt file throws UncheckedIOException", true);
		}
	}

	/**
	 * The only place that depends on Expense's constructor. Adapt this to your Day
	 * 02 class.
	 */
	private static Expense expense(String id, String amount, String category, String description) {
		return new Expense(id, new BigDecimal(amount), category,
				LocalDate.of(2026, 10, 9), LocalDateTime.now(), description);
	}

	private static void check(String name, boolean ok) {
		System.out.println((ok ? "PASS  " : "FAIL  ") + name);
	}
}