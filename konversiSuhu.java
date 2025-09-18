public class konversiSuhu {


    public double  celciusToFahrenheit (double celcius){
        System.out.println("Hasil konversi celcius ke fahrenheit : " + ((celcius * 9.0 / 5.0) + 32));
        return 0;
    }

    public double celciusToReamur (double celcius){
        System.out.println("Hasil konversi celcius ke Reamur : " + (celcius * 0.8));
        return 0;
    }
    public double celciusToKelvin (double celcius){
        System.out.println("Hasil konversi celcius ke kelvin : " + (celcius + 273.15));
        return 0;
    }
}
