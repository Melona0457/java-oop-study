public class ch3_12 {
    public static void main(String[] args) {
        int sum = 0;
        for (String arg : args) {
            try {
                int num = Integer.parseInt(arg);
                sum += num;
            } catch (NumberFormatException e) {
                continue;
            }
        }
        System.out.print(sum);
    }
}
