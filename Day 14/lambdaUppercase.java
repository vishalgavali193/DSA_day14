import java.util.function.Function; 
public class lambdaUppercase {
    public static void main(String[] args){
        Function<String, String> toUpperCase = s -> s.toUpperCase();
        // Example run
        System.out.println(toUpperCase.apply("hello")); // HELLO
    }
}
