import java.util.Scanner;
class c1_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Nhap chuoi
        System.out.print("Nhap chuoi: ");
        String str = sc.nextLine();

        int letter = 0;
        int digit = 0;
        int special = 0;

        // Duyet tung ky tu
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (Character.isLetter(ch)) {
                letter++;
            } else if (Character.isDigit(ch)) {
                digit++;
            } else {
                special++;
            }
        }

        // Ket qua
        System.out.println("So chu cai: " + letter);
        System.out.println("So chu so: " + digit);
        System.out.println("So ky tu dac biet: " + special);
        sc.close();
    }
}