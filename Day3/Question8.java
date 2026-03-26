import java.util.regex.Pattern;

public class Question8 {

    public static boolean isValidIP(String ip) {

        String regex = "^((25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)\\.){3}"
                + "(25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)$";

        Pattern pattern = Pattern.compile(regex);

        return pattern.matcher(ip).matches();
    }

    public static void main(String[] args) {
        System.out.println(isValidIP("192.168.1.1")); // true
    }
}