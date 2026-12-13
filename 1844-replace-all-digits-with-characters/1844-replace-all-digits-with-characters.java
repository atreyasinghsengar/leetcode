class Solution {
    public String replaceDigits(String s) {
        int[] arr=new int[26];
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++)
        {
            if(Character.isDigit(s.charAt(i)))
            {
                sb.append((char)((int)s.charAt(i-1)+(int)s.charAt(i)-'0'));
            }
            else
            {
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
    }
}