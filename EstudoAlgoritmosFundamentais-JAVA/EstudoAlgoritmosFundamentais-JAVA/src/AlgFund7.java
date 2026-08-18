import java.util.Scanner;

public class AlgFund7 {

    public void inversao()
    {
        System.out.println("Número:");
        Scanner prompt = new Scanner(System.in);
        int n = prompt.nextInt();
        int invertido = 0;
        int d;
        while (n > 0) {
            d = n % 10;
            invertido = invertido * 10 + d;
            n = n / 10;
        }
        System.out.println("Número invertido: " + invertido);
    }
}
