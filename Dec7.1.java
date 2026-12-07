class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        int i = 0;
        int j = 0;
        ArrayList<Integer>list = new ArrayList<>();
        while(i<nums1.length && j<nums2.length){
            if(nums1[i]==nums2[j]){
                if(list.isEmpty() || list.get(list.size()-1) != nums1[i]){
                    list.add(nums1[i]);
                }
                i++;
                j++;
            }
            else if(nums1[i]<nums2[j]){
                i++;

            }
           else{
                j++;

            }
           
        }
        int[]res = new int[list.size()];
        int idx = 0;
        for(int k = 0; k<res.length; k++){
            res[k] = list.get(k);
        }

        return res;

        
        
    }
}
