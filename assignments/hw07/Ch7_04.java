import java.util.Scanner;
import java.util.Vector;

public class Ch7_04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Vector<Integer> stack = new Vector<>();
        while (true) {
            System.out.print("강수량 입력 (0 입력시 종료) >> ");
            int a = scanner.nextInt();

            if (a == 0)
                break;
            stack.add(a);
            int sum = 0;
            int average = 0;
            for (int i = 0; i < stack.size(); i++) {
                System.out.print(stack.get(i) + " ");
                sum += stack.get(i);
            }
            System.out.println();
            average = sum / stack.size();
            System.out.println("현재 평균 " + average);
        }
    }
}
