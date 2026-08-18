package btvn.it213_ss4_ex2.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "incident_reports")
public class IncidentReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Hệ thống tự quản lý, AI không được chạm vào

    @Column(name = "driver_id", nullable = false)
    private String driverId;

    @Column(nullable = false)
    private String location;

    @Column(name = "issue_description", columnDefinition = "TEXT", nullable = false)
    private String issueDescription;

    @Column(name = "severity_level", nullable = false)
    private String severityLevel;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt; // Thời điểm hệ thống ghi nhận

    @Column(nullable = false)
    private String status; // Trạng thái xử lý (PENDING, RESOLVED...)

    // Hibernate bắt buộc phải có No-args constructor
    protected IncidentReport() {
    }

    // Constructor phục vụ việc mapping từ DTO (Defensive Programming)
    public IncidentReport(IncidentExtraction extraction) {
        if (extraction == null) {
            throw new IllegalArgumentException("Dữ liệu bóc tách không được để trống");
        }
        // Có thể thêm các bước validate business logic ở đây trước khi gán
        this.driverId = extraction.driverId();
        this.location = extraction.location();
        this.issueDescription = extraction.issueDescription();
        this.severityLevel = extraction.severityLevel();

        // Khởi tạo các trường do hệ thống tự quản lý
        this.createdAt = LocalDateTime.now();
        this.status = "PENDING";
    }

    // Chỉ cung cấp Getters (và Setter nếu thật sự cần thiết cho update sau này).
    // Không cung cấp setter cho id hay createdAt.
    public Long getId() { return id; }
    public String getDriverId() { return driverId; }
    public String getLocation() { return location; }
    public String getIssueDescription() { return issueDescription; }
    public String getSeverityLevel() { return severityLevel; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public String getStatus() { return status; }
}