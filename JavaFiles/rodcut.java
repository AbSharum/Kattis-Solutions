import java.util.HashMap;
import java.util.Hashtable;
public class rodcut {
    private static HashMap<String, Integer> memo = new HashMap<>();
    public static void main(String[] args) {
        Hashtable<Integer,Integer> ht = new Hashtable<>();
        int[] prices = {3,5,8,11,12};
        int[] options = {2,3,5,6,8};
        int n = 15;
        long start = System.currentTimeMillis();
        System.out.println("Max profit (Memoized): " + rodCut(prices, options, n, ht));
        System.out.println("Time taken (Memoized): " + (System.currentTimeMillis() - start) / 1000.0 + "s");
        start = System.currentTimeMillis();
        System.out.println("Max profit (Recursive): " + rodCutN(prices, n));
        double mins = (System.currentTimeMillis() - start) /1000;
        double seconds = 0;
        if (mins >= 60) {
            mins /= 60.0;
            seconds = mins % 60;
        } else {
            seconds = mins;
            mins = 0;
        }
        System.out.printf("Time taken (Recursive): %.0f minutes %.0f seconds",mins,seconds);
   
    }

    public static int rodCut(int[] prices,int[]options,int n,Hashtable<Integer,Integer> ht) {
        if (ht.containsKey(n)) {
            return ht.get(n);
        }

        if( n == 0 ) {
            return 0;
        }

        int q = Integer.MIN_VALUE;
        for (int i = 0; i < options.length; i++) {
            // If the length is greater or equal to our current option calculate the max of that option
            if(n >= options[i]){
                q = Math.max(q, prices[i] + rodCut(prices,options, n - options[i], ht));
            }
        }
        ht.put(n, q);
        return q;
    }

    public static int rodCutN(int[] prices, int n) {
        if (n == 0) {
            return 0;
        }
        int q = Integer.MIN_VALUE;

        for (int i = 1; i <= n; i++) {
            if (i <= prices.length) {
                q = Math.max(q, prices[i-1] + rodCutN(prices, n-i));
            }
        }
        return q;
    }
}
