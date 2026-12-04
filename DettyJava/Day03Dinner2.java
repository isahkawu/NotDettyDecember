public class Day03Dinner2 {

    public static void main(String[] args) {

        int first = 0;
        int second = 1;

        while (first <= 100) {

            System.out.println(first);

            int next = first + second;

            first = second;
            second = next;
        }
    }
}
