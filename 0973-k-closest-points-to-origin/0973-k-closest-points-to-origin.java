class Solution {
    public int[][] kClosest(int[][] points, int k) {
        HashMap<Integer,Integer> hmap = new HashMap<>();
        for(int i =0;i<points.length;i++){
            int x = points[i][0];
            int y = points[i][1];
            int dist = x*x +y*y;
            hmap.put(i,dist);
        }
        List<Integer> ls = new ArrayList<>(hmap.keySet());
        Collections.sort(ls,(a,b)->hmap.get(a)-hmap.get(b));

        int[][] ans = new int[k][2];
        for(int i =0;i<k;i++){
            int index = ls.get(i);
            ans[i]= points[index];
        }
        return ans;

    }
}