import java.util.Arrays;

class Solution {
    public static int ninjaTraining(int[][] matrix) {
        int [][] vis= new int[matrix.length][matrix[0].length];
        int h = ninja(matrix, matrix.length - 1,2,-1,vis);
        //int [][] vis= new int[matrix.length][matrix[0].length];
        return h;
    }

    public static int ninja(int[][] matrix, int i,int j,int s,int [][] vis) {
        if(i==-1){
            return 0;
        }

        if(s>0 && vis[i][s]!=0){
            return vis[i][s];
        }
        int y=0;
        for (int r = 2; r >= 0; r--) {
            if(s==r) continue;
            y=Math.max(ninja(matrix,i-1,r,r,vis)+matrix[i][r],y);
        }
        vis[i][j]=y;
        return y;
    }

    public static void main(String[] args) {
        int[][] matrix = {
                {70, 40, 10},
                {180, 20, 5},
                {200, 60, 30}
        };
        int y=ninjaTraining(matrix);
        System.out.println(y);
    }
}
