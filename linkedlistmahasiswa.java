import java.util.Scanner;

// 1. Class Node berdiri sendiri
class Node {
    String nim;
    String nama;
    Node next;

    Node(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
        this.next = null;
    }
}

// 2. Class SinglyLinkedList berdiri sendiri
class SinglyLinkedList {
    Node head;
    int count;

    SinglyLinkedList() {
        head = null;
        count = 0;
    }

    // Insert at beginning
    void insertAtBeginning(String nim, String nama) {
        Node newNode = new Node(nim, nama);
        newNode.next = head;
        head = newNode;
        count++;
        System.out.println("Data berhasil ditambahkan di depan.");
    }

    // Insert at position
    void insertAtPosition(String nim, String nama, int posisi) {
        if (posisi < 1 || posisi > count + 1) {
            System.out.println("Posisi tidak valid!");
            return;
        }

        if (posisi == 1) {
            insertAtBeginning(nim, nama);
            return;
        }

        Node newNode = new Node(nim, nama);
        Node temp = head;

        for (int i = 1; i < posisi - 1; i++) {
            temp = temp.next;
        }

        newNode.next = temp.next;
        temp.next = newNode;
        count++;
        System.out.println("Data berhasil ditambahkan di posisi " + posisi);
    }

    // Insert at end
    void insertAtEnd(String nim, String nama) {
        Node newNode = new Node(nim, nama);
        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
        count++;
        System.out.println("Data berhasil ditambahkan di akhir.");
    }

    // Delete from beginning
    void deleteFromBeginning() {
        if (head == null) {
            System.out.println("List kosong!");
            return;
        }
        head = head.next;
        count--;
        System.out.println("Data depan berhasil dihapus.");
    }

    // Delete at position
    void deleteAtPosition(int posisi) {
        if (head == null) {
            System.out.println("List kosong!");
            return;
        }
        if (posisi < 1 || posisi > count) {
            System.out.println("Posisi tidak valid!");
            return;
        }
        if (posisi == 1) {
            deleteFromBeginning();
            return;
        }

        Node temp = head;
        for (int i = 1; i < posisi - 1; i++) {
            temp = temp.next;
        }
        temp.next = temp.next.next;
        count--;
        System.out.println("Data di posisi " + posisi + " berhasil dihapus.");
    }

    // Delete from end
    void deleteFromEnd() {
        if (head == null) {
            System.out.println("List kosong!");
            return;
        }
        if (head.next == null) {
            head = null;
        } else {
            Node temp = head;
            while (temp.next.next != null) {
                temp = temp.next;
            }
            temp.next = null;
        }
        count--;
        System.out.println("Data terakhir berhasil dihapus.");
    }

    // Delete by NIM
    void deleteByNim(String nim) {
        if (head == null) {
            System.out.println("List kosong!");
            return;
        }
        if (head.nim.equals(nim)) {
            head = head.next;
            count--;
            System.out.println("Data dengan NIM " + nim + " dihapus.");
            return;
        }

        Node temp = head;
        while (temp.next != null && !temp.next.nim.equals(nim)) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("NIM tidak ditemukan.");
        } else {
            temp.next = temp.next.next;
            count--;
            System.out.println("Data dengan NIM " + nim + " dihapus.");
        }
    }

    // Show data
    void showData() {
        if (head == null) {
            System.out.println("List kosong!");
            return;
        }
        Node temp = head;
        System.out.println("\n===== DATA MAHASISWA =====");
        int i = 1;
        while (temp != null) {
            System.out.println(i + ". NIM: " + temp.nim + " | Nama: " + temp.nama);
            temp = temp.next;
            i++;
        }
        System.out.println("Jumlah data: " + count);
    }
}

// 3. Public Class Utama (Nama file harus linkedlistmahasiswa.java)
public class linkedlistmahasiswa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SinglyLinkedList list = new SinglyLinkedList();
        int pilihan = 0;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Insert at beginning");
            System.out.println("2. Insert at given position");
            System.out.println("3. Insert at end");
            System.out.println("4. Delete from beginning");
            System.out.println("5. Delete given position");
            System.out.println("6. Delete from end");
            System.out.println("7. Delete first occurrence (by NIM)");
            System.out.println("8. Show data");
            System.out.println("9. Exit");
            System.out.print("Pilih menu: ");

            // Validasi agar tidak error jika input bukan angka
            if (sc.hasNextInt()) {
                pilihan = sc.nextInt();
                sc.nextLine(); // Bersihkan enter
            } else {
                System.out.println("Input tidak valid! Masukkan angka.");
                sc.nextLine(); 
                continue;
            }

            String nim, nama;
            int posisi;

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan NIM: ");
                    nim = sc.nextLine();
                    System.out.print("Masukkan Nama: ");
                    nama = sc.nextLine();
                    list.insertAtBeginning(nim, nama);
                    break;
                case 2:
                    System.out.print("Masukkan NIM: ");
                    nim = sc.nextLine();
                    System.out.print("Masukkan Nama: ");
                    nama = sc.nextLine();
                    System.out.print("Masukkan posisi: ");
                    posisi = sc.nextInt();
                    sc.nextLine();
                    list.insertAtPosition(nim, nama, posisi);
                    break;
                case 3:
                    System.out.print("Masukkan NIM: ");
                    nim = sc.nextLine();
                    System.out.print("Masukkan Nama: ");
                    nama = sc.nextLine();
                    list.insertAtEnd(nim, nama);
                    break;
                case 4:
                    list.deleteFromBeginning();
                    break;
                case 5:
                    System.out.print("Masukkan posisi: ");
                    posisi = sc.nextInt();
                    sc.nextLine();
                    list.deleteAtPosition(posisi);
                    break;
                case 6:
                    list.deleteFromEnd();
                    break;
                case 7:
                    System.out.print("Masukkan NIM yang dihapus: ");
                    nim = sc.nextLine();
                    list.deleteByNim(nim);
                    break;
                case 8:
                    list.showData();
                    break;
                case 9:
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia.");
            }
        } while (pilihan != 9);
        sc.close();
    }
}