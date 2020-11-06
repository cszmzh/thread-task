public class Kmp {

    private int[] next;
    private String pat;

    /**
     * Calculate the next array in the construction method
     * @param pat pattern string
     */
    public Kmp(String pat) {
        this.pat = pat;
        if(pat.length()==0) {
            next = new int[]{0};
            return;
        }
        next = new int[pat.length()];
        int j = 0, k = -1;
        next[0] = -1;
        while (j < pat.length() - 1) {
            if (k == -1 || pat.charAt(j) == pat.charAt(k)) {
                j++;
                k++;
                next[j] = k;
            } else
                k = next[k];
        }

    }

    /**
     * Find the substring position
     * @param s target string
     * @return
     */
    public int indexOf(String s) {
        if(pat.length()==0) {
            return 0;
        }
        int i = 0, j = 0;

        while (i < s.length() && j < pat.length()) {
            if (j == -1 || s.charAt(i) == pat.charAt(j)) {
                i++;
                j++;
            } else
                j = next[j]; // j goes back
        }
        if (j >= pat.length())
            return (i - pat.length()); // The match is successful, return the position of the substring
        else
            return (-1); // did not find
    }
}