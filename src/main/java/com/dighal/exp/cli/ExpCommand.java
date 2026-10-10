package com.dighal.exp.cli;

import picocli.CommandLine.Command;

import java.util.concurrent.Callable;

import picocli.CommandLine.Model.CommandSpec;
import picocli.CommandLine.Spec;

@Command(name = "exp",
		mixinStandardHelpOptions = true,
		version = "1.0.0",
		description = "Track and manage your expenses from the command line")

public class ExpCommand implements Callable<Integer> {
	private @Spec CommandSpec spec;

	@Override
	public Integer call() {
		spec.commandLine().usage(System.out);
		return 0;
	}
}
