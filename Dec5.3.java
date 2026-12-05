class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();
       String rev = "";
       String ori = "";
       for(int i = 0; i<s.length(); i++){
        if(Character.isLetterOrDigit(s.charAt(i))==true){
            ori = ori+s.charAt(i);
            rev = s.charAt(i)+rev;
        }
       }
       return ori.equals(rev);
    }
}
