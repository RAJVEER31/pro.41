import java.util.Scanner;

public class CountOccurrences {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String P = sc.nextLine();
        String T = sc.nextLine();
        int count = 0;
        int index = 0;
        while ((index = T.indexOf(P, index)) != -1) {
            count++;
            index += 1;
        }
        System.out.println(count);
    }
}