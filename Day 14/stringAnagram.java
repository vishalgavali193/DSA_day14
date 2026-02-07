import java.util.Scanner; 
public class stringAnagram {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first string:");
        String str1 = sc.nextLine();
        System.out.println("Enter second string:"); 
        String str2 = sc.nextLine();
        String s1 = str1.replaceAll("\\s", "").toLowerCase();
        String s2 = str2.replaceAll("\\s" , "").toLowerCase();
        //logic

        boolean status = false;
        if(s1.length() != s2.length()){
            status = false;
        } else {
            char[] array1 = s1.toCharArray();
            char[] array2 = s2.toCharArray();
            java.util.Arrays.sort(array1);
            java.util.Arrays.sort(array2);
            status = java.util.Arrays.equals(array1, array2);
        }
        if (status) {
            System.out.println("The strings are anagrams.");
        } else {
            System.out.println("The strings are not anagrams.");    
        }
    }
}
