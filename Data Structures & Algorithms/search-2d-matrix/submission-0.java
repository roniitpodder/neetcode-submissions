class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int n=matrix[0].length;
        int l=0;
        int r=matrix.length*n-1;
        while(l<=r){
            int m=l+(r-l)/2;
            int row=m/n;
            int col=m%n;
            if(matrix[row][col]==target) return true;
            else if(matrix[row][col]>target) r=m-1;
            else l=m+1;
        }
        return false;
    }
}
