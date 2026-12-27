class Solution {
    public int rob(int[] nums) {
if(nums==null || nums.length==0){
    return 0;
}
        int n=nums.length;
        if(n==1){
            return nums[0];
        }
        int option1= robHouse(nums, 0,n-2);
        int option2= robHouse(nums, 1, n-1);
        return Math.max(option1, option2);
    }

    private static int robHouse(int[] nums, int start, int end){
        int prev2=0;
        int prev=0;
        
        for(int i=start;i<=end;i++){
            int rob= nums[i]+prev2;
            int skip=prev;
            int current= Math.max(rob,skip);
            prev2=prev;
            prev=current;
        }
        
        return prev;
    }
}