import java.util.Scanner;
public class espresso {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String[] line = scan.nextLine().split("\s");
        int orders = Integer.parseInt(line[0]);
        int tankSize = Integer.parseInt(line[1]);
        int refills = 0;
        int currentTankSize = tankSize;
        String order = null;
        int orderSize = 0;

        for (int i = 0; i < orders; i++) {
            order = scan.nextLine();
            for (int j = 0; j < order.length(); j++) {
            }
            try {
                orderSize = Integer.parseInt(order);
            } catch (Exception e) {
                orderSize = (order.charAt(0)-48) + 1;
            }

            if (currentTankSize - orderSize < 0) {
                currentTankSize = tankSize;
                refills++;
            }
            currentTankSize -= orderSize;
        }
        System.out.println(refills);
    }
}
