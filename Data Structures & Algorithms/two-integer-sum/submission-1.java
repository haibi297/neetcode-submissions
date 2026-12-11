class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] indices = new int[2];
        for(int i =0; i<nums.length; i++){
            for (int j=nums.length-1; j>=0; j--){
                if (nums[j]+nums[i]==target){
                    indices[0] = j;
                    indices[1] = i;
                }
            }
        }
        Arrays.sort(indices);
        return indices;
    }
}
