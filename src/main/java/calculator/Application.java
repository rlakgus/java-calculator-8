package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        if (input.isEmpty()) {
            System.out.println("결과 : 0");
            return;
        }

        String delimiterRegex = "[,:]";
        String numbers = input;

        if (input.startsWith("//")) {
            int end = input.indexOf("\\n");
            String custom = input.substring(2, end);
            numbers = input.substring(end + 2);
            delimiterRegex = "[,:]|" + Pattern.quote(custom);
        }

        String[] tokens = numbers.split(delimiterRegex, -1);
        int sum = 0;
        for (String token : tokens) {
            int number;
            try {
                number = Integer.parseInt(token);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("정수가 아닌 값이 있습니다: " + token);
            }

            if (number < 0) {
                throw new IllegalArgumentException("음수는 입력할 수 없습니다: " + token);
            }
            sum += number;
            }


        System.out.println("결과 : " + sum);
    }
}
