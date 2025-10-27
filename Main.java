import RomanNumberConverter.RomanNumberConverter;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    RomanNumberConverter converter = new RomanNumberConverter();

    Scanner scanner = new Scanner(System.in);
    System.out.println("Enter number to convert:");

    String numberToConvert = scanner.nextLine();
    System.out.print(converter.convert(Integer.parseInt(numberToConvert)));
  }
}