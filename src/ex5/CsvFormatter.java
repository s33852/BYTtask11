package ex5;

public class CsvFormatter {
    private static final String SEPARATOR = ",";
    private static final String QUOTE = "\"";
    private static final String ESCAPED_QUOTE = "\"\"";

    public String formatLine(String[] fields) {
        StringBuilder line = new StringBuilder();
        for (int i = 0; i < fields.length; i++) {
            if (i > 0) {
                line.append(SEPARATOR);
            }
            line.append(formatField(fields[i]));
        }
        return line.toString();
    }

    private String formatField(String field) {
        return needsQuoting(field) ? quote(field) : field;
    }

    private boolean needsQuoting(String field) {
        return field.contains(SEPARATOR) || field.contains(QUOTE);
    }

    private String quote(String field) {
        return QUOTE + field.replace(QUOTE, ESCAPED_QUOTE) + QUOTE;
    }
}
