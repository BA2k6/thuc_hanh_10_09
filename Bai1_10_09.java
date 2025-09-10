class HinhChuNhat {
    private double chieuDai;
    private double chieuRong ;
    public HinhChuNhat(double chieuDai, double chieuRong ){
        this.chieuDai = chieuDai;
        this.chieuRong = chieuRong;
    }
    public double tinhChuVi(){
        return (chieuDai + chieuRong )*2;
    }
    public double tinhDienTich(){
        return chieuDai * chieuRong;
    }
    public void hienthi(){
        System.out.println("Chiều dài: " + chieuDai);
        System.out.println("Chiều rộng: "+ chieuRong );
        System.out.println("Chu vi: " + tinhChuVi());
        System.out.println("Diện tích: " + tinhDienTich());
    }
}
public class Bai1_10_09 {
    public static void main(String[] args){
        HinhChuNhat hcn1 = new HinhChuNhat(5,3);
        hcn1.hienthi();
        HinhChuNhat hcn2 = new HinhChuNhat(7,4);
        hcn2.hienthi();
    }
}