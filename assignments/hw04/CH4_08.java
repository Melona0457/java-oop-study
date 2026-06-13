import java.util.*;

public class CH4_08 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String name;
        String phone;

        System.out.print("인원수>>");
        int num = Integer.parseInt(scanner.nextLine());
        Phone arr[] = new Phone[num];

        for(int i = 0; i < num; i++) {
            System.out.print("이름과 전화번호 (이름과 번호는 빈 칸 없이 입력)>>");
            name = scanner.next();
            phone = scanner.next();
            arr[i] = new Phone(name, phone);
        }
        System.out.println("저장되었습니다...");

        boolean state = false;
        while (true) {
            System.out.print("검색할 이름>>");
            name = scanner.next();

            if (name.equals("그만"))
                break;

            for(int i = 0; i < num; i++) {
                if (name.equals(arr[i].getName())) {
                    System.out.println(name+"의 번호는 "+arr[i].getPhone()+" 입니다");
                    state = true;
                }
            }
            if (state == false)
                System.out.println(name+" 이 없습니다.");
        }
    }
}

class Phone {
    private String name;
    private String phone;

    public Phone(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }
}