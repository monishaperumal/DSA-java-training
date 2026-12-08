class Solution {
    public void rotate(int[] nums, int k) {

        int n = nums.length;

        k = k % n;

        int[] temp = new int[n];

        int count = 0;

        for (int i = n - k; i < n; i++) {
            temp[count] = nums[i];
            count++;
        }

        for (int i = 0; i < n - k; i++) {
            temp[count] = nums[i];
            count++;
        }

        for (int i = 0; i < n; i++) {
            nums[i] = temp[i];
        }
    }
}