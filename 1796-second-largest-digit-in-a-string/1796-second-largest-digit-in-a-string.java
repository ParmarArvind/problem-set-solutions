class Solution {
    public int secondHighest(String s) {
        int max=-1;
        int smax=-1;

        for(int i=0;i<s.length();i++)
        {
            if(s.charAt(i)>='0' && s.charAt(i)<='9' )
            {
                int num=s.charAt(i)-'0';
                if(num>max)
                {   
                    smax=max;
                    max=num;
                }
                else if(num !=max && num>smax) smax=num;        
            }
        }
        return smax;
        
    }
}