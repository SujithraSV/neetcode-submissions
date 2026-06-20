class Solution {
    public boolean hasDuplicate(int[] nums) 
    {
        int i,j;
        for(i=0;i<nums.length;i++)
        {
            j=i+1;
            while(j<nums.length)
            {
                if (nums[i]==nums[j])
                {
                    return true;
                }
                else
                {
                    j++;
                }
            }
        }
        return false;
        
    }
}