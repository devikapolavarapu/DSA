class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;

        Map<Integer, Integer> pos = new HashMap<>(n * 2);

        // Store value -> index.
        for (int i = 0; i < n; i++) {
            pos.put(nums[i], i);
        }

        // Apply operations.
        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];

            int idx = pos.remove(oldVal);

            nums[idx] = newVal;
            pos.put(newVal, idx);
        }
        return nums;
    }
}