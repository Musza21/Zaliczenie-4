
import java.util.Scanner;
public class Main {
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    System.out.println("Podaj ciąg znaków:");
    String input = scanner.nextLine();
    String modified = input.replace('d', 'f');
    int ilosc = 0;
    for (int i = 0; i < input.length(); i++) {
      if (input.charAt(i) == 'd') {
        ilosc++;
      }
    }
    System.out.println("Zmodyfikowany ciąg znaków: " + modified);
    System.out.println("Liczba liter 'd' w ciągu znaków: " + ilosc);
  
  }
  
}