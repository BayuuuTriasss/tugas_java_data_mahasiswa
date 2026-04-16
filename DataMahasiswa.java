import java.util.Scanner;

public class DataMahasiswa {

    public static String cekStatusUmur(int umur) {
        if (umur >= 18) {
            return "Dewasa";
        } else {
            return "Muda";
        }
    }

    public static String cekStatusMahasiswa(int umur, int angkatan) {
    if (umur > 22 && angkatan <= 2022) {
        return "In Danger";
    } else if (umur <= 22 && angkatan >= 2023) {
        return "Aman";
    } else {
        return "Tidak Terkategori";
    }
}
    public static void main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {
            System.out.println("<<<<<<<< INPUT DATA MAHASISWA >>>>>>>>");

            System.out.print("Siapa nama Anda?          : ");
            String nama = input.nextLine();

            System.out.print("Berapa umur Anda?         : ");
            int umur = input.nextInt();

            System.out.print("Angkatan ke-berapa Anda?  : ");
            int angkatan = input.nextInt();

            input.nextLine();

            System.out.print("Apa prodi Anda?           : ");
            String prodi = input.nextLine();

            String statusUmur = cekStatusUmur(umur);
            String statusMhs = cekStatusMahasiswa(umur, angkatan);

            System.out.println();
            System.out.println("<<<<<<<< MAHASISWA >>>>>>>>");
            System.out.println("Nama Mahasiswa          : " + nama);
            System.out.println("Umur Mahasiswa          : " + umur);
            System.out.println("Angkatan Mahasiswa      : " + angkatan);
            System.out.println("Prodi Mahasiswa         : " + prodi);
            System.out.println("Status Umur Mahasiswa   : " + statusUmur);
            System.out.println("Status Kuliah Mahasiswa : " + statusMhs);

            System.out.println("");
            System.out.println("Hai Nama saya " + nama + " Umur ku " + umur + " Aku dari Angkatan " + angkatan + " Prodi ku adalah " + prodi);

            input.nextLine();

            input.close();
        }
    }
}