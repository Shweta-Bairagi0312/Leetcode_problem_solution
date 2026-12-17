class Solution {
    public String reverseByType(String s) {
       char[]str = s.toCharArray();
       int left = 0;
       int right = str.length-1;
       while(left<right){
        if((str[left]>='a'&& str[left]<='z') && (str[right]>='a'&& str[right]<='z')){
            char temp = str[left];
            str[left] = str[right];
            str[right] = temp;
            left++;
            right--;
        }
        else if((str[left] <'a'||str[left]>'z')){
            left++;

        }
        else{
            right--;
        }
       }

       int i = 0;
       int j = str.length-1;
       while(i<j){
        if((str[i] <'a'||str[i]>'z') && (str[j]<'a'||str[j]>'z')){
            char temp = str[i];
            str[i] = str[j];
            str[j] = temp;
            i++;
            j--;
        }
        else if((str[i] >='a'&& str[i]<='z')){
            i++;

        }
        else{
           j--;
        }
       }
       return new String(str);
    }
}
