
public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao(String maSach, String tenSach,
                        double donGia, int soLuong,
                        double thue) {
        super(maSach, tenSach, donGia, soLuong);
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return soLuong * donGia + thue;
    }
}
