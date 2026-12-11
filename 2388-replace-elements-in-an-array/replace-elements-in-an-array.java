class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
         Map<Integer, Integer> mp = new HashMap<>();

         for (int i = 0; i < nums.length; i++) {
            mp.put(nums[i], i);
        }
         for (int[] op : operations) {
            int num = op[0];
            int idx = mp.get(num);
            nums[idx] = op[1];
            mp.put(op[1], idx);
            mp.remove(num);
        }

        return nums;
    }
}