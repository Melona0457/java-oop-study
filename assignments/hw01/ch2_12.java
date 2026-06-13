import java.util.Scanner;

public class ch2_12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("연산 >> ");
        int in1 = scanner.nextInt();
        String a = scanner.next();
        int in2 = scanner.nextInt();

        int res = 0;
        switch (a) {
            case "+" -> res = in1 + in2;
            case "-" -> res = in1 - in2;
            case "*" -> res = in1 * in2;
            case "/" -> {
                if (in2 == 0.0) {
                    System.out.println("0으로 나눌 수 없습니다.");
                    scanner.close();
                    return;
                } else res = in1 / in2;
            }
        }

        System.out.println(in1 + a + in2 + "의 계산 결과는 " + res);
        scanner.close();
    }
}