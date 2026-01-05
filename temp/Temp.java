
package temp;
import java.util.Scanner;

public class Temp{
    
    public static void main(String[] args){
        int choice;
        double value;
        double result;
        
        Scanner input = new Scanner(System.in);
        
        System.out.println("Unit Converter");
        System.out.println("1: Celsius to Kelvin");
        System.out.println("2: Kelvin to Celsius");
        System.out.print("Enter choice: ");
        
        choice = input.nextInt();
        
        System.out.print("Enter temperature value: ");
        value = input.nextDouble();
        
        if(choice == 1){
            result = celsiusToKelvin(value);
        System.out.println("value is: " + result  + " K");
            }
        else if (choice == 2){
            result = kelvinToCelsius(value);
            System.out.println("value is: " + result  + " C");
            }
        else{
        System.out.println("Invalid choice");
            }
        
        input.close();
    }
    
    static double celsiusToKelvin(double c){
    return c + 273.15;
        }
    
    static double kelvinToCelsius(double k){
    return k - 273.15;
        }
    
    
}

