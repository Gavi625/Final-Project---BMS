import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.time.LocalDate;

public class Menu {
    private Scanner scanner;
    private List<User> users;
    private List<Resource> resources;
    private User currentUser;

    public Menu() {
        scanner = new Scanner(System.in);
        users = new ArrayList<>();
        resources = new ArrayList<>();
        currentUser = null;

        initializeResources();
    }

   private void initializeResources() {

// Courts
    Courts COURT1 = new Courts(
            "New Court", "Active",
            "Old Lobby", 10, true,
            "Outdoor", "Basketball", 10
    );

    Courts COURT2 = new Courts(
            "New Court", "Active",
            "New Lobby", 10, true,
            "Outdoor", "Basketball", 10
    );

    Courts FOOT1 = new Courts(
            "Ash Pitch", "Active",
            "Off-Campus", 10, true,
            "Outdoor", "Football", 10
    );

// Rooms
    Room JAC115 = new Room(
            "Jackson Hall 115", "Active",
            "Jackson Hall", 50, true,
            "115", "Classroom",
            true, true
    );

    Room JAC116 = new Room(
            "Jackson Hall 116", "Active",
            "Jackson Hall", 50, true,
            "115", "Classroom",
            true, true
    );

    Room DAT218 = new Room(
            "Databank Foundation Hall 218", "Active",
            "Databank", 50, true,
            "218", "Classroom",
            true, true
    );

    Room APT217 = new Room(
            "Nana Araba Apt Hall 217", "Active",
            "Nana Araba Apt", 50, false,
            "217", "Classroom",
            true, true
    );

    Room APT216 = new Room(
            "Nana Araba Apt Hall 216", "Active",
            "Nana Araba Apt", 50, true,
            "216", "Classroom",
            true, true
    );

    Room PRO202 = new Room(
            "Prof. Skip Ellis Classroom", "Active",
            "Prof Skip Ellis", 40, true,
            "202", "Classroom",
            true, true
    );

    Room PRO204 = new Room(
            "Prof. Skip Ellis Classroom", "Active",
            "Prof Skip Ellis", 40, true,
            "204", "Classroom",
            true, true
    );

    Room NOR207_A = new Room(
            "Norton Motulsky Hall", "Active",
            "Norton Motulsky", 60, true,
            "207-A", "Classroom",
            true, true
    );

    Room NOR207_B = new Room(
            "Norton Motulsky Hall", "Active",
            "Norton Motuslky", 60, true,
            "207-B", "Classroom",
            true, true
    );

    Room NUT100 = new Room(
            "Nutor Hall", "Active",
            "Nutor", 80, true,
            "100", "Classroom",
            true, true
    );

    Room NUT115 = new Room(
            "Nutor Hall", "Active",
            "Nutor", 40, true,
            "115", "Classroom",
            true, true
    );    

    Room NUT209 = new Room(
            "Nutor Hall", "Active",
            "Nutor", 15, true,
            "209", "Conference Room",
            true, true
    );

    Room NUT216 = new Room(
            "Nutor Hall", "Active",
            "Nutor", 60, true,
            "216", "Classroom",
            true, true
    );

    Room STEM1 = new Room(
            "Stem Classroom 1", "Active",
            "Stem Building", 50, true,
            "1", "Classroom",
            true, true
    );

    Room STEM2 = new Room(
            "Stem Classroom 2", "Active",
            "Stem Building", 50, true,
            "2", "Classroom",
            true, true
    );
    
    Room STEM3 = new Room(
            "Stem Classroom 3", "Active",
            "Stem Building", 50, true,
            "3", "Classroom",
            true, true
    );

    Room STEM4 = new Room(
            "Stem Classroom 4", "Active",
            "Stem Building", 50, true,
            "4", "Classroom",
            true, true
    );

    Room STEM5 = new Room(
            "Stem Classroom 5", "Active",
            "Stem Building", 50, true,
            "5", "Classroom",
            true, true
    );

    Room STEM6 = new Room(
            "Stem Classroom 6", "Active",
            "Stem Building", 50, true,
            "6", "Classroom",
            true, true
    );

    Room CONR1 = new Room(
            "Conference Room 1", "Active",
            "Library", 15, true,
            "Room 1", "Conference Room",
            true, true
    );

    Room CONR2 = new Room(
            "Conference Room 2", "Active",
            "Library", 15, true,
            "Room 2", "Conference Room",
            true, true
    );

// Labs
    Labs JAC221 = new Labs(
            "Jackson Lab 221", "Active",
            "Jackson Hall", 60, true,
            true, "221", "Computing"
    );

    Labs JAC222 = new Labs(
            "Jackson Lab 222", "Active",
            "Jackson Hall", 60, true,
            true, "222", "Computing"
    );

    Labs MCNDES = new Labs(
            "Mcnulty Foundation Design Lab", "Active",
            "Norton Motulsky", 30, true,
            true, "Design Lab", "Engineering"
    );

    Labs SCI101 = new Labs(
            "Science Lab 101", "Active",
            "King Engineering", 40, true,
            true, "101", "Science"
    );

    Labs ELE201 = new Labs(
            "Electronics Lab 201", "Active",
            "King Engineering", 40, true,
            true, "201", "Engineering"
    );

    Labs FAB103 = new Labs(
            "Fab Lab 103", "Active",
            "Fab Lab", 70, true,
            true, "103", "Engineering"
    );

    Labs FAB203 = new Labs(
            "Fab Lab 203", "Active",
            "Fab Lab", 70, true,
            true, "203", "Engineering"
    );

    Labs FAB303 = new Labs(
            "Fab Lab 303", "Active",
            "Fab Lab", 80, true,
            true, "303", "Engineering"
    );

    Labs BIO219 = new Labs(
            "Bioengineering Lab 219", "Active",
            "Fab Lab", 80, true,
            true, "219", "Engineering"
    );

    // Add registered users who are permitted to use the restricted lab.
    BIO219.addAuthorisedUser("student1");

    Equipment projector1 = new Equipment(
            "Projector 1", "Active",
            "IT Department", 1, true,
            "Electronics", "GOOD"
    );

    Equipment projector2 = new Equipment(
            "Projector 2", "Active",
            "IT Department", 1, true,
            "Electronics", "FAIR"
    );

// Classroom 
    resources.add(JAC115);
    resources.add(JAC116);
    resources.add(DAT218);
    resources.add(APT216);
    resources.add(APT217);
    resources.add(PRO202);
    resources.add(PRO204);
    resources.add(NOR207_A);
    resources.add(NOR207_B);
    resources.add(NUT100);
    resources.add(NUT115);
    resources.add(NUT209);
    resources.add(NUT216);
    resources.add(STEM1);
    resources.add(STEM2);
    resources.add(STEM3);
    resources.add(STEM4);
    resources.add(STEM5);
    resources.add(STEM6);
    resources.add(CONR1);
    resources.add(CONR2);

// Labs
    resources.add(JAC221);
    resources.add(JAC222);
    resources.add(MCNDES);
    resources.add(SCI101);
    resources.add(BIO219);
    resources.add(FAB103);
    resources.add(FAB203);
    resources.add(FAB303);
    resources.add(ELE201);

// Courts
    resources.add(COURT1);
    resources.add(COURT2);
    resources.add(FOOT1);

// Equipment
    resources.add(projector1);
    resources.add(projector2);
}

    public void start() {
        boolean running = true;

        while (running) {
            System.out.println("\n===== CAMPUS RESOURCE BOOKING SYSTEM =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    register();
                    break;
                case 2:
                    login();
                    break;
                case 3:
                    running = false;
                    System.out.println("Thank you for using the system!");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

   private void register() {
    System.out.println("\n===== USER REGISTRATION =====");

    System.out.print("Enter User ID: ");
    String userId = scanner.nextLine();

    System.out.print("Enter username: ");
    String username = scanner.nextLine();

    System.out.print("Enter Ashesi email: ");
    String email = scanner.nextLine();

    System.out.print("Enter password: ");
    String password = scanner.nextLine();

    if (!User.validateEmail(email)) {
        System.out.println("Invalid email. Use your Ashesi email.");
        return;
    }

    for (User user : users) {
        if (user.getEmail().equalsIgnoreCase(email.trim())) {
            System.out.println("An account with this email already exists.");
            return;
        }
    }

    User newUser = User.registerUser(
            userId, username, email, password
    );

    if (newUser != null) {
        users.add(newUser);
        System.out.println("Registration successful!");
    } else {
        System.out.println("Registration failed.");
    }
}

private void login() {
    System.out.println("\n===== USER LOGIN =====");

    System.out.print("Enter email: ");
    String email = scanner.nextLine();

    System.out.print("Enter password: ");
    String password = scanner.nextLine();

    for (User user : users) {
        if (User.login(email, password) != null) {
            currentUser = user;
            System.out.println("Welcome, " + currentUser.getUsername() + "!");
            userMenu();
            return;
        }
    }


    System.out.println("Invalid email or password.");
}

private void userMenu() {
    boolean loggedIn = true;

    while (loggedIn) {
        System.out.println("\n===== USER MENU =====");
        System.out.println("1. View Resources");
        System.out.println("2. Make a Booking");
        System.out.println("3. View Booking History");
        System.out.println("4. Edit a Booking");
        System.out.println("5. Cancel a Booking");
        System.out.println("6. Logout");
        System.out.print("Choose an option: ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                viewResources();
                break;
            case 2:
                makeBooking();
                break;
            case 3:
                viewBookingHistory();
                break;
            case 4:
                editBooking();
                break;
            case 5:
                cancelBooking();
                break;
            case 6:
                currentUser = null;
                loggedIn = false;
                System.out.println("You have logged out.");
                break;
            default:
                System.out.println("Invalid option. Try again.");
        }
    }
}

private void viewResources() {
    System.out.println("\n===== AVAILABLE RESOURCES =====");

    for (int i = 0; i < resources.size(); i++) {
        Resource resource = resources.get(i);

        System.out.println("\nResource " + (i + 1));
        System.out.println(resource.getResourceDetails());

        if (resource instanceof Equipment) {
            Equipment equipment = (Equipment) resource;
            System.out.println("Condition: " + equipment.getCondition());
        }

        if (resource instanceof Courts) {
            Courts court = (Courts) resource;
            System.out.println("Sport: " + court.getSport());
            System.out.println("Maximum Players: " + court.getMaxPlayers());
        }

        if (resource instanceof Labs) {
            Labs lab = (Labs) resource;
            System.out.println("Lab Type: " + lab.getLabtype());
        }

        if (resource instanceof Room) {
            Room room = (Room) resource;
            System.out.println("Room Type: " + room.getRoomType());
            System.out.println("Has Projector: " + room.isHasProjector());
            System.out.println("Has Whiteboard: " + room.isHasWhiteBoard());
        }
    }
}
private void makeBooking() {
    System.out.println("\n===== MAKE A BOOKING =====");

    viewResources();

    System.out.print("\nSelect a resource number: ");
    int choice = scanner.nextInt();
    scanner.nextLine();

    if (choice < 1 || choice > resources.size()) {
        System.out.println("Invalid resource selection.");
        return;
    }

    Resource selectedResource = resources.get(choice - 1);

    if (!selectedResource.getAvailability()) {
        System.out.println("This resource is currently unavailable.");
        return;
    }

    if (selectedResource instanceof Equipment) {
        Equipment equipment = (Equipment) selectedResource;

        if (!equipment.isBookable()) {
            System.out.println("This equipment cannot be booked due to its condition.");
            return;
        }
    }

    if (selectedResource instanceof Labs) {
        Labs lab = (Labs) selectedResource;

        if (!lab.checkAuthorization(currentUser.getUsername())) {
            System.out.println("You are not authorised to use this lab.");
            return;
        }
    }

    try {
        System.out.print("Enter booking date (YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(scanner.nextLine());

        ArrayList<TimeSlot> availableSlots =
                selectedResource.getCalendar().availableTimes(date);

        if (availableSlots.isEmpty()) {
            System.out.println("No available time slots for this date.");
            return;
        }

        System.out.println("\n===== AVAILABLE TIME SLOTS =====");

        for (int i = 0; i < availableSlots.size(); i++) {
            TimeSlot slot = availableSlots.get(i);

            System.out.println((i + 1) + ". "
                    + slot.getStartTime().toLocalTime()
                    + " - "
                    + slot.getEndTime().toLocalTime());
        }

        System.out.print("\nSelect a time slot: ");
        int slotChoice = scanner.nextInt();
        scanner.nextLine();

        if (slotChoice < 1 || slotChoice > availableSlots.size()) {
            System.out.println("Invalid time slot selection.");
            return;
        }

        TimeSlot selectedSlot = availableSlots.get(slotChoice - 1);

        Booking booking = currentUser.requestBooking(
                selectedResource, selectedSlot
        );

        if (booking != null) {
            System.out.println("\nBooking successful!");
            System.out.println("Booking ID: " + booking.getBookingId());
        } else {
            System.out.println("Booking failed. Please try again.");
        }

    } catch (java.time.format.DateTimeParseException e) {
        System.out.println("Invalid date. Use YYYY-MM-DD.");
    }
}

private void viewBookingHistory() {
    System.out.println("\n===== BOOKING HISTORY =====");

    List<Booking> history = currentUser.getBookingHistory();

    if (history.isEmpty()) {
        System.out.println("You have no booking history.");
        return;
    }

    for (Booking booking : history) {
        System.out.println("\nBooking ID: " + booking.getBookingId());
        System.out.println("Resource: "
                + booking.getResource().getResourceName());
        System.out.println("Date: "
                + booking.getTimeSlot().getStartTime().toLocalDate());
        System.out.println("Start: "
                + booking.getTimeSlot().getStartTime().toLocalTime());
        System.out.println("End: "
                + booking.getTimeSlot().getEndTime().toLocalTime());
        System.out.println("Status: "
                + (booking.isBooked() ? "Active" : "Cancelled"));
    }
}

private void editBooking() {
    System.out.println("\n===== EDIT BOOKING =====");

    System.out.print("Enter your Booking ID: ");
    String bookingId = scanner.nextLine();

    Booking booking = currentUser.viewBooking(bookingId);

    if (booking == null || !booking.isBooked()) {
        System.out.println("Active booking not found.");
        return;
    }

    Resource resource = booking.getResource();

    try {
        System.out.print("Enter new booking date (YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(scanner.nextLine());

        ArrayList<TimeSlot> availableSlots =
                resource.getCalendar().availableTimes(date);

        if (availableSlots.isEmpty()) {
            System.out.println("No available time slots for this date.");
            return;
        }

        System.out.println("\n===== AVAILABLE TIME SLOTS =====");

        for (int i = 0; i < availableSlots.size(); i++) {
            TimeSlot slot = availableSlots.get(i);

            System.out.println((i + 1) + ". "
                    + slot.getStartTime().toLocalTime()
                    + " - "
                    + slot.getEndTime().toLocalTime());
        }

        System.out.print("Select a new time slot: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        if (choice < 1 || choice > availableSlots.size()) {
            System.out.println("Invalid selection.");
            return;
        }

        TimeSlot newSlot = availableSlots.get(choice - 1);

        if (currentUser.editBooking(bookingId, newSlot)) {
            System.out.println("Booking updated successfully!");
        } else {
            System.out.println("Unable to update booking.");
        }

    } catch (java.time.format.DateTimeParseException e) {
        System.out.println("Invalid date. Use YYYY-MM-DD.");
    }
}

private void cancelBooking() {
    System.out.println("\n===== CANCEL BOOKING =====");

    System.out.print("Enter your Booking ID: ");
    String bookingId = scanner.nextLine();

    Booking booking = currentUser.viewBooking(bookingId);

    if (booking == null || !booking.isBooked()) {
        System.out.println("Active booking not found.");
        return;
    }

    System.out.print("Are you sure you want to cancel? (yes/no): ");
    String confirmation = scanner.nextLine();

    if (confirmation.equalsIgnoreCase("yes")) {
        if (currentUser.cancelBooking(bookingId)) {
            System.out.println("Booking cancelled successfully.");
        } else {
            System.out.println("Cancellation failed.");
        }
    } else {
        System.out.println("Cancellation aborted.");
    }
}

}
