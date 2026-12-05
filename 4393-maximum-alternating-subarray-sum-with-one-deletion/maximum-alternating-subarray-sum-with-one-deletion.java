class Solution {

    long[][][]dp;
    public long maxAlternatingSum(int[] nums) {

        dp = new long[nums.length][2][2];

        for(var arr : dp) for(var arr2 : arr) Arrays.fill(arr2, -1);
        

        long ans = Long.MIN_VALUE;
        for(int i=0; i<nums.length; i++){

            // include atleast 1 element
            long val = nums[i] +  get_ans(i+1, 1, 0, nums);
            ans = Math.max(ans, val);
        }

        return ans;
    }

    public long get_ans(int idx,  int sign_fl, int del_fl, int[]nums){

        if(idx >= nums.length) return 0;

        if(dp[idx][sign_fl][del_fl] != -1) return dp[idx][sign_fl][del_fl];


        // setting ans to 0 instead of min_val helps..this way if our cuurent ans becomes negative
        // only zero will be returned meaning curr element and further possibility was not used
        long ans = 0;

        int val = sign_fl == 0 ? nums[idx] : -1 * nums[idx];

        // include

        long a = val + get_ans(idx+1 , 1-sign_fl, del_fl, nums);

        long b = 0;
        if(del_fl == 0){
            b = get_ans(idx+1, sign_fl, 1, nums);
        }

        ans = Math.max(ans, Math.max(a,b) );

        dp[idx][sign_fl][del_fl] = ans;

        return ans;

        
    }
}