import java.util.regex.*;

public class Question9 {

    public static void extractLinks(String html) {

        String regex = "<a\\s+[^>]*href=\"([^\"]*)\"";

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(html);

        while (matcher.find()) {
            System.out.println(matcher.group(1)); // URL only
        }
    }

    public static void main(String[] args) {

        String html = "<a href=\"https://google.com\">Google</a>"
                + "<a href=\"https://leetcode.com/\">OpenAI</a>";

        extractLinks(html);
    }
}