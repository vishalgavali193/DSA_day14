import java.util.Scanner;
public class printFirstLetter {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Mother tongue");
        String Language = sc.nextLine();
        char firstletter = Language.charAt(0);
        System.out.println("The first letter of your Mother tongue is: " + firstletter);
        sc.close();
    }
}
