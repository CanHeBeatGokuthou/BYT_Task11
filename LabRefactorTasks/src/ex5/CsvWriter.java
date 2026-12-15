package ex5;

import java.io.IOException;
import java.io.PrintStream;
import java.io.UncheckedIOException;

public class CsvWriter {

	private final Appendable out;

	public CsvWriter() {
		this(System.out);
	}

	public CsvWriter(Appendable out) {
		if (out == null) {
			throw new IllegalArgumentException("Output target cannot be null");
		}
		this.out = out;
	}

	public void write(String[][] lines) {
		if (lines == null) {
			throw new IllegalArgumentException("Lines cannot be null");
		}
		for (String[] line : lines) {
			writeLine(line);
		}
	}

	private void writeLine(String[] fields) {
		try {
			out.append(formatLine(fields));
			out.append(System.lineSeparator());
		} catch (IOException e) {
			throw new UncheckedIOException("Failed to write CSV line", e);
		}
	}

	String formatLine(String[] fields) {
		if (fields == null || fields.length == 0) {
			return "";
		}
		StringBuilder line = new StringBuilder();
		line.append(formatField(fields[0]));
		for (int i = 1; i < fields.length; i++) {
			line.append(',').append(formatField(fields[i]));
		}
		return line.toString();
	}

	private String formatField(String field) {
		if (field == null) {
			return "";
		}
		if (needsQuoting(field)) {
			return quoteField(field);
		}
		return field;
	}

	private boolean needsQuoting(String field) {
		return field.indexOf(',') != -1 || field.indexOf('"') != -1;
	}

	private String quoteField(String field) {
		StringBuilder quoted = new StringBuilder(field.length() + 2);
		quoted.append('"');
		for (int i = 0; i < field.length(); i++) {
			char c = field.charAt(i);
			if (c == '"') {
				quoted.append("\"\"");
			} else {
				quoted.append(c);
			}
		}
		quoted.append('"');
		return quoted.toString();
	}
}