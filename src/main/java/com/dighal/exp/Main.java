package com.dighal.exp;
import picocli.CommandLine;
import com.dighal.exp.cli.ExpCommand;

public class Main {
	public static void main(String[] args) {
		int exitCode = new CommandLine(new ExpCommand()).execute(args);
		System.exit(exitCode);
	}
}

