import java.util.Scanner;
class c2_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Nhap n phan tu
        System.out.print("Nhap n: ");
        int n = sc.nextInt();
        int[] arr = new int[n] ;

        // Nhap cac phan tu
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int max = 0 ;
        int result = arr[0];

        // Dem so xuat hien tung phan tu
        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = 0; j < n; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            }

            // Khi tim duoc so lan xuat hien lon hon
            if (count > max) {
                max = count;
                result = arr[i];
            }
        }

        // Ket qua
        System.out.println("So xuat hien nhieu nhat: " + result);
        sc.close();
    }
}