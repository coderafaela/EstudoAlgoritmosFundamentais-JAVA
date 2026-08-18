import java.util.Scanner;

public class AlgFund4 {

    public void fatorial(){
        System.out.println("Número:");
        Scanner prompt = new Scanner(System.in);
        byte n = prompt.nextByte();
        long fator = 1;
        for (byte i = 1; i <= n; i++) {
            fator = i * fator;
        }
        System.out.println("Fatorial = " + fator);
    }
}