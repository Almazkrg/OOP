import java.util.Scanner;

class Data {
    private double sum;
    private double max;
    private int count;
        public Data() {
        sum = 0;
        max = Double.NEGATIVE_INFINITY;
        count = 0;
    }

    public void add(double value) {
        sum += value;
        count++;

        if (value > max) {
            max = value;
        }
    }

    public double getAverage() {
        if (count == 0) {
            return 0;
        }
        return sum / count;
    }

    public double getMax() {
        if (count == 0) {
            return 0;
        }
        return max;
    }
}
public class Analyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Data data = new Data();

        while (true) {
            System.out.print("Enter number (Q to quit): ");
            String input = sc.nextLine();

            if (input.equalsIgnoreCase("Q")) {
                break;
            }

            try {
                double value = Double.parseDouble(input);
                data.add(value);
            } catch (Exception e) {
                System.out.println("Incorrect input, try again.");
            }
        }

        System.out.println("Average = " + data.getAverage());
        System.out.println("Maximum = " + data.getMax());

        sc.close();
    }
}