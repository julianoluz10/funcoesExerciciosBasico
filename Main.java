//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    //Metodo sem retorno
    public  static  void  saudacao(){
        System.out.println("Bem Vindo(a) o programa!");
    }

    public static int dobro(int a ){
        return 2*a;

    }
    public  static  double dividir(double b, double c){
        return b/c;
    }
    public static void main(String[] args) {
        saudacao();
        int resultado = dobro(8);
        System.out.println(resultado);

        double resultado2 = dividir(15, 2);
        System.out.println(resultado2);



    }
}