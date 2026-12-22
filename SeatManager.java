
import java.util.ArrayList;

public class SeatManager {

    ArrayList<Seat> seats = new ArrayList<>();

    public SeatManager() {

        for (int i = 1; i <= 10; i++) {
            seats.add(new Seat(i));
        }
    }

    public void displaySeats() {

        System.out.println("\nAVAILABLE SEATS");

        for (Seat s : seats) {

            if (s.isBooked()) {
                System.out.print("[X] ");
            } else {
                System.out.print("[" + s.getSeatNumber() + "] ");
            }
        }

        System.out.println();
    }

    public boolean bookSeat(int seatNumber) {

        for (Seat s : seats) {

            if (s.getSeatNumber() == seatNumber) {

                if (!s.isBooked()) {
                    s.bookSeat();
                    return true;
                }
            }
        }

        return false;
    }
}
