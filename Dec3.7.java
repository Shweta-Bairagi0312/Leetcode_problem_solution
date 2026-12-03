class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int maxele = candies[0];
        for(int el: candies){
            if(el>maxele){
                maxele = el;
            }
        }
        List<Boolean>res = new ArrayList<>();
        for( int candy :candies){
            if(candy+extraCandies >= maxele){
                res.add(true);
            }
            else{
                res.add(false);
            }
        }
        return res;
    }
}
