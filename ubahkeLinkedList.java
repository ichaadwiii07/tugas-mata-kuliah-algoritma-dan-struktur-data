import java.util.LinkedList;

public class ubahkeLinkedList {
    public static void main(String[] args){

        //Membuat tempat penyimpanan data mahasiswa
        LinkedList<String> mahasiswa = new LinkedList<String>();

        //Memasukkan nama mahasiswa
        mahasiswa.addFirst("Maryam");
        mahasiswa.add("Yusuf");
        mahasiswa.add("Neva");
        mahasiswa.add("Arwa");
        mahasiswa.add("Maryam");
        mahasiswa.add("Yusuf");
        mahasiswa.addLast("Dalia");

        //Melihat nama yang berada di urutan pertama
        System.out.println("Nama mahasiswa pertama:");
        System.out.println(mahasiswa.getFirst());

        //Melihat namayang berada di urutan terakhir
        System.out.println("Nama mahasiswa terakhir:");
        System.out.println(mahasiswa.getLast());

        //Mengambil nama berdasarkan indeks
        System.out.println("Nama padaindeks ke-2:");
        System.out.println(mahasiswa.get(2));

        //Menghitung banyaknya mahasiswa
        System.out.println("Jumlah seluruh mahasiswa:");
        System.out.println(mahasiswa.size());

        //Memperlihatkan semua nama mahasiswa
        System.out.println("\nDaftar nama mahasiswa:");
        for (String nama : mahasiswa){
            System.out.println(nama);
        }

        //Menghapus data pada indeks ke-3
        mahasiswa.remove(3);
        System.out.println("\nDaftar setelah satu data di hapus:");
        for (String nama : mahasiswa){
            System.out.println(nama);
        }

        //Mengubah data pada indeks ke-3 menjadi Dalia
        mahasiswa.set(3, "Dalia");
        System.out.println("\nDaftar setelah di perbarui:");
        for (String nama : mahasiswa){
            System.out.println(nama);
        }

        //Menghilangkan semua data dalam LinkedList
        mahasiswa.clear();
        System.out.println("Jumlah data setelah di kosongkan:");
        System.out.println(mahasiswa.size());
    }

    }