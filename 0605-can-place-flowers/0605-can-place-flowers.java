class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        int count=0;
        for(int i=0;i<flowerbed.length;i++){
            if(flowerbed[i]==0 && check(flowerbed,i)){
                count++;
                flowerbed[i]=1;
            }
        }
        return count>=n;
    }
    static boolean check(int[] arr,int i){
        boolean left= i==0 || arr[i-1]==0;
        boolean right= i==arr.length-1 || arr[i+1]==0;
        return left&right;
    }
}