class Solution {
    public int[] twoSum(int[] nums, int target) {
        int j ;
        int[] res=new int[2];
        for(int i=0;i<nums.length;i++)
        {
            j=i+1;
            while(j<nums.length)
            {
            if(nums[i]+nums[j]==target && i!=j)
            {
                res[0]=i;
                res[1]=j;
                break;
            }
            j++;
            }
        }
        return res;
        
    }
}
