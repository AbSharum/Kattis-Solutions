public class fizzbuzz {
    public static void main(String[] args) {
        String output;
        for (int i = 1; i <= 100; i++) {
            output = "";
            if(i % 3 == 0) output += "Fizz";
            if(i % 5 == 0) output += "Buzz";
            if(i % 11 == 0) output += "Bazz";
            if(i % 15 == 0) output += "Bezz";
            if(output.isEmpty()) output = Integer.toString(i);
            System.out.println(output);
        
        }
    }
}
