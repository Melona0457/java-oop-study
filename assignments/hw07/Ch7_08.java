import java.util.HashMap;
import java.util.Iterator;
import java.util.Scanner;
import java.util.Set;

public class Ch7_08 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("** 포인트 관리 프로그램입니다. **");
        HashMap<String, Integer> pointsMap = new HashMap<>();
        while (true) {
            System.out.print("이름과 포인트 입력 >> ");
            String personName = scanner.next();
            if (personName.equals("그만")) break;
            int points = scanner.nextInt();
            if (pointsMap.get(personName) == null) {
                pointsMap.put(personName, points);
            } else {
                pointsMap.put(personName, points + pointsMap.get(personName));
            }
            Set<String> names = pointsMap.keySet();
            Iterator<String> iterator = names.iterator();
            while (iterator.hasNext()){
                String currentName = iterator.next();
                System.out.print("(" + currentName + "," + pointsMap.get(currentName) + ")");
            }
            System.out.println();
        }
    }
}