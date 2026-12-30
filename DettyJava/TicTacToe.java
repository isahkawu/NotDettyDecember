import java.util.Scanner;

public class TicTacToe {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        char[][] board = {
            {'1', '2', '3'},
            {'4', '5', '6'},
            {'7', '8', '9'}
        };
int position =0; 

        printBoard(board);  
        
        while (position <= 9){
      
        playerXturn(board, input);
        

        printBoard(board);
        
        position++;

        



       position =0; 

        //printBoard(board);  
        
        
      
    
        playerOturn(board, input);

        printBoard(board);
        
        position++;

      }
    }


    public static void printBoard(char[][] board) {

        System.out.println(board[0][0] + "|" + board[0][1] + "|" + board[0][2]);
        System.out.println("-+-+-");

        System.out.println(board[1][0] + "|" + board[1][1] + "|" + board[1][2]);
        System.out.println("-+-+-");

        System.out.println(board[2][0] + "|" + board[2][1] + "|" + board[2][2]);

    }


    public static void playerXturn(char[][] board, Scanner input) {

        System.out.println(" Player X Select a Position (1-9)");

        String position = input.nextLine();

        switch (position) {

            case "1":
            
            if (board[0][0] == '1'){
                board[0][0] = 'X';
            }
            else {
            System.out.println("position" + " " + position +" " + "already taken! choose another position");
            

            }
                break;

            case "2":
                if (board[0][1] == '2'){
                board[0][1] = 'X';
            }
            else {
            System.out.println("position" + " " + position +" " + "already taken! choose another position");
            }
                break;

            case "3":
               if (board[0][2] == '3'){
                board[0][2] = 'X';
            }
            else {
            System.out.println("position" + " " + position +" " + "already taken! choose another position");
            }
                break;

            case "4":
               if (board[1][0] == '4'){
                board[1][0] = 'X';
            }
            else {
            System.out.println("position" + " " + position +" " + "already taken! choose another position");
            }
                break;

            case "5":
               if (board[1][1] == '5'){
                board[1][1] = 'X';
            }
            else {
            System.out.println("position" + " " + position +" " + "already taken! choose another position");
            }
                break;

            case "6":
                if (board[1][2] == '6'){
                board[1][2] = 'X';
            }
            else {
            System.out.println("position" + " " + position +" " + "already taken! choose another position");
            }
                break;

            case "7":
               if (board[2][0] == '7'){
                board[2][0] = 'X';
            }
            else {
            System.out.println("position" + " " + position +" " + "already taken! choose another position");
            }
                break;

            case "8":
                if (board[2][1] == '8'){
                board[2][1] = 'X';
            }
            else {
            System.out.println("position" + " " + position +" " + "already taken! choose another position");

            }
                break;

            case "9":
                if (board[2][2] == '9'){
                board[2][2] = 'X';
            }
            else {
            System.out.println("position" + " " + position +" " + "already taken! choose another position");
            }
                break;
            default:
                System.out.println("Invalid position!");
                break;

                
        }
    }


public static void playerOturn(char[][] board, Scanner input) {

        System.out.println(" Player O Select a Position (1-9)");

        String position = input.nextLine();

        switch (position) {

            case "1":
            
            if (board[0][0] == '1'){
                board[0][0] = 'O';
            }
            else {
            System.out.println("position" + " " + position +" " + "already taken! choose another position");
                
            }
                break;

            case "2":
                if (board[0][1] == '2'){
                board[0][1] = 'O';
            }
            else {
            System.out.println("position" + " " + position +" " + "already taken! choose another position");
            }
                break;

            case "3":
               if (board[0][2] == '3'){
                board[0][2] = 'O';
            }
            else {
            System.out.println("position" + " " + position +" " + "already taken! choose another position");
            }
                break;

            case "4":
               if (board[1][0] == '4'){
                board[1][0] = 'O';
            }
            else {
            System.out.println("position" + " " + position +" " + "already taken! choose another position");
            }
                break;

            case "5":
               if (board[1][1] == '5'){
                board[1][1] = 'O';
            }
            else {
            System.out.println("position" + " " + position +" " + "already taken! choose another position");
            }
                break;

            case "6":
                if (board[1][2] == '6'){
                board[1][2] = 'O';
            }
            else {
            System.out.println("position" + " " + position +" " + "already taken! choose another position");
            }
                break;

            case "7":
               if (board[2][0] == '7'){
                board[2][0] = 'O';
            }
            else {
            System.out.println("position" + " " + position +" " + "already taken! choose another position");
            }
                break;

            case "8":
                if (board[2][1] == '8'){
                board[2][1] = 'O';
            }
            else {
            System.out.println("position" + " " + position +" " + "already taken! choose another position");
            }
                break;

            case "9":
                if (board[2][2] == '9'){
                board[2][2] = 'O';
            }
            else {
            System.out.println("position" + " " + position +" " + "already taken! choose another position");
            }
                break;
            default:
                System.out.println("Invalid position!");
                break;

                
        }
    }










}
