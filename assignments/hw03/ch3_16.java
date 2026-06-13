import java.util.Scanner;

public class ch3_16 {
    public static void main(String[] args) {
        Scanner peo = new Scanner(System.in);
        String[] str = {"가위", "바위", "보"};
        System.out.println("컴퓨터와 가위 바위 보 게임을 합니다.");

        while (true) {
            System.out.print("가위 바위 보! >> ");
            String input = peo.nextLine();

            int ran = (int) (Math.random() * 3);

            if (input.equals("그만")) {
                System.out.println("게임을 종료합니다...");
                break;
            } else if (str[ran].equals("가위")) {
                if (input.equals("가위"))
                    System.out.print("사용자 = " + input + " 컴퓨터 = " + str[ran] + ", 비겼습니다.\n");
                else if (input.equals("바위"))
                    System.out.print("사용자 = " + input + " 컴퓨터 = " + str[ran] + ", 이겼습니다.\n");
                else
                    System.out.print("사용자 = " + input + " 컴퓨터 = " + str[ran] + ", 졌습니다.\n");

            } else if (str[ran].equals("바위")) {
                if (input.equals("바위"))
                    System.out.print("사용자 = " + input + " 컴퓨터 = " + str[ran] + ", 비겼습니다.\n");
                else if (input.equals("보"))
                    System.out.print("사용자 = " + input + " 컴퓨터 = " + str[ran] + ", 이겼습니다.\n");
                else
                    System.out.print("사용자 = " + input + " 컴퓨터 = " + str[ran] + ", 졌습니다.\n");
            } else {
                if (input.equals("보"))
                    System.out.print("사용자 = " + input + " 컴퓨터 = " + str[ran] + ", 비겼습니다.\n");
                else if (input.equals("가위"))
                    System.out.print("사용자 = " + input + " 컴퓨터 = " + str[ran] + ", 이겼습니다.\n");
                else
                    System.out.print("사용자 = " + input + " 컴퓨터 = " + str[ran] + ", 졌습니다.\n");
            }
        }
    }
}