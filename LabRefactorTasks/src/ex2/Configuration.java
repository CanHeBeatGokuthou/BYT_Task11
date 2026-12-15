package ex2;

import java.util.*;

public class Configuration {
	public int interval;

	public int duration;

	public int departure;

	public void load(Properties props) throws ConfigurationException {
		int loadedInterval = readPositiveInt(props, "interval", "monitor interval", "monitor interval > 0");
		int loadedDuration = readPositiveInt(props, "duration", "duration", "duration > 0");
		requireMultipleOf(loadedDuration, loadedInterval, "duration % interval");

		int loadedDeparture = readPositiveInt(props, "departure", "departure offset", "departure > 0");
		requireMultipleOf(loadedDeparture, loadedInterval, "departure % interval");

		this.interval = loadedInterval;
		this.duration = loadedDuration;
		this.departure = loadedDeparture;
	}
	private int readPositiveInt(
			Properties props,
			String key,
			String missingMessage,
			String nonPositiveMessage
	) throws ConfigurationException {
		String rawValue = props.getProperty(key);
		if (rawValue == null) {
			throw new ConfigurationException(missingMessage);
		}

		int value;
		try {
			value = Integer.parseInt(rawValue.trim());
		} catch (NumberFormatException ex) {
			throw new ConfigurationException("Invalid integer for " + key, ex);
		}

		if (value <= 0) {
			throw new ConfigurationException(nonPositiveMessage);
		}

		return value;
	}

	private void requireMultipleOf(int value, int divisor, String errorMessage) throws ConfigurationException {
		if (value % divisor != 0) {
			throw new ConfigurationException(errorMessage);
		}
	}

	public int getInterval() {
		return interval;
	}

	public int getDuration() {
		return duration;
	}

	public int getDeparture() {
		return departure;
	}
}
