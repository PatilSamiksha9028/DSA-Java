class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first =-1,last=-1;
        int i=0;
        for( i=0;i<nums.length-1;i++){
            if(nums[i]==target)
            {
              if(first==-1)
            {first=i;}
            last=i;
            }
            
        }
        
        return new int[]{first,last};
        
    }
}