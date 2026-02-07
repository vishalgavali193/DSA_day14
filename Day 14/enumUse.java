public class enumUse {
    public static void main(String[] args) {
        enum day{
            SUNDAY,
            MONDAY,
            TUESDAY,
            WEDNESDAY,
            THURSDAY,
            FRIDAY,
            SATURDAY
        }
        day today = day.WEDNESDAY;
        System.out.println("Today is: " + today);
    }
}
