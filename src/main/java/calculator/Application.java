package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        String[] tokens = input.split("[,:]");
        int sum = 0;
        for (String token : tokens) {
            sum += Integer.parseInt(token);
        }
        System.out.println("결과 : " + sum);
    }
}
