# Báo cáo Audit & Trạng thái Sửa lỗi: `CMTOplus 1.1.399-ue`

> Tài liệu này tổng hợp kết quả kiểm tra độc lập bằng multi-agent swarm (4 agent kiểm tra + 1 agent `verifier` đối chiếu trực tiếp `.java`, `jadx-report.json` và `.smali`) cùng trạng thái các bản sửa đã áp dụng trực tiếp trên nhánh `import/cmtoplus-1.1.399-ue`.

---

## 1. Tóm tắt

| Nhóm | Critical | High | Medium | Low |
| --- | :---: | :---: | :---: | :---: |
| Phát hiện đã xác minh | 0 | **4** | **19** | **~22** |
| Đã sửa trực tiếp trong repository | — | **4/4** | **18/19** | Phần lớn mục an toàn |
| Hạng mục cần hoàn thiện ở dự án Kotlin/Gradle gốc | — | — | 1–2 (wire `CMTOppoTheme`, tách alias Keystore server+client) | Biên dịch & ký lại APK |

> **Lưu ý quan trọng:** Kho lưu trữ này là mã nguồn **đã giải dịch từ JADX `1.5.6-overproduction.1`** (không có Gradle/Android SDK/thư viện bên thứ ba), nên các thay đổi được kiểm chứng về mặt cấu trúc, cân bằng cú pháp Java, parse XML, parity EN/VI, SHA-256 tài nguyên và tương phản màu WCAG — **chưa thể biên dịch `gradle assemble` hay xuất APK mới ngay trong repo này**.

---

## 2. Bảng theo dõi các bản sửa đã áp dụng

### 2.1. Mức `High` (4/4 đã sửa)

| # | Vấn đề | Tệp đã sửa | Cách sửa |
| --- | --- | --- | --- |
| H1 | `PrivateTreeBackup.matchesSecureSettingsIds` bỏ lọt tệp bị sửa ngoài `settings_secure.xml` | `sources/com/xuannguyen/cmtoppo/core/PrivateTreeBackup.java` | Bổ sung `else { return false; }` khi lệch schema (`!hashSet.equals(hashSet2)`) hoặc khi phần tử thay đổi không phải `settings_secure.xml` / không qua kiểm tra thuộc tính |
| H2 | `KeepUsersMain.probe` rò rỉ 9 refcount `getContentProviderExternal`/lần gọi | `sources/com/xuannguyen/cmtoppo/core/KeepUsersMain.java` & `smali/com/xuannguyen/cmtoppo/core/KeepUsersMain.smali` | Thêm `break` ngay khi `objInvoke2 != null` (trong smali đổi `if-nez v7, :cond_4f` → `:cond_52`) |
| H3 | `RomDownloadService` có thể crash `ForegroundServiceDidNotStartInTimeException` trên Android 15+ | `sources/com/xuannguyen/cmtoppo/download/RomDownloadService.java`, `sources/com/xuannguyen/cmtoppo/MainViewModel.java` | Gọi phòng vệ `startForeground` + `stopForeground(2)` trước `stopSelf` ở cả 2 nhánh thoát sớm; kiểm tra `RomDownloadJobService.running` & `RomDownloadService.dataSyncTimedOut` trước khi gọi `startForegroundService` cho action điều khiển |
| H4 | `RemoteLabService.wsHttpClient` `readTimeout(0)`, bật redirect, đọc body không giới hạn | `sources/com/xuannguyen/cmtoppo/ui/Cta$$ExternalSyntheticLambda0.java`, `sources/com/xuannguyen/cmtoppo/lab/RemoteLabService$createAndroidEnvironment$1.java` | Tắt `followRedirects`/`followSslRedirects` trên `wsHttpClient`; tách `claimClient` với `readTimeout = 20s` và giới hạn body response `claimSession` tối đa `64 KiB` |

### 2.2. Mức `Medium` (Core, Shell, Security, Network, Download, Lab)

| Vấn đề | Tệp đã sửa | Trạng thái |
| --- | --- | --- |
| TOCTOU `dataSyncTimedOut` ở `DebugSessionService` & `OperationKeepAliveService` | `service/DebugSessionService.java`, `service/OperationKeepAliveService.java` | Đã sửa (bọc phòng vệ `startForeground` + `stopForeground(1)` trước `stopSelf`) |
| Thông báo `DebugSessionService` cứng tiếng Việt & bỏ sót alert `admin_reply` trùng tick | `service/DebugSessionService.java`, `service/DebugSessionService$$ExternalSyntheticLambda0.java`, `service/PayloadDelivery.java` | Đã sửa (tách riêng nhánh kiểm tra `admin_reply`, song ngữ EN/VI, đổi `Cmtopus` → `CMTOplus`) |
| Lệnh root `kill -9` mù theo `/data/local/tmp/agent.<pid>.*` | `core/TemporaryRootCleanup.java` | Đã sửa (kiểm tra `Uid` `0|2000`, `/proc/$ap/exe` & `cmdline`, chặn `system_server`/`zygote`/`adbd`/`init`) |
| Script tạm theo PID dễ đoán & chỉ đóng FD `[3-9]` | `core/PrivilegedRootTransport.java` | Đã sửa (`umask 077`, `mktemp -d`, chống symlink, dọn thư mục tạm, đóng mọi FD số `>= 3`) |
| Che giấu bí mật (`redact$app`) chưa đủ & export zip bỏ sót tệp JSON/wire | `core/ErrorReport.java`, `MainViewModel$exportLogs$1$warnings$1.java` | Đã sửa (bổ sung trường nhạy cảm + mẫu 64-hex gắn khoá, redact toàn bộ `.txt/.log/.json/.wire/.prop/.sh/.xml/.conf/.ini`) |
| `stageEvacuatedRom` rò rỉ `.tmp` nhiều GB & giữ lock `this` | `core/ShellBridge.java` | Đã sửa (thêm `evacuationLock` riêng, xoá `file2` trong `finally` nếu chưa commit) |
| `runBlocking` dùng `EmptyCoroutineContext` trong `runPrebootFinalizationNow` | `MainViewModel.java` | Đã giảm thiểu (chuyển sang `Dispatchers.IO`; cần refactor bỏ hẳn `runBlocking` trong code Kotlin gốc) |
| `KeepProfileProbeProvider.call$safe` check symlink sau `mkdirs()` | `core/KeepProfileProbeProvider.java` | Đã sửa (kiểm tra `parentFile`, `grandParent` và `file` trước khi `mkdirs()`) |
| Rò rỉ callback NSD `discoverPorts` | `lab/RemoteLabAdbHelper.java`, `lab/RemoteLabAdbHelper$discoverPorts$startType$listener$1.java` | Đã sửa (bổ sung `AtomicBoolean closed` như `watchPorts`) |
| Busy-spin `InterruptedException` trong `openAdbForGeneration` | `lab/RemoteLabController.java` | Đã sửa (thêm `break;` sau khi khôi phục cờ interrupt) |
| Trùng thông báo ongoing (ID `442` vs `439`) & xung đột importance channel | `lab/RemoteLabService.java`, `lab/RemoteLabService$$ExternalSyntheticLambda2.java`, `lab/RemoteLabBootJobService.java` | Đã sửa (thống nhất ID `439` và importance `3`) |
| `RomStagingPipeline` sleep không ngắt được, check `identity` phân biệt hoa/thường, compile regex trong vòng lặp | `download/RomStagingPipeline.java` | Đã sửa (dùng `download$lambda$18$sleepInterruptible`, `equalsIgnoreCase`, `static final CONTENT_RANGE_PATTERN`). Riêng `download$default` là method fail JADX nên chỉ sửa ở source Kotlin gốc |
| `fetchVivoVerifiedBoms` timeout 1s/1s quá thấp | `service/ServiceClient.java` | Đã sửa (`5000ms / 8000ms`) |
| Khoá RSA-2048 AndroidKeyStore dùng chung `SHA-1`+`PKCS1` & `OAEP` | `service/ServiceClient.java` | Đã ghi chú (giữ `SHA-1` tạm để tương thích giải mã `OAEP`/`MGF1ParameterSpec.SHA1` từ server; cần tách 2 alias ở cả client+server gốc) |

### 2.3. Mức `Low` (Core, Network, Download, Lab)

- `core/PostbootCompletionReceiver.java` & `lab/RemoteLabUiKt$$ExternalSyntheticLambda47.java`: thêm `AtomicBoolean inFlight` chống double-POST race.
- `core/ShellBridge.java` (`releaseAndCleanStaleRootLockAfterPurge`): bỏ `Files.deleteIfExists` TOCTOU trên tệp `.cmtoppo-root.lock`.
- `core/ShellBridge.java` (`supportAssessment`) & `core/ArtRuntimeMain.java` (`jobCommand`): drain stdout/stderr bằng thread phụ trước `waitFor()` chống deadlock > 64 KB.
- `core/ArtRuntimeMain.java` (`collect`): `getCanonicalPath()` trước khi kiểm tra tiền tố phân vùng hệ thống.
- `core/SessionStateStore.java` (`readFileDelta`): tiến `committedOffset` khi tail 512 KB không có `\n`.
- `core/SimUpgrade.java` (`atomic`): tạo tệp tạm và `chmod 0600` trước khi ghi dữ liệu.
- `download/RomDownloadJobService.java` (`onStopJob`): xoá cờ `running` trước khi trả `true` để reschedule.
- `lab/RemoteLabService.java` (`onDestroy`): shutdown `wsHttpClient.dispatcher` và `connectionPool.evictAll()`.
- `lab/RemoteLabAdbSession.java`: giới hạn `readerPool` từ `newCachedThreadPool()` thành `newFixedThreadPool(16)`.
- `lab/RemoteLabController.java`, `service/ServiceClient.java`, `service/PayloadDelivery.java`: `URLEncoder.encode(..., "UTF-8")` cho query params `session`, `installation`, `flow`.
- `service/ServiceClient.java` (`tryOffloadBlobsToR2`): bỏ ngoại lệ `http://127.0.0.1` / `http://localhost`, chỉ nhận `https://`.
- `service/License.java` & `lab/RemoteLabProtocol.java`: đổi `byte[].equals` sang `Arrays.equals`.
- `service/PayloadDelivery.java`: bọc `try/catch` khi `Instant.parse("etaAt")`.
- `service/UrlConnectionTransportAdapter$UrlConnectionHttpResponse.java`: đóng stream và `disconnect()` trong `close()`.

### 2.4. UI/UX, Theme, Contrast & i18n

| Vấn đề | Tệp đã sửa | Kết quả / Xác minh |
| --- | --- | --- |
| `UiText.getKind()` chỉ khớp từ khoá tiếng Việt | `UiText.java` | Bổ sung từ khoá EN cho `Battery`, `Storage`, `Cancelled`, `Zip` |
| Chuỗi hardcode / fallback ngôn ngữ sai | `ui/WorkflowUiKt$$ExternalSyntheticLambda16.java`, `ui/WorkflowUiKt$$ExternalSyntheticLambda233.java`, `ui/KitKt.java` (`formatElapsedCompact`), `lab/RemoteLabUiKt.java` | Đa ngôn ngữ theo `Locale`; mặc định EN thay vì VI cho locale khác VI; `"%dh %02dp"` → `"%dh %02dm"` trên EN |
| USDT network gắn nhãn sai mạng lạ thành `BEP20` | `ui/UeWorkflowUiKt.java` | Map rõ `TRC20`/`BEP20`, mạng khác hiển thị nguyên tên thô |
| Kích thước QR inline & quiet zone 2 module | `ui/UeWorkflowUiKt$$ExternalSyntheticLambda351.java`, `smali/com/xuannguyen/cmtoppo/ui/QrCode.smali` | Tăng inline QR `112dp → 148dp`; nâng quiet zone `2 → 4` module chuẩn ISO/IEC 18004 (`+8` / `+4`, giữ nguyên `v16` min scale 4) |
| `RecoveryForm` giấu lỗi thật sau `error_generic` | `ui/KitKt.java` | Hiển thị `workflowState.error` thực tế |
| `DetailSheet` thiếu `imePadding` | `ui/WorkflowUiKt.java` | Bổ sung `OffsetKt.imePadding(...)` |
| Ép auto-scroll log & không cho thử lại mã 6 số | `ui/UeWorkflowUiKt$UeVivoRfLiveLogFeed$1$1.java`, `ui/UeWorkflowUiKt$UeSixDigitCodeField$2$1.java` | Chỉ auto-scroll khi đang gần cuối (`<= 200px`); reset `autoSubmittedCode` khi sửa/disable |
| Null-safety khi lưu QR & contrast `TextButton` trên banner đỏ | `ui/UeWorkflowUiKt$UeActivationCard$11$5$1$4$1$1$1$1.java`, `lab/RemoteLabUiKt.java` | Trả về `Unit.INSTANCE` thay vì throw; đặt rõ `Color.Transparent` + `OnBrand` |
| Tách `Brand` vs `Danger`, chuẩn WCAG & nền tảng Dark Mode | `ui/theme/ColorKt.java`, `MainActivity.java`, `resources/res/values-night/styles.xml`, `resources/res/values/colors.xml`, `resources/res/values-night/colors.xml`, `resources/res/drawable/bg_notif_badge.xml`, `resources/res/layout/notification_live_custom.xml` | `Muted/Track = 5.54:1`, `Outline/White = 3.26:1`, `BrandSoft/White = 3.19:1`, `OnBrand/Danger = 9.11:1`, Light badge `5.31:1`, Dark badge `5.67:1`, `DarkMuted/DarkCanvas = 7.78:1`, bo góc `4dp` + `maxLines="1"`/`ellipsize="end"` |
| Thống nhất thương hiệu, key thiếu, bẫy Java `Formatter` `% <conv>` & UX copy | `resources/res/values/strings.xml`, `resources/res/values-vi/strings.xml`, `ui/KitKt.java`, `lab/RemoteLabUiKt.java` | `CMT Phonene`/`CMT Phonee`/`CMT Oppo`/`CMTOppo` → `CMTOplus`; **2.457 EN / 2.457 VI** (0 thiếu, 0 trùng); escape **15×2** chuỗi `% <conv>` (còn **0** bẫy Formatter); sửa `template_percent`; đơn giản hoá thông báo `kOverHeat`/`CAP_SYS_ADMIN` |

---

## 3. Hạng mục cần làm trong dự án Kotlin/Gradle gốc (không thể làm an toàn trên bản decompile)

- Nối các token `Dark*` trong `ColorKt.java` vào `TuplesKt.CMTOppoTheme` (lớp này không được JADX xuất ra trong `sources/` hay `smali/`).
- Bỏ hẳn `runBlocking` trong `MainViewModel.runPrebootFinalizationNow` và sửa `finally` của `RomStagingPipeline.download$default` (đều là method lỗi decompile của JADX).
- Chuyển giải mã QR / ảnh hướng dẫn trong `UeWorkflowUiKt.java:22180,15489` sang `LaunchedEffect` + `Dispatchers.IO` (tránh lệch Compose slot table khi sửa thẳng file R8 decompile), đồng thời thêm `FilterQuality.None` + tăng độ sáng màn hình trong `UeQrZoomDialog`.
- Tách 2 alias `AndroidKeyStore` (signing `SHA-256`/PSS hoặc ECDSA P-256 riêng với decrypt `OAEP`) đồng bộ với backend.
- Xử lý nốt 1 xung đột tên tệp/SHA trong `rom-archives-history.json` (`CMTOppo_X9Ultra_SIM_SMS_v1.zip`), không sửa tại đây để bảo toàn metadata tham chiếu của bản build gốc.
- Đọc lưu ý từ `verifier`: toàn bộ **15+ báo cáo giả từ JADX/R8** (như `ShellBroker.attach`, `KitKt.paymentQrBytes`, `RomStagingPipeline` `monitor-exit`, `ServiceClient.retryOnTransientIo$default`) đã được xác minh `.smali` và **giữ nguyên không sửa nhầm**.

---

## 4. Kết quả kiểm chứng sau khi sửa

- **XML parse (`xml.etree.ElementTree`):** 7/7 tệp XML sửa/tạo mới đều hợp lệ.
- **Parity `strings.xml` EN/VI:** `2.457 EN` / `2.457 VI`, 0 key trùng, 0 key thiếu, 0 bẫy `% <conv>` Java Formatter.
- **Quét tên thương hiệu lỗi:** `CMT Phonene` = `0`, `CMT Phonee` = `0`, `Cmtopus` = `0` trong chuỗi UI (chỉ còn tên class nội bộ `CmtopusTimeline`).
- **Toàn vẹn tài nguyên (`catalog-release.json`):** `89/89` SHA-256 khớp tuyệt đối.
- **Cân bằng cú pháp Java (`{ } ( ) [ ]`, chuỗi, comment) & `git diff --check`:** tất cả tệp `.java` đã sửa đều cân bằng sạch sẽ.
