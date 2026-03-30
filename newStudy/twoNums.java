class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> map = new HashMap();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int j = 0;j<nums.length;j++){
            int temp = target-nums[j];
            if(map.get(temp) !=null&&j!=map.get(temp))
            return new int[]{j,map.get(temp)};
        }
        return null;
}
}