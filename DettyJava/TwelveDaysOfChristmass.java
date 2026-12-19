public class TwelveDaysOfChristmass {

  

public void DaysOfmonth(int days){


        switch (days) {
 
            case 1:
            
    System.out.print("On the First Day of Christmass, My True Love Sent To Me: ");
 
              break;
              
         case 2:
            
    System.out.print("On the Second Day of Christmass, My True Love Sent To Me: ");
 
              break;
              
           case 3:
            
    System.out.print("On the Third Day of Christmass, My True Love Sent To Me: ");
 
              break;
              
           case 4:
            
    System.out.print("On the Fouth Day of Christmass, My True Love Sent To Me: ");
 
              break;
          
          case 5:
            
    System.out.print("On the Fifth Day of Christmass, My True Love Sent To Me: ");
 
              break;
  
         case 6:
            
    System.out.print("On the Sixth Day of Christmass, My True Love Sent To Me: ");
 
              break;
                        
         case 7:
            
    System.out.print("On the Seventh Day of Christmass, My True Love Sent To Me: ");
 
              break;
              
         case 8:
            
    System.out.print("On the Eigth Day of Christmass, My True Love Sent To Me: ");
 
              break;
              
         case 9:
            
    System.out.print("On the Ninth Day of Christmass, My True Love Sent To Me: ");
 
              break;
                       
         case 10:
            
    System.out.print("On the Tenth Day of Christmass, My True Love Sent To Me: ");
 
              break; 
              
         case 11:
            
    System.out.print("On the Eleventh Day of Christmass, My True Love Sent To Me: ");
 
              break;
              
        case 12:
            
    System.out.print("On the Twelve Day of Christmass, My True Love Sent To Me: ");
 
              break;
              
              
 }
 
 
 
 
 }
 
 public void christmassGift(int days){

      switch (days) {
      
      
            case 1:
            
    System.out.print("Partridge in a Pear Tree: ");
                break;
            case 2:
            
    System.out.print("Two Turtle Dove: ");
                break;
            case 3:
            
    System.out.print("Three French Hens: ");
                 break;
            case 4:
            
    System.out.print("Four Calling Birds: ");
               break;
        case 5:
            
    System.out.print("Five Gold Rings: ");
               break;
      case 6:
            
    System.out.print("Six Geese are Laying: ");
                 break;
      case 7:
            
    System.out.print("Seven Swans are Swimming: ");
                 break;
      case 8:
            
    System.out.print("Eigth maids are milking: ");
               break;
      case 9:
            
    System.out.print("Nin Laddies Dancing: ");
               break;
      case 10:
            
    System.out.print("Ten Lords are Leaping: ");
               break;
      case 11:
            
    System.out.print("Eleven Pipers Pipping: ");
    
      case 12:
             
    System.out.print("Twelve Drummers Drumming: ");
    
      break;
    
  
      }
System.out.println();  
  
}


  public static void main(String [] args){
  
  TwelveDaysOfChristmass songs = new TwelveDaysOfChristmass();
  
 int christmass = 12;
  
for (int days= 1; days <= christmass; days++){



    songs.DaysOfmonth(days);
    
    songs.christmassGift(days);
    
    System.out.println();

}

}

}

