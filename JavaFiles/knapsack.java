public class knapsack {
    public static void main(String[] args) {
        int[][] table = new int[6][16];
        int[] items = {0,1,3,5,6,8};
        int i,j;
        int k = 1;

        for (i = 0; i < items.length; i++) {
            for(j = 0; j < table[i].length; j++) {
                k = 1;
                if (i > 0 && j >= items[i]) {
                    k = table[i-1][j] + table[i][j-items[i]];
                } else if (i > 0) {
                    k = table[i-1][j];
                }
                table[i][j] = k;
            }
        }

        for (i = 0; i < table.length; i++) {
            System.out.println("-----------------------------------------------------------------");
            for(j = 0; j < table[i].length; j++) {
                if (j == 0) System.out.print("|");
                System.out.printf("%-3d|", table[i][j]);
            }
            System.out.println();
            
            }
        }
}
