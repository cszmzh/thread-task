public class FindStr {
    public static boolean match(String str1, String str2){
        boolean found = false;
        int max = str1.length() - str2.length();
        test:
        for(int i=0;i<=max;++i) {
            int n = str2.length();
            int j=i;
            int k=0;
            while(n--!=0) {
                if(str1.charAt(j++)!=str2.charAt(k++)) {
                    continue test;
                }
            }
            found = true;
            break test;
        }
        return found;
    }
}
