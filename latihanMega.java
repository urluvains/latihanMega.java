//aturcara ini ialah latihan pengukuhan//
import java.util.Scanner;
public class latihanMega {
	public static void main(String args[]) {
		Scanner input = new Scanner(System.in);

		String namaPekerja;
		int bilhari;
		int slipgaji;

		System.out.println("Masukkan nama pekerja: ");
		System.out.println(" ");
		namaPekerja = input.nextLine();
		System.out.println(" ");
		System.out.println("Masukkan bilangan hari bekerja sebulan(1-31):");
		System.out.println(" ");
		bilhari = input.nextInt();

		// Ulang selagi bilangan hari bekerja sebulan lebih daripada 31
		while (bilhari > 31) {
			System.out.println(" ");
			System.out.println(" ");
			System.out.println("Ralat!Bilangan hari tidak boleh melebihi 31 hari.");
			System.out.println(" ");
			System.out.println(" ");
			System.out.println("Sila masukkan semula bilangan hari bekerja: ");
			bilhari = input.nextInt();
			System.out.println("System memaparkan rumusan bagi gaji bulanan bagi pengguna");
		}

		slipgaji = bilhari * 180;

		System.out.println(" ");
		System.out.println(" ");
		System.out.println("========================================== ");
		System.out.println(" ");
		System.out.println("SLIP GAJI MEGA INDUSTRI SDN.BHD.");
		System.out.println(" ");
		System.out.println("========================================== ");
		System.out.println(" ");
		System.out.println("Nama Pekerja:" + namaPekerja);
		System.out.println(" ");
		System.out.println("Bilangan hari bekerja:" + bilhari);
		System.out.println(" ");
		System.out.println("Kadar gaji sehari:RM 180.00 ");
		System.out.println(" ");
		System.out.println("Gaji bulanan:RM " + slipgaji);
		System.out.println(" ");
		System.out.println("========================================== ");
		System.out.println(" ");
		
	}
}