import java.util.Scanner;

public class AlgFund8 {

    public void conversaoBase ()
    {
        System.out.println("Número:");
        Scanner prompt = new Scanner(System.in);
        int n = prompt.nextInt();
        int q = n;
        int resto[] = new int[100];
        int i = 0;
        while (q > 0)
        {
            resto[i] = q % 2;
            i++;
            q = (int) Math.floor(q/2);
        }
