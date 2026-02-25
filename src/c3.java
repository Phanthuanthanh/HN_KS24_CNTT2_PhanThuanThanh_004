import java.util.Scanner;
class c3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Nhập số phần tử
        System.out.print("Nhap so phan tu: ");
        int n = sc.nextInt();

        int[] A = new int[n];

        // Nhập mảng
        for (int i = 0; i < n; i++) {
            A[i] = sc.nextInt();   // sửa arr -> A
        }

        // Nhập K
        System.out.print("Nhap K: ");
        int K = sc.nextInt();
    }
}