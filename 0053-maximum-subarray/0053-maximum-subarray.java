class Solution {
    public int maxSubArray(int[] nums) {
        int sum = 0;
        int maxSum = Integer.MIN_VALUE;
        for(int num : nums){
            sum += num;
            if(num > sum){
                sum = num;
            }
            maxSum = sum > maxSum ? sum : maxSum;
        }
        return maxSum;
    }
}