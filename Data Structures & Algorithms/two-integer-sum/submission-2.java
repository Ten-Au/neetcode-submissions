class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> differenceMap = new HashMap<>();
        int[] result = new int[2];
        for (int i = 0; i < nums.length; i++) {
            if (differenceMap.containsKey(target-nums[i])) {
                result[0] = differenceMap.get(target-nums[i]);
                result[1] = i;
                return result;
            }
            differenceMap.put(nums[i], i);
        }
        return result;
    }
}
