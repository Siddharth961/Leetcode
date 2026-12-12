class Solution {

    long best = 0;
    long[][] dp;
    public long maxEarnings(int[][] meetings) {
        Arrays.sort(meetings, (a,b) -> {
            if(a[0] != b[0]) return Integer.compare(a[0], b[0]);
            return Integer.compare(a[1], b[1]);
        });

        dp = new long[meetings.length][];

        long[]ans = get_ans(0, meetings);

        return best;

            
    }

    public long[] get_ans(int idx, int[][]meetings){

        if(idx == meetings.length){
            return new long[]{0, -1};
        }

        if(dp[idx] != null) return dp[idx];
 
        int next_idx = get_idx(idx, meetings[idx][1], meetings);
        
        // take
        long[] take = get_ans(next_idx, meetings).clone();
        take[0] += meetings[idx][2] + ( take[1] != -1 ? take[1] - meetings[idx][1]  : 0);
        take[1] = meetings[idx][0];

        best = Math.max(best, take[0]);

        // no take
        long[] no_take = get_ans(idx+1, meetings);
        // no_take[0] += ( no_take[1] != -1 ? no_take[1] - meetings[idx][0]  : 0); 

        long[]ans = take[0] + take[1] > no_take[0] + no_take[1] ? take : no_take;

        dp[idx] = ans;

        return ans;
    }

    public int get_idx(int l, int tar, int[][]nums){

        l = 0;
        int h = nums.length-1;
        int mid = 0;

        int ans = nums.length;

        while(l<=h){
            mid = (l+h)/2;

            if( nums[mid][0] >= tar){
                ans = mid;
                h = mid-1;
            }
            else l = mid+1;
        }

        return ans;
    }
}