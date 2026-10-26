class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> uniques = new HashSet<>();
        for(int num : nums) uniques.add(num);
        if(uniques.size() == nums.length){
            return false;
        }
        return true;
    }
}