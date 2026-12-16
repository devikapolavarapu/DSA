class Solution {
    public int longestSubarray(int[] nums) {
        int q = nums.length;
        if(q<=1)
            return q;
        int[] lft = new int[q];
        Arrays.fill(lft,1);
        for(int i=1;i<q;i++){
            if(nums[i]>=nums[i-1]){
                lft[i] = lft[i-1]+1;
            }
        }
        int riet[] = new int[q];
        Arrays.fill(riet,1);
        for(int i=q-2;i>=0;i--){
            if(nums[i]<=nums[i+1]){
                riet[i] = riet[i+1]+1;
            }
        }
        int maxLen = 0;
        for(int len:lft){
            maxLen = Math.max(maxLen, len);
        }
        for(int i=0;i<q;i++){
            if(i==0){
                if(q>1){
                    maxLen = Math.max(maxLen,1+riet[1]);
                }
                continue;
            }
            if(i==q-1){
                if(q>1){
                    maxLen = Math.max(maxLen, lft[q-2]+1);
                }
                continue;
            }
            if(i>0 && i<q-1){
                int lenBefore = lft[i-1];
                int lenAfter = riet[i+1];
                if(nums[i-1]<=nums[i+1]){
                maxLen = Math.max(maxLen, lenBefore+1+lenAfter);
                }
                maxLen = Math.max(maxLen, lenBefore+1);
                maxLen = Math.max(maxLen, 1+lenAfter);
            }
        }
        return maxLen;
    }
}