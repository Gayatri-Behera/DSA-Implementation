import java.util.Scanner;

public class Program2{
        static boolean isBouncingNumber(int n) {
            String numStr = Integer.toString(n);
            if (numStr.length() < 3) {
                return false;
            }

            Boolean isIncreasing = null;

            for (int i = 1; i < numStr.length(); i++) {
                int prevDigit = numStr.charAt(i - 1) - '0'; // Get previous digit
                int currentDigit = numStr.charAt(i) - '0'; // Get current digit

                // Determine the direction (increasing or decreasing)
                if (currentDigit > prevDigit) {
                    // If the current digit is greater than the previous, it is increasing
                    if (isIncreasing == null) {
                        isIncreasing = true;
                    } else if (isIncreasing == false) {
                        // If the sequence was decreasing and now it's increasing, it's bouncing
                        return true;
                    }
                } else if (currentDigit < prevDigit) {
                    // If the current digit is smaller, it is decreasing
                    if (isIncreasing == null) {
                        isIncreasing = false;
                    } else if (isIncreasing == true) {
                        // If the sequence was increasing and now it's decreasing, it's bouncing
                        return true;
                    }
                }
            }

            // If the loop finishes without detecting a change in direction, it's not a bouncing number
            return false;
        }

        public static void main(String[] args) {
            Scanner obj = new Scanner(System.in);
            System.out.println("Enter the number:");
            int nm = obj.nextInt();

            if (isBouncingNumber(nm)) {
                System.out.println("It is a bouncing number.");
            } else {
                System.out.println("It is not a bouncing number.");
            }
        }
    }

