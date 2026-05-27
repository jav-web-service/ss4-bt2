package com.bt2;

import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    static class Order {
        private String orderId;
        private String customerName;
        private String address;
        private String productId;
        private int quantity;

        public Order(String orderId, String customerName, String address, String productId, int quantity) {
            this.orderId = orderId;
            this.customerName = customerName;
            this.address = address;
            this.productId = productId;
            this.quantity = quantity;
        }

        // Getters & setters
        public String getOrderId() { return orderId; }
        public void setOrderId(String orderId) { this.orderId = orderId; }

        public String getCustomerName() { return customerName; }
        public void setCustomerName(String customerName) { this.customerName = customerName; }

        public String getAddress() { return address; }
        public void setAddress(String address) { this.address = address; }

        public String getProductId() { return productId; }
        public void setProductId(String productId) { this.productId = productId; }

        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }
    }

    // DTO để nhận dữ liệu từ client
    static class OrderRequest {
        private String customerName;
        private String address;
        private String productId;
        private int quantity;

        // Getters & setters
        public String getCustomerName() { return customerName; }
        public void setCustomerName(String customerName) { this.customerName = customerName; }

        public String getAddress() { return address; }
        public void setAddress(String address) { this.address = address; }

        public String getProductId() { return productId; }
        public void setProductId(String productId) { this.productId = productId; }

        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }
    }

    @PostMapping
    public Order createOrder(@RequestBody OrderRequest request) {
        String generatedId = UUID.randomUUID().toString();
        return new Order(
                generatedId,
                request.getCustomerName(),
                request.getAddress(),
                request.getProductId(),
                request.getQuantity()
        );
    }
}


//| Tiêu chí | POST | PUT |
//| --- | --- | --- |
//| **Mục đích** | Tạo mới một tài nguyên trong hệ thống. Server sẽ sinh ra ``id`` hoặc định danh. | Cập nhật hoặc thay thế toàn bộ tài nguyên đã tồn tại. Client thường phải biết ``id`` trước. |
//| **Idempotent** | **Không idempotent**: gọi nhiều lần sẽ tạo nhiều bản ghi khác nhau. | **Idempotent**: gọi nhiều lần với cùng dữ liệu sẽ cho cùng một kết quả (ghi đè). |
//| **Khi nào dùng** | Khi client gửi dữ liệu để **tạo mới** (ví dụ: đơn hàng, user, bài viết). | Khi client muốn **cập nhật** hoặc **thay thế** tài nguyên đã có (ví dụ: chỉnh sửa thông tin đơn hàng với ``orderId`` đã biết). |
