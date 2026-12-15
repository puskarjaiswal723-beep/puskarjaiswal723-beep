
class Solution {
    public int[][] findFarmland(int[][] land) {

        int m = land.length;
        int n = land[0].length;
        HashSet<String> set=new HashSet<>();
        List<int[]> ans = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1) {
                    String str=i+"%"+j;
                    int bottom = i;
                    int right = j;

                    while (bottom + 1 < m &&
                           land[bottom + 1][j] == 1) {
                        bottom++;
                    }

                    while (right + 1 < n &&
                           land[i][right + 1] == 1) {
                        right++;
                    }
                    for(int k=i;k<=bottom;k++){
                        for(int h=j;h<=right;h++){
                            land[k][h]=0;
                        }
                    }
                    ans.add(new int[]{i, j, bottom, right});
                }
            }
        }

        return ans.toArray(new int[ans.size()][]);
    }
}
