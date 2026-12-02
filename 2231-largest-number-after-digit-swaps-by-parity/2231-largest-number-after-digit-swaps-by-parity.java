class Solution {
    public int largestInteger(int num) {
        char[] digits = String.valueOf(num).toCharArray();
        int[] count = new int[10];

        // 1. Count occurrences of each digit (0-9)
        for (char c : digits) {
            count[c - '0']++;
        }

        // 2. Pointers to the largest available even and odd digits
        int evenPtr = 8;
        int oddPtr = 9;
        int ans = 0;

        // 3. Reconstruct left-to-right matching each slot's original parity
        for (char c : digits) {
            int originalDigit = c - '0';

            if (originalDigit % 2 == 0) {
                while (count[evenPtr] == 0) {
                    evenPtr -= 2;
                }
                ans = ans * 10 + evenPtr;
                count[evenPtr]--;
            } else {
                while (count[oddPtr] == 0) {
                    oddPtr -= 2;
                }
                ans = ans * 10 + oddPtr;
                count[oddPtr]--;
            }
        }

        return ans;

        }
}