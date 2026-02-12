//Yan Ambrosio Gralha 10734987
import java.util.Scanner;

public class ConversorTemperatura {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
         System.out.println("Digite o valor para conversão: ");
        double valor = input.nextDouble();
        input.nextLine();
        System.out.println("Digite 'F' para Fahrenheit ou 'C' para Celsius: ");
        String tipo = input.nextLine();
        if(tipo.equals("F")){
            System.out.println(valor + "Fahrenheit é equivalente a " + fahrenheitParaCelsius(valor) + "Celsius");
        }
         if(tipo.equals("C")){
            System.out.println("\n" +valor + " Celsius é equivalente a " + celsiusParaFahrenheit(valor) + " Fahrenheit");
        }

    }
    public static double celsiusParaFahrenheit(double celsius){
            double fahrenheit = (celsius * 9/5) + 32;
            return fahrenheit;
    }
    public static double fahrenheitParaCelsius(double fahrenheit){
        double celsius = (fahrenheit - 32) * 5/9;
        return celsius;
    }
}
