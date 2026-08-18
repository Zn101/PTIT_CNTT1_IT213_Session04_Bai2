package btvn.it213_ss4_ex2.model;

import com.fasterxml.jackson.annotation.JsonProperty;
// Sửa dòng import này:
import com.fasterxml.jackson.annotation.JsonPropertyDescription;

/**
 * Java Record bất biến, đại diện cho dữ liệu thô bóc tách từ AI.
 * Sử dụng annotations của Jackson để hướng dẫn LLM trả về đúng định dạng.
 */
public record IncidentExtraction(
        @JsonProperty(required = true)
        @JsonPropertyDescription("Tên tài xế hoặc mã tài xế báo cáo sự cố")
        String driverId,

        @JsonProperty(required = true)
        @JsonPropertyDescription("Địa điểm xảy ra sự cố (tọa độ hoặc địa chỉ cụ thể)")
        String location,

        @JsonProperty(required = true)
        @JsonPropertyDescription("Mô tả chi tiết về sự cố (ví dụ: hỏng lốp, tắc đường, tai nạn)")
        String issueDescription,

        @JsonProperty(required = true)
        @JsonPropertyDescription("Mức độ nghiêm trọng của sự cố. Chỉ được chọn: LOW, MEDIUM, HIGH, CRITICAL")
        String severityLevel
) {
}