package th.ac.cdti.rottenpotatoes.kata;

/** String calculator kata: sums the numbers in a string separated by commas or newlines. */
public final class StringCalculator {

    private StringCalculator() {}

    /** Returns 0 for the empty string. */
    public static int add(String numbers) {
        if (numbers.isEmpty()) {
            return 0;
        }
        if (numbers.contains(",")) {
            String[] parts = numbers.split("[,\n]");
            int sum = 0;
            for (String part : parts) {
                sum = sum + Integer.parseInt(part);
            }
            return sum;
        }
        return Integer.parseInt(numbers);
    }
}