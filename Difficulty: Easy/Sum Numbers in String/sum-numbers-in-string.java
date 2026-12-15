class Solution {
    public static int findSum(String s) {
        int totalSum = 0;
        int currentNumber = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {
                currentNumber = currentNumber * 10 + (ch - '0');
            } else {
                totalSum += currentNumber;
                currentNumber = 0;
            }
        }

        totalSum += currentNumber;

        return totalSum;
    }
}
