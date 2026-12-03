import java.util.Scanner;

public class LuasTanah {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Mengkategorikan Luas Tanah antara kecil, sedang, dan besar :");

        System.out.print("Masukkan panjang tanah (meter): ");
        double panjang = input.nextDouble();
        System.out.print("Masukkan lebar tanah (meter): ");
        double lebar = input.nextDouble();

        double luas = panjang * lebar;

        String kategori;
        if (luas < 300) {
            kategori = "Kecil";
        } else if (luas < 500) {
            kategori = "Sedang";
        } else {
            kategori = "Besar";
        }

        System.out.println("Luas tanah     : " + luas + " m3");
        System.out.println("Kategori tanah : " + kategori);

        input.close();
    }
}