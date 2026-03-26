import java.util.regex.Pattern;

public class Question7{

    public static boolean isValid(String password) {

        String regex = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%&]).{8,}$";

        Pattern pattern = Pattern.compile(regex);

        return pattern.matcher(password).matches();
    }

    public static void main(String[] args) {
        System.out.println(isValid("Abc@1234")); // true
    }
}