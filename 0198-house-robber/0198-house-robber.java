class Solution {
    public int rob(int[] nums) {
        if(nums==null || nums.length==0){
    return 0;
}
        int n=nums.length;
        if(n==1){
            return nums[0];
        }
        int prev2=nums[0];
        int prev=Math.max(nums[0],nums[1]);
        for(int i=2;i<n;i++){
            int rob= nums[i]+prev2;
            int skip=prev;
            int current= Math.max(rob,skip);
            prev2=prev;
            prev=current;
        }
        
        return prev;
    
    }
}