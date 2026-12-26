class Solution {
    public String reverseOnlyLetters(String s) {
        char[]str = s.toCharArray();
        int left = 0;
        int right = str.length-1;
        while(left<right){
            while(left<right && !Character.isLetterOrDigit(left)){
                left++;
            }
            while(left<right && !Character.isLetterOrDigit(right)){
                right--;
            }
           
                char temp = str[left];
                str[left] = str[right];
                str[right] = temp;
                left++;
                right--;
            
        }
        return new String(str);
    }
}
