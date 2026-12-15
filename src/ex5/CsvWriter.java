package ex5;

/*
Refactored elements:
- CsvWriter (split into CsvWriter and CsvFormatter)

Identified code smells:
- divergent chanfe

Refactoring techniques:
extract class and extract methods the quoting condition is now in needsQuoting
*/
public class CsvWriter {
	private final CsvFormatter formatter = new CsvFormatter();

	public void write(String[][] lines) {
		for (String[] line : lines) {
			System.out.println(formatter.formatLine(line));
		}
	}
}