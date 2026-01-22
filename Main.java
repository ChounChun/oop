import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int index = 1;

        while (sc.hasNextInt()) {
            int n = sc.nextInt();

            ArrayList<Integer> perfects = new ArrayList<>();

            for (int i = 2; i < n; i++) {
                int sum = 1;
                int sqrt = (int) Math.sqrt(i);

                for (int j = 2; j <= sqrt; j++) {
                    if (i % j == 0) {
                        sum += j;
                        int other = i / j;
                        if (other != j) {
                            sum += other;
                        }
                    }
                }

                if (sum == i && i != 1) {
                    perfects.add(i);
                }
            }


            System.out.print(index + " ");
            System.out.print(perfects.size() + ",");
            System.out.print("[");

            for (int i = 0; i < perfects.size(); i++) {
                System.out.print(perfects.get(i));
                if (i < perfects.size() - 1) {
                    System.out.print(",");
                }
            }

            System.out.println("]");
            index++;
        }
    }
}