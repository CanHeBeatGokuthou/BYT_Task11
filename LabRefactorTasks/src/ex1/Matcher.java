package ex1;

import java.util.Arrays;

public class Matcher {
	public Matcher() {
	}

	public boolean match(int[] expected, int[] actual, int clipLimit, int delta) {

		// Check for length differences
		if (actual.length != expected.length)
			return false;

		int[] clipped = clipToLimit(actual, clipLimit);
		return areAllWithinDelta(expected, clipped, delta);
	}
	private int[] clipToLimit(int[] values, int clipLimit) {
		int[] result = Arrays.copyOf(values, values.length);
		for (int i = result.length - 1; i >= 0; i--) {
			if (result[i] > clipLimit)
				result[i] = clipLimit;
		}
		return result;
	}
	private boolean areAllWithinDelta(int[] expected, int[] actual, int delta) {
		for (int i = 0; i < actual.length; i++) {
			if (Math.abs(expected[i] - actual[i]) > delta) {
				return false;
			}
		}
		return true;
	}

}