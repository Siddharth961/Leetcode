class Solution {
    public int minRotations(int n, String s) {
        
        int[]suf = new int[n];

        for(int i=n-2; i>=0; i--){
            suf[i] = suf[i+1] + dist(s.charAt(i) , s.charAt(i+1));
        }

        int ans = suf[0] + dist(s.charAt(n-1), '0');

        int pre_sum = 0;
        char curr = '0';

        for(int i=0; i<n; i++){

            // curr to i
            pre_sum += dist( curr, s.charAt(i) );

            if(i+1 < n){

                // till i + (i to n-1) + (n-1 to i+1)
                int val = pre_sum + dist(s.charAt(i), s.charAt(n-1)) + suf[i+1];
                ans = Math.min(ans, val);
            }

            curr = s.charAt(i);

        }
        ans = Math.min(ans, pre_sum);

        return ans;
    }

    public int dist(char a, char b){
        // a to b
        int val = Math.abs( (a-'0')  - (b-'0') );
        return Math.min( val , 10 - val );
    }
}