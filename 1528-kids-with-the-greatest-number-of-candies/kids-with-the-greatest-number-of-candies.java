class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int max = 0;
        for(int candy : candies){
            max = Math.max(max, candy);
        }
        List<Boolean> result = new ArrayList<>();
        for(int x : candies){
            if((x + extraCandies) >= max){
                result.add(true);
            }
            else{
                result.add(false);
            }
        }
        return result;
    }
}