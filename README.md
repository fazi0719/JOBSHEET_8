PERCOBAAN 1
1. Jika pada perulangan for, inisialisasi i=1 diubah menjadi i=0, apa yang akibatnya?Mengapa bisa demikian? 
Jawab: Perulangan akan dimulai dari nilai 0 bukan 1, karena perulangan dimulai dari nilai awal yang lebih kecil
2. Jika pada perulangan for, kondisi i <= N diubah menjadi i > N, apa akibatnya? Mengapa bisa demikian? 
Jawab: error,perulangan tidak dapat dijalankan (false)
3. Jika pada perulangan for, kondisi step i++ diubah menjadi i-- apa akibatnya? Mengapa bisa demikian?
Jawab: program akan terus berjalan tanpa berhenti sampai program dihentikan paksa, karena Loop tidak berhenti karena nilai i makin menjauh dari batas yang seharusnya menghentikan perulangan.

PERCOBAAN 2
1. Perhatikan perulangan luar. Jika pada sintaks for, inisialisasi iOuter=1 diubah menjadi iOuter=0, apa yang akibatnya? Mengapa bisa demikian? 
Jawab: baris akan bertambah satu, karena perulangan luar mengatur jumlah baris yang akan dicetak 
2. ⁠Kembalikan program semula dimana inisialisasi iOuter=1. Kemudian perhatikan perulangan dalam, Jika pada sintaks for, inisialisasi i=1 diubah menjadi i=0, apa yang akibatnya? Mengapa bisa demikian? 
Jawab: Kolom akan bertambah satu, karena perulangan dalam mengatur jumlah kolom yang dicetak di setiap baris. Jika inisialisasi diubah dari i = 1 menjadi i = 0, maka perulangan berjalan satu kali lebih banyak, sehingga jumlah kolom (bintang per baris) bertambah satu.
3. ⁠Jadi, apakah perbedaan kegunaan antara perulangan luar dengan perulangan yang berada didalamnya? 
Jawab: perulangan luar untuk membuat baris sedangkan perulangan dalam untuk membuat kolom
4. ⁠Mengapa perlu ditambahkan sintaks System.out.println(); di bawah perulangan dalam? Apa akibatnya jika sintaks tersebut dihilangkan? 
Jawab: System.out.println(); berfungsi untuk pindah ke baris baru setelah satu baris bintang selesai dicetak. Jika baris ini dihilangkan, semua bintang akan tercetak dalam satu baris panjang tanpa pindah ke bawah

PERCOBAAN 3
1. ⁠Perhatikan, apakah output yang dihasilkan dengan nilai N = 5 sesuai dengan tampilan berikut?
Jawab: tidak  
2. ⁠Jika tidak sesuai, bagian mana saja yang harus diperbaiki/ditambahkan? Jelaskan setiap bagian yang perlu diperbaiki/ditambahkan.
Jawab: Perulangan dalam (while (j <= i)) dipakai untuk mencetak bintang dalam satu baris. Setelah satu baris selesai dicetak, kita harus pindah ke baris baru supaya bintang berikutnya tidak menempel di baris yang sama, maka pada baris ke 16 sebaiknya ditambahkan  System.out.println(); karena untuk membuat baris baru 


