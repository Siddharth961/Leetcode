class Solution {
    public int maxEqualAdjacentPairs(int[] nums) {

        HashMap<Pair, Integer> mp = new HashMap<>();

        int cont1=1;
        int cont2= 0;

        int sames = 0;
        int best_cont_pair = 0;

        boolean distinct = false;

        int ans = 0;

        for(int i=1; i<nums.length; i++){

            Pair p = new Pair(nums[i-1], nums[i]);

            mp.put(p, mp.getOrDefault(p, 0) + 1 );

            if(nums[i-1] == nums[i]) sames++;

            else distinct = true;

            // handling aaabbb case where we should convert a->b or vice versa
            // so we get ONE extra pair when a sequence breaks

            // if(nums[i-1] == nums[i] && cont2 == 0){
            //     cont1++;
            // }
            // else if(nums[i-1] != nums[i] && cont2 == 0){
            //     cont2 = 1;
            // }
            // else if(nums[i-1] == nums[i] && cont2 != 0){
            //     cont2++;
            // }
            // else if(nums[i-1] != nums[i] && cont2 != 0){
            //     best_cont_pair = Math.max(best_cont_pair, cont1 + cont2 - 1);
            //     cont1 = cont2;
            //     cont2 = 1;
            // }
            
        }

//         best_cont_pair = Math.max(best_cont_pair, cont1 + cont2 - 1);
        
// (sames - (cont1-1) - (cont2-1) ) + cont1 + cont2 - 1

        if(distinct) ans = Math.max(ans, sames + 1);

        else return sames;
        

        // System.out.println(mp);


        int max1 = 0;
        int max2 = 0;

        for(Pair p : mp.keySet()){

            if(p.a == p.b){

                // int val = mp.get(p);
                
                // if(max1 < val ){
                //     max2 = max1;
                //     max1 = val;
                // }
                // else if ( max2 < val) max2 = val;
                continue;
            }


            int a_a = mp.getOrDefault( new Pair(p.a, p.a) , 0);
            int a_b = mp.getOrDefault( new Pair(p.a, p.b) , 0);
            int b_a = mp.getOrDefault( new Pair(p.b, p.a) , 0);
            int b_b = mp.getOrDefault( new Pair(p.b, p.b) , 0);
            
            // option 1
            // convert b -> a
            // add   /  a,b  /  b,a  , sub b_b

            // int op1 = sames + a_b + b_a - b_b;

            // option 2
            // convert a -> b
            // add  /  a,b  /  b,a  , sub a_a

            // int op2 = sames + a_b + b_a - a_a;

            ans = Math.max(ans, sames + a_b + b_a);
        }

        // ans = Math.max(ans, max1 + max2);

        return ans;
    }

    public class Pair{
        int a;
        int b;
        String key;

        Pair(int a, int b){
            this.a = a;
            this.b = b;
            key = a + " " + b;
        }

        @Override
        public int hashCode(){
            return Objects.hash(key);
        }

        @Override
        public boolean equals(Object p){
            if(this == p) return true;

            if (p == null || getClass() != p.getClass())
            return false;

            Pair other = (Pair)p;

            return this.key.equals( other.key );
        }

        @Override
        public String toString(){
            return this.key;
        }
    }
}