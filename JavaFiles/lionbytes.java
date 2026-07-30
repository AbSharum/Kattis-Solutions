import java.util.Hashtable;
public class lionbytes {
    public static void main(String[] args) {
        Hashtable<Integer,Integer> ht = new Hashtable<>();
        int[] prices = {2,5,8,11,12};
        int[] options = {1,3,5,6,8};
        int n = 12;
        long start = System.currentTimeMillis();
        System.out.println("Max profit (Memoized): ");
        System.out.println("Time taken (Memoized): " + (System.currentTimeMillis() - start) / 1000.0 + "s");

        start = System.currentTimeMillis();
        System.out.println("Max profit (Bottom-Up): ");
        System.out.println("Time taken (Bottom-Up): " + (System.currentTimeMillis() - start) / 1000.0 + "s");
    }
}
