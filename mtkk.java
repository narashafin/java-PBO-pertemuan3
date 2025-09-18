public class mtkk implements mtk {

    //setelah sebelumnya udh buat interface, di sini deklarasi method

    @Override
    public int pertambahan (int a, int b) {
        System.out.println("Hasil penjumlahan : " + (a + b));
        return 0;
    }

    @Override
    public int pengurangan(int a, int b) {
        System.out.println("Hasil pengurangan : " + (a - b));
        return 0;
    }

    @Override
    public int perkalian(int a, int b) {
        System.out.println("Hasil perkalian : " + (a * b));
        return 0;
    }

    @Override
    public int pembagian(int a, int b) {
        System.out.println("Hasil pembagian : " + (a/b));
        return 0;
    }
}
