class Solution {
    public int countBinarySubstrings(String s) {

        //count consecutive no. of groups instead of string
        int count = 0;
        int currchar = 1;
        int prevchar = 0;

        for(int i = 1; i<s.length(); i++){
            if(s.charAt(i)==s.charAt(i-1)){
                currchar++;

            }
            else{
                count += Math.min(currchar, prevchar);
                prevchar = currchar;
                currchar = 1;
            }
        }
        count += Math.min(currchar, prevchar);
        return count;
   }
      
}
