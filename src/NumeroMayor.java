public class NumeroMayor {
    public static void main(String[] args) {

        var numero1 = 10;
        var numero2 = 20;
        var numero3 = 30;

        if (numero1 > numero2 && numero1 > numero3) {
            System.out.println("El numero 1 es el mayor de los 3");
        }
        else if (numero2 > numero1 && numero2 > numero3) {
            System.out.println("El numero 2 es el mayor de los 3");
        }
        else if (numero3 > numero1 && numero3 > numero2) {
            System.out.println("El numero 3 es el mayo de los 3");

        }
            else {
                System.out.println("Los 3 numeros son iguales");
        }



        }
    }

