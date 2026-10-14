package com.dighal.exp.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.*;

public final class IdGenerator {

	private static final int ID_LENGTH = 7;

	private IdGenerator() {
	}

	public static String generate() {

		UUID randomUuid = UUID.randomUUID();
		String uuidString = randomUuid.toString();

		byte[] inputBytes = uuidString.getBytes(StandardCharsets.UTF_8);

		try {
			MessageDigest digest = MessageDigest.getInstance("SHA-256");
			byte[] hashBytes = digest.digest(inputBytes);
			String hex = HexFormat.of().formatHex(hashBytes);
			return hex.substring(0, ID_LENGTH);
		} catch (NoSuchAlgorithmException e) {
			throw new IllegalStateException("SHA-256 not available", e);
		}
	}

	private static final int MAX_ATTEMPTS = 100;

	public static String generateUnique(Set<String> existingIds) {
		Objects.requireNonNull(existingIds, "existingIds must not be null");
		for (int i = 0; i < MAX_ATTEMPTS; i++) {
			String candidate = generate();
			if (!existingIds.contains(candidate)) {
				return candidate;
			}
		}
		throw new IllegalStateException("Could not generate a unique ID after " + MAX_ATTEMPTS + " attempts");
	}

	public static List<String> findMatches(String prefix, Collection<String> ids){
		Objects.requireNonNull(ids, "ids must not be null");
		Objects.requireNonNull(prefix, "prefix must not be null");
		String normalizedPrefix = prefix.trim().toLowerCase(Locale.ROOT);
		if (normalizedPrefix.isEmpty()) {
			throw new IllegalArgumentException("prefix must not be blank");
		}
		return ids.stream()
				  .filter(id -> id.startsWith(normalizedPrefix))
				  .toList();
	}
}
