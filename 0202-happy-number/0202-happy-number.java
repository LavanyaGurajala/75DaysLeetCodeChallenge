class Solution {
    public boolean isHappy(int n) {
        HashSet<Integer>hs=new HashSet<>();
        
        int temp=n;
        
        while(temp!=1&&!hs.contains(temp)){
            int sum=0;
             hs.add(temp);
            while(temp>0){
                int digit=temp%10;
                sum+=digit*digit;
                temp=temp/10;
            }
           
            temp=sum;
            
        }
        return temp==1;
            
    }
}