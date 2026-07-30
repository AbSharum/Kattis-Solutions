import java.util.LinkedList;
import java.util.Random;

public class Graph {
    public static void main(String[] args) {
        LinkedList<Integer>[] adjList = new LinkedList[5];
        for (int i = 0; i < adjList.length; i++) {
            adjList[i] = new LinkedList<Integer>();
            for (int j = 0; j < 2; j++) {
                adjList[i].add(new Random().nextInt(1,6));
            }
        }
        printList(adjList);
    }

    public static void printList(LinkedList<Integer>[] list) {
        for (int i = 0; i < list.length; i++) {
            System.out.print("List" + (i + 1) + ": ");
            for (int j = 0; j < list[i].size(); j++) {
                System.out.print(list[i].get(j)+", ");
            }
            System.out.println();
        }
    }
}