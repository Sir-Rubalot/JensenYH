public class Gregorian {
    public static void main(String[] args) {

        int x = 563; // Knappa in ett random årtal

        if (x % 4 == 0) {
            System.out.println("Året är ett skottår");
        } else if (x % 100 == 0) {
            System.out.println("Året är fortfarande ett skottår");
        } else if (x % 400 == 0) {
            System.out.println("Året är fortfarande ett skottår!!");
        } else {
            System.out.println("Året är inte ett skottår");
        }
    }
}
