class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        
        if(n == 1){
            return nums[0];
        }
        // dont rob first;
        int case1 = Robrange(nums , 1 , n - 1);
        // dont rob last
        int case2 = Robrange(nums, 0 , n - 2);

        return Math.max(case1 , case2);
       
    }
    private int Robrange(int[] nums , int start , int end){
        int prev2 = 0 ; 
        int prev1 = 0;

        for(int i = start ; i <= end ; i++){
            int pick  = nums[i] + prev2;
            int notpick = prev1;

            int curr = Math.max(pick , notpick);
             
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }
}
