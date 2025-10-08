import java.util.Scanner;

public class ifelsewifi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String role;
        int sks;

        System.out.print("Masukan jenis pengguna: ");
        role = sc.nextLine();

        if (role.equalsIgnoreCase("dosen")){
            System.out.println("Akses wifi diberikan (dosen)");
        }
        else if (role.equalsIgnoreCase("mahasiswa")){
            System.out.print("Masukan jumlah sks: ");
            sks = sc.nextInt();
            if (sks >= 12) {
                 System.out.println("Akses wifi diberikan (mahasiswa)");
            }
            else {
                System.out.println("Akses ditolak, sks kurang dari 12");
            }
        }
        else {
            System.out.println("Akses ditolak");
        }
        sc.close();
    }
    
}
