class Solution {
    public int fib(int n) {
        int a=0,b=1,t=0;
        if(n==0)
        return a;
        else if(n==1)
        return b;
        else{
            for(int i=2;i<=n;i++){
                t=a+b;
                a=b;
                b=t;
            }
        }
        return t;
        
    }
}