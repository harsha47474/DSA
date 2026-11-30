// Last updated: 11/30/2026, 7:07:55 PM
class Solution {
    public int minQueenMoves(int[] source, int[] target) {
        if(target[0] == source[0] && target[1] == source[1]) return 0;
        if(target[0] == source[0] || target[1] == source[1]) return 1;
        if(source[0] + source[1] == target[0] + target[1] || 
           source[0] - source[1] == target[0] - target[1]) return 1;
        return 2;
    }
}