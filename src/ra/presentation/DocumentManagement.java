package ra.presentation;

import ra.business.DocumentBusiness;
import ra.entity.Document;

import java.util.Scanner;

public class DocumentManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DocumentBusiness business = DocumentBusiness.getInstance();

        while (true) {
            System.out.println("""
                        ****** Quản Lý Tài Liệu Số ******
                        1. Hiển thị danh sách toàn bộ tài liệu
                        2. Thêm mới tài liệu
                        3. Cập nhật thông tin tài liệu theo mã tài liệu
                        4. Xóa tài liệu theo mã
                        5. Tìm kiếm tài liệu theo tên
                        6. Lọc danh sách tài liệu phổ biến (>=1000 lượt tải)
                        7. Sắp xếp danh sách giảm dần theo lượt tải
                        8. Thoát
                        Lựa chọn của bạn:
                    """);

            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    business.displayAll();
                    break;

                case 2:
                    int number;
                    do{
                        Document doc = new Document();
                        doc.inputData(scanner);
                        business.addDocument(doc);
                        System.out.println("Nhập 1 để tiếp tục nhập khác 1 thoát");
                        number = Integer.parseInt(scanner.nextLine());

                    }while (number == 1);
                    break;

                case 3:
                    break;

                case 4:
                    System.out.print("Nhập mã tài liệu cần xóa: ");
                    String id = scanner.nextLine();
                    business.deleteDocument(id);
                    break;

                case 5:
                    break;

                case 6:
                    business.filterPopular();
                    break;

                case 7:
                    business.sortByDownloadsDesc();
                    break;

                case 8:
                    System.out.println("Thoát chương trình!");
                    return;
            }
        }
    }
}
