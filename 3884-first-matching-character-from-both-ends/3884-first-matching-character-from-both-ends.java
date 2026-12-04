class Solution {
    public int firstMatchingIndex(String s) {
        int left = 0;
        int right = s.length() - 1;
        int i = 0;
        while(left <= right){
            if(s.charAt(left) == s.charAt(right)){
                return i;
            }
            left++;
            right--;
            i++;
        }
        return -1;
    }
}