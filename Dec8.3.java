class Solution {
    public String reverseWords(String s) {
       String[]str = s.split(" ");
       StringBuilder sb = new StringBuilder();
       for(String word: str){
        StringBuilder res = new StringBuilder(word).reverse();
        sb.append(res);
        sb.append(" ");

       }
       sb.deleteCharAt(sb.length()-1);
       return sb.toString();

        
    }
}
