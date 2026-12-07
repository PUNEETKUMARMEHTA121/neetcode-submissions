class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> hmap = new HashMap<Integer,Integer>();

       for(int i=0;i<nums.length;i++) {
        int needed = target - nums[i];

        if(hmap.containsKey(needed)) {
            return new int[] {hmap.get(needed),i};
        }
        hmap.put(nums[i],i);

       }
       return new int[]{};


    }
}
