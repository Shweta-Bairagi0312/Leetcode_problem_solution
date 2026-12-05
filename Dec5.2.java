class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m-1;
        int j = n-1;
        int k = m+n-1; // nums1 mei hi krna hai direct diya hai 
        //  aage se nhi kr skte kyuki nums1 overwrite ho jayega
        // k i se bada hoga ya barabar tho piche se overwrite nhi hoga 
        // placeholder honge hi 
        while(j>=0){
            if(i>=0 && nums1[i]>nums2[j]){
                nums1[k] = nums1[i];
                i--;
                k--;
            }
            else{
                nums1[k] = nums2[j];
                j--;
                k--;
            }

        }


        
        
        
    }
}
