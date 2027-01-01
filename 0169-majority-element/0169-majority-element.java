class Solution {
    public int majorityElement(int[] nums) {
        int elem = 0;
        int count = 0;
        for(int num : nums){
            if(count == 0){
                elem = num;
                count = 1;
            }
            else if(elem == num){
                count++;
            }
            else{
                count--;
            }
        }
        return elem;
    }
}