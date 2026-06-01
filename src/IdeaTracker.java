import java.util.Scanner;
public class IdeaTracker  {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;

        System.out.println("Welcome to the Idea Tracker!");

        do {
            System.out.println("\nMenu");
            System.out.println("1. Read Idea from File");
            System.out.println("2. Write Idea to File");
            System.out.println("3. Quit");
            System.out.print("Enter choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter the file path to read from: ");
                    String readPath = input.nextLine();
                    IdeaReader.readIdea(readPath);
                    break;

                case 2:
                    System.out.print("Enter the name of the Idea: ");
                    String ideaName = input.nextLine();
                    String writePath = "src/" + ideaName + ".txt";

                    System.out.print("Enter some description for the project: ");
                    String ideaDescription = input.nextLine();

                    IdeaWriter.writeIdea(writePath,ideaDescription);
                    break;

                case 3:
                    System.out.println("Thank you for using the Idea Tracker!");
                    System.out.println("Bye bye!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again!");
            }
        } while (choice != 3);

        input.close();
    }
}
