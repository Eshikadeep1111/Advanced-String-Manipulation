public class Question1 {
    public static boolean isAnagram(String s1, String s2) {

        if (s1.length() != s2.length()) {
            return false;
        }

        int[] arr = new int[26];

        for(int i =0; i< s1.length();i++){
            arr[s1.charAt(i) - 'a']++;
            arr[s2.charAt(i) - 'a']--;
        }
        for(int check : arr){
            if(check != 0)
                return false;
        }
        return true;

    }

    public static void main(String[] args) {
        System.out.println(isAnagram("listen", "silent")); // true
    }
}