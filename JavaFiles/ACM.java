import java.util.Scanner;
import java.util.Hashtable;
import java.util.HashSet;
public class ACM {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int solved = 0;
        String input;
        int mins;
        String ans;
        String correct;
        boolean newIn;     
        int totalmin = 0;
        String[] tokens = new String[3];
        HashSet<String> correctAns = new HashSet<>();
        Hashtable<String,Integer> ansMins = new Hashtable<>();
        Hashtable<String,Integer> wrongCounts = new Hashtable<>();
        
       
        while (true) {
            input = scan.nextLine();
            tokens = input.split("\s");
            try {
                if (Integer.parseInt(tokens[0]) == -1) break;
            } catch (Exception e) {
            }

            mins = Integer.parseInt(tokens[0]);
            ans = tokens[1];
            correct = tokens[2];

            if(!wrongCounts.containsKey(ans)) {
                wrongCounts.put(ans, 0);
            }

            if (ansMins.containsKey(ans)) {
                newIn = false;
                solved += checkCorrect(mins, ans, correct, ansMins, correctAns, newIn,wrongCounts);
            } else {
                ansMins.put(ans, mins);
                newIn = true;
                solved += checkCorrect(mins, ans, correct, ansMins, correctAns ,newIn,wrongCounts);
            }

            
        }

        
        for (String token : correctAns) {
            if (wrongCounts.get(token) != 0) {
                totalmin += ansMins.get(token) + 20 * wrongCounts.get(token);
            } else {
                totalmin += ansMins.get(token);
            }
        }
        
        System.out.println(solved + " " + totalmin);
        scan.close();
    }

    public static int checkCorrect(int mins, String ans, String correct, Hashtable<String,Integer> ansMins, HashSet<String> correctAns, boolean newIn, Hashtable<String,Integer> wrongCounts) {
        if (correct.equalsIgnoreCase("right")) {
            if (!newIn) {
                ansMins.put(ans, mins);
            }
            if (!correctAns.contains(ans)) {
                correctAns.add(ans);
            }
            return 1;
        } else {
            wrongCounts.put(ans, wrongCounts.get(ans)+1);
            return 0;
        }
    }


}
