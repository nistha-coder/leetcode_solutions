class Solution {
    public long lcm(long a,long b){
        long m=a;
        long n=b;
        while(a!=0){
            if(a>b){
                long temp = a;
                a=b;
                b=temp;
            }
            long x= b%a;
            b=a;
            a=x;
           
        }
        return ((n*m)/b);
    }
    public int func(int mid, int a,int b,int c){
        long A=lcm(a,b);
        long B= lcm(b,c);
        long C= lcm(a,c);
        long total = lcm(a,lcm(b,c));
        return (int)((mid/a)+(mid/b)+(mid/c)-(mid/A)-(mid/B)-(mid/C)+(mid/total));
    }
    public int nthUglyNumber(int n, int a, int b, int c) {
        int i=1;
        int j=2000000000;
        int ans=0;
        while(i<=j){
            int mid = i+((j-i)/2);
            int count= func(mid,a,b,c);
            if(count==n){ans=mid;}
            if(count>=n)j=mid-1;
            else i=mid+1; 
        }
        return ans;
    }
}