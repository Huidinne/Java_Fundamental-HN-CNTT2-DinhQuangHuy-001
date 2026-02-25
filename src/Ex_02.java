import java.util.Scanner;
public class Ex_02 {
    public void countFrequency(int[] arr, int n) {
        int[] frequency = new int[100];
        for (int i = 0; i < n; i++) {
            frequency[arr[i]]++;
        }
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > 0) {
                System.out.println("Số " + i + " xuất hiện: " + frequency[i] + " lần");
            }
        }
    }
    public void findDuplicate(int[] arr, int n) {
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] == arr[j]) {
                    System.out.println("Số trùng lặp: " + arr[i]);
                    return;
                }
            }
        }
        System.out.println("Không có số trùng lặp");
    }
    public static void main(String[] args) {
        Ex_02 main = new Ex_02();
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập số lượng phần tử: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        System.out.println("Nhập các phần tử:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        main.countFrequency(arr, n);
        main.findDuplicate(arr, n);
    }
}
