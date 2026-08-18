import java.util.Scanner;

public class AlgFund6 {

    public void fibonacci()
    {
        System.out.println("Número de termos:");
        Scanner prompt = new Scanner(System.in);
        int n = prompt.nextInt();
        int a = 0;
        int b = 1;
        int i = 2;
        int c;

        if (n == 1) {
            System.out.println(a);
        } else {
            System.out.println(a + ", " + b);
        }

        while (i < n) {
            i = i + 1;
            c = a + b;
            System.out.println(", " + c);
            a = b;
            b = c;
        }

    }
}
