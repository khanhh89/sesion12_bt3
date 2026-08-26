package com.rikkei.mcp.dto;

import com.rikkei.mcp.entity.Shipment;
import java.time.LocalDate;

/**
 * DTO an toàn chỉ chứa các thông tin công khai tối thiểu phục vụ tra cứu đơn hàng.
 * Đã loại bỏ 100% các trường PII nhạy cảm (customerFullName, customerPhone, customerAddress, customerWalletBalance).
 */
public record ShipmentPublicStatusDTO(
    String trackingCode,
    String status,
    String currentLocation,
    LocalDate estimatedDeliveryDate,
    String shipperName
) {
    /**
     * Chuyển đổi từ JPA Entity nhạy cảm sang DTO công khai an toàn.
     */
    public static ShipmentPublicStatusDTO fromEntity(Shipment entity) {
        return new ShipmentPublicStatusDTO(
            entity.getTrackingCode(),
            entity.getStatus(),
            entity.getCurrentLocation(),
            entity.getEstimatedDeliveryDate(),
            entity.getShipperName()
        );
    }
}
