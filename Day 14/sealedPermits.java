class Animal {
    void sound() {
        System.out.println("Animal sound");
    }   
}
class sealedPermits {
    private static final String Sealed = null;

    public static void main(String[] args) {
        // Creating instances of the sealed class and its subclasses
        Sealed class Animal permits Dog, Cat {
            void sound() {
                System.out.println("Animal sound");
            }   
        } 
        final class Dog extends Animal {
            @Override
            void sound() {
                System.out.println("Woof");
            }
        }
        final class Cat extends Animal {
            @Override
            void sound() {
                System.out.println("Meow");
            }
        }
        Animal myDog = new Dog();
        Animal myCat = new Cat();
        myDog.sound(); // Outputs: Woof
        myCat.sound(); // Outputs: Meow

    }
}