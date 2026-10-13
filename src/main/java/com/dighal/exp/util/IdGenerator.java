package com.dighal.exp.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.UUID;

public final class IdGenerator {

	private static final int ID_LENGTH = 7;

	private IdGenerator(){}

	public static String generate(){

		UUID randomUuid = UUID.randomUUID();
		String uuidString = randomUuid.toString();

		byte[] inputBytes = uuidString.getBytes(StandardCharsets.UTF_8);

		try{
			MessageDigest digest = MessageDigest.getInstance("SHA-256");
			byte[] hashBytes = digest.digest(inputBytes);
			String hex = HexFormat.of().formatHex(hashBytes);
			return hex.substring(0, ID_LENGTH);
		} catch (NoSuchAlgorithmException e) {
			throw new IllegalStateException("SHA-256 not available",e);
		}
	}
}
