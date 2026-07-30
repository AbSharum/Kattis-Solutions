import java.util.Hashtable;
import java.util.Scanner;
public class simplicity {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Hashtable<Character,Integer> seen = new Hashtable<>();
        String input = scan.nextLine();
        int removed = 0;
        int simplicity = 0;
        for (int i = 0; i < input.length(); i++) {
            char letter = input.charAt(i);
            if(seen.contains(letter)) {
                seen.put(letter, seen.get(letter) + 1);
            } else {
                seen.put(letter, 1);
            }
        }
       for (int simp : seen.values()) {
            simplicity += simp;
       }
       while (simplicity > 2 || simplicity != 1) {
           simplicity -= findMax(seen, input);
           removed++;
        }
        
        // if (removed > 1) {
        //     removed -= 1;
        // }
        System.out.println(removed);
        scan.close();

    
    }

    public static int findMax(Hashtable<Character,Integer> ht, String input) {
        int max = 0;
        for (int i = 0; i < input.length(); i++) {
            if (ht.containsKey(input.charAt(i)) && ht.get(input.charAt(i)) > max) {
                max = ht.get(input.charAt(i));
                ht.remove(input.charAt(i));
            }
        }
        return max;
    }
}
