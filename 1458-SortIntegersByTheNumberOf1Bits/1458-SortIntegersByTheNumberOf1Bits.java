// Last updated: 11/30/2026, 7:10:36 PM
class Solution {
    public int[] sortByBits(int[] arr) {
        Integer[] newArr = new Integer[arr.length];
        int n=arr.length;
        for(int i=0;i<n;i++){
            newArr[i] = arr[i];
        }
        Arrays.sort(newArr, (a,b)->{
            int countA = Integer.bitCount(a);
            int countB = Integer.bitCount(b);

            if(countA!= countB) return countA-countB;
            else return a-b;
        });

        for(int i=0;i<n;i++){
            arr[i] = newArr[i];
        }
        return arr;
    }
}