import java.util.Scanner;

public class kalkulator_bego {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("MASUKAN ANGKA PERTAMA: ");
        String angka = input.nextLine();

        System.out.print("MASUKAN OPERASI: ");
        String proses = input.nextLine();

        System.out.print("MASUKAN ANGKA KEDUA: ");
        String angka1 = input.nextLine();

        System.out.print(angka + " " + proses + " " + angka1);
    }
}
