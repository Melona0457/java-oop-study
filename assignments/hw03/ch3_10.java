public class ch3_10 {
    public static void main(String[] args) {

        int[][] arr = new int[4][4];
        int countNumber = 0;

        while (countNumber < 10) {
            int x = (int)(Math.random() * 4);
            int y = (int)(Math.random() * 4);

            if (arr[x][y] == 0) {
                arr[x][y] = (int)(Math.random() * 10 + 1);
                countNumber += 1;
            }
        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                System.out.print(arr[i][j] + "\t");
            }
            System.out.println(" ");
        }
    }
}
