import java.util.Scanner;

public class CH4_10 {
    public static void main(String[] args) {
        System.out.println("한영 단어 검색 프로그램입니다.");
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("한글 단어?");
            String word = scanner.nextLine();
            if(word.equals("그만"))
                break;
            System.out.println(Dictionary.Kor2Eng(word));
        }
    }

}

class Dictionary {
    private static String[] kor = {"사랑", "아기", "돈", "미래", "희망"};
    private static String[] eng = {"love", "baby", "money", "future", "hope"};

    public static String Kor2Eng(String word) {
        for (int i = 0; i < kor.length; i++) {
            if (kor[i].equals(word)) {
                return word + "은 " + eng[i];
            }
        }
        return word + "는 저희 사전에 없습니다.";
    }
}
