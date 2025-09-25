public class Main {
    public static void main(String[] args) {
        Anak an = new Anak();
        an.setNama("Budi");
        Remaja re = new Remaja();
        re.setNama("Santi");
        Lansia lan = new Lansia();
        lan.setNama("Kakek Herman");
        Dokter dok = new Dokter();

        System.out.println("--- Skenario Pengobatan (Polymorphism) ---");
        System.out.println("Seorang anak (" + an.getNama() + ") mengalami demam. Dokter memberikan paracetamol.");
        dok.mengobati(an);

        System.out.println("Seorang remaja (" + re.getNama() + ") mengalami patah tulang. Dokter melakukan bedah ortopedi.");
        dok.mengobati(re);

        System.out.println("Seorang lansia (" + lan.getNama() + ") mengalami serangan jantung. Dokter melakukan CPR.");
        dok.mengobati(lan);

        SinglyLinkedList daftarPasien = new SinglyLinkedList();

        System.out.println("--- Mengisi Linked List dengan Pasien ---");
        daftarPasien.insertAtTail(an);
        daftarPasien.insertAtTail(re);
        daftarPasien.insertAtHead(lan);

        System.out.print("Daftar Pasien Awal: ");
        daftarPasien.displayList();
        
        System.out.println("Menghapus pasien dari Head (Kakek Herman)...");
        daftarPasien.deleteAtHead();
        
        System.out.print("Daftar Pasien Setelah Hapus Head: ");
        daftarPasien.displayList();
    }
}