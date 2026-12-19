class Solution {
    public boolean checkIfExist(int[] arr) {
        HashSet<Integer> uq=new HashSet<>();
        for(int num:arr){
            boolean isDuq=uq.contains(num*2);
            boolean isDiv=uq.contains(num/2);
            if(isDuq || num%2==0 && isDiv){
                return true;
            }
            uq.add(num);
        }
        return false;
    }
}