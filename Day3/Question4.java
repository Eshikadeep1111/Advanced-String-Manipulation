public class Question4 {

    public static String compress(String str) {

        StringBuilder result = new StringBuilder();

        int count = 1;

        for (int i = 1; i < str.length(); i++) {

            if (str.charAt(i) == str.charAt(i - 1)) {
                count++;
            } else {

                result.append(str.charAt(i - 1));
                result.append(count);
                count = 1;
            }
        }
        result.append(str.charAt(str.length() - 1));
        result.append(count);

        if (result.length() < str.length()) {
            return result.toString();
        } else {
            return str;
        }
    }

    public static void main(String[] args) {
        System.out.println(compress("aabcccccaaa")); // a2b1c5a3
    }
}