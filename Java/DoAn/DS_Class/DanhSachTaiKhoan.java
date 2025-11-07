public class DanhSachTaiKhoan {
    
}
package Java.DoAn.DS_Class;

import Java.DoAn.Class_chinh.TaiKhoan;
import java.util.Arrays;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class DanhSachTaiKhoan {
	private TaiKhoan[] ds;
	private int n;

	Scanner sc = new Scanner(System.in);

	public DanhSachTaiKhoan() {
		ds = new TaiKhoan[0];
		n = 0;
	}

	public void nhap() {
		System.out.print("Nhap so luong tai khoan: ");
		n = sc.nextInt();
		sc.nextLine();
		ds = new TaiKhoan[n];
		for (int i = 0; i < n; i++) {
			System.out.println("Nhap thong tin tai khoan thu " + (i + 1) + ":");
			ds[i] = new TaiKhoan();
			ds[i].nhap();
		}
	}

	public void xuat() {
		if (n == 0) {
			System.out.println("Danh sach tai khoan rong");
			return;
		}
		System.out.printf("%-20s %-15s %-12s\n", "TenDangNhap", "MatKhau", "VaiTro");
		for (int i = 0; i < n; i++) {
			ds[i].xuat();
		}
	}

	public void them() {
		TaiKhoan t = new TaiKhoan();
		t.nhap();
		if (!t.isValid()) {
			System.out.println("Thong tin khong hop le");
			return;
		}
		ds = Arrays.copyOf(ds, n + 1);
		ds[n] = t;
		n++;
		System.out.println("Them tai khoan thanh cong");
	}

	public void them(TaiKhoan t) {
		if (t == null) return;
		ds = Arrays.copyOf(ds, n + 1);
		ds[n] = new TaiKhoan(t.getTenDangNhap(), t.getMatKhau(), t.getVaiTro());
		n++;
	}

	public TaiKhoan tim(String ten) {
		for (int i = 0; i < n; i++) {
			if (ds[i].getTenDangNhap().equalsIgnoreCase(ten)) {
				ds[i].xuat();
				return ds[i];
			}
		}
		System.out.println("Khong tim thay tai khoan: " + ten);
		return null;
	}

	public void tim() {
		System.out.print("Nhap ten dang nhap can tim: ");
		String ten = sc.nextLine();
		tim(ten);
	}

	public void xoa() {
		System.out.print("Nhap ten dang nhap can xoa: ");
		String ten = sc.nextLine();
		xoa(ten);
	}

	public void xoa(String ten) {
		for (int i = 0; i < n; i++) {
			if (ds[i].getTenDangNhap().equalsIgnoreCase(ten)) {
				for (int j = i; j < n - 1; j++) ds[j] = ds[j + 1];
				n--;
				ds = Arrays.copyOf(ds, n);
				System.out.println("Xoa thanh cong");
				return;
			}
		}
		System.out.println("Khong tim thay tai khoan: " + ten);
	}

	public void sua() {
		System.out.print("Nhap ten dang nhap can sua: ");
		String ten = sc.nextLine();
		for (int i = 0; i < n; i++) {
			if (ds[i].getTenDangNhap().equalsIgnoreCase(ten)) {
				System.out.println("Chon thong tin can sua:");
				System.out.println("1. Mat khau");
				System.out.println("2. Vai tro");
				System.out.println("0. Thoat");
				int choice;
				do {
					System.out.print("Nhap lua chon: ");
					choice = sc.nextInt();
					sc.nextLine();
					switch (choice) {
						case 1:
							System.out.print("Nhap mat khau moi: ");
							String mk = sc.nextLine();
							ds[i].setMatKhau(mk);
							break;
						case 2:
							System.out.print("Nhap vai tro moi (admin/nhanvien/khachhang): ");
							String vt = sc.nextLine();
							ds[i].setVaiTro(vt);
							break;
					}
				} while (choice != 0);
				return;
			}
		}
		System.out.println("Khong tim thay tai khoan: " + ten);
	}

	public void docFile(String filePath) {
		ds = new TaiKhoan[0];
		n = 0;
		try (Scanner f = new Scanner(new File(filePath))) {
			while (f.hasNextLine()) {
				String line = f.nextLine().trim();
				if (line.isEmpty()) continue;
				String[] parts = line.split(",");
				if (parts.length < 3) continue;
				String ten = parts[0].trim();
				String mk = parts[1].trim();
				String vt = parts[2].trim();
				TaiKhoan t = new TaiKhoan(ten, mk, vt);
				them(t);
			}
		} catch (FileNotFoundException e) {
			System.out.println("Khong tim thay file: " + e.getMessage());
		} catch (Exception e) {
			System.out.println("Loi doc file: " + e.getMessage());
		}
	}

	public int size() { return n; }

	public TaiKhoan getTaiKhoan(int i) {
		if (i >= 0 && i < n) return ds[i];
		return null;
	}
}
