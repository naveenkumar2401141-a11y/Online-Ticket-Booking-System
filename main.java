
import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        user u = new user();

        boolean registered = false;

        while (true) {

            System.out.println("\nONLINE TICKET BOOKING SYSTEM");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                System.out.print("Enter Name: ");
                u.setName(sc.nextLine());

                System.out.print("Enter Email: ");
                u.setEmail(sc.nextLine());

                System.out.print("Enter Password: ");
                u.setPassword(sc.nextLine());

                registered = true;

                System.out.println("Registration Successful!");

            }
            else if (choice == 2) {

                if (registered) {

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Password: ");
                    String password = sc.nextLine();

                    if (email.equals(u.getEmail()) &&
                        password.equals(u.getPassword())) {

                        System.out.println("Login Successful!");
                        System.out.println("Welcome " + u.getName());

                        // MOVIE SELECTION

                        System.out.println("\nAVAILABLE MOVIES");
                        System.out.println("1. Leo - Rs.150");
                        System.out.println("2. Jailer - Rs.180");
                        System.out.println("3. Vikram - Rs.200");

                        System.out.print("Select Movie: ");
                        int movieChoice = sc.nextInt();

                        movie m = new movie();

                        if (movieChoice == 1) {
                            m.setMovieName("Leo");
                            m.setTicketPrice(150);
                        }
                        else if (movieChoice == 2) {
                            m.setMovieName("Jailer");
                            m.setTicketPrice(180);
                        }
                        else if (movieChoice == 3) {
                            m.setMovieName("Vikram");
                            m.setTicketPrice(200);
                        }

                        if (movieChoice >= 1 && movieChoice <= 3) {

                            System.out.println("Selected Movie: " + m.getMovieName());
                            System.out.println("Ticket Price: Rs." + m.getTicketPrice());

                            // SEAT BOOKING

                            SeatManager sm = new SeatManager();

                            sm.displaySeats();

                            System.out.print("Enter Seat Number: ");
                            int seatNumber = sc.nextInt();

                            if (sm.bookSeat(seatNumber)) {

                                System.out.println("Seat Booked Successfully!");
                                sm.displaySeats();

                            }
                            else {
                                System.out.println("Seat Not Available!");
                            }

                        }
                        else {
                            System.out.println("Invalid Movie Selection");
                        }

                    }
                    else {
                        System.out.println("Invalid Email or Password");
                    }

                }
                else {
                    System.out.println("Please Register First!");
                }

            }
            else if (choice == 3) {

                System.out.println("Thank You!");
                break;

            }
            else {
                System.out.println("Invalid Choice");
            }
        }

        sc.close();
    }
}
