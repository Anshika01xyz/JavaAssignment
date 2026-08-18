package library.main;

import library.model.LibraryResource;
import library.model.Book;
import library.model.DigitalResource;
import library.service.LibraryService;
import library.util.InputValidator;

public class Main {

    public static void main(String[] args) {

        LibraryResource[] resources = new LibraryResource[5];

        resources[0] = new Book(
                101,
                "Java Programming",
                "James Gosling"
        );

        resources[1] = new DigitalResource(
                102,
                "Database Systems",
                "Abraham Silberschatz"
        );

        resources[2] = new Book(
                103,
                "Data Structures",
                "Mark Allen Weiss"
        );

        resources[3] = new DigitalResource(
                104,
                "Operating Systems",
                "Andrew Tanenbaum"
        );

        resources[4] = new Book(
                105,
                "Computer Networks",
                "Andrew Tanenbaum"
        );

        int[] overdueDays = {5, 10, 3, 7, 0};

        System.out.println("===== SMART LIBRARY SYSTEM =====");
        System.out.println("Library: "
                + LibraryResource.getLibraryName());

        LibraryService service = new LibraryService();

        System.out.println("\n===== RESOURCE DETAILS =====");

        service.displayResources(resources);

        System.out.println("\n===== FINE DETAILS =====");

        double totalFine = service.calculateTotalFine(
                resources,
                overdueDays
        );

        for (int i = 0; i < resources.length; i++) {

            if (InputValidator.validateFineDays(overdueDays[i])) {

                double fine =
                        resources[i].calculateFine(overdueDays[i]);

                System.out.println(
                        "Resource ID: "
                        + resources[i].getResourceId()
                        + " | Overdue Days: "
                        + overdueDays[i]
                        + " | Fine: Rs. "
                        + fine
                );
            }
        }

        System.out.println("\nTotal Fine: Rs. " + totalFine);

        LibraryResource.displayTotalResources();
    }
}