import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

abstract class Product {
    protected String id;
    protected String name;
    protected double price;

    public Product(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String getId() { return id; }
    public void setName(String name) { this.name = name; }
    public void setPrice(double price) { this.price = price; }

    public abstract void displayInfo();
}

class PhysicalProduct extends Product {
    private double weight;

    public PhysicalProduct(String id, String name, double price, double weight) {
        super(id, name, price);
        this.weight = weight;
    }

    public void setWeight(double weight) { this.weight = weight; }

    @Override
    public void displayInfo() {
        System.out.printf("[Physical] ID: %s | Tên: %s | Giá: %.2f | Nặng: %.2f kg%n", id, name, price, weight);
    }
}

class DigitalProduct extends Product {
    private double size;

    public DigitalProduct(String id, String name, double price, double size) {
        super(id, name, price);
        this.size = size;
    }

    public void setSize(double size) { this.size = size; }

    @Override
    public void displayInfo() {
        System.out.printf("[Digital]  ID: %s | Tên: %s | Giá: %.2f | Dung lượng: %.2f MB%n", id, name, price, size);
    }
}

class ProductDatabase {
    private static ProductDatabase instance;
    private List<Product> products;

    private ProductDatabase() {
        products = new ArrayList<>();
    }

    public static ProductDatabase getInstance() {
        if (instance == null) instance = new ProductDatabase();
        return instance;
    }

    public void addProduct(Product p) { products.add(p); }
    public List<Product> getAllProducts() { return products; }
    public Product findById(String id) {
        return products.stream().filter(p -> p.getId().equals(id)).findFirst().orElse(null);
    }
    public boolean removeProduct(String id) {
        return products.removeIf(p -> p.getId().equals(id));
    }
}

class ProductFactory {
    public static Product createProduct(int type, String id, String name, double price, double extra) {
        return switch (type) {
            case 1 -> new PhysicalProduct(id, name, price, extra);
            case 2 -> new DigitalProduct(id, name, price, extra);
            default -> null;
        };
    }
}

public class ktrass9 {
    private static final Scanner sc = new Scanner(System.in);
    private static final ProductDatabase db = ProductDatabase.getInstance();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n ---------------------- QUẢN LÝ SẢN PHẨM ----------------------");
            System.out.println("1. Thêm mới sản phẩm");
            System.out.println("2. Xem danh sách sản phẩm");
            System.out.println("3. Cập nhật thông tin sản phẩm");
            System.out.println("4. Xoá sản phẩm");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1 -> add();
                    case 2 -> show();
                    case 3 -> update();
                    case 4 -> delete();
                    case 5 -> { return; }
                    default -> System.out.println("Sai lựa chọn!");
                }
            } catch (Exception e) {
                System.out.println("Lỗi nhập liệu!");
            }
        }
    }

    private static void add() {
        System.out.print("Loại (1: Vật lý, 2: Số): ");
        int type = Integer.parseInt(sc.nextLine());
        System.out.print("ID: "); String id = sc.nextLine();
        System.out.print("Tên: "); String name = sc.nextLine();
        System.out.print("Giá: "); double price = Double.parseDouble(sc.nextLine());
        System.out.print(type == 1 ? "Cân nặng: " : "Dung lượng: ");
        double extra = Double.parseDouble(sc.nextLine());
        db.addProduct(ProductFactory.createProduct(type, id, name, price, extra));
    }

    private static void show() {
        if (db.getAllProducts().isEmpty()) System.out.println("Trống!");
        else db.getAllProducts().forEach(Product::displayInfo);
    }

    private static void update() {
        System.out.print("ID cần sửa: ");
        Product p = db.findById(sc.nextLine());
        if (p != null) {
            System.out.print("Tên mới: "); p.setName(sc.nextLine());
            System.out.print("Giá mới: "); p.setPrice(Double.parseDouble(sc.nextLine()));
            if (p instanceof PhysicalProduct pp) {
                System.out.print("Cân nặng mới: "); pp.setWeight(Double.parseDouble(sc.nextLine()));
            } else if (p instanceof DigitalProduct dp) {
                System.out.print("Dung lượng mới: "); dp.setSize(Double.parseDouble(sc.nextLine()));
            }
        } else System.out.println("Không thấy!");
    }

    private static void delete() {
        System.out.print("ID cần xóa: ");
        if (db.removeProduct(sc.nextLine())) System.out.println("Xong!");
        else System.out.println("Không thấy!");
    }
}