public class string {
    public static void main (String[] args) {

        String s = "Don't trouble the trouble, if you trouble the trouble, trouble troubles you.";
        int count = 0;
        for(int i = 0; i < wow.length(); i++) {
            if (s.charAt(i) != 'e' && s.charAt(i) != 't') {
                count++;
            }
        }
        System.out.println("No. of non - 'e' letters in this sentence is: " + count);
    }
}
