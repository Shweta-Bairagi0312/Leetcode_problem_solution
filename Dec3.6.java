class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] res = new int[2*n];
        int i = 0;
        int j = n;
        int k = 0;
        while(i<nums.length && j<nums.length){
            res[k++] = nums[i++];
            res[k++] = nums[j++];

        }
        return res;
        

    }
}
