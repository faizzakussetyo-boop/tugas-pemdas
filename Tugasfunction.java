import java.util.Scanner;

public class Tugasfunction {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner (System.in);
        boolean lanjut = true;

        while (lanjut){
            System.out.println("mau menghitung luas apa?");
            System.out.println("1. luas persegi/persegi panjang");
            System.out.println("2. luas segitiga");
            System.out.println("3. luas lingkaran");
            System.out.println("4. keluar");
            System.out.print("masukan jawaban anda = ");
            int pilihan = input.nextInt();

            switch (pilihan){
                case 1:
                    System.out.println("\nanda ingin menghitung luas apa: ");
                    System.out.println("1. persegi");
                    System.out.println("2. persegi panjang");
                    System.out.print("jawaban anda (1/2) = ");
                    int pilihan1 = input.nextInt();
                    switch (pilihan1){
                        case 1:
                        System.out.print("masukan panjang sisi = ");
                        int panjangsisi = input.nextInt();
                        luaspersegi(panjangsisi);
                        break;
                        case 2:
                        System.out.print("masukan panjang sisi = ");
                        int panjangsisi1 = input.nextInt();
                        System.out.print("masukan lebar sisi = ");
                        int panjanglebar = input.nextInt();
                        luaspersegi(panjangsisi1,panjanglebar);
                        break;
                    }
                    break;
                case 2:
                luassegitiga();
                break;
                case 3:
                luaslingkaran();
                break;
                case 4:
                lanjut = false;
                break;
                default:
                System.out.println("input anda salah");
                    break;
            }
        }
    }

    static void luaspersegi (int panjang){
        int luaspesegi = panjang*panjang;
        System.out.println("luas = "+luaspesegi);
    }
    static void luaspersegi (int panjang,int panjanglebar){
        int luaspesegi = panjang*panjanglebar;
        System.out.println("luas = "+luaspesegi);
    }
    static void luassegitiga (){
        Scanner input = new Scanner(System.in);
        System.out.print("masukan tinggi segitiga = ");
        int tinggi = input.nextInt();
        System.out.print("masukan panjang alas segitiga = ");
        int alas = input.nextInt();
        double luas = (tinggi*alas)*0.5;
        System.out.println("luas segitiga = "+luas);
    }
    static void luaslingkaran (){
        Scanner input = new Scanner(System.in);
        System.out.print("masukan jari-jari = ");
        int jarijari = input.nextInt();
        double luaslingkaran = 3.14*jarijari*jarijari;
        System.out.println("luas lingkaran = "+luaslingkaran);
    }
}