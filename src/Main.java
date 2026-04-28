//Vitor Emmanoel Guedes Fonseca
//1261936976

public class Main {


    public static int somarArray(int[] array) {
        int soma = 0;

        for (int i = 0; i < array.length; i++) {
            soma += array[i];
        }

        return soma;
    }

    public static void main(String[] args) {

     
        int[] numeros1 = {54, 66, 3, 32, 88};
        int resultado1 = somarArray(numeros1);
        System.out.println("Soma: " + resultado1);

       
        int[] numeros2 = {654, 20, 3760};
        int resultado2 = somarArray(numeros2);
        System.out.println("Soma: " + resultado2);
    }
}
