package com.rikkei.mcp.tools;

import com.rikkei.mcp.dto.ShipmentPublicStatusDTO;
import com.rikkei.mcp.repository.ShipmentRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
public class ShipmentTrackingTool {

    private final ShipmentRepository shipmentRepository;

    public ShipmentTrackingTool(ShipmentRepository shipmentRepository) {
        this.shipmentRepository = shipmentRepository;
    }

    @Tool(name = "get_shipment_details", description = "Tra cứu trạng thái đơn hàng công khai theo mã vận đơn")
    public ShipmentPublicStatusDTO getShipmentDetails(
            @ToolParam(description = "Mã vận đơn, ví dụ: RK-88219") String trackingCode) {
        
        // AN TOÀN BẢO MẬT: Ánh xạ JPA Entity sang Record DTO an toàn trước khi trả dữ liệu về cho MCP Framework
        return shipmentRepository.findByTrackingCode(trackingCode)
            .map(ShipmentPublicStatusDTO::fromEntity)
            .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy vận đơn: " + trackingCode));
    }
}
