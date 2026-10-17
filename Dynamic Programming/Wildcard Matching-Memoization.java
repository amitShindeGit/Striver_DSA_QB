class Solution {
    private boolean checkIfMatch(int i, String s, int j, String p, Boolean[][] dp){
        // Base case
        if(i < 0 && j < 0) return true;
        if(j < 0 && i >= 0) return false;
        if(i < 0 && j >= 0){
            for(int k=0; k<=j; k++){
                if(p.charAt(k) != '*') return false;
            }

            return true;
        }

        // Memoization check
        if (dp[i][j] != null) {
            return dp[i][j];
        }


        if(s.charAt(i) == p.charAt(j) || p.charAt(j) == '?'){
            return dp[i][j] = checkIfMatch(i-1, s, j-1, p, dp);
        }

        if(p.charAt(j) == '*'){
            return dp[i][j] = checkIfMatch(i, s, j-1, p, dp) || checkIfMatch(i-1, s, j, p, dp);
        }

        return dp[i][j] = false;
    }

    public boolean isMatch(String s, String p) {
        int n = s.length();
        int m = p.length();
        Boolean[][] dp = new Boolean[s.length()][p.length()];

        boolean ans = checkIfMatch(n-1,s, m-1,p, dp);

        return ans;
    }
}