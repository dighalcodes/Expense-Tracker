package com.dighal.exp;

import java.util.List;

import static com.dighal.exp.util.IdGenerator.findMatches;

public class Scratch {
	public static void main(String[] args) {
		List<String> ids = List.of("3f7a91c", "3f2b001", "b02de41");
		try {
			System.out.println(findMatches("b0", ids));
			System.out.println(findMatches("3f", ids));
			System.out.println(findMatches("zz", ids));
			System.out.println(findMatches("3f7A", ids));
//			System.out.println(findMatches(" ", ids));
			System.out.println(findMatches(null, ids));
		} catch (IllegalArgumentException e) {
			System.out.println("Caught: " + e.getMessage());
		}
	}
}

