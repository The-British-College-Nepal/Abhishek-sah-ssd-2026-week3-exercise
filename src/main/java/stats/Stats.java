
package stats;

/**
 * Calculates statistical metrics from a dynamic collection of integer values.
 *
 * @author Abhishek Sah
 */
public class Stats {

	private int[] numbers;
	private int count;

	/**
	 * Creates a Stats object with the specified maximum capacity.
	 *
	 * @param capacity the maximum number of values that can be stored
	 */
	public Stats(int capacity) {
		numbers = new int[capacity];
		count = 0;
	}

	/**
	 * Adds an integer value to the collection.
	 *
	 * @param value the integer value to be added
	 */
	public void addValue(int value) {
		if (count < numbers.length) {
			numbers[count] = value;
			count++;
		}
	}

	/**
	 * Returns the number of stored values.
	 *
	 * @return the total number of values stored
	 */
	public int getCount() {
		return count;
	}

	/**
	 * Calculates the total sum of stored values.
	 *
	 * @return the sum of all stored values
	 */
	public int getTotal() {
		int total = 0;

		for (int i = 0; i < count; i++) {
			total += numbers[i];
		}

		return total;
	}

	/**
	 * Calculates the average of stored values.
	 *
	 * @return the average of all stored values
	 * @throws IllegalStateException if no values have been added
	 */
	public double getAverage() {
		if (count == 0) {
			throw new IllegalStateException(
					"No values have been added to calculate statistics."
			);
		}

		return (double) getTotal() / count;
	}

	/**
	 * Finds the maximum value in the collection.
	 *
	 * @return the maximum stored value
	 * @throws IllegalStateException if no values have been added
	 */
	public int getMax() {
		if (count == 0) {
			throw new IllegalStateException(
					"No values have been added to calculate statistics."
			);
		}

		int max = numbers[0];

		for (int i = 1; i < count; i++) {
			if (numbers[i] > max) {
				max = numbers[i];
			}
		}

		return max;
	}

	/**
	 * Finds the minimum value in the collection.
	 *
	 * @return the minimum stored value
	 * @throws IllegalStateException if no values have been added
	 */
	public int getMin() {
		if (count == 0) {
			throw new IllegalStateException(
					"No values have been added to calculate statistics."
			);
		}

		int min = numbers[0];

		for (int i = 1; i < count; i++) {
			if (numbers[i] < min) {
				min = numbers[i];
			}
		}

		return min;
	}
}
