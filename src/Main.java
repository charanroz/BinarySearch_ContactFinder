import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // MUST be sorted alphabetically
        Contact[] contacts = {
                new Contact("Adharsh","6789564567"),
                new Contact("Bhuvana","6787844567"),
                new Contact("Candy","9789564567"),
                new Contact("Charan","9789564567"),
                new Contact("David","9889564567"),
                new Contact("Hima","7689564567"),
                new Contact("Manikandan","8789564567"),
                new Contact("Nithish","9889564567"),
                new Contact("Sneha","9789564567"),
                new Contact("Sowmiya","9289564567"),
                new Contact("Surya","9189564567"),
                new Contact("Teju","8789564567"),
                new Contact("Vijay","6754264567"),
                new Contact("Yedhu","9659564567")
        };

        Scanner input = new Scanner(System.in);
        System.out.print("Enter a name to search: ");
        String target = input.nextLine();

        int search = binarySearch(contacts, target);

        if (search != -1) {
            System.out.println("Contact found" +" " + "Name : " + contacts[search].name + " ," + "Number : " + contacts[search].number);
        } else {
            System.out.println("Contact not found");
        }
    }

    public static int binarySearch(Contact[] contacts, String target) {

        int start = 0;
        int end = contacts.length - 1;

        while (start <= end) {

            int mid = start + (end - start) / 2;

            int compare = contacts[mid].name.compareToIgnoreCase(target);

            if (compare == 0) {
                return mid;
            } else if (compare < 0) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }

        return -1;
    }
}