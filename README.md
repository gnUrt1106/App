# CMTOplus 1.1.399-ue (CMT Phonene) — Mã nguồn giải dịch & Phân tích

Kho lưu trữ này chứa mã nguồn giải dịch, tài nguyên và báo cáo phân tích kỹ thuật của **`CMTOplus-1.1.399-ue.apk`** (lấy từ thư mục Google Drive đã chạy JADX `1.5.6-overproduction.1`).

> Chi tiết phân tích đầy đủ: xem [ANALYSIS.md](./ANALYSIS.md). Báo cáo audit & các bản sửa đã áp dụng: xem [AUDIT_REPORT.md](./AUDIT_REPORT.md).

## Tổng quan nhanh

| Thuộc tính | Giá trị |
| --- | --- |
| Tên ứng dụng (`app_name`) | `CMT Phonene` |
| Package (`applicationId`) | `com.devsync.app` |
| Namespace mã nguồn | `com.xuannguyen.cmtoppo` |
| Phiên bản | `1.1.399-ue` (`versionCode: 709`, kênh `ue`) |
| SDK | `minSdkVersion: 35` (Android 15), `targetSdkVersion: 37`, `compileSdkVersion: 37` |
| Chứng chỉ ký (`DEVSYNC.RSA`) | `CN=DevSync Utility, O=DevSync, C=VN` (RSA 4096-bit, SHA256withRSA) |
| Backend chính | `https://cmtapp.choimaytau.com` |
| Kho tải ROM | `https://rom.choimaytau.com` |
| Liên hệ hỗ trợ (trong `BuildConfig`) | Zalo `0899813596` · Telegram `@mitomtreem` |

**Chức năng chính:** công cụ tiện ích Android (Kotlin + Jetpack Compose) phục vụ chuyển đổi vùng / flash ROM, giữ dữ liệu (`keep`), sửa lỗi và bảo trì cho thiết bị **OPPO / OnePlus / Realme (ColorOS)** và **Vivo / iQOO (OriginOS / FuntouchOS)**, tích hợp:
- Quản lý và tải gói ROM dung lượng lớn (`~9–11 GB`) từ CDN có resume (`RomDownloadService`, `RomDownloadJobService`).
- Thực thi thao tác hệ thống đặc quyền qua cầu nối shell/ADB không dây (`ShellBridge`, `ShellBroker`, `ShellProvider`) và tiện ích native `libcmt-keep-finish.so`.
- Chẩn đoán / sửa lỗi chuyên biệt cho Vivo (RF, NV backup mã hoá R2, GNSS, Zalo audio, thông báo thiết bị, camera CN).
- Khoá dung lượng OTA (`OTA capacity protection`) và quy trình giữ hồ sơ người dùng khi nâng cấp (`KeepUsersMain`, `KeepProfileProbeProvider`).
- **Hỗ trợ từ xa (Remote Lab):** relay ADB qua WebSocket tới kỹ thuật viên bằng mã hỗ trợ 8 chữ số (`cmtoplus://lab`, `RemoteLabService`).
- Hệ thống đơn hàng, thanh toán chuyển khoản QR / USDT (`TRC20`, `BEP20`), cấp phép ràng buộc thiết bị qua `AndroidKeyStore` StrongBox và tự cập nhật APK.

## Cấu trúc thư mục

```text
.
├── ANDROID-RECONSTRUCTION.txt   # Ghi chú trạng thái giải dịch của JADX
├── ANALYSIS.md                  # Báo cáo phân tích kỹ thuật chi tiết
├── jadx-report.json             # Báo cáo chi tiết 21.019 method từ JADX 1.5.6
├── resources/                   # Toàn bộ tài nguyên APK (226 tệp)
│   ├── AndroidManifest.xml
│   ├── assets/                  # catalog-release.json, rom-archives*.json, core/v2_*, vivo/*.img, diagnostics/worker-observer
│   ├── lib/arm64-v8a/           # libcmt-keep-finish.so, libspake2.so, libconscrypt_jni.so, libandroidx.graphics.path.so
│   ├── META-INF/                # DEVSYNC.RSA, DEVSYNC.SF, MANIFEST.MF, metadata thư viện
│   └── res/                     # strings.xml (en & vi), layout, drawable, mipmap, xml
├── smali/                       # Bản smali dự phòng cho các lớp ứng dụng có method lỗi decompile (49 tệp)
└── sources/
    └── com/                     # Toàn bộ mã nguồn Java giải dịch của ứng dụng (827 tệp)
        ├── devsync/app/R.java
        └── xuannguyen/cmtoppo/  # root, core, download, lab, service, ui, ui/theme
```

## Phạm vi dữ liệu đưa lên GitHub

- **Đã bao gồm:**
  - 100% mã nguồn Java giải dịch của ứng dụng (`sources/com/`, **827 tệp**, ~30 MB).
  - 100% tài nguyên APK (`resources/`, **226 tệp**, ~9.6 MB), gồm cả thư viện native `arm64-v8a`, `worker-observer`, 17 hồ sơ `core/v2_*` và 3 ảnh `assets/vivo/*.img`.
  - Bản `smali/` dự phòng cho **69 lớp ứng dụng** có phương thức bị lỗi giải dịch trong `jadx-report.json` (**49 tệp `.smali`** vì JADX gộp các inner/anonymous class như `MainViewModel$5` và `ServiceClient$Companion` vào trong tệp `.smali` của lớp bao ngoài).
  - `ANDROID-RECONSTRUCTION.txt` và `jadx-report.json`.
- **Đã loại trừ:**
  - Các gói thư viện bên thứ ba đã decompile (`_COROUTINE`, `android`, `androidx`, `io`, `kotlin`, `kotlinx`, `okhttp3`, `okio`, `org` trong `sources/` và `smali/`) để tránh phình kho lưu trữ bởi mã nguồn boilerplate.
  - Các tệp hệ thống `.DS_Store`.

## Lưu ý

Đây là bản giải dịch từ công cụ JADX (`1.5.6-overproduction.1`), không phải mã nguồn Kotlin gốc. Theo `ANDROID-RECONSTRUCTION.txt`, toàn APK có `169` method giải dịch lỗi (trong đó `103` method thuộc `com.xuannguyen.cmtoppo.*`), do đó nên đối chiếu thêm với thư mục `smali/` khi đọc các hàm quan trọng như `MainViewModel`, `ShellBridge`, `SimUpgrade` hoặc `ServiceClient`.