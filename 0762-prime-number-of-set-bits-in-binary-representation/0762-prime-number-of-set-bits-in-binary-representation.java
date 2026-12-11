class Solution {
    public int countPrimeSetBits(int left, int right) {
     int count=0;
       for(int i=left;i<=right;i++){
        int bits=Integer.bitCount(i);
        boolean prime=true;
        if(bits<2){
            prime=false;
        }
        for(int j=2;j<bits;j++){
            if(bits%j==0)
            {
                prime=false;
            break;
            }
        }
        if(prime){
        count++;
       } 

       }
       return count;
       
    }
}