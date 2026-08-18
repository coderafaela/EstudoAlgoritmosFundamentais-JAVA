import java.util.Scanner;

public class AlgFund5 {

    public long fatorial(short n){
        long fator = 1;
        for (short i = 1; i <= n; i++) {
            fator = i * fator;
        }
        return fator;
    }

    public void serieInfinita(){
        System.out.println("Número de termos:");
        Scanner prompt = new Scanner(System.in);
        byte n = prompt.nextByte();
        System.out.println("Valor de x:");
        byte x = prompt.nextByte();
        double termo;
        double s = 0;
        short i = -1;
        var sinal = -1;
        for (var j = 1; j <= n; j++) {
            i += 2;
            sinal = -sinal;
            termo = sinal * Math.pow(x, i) / fatorial(i);
            s = s + termo;
        }
        System.out.println("S = " + s);
    }
}