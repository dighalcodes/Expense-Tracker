package com.dighal.exp.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Locale;
import java.util.Objects;

public final class Expense {
	private final String id;
	private final BigDecimal amount;
	private final String category;
	private final LocalDate date;
	private final LocalDateTime createdAt;
	private final String description;

	public Expense(String id, BigDecimal amount, String category, LocalDate date, LocalDateTime createdAt, String description) {
		this.id = requireNonBlank(id, "ID");
		this.amount = requirePositive(amount, "Amount");
		this.category = requireNonBlank(category, "Category").toLowerCase(Locale.ROOT);
		this.date = requireNonNull(date, "Date");
		this.createdAt = requireNonNull(createdAt, "The date you created");
		this.description = (description == null || description.isBlank()) ? null : description.trim();;

	}

	public String getId() {
		return id;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public LocalDate getDate() {
		return date;
	}

	public String getCategory() {
		return category;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public String getDescription() {
		return description;
	}

	private static String requireNonBlank(String value, String fieldName) {

		if (value == null || value.isBlank()) {
			throw new IllegalArgumentException(fieldName + " must not be null or blank");
		}
		return value.trim();
	}

	private static <T> T requireNonNull(T value, String fieldName) {
		if (value == null) {
			throw new IllegalArgumentException(fieldName + " must not be null");
		}
		return value;
	}

	private static BigDecimal requirePositive(BigDecimal value, String fieldName) {
		requireNonNull(value, fieldName);
		if (value.signum() <= 0) {
			throw new IllegalArgumentException(fieldName + " must be greater than zero!");
		}
		return value;
	}
}