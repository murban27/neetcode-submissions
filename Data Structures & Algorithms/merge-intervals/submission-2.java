class Solution {
    public int[][] merge(int[][] intervals) {
           Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
       var c=intervals;
       List<int[]>solution=new ArrayList<>();
       solution.add(intervals[0]);
        for(int i=1;i<intervals.length;i++)
        {       int[] last = solution.get(solution.size() - 1);

            if (last[1] >= intervals[i][0]) {
                last[1] = Math.max(last[1], intervals[i][1]);
            } else {
                solution.add(intervals[i]);
            }
        }
        return solution.toArray(new int[0][0]);
}
}
