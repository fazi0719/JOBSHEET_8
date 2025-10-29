import java.util.Scanner;
public class RataNilai {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        
        int i  ,j, nilaiMhs;
        float nilai, totalNilai,rataNilai;

       for (j=1; j<=5;j++){ 
       totalNilai=0;
       System.out.println("\n--- Input Nilai Mahasiswa ke-" + j + " ---");
       for (i=1; i<=5;i++){ 
            System.out.print("Nilai ke-" +i + " = ");
            nilaiMhs = sc.nextInt();
            totalNilai+=nilaiMhs;
    }
    rataNilai= totalNilai/5;
   System.out.println("Rata-rata nilai mahasiswa ke-" +j + " adalah " +rataNilai);
}
}
}