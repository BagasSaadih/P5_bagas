// push ulang
package Latihan;
import java.util.Scanner;

public class Latihan1 {
//Langkah 3: membuat method main
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    
//Langkah 4: Membuat statement perintah input 
    System.out.print("Input Kehadiran : ");
    int kehadiran = input.nextInt();
    
    System.out.print("Input Total Nilai : ");
    double N = input.nextDouble();
    
    String grade = "";
    
//Langkah 6: Proses Validasi
    double validasi = 21.0 * 75.0 / 100.0;
    
//Langkah 7: Kondisi 2 (Pengecekan validasi Kehadiran)
    if (kehadiran >= validasi) {
        
        //Langkah 5: Tambahkan kondisi (Penentuan Grade)
        if (N >= 80){
            grade = "A";
        } else if (N >= 70) {
            grade = "B";
        } else if (N >= 60) {
            grade = "C";
        } else if (N >= 55) {
            grade = "D";
        } else { // Jika N < 55
            grade = "E";
        }
        
        //Cetak hasil jika validasi berhasil 
        System.out.println("Nilai: " + N);
        System.out.println("Grade: " + grade);
        
    } else {
        //Langkah 8 kondisi else dari validasi flowchart reject
        grade = "E"; // gagal validasi langsung dapat E
        System.out.println("Nilai: " + N);
        System.out.println("Grade: " + grade + "(Gagal Validasi Kehadiran)");
    }
    
    input.close();
            }
}
