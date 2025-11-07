public class TaiKhoan {
    
}
package Java.DoAn.Class_chinh;

import java.util.Scanner;

public class TaiKhoan {
	private String tenDangNhap;
	private String matKhau;
	private String vaiTro; 

	public TaiKhoan() {
		this.tenDangNhap = "";
		this.matKhau = "";
		this.vaiTro = "";
	}

	public TaiKhoan(String tenDangNhap, String matKhau, String vaiTro) {
		this.tenDangNhap = tenDangNhap;
		this.matKhau = matKhau;
		this.vaiTro = vaiTro;
	}

	public void nhap() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Nhap ten dang nhap: ");
		tenDangNhap = sc.nextLine();
		System.out.print("Nhap mat khau: ");
		matKhau = sc.nextLine();
		System.out.print("Nhap vai tro (admin/nhanvien/khachhang): ");
		vaiTro = sc.nextLine().toLowerCase();
	}

	public void xuat() {
		System.out.printf("%-20s %-15s %-12s%n", tenDangNhap, matKhau, vaiTro);
	}

	public boolean isValid() {
		if (tenDangNhap == null || tenDangNhap.isEmpty()) return false;
		if (matKhau == null || matKhau.isEmpty()) return false;
		if (vaiTro == null || vaiTro.isEmpty()) return false;
		String r = vaiTro.toLowerCase();
		return r.equals("admin") || r.equals("nhanvien") || r.equals("khachhang");
	}

	public boolean checkPassword(String pw) {
		if (pw == null) return false;
		return matKhau.equals(pw);
	}

	public String getTenDangNhap() { 
        return tenDangNhap;
     }
	public void setTenDangNhap(String tenDangNhap) { this.tenDangNhap = tenDangNhap; }
	public String getMatKhau() { return matKhau; }
	public void setMatKhau(String matKhau) { this.matKhau = matKhau; }
	public String getVaiTro() { return vaiTro; }
	public void setVaiTro(String vaiTro) { this.vaiTro = vaiTro; }
}
