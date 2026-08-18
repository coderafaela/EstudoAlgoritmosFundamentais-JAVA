public class AlgFund1 {

    public int a = 10,b = 20,aux;

    public void trocarValor(){
        System.out.println("Antes da troca");
        System.out.println("Valor de a: "+a);
        System.out.println("Valor de b: "+b);

        aux = a;
        a = b;
        b = aux;

        System.out.println("Depois da troca");
        System.out.println("Valor de a: "+a);
        System.out.println("Valor de b: "+b);
    }
}