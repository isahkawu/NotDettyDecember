public class TreeArt {

public static void main(String[] args){

char [][] Tree = new char [18][18];

for (int row = 0; row < Tree.length; row++){
  for (int column = 0; column < Tree[row].length; column++){
  
    Tree[row][column] = ' ';
  
  }

}

for (int row = 0; row < 18; row++){

  Tree[0][row] = '+';
  Tree[14][row] = '+';


}


for (int column = 1; column < 14; column++){

  Tree[column][0] = '|';
  Tree[column][17] = '|';


}


Tree[2][6] = '/';
Tree[3][5] = '/';
Tree[4][4] = '/';
Tree[5][3] = '/';


Tree[2][7] = '\\';
Tree[3][8] = '\\';
Tree[4][9] = '\\';
Tree[5][8] = '\\';


Tree[5][4] = '_';
Tree[5][5] = '_';
Tree[5][6] = '_';
Tree[5][7] = '_';


Tree[6][3] = '|';
Tree[7][3] = '|';
Tree[8][3] = '|';


Tree[8][4] = '_';
Tree[8][5] = '_';
Tree[8][6] = '_';
Tree[8][7] = '_';


Tree[6][8] = '|';
Tree[7][8] = '|';
Tree[8][8] = '|';


Tree[6][5] = '[';
Tree[6][6] = ']';


Tree[10][3] = '_';
Tree[10][4] = ' ';
Tree[10][5] = '_';
Tree[10][6] = ' ';
Tree[10][7] = '_';

Tree[11][3] = '_';
Tree[11][4] = ' ';
Tree[11][5] = '_';
Tree[11][6] = ' ';
Tree[11][7] = '_';

Tree[10][4] = '^';
Tree[10][6] = '^';

Tree[9][4] = '_';
Tree[9][5] = '_';
Tree[9][6] = '_';

Tree[11][2] = '|';


Tree[11][8] = '|';


Tree[11][4] = 'X';
Tree[11][6] = 'X';

Tree[12][4] = 'O';
Tree[12][6] = 'O';


Tree[9][12] = 'O';
Tree[10][12] = '|';
Tree[11][12] = '|';
Tree[12][11] = '/';
Tree[12][12] = ' ';
Tree[12][13] = '\\';

Tree[10][11] = '/';
Tree[11][12] = '\\';
Tree[10][13] = '\\';












for (int row = 0; row < Tree.length; row++){
  for (int column = 0; column < Tree[row].length; column++){
  
System.out.print(Tree[row][column]);

}
System.out.println();
}



}


}
