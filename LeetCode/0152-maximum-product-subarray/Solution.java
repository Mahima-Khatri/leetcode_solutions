class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        int prefix = 1;
        int suffix = 1;
        int ans = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            // If prefix becomes 0, reset it
            if (prefix == 0) {
                prefix = 1;
            }
            // If suffix becomes 0, reset it
            if (suffix == 0) {
                suffix = 1;
            }
            // Calculate prefix product
            prefix *= nums[i];
            // Calculate suffix product
            suffix *= nums[n - 1 - i];
            // Update maximum product
            ans = Math.max(ans, Math.max(prefix, suffix));
        }
        return ans;
    }
}

        // int mx = Integer.MIN_VALUE;
        // for(int i = 0; i<nums.length; i++){
        //     int product = 1;
        //     for(int j = i; j<nums.length; j++){
        //         product = product * nums[j];
        //         mx = Math.max(mx,product);
        //     }
        // }
        // return mx;
