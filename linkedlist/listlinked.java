package linkedlist;

import java.util.LinkedList;

public class listlinked {
    
    public static void main(String[] args) {
        LinkedList <String> students = new LinkedList<String>();
        students.add("Arwa");
        students.add("Maryam");
        students.add("Yusuf");
        students.add("Joseph");
        students.add("Neva");

        System.out.print(students.get(2)); //get the specific value by index
        System.out.print(students.size()); //Length of array list

        for (String name:students) { //foreach in JAVA
            System.out.println(name);
        }

        students.remove(3); //remove joseph, and Neva will replace his index
        for (String name:students) { //foreach in JAVA
            System.out.println(name);
        }

        students.set(3,"Dalia");
        for (String name:students) { //foreach in JAVA
            System.out.println(name);
        }

        students.clear();
        System.out.print(students.size());
    }
}
//gak ada yang berubah dari arraylist dan linked list secara penulisan data hanya beda prinsip cara menyimpan dan mengubah data
//cara kerja arraylist adalah menyimpan data secara berderet jika ada yang kosong atau diganti maka akan di isi degan cara 
// menggeser data satu satu sehingga mengeditnya akan lama tapi cepat dalam membaca karna bisa langsung ke tempat data tanpa harus berurutan saat kode get
//kalau linked list lebih menyimpan data di tempat terpisah tapi ada jembatan penghubung bila di edit maka data hanya tinggal mengkonektifkan
//data sebelum dengan sesudah seperti jembatan cuma karna pakai cara ini linked list lama untuk dibaca cepat untuk diedit 
//sehingga dapat disimpulkan bahwa jika suatu program butuh banyak membaca data pilih arraylist tapi jika banyak mengedit pilih linked list
