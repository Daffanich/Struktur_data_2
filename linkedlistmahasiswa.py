
class Node:
    def __init__(self, nim, nama):
        self.nim = nim
        self.nama = nama
        self.next = None


class SinglyLinkedList:
    def __init__(self):
        self.head = None
        self.count = 0

    
    def insert_at_beginning(self, nim, nama):
        new_node = Node(nim, nama)
        new_node.next = self.head
        self.head = new_node
        self.count += 1
        print("Data berhasil ditambahkan di depan.")

    
    def insert_at_position(self, nim, nama, posisi):
        if posisi < 1 or posisi > self.count + 1:
            print("Posisi tidak valid!")
            return

        if posisi == 1:
            self.insert_at_beginning(nim, nama)
            return

        new_node = Node(nim, nama)
        temp = self.head

        for _ in range(1, posisi - 1):
            temp = temp.next

        new_node.next = temp.next
        temp.next = new_node
        self.count += 1
        print(f"Data berhasil ditambahkan di posisi {posisi}")

    
    def insert_at_end(self, nim, nama):
        new_node = Node(nim, nama)

        if self.head is None:
            self.head = new_node
        else:
            temp = self.head
            while temp.next:
                temp = temp.next
            temp.next = new_node

        self.count += 1
        print("Data berhasil ditambahkan di akhir.")

    
    def delete_from_beginning(self):
        if self.head is None:
            print("List kosong!")
            return

        self.head = self.head.next
        self.count -= 1
        print("Data depan berhasil dihapus.")

    
    def delete_at_position(self, posisi):
        if self.head is None:
            print("List kosong!")
            return

        if posisi < 1 or posisi > self.count:
            print("Posisi tidak valid!")
            return

        if posisi == 1:
            self.delete_from_beginning()
            return

        temp = self.head
        for _ in range(1, posisi - 1):
            temp = temp.next

        temp.next = temp.next.next
        self.count -= 1
        print(f"Data di posisi {posisi} berhasil dihapus.")

    
    def delete_from_end(self):
        if self.head is None:
            print("List kosong!")
            return

        if self.head.next is None:
            self.head = None
        else:
            temp = self.head
            while temp.next.next:
                temp = temp.next
            temp.next = None

        self.count -= 1
        print("Data terakhir berhasil dihapus.")

    
    def delete_by_nim(self, nim):
        if self.head is None:
            print("List kosong!")
            return

        if self.head.nim == nim:
            self.head = self.head.next
            self.count -= 1
            print(f"Data dengan NIM {nim} dihapus.")
            return

        temp = self.head
        while temp.next and temp.next.nim != nim:
            temp = temp.next

        if temp.next is None:
            print("NIM tidak ditemukan.")
        else:
            temp.next = temp.next.next
            self.count -= 1
            print(f"Data dengan NIM {nim} dihapus.")

    
    def show_data(self):
        if self.head is None:
            print("List kosong!")
            return

        temp = self.head
        print("\n===== DATA MAHASISWA =====")
        i = 1
        while temp:
            print(f"{i}. NIM: {temp.nim} | Nama: {temp.nama}")
            temp = temp.next
            i += 1

        print("Jumlah data:", self.count)


def main():
    list_mahasiswa = SinglyLinkedList()

    while True:
        print("\n===== MENU =====")
        print("1. Insert at beginning")
        print("2. Insert at given position")
        print("3. Insert at end")
        print("4. Delete from beginning")
        print("5. Delete given position")
        print("6. Delete from end")
        print("7. Delete first occurrence (by NIM)")
        print("8. Show data")
        print("9. Exit")

        try:
            pilihan = int(input("Pilih menu: "))
        except ValueError:
            print("Input tidak valid! Masukkan angka.")
            continue

        if pilihan == 1:
            nim = input("Masukkan NIM: ")
            nama = input("Masukkan Nama: ")
            list_mahasiswa.insert_at_beginning(nim, nama)

        elif pilihan == 2:
            nim = input("Masukkan NIM: ")
            nama = input("Masukkan Nama: ")
            posisi = int(input("Masukkan posisi: "))
            list_mahasiswa.insert_at_position(nim, nama, posisi)

        elif pilihan == 3:
            nim = input("Masukkan NIM: ")
            nama = input("Masukkan Nama: ")
            list_mahasiswa.insert_at_end(nim, nama)

        elif pilihan == 4:
            list_mahasiswa.delete_from_beginning()

        elif pilihan == 5:
            posisi = int(input("Masukkan posisi: "))
            list_mahasiswa.delete_at_position(posisi)

        elif pilihan == 6:
            list_mahasiswa.delete_from_end()

        elif pilihan == 7:
            nim = input("Masukkan NIM yang dihapus: ")
            list_mahasiswa.delete_by_nim(nim)

        elif pilihan == 8:
            list_mahasiswa.show_data()

        elif pilihan == 9:
            print("Program selesai.")
            break

        else:
            print("Pilihan tidak tersedia.")


if __name__ == "__main__":
    main()
