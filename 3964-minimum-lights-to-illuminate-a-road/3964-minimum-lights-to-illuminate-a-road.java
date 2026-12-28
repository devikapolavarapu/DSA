class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] bulb = new int[n];
        for (int i = 0; i < n; i++) {
            if (lights[i] != 0) {
                int val = lights[i];
                int left = Math.max(0, i - val);
                int right = Math.min(n - 1, i + val);
                bulb[left] += 1;
                if (right + 1 < n) {
                    bulb[right + 1] -= 1;
                }
            }
        }
        int[] arr = new int[n];
        arr[0] = bulb[0];
        for (int i = 1; i < n; i++) {
            arr[i] = arr[i - 1] + bulb[i];
        }
        int ans=0;
        int i=0;
        while(i<n){
            if(arr[i]!=0){
                i++;
                continue;
            }
            int st=i;
            while(i<n && arr[i]==0){
                i++;
            }
            int end= i-1;
            int len= end-st+1;
            ans+= (int)Math.ceil(len / 3.0); // one additional bulb illuminates 3 positions
        }
        return ans;
    }
}