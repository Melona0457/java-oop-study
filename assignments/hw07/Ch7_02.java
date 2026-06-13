import java.util.ArrayList;
import java.util.Scanner;

public class Ch7_02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<Character> list = new ArrayList<>();
        System.out.print("6개의 학점을 빈 칸으로 분리 입력(A/B/C/D/F) >> ");
        for (int i = 0; i < 6; i++) {
            char grade = scanner.next().charAt(0);
            list.add(grade);
        }

        int sum = 0;
        for (int i = 0; i < list.size(); i++) {
            char c = list.get(i);
            switch (c) {
                case 'A':
                    sum += 4;
                    break;
                case 'B':
                    sum += 3;
                    break;
                case 'C':
                    sum += 2;
                    break;
                case 'D':
                    sum += 1;
                    break;
                case 'F':
                    sum += 0;
                    break;
            }
        }

        double average = (double) sum/list.size();
        System.out.println(average);
    }
}
