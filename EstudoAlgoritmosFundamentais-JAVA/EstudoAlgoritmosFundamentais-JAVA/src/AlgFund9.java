import java.util.Scanner;

public class AlgFund9 {
    public void conversaoCaractere()
    {
        System.out.println("Número:");
        Scanner prompt = new Scanner(System.in);
        String numero = prompt.next();
        int n = numero.length();
        int decimal = 0;
        int base = 48;
        int digito;

        for (int i = 0; i < n; i++) {
            digito = numero.charAt(i) - base;
            decimal = decimal * 10 + digito;
        }
        System.out.println("Formato decimal: " + decimal);
    }
}
