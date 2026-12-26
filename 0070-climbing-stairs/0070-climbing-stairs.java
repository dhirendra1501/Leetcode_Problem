class Solution {
    public int climbStairs(int n) {
if(n<=1) return 1;
        int previous=1;
        int prev2=1;
        for(int i=2;i<=n;i++){
int curr=previous+prev2;
prev2=previous;
previous=curr;

        }
        return previous;
        
    }
}