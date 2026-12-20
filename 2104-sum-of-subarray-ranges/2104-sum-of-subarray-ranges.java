class Solution {
    public long subArrayRanges(int[] nums) 
    {
        int n = nums.length;
        int[] LeftS = new int[n];
        int[] RightS = new int[n];
        int[] LeftL = new int[n];
        int[] RightL = new int[n];

        Stack<Integer> S1 = new Stack<>();

        //for Previous small 
        for(int i = 0; i < nums.length; i++)
        {
            while(!S1.isEmpty() && nums[S1.peek()] > nums[i])
            {
                S1.pop();
            }
            LeftS[i] = S1.isEmpty() ? -1 : S1.peek();
            S1.push(i);
        }
        S1.clear();

        //for next small
        for (int i = n - 1; i >= 0; i--) {
            while (!S1.isEmpty() && nums[S1.peek()] >= nums[i]) 
            {
                S1.pop();
            }
            RightS[i] = S1.isEmpty() ? n : S1.peek();
            S1.push(i);
        }
        S1.clear();

        //for previous large
        for(int i = 0; i < nums.length; i++)
        {
            while(!S1.isEmpty() && nums[S1.peek()] < nums[i])
            {
                S1.pop();
            }
            LeftL[i] = S1.isEmpty() ? -1 : S1.peek();
            S1.push(i);
        }
        S1.clear();

        // for next Large
        for(int i = n-1; i >= 0; i--)
        {
            while(!S1.isEmpty() && nums[S1.peek()] <= nums[i])
            {
                S1.pop();
            }
            RightL[i] = S1.isEmpty() ? n : S1.peek();
            S1.push(i);
        }

        long iSum = 0;
        long left1 = 0;
        long left2 = 0; 
        long right1 = 0;
        long right2 = 0;

        for(int i = 0; i <  nums.length;i++)
        {
            left1 = i - LeftS[i];
            left2 = i - LeftL[i];
            right1 = RightS[i] - i;
            right2 = RightL[i] - i;

            iSum += ((left2 * right2) * nums[i]);

            iSum -= ((left1 * right1) * nums[i]);
        }

        return iSum;
    }
}