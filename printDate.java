
public class printDate {

    public static void printAmerican(String day, String month, int date, int year) {
        System.out.println(day + ", " + month + " " + date + ", " + year);
    }


    public static void printEuropean(String day, int date, String month, int year) {
        System.out.println(day + " " + date + " " + month + " " + year);
    }

    public static void main(String[] args) {
        String day = "Monday";
        String month = "July";
        int date = 22;
        int year = 2019;
        System.out.print("American format: ");
        printAmerican(day, month, date, year);
        System.out.print("European format: ");
        printEuropean(day, date, month, year);
    }
}
