# Danh Mục Đặc Tả Tính Năng Backend Theo 2 Sprint (ViVuViet)

Mỗi Feature được tách thành 1 file Markdown độc lập (gồm đầu việc cần code, hợp đồng API tối ưu 1–2 API/màn hình, toàn bộ quy tắc nghiệp vụ và checklist kiểm thử) để dùng trực tiếp khi dựng repo Backend mới từ đầu.

## Tài liệu nền tảng dùng chung
- **Thiết kế Database chuẩn 4NF (22 bảng + 7 Flyway SQL + 5 Trigger):** [BAO_CAO_DATABASE_4NF.md](file:///E:/NMCNPM/ViVuViet-backend/BAO_CAO_DATABASE_4NF.md)
- **Đặc tả API tối ưu (1–2 API / màn hình cho cả 3 Frontend):** [API_CONTRACT_OPTIMIZED.md](file:///E:/NMCNPM/API_CONTRACT_OPTIMIZED.md)
- **Quy tắc code & Convention Backend:** [CODING_CONVENTIONS.md](file:///E:/NMCNPM/CODING_CONVENTIONS.md)

---

## Sprint 1: Nền tảng & Quản lý danh mục (38 SP)

| Feature | Tài liệu chi tiết | Trọng tâm |
|---|---|---|
| **Feature 1** (`1.1`) | [feature-01-setup-architecture.md](file:///E:/NMCNPM/docs/features/sprint-1/feature-01-setup-architecture.md) | Khởi tạo Spring Boot 4 / Java 17 / Docker / Envelope / `GlobalExceptionHandler` |
| **Feature 2** (`1.2`) | [feature-02-database-4nf-migrations.md](file:///E:/NMCNPM/docs/features/sprint-1/feature-02-database-4nf-migrations.md) | 22 bảng chuẩn 4NF + 7 file Flyway Migration (`V1..V7`) + 5 Trigger |
| **Feature 3** (`1.3`) | [feature-03-auth-rbac-profile.md](file:///E:/NMCNPM/docs/features/sprint-1/feature-03-auth-rbac-profile.md) | Đăng ký, Đăng nhập 1 API, JWT + Refresh Rotation, Blacklist, Multi-Tenant RBAC, Profile |
| **Feature 4** (`1.4`) | [feature-04-areas-routes-trips.md](file:///E:/NMCNPM/docs/features/sprint-1/feature-04-areas-routes-trips.md) | Khu vực, Tuyến đường, Chuyến xe (1 API kèm `assignment + seatSummary`), Tìm kiếm công khai, **Observer Pattern** |
| **Feature 5** (`1.5`) | [feature-05-sprint1-integration-demo.md](file:///E:/NMCNPM/docs/features/sprint-1/feature-05-sprint1-integration-demo.md) | `DemoDataSeeder`, Integration Test & Demo Sprint 1 |

---

## Sprint 2: Nghiệp vụ Đặt vé & Điều hành (40 SP)

| Feature | Tài liệu chi tiết | Trọng tâm |
|---|---|---|
| **Feature 6** (`2.1`) | [feature-06-booking-seats-customers.md](file:///E:/NMCNPM/docs/features/sprint-2/feature-06-booking-seats-customers.md) | Giữ ghế 5 phút chống Double-Booking, Xác nhận/Hủy đơn, Quản lý Đơn đặt 1 API (7 tab — **Strategy Pattern**), Khách hàng |
| **Feature 7** (`2.2`) | [feature-07-vehicles-drivers-dispatch.md](file:///E:/NMCNPM/docs/features/sprint-2/feature-07-vehicles-drivers-dispatch.md) | Xe + Sơ đồ ghế + 4 Giấy tờ, Tài xế (1 tài xế – 1 nhà xe), Phân công 4NF, Điều hành App Tài xế (`locdz`) |
| **Feature 8** (`2.3`) | [feature-08-dashboard-revenue-integration.md](file:///E:/NMCNPM/docs/features/sprint-2/feature-08-dashboard-revenue-integration.md) | Dashboard Overview (1 API), Doanh thu & Đối soát thực thu (1 API), Test toàn trình & Demo Sprint 2 |
