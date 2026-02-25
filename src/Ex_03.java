import java.util.Scanner;
public class Ex_03 {
    public boolean isSubarray(int[] A, int[] B) {
        int indexA = 0, indexB = 0;
        while (indexA < A.length && indexB < B.length) {
            if (A[indexA] == B[indexB]) {
                indexB++;
            }
            indexA++;
        }
        return indexB == B.length;
    }
    public static void main(String[] args) {
        Ex_03 main = new Ex_03();
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập số lượng phần tử của mảng A: ");
        int N = scanner.nextInt();
        int[] A = new int[N];
        System.out.println("Nhập các phần tử của mảng A:");
        for (int i = 0; i < N; i++) {
            A[i] = scanner.nextInt();
        }
        System.out.print("Nhập số lượng phần tử của mảng B: ");
        int M = scanner.nextInt();
        int[] B = new int[M];
        System.out.println("Nhập các phần tử của mảng B:");
        for (int i = 0; i < M; i++) {
            B[i] = scanner.nextInt();
        }
        boolean result = main.isSubarray(A, B);
        if (result) {
            System.out.println("Mảng B là một mảng con của mảng A");
        } else {
            System.out.println("Mảng B không phải là một mảng con của mảng A");
        }
    }
}
