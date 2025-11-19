
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/*
 Airline Reservation System 
 You are building a backend module for an Airline Reservation System.
 
  Flight Booking Details:
   Bookingid (int) 
   PassengerName (String) 
   FlightNumber (String) 
   Source (String)
   Destination (String) 
   TicketPrice (double) 
   BookingDate (LocalDate)
   FlightRating (double out of 5) 
   
    Operations: 
    1.Sort bookings by Source → Destination, and then by TicketPrice (ascending). 
    2.Find the total revenue generated for flights between "New York" and "London".
    3.Group bookings by FlightNumber and calculate the total passengers per flight.
    4.Apply a 10% discount for all bookings with FlightRating ≥ 4.5. Show updated prices.
 */

public class FlightBooking {
	private int bookingId;
	private String passengerName;
	private String flightNumber;
	private String source;
	private String destination;
	private double ticketPrice;
	private LocalDate bookingDate;
	private double flightRating;

	public FlightBooking(int bookingId, String passengerName, String flightNumber, String source, String destination,
			double ticketPrice, LocalDate bookingDate, double flightRating) {
		this.bookingId = bookingId;
		this.passengerName = passengerName;
		this.flightNumber = flightNumber;
		this.source = source;
		this.destination = destination;
		this.ticketPrice = ticketPrice;
		this.bookingDate = bookingDate;
		this.flightRating = flightRating;
	}

	// Getters + Setters
	public int getBookingId() {
		return bookingId;
	}

	public String getPassengerName() {
		return passengerName;
	}

	public String getFlightNumber() {
		return flightNumber;
	}

	public String getSource() {
		return source;
	}

	public String getDestination() {
		return destination;
	}

	public double getTicketPrice() {
		return ticketPrice;
	}

	public LocalDate getBookingDate() {
		return bookingDate;
	}

	public double getFlightRating() {
		return flightRating;
	}

	public void setTicketPrice(double ticketPrice) {
		this.ticketPrice = ticketPrice;
	}

	@Override
	public String toString() {
		return bookingId + " - " + passengerName + " - " + flightNumber + " - " + source + " -> " + destination + " - $"
				+ ticketPrice + " - Rating: " + flightRating;
	}

	public static void main(String[] args) {

		//  Sample List of Bookings

		List<FlightBooking> bookings = List.of(
				new FlightBooking(101, "Sajid", "AA101", "New York", "London", 12000, LocalDate.now(), 4.7),
				new FlightBooking(102, "Sam", "BA202", "Paris", "Rome", 3000, LocalDate.now(), 4.2),
				new FlightBooking(103, "Abu", "AA101", "New York", "London", 12000, LocalDate.now(), 4.8),
				new FlightBooking(104, "Srk", "AI303", "Delhi", "Dubai", 17500, LocalDate.now(), 3.9),
				new FlightBooking(105, "Aman", "BA202", "Paris", "Rome", 3000, LocalDate.now(), 4.6));
	          	new FlightBooking(106, "Zaid", "SP302", "Mumbai", "Malysia", 6500, LocalDate.now(), 4.9);
		        new FlightBooking(107, "Jaggu", "AA202", "Aurangabad", "Saudi Arabia", 17500, LocalDate.now(), 2.6);

		// Operations
		// 1. Sort bookings by Source → Destination → TicketPrice
		System.out.println("Sort bookings by Source → Destination → TicketPrice");
		List<FlightBooking> sortedBookings = bookings
				.stream().sorted(Comparator.comparing(FlightBooking::getSource)
						.thenComparing(FlightBooking::getDestination).thenComparing(FlightBooking::getTicketPrice))
				.toList();

		sortedBookings.forEach(System.out::println);
		System.out.println();

        //2. Total revenue for flights between New York and London
		double totalRevenueNYtoLondon = bookings.stream()
				.filter(b -> b.getSource().equals("New York") && b.getDestination().equals("London"))
				.mapToDouble(FlightBooking::getTicketPrice).sum();

		System.out.println("2. Total Revenue (NY → London): $" + totalRevenueNYtoLondon);

		System.out.println();

		// 3. Group bookings by FlightNumber and count passengers
		System.out.println("3. Group bookings by FlightNumber and count passengers");
		Map<String, Long> passengersPerFlight = bookings.stream()
				.collect(Collectors.groupingBy(FlightBooking::getFlightNumber, Collectors.counting()));

		passengersPerFlight.forEach((flight, count) -> System.out.println(flight + ": " + count + " passengers"));

		System.out.println();

		// 4. Apply 10% discount for bookings with FlightRating ≥ 4.5
		System.out.println("4. Apply 10% discount for bookings with FlightRating ≥ 4.5");
		List<FlightBooking> updatedBookings = bookings.stream().map(b -> {
			if (b.getFlightRating() >= 4.5) {
				b.setTicketPrice(b.getTicketPrice() * 0.9); // Apply 10% discount
			}
			return b;
		}).toList();

		updatedBookings.forEach(System.out::println);

	}
}
