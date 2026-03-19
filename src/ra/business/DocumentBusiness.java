package ra.business;

import ra.entity.Document;
import java.util.*;
import java.util.stream.Collectors;

public class DocumentBusiness {
    private static DocumentBusiness instance;
    private List<Document> documents;

    private DocumentBusiness() {
        documents = new ArrayList<>();
    }

    // Singleton Pattern
    public static DocumentBusiness getInstance() {
        if (instance == null) {
            instance = new DocumentBusiness();
        }
        return instance;
    }

    // Hiển thị danh sách
    public void displayAll() {
        if (documents.isEmpty()) {
            System.out.println("Danh sách rỗng!");
        } else {
            System.out.println("| Mã TL     | Tên tài liệu        | Dung lượng | Lượt tải   |");
            documents.forEach(Document::displayData);
        }
    }

    // Thêm tài liệu
    public void addDocument(Document doc) {
        Optional<Document> existing = documents.stream()
                .filter(d -> d.getDocumentId().equalsIgnoreCase(doc.getDocumentId()))
                .findFirst();
        if (existing.isPresent()) {
            System.out.println("Mã tài liệu đã tồn tại!");
        } else {
            documents.add(doc);
            System.out.println("Thêm thành công!");
        }
    }


    // Xóa tài liệu
    public void deleteDocument(String id) {
        int oldSize = documents.size();
        documents.removeIf(d -> d.getDocumentId().equalsIgnoreCase(id));
        if (documents.size() == oldSize) {
            System.out.println("Mã tài liệu không tồn tại trong hệ thống!");
        } else {
            System.out.println(" Xóa thành công!");
        }
    }


    // Lọc tài liệu phổ biến
    public void filterPopular() {
        documents.stream()
                .filter(d -> d.getDownloads() >= 1000)
                .forEach(Document::displayData);
    }

    // Sắp xếp giảm dần theo lượt tải
    public void sortByDownloadsDesc() {
        documents.stream()
                .sorted((d1, d2) -> Integer.compare(d2.getDownloads(), d1.getDownloads()))
                .forEach(Document::displayData);
    }
}


