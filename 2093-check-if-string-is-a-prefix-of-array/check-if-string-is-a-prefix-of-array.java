class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n=s.length();
        int i=0;
        for(String str:words){
            int len=str.length();
            if(i+len>n || !str.equals(s.substring(i,i+len)))
                return false;
            i+=len;
            if(i==n)
                return true;
        }
        return false;
    }
}