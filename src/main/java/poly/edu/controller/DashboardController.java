package poly.edu.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import poly.edu.model.Dashboard;
import poly.edu.model.Order;
import poly.edu.model.Product;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Controller
public class DashboardController {

    @GetMapping({"/dashboard", "/lab3"})
    public String showDashboard(
            @RequestParam(name = "empty", defaultValue = "false") boolean empty,
            Model model) {

        if (empty) {
            // Dữ liệu khi test danh sách rỗng và trạng thái doanh thu thấp/chưa có đơn
            Dashboard dashboardEmpty = new Dashboard(
                    "cửa hàng công nghệ fpt polytechnic",
                    "Hệ thống quản trị bán hàng và phân phối thiết bị số",
                    0,
                    0,             // đơn hàng = 0 -> test nhánh "Chưa có đơn hàng"
                    5000000.0,     // doanh thu < 10tr -> test nhánh "Cần cải thiện"
                    new Date(),
                    "Nguyễn Văn Admin"
            );
            model.addAttribute("dashboard", dashboardEmpty);
            model.addAttribute("products", new ArrayList<Product>());
            model.addAttribute("orders", new ArrayList<Order>());
            model.addAttribute("isEmptyMode", true);
        } else {
            // 1. Dữ liệu tổng quan cửa hàng (Bài 1 & Bài 2)
            Dashboard dashboard = new Dashboard(
                    "cửa hàng công nghệ fpt polytechnic",
                    "Hệ thống quản trị bán hàng và phân phối thiết bị công nghệ chính hãng",
                    120,
                    18,            // đơn hàng > 0 -> "Có đơn hàng mới"
                    25850000.0,    // doanh thu > 10tr -> "Doanh thu tốt"
                    new Date(),
                    "Nguyễn Văn Admin"
            );
            model.addAttribute("dashboard", dashboard);

            // 2. Danh sách sản phẩm nổi bật (Bài 3 & Bài 4) - ít nhất 6 sản phẩm mẫu
            List<Product> products = new ArrayList<>();
            products.add(new Product("SP001", "Laptop Dell XPS 13 Plus", "laptop-dell.png", 28500000.0, 8, true, "LAPTOP", "Laptop"));
            products.add(new Product("SP002", "Điện thoại iPhone 15 Pro Max", "iphone-15.png", 29990000.0, 3, true, "PHONE", "Điện thoại"));
            products.add(new Product("SP003", "Tai nghe Sony WH-1000XM5", "sony-headphone.png", 6490000.0, 15, true, "AUDIO", "Âm thanh"));
            products.add(new Product("SP004", "Apple Watch Series 9", "apple-watch.png", 9990000.0, 2, true, "WATCH", "Đồng hồ"));
            products.add(new Product("SP005", "Bàn phím cơ Logitech MX Mechanical", "keyboard-logitech.png", 3250000.0, 0, false, "ACCESSORY", "Phụ kiện"));
            products.add(new Product("SP006", "Chuột Logitech MX Master 3S", "mouse-logitech.png", 2190000.0, 25, true, "ACCESSORY", "Phụ kiện"));
            products.add(new Product("SP007", "Máy tính bảng iPad Pro 11 M2", "ipad-pro.png", 21500000.0, 6, true, "TABLET", "Máy tính bảng"));
            model.addAttribute("products", products);

            // 3. Danh sách đơn hàng gần đây (Bài 5) - ít nhất 5 đơn hàng mẫu đủ mọi trạng thái
            List<Order> orders = new ArrayList<>();
            orders.add(new Order("HD001", "Nguyễn An Bình", new Date(), 28500000.0, "NEW", "Chuyển khoản VNPAY"));
            orders.add(new Order("HD002", "Trần Thị Mai", new Date(System.currentTimeMillis() - 3600000L), 6490000.0, "CONFIRMED", "Thẻ tín dụng"));
            orders.add(new Order("HD003", "Lê Hoàng Nam", new Date(System.currentTimeMillis() - 7200000L), 29990000.0, "SHIPPING", "Tiền mặt (COD)"));
            orders.add(new Order("HD004", "Phạm Thu Trang", new Date(System.currentTimeMillis() - 86400000L), 5440000.0, "DONE", "Chuyển khoản VNPAY"));
            orders.add(new Order("HD005", "Vũ Minh Quân", new Date(System.currentTimeMillis() - 172800000L), 2190000.0, "UNKNOWN", "Tiền mặt (COD)"));
            model.addAttribute("orders", orders);
            model.addAttribute("isEmptyMode", false);
        }

        return "dashboard";
    }

    // Router chi tiết sản phẩm (Bài 4)
    @GetMapping("/product/detail/{id}")
    public String productDetail(@PathVariable("id") String id, Model model) {
        model.addAttribute("productId", id);
        return "product-detail";
    }

    // Router lọc nhóm sản phẩm (Bài 4)
    @GetMapping("/product/category/{categoryId}")
    public String productCategory(@PathVariable("categoryId") String categoryId, Model model) {
        model.addAttribute("categoryId", categoryId);
        return "product-category";
    }
}
