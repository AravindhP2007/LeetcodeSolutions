class Solution {
    public boolean backspaceCompare(String s, String t) {
        int l1= s.length();
        int l2 = t.length();
        char arr1[] = new char[l1];
        char arr2[] = new char[l2];
        int m=0,n=0;
        for (int i=0; i<l1;i++){
            char c = s.charAt(i);
            if(c == '#'){
                if(m>0)
                    m--;
            }
            else{
                arr1[m] = c;
                m++;
            }
        }
        for (int i=0; i<l2;i++){
            char d = t.charAt(i);
            if(d =='#'){
                if(n>0)
                    n--;
            }
            else{
                arr2[n] = d;
                n++;
            } 
        }
        if (m != n)
            return false;
        for (int i=0;i<m;i++){
            if (arr1[i]!=arr2[i])
                return false;
        }
        return true;
    }
}