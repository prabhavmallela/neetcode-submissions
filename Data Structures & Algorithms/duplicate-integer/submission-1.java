class Solution {
    public boolean hasDuplicate(int[] nums) {

      Map<Integer, Integer> num = new HashMap<>();
      for(int i = 0; i < nums.length; i++){
        if (num.containsKey(nums[i])){
            return true;
        }
        num.put(nums[i], i);
        

      }  
        
        return false;
    }
    
}