/* import java.security.SecureRandom;

public class RandomDice{
public static void main(String [] args) {

SecureRandom RandomNumber = new SecureRandom();

for (int counter = 1; counter <= 20; counter++){

int face = 1 + RandomNumber.nextInt(6);

System.out.print(face + " ");

if (counter % 5 == 0) {

System.out.println();

}


}

}

}

*/port java.security.SecureRandom;
public class RandomDice{
public static void main(String [] args) {

SecureRandom RandomNumber = new SecureRandom();

int [] frequent = new int [13];

for (int count = 1; count <= 30000000; count++){

  int face1 = 1 + RandomNumber.nextInt(6);
  int face2 = 1 + RandomNumber.nextInt(6);
  
  int sum = face1 + face2;
  
 frequent[sum]++;
 
  
  }
  
  System.out.println("face\tfrequent");

  
  for (int count = 1; count <= 12; count++){

 
System.out.println(count + "\t" + frequent[count]);


  
 
}





im
}

}





























