/**
 * Clase Calculadora donde se realiza una suma y una multiplicación, y se muestra el resultado
 * @version 1.1
 * @author Dirar Hanich Labrazi
 */
public class Calculadora {

    private int numero1;
    private int numero2;

    public Calculadora(int numero1, int numero2) {
        this.numero1 = numero1;
        this.numero2 = numero2;
    }

    public static void main(String[] args) {

        Calculadora calc = new Calculadora(10, 20);

        calc.setNumero1(10);
        calc.setNumero2(20);

        int a = calc.getNumero1();
        int b = calc.getNumero2();

        int resultado = suma(calc.getNumero1(), calc.getNumero2());

        System.out.println("Resultado de la suma: " + resultado);

        int multiplicacion = a * b;
        System.out.println("Multiplicación: " + multiplicacion);
    }

    /**
     * Suma dos numeros.
     * @param a {int} Le damos el primero numero a sumar.
     * @param b {int} Le damos el segundo numero a sumar.
     * @return {int} devuelve el resultado de la suma.
     */
    public static int suma(int a, int b) {
        return a + b;
    }

    public int getNumero1() {
        return numero1;
    }

    public void setNumero1(int numero1) {
        this.numero1 = numero1;
    }

    public int getNumero2() {
        return numero2;
    }

    public void setNumero2(int numero2) {
        this.numero2 = numero2;
    }
}