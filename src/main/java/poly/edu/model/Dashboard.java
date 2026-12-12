package poly.edu.model;

import java.util.Date;

public class Dashboard {
    private String shopName;
    private String description;
    private int productCount;
    private int orderToday;
    private double revenueToday;
    private Date updatedAt;
    private String adminName;

    public Dashboard() {
    }

    public Dashboard(String shopName, String description, int productCount, int orderToday, double revenueToday, Date updatedAt, String adminName) {
        this.shopName = shopName;
        this.description = description;
        this.productCount = productCount;
        this.orderToday = orderToday;
        this.revenueToday = revenueToday;
        this.updatedAt = updatedAt;
        this.adminName = adminName;
    }

    public String getShopName() {
        return shopName;
    }

    public void setShopName(String shopName) {
        this.shopName = shopName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getProductCount() {
        return productCount;
    }

    public void setProductCount(int productCount) {
        this.productCount = productCount;
    }

    public int getOrderToday() {
        return orderToday;
    }

    public void setOrderToday(int orderToday) {
        this.orderToday = orderToday;
    }

    public double getRevenueToday() {
        return revenueToday;
    }

    public void setRevenueToday(double revenueToday) {
        this.revenueToday = revenueToday;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getAdminName() {
        return adminName;
    }

    public void setAdminName(String adminName) {
        this.adminName = adminName;
    }
}
