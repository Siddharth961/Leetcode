class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();

        char c = ' ';

        for(int i=0; i<s.length(); i++){

            if(i%2 == 0){

                c = s.charAt(i);
                sb.append(c);
                continue;
            }

            int d = s.charAt(i) - '0';
            c = (char)(c + d);
            sb.append(c);

        }

        return sb.toString();
    }
}