import java.util.Scanner;
class c2_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Nhap n phan tu
        System.out.print("Nhap n: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        // Nhap cac phan tu
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        boolean check = true;

        // Kiem tra doi xung
        for (int i = 0; i < n / 2; i++) {
            if (arr[i] != arr[n - 1 - i]) {
                check = false;
                break;
            }
        }

        // Ket qua
        if (check) {
            System.out.println("Mang doi xung");
        } else {
            System.out.println("Mang khong doi xung");
        }
        sc.close();
    }
}