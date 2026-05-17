// Online Java Compiler
// Use this editor to write, compile and run your Java code online

public class PendakianSemeru {

    static char[][] map = {
            {'P','X','X','X','X','X','X','X','X','O','O','O'},
            {'O','X','O','O','O','X','X','P','X','O','X','O'},
            {'O','X','X','X','O','P','O','O','O','O','X','O'},
            {'O','T','O','O','O','X','O','O','X','X','X','O'},
            {'O','O','X','O','O','X','P','X','X','X','X','O'},
            {'P','O','X','R','O','X','O','O','O','O','O','P'}
    };

    // Declare Start 
    static int startRow = 5;
    static int startCol = 11;

    // Declare Function Pengecekan Pendakian
    public static void cekPendakian(int tenaga, String jalur) {
        // Declare start row and column
        int r = startRow;
        int c = startCol;

        for (int i = 0; i < jalur.length(); i++) {

            char langkah = jalur.charAt(i);

            // ISTIRAHAT
            if (langkah == 'K') {

                if (map[r][c] == 'P') {
                    tenaga += 10;
                } else {
                    System.out.println(
                        "Mohon maaf, istirahat hanya diperbolehkan di Pos-pos yang tersedia"
                    );
                    return;
                }

                continue;
            }

            // GERAK
            int nr = r;
            int nc = c;

            switch (langkah) {
                case 'L':
                    nc--;
                    break;
                case 'R':
                    nc++;
                    break;
                case 'U':
                    nr--;
                    break;
                case 'D':
                    nr++;
                    break;
                default:
                    System.out.println("Perintah tidak dikenal");
                    return;
            }

            tenaga--;

            // cek tenaga
            if (tenaga < 0) {
                System.out.println(
                    "Jalur anda benar, tapi tenaga anda tidak akan kuat, coba jalur lain atau sempatkan istirahat terlebih dahulu"
                );
                return;
            }

            // cek keluar map
            if (nr < 0 || nr >= map.length || nc < 0 || nc >= map[0].length) {
                System.out.println(
                    "Jalur anda salah, anda masuk ke jurang/blank"
                );
                return;
            }

            // cek jurang
            if (map[nr][nc] == 'X') {
                System.out.println(
                    "Jalur anda salah, anda masuk ke jurang/blank"
                );
                return;
            }

            // update posisi
            r = nr;
            c = nc;
        }

        // cek apakah sampai puncak
        if (map[r][c] == 'P' && r == 0 && c == 0) {
            System.out.println(
                "Selamat Pendakian anda berhasil mencapai Puncak Mahameru, sisa tenaga anda "
                + tenaga
            );
        } else {
            System.out.println(
                "Pendakian selesai, tetapi belum mencapai Puncak Mahameru"
            );
        }
    }

    public static void main(String[] args) {

        // CASE 1
        cekPendakian(12,
                "LLLLLUUULKLDDLDRUULLLUUU");

        // CASE 2
        cekPendakian(100,
                "LLLLLUUULLDDDKRLUULLLUUU");
    }
}