import java.util.Scanner;

public class CH4_12 {
    public static void main(String[] args) {
        System.out.println("명품콘서트홀 예약 시스템입니다.");
        Management m = new Management();
        m.Do();
    }
}

class Seat {
    private String seat[];

    public Seat() {
        seat = new String[10];
        for(int i = 0; i < seat.length; i++) {
            seat[i] = "---";
        }
    }

    public void Show() {
        for(int i = 0; i < seat.length; i++) {
            System.out.print(seat[i] + " ");
        }
        System.out.println("");
    }

    public void Set(String name, int num) {
        seat[num-1] = name;
    }

    public boolean reSet(String name) {
        for(int i = 0; i < seat.length; i++) {
            if(name.equals(seat[i])) {
                seat[i] = "---";
                return true;
            }
        }
        return false;
    }
}

class Management {
    Scanner scanner = new Scanner(System.in);
    private Seat seats[];
    private String seatGrade[] = {"S", "A", "B"};

    public Management() {
        seats = new Seat[3];
        for(int i = 0; i < seats.length; i++) {
            seats[i] = new Seat();
        }
    }

    public void Do() {
        int option;
        while (true) {
            System.out.print("예약:1, 조회:2, 취소:3, 끝내기:4 >> ");
            option = scanner.nextInt();

            switch (option) {
                case 1 :
                    Reserve();
                    break;
                case 2 :
                    Check();
                    break;
                case 3 :
                    Cancel();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("잘못된 입력입니다.");
            }
        }
    }

    public void Reserve() {
        System.out.print("좌석구분 S(1), A(2), B(3) >> ");
        int grade = scanner.nextInt();
        System.out.print(seatGrade[grade - 1] + " >> ");
        seats[grade - 1].Show();

        System.out.print("이름 >> ");
        String name = scanner.next();
        System.out.print("번호 >> ");
        int where = scanner.nextInt();
        seats[grade - 1].Set(name, where);
    }

    public void Check() {
        for(int i = 0; i < seats.length; i++) {
            System.out.print(seatGrade[i] + " >> ");
            seats[i].Show();
        }
        System.out.println("<<조회를 완료하였습니다.>>");
    }

    public void Cancel() {
        System.out.print("좌석 S(1), A(2), B(3) >> ");
        int grade = scanner.nextInt();
        System.out.print(seatGrade[grade - 1] + " >> ");
        seats[grade - 1].Show();

        System.out.print("이름 >> ");
        String name = scanner.next();

        boolean result = seats[grade - 1].reSet(name);
        if(result == true) {
            System.out.println("<<취소를 완료하였습니다.>>");
        }
        else
            System.out.println("<<없는 정보입니다.>>");
    }
}