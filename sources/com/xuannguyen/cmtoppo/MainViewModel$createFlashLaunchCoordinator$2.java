package com.xuannguyen.cmtoppo;

import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.JobStore$$ExternalSyntheticLambda11;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.RomProfileKt;
import com.xuannguyen.cmtoppo.core.RuntimePackage;
import com.xuannguyen.cmtoppo.core.RuntimePolicy;
import com.xuannguyen.cmtoppo.core.VivoNvBackup;
import com.xuannguyen.cmtoppo.core.VivoNvBackupDump;
import com.xuannguyen.cmtoppo.core.VivoNvBackupExpectation;
import com.xuannguyen.cmtoppo.core.VivoNvBackupLookup;
import com.xuannguyen.cmtoppo.core.VivoNvBackupReceipt;
import com.xuannguyen.cmtoppo.core.VivoRestoredBackup;
import com.xuannguyen.cmtoppo.core.VivoSessionLicenseProof;
import com.xuannguyen.cmtoppo.core.VivoVaultBackupKind;
import com.xuannguyen.cmtoppo.core.VivoVerifiedBomsBundle;
import com.xuannguyen.cmtoppo.service.ServiceClient;
import com.xuannguyen.cmtoppo.service.ServiceReceipt;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$createFlashLaunchCoordinator$2 {
    public /* synthetic */ MainViewModel this$0;

    /* JADX WARN: Code duplicated, block: B:94:0x0255  */
    /* JADX WARN: Code duplicated, block: B:95:0x0258  */
    public final VivoNvBackupLookup fetchVivoNvBackup(File file, RomProfile romProfile, String str, VivoSessionLicenseProof vivoSessionLicenseProof) {
        JSONObject jSONObject;
        String str2;
        int i;
        int length;
        MapBuilder calibratManifest;
        file.getClass();
        romProfile.getClass();
        vivoSessionLicenseProof.getClass();
        ServiceClient serviceClient = this.this$0.getServiceClient();
        serviceClient.getClass();
        if (!romProfile.isVivo()) {
            Util$$ExternalSyntheticLambda2.m("VIVO_FLOW_REQUIRED");
            return null;
        }
        if (!ErrorCode$EnumUnboxingLocalUtility.m726m("^[a-f0-9]{64}$", str)) {
            Util$$ExternalSyntheticLambda2.m("VIVO_BACKUP_INVALID");
            return null;
        }
        if (!StringsKt__StringsJVMKt.startsWith(BuildConfig.SERVICE_URL, "https://", false)) {
            UiTextKt.failText(R.string.error_server_config, new Object[0]);
            throw null;
        }
        VivoNvBackup vivoNvBackup = VivoNvBackup.INSTANCE;
        VivoNvBackup.validateSessionLicenseProof(vivoSessionLicenseProof);
        Base64.Encoder encoder = Base64.getEncoder();
        byte[] bytes = vivoSessionLicenseProof.wire.getBytes(Charsets.UTF_8);
        bytes.getClass();
        Map mapMapOf = MapsKt__MapsKt.mapOf(new Pair("X-CMT-License-Wire-B64", encoder.encodeToString(bytes)), new Pair("X-CMT-License-Sig", vivoSessionLicenseProof.signatureB64));
        RuntimePackage runtimePackage = romProfile.runtime;
        RuntimePolicy runtimePolicy = runtimePackage != null ? runtimePackage.policy : null;
        String str3 = StringsKt.trimEnd(BuildConfig.SERVICE_URL, '/') + "/api/cmt/vivo/nv-backup?deviceHash=" + str;
        JobStore$$ExternalSyntheticLambda11 jobStore$$ExternalSyntheticLambda11 = new JobStore$$ExternalSyntheticLambda11((byte) 6);
        jobStore$$ExternalSyntheticLambda11.f$0 = serviceClient;
        jobStore$$ExternalSyntheticLambda11.f$1 = str3;
        jobStore$$ExternalSyntheticLambda11.f$2 = mapMapOf;
        jobStore$$ExternalSyntheticLambda11.f$3 = runtimePolicy;
        VarHandle.storeStoreFence();
        JSONObject jSONObject2 = (JSONObject) ServiceClient.retryOnTransientIo$default(serviceClient, jobStore$$ExternalSyntheticLambda11);
        jSONObject2.getClass();
        Regex regex = VivoNvBackup.HEX64;
        if (!regex.matches(str)) {
            Util$$ExternalSyntheticLambda2.m("VIVO_BACKUP_INVALID: invalid expectedDeviceHash");
            return null;
        }
        if (!jSONObject2.optBoolean("ok", false)) {
            Util$$ExternalSyntheticLambda2.m("VIVO_BACKUP_INVALID: lookup response not ok");
            return null;
        }
        if (!jSONObject2.optBoolean("found", false)) {
            return VivoNvBackupLookup.NotFound.INSTANCE;
        }
        JSONObject jSONObject3 = jSONObject2.getJSONObject("backup");
        String strOptString = jSONObject3.optString("backupId");
        String strOptString2 = jSONObject3.optString("orderId");
        String strOptString3 = jSONObject3.optString("sessionId");
        String strOptString4 = jSONObject3.optString("profile");
        String strOptString5 = jSONObject3.optString("deviceId");
        String strOptString6 = jSONObject3.optString("deviceHash");
        String strOptString7 = jSONObject3.optString("targetOem");
        boolean zOptBoolean = jSONObject3.optBoolean("origPreloadAbsent", false);
        String strOptString8 = jSONObject3.optString("reservedSha256");
        String strOptString9 = jSONObject3.optString("localPropSha256");
        String strOptString10 = jSONObject3.optString("createdAt");
        Regex regex2 = VivoNvBackup.BACKUP_ID_RE;
        strOptString.getClass();
        if (!regex2.matches(strOptString)) {
            Util$$ExternalSyntheticLambda2.m("VIVO_BACKUP_INVALID: invalid backupId");
            return null;
        }
        Regex regex3 = VivoNvBackup.UUID_RE;
        strOptString2.getClass();
        if (regex3.matches(strOptString2)) {
            strOptString3.getClass();
            if (regex3.matches(strOptString3)) {
                if (!Intrinsics.areEqual(strOptString6, str)) {
                    Util$$ExternalSyntheticLambda2.m("VIVO_BACKUP_ORDER_MISMATCH: deviceHash mismatch");
                    return null;
                }
                strOptString8.getClass();
                if (regex.matches(strOptString8)) {
                    strOptString9.getClass();
                    if (regex.matches(strOptString9)) {
                        Base64.Decoder decoder = Base64.getDecoder();
                        String lookupResponse$optNullableStr = VivoNvBackup.parseLookupResponse$optNullableStr("preloadCommonPropB64", jSONObject3);
                        String lookupResponse$optNullableStr2 = VivoNvBackup.parseLookupResponse$optNullableStr("preloadCommonSha256", jSONObject3);
                        if (lookupResponse$optNullableStr != null || lookupResponse$optNullableStr2 != null) {
                            if (lookupResponse$optNullableStr == null || lookupResponse$optNullableStr2 == null || !regex.matches(lookupResponse$optNullableStr2)) {
                                Util$$ExternalSyntheticLambda2.m("VIVO_PRELOAD_COMMON_INVALID: incomplete preloadCommon fields");
                                return null;
                            }
                            byte[] bArrDecode = decoder.decode(lookupResponse$optNullableStr);
                            int length2 = bArrDecode.length;
                            if (1 > length2 || length2 >= 65537 || !RomProfileKt.sha256(bArrDecode).equals(lookupResponse$optNullableStr2)) {
                                Util$$ExternalSyntheticLambda2.m("VIVO_PRELOAD_COMMON_HASH_MISMATCH");
                                return null;
                            }
                        }
                        String lookupResponse$optNullableStr3 = VivoNvBackup.parseLookupResponse$optNullableStr("cnPreloadMetaB64", jSONObject3);
                        String lookupResponse$optNullableStr4 = VivoNvBackup.parseLookupResponse$optNullableStr("cnPreloadMetaSha256", jSONObject3);
                        if (lookupResponse$optNullableStr3 != null || lookupResponse$optNullableStr4 != null) {
                            if (lookupResponse$optNullableStr3 == null || lookupResponse$optNullableStr4 == null || !regex.matches(lookupResponse$optNullableStr4)) {
                                Util$$ExternalSyntheticLambda2.m("VIVO_CN_PRELOAD_META_INVALID: incomplete cnPreloadMeta fields");
                                return null;
                            }
                            byte[] bArrDecode2 = decoder.decode(lookupResponse$optNullableStr3);
                            int length3 = bArrDecode2.length;
                            if (1 > length3 || length3 >= 1048577) {
                                Util$$ExternalSyntheticLambda2.m("VIVO_CN_PRELOAD_META_INVALID: size out of bounds");
                                return null;
                            }
                            VivoNvBackup.validateCompressedArchive(bArrDecode2, "VIVO_CN_PRELOAD_META_INVALID", 8388608);
                            if (!RomProfileKt.sha256(bArrDecode2).equals(lookupResponse$optNullableStr4)) {
                                Util$$ExternalSyntheticLambda2.m("VIVO_CN_PRELOAD_META_HASH_MISMATCH");
                                return null;
                            }
                        }
                        String lookupResponse$optNullableStr5 = VivoNvBackup.parseLookupResponse$optNullableStr("calibrat19ArchiveB64", jSONObject3);
                        String lookupResponse$optNullableStr6 = VivoNvBackup.parseLookupResponse$optNullableStr("calibrat19Sha256", jSONObject3);
                        JSONObject jSONObject4 = (!jSONObject3.has("calibrat19Manifest") || jSONObject3.isNull("calibrat19Manifest")) ? null : jSONObject3.getJSONObject("calibrat19Manifest");
                        if (lookupResponse$optNullableStr5 != null || lookupResponse$optNullableStr6 != null || jSONObject4 != null) {
                            if (lookupResponse$optNullableStr5 == null || lookupResponse$optNullableStr6 == null || !regex.matches(lookupResponse$optNullableStr6) || jSONObject4 == null) {
                                Util$$ExternalSyntheticLambda2.m("VIVO_CALIBRAT19_INVALID: incomplete calibrat19 fields");
                                return null;
                            }
                            String strOptString11 = jSONObject3.optString("calibratMode");
                            Set set = VivoNvBackup.DYNAMIC_39_MODES;
                            if (set.contains(strOptString11)) {
                                jSONObject = jSONObject4;
                            } else {
                                jSONObject = jSONObject4;
                                if (ArraysKt.toSet(new String[]{"vivo_x200", "vivo_x200_pro"}).contains(strOptString5)) {
                                    strOptString11 = "mt6991_39";
                                } else {
                                    if (Intrinsics.areEqual(strOptString5, "vivo_x_fold6")) {
                                        strOptString11 = "mt6993_39";
                                    } else {
                                        str2 = lookupResponse$optNullableStr4;
                                        strOptString11 = ArraysKt.toSet(new String[]{"vivo_x500_pro_max", "vivo_x500_pro", "vivo_x500"}).contains(strOptString5) ? "mt6995_39" : "calibrat19";
                                    }
                                    if (set.contains(strOptString11)) {
                                        i = 2097152;
                                    } else {
                                        i = 1048576;
                                    }
                                    byte[] bArrDecode3 = decoder.decode(lookupResponse$optNullableStr5);
                                    length = bArrDecode3.length;
                                    if (1 <= length || length > i) {
                                        Util$$ExternalSyntheticLambda2.m("VIVO_CALIBRAT19_INVALID: archive size out of bounds");
                                        return null;
                                    }
                                    VivoNvBackup.validateCompressedArchive(bArrDecode3, "VIVO_CALIBRAT19_INVALID", 8388608);
                                    if (!RomProfileKt.sha256(bArrDecode3).equals(lookupResponse$optNullableStr6)) {
                                        Util$$ExternalSyntheticLambda2.m("VIVO_CALIBRAT19_HASH_MISMATCH");
                                        return null;
                                    }
                                    String string = jSONObject.toString();
                                    string.getClass();
                                    strOptString11.getClass();
                                    calibratManifest = VivoNvBackup.parseCalibratManifest(string, strOptString11);
                                }
                            }
                            str2 = lookupResponse$optNullableStr4;
                            if (set.contains(strOptString11)) {
                                i = 2097152;
                            } else {
                                i = 1048576;
                            }
                            byte[] bArrDecode4 = decoder.decode(lookupResponse$optNullableStr5);
                            length = bArrDecode4.length;
                            if (1 <= length) {
                            }
                            Util$$ExternalSyntheticLambda2.m("VIVO_CALIBRAT19_INVALID: archive size out of bounds");
                            return null;
                        }
                        calibratManifest = null;
                        str2 = lookupResponse$optNullableStr4;
                        strOptString4.getClass();
                        strOptString5.getClass();
                        strOptString7.getClass();
                        strOptString10.getClass();
                        strOptString6.getClass();
                        VivoRestoredBackup vivoRestoredBackup = new VivoRestoredBackup();
                        vivoRestoredBackup.backupId = strOptString;
                        vivoRestoredBackup.orderId = strOptString2;
                        vivoRestoredBackup.sessionId = strOptString3;
                        vivoRestoredBackup.profile = strOptString4;
                        vivoRestoredBackup.deviceId = strOptString5;
                        vivoRestoredBackup.deviceHash = strOptString6;
                        vivoRestoredBackup.targetOem = strOptString7;
                        vivoRestoredBackup.origPreloadAbsent = zOptBoolean;
                        vivoRestoredBackup.reservedSha256 = strOptString8;
                        vivoRestoredBackup.localPropSha256 = strOptString9;
                        vivoRestoredBackup.preloadCommonPropB64 = lookupResponse$optNullableStr;
                        vivoRestoredBackup.preloadCommonSha256 = lookupResponse$optNullableStr2;
                        vivoRestoredBackup.cnPreloadMetaB64 = lookupResponse$optNullableStr3;
                        vivoRestoredBackup.cnPreloadMetaSha256 = str2;
                        vivoRestoredBackup.calibrat19ArchiveB64 = lookupResponse$optNullableStr5;
                        vivoRestoredBackup.calibrat19Sha256 = lookupResponse$optNullableStr6;
                        vivoRestoredBackup.calibrat19Manifest = calibratManifest;
                        vivoRestoredBackup.createdAt = strOptString10;
                        VarHandle.storeStoreFence();
                        VivoNvBackupLookup.Found found = new VivoNvBackupLookup.Found();
                        found.backup = vivoRestoredBackup;
                        VarHandle.storeStoreFence();
                        return found;
                    }
                }
                Util$$ExternalSyntheticLambda2.m("VIVO_BACKUP_INVALID: invalid backup hashes");
                return null;
            }
        }
        Util$$ExternalSyntheticLambda2.m("VIVO_BACKUP_INVALID: invalid order/session id");
        return null;
    }

    public final VivoVerifiedBomsBundle fetchVivoRfVerifiedProfiles() {
        return this.this$0.getServiceClient().fetchVivoVerifiedBoms();
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:78:0x015e  */
    public final VivoNvBackupReceipt uploadVivoNvBackup(VivoVaultBackupKind vivoVaultBackupKind, File file, RomProfile romProfile, String str, String str2, VivoNvBackupDump vivoNvBackupDump, VivoSessionLicenseProof vivoSessionLicenseProof) throws Exception {
        String str3;
        boolean z;
        MainViewModel mainViewModel = this.this$0;
        vivoVaultBackupKind.getClass();
        file.getClass();
        romProfile.getClass();
        str2.getClass();
        vivoNvBackupDump.getClass();
        vivoSessionLicenseProof.getClass();
        int iOrdinal = vivoVaultBackupKind.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                ServiceClient serviceClient = mainViewModel.getServiceClient();
                serviceClient.getClass();
                if (romProfile.getVivoSm31Stage2()) {
                    return serviceClient.uploadVivoV3Backup(file, romProfile, str, str2, vivoNvBackupDump, vivoSessionLicenseProof, "global_sm31_stage2");
                }
                Util$$ExternalSyntheticLambda2.m("VIVO_SM31_STAGE2_REQUIRED");
                return null;
            }
            if (iOrdinal == 2) {
                ServiceClient serviceClient2 = mainViewModel.getServiceClient();
                serviceClient2.getClass();
                if (romProfile.getVivoPreloadStage2()) {
                    return serviceClient2.uploadVivoV3Backup(file, romProfile, str, str2, vivoNvBackupDump, vivoSessionLicenseProof, "global_preload_stage2");
                }
                Util$$ExternalSyntheticLambda2.m("VIVO_PRELOAD_STAGE2_REQUIRED");
                return null;
            }
            if (iOrdinal == 3) {
                ServiceClient serviceClient3 = mainViewModel.getServiceClient();
                serviceClient3.getClass();
                if (romProfile.getVivoCnCamera()) {
                    return serviceClient3.uploadVivoV3Backup(file, romProfile, str, str2, vivoNvBackupDump, vivoSessionLicenseProof, "global_cn_camera");
                }
                Util$$ExternalSyntheticLambda2.m("VIVO_CN_CAMERA_REQUIRED");
                return null;
            }
            if (iOrdinal != 4) {
                ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                return null;
            }
            ServiceClient serviceClient4 = mainViewModel.getServiceClient();
            serviceClient4.getClass();
            if (romProfile.getVivoRfUpgrade()) {
                return serviceClient4.uploadVivoV3Backup(file, romProfile, str, str2, vivoNvBackupDump, vivoSessionLicenseProof, "global_rf_upgrade");
            }
            Util$$ExternalSyntheticLambda2.m("VIVO_RF_UPGRADE_REQUIRED");
            return null;
        }
        ServiceClient serviceClient5 = mainViewModel.getServiceClient();
        serviceClient5.getClass();
        RuntimePackage runtimePackage = romProfile.runtime;
        if (!romProfile.isVivo()) {
            Util$$ExternalSyntheticLambda2.m("VIVO_FLOW_REQUIRED");
            return null;
        }
        ServiceReceipt serviceReceipt = ServiceClient.Companion.read(file);
        if (serviceReceipt != null) {
            str3 = serviceReceipt.orderId;
            if (StringsKt.isBlank(str3)) {
                str3 = null;
            }
        } else {
            str3 = null;
        }
        if (str3 == null) {
            Util$$ExternalSyntheticLambda2.m$1("VIVO_NV_BACKUP_REQUIRED: missing active order");
            return null;
        }
        String name = file.getName();
        name.getClass();
        LinkedHashMap linkedHashMapTryOffloadBlobsToR2 = serviceClient5.tryOffloadBlobsToR2(str3, name, str, romProfile.hash, vivoNvBackupDump, vivoSessionLicenseProof, runtimePackage != null ? runtimePackage.policy : null);
        VivoNvBackup vivoNvBackup = VivoNvBackup.INSTANCE;
        String vivoDirection = romProfile.getVivoDirection();
        String str4 = vivoNvBackupDump.calibratMode;
        str4.getClass();
        if (vivoDirection.equals("cn_to_global") && (str4.equals("calibrat19") || VivoNvBackup.DYNAMIC_39_MODES.contains(str4))) {
            boolean z2 = (vivoNvBackupDump.nvramGzFile == null && vivoNvBackupDump.nvramGzSha256 == null) ? false : true;
            boolean z3 = linkedHashMapTryOffloadBlobsToR2 != null && linkedHashMapTryOffloadBlobsToR2.containsKey("nvramGz");
            if (!z2 || z3) {
                z = false;
            } else {
                String str5 = vivoNvBackupDump.nvAllFileArchiveB64;
                if (str5 == null || str5.length() == 0) {
                    Util$$ExternalSyntheticLambda2.m$1("VIVO_FACTORY_NV_BACKUP_REQUIRED: R2 nvram.img.gz upload unavailable and inline AllFile/AllMap fallback is missing");
                    return null;
                }
                z = true;
            }
        } else {
            z = false;
        }
        String name2 = file.getName();
        name2.getClass();
        JSONObject jSONObjectPost$app = serviceClient5.post$app("vivo/nv-backup", VivoNvBackup.buildRequestBody$default(str3, name2, str, romProfile.hash, str2, vivoNvBackupDump, vivoSessionLicenseProof, romProfile.getVivoDirection(), romProfile.deviceId, linkedHashMapTryOffloadBlobsToR2, z, 128), runtimePackage != null ? runtimePackage.policy : null);
        byte[] bArrDecode = Base64.getDecoder().decode(BuildConfig.LICENSE_PUBLIC_KEY);
        bArrDecode.getClass();
        String name3 = file.getName();
        name3.getClass();
        String str6 = romProfile.hash;
        String str7 = vivoNvBackupDump.reservedSha256;
        long j = vivoNvBackupDump.reservedBytes;
        String str8 = vivoNvBackupDump.localPropSha256;
        long j2 = vivoNvBackupDump.localPropBytes;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        boolean z4 = vivoNvBackupDump.origPreloadAbsent;
        VivoNvBackupReceipt vivoNvBackupReceiptVerifyAndParseReceipt = VivoNvBackup.verifyAndParseReceipt(jSONObjectPost$app, bArrDecode, new VivoNvBackupExpectation(str3, name3, str, str6, str2, str7, j, str8, j2, jCurrentTimeMillis, z4, vivoNvBackupDump.preloadCommonSha256, vivoNvBackupDump.cnPreloadMetaSha256, vivoNvBackupDump.calibrat19Sha256, (!z4 && vivoNvBackupDump.preloadCommonPropB64 == null && vivoNvBackupDump.cnPreloadMetaB64 == null && vivoNvBackupDump.calibrat19ArchiveB64 == null && !ArraysKt.toSet(new String[]{"vivo_x300_pro", "vivo_x300", "vivo_x200", "vivo_x200_pro", "vivo_x_fold6", "vivo_x500_pro_max", "vivo_x500_pro", "vivo_x500"}).contains(romProfile.deviceId)) ? false : true, null, null, null, 2064384));
        VivoNvBackup.stageReceiptAndPurgeRawDumps(file, vivoNvBackupReceiptVerifyAndParseReceipt, false);
        return vivoNvBackupReceiptVerifyAndParseReceipt;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0034  */
    public final void uploadVivoSm31Minted(File file, RomProfile romProfile, String str, String str2, VivoNvBackupReceipt vivoNvBackupReceipt, String str3, String str4, VivoSessionLicenseProof vivoSessionLicenseProof) throws JSONException {
        String str5;
        file.getClass();
        romProfile.getClass();
        str2.getClass();
        vivoNvBackupReceipt.getClass();
        str3.getClass();
        str4.getClass();
        vivoSessionLicenseProof.getClass();
        ServiceClient serviceClient = this.this$0.getServiceClient();
        serviceClient.getClass();
        if (!romProfile.getVivoSm31Stage2()) {
            Util$$ExternalSyntheticLambda2.m("VIVO_SM31_STAGE2_REQUIRED");
            return;
        }
        ServiceReceipt serviceReceipt = ServiceClient.Companion.read(file);
        if (serviceReceipt != null) {
            str5 = serviceReceipt.orderId;
            if (StringsKt.isBlank(str5)) {
                str5 = null;
            }
        } else {
            str5 = null;
        }
        if (str5 == null) {
            Util$$ExternalSyntheticLambda2.m$1("VIVO_NV_BACKUP_REQUIRED: missing active order");
            return;
        }
        VivoNvBackup vivoNvBackup = VivoNvBackup.INSTANCE;
        String name = file.getName();
        name.getClass();
        String str6 = romProfile.hash;
        String strM = ErrorCode$EnumUnboxingLocalUtility.m(str6, str2);
        Regex regex = VivoNvBackup.UUID_RE;
        if (!regex.matches(str5)) {
            Util$$ExternalSyntheticLambda2.m("VIVO_BACKUP_INVALID: invalid orderId");
            return;
        }
        if (!regex.matches(name)) {
            Util$$ExternalSyntheticLambda2.m("VIVO_BACKUP_INVALID: invalid sessionId");
            return;
        }
        Regex regex2 = VivoNvBackup.HEX64;
        if (!regex2.matches(str)) {
            Util$$ExternalSyntheticLambda2.m("VIVO_BACKUP_INVALID: invalid deviceHash");
            return;
        }
        if (!regex2.matches(str6)) {
            Util$$ExternalSyntheticLambda2.m("VIVO_BACKUP_INVALID: invalid profileHash");
            return;
        }
        if (!VivoNvBackup.STAGE2_RESCUE_OEM_RE.matches(strM)) {
            Util$$ExternalSyntheticLambda2.m$1((Object) "VIVO_TARGET_OEM_INVALID: ".concat(strM));
            return;
        }
        if (!regex2.matches(str4)) {
            Util$$ExternalSyntheticLambda2.m("VIVO_SM31_INVALID: invalid sm31 sha256");
            return;
        }
        byte[] bArrDecode = Base64.getDecoder().decode(str3);
        bArrDecode.getClass();
        VivoNvBackup.validateSm31Bin(bArrDecode);
        if (!RomProfileKt.sha256(bArrDecode).equals(str4)) {
            Util$$ExternalSyntheticLambda2.m("VIVO_SM31_HASH_MISMATCH");
            return;
        }
        VivoNvBackup.validateSessionLicenseProof(vivoSessionLicenseProof);
        JSONObject jSONObject = new JSONObject();
        Locale locale = Locale.ROOT;
        String lowerCase = str5.toLowerCase(locale);
        lowerCase.getClass();
        JSONObject jSONObjectPut = jSONObject.put("orderId", lowerCase);
        String lowerCase2 = name.toLowerCase(locale);
        lowerCase2.getClass();
        JSONObject jSONObjectPut2 = jSONObjectPut.put("sessionId", lowerCase2).put("deviceHash", str).put("profileHash", str6).put("targetOem", strM).put("direction", "global_sm31_stage2").put("receiptVersion", 3).put("licenseWire", vivoSessionLicenseProof.wire).put("licenseSigB64", vivoSessionLicenseProof.signatureB64).put("sm31MintedB64", str3).put("sm31MintedSha256", str4);
        jSONObjectPut2.put("backupId", vivoNvBackupReceipt.backupId);
        jSONObjectPut2.put("reservedSha256", vivoNvBackupReceipt.reservedSha256);
        jSONObjectPut2.put("reservedBytes", vivoNvBackupReceipt.reservedBytes);
        jSONObjectPut2.put("localPropSha256", vivoNvBackupReceipt.localPropSha256);
        jSONObjectPut2.put("localPropBytes", vivoNvBackupReceipt.localPropBytes);
        RuntimePackage runtimePackage = romProfile.runtime;
        if (serviceClient.post$app("vivo/nv-backup", jSONObjectPut2, runtimePackage != null ? runtimePackage.policy : null).optBoolean("ok", false)) {
            return;
        }
        Util$$ExternalSyntheticLambda2.m("VIVO_SM31_VAULT_UPLOAD_FAILED");
    }
}
