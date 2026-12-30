class Solution {
    boolean ans=false;
    int[] x={-1,0,0,1};
    int[] y={0,-1,1,0};
    void solve(char[][] board,int n,int m,String word,int i,int j,int idx){
        if(idx==word.length()){
            ans=true;
            return;
        }
        char temp=board[i][j];
        board[i][j]='#';
        for(int p=0;p<4;p++){
            int newx=i+x[p];
            int newy=j+y[p];
            if((newx<n)&&(newy<m)&&(newx>=0)&&(newy>=0)){
                if(word.charAt(idx)==board[newx][newy]){
                    solve(board,n,m,word,newx,newy,idx+1);
                }
            }
        }
        board[i][j]=temp;
        
    }
    public boolean exist(char[][] board, String word) {
        ans=false;
        int n=board.length;
        int m=board[0].length;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(word.charAt(0)==board[i][j]){
                    solve(board,n,m,word,i,j,1);
                }
            }
        }
        return ans;
    }
}