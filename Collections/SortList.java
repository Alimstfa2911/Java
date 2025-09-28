import java.util.*;

public class SortList {
    public static void main(String args[]) {
        ArrayList<Integer> numbers =  new ArrayList<>();
        numbers.add(10);
        numbers.add(45);
        numbers.add(67);
        numbers.add(23);

        Collections.sort(numbers);
        System.out.println("Sorted Ascending : " + numbers);

        Collections.sort(numbers, Collections.reverseOrder());
        System.out.println("Sorted descending : " + numbers);

    }
}