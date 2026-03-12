package KTDG_SS05;

import java.util.ArrayList;
import java.util.Optional;

public class ProductService {
    public ArrayList<Product> products = new ArrayList<>();
    public void addProduct(Product product) throws InvalidProductException {
        boolean exists = products.stream()
                .anyMatch(p -> p.getId() == product.getId());
        if (exists) {
            throw new InvalidProductException("ID sản phẩm đã tồn tại!");
        }
        products.add(product);
        System.out.println("Thêm thành công.");
    }
    public void DisplayProduct() {
        if (products.isEmpty()){
            System.out.println("Danh sách rỗng!");
            return;
        }
        System.out.printf("%-5s %-15s %-10s %-10s %-15s\n",
                "ID", "Name", "Price", "Quantity", "Category");
        products.forEach(p ->
                System.out.printf("%-5d %-15s %-10.2f %-10d %-15s\n",
                        p.getId(), p.getName(), p.getPrice(),
                        p.getQuantity(), p.getCategory()));
    }
    public void updateQuantity(int id, int newQuantity)
            throws InvalidProductException {
        Optional<Product> productOpt =
                products.stream()
                        .filter(p -> p.getId() == id)
                        .findFirst();
        if (!productOpt.isPresent()) {
            throw new InvalidProductException("Không tìm thấy sản phẩm!");
        }
        productOpt.get().setQuantity(newQuantity);
        System.out.println("Số lượng sản phẩm đã cập nhật.");
    }
    public void deleteOutOfStock() {
        long count = products.stream()
                .filter(p -> p.getQuantity() == 0)
                .count();
        if (count == 0) {
            System.out.println("No out-of-stock products.");
            return;
        }
        products.removeIf(p -> p.getQuantity() == 0);
        System.out.println("Out-of-stock products removed.");
    }
}
