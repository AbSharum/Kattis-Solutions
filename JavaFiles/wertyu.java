import java.util.Scanner;
import java.util.HashMap;
import java.util.LinkedList;
public class wertyu {
    public static void main(String[] args) {
        HashMap<Character,Character> keys = new HashMap<>();
        LinkedList<String> outputs = new LinkedList<>();
        Scanner scan = new Scanner(System.in);
        String line;
        String outpuString;
        keys.put('w', 'q');
        keys.put('e', 'w');
        keys.put('r', 'e');
        keys.put('t', 'r');
        keys.put('y', 't');
        keys.put('u', 'y');
        keys.put('i', 'u');
        keys.put('o', 'i');
        keys.put('p', 'o');
        keys.put('[', 'p');
        keys.put(']', '[');
        keys.put('\\', ']');
        
        keys.put('s', 'a');
        keys.put('d', 's');
        keys.put('f', 'd');
        keys.put('g', 'f');
        keys.put('h', 'g');
        keys.put('j', 'h');
        keys.put('k', 'j');
        keys.put('l', 'k');
        keys.put('\'',';');
        keys.put(';', 'l');
        
        keys.put('x', 'z');
        keys.put('c', 'x');
        keys.put('v', 'c');
        keys.put('b', 'v');
        keys.put('n', 'b');
        keys.put('m', 'n');
        keys.put(',', 'm');
        keys.put('.', ',');
        keys.put('/', '.');
        
        keys.put('1', '`');
        keys.put('2', '1');
        keys.put('3', '2');
        keys.put('4', '3');
        keys.put('5', '4');
        keys.put('6', '5');
        keys.put('7', '6');
        keys.put('8', '7');
        keys.put('9', '8');
        keys.put('0', '9');
        keys.put('-', '0');
        keys.put('=', '-');
        keys.put(' ',' ');
        
        while (!(line = scan.nextLine()).isEmpty()) {
            line = line.toLowerCase();
            outpuString = "";
            if (line.contains("a") || line.contains("z") || line.contains("q")) {
                break;
            }
            for (int i = 0; i < line.length(); i++) {
                char temp = line.charAt(i);
                if (keys.containsKey(temp)) {
                    outpuString += keys.get(temp);
                }
            }
            outputs.add(outpuString.toUpperCase());
        }
        scan.close();
        for (String string : outputs) {
            System.out.println(string);
        }

        

    }
    
}
