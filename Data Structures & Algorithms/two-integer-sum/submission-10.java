class Solution {
    public int[] twoSum(int[] nums, int target) {
        int [] a = new int[2];
        HashMap<Integer, Integer> indices = new HashMap<>();
        for (int i =0; i<nums.length; i++){
            if (indices.containsKey(target-nums[i])){
                a[0] = (indices.get(target-nums[i]));
                a[1] = i;
                Arrays.sort(a);
                return (a);
            }
            indices.put(nums[i],i);
        }
        return a;

    }
}
