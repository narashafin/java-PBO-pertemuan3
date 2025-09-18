import java.util.Scanner;

public class mtkInheritance {

    //aku di sini buat program dmn user bisa input angka yg dipengenin heheh
    //hehe sorry kang, aku suka aja biar seru hhehhee maaf kang melenceng kejauhan dr soalnya ehhe
    //aku pake scanner krn aku pengen buat var a dan b nya tuh bisa kita masukin tererah kita

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        mtkk math = new mtkk(); //buat bikin obj baru, manggil class yg udh dibuat di pertemuan sblmnya
        mtkk2 math2 = new mtkk2(); //buat bikin obj baru jg, manggil class mtkk2 yg inheritance ke class mtkk

        int pilihan;

        System.out.print("Masukkan angka pertama : ");
        int a = scanner.nextInt();
        System.out.print("Masukkan angka kedua   : ");
        int b = scanner.nextInt();

        do {
            System.out.println(" ");
            System.out.println("==========================");
            System.out.println("===kalkulator sederhana===");
            System.out.println("Ada beberapa operasi : ");
            System.out.println("1. Penjumlahan (+)");
            System.out.println("2. Pengurangan (-)");
            System.out.println("3. Perkalian (*)");
            System.out.println("4. Pembagian(/)");
            System.out.println("5. Modulus");
            System.out.println("6. Menampilkan Semua Operasi");
            System.out.println("7. Keluar");
            System.out.print("Pilihan : ");
            pilihan = scanner.nextInt();

            //pake switch-case, terus tiap casenya tinggal panggil methodny yg udh dibuat sblmnya
            switch (pilihan) {
                case 1:
                    math.pertambahan(a, b);
                    break;

                case 2:
                    math.pengurangan(a, b);
                    break;

                case 3:
                    math.perkalian(a, b);
                    break;

                case 4:
                    math.pembagian(a, b);
                    break;

                case 5:
                    math2.modulus(a, b);
                    break;

                case 6:
                    System.out.println(" ");
                    System.out.println("Berikut tampilan semua operasi :");
                    math.pertambahan(a, b);
                    math.pengurangan(a, b);
                    math.perkalian(a, b);
                    math.pembagian(a, b);
                    math2.modulus(a, b);
                    break;

                case 7:
                    System.out.println("Terimakasih, bye-bye~~");
                    break;

                default:
                    System.out.println("Tidak ada di opsi");

            }

        } while(pilihan != 7);

        scanner.close();
    }
}
