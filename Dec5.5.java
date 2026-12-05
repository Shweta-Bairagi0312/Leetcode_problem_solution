class Solution {
    public void moveZeroes(int[] nums) {
        int i = 0;
        for(int j = 0; j<nums.length; j++){
            if(nums[j]!=0){ // hi kyo liya?? - kyoki agr 0 nhi bhi hua tho sath mei increase honge naa
                int temp  = nums[j];
                nums[j] = nums[i];
                nums[i] = temp;
                i++;
            }
        }
  
    }
}
