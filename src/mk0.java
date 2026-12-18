import java.util.*;


public class mk0 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            if (x < 0) x = 0;
            list.add(x);
        }

        for (int x : list) {
            System.out.print(x + " ");
        }
    }
}