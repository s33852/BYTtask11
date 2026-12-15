package ex2;

import java.util.Properties;

/*
Refactored elements:
-the load method

Identified code smells:
-duplicated code: the same steps

refactoring techniques:
-moved the repeated steps into readPositiveInt and
  checkMultipleOfInterval
*/
public class Configuration {
	public int interval;

	public int duration;

	public int departure;

	public void load(Properties props) throws ConfigurationException {
		interval = readPositiveInt(props, "interval",
				"monitor interval", "monitor interval > 0");

		int newDuration = readPositiveInt(props, "duration",
				"duration", "duration > 0");
		checkMultipleOfInterval(newDuration, "duration % interval");
		duration = newDuration;

		int newDeparture = readPositiveInt(props, "departure",
				"departure offset", "departure > 0");
		checkMultipleOfInterval(newDeparture, "departure % interval");
		departure = newDeparture;
	}

	private int readPositiveInt(Properties props, String key,
								String missingMessage, String notPositiveMessage)
			throws ConfigurationException {
		String valueString = props.getProperty(key);
		if (valueString == null) {
			throw new ConfigurationException(missingMessage);
		}

		int value = Integer.parseInt(valueString);
		if (value <= 0) {
			throw new ConfigurationException(notPositiveMessage);
		}
		return value;
	}

	private void checkMultipleOfInterval(int value, String message)
			throws ConfigurationException {
		if (value % interval != 0) {
			throw new ConfigurationException(message);
		}
	}
}