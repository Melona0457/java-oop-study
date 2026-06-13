import java.util.Scanner;

public class ch3_04 {
    public static void main(String[] args) {

        System.out.print("소문자 알파벳 하나를 입력하시오 >> ");
        Scanner scanner = new Scanner(System.in);

        String s = scanner.next();
        char c = s.charAt(0);

        for (int i = 0; i <= c - 'a'; i++) {
            for (char arr = 'a'; arr <= c - i; arr++) {
                System.out.print(arr);
            }
            System.out.println(" ");
        }
    }
}
