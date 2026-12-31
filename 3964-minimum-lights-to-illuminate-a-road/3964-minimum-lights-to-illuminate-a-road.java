class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] c = new int[n+1];
        boolean[] bi = new boolean[n];
        for(int i=0;i<n;i++){
            int x = lights[i];
            if(x > 0){
                int l = Math.max(0,i-x);
                int r = Math.min(n-1,i+x);
                c[l]++;
                c[r+1]--;
            }
        }
        int k = 0;
        for(int i=0;i<n;i++){
            k += c[i];
            bi[i] = (k > 0);
        }
        int a = 0,i=0;
        while(i < n){
            if(bi[i]){
                i++;
                continue;
            }
            int p = Math.min(n-1,i+1);
            int l = Math.max(0,p-1);
            int r = Math.min(n-1,p+1);
            for(int j=l;j<=r;j++) bi[j] = true;
            a++;
            i = r + 1;
        }
        return a;
    }
}