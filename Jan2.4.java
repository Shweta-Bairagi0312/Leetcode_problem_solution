import java.util.*;


public class TwoColors{
    public static int[] sortTwo(int[]nums){
        int i = 0;
        for(int j =0; j<nums.length; j++){
            if(nums[j]!=1){
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                i++;
            }
        }
        return nums;
    }


    public static void main(String[]args){
        int[] nums = {0,1,1,1,0,0,1,1};
       System.out.println(Arrays.toString(sortTwo(nums)));
    }
}
