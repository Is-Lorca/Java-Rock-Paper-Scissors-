import java.io.IOException;
import java.util.Random;
import java.util.Scanner;
public class Main {
    static Random random = new Random();
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) throws InterruptedException, IOException {
        //variables
        
        String user = "", computer;
        int pointsUser = 0, pointsComputer = 0;
        int[] points = new int[2];
        boolean playing = true, userInvalid;
        
        //welcome message
        welcome();
        do{
            //random choice from computer
            computer = computerChoice();

            //check if user chose a valid option
            userInvalid = true;
            while(userInvalid){
                //choice from user
                System.out.print("\nPlay: ");
                user = scanner.nextLine().trim().toLowerCase();
                System.out.println();
                switch (user){
                    case "rock" -> {
                        userInvalid = false;
                        continue;
                    }
                    case "paper" ->{
                        userInvalid = false;
                        continue;
                    }
                    case "scissors" ->{
                        userInvalid = false;
                        continue;
                    }
                    default ->{
                        System.out.println("Enter a valid option -> ROCK, PAPER, SCISSORS");
                    }
                }
            }
            clearScreen();
            System.out.printf("User: %s\n", user);
            ansiRPS(user);
            System.out.printf("\nComputer: %s\n", computer);
            ansiRPS(computer);

            //check win condition
            points = winLose(computer, user, pointsUser, pointsComputer);
            //remove the points from the array and stored them in the correct variables.
            pointsUser = points[0];
            pointsComputer = points[1];
            System.out.printf("\nScore:\nUser: %d\nComputer: %d\n", pointsUser, pointsComputer);
            System.out.println();

            //continue playing
            System.out.println("Want to play again? (Y/N)");
            playing = scanner.nextLine().trim().toUpperCase().contains("Y");
            clearScreen();

        }while(playing);
        //goodbye message
        System.out.println("Thank you for playing!\nUntil next time!");

        scanner.close();
    }

    static void clearScreen() throws InterruptedException, IOException{
        //variables
        //get the OS
        String os = System.getProperty("os.name").toLowerCase();
        if (os.contains("win")){
            //for Windows:
            new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
        }
        else{
            //for Linux or macOS
            new ProcessBuilder("sh", "-c","clear").inheritIO().start().waitFor();
        }
    }
    static void welcome(){
        String name = "Rock Paper Scissors!";
        System.out.println("=".repeat(22));
        System.out.printf("%s\n", name);
        System.out.println("=".repeat(22));
    }
    static String computerChoice(){
        //variables
        String computerChoice;
        String[] options = {"rock", "paper", "scissors"};

        //randomize the number index with the length of the options[]
        int index = random.nextInt(0, options.length);

        //store the choice at the computerChoice variable
        computerChoice = options[index] ;
        //return the choice
        return computerChoice;
    }
    static void ansiRPS(String option){
        String paper, rock, scissors;
        paper = """
         _________
        |         |
        | ~~~~~~~ |
        | ~~~~~~~ |
        |_________| 
                """;

        rock = """
         _______
        / _____ |
       | |____/ /
       |_______/
                """;
        scissors = """
          _   _
         |_| |_|
            X
           / |
          /  |
                """;
        //print the ANSI image equal to the option
        switch (option) {
            case "rock"-> System.out.print(rock);
            case "paper" -> System.out.print(paper);
            case "scissors" -> System.out.print(scissors);
        }
    }
    static int[] winLose(String computer, String user, int userPoints, int computerPoints){
        int[] points = {userPoints, computerPoints};

        if(user.equals(computer)){
            System.out.println("\nA draw!");
        }
        else if(user.equals("scissors")&& computer.equals("rock")){
            System.out.println("\nComputer wins!");
            points[1] = points[1] + 1;
        }
        else if(user.equals("rock")&& computer.equals("scissors")){
            System.out.println("\nUser wins!");
            points[0] = points[0] + 1;
        }
        else if(user.equals("rock")&& computer.equals("paper")){
            System.out.println("\nComputer wins!");
            points[1] = points[1] + 1;
        }
        else if(user.equals("paper")&& computer.equals("rock")){
            System.out.println("\nUser wins!");
            points[0] = points[0] + 1;
        }
        else if(user.equals("paper")&& computer.equals("scissors")){
            System.out.println("\nComputer wins!");
            points[1] = points[1] + 1;
        }
        else if(user.equals("scissors")&& computer.equals("paper")){
            System.out.println("\nUser wins!");
            points[0] = points[0] + 1;
        }
        
        return points;
    }
}
