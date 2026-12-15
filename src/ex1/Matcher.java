package ex1;

public class Matcher {
	public Matcher() {
	}
	/*
	The refactored elements
	-the match function
	The description of the identified code smells
	-long method
	The refactoring techniques you used and their description
	-making code into smaller private methods
	 */
    private void clipTooLargeValues(int[] actual, int clipLimit)
	{
		for (int i = 0; i < actual.length; i++)
			if (actual[i] > clipLimit)
				actual[i] = clipLimit;
	}
	private boolean sameLength(int[] actual, int[] expected)
	{
        return actual.length == expected.length;
    }
	private boolean checkExpectedDelta(int[] expected, int[] actual,int delta)
	{
		for (int i = 0; i < actual.length; i++)
			if (Math.abs(expected[i] - actual[i]) > delta)
				return false;
		return true;
	}
	public boolean match(int[] expected, int[] actual, int clipLimit, int delta) {

		// Clip "too-large" values
		clipTooLargeValues(actual, clipLimit);

		// Check for length differences
		if (!sameLength(actual, expected)) return false;

		// Check that each entry within expected +/- delta
        return checkExpectedDelta(expected, actual,delta);
    }
}