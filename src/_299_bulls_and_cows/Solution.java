package _299_bulls_and_cows;

/**
 * Hashing: If same character at same position then it's a bull, otherwise in the frequency count if secret is
 * encountering negative that's a cow or if guess is encountering positive that's a cow
 * Time: O(N)
 * Space: O(1)
 */
class Solution {
    public String getHint(String secret, String guess) {
        int n = secret.length();
        int[] count = new int[10];

        int bulls = 0;
        int cows = 0;

        for (int i = 0; i < n; i++) {
            char sCh = secret.charAt(i);
            char gCh = guess.charAt(i);

            if (sCh == gCh) bulls++;
            else {
                int s = sCh - '0';
                int g = gCh - '0';

                if (count[s] < 0) {
                    cows++;
                }
                count[s]++;

                if (count[g] > 0) {
                    cows++;
                }
                count[g]--;
            }
        }

        return bulls + "A" + cows + "B";
    }
}
