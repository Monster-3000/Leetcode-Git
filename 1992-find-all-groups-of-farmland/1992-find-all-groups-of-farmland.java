class Solution {
    public int[][] findFarmland(int[][] land) {
        ArrayList<int[]> sol = new ArrayList<>();
        int row = land.length;
        int col = land[0].length;
        int count = 0;
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(land[i][j]==1){
                    int r1 = i;
                    int c1 = j;
                    int r2=i;
                    int c2=j;
                    for(int m = c1;m<col && land[i][m]==1;m++){
                        c2=m;
                    }
                    for(int n = r1;n<row && land[n][j]==1;n++){
                        r2=n;
                    }
                    sol.add(new int[]{r1,c1,r2,c2});
                    for(int a = r1; a <= r2; a++){
                        for(int b = c1; b <= c2; b++){
                            land[a][b] = 0;
                        }
                    }
                }
            }
        }
        return sol.toArray(new int[sol.size()][]);

    }
}