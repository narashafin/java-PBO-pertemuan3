import java.util.Scanner;

public class demoKonversiSuhu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        konversiSuhu suhu = new konversiSuhu();
        konversiSuhu2 suhuu2 = new konversiSuhu2();

        int pilihan;

        System.out.print("Masukkan suhu dalam celcius : ");
        double celcius = scanner.nextDouble();

        do{
            System.out.println(" ");
        System.out.println("===========================");
        System.out.println("====Kalkulator Konversi====");
        System.out.println("========Pilihan Menu=======");
        System.out.println("1. konversi celcius ke fahrenheit");
        System.out.println("2. konversi celcius ke reamur");
        System.out.println("3. konversi celcius ke kelvin");
        System.out.println("4. konversi fahrenheit ke reamur (user bebas masukin suhu f nya brp)");
        System.out.println("5. keluar");
        System.out.print("Pilih menu : ");
        pilihan = scanner.nextInt();


        switch (pilihan){
            case 1:
                suhu.celciusToFahrenheit(celcius);
                break;

            case 2:
                suhu.celciusToReamur(celcius);
                break;

            case 3:
                suhu.celciusToKelvin(celcius);
                break;


            case 4:
                System.out.print("Masukkan suhu dalam fahrenheit : " );
                int fahrenheit2 = scanner.nextInt();
                suhuu2.fahrenheitToReamur2(fahrenheit2);
                break;

            case 5:
                System.out.println("Terimakasih, bye-bye~~");
                break;

            default:
                System.out.println("Tidak ada di opsi");

        }

    } while(pilihan != 6);

    scanner.close();
    }
}

