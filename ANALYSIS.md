# Báo cáo Phân tích Kỹ thuật: `CMTOplus-1.1.399-ue.apk`

> Lưu ý: Thư mục nguồn trên Google Drive là kết quả giải dịch sẵn bằng **JADX `1.5.6-overproduction.1`** (không phải tệp `.apk` nhị phân gốc). Mọi số liệu, đường dẫn, tên lớp và chuỗi dưới đây đều được trích xuất trực tiếp từ dữ liệu đã tải vào repository này.

---

## 1. Thông tin nhận diện & Chữ ký

| Trường | Giá trị | Nguồn |
| --- | --- | --- |
| `app_name` (en / vi) | `CMT Phonene` | `resources/res/values/strings.xml`, `resources/res/values-vi/strings.xml` |
| `package` / `APPLICATION_ID` | `com.devsync.app` | `resources/AndroidManifest.xml`, `BuildConfig.java` |
| Namespace mã nguồn | `com.xuannguyen.cmtoppo` | `sources/com/xuannguyen/cmtoppo/` |
| `versionName` / `versionCode` | `1.1.399-ue` / `709` | `AndroidManifest.xml`, `BuildConfig.java` |
| `BUILD_TYPE` / `SERVICE_CHANNEL` | `ue` / `ue` (`APP_NAMESPACE = "-ue"`) | `BuildConfig.java` |
| `DEBUG` / `TRIAL_BUILD` | `false` / `false` | `BuildConfig.java` |
| `ALLOW_PRELOAD_ROOT` / `ROM_DOWNLOADS_ENABLED` | `true` / `true` | `BuildConfig.java` |
| `minSdk` / `targetSdk` / `compileSdk` | `35` / `37` / `37` (codename `17`) | `AndroidManifest.xml` |
| Ngôn ngữ hỗ trợ | `en` (2.457 chuỗi), `vi` (2.455 chuỗi) | `res/xml/locale_config.xml`, `res/values*/strings.xml` |
| `SUPPORT_CODE_PREFIX` | `CMT` | `BuildConfig.java` |
| Hỗ trợ Zalo / Telegram | `0899813596` (`https://zalo.me/0899813596`) / `@mitomtreem` (`https://t.me/mitomtreem`) | `BuildConfig.java` |
| Chữ ký APK | `META-INF/DEVSYNC.RSA` — Owner/Issuer: `CN=DevSync Utility, O=DevSync, C=VN`, RSA 4096-bit, `SHA256withRSA`, Serial `523b7c782716d40b`, hiệu lực `2026-12-17` đến `2054-05-04` | `keytool -printcert` |
| SHA-256 chứng chỉ ký | `ED:D6:16:39:F5:3B:5A:55:A2:40:0A:AB:63:59:61:1D:D8:B2:C0:D4:11:FB:8A:94:AC:9A:07:F8:2A:B4:18:C1` | `keytool -printcert` |
| Build provenance | `generate_error_reason: NO_VALID_GIT_FOUND` | `META-INF/version-control-info.textproto` |

**Dấu vết đổi tên package (lịch sử):** bên trong chuỗi của hai binary native `libcmt-keep-finish.so` và `worker-observer` còn tham chiếu tới các đường dẫn `no_backup/jobs/` của các package ID cũ: `com.oplusutil.tool`, `com.hypexsys.kit`, `com.mobisys.kit`, `com.xuannguyen.cmtoppo`, `com.xuannguyen.cmtoppo.ue` bên cạnh package hiện tại `com.devsync.app`.

---

## 2. Phân tích `AndroidManifest.xml`

### 2.1. Quyền (Permissions)
- Mạng & đồng bộ: `INTERNET`, `ACCESS_NETWORK_STATE`, `ACCESS_LOCAL_NETWORK` (Android 17 / SDK 37), `WAKE_LOCK`.
- Dịch vụ nền & khởi động: `FOREGROUND_SERVICE`, `FOREGROUND_SERVICE_DATA_SYNC`, `FOREGROUND_SERVICE_SPECIAL_USE`, `RUN_USER_INITIATED_JOBS`, `RECEIVE_BOOT_COMPLETED`.
- Thông báo: `POST_NOTIFICATIONS`, `POST_PROMOTED_NOTIFICATIONS`.
- Cài đặt & hệ thống: `REQUEST_INSTALL_PACKAGES` (tự cập nhật APK), `WRITE_SECURE_SETTINGS` (cấu hình hệ thống / giữ kết nối ADB sau khi cấp qua shell).
- Quyền chữ ký nội bộ: `com.devsync.app.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`.

### 2.2. `<queries>` (gói ứng dụng được kiểm tra)
`com.coloros.gallery3d`, `com.android.camera`, `com.vivo.carrierlocation`, `com.google.android.projection.gearhead`, `com.google.android.apps.maps`, `vn.vietmap.live`.

### 2.3. Thành phần ứng dụng (Components)
| Loại | Lớp | `exported` | Quyền / Ghi chú |
| --- | --- | --- | --- |
| Activity | `com.xuannguyen.cmtoppo.MainActivity` | `true` | `LAUNCHER`; deep link `cmtoplus://resume` và `cmtoplus://lab` |
| Receiver | `com.xuannguyen.cmtoppo.core.PostbootCompletionReceiver` | `true` | `directBootAware="true"`; lắng nghe `LOCKED_BOOT_COMPLETED`, `BOOT_COMPLETED`, `MY_PACKAGE_REPLACED` |
| Receiver | `com.xuannguyen.cmtoppo.lab.RemoteLabBootReceiver` | `true` | Lắng nghe `BOOT_COMPLETED` để tự lên lịch lại phiên Remote Lab nếu lease còn hạn |
| Receiver | `com.xuannguyen.cmtoppo.service.UpdateInstallReceiver` | `false` | Nhận kết quả tự cài đặt APK cập nhật |
| Provider | `com.xuannguyen.cmtoppo.core.ShellProvider` | `true` | Authority `com.devsync.app.shell`, yêu cầu `INTERACT_ACROSS_USERS_FULL`; code kiểm tra `Binder.getCallingUid() == 2000` (chỉ shell/ADB) |
| Provider | `com.xuannguyen.cmtoppo.core.KeepProfileProbeProvider` | `true` | `directBootAware="true"`, authority `com.devsync.app.keep-profile-probe`, yêu cầu `INTERACT_ACROSS_USERS_FULL`; code chỉ cho UID `0` hoặc `2000` và kiểm tra SHA-256 APK + serial user |
| Provider | `androidx.core.content.FileProvider` | `false` | Authority `com.devsync.app.files`, chia sẻ `files-path/shared-ue/` và `cache-path/shared-ue/` (`res/xml/share_paths.xml`) |
| Service | `com.xuannguyen.cmtoppo.download.RomDownloadService` | `false` | `foregroundServiceType="dataSync"` |
| Service | `com.xuannguyen.cmtoppo.download.RomDownloadJobService` | `false` | `BIND_JOB_SERVICE` |
| Service | `com.xuannguyen.cmtoppo.service.DebugSessionService` | `false` | `foregroundServiceType="dataSync"` |
| Service | `com.xuannguyen.cmtoppo.service.OperationKeepAliveService` | `false` | `foregroundServiceType="dataSync"` |
| Service | `com.xuannguyen.cmtoppo.lab.RemoteLabService` | `false` | `foregroundServiceType="specialUse"`, subtype `remote_adb_lab_relay` |
| Service | `com.xuannguyen.cmtoppo.lab.RemoteLabBootJobService` | `false` | `BIND_JOB_SERVICE` |

Cấu hình bảo mật Manifest: `allowBackup="false"`, `usesCleartextTraffic="false"`, `extractNativeLibs="false"`, `backup_rules.xml` và `data_extraction_rules.xml` loại trừ toàn bộ domain (`root`, `file`, `database`, `sharedpref`, `external`).

---

## 3. Kiến trúc mã nguồn & Các lớp cốt lõi

Tổng số tệp Java trong `sources/com/`: **827 tệp** (~30 MB), gồm `com.devsync.app.R` và 6 phân hệ chính dưới `com.xuannguyen.cmtoppo`:

| Package | Tệp `.java` | Lớp top-level | Vai trò chính |
| --- | --- | --- | --- |
| `com.xuannguyen.cmtoppo` | 113 | 24 | Entry point & state trung tâm: `MainActivity`, `MainActivityKt`, `MainViewModel` (20.842 dòng), `BuildConfig`, `DeviceKt`, `AppLocalePolicy`, `X9uSuperSync` |
| `com.xuannguyen.cmtoppo.core` | 305 | 203 | Điều phối flash/keep, cầu nối shell, profile thiết bị, Vivo RF/NV/GNSS/Camera/Zalo, SIM upgrade, `PaymentOrderMonitor`, `SessionLedger`, `JobReconciler`, `EncryptedR2Blob` |
| `com.xuannguyen.cmtoppo.download` | 20 | 12 | Tải & staging gói ROM hỗ trợ HTTP Range chunk và chọn mirror: `RomDownloadService`, `RomDownloadJobService`, `RomStagingPipeline`, `MirrorSelection` |
| `com.xuannguyen.cmtoppo.lab` | 67 | 17 | Relay ADB không dây từ xa qua WebSocket: `RemoteLabService`, `RemoteLabController`, `RemoteLabAdbHelper`, `RemoteLabAdbSession`, `RemoteLabProtocol`, `RemoteLabLeaseStore`, `RemoteLabUiKt` (3.723 dòng) |
| `com.xuannguyen.cmtoppo.service` | 67 | 50 | Client API & dịch vụ nền: `ServiceClient` (17.034 dòng), `PayloadDelivery`, `CrashTelemetry`, `ApkInstaller`, `DebugSessionService`, `OperationKeepAliveService`, `UsdtWallet`, `SupportTicket`, `ServiceReceipt` |
| `com.xuannguyen.cmtoppo.ui` (+ `theme`) | 251 + 3 | 28 + 3 | Giao diện Jetpack Compose & state machine luồng khách hàng (`WorkflowUiKt` 26.948 dòng, `UeWorkflowUiKt` 32.979 dòng, `JourneyStateMachine`, `KitKt`, `QrCode`) |

### Một số cơ chế kỹ thuật đáng chú ý
1. **Cầu nối Shell đặc quyền (`ShellProvider` + `ShellBridge` + `ShellBroker`):**
   - `ShellProvider.call("attach", challenge, bundle)` chỉ chấp nhận `Binder.getCallingUid() == 2000` (shell/ADB) và trả về `IBinder` khớp với `challenge` đang chờ.
   - `ShellBridge` trích xuất hai binary native (`libcmt-keep-finish.so` -> `/data/local/tmp/cmtoppo-core/keep-finish` và `assets/diagnostics/worker-observer` -> `/data/local/tmp/cmtoppo-observers/`), kiểm tra chống symlink và đối chiếu SHA-256 trước khi chạy.
2. **Bảo toàn dữ liệu & xác minh sau khởi động (`KeepUsersMain`, `KeepProfileProbeProvider`, `PostbootCompletionReceiver`):**
   - `KeepProfileProbeProvider` hỗ trợ lệnh `prepare` / `observe` từ UID `0` hoặc `2000`, giới hạn ở các user `{0, 995, 996, 997, 998, 999}`, kiểm tra SHA-256 của chính APK và `UserManager.getSerialNumberForUser(...)` để bảo đảm user không bị tạo lại.
   - `PostbootCompletionReceiver` đọc tệp job UUID (`v2_*`) sau khi boot và gửi báo cáo lên `/api/cmt/reports`.
3. **Remote ADB Lab (`com.xuannguyen.cmtoppo.lab`):**
   - Sử dụng mã hỗ trợ 8 chữ số (`XXXX-XXXX`, hỗ trợ deep link `cmtoplus://lab/...`).
   - Dùng `libadb-android` + `spake2-java` để ghép nối ADB không dây (6 chữ số) và chuyển tiếp luồng TCP ADB qua WebSocket nhị phân với header 5 byte (`1 byte type + 4 byte big-endian streamId + payload`).
   - Lưu lease để có thể tự kết nối lại sau reboot qua `RemoteLabBootReceiver` + `RemoteLabBootJobService`.
4. **Thanh toán & cấp phép (`PaymentOrderMonitor`, `UsdtWallet`, `ServiceClient`):**
   - Hỗ trợ chuyển khoản ngân hàng qua mã QR (tự polling `/api/cmt/orders/{id}/wait`), thanh toán USDT qua mạng `TRC20` / `BEP20` (gửi TxID chờ admin duyệt), mã duyệt CTV 3 ký tự và chính sách miễn phí cho máy có lịch sử từng làm qua CMT (`ue_act_super_sync_free_hint`).
   - Khởi tạo cặp khoá RSA 2048-bit trong `AndroidKeyStore` với `setIsStrongBoxBacked(z)` và kiểm tra `keyInfo.getSecurityLevel() == 2` kèm chuỗi chứng chỉ attestation (2–8 chứng chỉ) trong `ServiceClient.generateKeyOnce(...)`.
   - Mã nguồn `SimUpgrade.java` cũng dùng khoá `EC` trong `AndroidKeyStore` và kiểm tra mức bảo mật phần cứng (`1` = TEE hoặc `2` = StrongBox).
5. **Sao lưu NV cho Vivo (`VivoNvBackup`, `EncryptedR2Blob`):**
   - Sử dụng `AES-GCM` (tag 128-bit) để mã hoá blob và có cơ chế xin presigned URL đẩy lên Cloudflare R2 (`/api/cmt/vivo/nv-backup/presign`).

---

## 4. Điểm cuối mạng (Network Endpoints) & Giao thức

- **Backend API chính (`BuildConfig.SERVICE_URL`):** `https://cmtapp.choimaytau.com`
- **CDN gói ROM:** `https://rom.choimaytau.com/<sha256>/<filename>.zip` (63 URL duy nhất trong `resources/assets/`)
- **Liên kết ngoài khác:** `https://t.me/mitomtreem`, `https://zalo.me/0899813596`, `https://youtu.be/W015-i7Kdmo`

### Các API route tìm thấy dưới `/api/cmt/`
| Endpoint | Phương thức / Nơi gọi | Mục đích |
| --- | --- | --- |
| `/api/cmt/catalog?protocol=2&channel=ue&client=709` | `MainViewModel$photosAiLabel$1$result$1` | Lấy danh mục hồ sơ & chính sách runtime |
| `/api/cmt/runtime?engine=3&installation=...` | `ServiceClient` | Tải gói runtime (có kiểm tra chữ ký `RUNTIME_PUBLIC_KEY`) |
| `/api/cmt/app-update` | `MainViewModel` | Kiểm tra & tải bản cập nhật APK |
| `/api/cmt/orders/{id}/wait` | `MainViewModel$paymentOrderMonitor$2$1$res$1` | Theo dõi trạng thái đơn thanh toán |
| `/api/cmt/reports` | `MainViewModel`, `PostbootCompletionReceiver` | Gửi báo cáo lỗi & trạng thái post-boot |
| `/api/cmt/reports/{id}/status` & `/reply` | `ServiceClient`, `MainViewModel$bridge$16$1` | Theo dõi / trả lời ticket hỗ trợ |
| `/api/cmt/debug-sessions/by-slug/{slug}` | `MainViewModel` | Mở phiên debug từ xa theo slug |
| `/api/cmt/debug-sessions/{id}/status` & `/reply` | `PayloadDelivery`, `MainViewModel$bridge$16$1` | Long-poll trạng thái (etag) và trả lời phiên debug |
| `/api/cmt/debug-sessions/rebind` | `PayloadDelivery` | Gắn lại phiên debug |
| `/api/cmt/telemetry/crash` | `CrashTelemetry` | Gửi báo cáo crash |
| `/api/cmt/tester-lab/claim` | `RemoteLabService$createAndroidEnvironment$1` | Đổi mã 8 số lấy lease phiên Remote Lab |
| `/api/cmt/tester-lab/ws` | `RemoteLabService`, `RemoteLabLeaseStore` | Kênh WebSocket relay ADB |
| `/api/cmt/vivo/nv-backup` & `/presign` | `ServiceClient`, `MainViewModel$createFlashLaunchCoordinator$2` | Sao lưu / presign R2 dữ liệu NV Vivo |
| `/api/cmt/vivo/rf-eligibility?deviceHash=...` | `MainViewModel$photosAiLabel$1$result$1` | Kiểm tra điều kiện nâng cấp RF Vivo |
| `/api/cmt/vivo/rf-verified-boms` | `ServiceClient` | Lấy danh sách BOM RF đã xác minh |
| `/api/cmt/vivo/rf-origin-check` | `WorkflowUiKt$$ExternalSyntheticLambda16` | Kiểm tra nguồn gốc RF thiết bị Vivo |
| `/api/cmt/vivo/rf-diagnose` (`/{id}/probe-result`, `/verify`, `/user-reply`) | `ServiceClient`, `FlashLaunchCoordinator$...` | Quy trình chẩn đoán RF Vivo tương tác với server/AI |
| `/api/cmt/vivo/rf-autotune-report` | `MainViewModel$bridge$16$1` | Gửi báo cáo auto-tune RF Vivo |

### Khoá công khai trong `BuildConfig.java`
Ba khoá **RSA public key** dùng để xác minh chữ ký từ server (không phải private key):
- `LICENSE_PUBLIC_KEY` (RSA 2048-bit)
- `RUNTIME_PUBLIC_KEY` (RSA 3072-bit)
- `UE_CATALOG_PUBLIC_KEY` (RSA 3072-bit)

---

## 5. Thiết bị hỗ trợ & Tài nguyên gói ROM (`resources/assets/`)

### 5.1. Danh sách 24 dòng máy khai báo trong `OemModelsKt.java`
- **OPPO / OnePlus / Realme (`oplus` — 14 mẫu):**
  `find_n3` (`22003`), `find_n5` (`24001`, `24002`), `find_n6` (`25001`, `25002`), `find_x8` (`23101`), `find_x8_pro` (`23105`), `find_x9` (`24087`, `24203`), `find_x9_pro` (`24081`), `find_x9_ultra` (`25021`, `25022`, `25211`), `find_x10` (`26011`), `find_x10_pro_max` (`26015`), `oneplus_15` (`24831`, `24863`), `oneplus_ace_6t` (`24855`, `24877`), `oppo_pad_mini` (`25928`), `realme_gt8_pro` (`24624`).
- **Vivo (`vivo` — 10 mẫu):**
  `vivo_x200` (`PD2415*`, `PD2419MA`, `PD2458MA`), `vivo_x200_pro` (`PD2405*`), `vivo_x300` (`PD2509*`), `vivo_x300_pro` (`PD2502*`), `vivo_x300_ultra` (`PD2547*`), `vivo_x500` (`PD2609*`), `vivo_x500_pro` (`PD2608*`), `vivo_x500_pro_max` (`PD2602*`), `vivo_x_fold3_pro` (`PD2337*`), `vivo_x_fold6` (`PD2545*`).

### 5.2. Tệp catalog & 17 hồ sơ `assets/core/v2_*`
- `catalog-release.json`: `schemaVersion: 1`, `baselineRelease: "1.1.0"`, `channel: "public"`, `generator: "catalog_registry"`, liệt kê hash SHA-256 cho **89 tệp asset** và **17 hồ sơ** (`v2_*`). Đáng chú ý trong build này chỉ có **4 hồ sơ `v2_x9pro_*`** có `deviceWritesEnabled: true` (`writeStage: "flash_trial"`, `sessionSchema: 2`); 13 hồ sơ còn lại ở trạng thái `deviceWritesEnabled: false` (`writeStage: "pending_hardware"`):
  - `v2_cn16_global600`, `v2_cn17_global600`, `v2_glo400_cn400`, `v2_glo600_cn400`
  - `v2_x9_cn16_502_glo17_keep`, `v2_x9_cn16_global600`, `v2_x9_cn17_101_glo17_keep`, `v2_x9_cn17_global600`, `v2_x9_glo16_600_glo17_keep`, `v2_x9_glo17_100_full_keep`, `v2_x9_glo600_cn502`
  - `v2_x9pro_cn16_400_glo17_102_keep` (**enabled**), `v2_x9pro_cn17_102_glo17_102_keep`, `v2_x9pro_cn17_105_glo17_102_keep`, `v2_x9pro_glo16_400_glo17_102_keep` (**enabled**), `v2_x9pro_glo16_500_glo17_102_keep` (**enabled**), `v2_x9pro_glo16_600_glo17_102_keep` (**enabled**)
- `rom-archives.json`: 17 khoá hồ sơ, trỏ tới **6 tệp `.zip` ROM** kích thước từ ~9.94 GB đến ~11.01 GB.
- `rom-archives-history.json`: 130 khoá, **62 tệp `.zip` duy nhất** (gồm cả gói `vivo_cn_camera_meat_*.zip`, Find N5, Find X8, Find X9/X10, Pad Mini, Realme GT8 Pro).
- `rom-profile-archives.json`: 137 khoá theo hash profile, **17 tệp `.zip` duy nhất** (gồm thêm Find N6).
- `runtime-repairs.json`: rỗng (`{"items": []}`).
- `core/sms-preload-upgrades.json`: ánh xạ 4 cặp SHA-256 nâng cấp preload SMS.

### 5.3. Ba ảnh phân vùng Vivo (`resources/assets/vivo/`)
Cả ba đều là ảnh hệ thống tệp **EROFS** (`348.160` byte, `LZ4_0PADDING`, nhãn SELinux `u:object_r:system_file:s0`) chứa `dyn.prop`, `apps.list`, `apps.list.sig`, `apps.version`:
- `pd2337_system_dyn.img` — `PD2337F_EX_A_17.3.6.5.W20` (`ro.vivo.dyn.name=DYNN`, Vivo X Fold3 Pro)
- `pd2547_17176_system_dyn.img` — `PD2547F_EX_A_17.1.7.6.W20` (`ro.vivo.dyn.name=NULL`, Vivo X300 Ultra)
- `pd2547_17181_system_dyn.img` — `PD2547F_EX_A_17.1.8.1.W20` (`ro.vivo.dyn.name=NULL`, Vivo X300 Ultra)

---

## 6. Binary Native & Thành phần mã nguồn mở

| Tệp | Loại ELF | Kích thước | Vai trò |
| --- | --- | --- | --- |
| `lib/arm64-v8a/libcmt-keep-finish.so` | **PIE executable** AArch64 (không phải thư viện JNI) | 41.144 B | Tiện ích C (`core/native/keep_finish.c`, `keep_display_cache.h`, `keep_display_repair.h`) được `ShellBridge.deployKeepFinishUtility()` giải nén ra `/data/local/tmp/cmtoppo-core/keep-finish` để chạy với quyền root/shell: kiểm tra `/metadata/ota/*`, `boot_id`, `oplusreserve2`, ngữ cảnh SELinux (`u:object_r:oplus_reserve_system_ssv:s0`), `ro.product.*_for_attestation`, `persist.sys.oplus.ota_ver_display` / `sota_ver_curr`, và hoàn tất bước `keep-finish` / `keep-display` trên máy X9/X10/Pro/Ultra. |
| `assets/diagnostics/worker-observer` | **PIE executable** AArch64 | ~9,2 KB | Giải nén ra `/data/local/tmp/cmtoppo-observers/`. Đọc `/proc/<pid>/cmdline`, `/proc/<pid>/status` và khoá `/data/local/tmp/.cmtoppo.lock` để in JSON `{"state":"%s","pid":%ld,"processState":"%c"}` (`RUNNING_THIS_JOB`, `RUNNING_OTHER_JOB`, `UNKNOWN`). |
| `lib/arm64-v8a/libspake2.so` | Shared object AArch64 | ~27,5 KB | Thư viện `spake2-java 2.2.1` cho ghép nối ADB không dây |
| `lib/arm64-v8a/libconscrypt_jni.so` | Shared object AArch64 | ~2,0 MB | Thư viện TLS `Conscrypt 2.5.3` |
| `lib/arm64-v8a/libandroidx.graphics.path.so` | Shared object AArch64 | ~9,9 KB | Thư viện đồ hoạ chuẩn của AndroidX Compose |

Giấy phép bên thứ ba nằm đầy đủ tại `resources/assets/open-source/` (Apache-2.0, BSD-3-Clause, GPL-3.0-or-later, MIT, BouncyCastle, Conscrypt, Harmony, Netty, libadb-android, spake2-java).

---

## 7. Đánh giá bảo mật & Quét rò rỉ bí mật

- **Quét secret trên `sources/com/` và `resources/`:** không phát hiện private key nhúng cứng (`BEGIN ... PRIVATE KEY`), AWS key (`AKIA...`), GitHub/Slack/Google API key hay JWT/Bearer token cứng. Chỉ có 3 RSA **public key** trong `BuildConfig.java`. Các tham chiếu `PrivateKey` / `PKCS8EncodedKeySpec` trong `ShellConnection.java`, `SimUpgrade.java`, `ServiceClient.java` là khoá phiên ADB động hoặc khoá sinh trong `AndroidKeyStore`.
- **Điểm bảo vệ tốt:** `usesCleartextTraffic="false"`, `allowBackup="false"`, tắt cloud backup/device transfer; `ShellProvider` và `KeepProfileProbeProvider` đều chặn UID gọi vào (`2000` hoặc `0`/`2000`) kèm quyền `INTERACT_ACROSS_USERS_FULL`; chống symlink và kiểm tra SHA-256 trước khi chạy binary trích xuất từ APK; StrongBox + attestation cho khoá thiết bị.
- **Lưu ý bề mặt tấn công / hành vi nhạy cảm:** ứng dụng có quyền rất cao ở tầng shell/root khi người dùng chủ động cấp qua ADB không dây (cài ROM, sửa thuộc tính hệ thống/NV, giữ quyền `WRITE_SECURE_SETTINGS`, và relay ADB qua Remote Lab từ xa tới server `cmtapp.choimaytau.com` sau khi nhập mã 8 chữ số). Do đó việc xác thực phiên ở phía server (`tester-lab/claim`, lease, chứng chỉ) đóng vai trò quyết định.

---

## 8. Trạng thái giải dịch JADX (`jadx-report.json`)

- Engine: `JADX 1.5.6-overproduction.1` (`schemaVersion: 1`)
- Tổng thống kê toàn APK: `18.738` method `generated`, `169` method `failed`, `0` `inconsistent`, `1.119` `notEmitted`, `993` `methodsWithoutBytecode`, `125` lỗi, `787` cảnh báo.
- Riêng package ứng dụng (`com.xuannguyen.*`): **`103` method lỗi trên `69` lớp** (gồm nhiều coroutine/inner class). Các lớp bị ảnh hưởng nhiều nhất:
  - `MainViewModel`: 20 method
  - `core.SimUpgrade`: 4 method
  - `core.KeepUsersMain`: 3 method
  - `core.ShellBridge`: 3 method
  - `MainViewModel$reboot$2`, `core.CatalogCoordinator`, `core.CoreEvent`, `core.FlashLaunchCoordinator`, `core.HistoricalSessionPolicy`, `core.JobReconciler`, `core.SessionLedger`, `service.ServiceClient`: 2 method mỗi lớp
  - Các lớp quan trọng khác (1 method): `core.ShellBroker`, `core.DeviceIdentityResolver`, `core.EnginePackage`, `core.PaymentOrderMonitor`, `core.VivoRfDoctorSessionRunner`, `core.VivoRfPostbootVerifier`, `download.RomStagingPipeline`, `ui.KitKt`, `ui.QrCode`, v.v.
- **Ví dụ thực tế về sai lệch decompiler:** tại `ShellBridge.java` dòng `2472–2477`, JADX xuất ra điều kiện đảo ngược `if (entry != null) { throw new IllegalStateException("Required value was null."); }` và `if (1 <= size || size >= 65537)`. Khi kiểm chứng logic nhạy cảm luôn cần đọc lại bản **`.smali`** tương ứng trong thư mục `smali/`.
- Tất cả **49 tệp `.smali`** bao phủ đủ 69 lớp lỗi (do JADX gộp 20 inner class vào tệp `.smali` của lớp ngoài) đã được lưu trong `smali/com/`.
