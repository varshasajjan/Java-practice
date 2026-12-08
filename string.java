public class string {
    public static void main (String[] args) {

        String wow = "habibiiiiiiii";
        int count = 0;
        for(int i = 0; i < wow.length(); i++) {
            if (wow.charAt(i) != 'i') {
                count++;
            }
        }
        System.out.println("No. of non - 'i' letters in this sentence is: " + count);
    }
}