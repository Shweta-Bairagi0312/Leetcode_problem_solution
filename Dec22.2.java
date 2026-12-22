class Solution {
    public int[] sortArrayByParityII(int[] nums) {
        int even = 0;
        int odd = 1;
        int n = nums.length;
        while(even<nums.length && odd<nums.length){
            if(nums[even]%2==0){
                even += 2;
            }
            if(nums[odd]%2!=0){
                odd += 2;
            }
            else{
                int temp = nums[even];
                nums[even] = nums[odd];
                nums[odd] = temp;
                even++;
                odd++;
            }
        }
        return nums;
    }
}
