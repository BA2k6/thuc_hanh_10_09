import java.util.*;

class TaiKhoan {
    private String soTaiKhoan;
    private String tenChuTaiKhoan;
    private double soDu;
    private static double laiSuatNam = 0.05; 

    public TaiKhoan(String soTaiKhoan, String tenChuTaiKhoan, double soDu) {
        this.soTaiKhoan = soTaiKhoan;
        this.tenChuTaiKhoan = tenChuTaiKhoan;
        this.soDu = soDu;
    }

    public void napTien(double soTien) {
        if (soTien > 0) {
            soDu += soTien;
            System.out.println("Nạp " + soTien + " thành công vào tài khoản " + soTaiKhoan);
        }
    }

    public void rutTien(double soTien) {
        if (soTien > 0 && soTien <= soDu) {
            soDu -= soTien;
            System.out.println("Rút " + soTien + " thành công từ tài khoản " + soTaiKhoan);
        } else {
            System.out.println("Rút tiền thất bại! Số dư không đủ.");
        }
    }

    public void tinhLaiMotThang() {
        double lai = soDu * (laiSuatNam / 12);
        soDu += lai;
    }

    public void hienThi() {
        System.out.println("STK: " + soTaiKhoan +
                           ", Chủ TK: " + tenChuTaiKhoan +
                           ", Số dư: " + soDu);
    }

    public static void thayDoiLaiSuat(double laiSuatMoi) {
        laiSuatNam = laiSuatMoi;
    }

    public static void hienThiLaiSuat() {
        System.out.println("Lãi suất năm hiện tại: " + (laiSuatNam * 100) + "%");
    }

    public String getSoTaiKhoan() {
        return soTaiKhoan;
    }

    public double getSoDu() {
        return soDu;
    }
}


public class Bai2_10_09 {
    public static void main(String[] args) {
        List<TaiKhoan> dsTaiKhoan = new ArrayList<>();

        TaiKhoan tk1 = new TaiKhoan("1001", "Nguyen Van A", 5000);
        TaiKhoan tk2 = new TaiKhoan("1002", "Tran Thi B", 10000);
        TaiKhoan tk3 = new TaiKhoan("1003", "Le Van C", 3000);

        dsTaiKhoan.add(tk1);
        dsTaiKhoan.add(tk2);
        dsTaiKhoan.add(tk3);


        tk1.napTien(2000);
        tk2.rutTien(1500);
        tk3.tinhLaiMotThang();


        TaiKhoan.thayDoiLaiSuat(0.06);
        TaiKhoan.hienThiLaiSuat();

        System.out.println("=== Danh sách tài khoản sau xử lý ===");
        for (TaiKhoan tk : dsTaiKhoan) {
            tk.hienThi();
        }

        String stkTim = "1002";
        System.out.println("\\nKết quả tìm kiếm STK " + stkTim + ":");
        for (TaiKhoan tk : dsTaiKhoan) {
            if (tk.getSoTaiKhoan().equals(stkTim)) {
                tk.hienThi();
            }
        }

        dsTaiKhoan.sort((a, b) -> Double.compare(b.getSoDu(), a.getSoDu()));
System.out.println("\\n=== Danh sách tài khoản sau sắp xếp giảm dần theo số dư ===");
        for (TaiKhoan tk : dsTaiKhoan) {
            tk.hienThi();
        }
    }
}
