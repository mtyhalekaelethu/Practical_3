import java.util.Scanner;

public class DateTest {
    static class MyDate {

        private int month;
        private int day;
        private int year;

        public MyDate(int month, int day, int year) {
            this.month = month;
            this.day = day;
            this.year = year;
        }
        public void displayDate() {
            System.out.println(month + "/" + day + "/" + year);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter month: ");
        int month = input.nextInt();

        System.out.print("Enter day: ");
        int day = input.nextInt();
        System.out.print("Enter year: ");
        int year = input.nextInt();


        MyDate date = new MyDate(month, day, year);
        System.out.print("The date is: ");
        date.displayDate();

        input.close();
    }
}