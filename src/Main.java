import java.util.Scanner;

void main(String[] args) {
    int matematik, fizik, kimya, turkce, tarih, muzik;

    Scanner giris = new Scanner(System.in);

    System.out.print("Matematik Notunuz: ");
    matematik = giris.nextInt();
    System.out.print("Fizik Notunuz: ");
    fizik = giris.nextInt();
    System.out.print("Kimya Notunuz: ");
    kimya = giris.nextInt();
    System.out.print("Türkçe Notunuz: ");
    turkce = giris.nextInt();
    System.out.print("Tarih Notunuz: ");
    tarih = giris.nextInt();
    System.out.print("Müzik Notunuz: ");
    muzik = giris.nextInt();

    double ortalama = (matematik+fizik+kimya+turkce+tarih+muzik) / 6;
    System.out.println("Ortalamanız: "+ortalama);

    boolean sonuc = ortalama>=60;

    String str = sonuc ? "Sınıfı Geçtiniz" : "Sınıfta Kaldınız";
    System.out.println(str);





}