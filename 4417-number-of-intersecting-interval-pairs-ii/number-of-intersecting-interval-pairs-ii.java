class Solution {
    public long countIntersectingIntervals(int[][] intervals) {
        
        int[][]arr = new int[2*intervals.length][2];
        // seperating start and end of intervals

        for(int i=0; i<intervals.length; i++){

            arr[2*i][0] = intervals[i][0];
            arr[2*i][1] = 0;

            arr[2*i + 1][0] = intervals[i][1];
            arr[2*i + 1][1] = 1;
        }
        
        Arrays.sort(arr, (a, b) -> {
            if(a[0] != b[0]) return Integer.compare(a[0] , b[0]);
            return Integer.compare(a[1] , b[1]);
        });

        long total = ( 1L * intervals.length * (intervals.length-1) ) / 2;
        long ended = 0;

        for(int i=0; i<arr.length; i++){
            
            if( arr[i][1] == 0){
                // a start point

                // all those who have ended earlier can not make a pair with this

                total -= ended; // the future inter j with which i can not make pair will be reduced when we reach j
            }

            else{

                ended++;
            }
        }

        return total;
    }
}