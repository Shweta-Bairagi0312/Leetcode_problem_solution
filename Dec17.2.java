class Solution {
    public void rotate(int[] nums, int k) {
     k = k%nums.length;
     reverse(nums,0,k);
     reverse(nums,k+1,nums.length);
     reverse(nums,0, nums.length);

    }
    public void reverse(int[]nums, int start, int end){
        while(start<end){
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }
}
