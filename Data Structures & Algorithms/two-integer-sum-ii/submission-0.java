class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int itr = 0;
        int itr1 = numbers.length - 1;
        while (itr < itr1) {
            if (numbers[itr] + numbers[itr1] > target) {
                // move right itr to left
                --itr1;
            } else if (numbers[itr] + numbers[itr1] < target) {
                ++itr;
                // move left itr to right
            } else {
                return new int[] {itr + 1, itr1 + 1};
            }
        }
         return new int[] {itr + 1, itr1 + 1};
    }
}
