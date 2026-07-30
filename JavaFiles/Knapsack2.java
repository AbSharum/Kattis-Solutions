import java.util.Scanner;

public class Knapsack2 {
    static int[] values;
    static int[] weights;
    static int[][] sols;
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String in;
        String[] tokens;
        int capacity;
        int numItems;

        while(!(in = scan.nextLine()).isEmpty()) {
            tokens = in.split("\s");
            capacity = Integer.parseInt(tokens[0]);
            numItems = Integer.parseInt(tokens[1]);
            values = new int[numItems];
            weights = new int[capacity];
            sols = new int[numItems][capacity];

            for (int i = 0; i < numItems; i++) {
                values[i] = scan.nextInt();
                weights[i] = scan.nextInt();
            }

            for (int i = 0; i < sols.length; i++) {
             
                for (int j = 0; j < sols[i].length; j++) {
                    int k = 0;
                    if( j >= weights[i]) {
                        k = values[i];
                    }
                    if(i > 0 && j >= weights[i]) {
                        k = values[i] + sols[i-1][j+1-weights[i]];
                    } else if (i > 0 ) {
                        k = sols[i-1][j];
                    }
                    sols[i][j] = k;
                     
                }
            }

            for (int i = 0; i < numItems; i++) {
                for (int j = 0; j < capacity; j++) {
                    System.out.print(sols[i][j]+"|");
                }
                System.out.println();
            }
        }
        scan.close();
    }
}