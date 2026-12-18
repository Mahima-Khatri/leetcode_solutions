class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        HashSet<List<Integer>> ans = new HashSet<>();
        int n = nums.length;
        for(int i = 0; i<n; i++){
            HashSet<Integer> set = new HashSet<>();
            for(int j = i+1; j<n; j++){
                int k = -(nums[i]+nums[j]);
                if(set.contains(k)){
                    ArrayList<Integer> temp = new ArrayList<>(List.of(nums[i], nums[j], k));
                    Collections.sort(temp);
                    ans.add(temp);
                }
                set.add(nums[j]);
            }
        }
        List<List<Integer>> anss = new ArrayList<>(ans);
        return anss;
    }
}