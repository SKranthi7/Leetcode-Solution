class Solution {

    public int minLights(int[] lights) {
        int [] a=new int[lights.length+1];
        int n=lights.length;
        int c=0;
        for(int i=0;i<n;i++){
            if(lights[i]>0){
                int start=Math.max(0,i-lights[i]);
                int end=Math.min(n-1,i+lights[i]);
                a[start]++;

                a[end+1]--;
            }
           
        }
        boolean[] visit=new boolean[n];
        int cr=0;
        for(int i=0;i<n;i++){
            cr+=a[i];
            visit[i]=cr>0;
        }
        for(int i=0;i<n;i++){
            if(!visit[i]){
                int b=Math.min(i+1,n-1);
                int start=Math.max(0,b-1);
                int end=Math.min(n-1,b+1);
                for(int j=start;j<=end;j++){
                    visit[j]=true; 
                }
                c++;
            }
        }
        return c;
    }
}