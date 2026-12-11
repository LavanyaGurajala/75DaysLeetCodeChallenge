class Solution {
    public int countDigits(int num) {
int count=0;
int temp=num;
int original=num;
while(temp!=0){
    int digit=temp%10;
    
    if(original%digit==0){
        count++;
    }
    temp=temp/10;
}
return count;
        
    }
}