public class reverseString {
    public static void main(String args[]){
        String str = "Hello world";
        String reverse = new StringBuffer(str).reverse().toString();
        System.out.println(reverse);
    }
}