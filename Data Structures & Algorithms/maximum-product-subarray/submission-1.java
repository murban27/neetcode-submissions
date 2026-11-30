class Solution {
    public int maxProduct(int[] ints) {
        
        int mathMax=ints[0];
        int minmax=ints[0];
        int currentrecord=ints[0];
        for(int i=1;i<ints.length;i++)
        {
            int number=ints[i];
            int currentmin=minmax;
            int currentmax=mathMax;
            mathMax=Math.max(number,Math.max(currentmax*number,currentmin*number));
            minmax=Math.min(number,Math.min(currentmax*number,currentmin*number));
            currentrecord=Math.max(currentrecord,Math.max(mathMax,minmax));

        }
        return currentrecord;
    }
}
