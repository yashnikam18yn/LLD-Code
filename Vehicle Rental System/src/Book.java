import java.time.LocalDateTime;

public class Book {
    private int bookId;
    private Customer customer;

    private BookingStatus bookingStatus;

    private Vehicle vehicle;

    private LocalDateTime pickupTime;
    private LocalDateTime returnDate;


    public Book(int bookId, Customer customer, BookingStatus bookingStatus, Vehicle vehicle, LocalDateTime pickupTime, LocalDateTime returnDate) {
        this.bookId = bookId;
        this.customer = customer;
        this.bookingStatus = bookingStatus;
        this.vehicle = vehicle;
        this.pickupTime = pickupTime;
        this.returnDate = returnDate;
    }

    public Book(int bookId, Customer customer, BookingStatus bookingStatus, Vehicle vehicle) {
        this.bookId = bookId;
        this.customer = customer;
        this.bookingStatus = bookingStatus;
        this.vehicle = vehicle;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public LocalDateTime getPickupTime() {
        return pickupTime;
    }

    public void setPickupTime(LocalDateTime pickupTime) {
        this.pickupTime = pickupTime;
    }

    public LocalDateTime getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDateTime returnDate) {
        this.returnDate = returnDate;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public BookingStatus getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(BookingStatus bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }
}
