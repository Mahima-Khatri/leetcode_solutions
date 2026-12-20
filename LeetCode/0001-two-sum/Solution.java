class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
            for(int i = 0; i<nums.length; i++){
                int result = target-nums[i];
                if(map.containsKey(result)){
                    int previousIndex = map.get(result);
                    return new int[]{previousIndex, i};
                }
                else{
                    map.put(nums[i],i); 
                }
            }
        return new int[]{};
    }
}