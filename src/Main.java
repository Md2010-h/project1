//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.


import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;




void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.

// for print the shape of table
    int table [][] = {
            {1,2,3}
            ,{4,5,6}
            ,{7,8,9}};


    for(int row = 0; row<3;row++ ){
        for(int column = 0; column<3; column++){

            System.out.print(table[row][column] + " | ");

        }
        System.out.println();
        System.out.println("--- --- ---");

    }
    System.out.println();

    // the board game

        char [] [] mainBoard = {{' ', '|', ' ', '|', ' '},
                                {'-', '+','-','+','-'},
                                {' ', '|', ' ', '|', ' '},
                                {'-', '+','-','+','-'},
                                {' ', '|', ' ', '|', ' '}};



                   printBoard(mainBoard);
    Scanner input =new Scanner(System.in);


    // for save player and computer choices

     ArrayList<Integer> playerPlace = new ArrayList<Integer>();
     ArrayList<Integer> computerPlace = new ArrayList<Integer>();

// while loop for continue play game
                   while(true){

                       System.out.println("Enter your place from 1 to 9: ");


                       int place = input.nextInt();


                    // check if the player choice the number in the range
                       // and check if the player or computer do not choice busy place

                       while(  place < 1 || place>9 || playerPlace.contains(place) || computerPlace.contains(place)){
                          if(place < 1 || place>9){
                              System.out.println("Please enter number from 1 to 9");
                          }else {
                              System.out.println("the please you choice are used choice another place");

                          }
                           place = input.nextInt();
                       }




                        //player round
                       placeChoices(mainBoard, place, "player",playerPlace,computerPlace);
                       String result = checkWin(playerPlace,computerPlace);
                       if(result.length()>0){
                           printBoard(mainBoard);
                           System.out.println(result);
                           break;
                       }

                       //computer round by using random
                       Random randomNumber = new Random();
                       int computerChoice = randomNumber.nextInt(9)+1;
                       while(playerPlace.contains(computerChoice) || computerPlace.contains(computerChoice)){
                           computerChoice = randomNumber.nextInt(9)+1;

                       }
                       placeChoices(mainBoard, computerChoice, "computer",playerPlace,computerPlace);
                       // end computer round

                       printBoard(mainBoard);

                        result = checkWin(playerPlace,computerPlace);
                       if(result.length()>0){
                           System.out.println(result);
                        break;
                       }
                   }



}// end main method

// method for print board
static void printBoard(char [][] mainBoard){
    for(char [] r : mainBoard){
        for(char c : r){
            System.out.print(c);
        }
        System.out.println();
    }
}


// method for save player choice and send the letter

static void placeChoices(char [][] mainBoard, int place,String user,
                         ArrayList<Integer> playerPlace,ArrayList<Integer> computerPlace){

    char playerLetter = ' ';

    if(user.equals("player")){
        playerLetter= 'X';
        playerPlace.add(place);
    } else if (user.equals("computer")) {
        playerLetter='O';
        computerPlace.add(place);
    }

    switch(place){
        case 1:
            mainBoard[0][0]=playerLetter;
            break;
        case 2:
            mainBoard[0][2]=playerLetter;
            break;
        case 3:
            mainBoard[0][4]=playerLetter;
            break;
        case 4:
            mainBoard[2][0]=playerLetter;
            break;
        case 5:
            mainBoard[2][2]=playerLetter;
            break;
        case 6:
            mainBoard[2][4]=playerLetter;
            break;
        case 7:
            mainBoard[4][0]=playerLetter;
            break;
        case 8:
            mainBoard[4][2]=playerLetter;
            break;
        case 9:
            mainBoard[4][4]=playerLetter;
            break;
        default:
            break;




    }


}

//method for check win

static String checkWin(ArrayList<Integer> playerPlace, ArrayList<Integer> computerPlace) {


    int win[][] = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9},
            {1, 4, 7},
            {2, 5, 8},
            {3, 6, 9},
            {1, 5, 9},
            {7, 5, 3}
    };


    for (int[] l : win) {
        if (playerPlace.contains(l[0]) && playerPlace.contains(l[1]) && playerPlace.contains(l[2])) {
            return "congratulations you win";
        } else if (computerPlace.contains(l[0]) && computerPlace.contains(l[1]) && computerPlace.contains(l[2])) {
            return "computer win";
        }
    }

            if(playerPlace.size() + computerPlace.size() == 9){
                return "Draw";
            }


return "";
}

