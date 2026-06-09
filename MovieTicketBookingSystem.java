import java.util.*;

public class MovieTicketBookingSystem {

    static Scanner sc = new Scanner(System.in);

    static String movieName = "Avengers: Endgame";

    static boolean[][] seats = new boolean[5][5];

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== MOVIE TICKET BOOKING SYSTEM =====");
            System.out.println("1. View Seats");
            System.out.println("2. Book Ticket");
            System.out.println("3. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    displaySeats();
                    break;

                case 2:
                    bookTicket();
                    break;

                case 3:
                    System.out.println("Thank you!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    static void displaySeats() {

        System.out.println("\nAvailable Seats:");

        for (int i = 0; i < seats.length; i++) {
            char row = (char) ('A' + i);

            for (int j = 0; j < seats[i].length; j++) {

                String seatNo = row + String.valueOf(j + 1);

                if (seats[i][j]) {
                    System.out.print("[XX] ");
                } else {
                    System.out.print("[" + seatNo + "] ");
                }
            }
            System.out.println();
        }
    }

    static void bookTicket() {

        displaySeats();

        System.out.print("\nEnter Seat Number (Example A1): ");
        String seat = sc.next().toUpperCase();

        int row = seat.charAt(0) - 'A';
        int col = Integer.parseInt(seat.substring(1)) - 1;

        if (row < 0 || row >= 5 || col < 0 || col >= 5) {
            System.out.println("Invalid Seat!");
            return;
        }

        if (seats[row][col]) {
            System.out.println("Seat Already Booked!");
            return;
        }

        seats[row][col] = true;

        generateReceipt(seat);
    }

    static void generateReceipt(String seat) {

        int price = 200;

        System.out.println("\n===== BOOKING RECEIPT =====");
        System.out.println("Movie : " + movieName);
        System.out.println("Seat  : " + seat);
        System.out.println("Price : ₹" + price);
        System.out.println("Status: BOOKED");
        System.out.println("===========================");
    }
}
