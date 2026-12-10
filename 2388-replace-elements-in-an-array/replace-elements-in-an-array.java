class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int[] tes:operations){
            int idx=map.get(tes[0]);
            nums[idx]=tes[1];
            map.remove(tes[0]);
            map.put(tes[1],idx);
        }
        return nums;
    }
}