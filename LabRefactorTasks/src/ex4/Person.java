package ex4;

public class Person {
	private final String last;
	private final String first;
	private final String middle;

	public Person(String last, String first, String middle) {
		this.last = last;
		this.first = first;
		this.middle = middle;
	}

	public String getLast() {
		return last;
	}

	public String getFirst() {
		return first;
	}

	public String getMiddle() {
		return middle;
	}

	public String formatFirstMiddleLast() {
		StringBuilder sb = new StringBuilder();
		sb.append(first).append(" ");
		if (middle != null) {
			sb.append(middle).append(" ");
		}
		sb.append(last);
		return sb.toString();
	}

	public String formatLastCommaFirstMiddle() {
		StringBuilder sb = new StringBuilder();
		sb.append(last).append(", ").append(first);
		if (middle != null) {
			sb.append(" ").append(middle);
		}
		return sb.toString();
	}
}
