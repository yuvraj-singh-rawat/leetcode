class Solution {
    public int mostFrequentEven(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        int maxFreq = 0;
        int result = -1;

        for (int num : nums) {
            if (num % 2 == 0) {
                int count = map.getOrDefault(num, 0) + 1;
                map.put(num, count);

            if (count > maxFreq || (count == maxFreq && num < result)) {
                    maxFreq = count;
                    result = num;
                }
            }
        }

        return result;
    }
}