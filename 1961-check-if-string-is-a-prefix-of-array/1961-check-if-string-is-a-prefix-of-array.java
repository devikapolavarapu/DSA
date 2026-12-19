class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String h="";
        int i=0;
        while(h.length()<s.length()){
            if(i>=words.length){
                break;
            }
            h=h+words[i];
            i++;
        }
        if(s.equals(h)){
            return true;
        }
        return false;
    }
}