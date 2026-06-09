import java.util.*;

public class A1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr = sc.nextInt();
        int n[] = new int[arr];
        for (int i = 0; i < n.length; i++) {
            n[i] = sc.nextInt();
        }
        for (int i = 0; i < n.length - 1; i++) {
            int min_index = i;
            int val=n[i];
            for (int j = i + 1; j < n.length; j++) {
                if (n[i]>n[j]) {
                    min_index = j;
                }
            }
            int temp = n[i];
            n[i] = n[min_index];
            n[min_index] = temp;
        }
        for (int i = 0; i < n.length; i++) {
            System.out.print(n[i] + " ");
        }
    }
}