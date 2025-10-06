import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        List<Integer> numberList = new ArrayList<>();
        
        System.out.println("--- Sum of Integers with Autoboxing ---");
        System.out.println("Enter integers one per line (or type 'done' to calculate the sum):");

        
        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("done")) {
                break;
            }

            if (input.isEmpty()) {
                continue;
            }

            try {
                
                int primitiveInt = Integer.parseInt(input); 

                
                numberList.add(primitiveInt); 
                
                System.out.println("Added: " + primitiveInt);

            } catch (NumberFormatException e) {
                System.out.println("Invalid input: '" + input + "' is not a valid integer. Try again.");
            }
        }
        
        scanner.close();

        
        long totalSum = calculateSum(numberList);

        System.out.println("\n-------------------------------------------");
        System.out.println("Total numbers processed: " + numberList.size());
        System.out.println("The total sum is: " + totalSum);
        System.out.println("-------------------------------------------");
    }
    

    private static long calculateSum(List<Integer> numbers) {
        long sum = 0;
        
        
        for (int num : numbers) {
            sum += num;
        }
        return sum;
    }
}
