package ex4;
/*
Refactored elements:
-Clients clasees

Identified code smells:
-feature envy

refactoring techniques:
creating methods in Person class
*/

public class Person {
	public String last;

	public String first;

	public String middle;

	public String getFullName() {
		if (middle == null) {
			return first + " " + last;
		}
		return first + " " + middle + " " + last;
	}
	public String getLastNameFirst() {
		String result = last + ", " + first;
		if (middle != null) {
			result += " " + middle;
		}
		return result;
	}
	public Person(String last, String first, String middle) {
		this.last = last;
		this.first = first;
		this.middle = middle;
	}
}