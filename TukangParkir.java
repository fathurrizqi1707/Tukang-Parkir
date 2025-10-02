import java.util.Scanner;

public class tukangParkir {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan lama menit parkir (menit): ");
        double menitParkir = input.nextDouble();
        input.nextLine();

        System.out.print("Masukkan jenis kendaraan (motor/mobil): ");
        String kendaraan = input.next().toLowerCase().trim();

        double biaya = 0;


        if (menitParkir <= 0) {
            System.out.println("Misiiii input ga valid nihh!!");
            return;
        } 

        if (menitParkir <= 5) {
            switch (kendaraan) {
                case "motor":
                case "mobil":
                    biaya = 3000;
                    System.out.printf("Biaya parkir %s hanya Rp %.2f karena hanya %.0f menit%n", kendaraan, biaya, menitParkir);
                    return;
            
                default:
                System.out.println("Jalan kaki tidak perlu bayar parkir");
                return;
            }
        }
        
        switch (kendaraan) {
            case "motor":
                if (menitParkir <= 120) {
                    biaya = 5000;
                } else {
                    biaya = 5000 + Math.ceil((menitParkir - 120) / 10) * 1000;
                }
                break;

            case "mobil":
            if (menitParkir <= 120) {
                biaya = 5000;
            } else {
                biaya = 5000 + Math.ceil((menitParkir - 120) / 10) * 2000;
            }
            break;
        
            default:
            System.out.println("Jalan kaki tidak perlu bayar parkir");
                return;
        }

        double jam = menitParkir / 60.0;
        System.out.printf("Biaya parkir %s hanya Rp %,.2f karena hanya %.0f menit%n", kendaraan, biaya, menitParkir);
    }
}
