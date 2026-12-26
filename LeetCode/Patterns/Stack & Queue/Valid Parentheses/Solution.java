class Solution {
    public boolean isValid(String s) {
        while(s.length()>0)
        {
          int  oldLength=s.length();
          s=s.replace("[]","");
          s=s.replace("{}","");
          s=s.replace("()","");

 if (s.length() == oldLength) {
                return false;
            }
        }
        return true;
        
    }
}