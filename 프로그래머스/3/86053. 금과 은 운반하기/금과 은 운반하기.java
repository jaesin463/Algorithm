class Solution {
    public long solution(int a, int b, int[] g, int[] s, int[] w, int[] t) {
        long min = 0L;
        long max = 2000000000L * 200000L;
        long mid;
        
        while(min + 1 < max) {
            mid = (min + max) / 2;
            
            if(isPossible(mid, a, b, g, s, w, t)) max = mid;
            else min = mid;
        }
        
        return max;
    }
    
    public boolean isPossible(long time, int a, int b, int[] g, int[] s, int[] w, int[] t) {
        int n = g.length;
        
        long totalG = 0L;
        long totalS = 0L;
        long totalL = 0L;
        
        long maxG, maxS, maxL;
        
        long cnt;
        
        for(int i = 0; i < n; i++) {
            cnt = time / (t[i] * 2L);
            if(time % (t[i] * 2L) >= t[i]) cnt++;
            
            maxG = Math.min(w[i] * cnt, g[i]);
            maxS = Math.min(w[i] * cnt, s[i]);
            maxL = Math.min(w[i] * cnt, g[i] + s[i]);
            
            totalG += maxG;
            totalS += maxS;
            totalL += maxL;
        }
        
        if(totalG < a || totalS < b) return false;
        if(totalL < a + b) return false;
        return true;
    }
}