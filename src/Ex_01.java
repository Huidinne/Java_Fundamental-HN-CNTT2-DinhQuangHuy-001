import java.util.Scanner;
public class Ex_01 {
    public int sumOfNumbersInString(String input) {
        int sum = 0;
        String[] parts = input.split("\\D+");
        for (String part : parts) {
            if (!part.isEmpty()) {
                sum += Integer.parseInt(part);
            }
        }
        return sum;
    }
    public void countCharacterFrequency(String input) {
        int[] frequency = new int[100];
        if (input.isEmpty()) {
            System.out.println("Không nhập nội dung");
            return;
        }
        for (char c : input.toCharArray()) {
            frequency[c]++;
        }
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > 0) {
                System.out.println((char) i + ": " + frequency[i]);
            }
        }
    }
    public static void main(String[] args) {
        Ex_01 main = new Ex_01();
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập một chuỗi: ");
        String input = scanner.nextLine();
        int result = main.sumOfNumbersInString(input);
        System.out.println(result);
        main.countCharacterFrequency(input);
    }
}