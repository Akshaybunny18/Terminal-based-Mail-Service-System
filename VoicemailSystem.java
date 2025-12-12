import java.io.BufferedReader; // Uncomment if you want to use file handling
import java.io.BufferedWriter; // Uncomment if you want to use all the utility classes
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Scanner;


// import java.util.regex.*;
// import java.util.function.*;
// import java.util.concurrent.*;

class mailboxuser {
    int mailboxNumber;
    int mailboxPassword;
    String GreetingMessage = "Hello! Leave your message after the beep.";
    Queue<String> messages = new LinkedList<>();

    public mailboxuser(int mailboxNumber, int mailboxPassword) {
        this.mailboxNumber = mailboxNumber;
        this.mailboxPassword = mailboxPassword;
    }
}

public class VoicemailSystem {
    static int mailboxnumber=0;
    static int mailboxpassword=0;
    static Map<Integer, mailboxuser> users = new HashMap<>();
    static final String FILE_NAME = "users.txt";
    public static void main(String[] args) {
        // q1();
        loadUsers();
        System.out.println("Welcome to Voice mail service system"); 
        int userinput=0;
        while(userinput!=1)
            userinput=mainmenu(0);
        System.out.println("Thank you for using the Voice mail service system");
        saveUsers();
        
 
    }
    public static int mainmenu(int a) {
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        System.out.println("\nMain Menu:");
        if(a==0){
            System.out.println("1. Enter: ");
            System.out.println("2. Exit/Shutdown: ");
            // if(mailboxnumber!=0 && mailboxpassword!=0){
            //     System.out.println("3. To Logout: ");
            //     System.out.print("Please enter your choice (1-3): ");
            // }
            // else 
                System.out.print("Please enter your choice (1-2): ");

        }
        else if(a==1){
            // if(mailboxnumber!=0 && mailboxpassword!=0)
            //     System.out.print("Please enter your choice (1-3): ");
            // else
                System.out.print("Please enter your choice (1-2): ");
        }

        int choice = sc.nextInt();
        if(choice == 1) {
            areyou(0);
        } else if(choice == 2) {
            System.out.println("Exiting the system. Goodbye!");
            return 1; // Return 1 to indicate exit
        } else if(choice == 3 && mailboxnumber!=0 && mailboxpassword!=0) {
            mailboxnumber = 0;
            mailboxpassword = 0;
            System.out.println("Logged out successfully.");
            mainmenu(0); // Call mainmenu again for valid input
        } else {
            System.out.println("Invalid choice. Please try again.");
            mainmenu(1);
        }
        return 0; // Return 0 to indicate the program should continue
    }
    public static void areyou(int a) {
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        if(a==1)
            System.out.print("Please enter your choice (1-2): ");
        else{
            System.out.println("Are you ? ");
            System.out.println("1. an Existing User");
            System.out.println("2. a New User");
            System.out.print("Please enter your choice (1-2): ");
        }
        int choice = sc.nextInt();
        if(choice == 1) {
            System.out.println("Welcome back, Existing User!");
            // Here you can add functionality for existing users
            // For example, login functionality
            login();
        } else if(choice == 2) {
            System.out.println("Welcome, New User!");
            // Here you can add functionality for new users
            // For example, registration functionality
            register();
        } else {
            System.out.println("Invalid choice. Please try again.");
            areyou(1); // Call areyou again for valid input
        }
    }
    public static void login() {
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your mailbox number: ");
        int number = sc.nextInt();
        System.out.print("Enter your mailbox password: ");
        int password = sc.nextInt();

        if(users.containsKey(number) && users.get(number).mailboxPassword == password) {
            mailboxnumber = number;
            mailboxpassword = password;
            System.out.println("Login successful!");
            OperationPage(); // Call the operation page after successful login
        } else {
            System.out.println("Invalid mailbox number or password. Please try again.");
            mainmenu(0); // Call mainmenu for valid input
            // Optionally, you can redirect to the main menu or ask for login again
        }
    }
    public static void register() {
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        System.out.print("Set your new mailbox number: ");
        int number = sc.nextInt();
        if(users.containsKey(number)) {
            System.out.println("Mailbox number already exists. Try a different number.");
            register(); // Call register again for valid input
            return;
        }
        System.out.print("Enter your new mailbox password: ");
        int password = sc.nextInt();
        // can also add validation for password strength here
        // can also ask to enter password twice/ retype password for confirmation
        users.put(number, new mailboxuser(number, password));
        mailboxnumber = number;
        mailboxpassword = password;
        // saveUsers(); // Save the new user to file
        System.out.println("Registration successful! You are now logged in.");
        OperationPage(); // Call the operation page after successful registration
    }

        
    public static void OperationPage(){
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        mailboxuser currentUser = users.get(mailboxnumber);
        int choice = -1;
        while(choice != 5){
            System.out.println("\nOperation Page:");
            System.out.println("Userid/Mailbox Number: " + mailboxnumber);
            System.out.println("1. Leave a message");
            System.out.println("2. Retrieve your messages");
            System.out.println("3. Change Passcode");
            System.out.println("4. Check/Change Greeting Message");
            System.out.println("5. Logout");
            System.out.print("Enter your choice (1-5): ");
            choice = sc.nextInt();
            sc.nextLine(); // Consume the newline character
            switch(choice) {
                case 1:
                    System.out.print("Enter recipient's mailbox number: ");
                    int recipientId = sc.nextInt();
                    sc.nextLine(); // consume newline

                    if (!users.containsKey(recipientId)) {
                        System.out.println("Mailbox number does not exist.");
                    } else {
                        mailboxuser recipient = users.get(recipientId);
                        System.out.println("Greeting of #" + recipientId + ": " + recipient.GreetingMessage);
                        System.out.print("Enter your message: ");
                        String message = sc.nextLine();
                        recipient.messages.add(message + " from #" + mailboxnumber);
                        // saveUsers();
                        System.out.println("Message sent to #" + recipientId);
                    }
                    break;
                case 2:
                    if(currentUser.messages.isEmpty()) {
                        System.out.println("No messages to retrieve.");
                    } else {
                        System.out.println("Your messages:");
                        for(String message : currentUser.messages) {
                            System.out.println("- " + message);
                        }
                    }
                    // also need to add unread messages and delete messages functionality
                    break;
                case 3:
                    System.out.print("Enter your new mailbox password: ");
                    int newPassword = sc.nextInt();
                    currentUser.mailboxPassword = newPassword;
                    mailboxpassword = newPassword; // Update the global variable
                    System.out.println("Passcode changed successfully.");
                    // saveUsers(); // Save the updated user to file
                    break;
                case 4:
                    // first print the current greeting message
                    //  if user dont want to change the greeting message, he ll enter captial N
                    System.out.println("Current Greeting Message: " + currentUser.GreetingMessage);
                    System.out.print("Enter your new greeting message (or type 'N' to keep current message): ");
                    String newGreeting = sc.nextLine();
                    if(!newGreeting.equalsIgnoreCase("N")) {
                        currentUser.GreetingMessage = newGreeting;
                        System.out.println("Greeting message updated successfully.");
                    } else {
                        System.out.println("Greeting message remains unchanged.");
                    }
                    // saveUsers(); // Save the updated user to file
                    break;
                case 5:
                    System.out.println("Logging out...");
                    mailboxnumber = 0; // Reset mailbox number
                    mailboxpassword = 0; // Reset mailbox password
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");

            }
        }
    }
    public static void loadUsers() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",", 4);
                int number = Integer.parseInt(parts[0]);
                int pass = Integer.parseInt(parts[1]);
                String greeting = parts[2];
                mailboxuser user = new mailboxuser(number, pass);
                user.GreetingMessage = greeting;

                if (parts.length == 4 && !parts[3].isEmpty()) {
                    String[] msgs = parts[3].split("\\|");
                    for (String msg : msgs) {
                        user.messages.add(msg);
                    }
                }
                users.put(number, user);
            }
        } catch (IOException e) {
            // No existing file: first run
        }
    }

    public static void saveUsers() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (mailboxuser user : users.values()) {
                StringBuilder sb = new StringBuilder();
                sb.append(user.mailboxNumber).append(",")
                  .append(user.mailboxPassword).append(",")
                  .append(user.GreetingMessage.replace(",", "").replace("|", "")).append(",");
                List<String> msgList = new ArrayList<>(user.messages);
                for (int i = 0; i < msgList.size(); i++) {
                    sb.append(msgList.get(i).replace("|", ""));
                    if (i != msgList.size() - 1) sb.append("|");
                }
                bw.write(sb.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving users.");
        }
    }
        




    // public static void q1(){
    //     @SuppressWarnings("resource")
    //     Scanner scc = new Scanner(System.in);

    //     System.out.print("Enter the radius of the circle: ");
    //     double r = scc.nextDouble();
    //     circle c = new circle(r);
    //     System.out.println("Area of the circle: " + c.area());
    //     System.out.println("Perimeter of the circle: " + c.perimeter());
    //     System.out.print("Enter the new radius of the circle: ");
    //     double newRadius = scc.nextDouble();
    //     c.resetradius(newRadius);
    //     System.out.println("New area of the circle: " + c.area());
    //     System.out.println("New perimeter of the circle: " + c.perimeter());
    //     System.out.println("New radius of the circle: " + c.radius);

    //     scc.close();
    // }

}


// class circle{
//     double radius;

//     circle(){
//         radius = 1.0; // Default radius
//     }

//     circle(double r) {
//         radius = r;
//     }

//     double area() {
//         return Math.PI * radius * radius;
//     }

//     double perimeter() {
//         return 2 * Math.PI * radius;
//     }

//     void resetradius(double r) {
//         radius = r;
//     }
// }