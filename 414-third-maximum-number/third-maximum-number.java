class Solution {
    public int thirdMax(int[] nums) {
        Arrays.sort(nums);
        int count = 1;
        int distinct = nums[nums.length-1];
        for(int i = nums.length-2; i >=0; i--){
            if(nums[i]!=distinct){
                count++;
                distinct = nums[i];
            }
            if(count == 3){
                return distinct;
            }
        }
        return nums[nums.length-1];
        
    }
}