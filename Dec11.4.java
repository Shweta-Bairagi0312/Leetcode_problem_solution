class Solution {
    public int removePalindromeSub(String s) {
        //sirf do hi letter  hai a or b 
        // subsequence matlab sare a ek sath or sare b ek sath 
        // jaha pr bhi not equal hua matlab 2 retun kro kyuki 2no ch hai string mei 
    if(s.length()==0){
        return 0;
    }
    int left = 0;
    int right = s.length()-1;
    while(left<right){
        if(s.charAt(left)!=s.charAt(right)){
            return 2;
        }
        left++;
        right--;
    }
    return 1;

    }
}
