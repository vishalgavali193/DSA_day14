import java.util.function.Function;
public class lambdaStringLength {
    public static void main(String[] args){
        Function<String, Integer> lengthOfString = s -> s.length();
// Example run
     System.out.println(lengthOfString.apply("Java")); // 4
    }
    
}
