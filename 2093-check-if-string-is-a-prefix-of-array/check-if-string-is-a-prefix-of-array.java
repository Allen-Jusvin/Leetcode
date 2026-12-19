class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n=s.length();
        int x=0;
        for(int i=0;i<words.length;i++)
        {
            String str=words[i];
            for(char ch:str.toCharArray()){
                if(x==n)
                {
                    return false;
                }
                if(ch==s.charAt(x))
                {
                    x++;
                }
                else
                {
                    return false;
                }
            }
            if(x==n)
            {
                return true;
            }
        }
        return false;
    }
}