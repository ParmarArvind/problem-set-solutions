class Solution {
    public String replaceDigits(String s) {
        StringBuilder s1=new StringBuilder();
        s1.append(s.charAt(0));
        for(int i=1;i<s.length();i+=2)
        {
            int asciiValue=s.charAt(i)-'0' + s.charAt(i-1)-'a' +97;
            s1.append( (char)asciiValue);
            if(i<s.length()-1) s1.append(s.charAt(i+1));
        }

        return s1.toString();
    }
}