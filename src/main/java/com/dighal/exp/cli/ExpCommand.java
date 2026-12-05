package com.dighal.exp.cli;

import picocli.CommandLine.Command;
import java.util.concurrent.Callable;
import picocli.CommandLine.Model.CommandSpec;
import picocli.CommandLine.Spec;

/**
 * Root command of the "exp" CLI expense tracker.
 * <p>
 * Acts as the entry point for all subcommands (add, list, log, ...).
 * When run without a subcommand, it prints the help/usage text.
 * Standard -h/--help and -V/--version options are provided by Picocli.
 */
@Command(name = "exp", mixinStandardHelpOptions = true, version = "1.0.0", description = "Track and manage your expenses from the command line", subcommands = {
		AddCommand.class, CategoriesCommand.class } )

public class ExpCommand implements Callable<Integer> {
	/**
	 * Injected by Picocli; gives this command access to its own CommandLine/usage
	 * info.
	 */
	private @Spec CommandSpec spec;

	/**
	 * Runs when "exp" is invoked with no subcommand.
	 *
	 * @return exit code 0 (success) after printing usage help
	 */
	@Override
	public Integer call() {
		spec.commandLine().usage(System.out);
		return 0;
	}
}
