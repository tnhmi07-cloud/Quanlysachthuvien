
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Sach> danhSachSach = new ArrayList<>();

        // Them sach giao khoa
        danhSachSach.add(new SachGiaoKhoa(
            "SGK01", "Toan", 20000, 10, "Moi"
        ));

        danhSachSach.add(new SachGiaoKhoa(
            "SGK02", "Ngu Van", 30000, 5, "Cu"
        ));

        // Them sach tham khao
        danhSachSach.add(new SachThamKhao(
            "STK01", "Lap trinh Java", 50000, 3, 10000
        ));

        danhSachSach.add(new SachThamKhao(
            "STK02", "Co so du lieu", 60000, 2, 15000
        ));

        double tongTien = 0;

        System.out.println("DANH SACH SACH TRONG THU VIEN");

        for (Sach sach : danhSachSach) {
            sach.hienThi();
            System.out.println("----------------------");

            tongTien += sach.tinhThanhTien();
        }

        System.out.println("Tong tien tat ca sach: " + tongTien);
    }
}
