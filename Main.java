import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //board settings
        int gameBoardLength = 10;
        char water = '-';
        char ship = 's';
        char hit = 'x';
        char miss = 'o';
        int shipNumber = 5;

        //create the board and randomly place ships
        char[][] gameBoard = createGameBoard(gameBoardLength, water, ship, shipNumber); //2d array
        //show hidden game board
        printGameBoard(gameBoard, water, ship); //method needs info to do its job
        int undetectedShipNumber = shipNumber;

        //main game loop - runs until you destroy all ships
        while (undetectedShipNumber > 0){
            // ask the user for coordinates
            int[] guessCoordinates = getUserCoordinates(gameBoardLength);

            //check if guess was hit, miss or already hitted
            char locationViewUpdate = evaluateGuessAndGetTheTarget(guessCoordinates, gameBoard, ship, water, hit, miss);

            //reduce number of remaining ships if we hit one
            if (locationViewUpdate == hit){
                undetectedShipNumber--;
            }

            //update the board with x pr os
            gameBoard = updateGameBoard(gameBoard, guessCoordinates, locationViewUpdate);

            //show updated board
            printGameBoard(gameBoard, water, ship);
        }
        System.out.print("You won!");
    }

    //replace position on board with hit/miss symbol
    private static char[][] updateGameBoard(char[][] gameBoard, int[] guessCoordinates, char locationViewUpdate) { //?
        int row = guessCoordinates[0];
        int col = guessCoordinates[1];
        gameBoard[row][col] = locationViewUpdate; //this is how we access a specific cell
        return gameBoard;
    }

    //checks whether guess is hit, miss, or already hit
    private static char evaluateGuessAndGetTheTarget(int[] guessCoordinates, char[][] gameBoard, char ship, char water, char hit, char miss) {
        String message; //to store correct message
        int row = guessCoordinates[0];
        int col = guessCoordinates[1];
        char target = gameBoard[row][col];
        if(target == ship){
            message = "Hit!";
            target = hit;
        } else if (target == water){
            message = "Miss!";
            target = miss;
        } else {
            message = "Already hit!";
        }
        System.out.println(message);
        return target;

    }

    //input validaton
    private static int[] getUserCoordinates(int gameBoardLength) {
        Scanner scanner = new Scanner(System.in);

        int row = -1;
        int col = -1;

        // --- ROW INPUT (letter) ---
        while (true) {
            System.out.print("Row (A-J): ");
            String input = scanner.nextLine().trim().toUpperCase();

            if (input.length() != 1) {
                System.out.println("Invalid input – enter exactly ONE letter (A-D).");
                continue;
            }

            char letter = input.charAt(0);

            if (letter < 'A' || letter >= 'A' + gameBoardLength) {
                System.out.println("Invalid row – enter a letter between A and " + (char)('A' + gameBoardLength - 1));
                continue;
            }

            row = letter - 'A'; //convert a to 0
            break;
        }

        // --- COLUMN INPUT (number) ---
        while (true) {
            System.out.print("Column (1-" + gameBoardLength + "): ");
            String input = scanner.nextLine().trim();

            if (!input.matches("[0-9]+")) { //if the input is a number
                System.out.println("Invalid input – enter a NUMBER only.");
                continue;
            }

            col = Integer.parseInt(input);

            if (col < 1 || col > gameBoardLength) {
                System.out.println("Invalid column – must be between 1 and " + gameBoardLength);
                continue;
            }

            col--; // Convert to index
            break;
        }

        return new int[]{row, col};
    }

    //drawing the game board
    private static void printGameBoard(char[][] gameBoard, char water, char ship) {
        int gameBoardLength = gameBoard.length;

        //print column numbers at top
        System.out.print("  ");
        for (int i = 0; i < gameBoardLength; i++){
            System.out.print(i + 1 + " ");
        }
        System.out.println();

        //print board rows with letters
        for(int row = 0; row < gameBoardLength; row++){
           System.out.print((char)('A' + row) + " ");
            for (int col = 0; col < gameBoardLength; col++){

                //hide ships
                char position = gameBoard[row][col];
                if (position == ship){
                    System.out.print(water + " ");
                } else{
                    System.out.print(position + " ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    //setup the board
    private static char[][] createGameBoard(int gameBoardLength, char water, char ship, int shipNumber) {
        char[][] gameBoard = new char[gameBoardLength][gameBoardLength];

        //fill board with water
        for(char[] row : gameBoard){
            Arrays.fill(row, water);
        }

        //randomly place ships in empty spots
        return placeShips(gameBoard, shipNumber, water, ship);
    }

    //random ship placement
    private static char[][] placeShips(char[][] gameBoard, int shipNumber, char water, char ship) {
        int placedShips = 0;
        int gameBoardLength = gameBoard.length;
        while (placedShips < shipNumber){
            int[] location = generateShipCoordinates(gameBoardLength);
            char possiblePlacement = gameBoard[location[0]][location[1]];
            if (possiblePlacement == water){
                gameBoard[location[0]][location[1]] = ship;
                placedShips++; //till 5
            }
        }
        return gameBoard;
    }

    //random coordinate generator
    private static int[] generateShipCoordinates(int gameBoardLength){
        int[] coordinates = new int[2]; //to return row and column in one package
        for (int i = 0; i < coordinates.length; i++){
            coordinates[i] = new Random().nextInt(gameBoardLength);
        }
        return coordinates;
    }


}