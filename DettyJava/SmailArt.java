
public class SmailArt{

public static void main(String[] args){

char [][] shape = new char[8][8];

for (int row = 0; row < 8; row++) {
for (int column = 0; column < 8; column++){

  shape[row][column] = ' ';
}

}

for (int column = 0; column < 8; column++){
shape[0][column] = '+';
shape[7][column] = '+';
}


for (int row = 1; row < 7; row++){

shape[row][0] = '|';
shape[row][7] = '|';

}



shape[1][2] = '-';
shape[1][3] = '-';

shape[1][4] = '-';


shape[2][1] = '/';
shape[3][1] = '|';
shape[4][1] = '|';
shape[5][2] = '\\';


shape[5][3] = '_';


shape[5][4] = '/';
shape[4][5] = '|';
shape[3][5] = '|';
shape[2][5] = '\\';

shape[3][3] = 'o';



for (int row = 0; row < shape.length; row++) {
for (int column = 0; column < shape[row].length; column++){


System.out.print(shape[row][column]);



}
System.out.println();
}

}

}
