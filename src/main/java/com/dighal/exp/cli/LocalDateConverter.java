package com.dighal.exp.cli;

import picocli.CommandLine.ITypeConverter;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public class LocalDateConverter implements ITypeConverter<LocalDate> {

    public static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd-MM-uuuu")
            .withResolverStyle(ResolverStyle.STRICT);

    @Override
    public LocalDate convert(String value) throws Exception {
        try {
            return LocalDate.parse(value.trim(), FORMATTER);
        } catch (DateTimeParseException ex) {
            throw new picocli.CommandLine.TypeConversionException(
                    "Invalid date '" + value + "'. Expected format dd-MM-yyyy (for example, 25-06-2026).");
        }
    }
}
