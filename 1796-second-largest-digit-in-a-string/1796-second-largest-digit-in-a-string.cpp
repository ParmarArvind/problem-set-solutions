class Solution {
public:
    int secondHighest(string s) {
        int max=-1;
        int smax=-1;

        for(int i=0;i<s.size();i++)
        {
            if(s[i]>='0' && s[i]<='9' )
            {
                int num=s[i]-'0';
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
};