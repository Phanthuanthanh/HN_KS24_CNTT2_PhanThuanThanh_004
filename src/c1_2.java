import java.util.Scanner;
class c1_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Nhap chuoi
        System.out.print("Nhap chuoi: ");
        String str = sc.nextLine();

        boolean check = true;
        int n = str.length();

        // So sanh ky tu dau va cuoi
        for (int i = 0; i < n / 2; i++) {
            if (str.charAt(i) != str.charAt(n - 1 - i)) {
                check = false;
                break;
            }
        }

        // Ket qua
        if (check) {
            System.out.println("Chuoi doi xung");
        } else {
            System.out.println("Chuoi khong doi xung");
        }
        sc.close();
    }
}