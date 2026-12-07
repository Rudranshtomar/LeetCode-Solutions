class Solution {
    public boolean isPalindrome(int x) 
    {
        // int rem=0;
        // int rev=0;
        // int p=x;
        // if(p<0) return false;
        // while(x!=0){
        //     rem=x%10;
        //     if(rev>Integer.MAX_VALUE/10 || rev<Integer.MIN_VALUE/10) return false;
        //     rev=rev*10+rem;
        //     x=x/10;
        // }
        // if(p==rev) return true;
        // else return false;
        if(x<0) return false;
        int rem=0;
        int rev=0;
        int p=x;
        while(x>0){
            rem=x%10;
            rev=rev*10+rem;
            x=x/10;
        }
        return rev==p;
    }
}