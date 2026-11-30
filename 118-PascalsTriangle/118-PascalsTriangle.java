// Last updated: 11/30/2026, 7:14:13 PM
class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> pascalTri = new ArrayList<>();

        if(numRows==0) return pascalTri;
        pascalTri.add(new ArrayList<>());
        pascalTri.get(0).add(1);

        for(int i=1;i<numRows;i++){
            List<Integer> row = new ArrayList<>();
            List<Integer> prevRow = pascalTri.get(i-1);

            row.add(1);

            for(int j=1;j<i;j++){
                row.add(prevRow.get(j)+prevRow.get(j-1));
            }
            row.add(1);
            pascalTri.add(row);
        }

        return pascalTri;
    }
}