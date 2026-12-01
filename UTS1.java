package UTS1;

import java.util.Scanner;

public class UTS1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        String rincianPembelian = "";
        int subtotal = 0;

        System.out.println("==================\n        UISI MART        \n==================\n");

        System.out.println("==================\n      DAFTAR BARANG      \n==================\n"
            + "1. Susu          Rp12000\n"
            + "2. Roti          Rp8000\n"
            + "3. Mie Instan    Rp3500\n"
            + "4. Sabun         Rp6500\n"
            + "5. Teh Botol     Rp5000\n"
            );

            for (;;) {
                System.out.print("\nPilih Barang : ");
                    int barang = in.nextInt();
                    
                    String namaBarang;
                    int hargaBarang;
                    switch (barang) {
                        case 1: namaBarang = "Susu"; hargaBarang = 12000; break;
                        case 2: namaBarang = "Roti"; hargaBarang = 8000; break;
                        case 3: namaBarang = "Mie Instan"; hargaBarang = 3500; break;
                        case 4: namaBarang = "Sabun"; hargaBarang = 6500; break;
                        case 5: namaBarang = "Teh Botol"; hargaBarang = 5000; break;
                        default:
                            System.out.println("pilihan tidak ada!");
                            continue;
                    }

                    System.out.print("Jumlah Belanja : ");
                    int item =  in.nextInt();

                    int hargaItem = hargaBarang * item;
                subtotal += hargaItem;
                rincianPembelian += namaBarang + " : " + item + " x Rp" + hargaBarang + " = Rp" + hargaItem + "\n";

                    System.out.println("Mau tambah item? (y/n)");
                    if (in.next().equalsIgnoreCase("y")) {
                        continue;
                    }

                    System.out.println("Apakah ingin melanjutkan belanja? (pilih y untuk lanjut atau  0 untuk batal)");
                    if (in.next().equalsIgnoreCase("0")) {
                        break;
                    }
                    System.out.print("Apakah ada member? :\n1. Ada Member (+10 Point )\n2. Bukan Member ()\n pilih (1-2) :  ");
                        boolean member = in.nextInt() == 1;
                        int diskon = subtotal >= 100000 ? subtotal / 20 : 0;
                        int totalBayar = subtotal - diskon;

                        System.out.println("\nTotal Belanja        : Rp" + subtotal);
                        System.out.println("Diskon 5%            : Rp" + diskon);
                        System.out.println("Total bayar          : Rp" + totalBayar);
                    if (member) {
                        System.out.println("Poin member didapat  : 10 poin");
                    } else {
                        System.out.println("Maaf anda tidak mendapatkan point");
                    }
                        
                        System.out.print("Uang Bayar            : ");
                        int bayar = in.nextInt();

                        for (; bayar < totalBayar; bayar = in.nextInt()) {
                            System.out.println();
                        }

                        System.out.println("\n--------------------------------\n"
                            + "             UISI MART               \n"
                            + "--------------------------------\n"
                            + rincianPembelian
                            + "--------------------------------\n"
                            + "Subtotal             = Rp" + subtotal + "\n"
                            + "Diskon               = Rp" + diskon + "\n"
                            + "Total                = Rp" + totalBayar + "\n"
                            + "Poin Member          = " + (member ? "10 poin" : "Maaf anda tidak mendapatkan point") + "\n"
                            + "Uang Bayar           = Rp" + bayar + "\n"
                            + "Kembalian            = Rp" + (bayar - totalBayar) + "\n"
                            + "--------------------------------\n"
                            + "TERIMA KASIH SUDAH BELANJA DI UISI MART"
                        );
                    
            }
        

        
            in.close();
    }
    
}
