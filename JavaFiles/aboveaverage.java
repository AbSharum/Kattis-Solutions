import java.util.Scanner;
import java.util.LinkedList;
public class aboveaverage {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String line = scan.nextLine();
        String[] tokens = line.split("\s");
        float averageScore = 0;
        int i = 0;
        int students;
        int aboveAvg = 0;
        LinkedList<Integer> scores = new LinkedList<>();
        LinkedList<Float> totalAbv = new LinkedList<>();
        int cases = Integer.parseInt(tokens[0]);
        while (i < cases) {
            scores = new LinkedList<>();
            line = scan.nextLine();
            tokens = line.split("\s");
            students = Integer.parseInt(tokens[0]);
            for (int j = 1; j <= students; j++) {
                averageScore += Integer.parseInt(tokens[j]);
                scores.add(Integer.parseInt(tokens[j]));
            }
            averageScore = averageScore/students;
            for (int j = 0; j < students; j++) {
                if (scores.get(j) > averageScore) {
                    aboveAvg++;
                }
            }
            averageScore = (float) aboveAvg/students;
            totalAbv.add(averageScore*100);
            i++;
            aboveAvg = 0;
        }
        for (Float f : totalAbv) {
            System.out.printf("%.3f",f);
            System.out.print("%\n");
        }
        scan.close();
    }
}
