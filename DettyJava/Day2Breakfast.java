public class Day2Breakfast {

    
    public static boolean isInLove(int flower1, int flower2) {

        return (flower1 % 2) != (flower2 % 2);
    }

    public static void main(String[] args) {
        
        System.out.println(isInLove(4, 4));  
      
    }
}
