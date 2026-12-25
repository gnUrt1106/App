package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.io.File;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class InstallCompletion {
    public static final Regex HEX64 = new Regex("^[a-f0-9]{64}$");
    public static final List evidenceFiles = UnsignedKt.listOf((Object[]) new String[]{"effective-contract.json", "effective-contract.sha", "profile.sha", "session.sha", "session.plan", "users.profile.json", "data.policy", "install.commit.json", "executor.request", "source.slot", "verified.ok", "engine-postinstall.json", "art-target-boot.json", "finalized.ok", "activated.ok", "done", "operation.verify", "operation.art", "operation.finalize", "operation.activate", "operation.install", "preloader.requested", "preloader.target.after.sha", "preloader.kept", "vivo.ue.ksuccess", "vivo.region_switch.started", "vivo.postfix.ok", "vivo.postfix.failed", "vivo.trust.failed", "vivo.sm31.started", "vivo.sm31.ok", "vivo.sm31.failed", "vivo.sm31.finalized.json", "vivo.rf_upgrade.started", "vivo.rf_upgrade.ok", "vivo.rf_upgrade.failed", "vivo.rf_upgrade.finalized.json", "vivo.preload_stage2.started", "vivo.preload_stage2.ok", "vivo.preload_stage2.failed", "vivo.preload_stage2.finalized.json", "vivo.cn_camera.started", "vivo.cn_camera.ok", "vivo.cn_camera.failed", "vivo.cn_camera.finalized.json", "vivo.zalo_audio.started", "vivo.zalo_audio.ok", "vivo.zalo_audio.failed", "vivo.zalo_audio.finalized.json", "vivo.device_notice.started", "vivo.device_notice.ok", "vivo.device_notice.failed", "vivo.device_notice.finalized.json", "vivo_nv_backup.wire", "vivo_nv_backup.sig", "vivo_target_oem.txt", "vivo_cn_camera_request.json", "vivo_zalo_audio_request.json", "vivo_rf_mode.json", "license.wire"});
    public static final Object cacheLock = new Object();
    public static final InstallCompletion$verdictCache$1 verdictCache = new InstallCompletion$verdictCache$1(16, 0.75f, true);

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class CacheKey {
        public String jobPath;
        public String kind;
        public String profileHash;
        public ArrayList stamps;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CacheKey)) {
                return false;
            }
            CacheKey cacheKey = (CacheKey) obj;
            return this.kind.equals(cacheKey.kind) && this.jobPath.equals(cacheKey.jobPath) && Intrinsics.areEqual(this.profileHash, cacheKey.profileHash) && this.stamps.equals(cacheKey.stamps);
        }

        public final int hashCode() {
            return this.stamps.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.kind.hashCode() * 31, 31, this.jobPath), 31, this.profileHash);
        }

        public final String toString() {
            String str = this.kind;
            String str2 = this.jobPath;
            String str3 = this.profileHash;
            ArrayList arrayList = this.stamps;
            StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("CacheKey(kind=", str, ", jobPath=", str2, ", profileHash=");
            sbM3m.append(str3);
            sbM3m.append(", stamps=");
            sbM3m.append(arrayList);
            sbM3m.append(")");
            return sbM3m.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class FileStamp {
        public final boolean exists;
        public final long length;
        public final long mtime;
        public final boolean regular;

        public FileStamp(boolean z, boolean z2, long j, long j2) {
            this.exists = z;
            this.regular = z2;
            this.length = j;
            this.mtime = j2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FileStamp)) {
                return false;
            }
            FileStamp fileStamp = (FileStamp) obj;
            return this.exists == fileStamp.exists && this.regular == fileStamp.regular && this.length == fileStamp.length && this.mtime == fileStamp.mtime;
        }

        public final int hashCode() {
            return Long.hashCode(this.mtime) + ObjectListKt$$ExternalSyntheticOutline0.m(this.length, ObjectListKt$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.exists) * 31, 31, this.regular), 31);
        }

        public final String toString() {
            return "FileStamp(exists=" + this.exists + ", regular=" + this.regular + ", length=" + this.length + ", mtime=" + this.mtime + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class VivoRfUpgradeEvidence {
        public final boolean aa01DualVerified;
        public final boolean bandsRestored;
        public final String bomVariant;
        public final int gpsAidingPurgedCount;
        public final boolean lteTasLocked;
        public final String mode;
        public final boolean n41FallbackApplied;
        public final boolean nrTasDynamic;
        public final String pcbSet;
        public final int schema;
        public final boolean tasUnlocked;
        public final String verdict;

        public VivoRfUpgradeEvidence(int i, String str, String str2, String str3, boolean z, boolean z2, boolean z3, String str4, boolean z4, boolean z5, int i2, boolean z6) {
            this.schema = i;
            this.verdict = str;
            this.bomVariant = str2;
            this.pcbSet = str3;
            this.aa01DualVerified = z;
            this.lteTasLocked = z2;
            this.nrTasDynamic = z3;
            this.mode = str4;
            this.bandsRestored = z4;
            this.tasUnlocked = z5;
            this.gpsAidingPurgedCount = i2;
            this.n41FallbackApplied = z6;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VivoRfUpgradeEvidence)) {
                return false;
            }
            VivoRfUpgradeEvidence vivoRfUpgradeEvidence = (VivoRfUpgradeEvidence) obj;
            return this.schema == vivoRfUpgradeEvidence.schema && this.verdict.equals(vivoRfUpgradeEvidence.verdict) && this.bomVariant.equals(vivoRfUpgradeEvidence.bomVariant) && this.pcbSet.equals(vivoRfUpgradeEvidence.pcbSet) && this.aa01DualVerified == vivoRfUpgradeEvidence.aa01DualVerified && this.lteTasLocked == vivoRfUpgradeEvidence.lteTasLocked && this.nrTasDynamic == vivoRfUpgradeEvidence.nrTasDynamic && this.mode.equals(vivoRfUpgradeEvidence.mode) && this.bandsRestored == vivoRfUpgradeEvidence.bandsRestored && this.tasUnlocked == vivoRfUpgradeEvidence.tasUnlocked && this.gpsAidingPurgedCount == vivoRfUpgradeEvidence.gpsAidingPurgedCount && this.n41FallbackApplied == vivoRfUpgradeEvidence.n41FallbackApplied;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.n41FallbackApplied) + ObjectListKt$$ExternalSyntheticOutline0.m(this.gpsAidingPurgedCount, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(Integer.hashCode(this.schema) * 31, 31, true), 31, this.verdict), 31, this.bomVariant), 31, this.pcbSet), 31, this.aa01DualVerified), 31, true), 31, this.lteTasLocked), 31, this.nrTasDynamic), 31, this.mode), 31, this.bandsRestored), 31, this.tasUnlocked), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("VivoRfUpgradeEvidence(schema=");
            sb.append(this.schema);
            sb.append(", verified=true, verdict=");
            sb.append(this.verdict);
            sb.append(", bomVariant=");
            ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.bomVariant, ", pcbSet=", this.pcbSet, ", aa01DualVerified=");
            ErrorCode$EnumUnboxingLocalUtility.m(sb, this.aa01DualVerified, ", aa01MirrorEqual=true, lteTasLocked=", this.lteTasLocked, ", nrTasDynamic=");
            ErrorCode$EnumUnboxingLocalUtility.m(sb, this.nrTasDynamic, ", mode=", this.mode, ", bandsRestored=");
            ErrorCode$EnumUnboxingLocalUtility.m(sb, this.bandsRestored, ", tasUnlocked=", this.tasUnlocked, ", gpsAidingPurgedCount=");
            sb.append(this.gpsAidingPurgedCount);
            sb.append(", n41FallbackApplied=");
            sb.append(this.n41FallbackApplied);
            sb.append(")");
            return sb.toString();
        }
    }

    public static boolean accepted(RomProfile romProfile, File file) {
        Object objCreateFailure;
        Object objCreateFailure2;
        Object obj;
        file.getClass();
        romProfile.getClass();
        if (!romProfile.getVivoRegionSwitch()) {
            if (romProfile.getVivoSm31Stage2()) {
                return vivoSm31Stage2Accepted(romProfile, file);
            }
            if (romProfile.getVivoRfUpgrade()) {
                return vivoRfUpgradeAccepted(romProfile, file);
            }
            if (romProfile.getVivoPreloadStage2()) {
                return vivoPreloadStage2Accepted(romProfile, file);
            }
            if (romProfile.getVivoCnCamera()) {
                return vivoCnCameraAccepted(romProfile, file);
            }
            if (romProfile.getVivoZaloAudio()) {
                return vivoZaloAudioAccepted(romProfile, file);
            }
            if (romProfile.getVivoDeviceNotice()) {
                return vivoDeviceNoticeAccepted(romProfile, file);
            }
            if (!romProfile.getInstallCommittedCompletion()) {
                return KeepLabAcceptance.accepted(romProfile, file);
            }
            CacheKey cacheKey = cacheKey(file, "accepted", romProfile.hash);
            synchronized (cacheLock) {
                Boolean bool = (Boolean) verdictCache.get(cacheKey);
                if (bool != null) {
                    return bool.booleanValue();
                }
                try {
                    objCreateFailure = Boolean.valueOf(Intrinsics.areEqual(receipt(file).getString("profileSha256"), romProfile.hash));
                } catch (Throwable th) {
                    objCreateFailure = ResultKt.createFailure(th);
                }
                Object obj2 = Boolean.FALSE;
                if (objCreateFailure instanceof Result.Failure) {
                    objCreateFailure = obj2;
                }
                Boolean bool2 = (Boolean) objCreateFailure;
                boolean zBooleanValue = bool2.booleanValue();
                synchronized (cacheLock) {
                    verdictCache.put(cacheKey, bool2);
                }
                return zBooleanValue;
            }
        }
        if (!romProfile.getVivoRegionSwitch()) {
            return false;
        }
        CacheKey cacheKey2 = cacheKey(file, "vivo_region_switch_accepted", romProfile.hash);
        synchronized (cacheLock) {
            Boolean bool3 = (Boolean) verdictCache.get(cacheKey2);
            if (bool3 != null) {
                return bool3.booleanValue();
            }
            try {
                ArrayList arrayListVerifyVivoStandaloneSessionAndReceipt = verifyVivoStandaloneSessionAndReceipt(file, romProfile, "vivo.postfix.failed", "vivo_postfix_incomplete", false, false, 2047L);
                SimUpgrade simUpgrade = JobStore.Companion;
                Map map = ReversibleFlowSession.BUILTIN_BOM_CAL_PLANS;
                String targetOem = SimUpgrade.readTargetOem(file);
                if (targetOem != null && !StringsKt.isBlank(targetOem)) {
                    Map map2 = VivoMarketSelection.LABELS;
                    if (EnginePackageKt.isValidVivoTargetOem(targetOem, romProfile.getVivoDirection(), romProfile.deviceId)) {
                        int size = arrayListVerifyVivoStandaloneSessionAndReceipt.size();
                        int i = 0;
                        do {
                            if (i >= size) {
                                obj = null;
                                break;
                            }
                            obj = arrayListVerifyVivoStandaloneSessionAndReceipt.get(i);
                            i++;
                        } while (!StringsKt__StringsJVMKt.startsWith((String) obj, "target_oem=", false));
                        String str = (String) obj;
                        if (!Intrinsics.areEqual(str != null ? StringsKt.removePrefix("target_oem=", str) : null, targetOem)) {
                            throw new IllegalStateException("vivo_nv_backup_receipt");
                        }
                        JSONObject jSONObject = new JSONObject(read(file, "vivo.postfix.ok", 4096L));
                        String strOptString = jSONObject.optString("targetOem");
                        String strOptString2 = jSONObject.optString("localPropSha256");
                        String strOptString3 = jSONObject.optString("reserved256Sha256");
                        long jOptLong = jSONObject.optLong("localPropBytes", -1L);
                        if (jSONObject.optInt("schema", 0) == 1 && jSONObject.optBoolean("verified", false) && Intrinsics.areEqual(strOptString, targetOem)) {
                            Map map3 = VivoMarketSelection.LABELS;
                            if (VivoMarketSelection.isValidTargetOem(strOptString, romProfile.getVivoDirection(), romProfile.deviceId)) {
                                Regex regex = HEX64;
                                strOptString2.getClass();
                                if (regex.matches(strOptString2)) {
                                    strOptString3.getClass();
                                    if (regex.matches(strOptString3) && jOptLong > 0) {
                                        if (!StringsKt__StringsJVMKt.startsWith(StringsKt.trim(read(file, "done", 1024L)).toString(), "INSTALL_COMMITTED; vivo_postfix_ok; target_oem=" + strOptString, false)) {
                                            throw new IllegalStateException("vivo_postfix_incomplete");
                                        }
                                        objCreateFailure2 = Boolean.TRUE;
                                        Object obj3 = Boolean.FALSE;
                                        if (objCreateFailure2 instanceof Result.Failure) {
                                            objCreateFailure2 = obj3;
                                        }
                                        Boolean bool4 = (Boolean) objCreateFailure2;
                                        boolean zBooleanValue2 = bool4.booleanValue();
                                        synchronized (cacheLock) {
                                            verdictCache.put(cacheKey2, bool4);
                                        }
                                        return zBooleanValue2;
                                    }
                                }
                            }
                        }
                        throw new IllegalStateException("vivo_postfix_incomplete");
                    }
                }
                throw new IllegalStateException("vivo_target_oem_whitelist");
            } catch (Throwable th2) {
                objCreateFailure2 = ResultKt.createFailure(th2);
            }
        }
    }

    public static boolean acceptedRecord(File file) {
        Object objCreateFailure;
        boolean zAcceptedRecord;
        file.getClass();
        CacheKey cacheKey = cacheKey(file, "record", "");
        synchronized (cacheLock) {
            Boolean bool = (Boolean) verdictCache.get(cacheKey);
            if (bool != null) {
                return bool.booleanValue();
            }
            try {
                if (policy(file).equals("install_committed")) {
                    receipt(file);
                    zAcceptedRecord = true;
                } else {
                    zAcceptedRecord = KeepLabAcceptance.acceptedRecord(file);
                }
                objCreateFailure = Boolean.valueOf(zAcceptedRecord);
            } catch (Throwable th) {
                objCreateFailure = ResultKt.createFailure(th);
            }
            Object obj = Boolean.FALSE;
            if (objCreateFailure instanceof Result.Failure) {
                objCreateFailure = obj;
            }
            Boolean bool2 = (Boolean) objCreateFailure;
            boolean zBooleanValue = bool2.booleanValue();
            synchronized (cacheLock) {
                verdictCache.put(cacheKey, bool2);
            }
            return zBooleanValue;
        }
    }

    public static CacheKey cacheKey(File file, String str, String str2) {
        FileStamp fileStamp;
        String absolutePath = file.getAbsolutePath();
        absolutePath.getClass();
        List list = evidenceFiles;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            File file2 = new File(file, (String) it.next());
            Path path = file2.toPath();
            LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
            if (Files.notExists(path, linkOption)) {
                fileStamp = new FileStamp(false, false, 0L, 0L);
            } else {
                boolean zIsRegularFile = Files.isRegularFile(path, linkOption);
                fileStamp = new FileStamp(true, zIsRegularFile, zIsRegularFile ? file2.length() : -1L, zIsRegularFile ? file2.lastModified() : -1L);
            }
            arrayList.add(fileStamp);
        }
        str2.getClass();
        CacheKey cacheKey = new CacheKey();
        cacheKey.kind = str;
        cacheKey.jobPath = absolutePath;
        cacheKey.profileHash = str2;
        cacheKey.stamps = arrayList;
        VarHandle.storeStoreFence();
        return cacheKey;
    }

    public static VivoRfUpgradeEvidence parseVivoRfUpgradeOk$app(RomProfile romProfile, File file) {
        file.getClass();
        romProfile.getClass();
        JSONObject jSONObject = new JSONObject(read(file, "vivo.rf_upgrade.ok", 8192L));
        int iOptInt = jSONObject.optInt("schema", 0);
        boolean zOptBoolean = jSONObject.optBoolean("verified", false);
        String strOptString = jSONObject.optString("verdict");
        String str = StringsKt.isBlank(strOptString) ? "applied" : strOptString;
        Set set = ArraysKt.toSet(new String[]{"applied", "restored", "mipc_fast_applied", "mipc_autotuned", "recipe_applied", "recipe_rolled_back", "diagnosed", "probe_completed", "reverted", "native_global_skipped", "hygiene_only", "gated_skipped"});
        if (!ArraysKt.toSet(new Integer[]{1, 2}).contains(Integer.valueOf(iOptInt)) || !zOptBoolean || !set.contains(str)) {
            Util$$ExternalSyntheticLambda2.m$1("vivo_rf_upgrade_incomplete");
            return null;
        }
        String strOptString2 = jSONObject.optString("mode");
        if (StringsKt.isBlank(strOptString2)) {
            if (str.equals("reverted")) {
                strOptString2 = "revert";
            } else {
                strOptString2 = str.equals("restored") ? "restore" : "apply";
            }
        }
        String strOptString3 = jSONObject.optString("bomVariant");
        if (StringsKt.isBlank(strOptString3)) {
            strOptString3 = "unknown";
        }
        String strOptString4 = jSONObject.optString("pcbSet");
        if (StringsKt.isBlank(strOptString4)) {
            strOptString4 = "na";
        }
        boolean zOptBoolean2 = jSONObject.optBoolean("lteTasLocked", false);
        boolean z = !jSONObject.has("nrTasDynamic") || jSONObject.optBoolean("nrTasDynamic", false);
        boolean zOptBoolean3 = jSONObject.optBoolean("bandsRestored", false);
        boolean zOptBoolean4 = jSONObject.optBoolean("tasUnlocked", false);
        int iOptInt2 = jSONObject.optInt("gpsAidingPurgedCount", 0);
        if (iOptInt2 < 0) {
            iOptInt2 = 0;
        }
        String str2 = strOptString2;
        boolean zOptBoolean5 = jSONObject.optBoolean("n41FallbackApplied", false);
        if (str.equals("restored") || str.equals("reverted")) {
            boolean z2 = false;
            boolean zOptBoolean6 = jSONObject.optBoolean("aa01DualVerified", z2);
            if (!jSONObject.has("aa01MirrorEqual") || jSONObject.optBoolean("aa01MirrorEqual", z2)) {
                z2 = true;
            }
            if (!zOptBoolean6 || !z2) {
                Util$$ExternalSyntheticLambda2.m$1("vivo_rf_aa01_verify");
                return null;
            }
            if (zOptBoolean3 && zOptBoolean4 && !zOptBoolean2 && z) {
                return new VivoRfUpgradeEvidence(iOptInt, str, strOptString3, strOptString4, true, false, true, str2, true, true, iOptInt2, false);
            }
            Util$$ExternalSyntheticLambda2.m$1("vivo_rf_upgrade_incomplete");
            return null;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -851314358 ? !str.equals("mipc_fast_applied") : iHashCode == -54210707 ? !str.equals("mipc_autotuned") : !(iHashCode == 1985920716 && str.equals("recipe_applied"))) {
            int i = iOptInt2;
            String str3 = strOptString4;
            if (!str.equals("applied")) {
                return new VivoRfUpgradeEvidence(iOptInt, str, strOptString3, str3, false, zOptBoolean2, z, str2, zOptBoolean3, zOptBoolean4, i, zOptBoolean5);
            }
            boolean zOptBoolean7 = jSONObject.optBoolean("aa01DualVerified", false);
            boolean z3 = !jSONObject.has("aa01MirrorEqual") || jSONObject.optBoolean("aa01MirrorEqual", false);
            if (zOptBoolean7 && z3) {
                return new VivoRfUpgradeEvidence(iOptInt, str, strOptString3, str3, true, zOptBoolean2, z, str2, zOptBoolean3, zOptBoolean4, i, zOptBoolean5);
            }
            Util$$ExternalSyntheticLambda2.m$1("vivo_rf_aa01_verify");
            return null;
        }
        boolean zOptBoolean8 = jSONObject.optBoolean("aa01DualVerified", false);
        boolean z4 = !jSONObject.has("aa01MirrorEqual") || jSONObject.optBoolean("aa01MirrorEqual", false);
        if (!zOptBoolean8 || !z4) {
            Util$$ExternalSyntheticLambda2.m$1("vivo_rf_aa01_verify");
            return null;
        }
        if (zOptBoolean4 && !zOptBoolean2 && z) {
            return new VivoRfUpgradeEvidence(iOptInt, str, strOptString3, strOptString4, true, false, true, str2, zOptBoolean3, true, iOptInt2, zOptBoolean5);
        }
        Util$$ExternalSyntheticLambda2.m$1("vivo_rf_upgrade_incomplete");
        return null;
    }

    public static String policy(File file) {
        file.getClass();
        if (Files.notExists(new File(file, "effective-contract.json").toPath(), LinkOption.NOFOLLOW_LINKS)) {
            return "postboot_accepted";
        }
        String str = read(file, "effective-contract.json", 262144L);
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        if (!RomProfileKt.sha256(bytes).equals(StringsKt.trim(read(file, "effective-contract.sha", 4096L)).toString())) {
            Util$$ExternalSyntheticLambda2.m$1("Check failed.");
            return null;
        }
        String strOptString = new JSONObject(str).optString("completionPolicy", "postboot_accepted");
        if (ArraysKt.toSet(new String[]{"install_committed", "postboot_accepted"}).contains(strOptString)) {
            strOptString.getClass();
            return strOptString;
        }
        Util$$ExternalSyntheticLambda2.m$1("Check failed.");
        return null;
    }

    public static String read(File file, String str, long j) {
        File file2 = new File(file, str);
        if (Files.isRegularFile(file2.toPath(), LinkOption.NOFOLLOW_LINKS)) {
            long length = file2.length();
            if (1 <= length && length <= j) {
                return FilesKt.readText(file2, Charsets.UTF_8);
            }
        }
        Util$$ExternalSyntheticLambda2.m((Object) ObjectListKt$$ExternalSyntheticOutline0.m("CMT_INSTALL_EVIDENCE_MISSING:", str));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x032f  */
    /* JADX WARN: Code duplicated, block: B:115:0x036a  */
    /* JADX WARN: Code duplicated, block: B:118:0x0377  */
    /* JADX WARN: Code duplicated, block: B:121:0x038d A[LOOP:1: B:116:0x0373->B:121:0x038d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:125:0x039a  */
    /* JADX WARN: Code duplicated, block: B:126:0x039f  */
    /* JADX WARN: Code duplicated, block: B:130:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:134:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:149:0x040b  */
    /* JADX WARN: Code duplicated, block: B:152:0x0411 A[Catch: all -> 0x0405, TryCatch #0 {all -> 0x0405, blocks: (B:142:0x03fe, B:152:0x0411, B:154:0x041b), top: B:353:0x03fe }] */
    /* JADX WARN: Code duplicated, block: B:157:0x0422  */
    /* JADX WARN: Code duplicated, block: B:163:0x0430  */
    /* JADX WARN: Code duplicated, block: B:166:0x0436  */
    /* JADX WARN: Code duplicated, block: B:168:0x043a  */
    /* JADX WARN: Code duplicated, block: B:170:0x0447  */
    /* JADX WARN: Code duplicated, block: B:173:0x044e  */
    /* JADX WARN: Code duplicated, block: B:175:0x0452  */
    /* JADX WARN: Code duplicated, block: B:178:0x0520  */
    /* JADX WARN: Code duplicated, block: B:359:0x0392 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:360:0x0394 A[EDGE_INSN: B:360:0x0394->B:123:0x0394 BREAK  A[LOOP:1: B:116:0x0373->B:121:0x038d], SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x0661, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r8, r9) != false) goto L233;
     */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static org.json.JSONObject receipt(java.io.File r56) {
        /*
            Method dump skipped, instruction units count: 2645
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.core.InstallCompletion.receipt(java.io.File):org.json.JSONObject");
    }

    public static ArrayList verifyVivoStandaloneSessionAndReceipt(File file, RomProfile romProfile, String str, String str2, boolean z, boolean z2, long j) throws IOException {
        Path pathM = ErrorCode$EnumUnboxingLocalUtility.m(file, str);
        LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
        if (!Files.notExists(pathM, linkOption)) {
            Util$$ExternalSyntheticLambda2.m((Object) str2);
            return null;
        }
        if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file, "vivo.trust.failed"), linkOption)) {
            Util$$ExternalSyntheticLambda2.m$1("vivo_trust_restore");
            return null;
        }
        String str3 = read(file, "session.plan", 4096L);
        String string = StringsKt.trim(read(file, "session.sha", 4096L)).toString();
        if (HEX64.matches(string)) {
            byte[] bytes = str3.getBytes(Charsets.UTF_8);
            bytes.getClass();
            if (RomProfileKt.sha256(bytes).equals(string)) {
                List list = SequencesKt.toList(StringsKt.lineSequence(str3));
                if (list.size() != 7 || !Intrinsics.areEqual(list.get(0), "CMT_VIVO_SESSION_1") || !Intrinsics.areEqual(list.get(1), romProfile.hash) || StringsKt.isBlank((CharSequence) list.get(3))) {
                    Util$$ExternalSyntheticLambda2.m$1("vivo_plan_binding");
                    return null;
                }
                String string2 = StringsKt.trim(read(file, "source.slot", 4096L)).toString();
                if (!ArraysKt.toSet(new String[]{"a", "b"}).contains(string2) || !Intrinsics.areEqual(list.get(4), string2)) {
                    Util$$ExternalSyntheticLambda2.m$1("vivo_plan_binding");
                    return null;
                }
                String string3 = StringsKt.trim(read(file, "data.policy", 4096L)).toString();
                if (!z) {
                    Object obj = romProfile.wipeData ? "wipe" : "keep";
                    if (!ArraysKt.toSet(new String[]{"keep", "wipe"}).contains(string3) || !Intrinsics.areEqual(list.get(5), string3) || (!romProfile.optionalWipe && !Intrinsics.areEqual(string3, obj))) {
                        Util$$ExternalSyntheticLambda2.m$1("vivo_plan_binding");
                        return null;
                    }
                } else if (!Intrinsics.areEqual(string3, "keep") || !Intrinsics.areEqual(list.get(5), "keep")) {
                    Util$$ExternalSyntheticLambda2.m$1("vivo_plan_binding");
                    return null;
                }
                File file2 = new File(file, "vivo_nv_backup.wire");
                File file3 = new File(file, "vivo_nv_backup.sig");
                if (Files.isRegularFile(file2.toPath(), linkOption)) {
                    long length = file2.length();
                    if (1 <= length && length <= j && Files.isRegularFile(file3.toPath(), linkOption) && file3.length() == 256) {
                        ArrayList lines$default = FilesKt.readLines$default(file2);
                        if (z2) {
                            String str4 = (String) CollectionsKt.firstOrNull((List) lines$default);
                            if (str4 == null) {
                                str4 = "";
                            }
                            if (!str4.equals("CMT_VIVO_NV_BACKUP_3")) {
                                Util$$ExternalSyntheticLambda2.m$1("vivo_nv_backup_receipt");
                                return null;
                            }
                        }
                        return lines$default;
                    }
                }
                Util$$ExternalSyntheticLambda2.m$1("vivo_nv_backup_receipt");
                return null;
            }
        }
        Util$$ExternalSyntheticLambda2.m$1("vivo_plan_binding");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0089  */
    public static boolean vivoCnCameraAccepted(RomProfile romProfile, File file) {
        Object objCreateFailure;
        Object objCreateFailure2;
        boolean z;
        file.getClass();
        romProfile.getClass();
        if (!romProfile.getVivoCnCamera()) {
            return false;
        }
        CacheKey cacheKey = cacheKey(file, "vivo_cn_camera_accepted", romProfile.hash);
        synchronized (cacheLock) {
            Boolean bool = (Boolean) verdictCache.get(cacheKey);
            if (bool != null) {
                return bool.booleanValue();
            }
            try {
                verifyVivoStandaloneSessionAndReceipt(file, romProfile, "vivo.cn_camera.failed", "vivo_cn_camera_failed", true, true, 4095L);
                JSONObject jSONObject = new JSONObject(read(file, "vivo.cn_camera.ok", 4096L));
                String strOptString = jSONObject.optString("mode");
                String strOptString2 = jSONObject.optString("localPropSha256");
                long jOptLong = jSONObject.optLong("localPropBytes", -1L);
                File file2 = new File(file, "vivo.cn_camera.finalized.json");
                JSONObject jSONObject2 = null;
                Object obj = null;
                if (Files.isRegularFile(file2.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                    long length = file2.length();
                    if (1 > length || length >= 4097) {
                        file2 = null;
                    }
                } else {
                    file2 = null;
                }
                if (file2 != null) {
                    try {
                        objCreateFailure2 = new JSONObject(FilesKt.readText(file2, Charsets.UTF_8));
                    } catch (Throwable th) {
                        objCreateFailure2 = ResultKt.createFailure(th);
                    }
                    if (!(objCreateFailure2 instanceof Result.Failure)) {
                        obj = objCreateFailure2;
                    }
                    jSONObject2 = (JSONObject) obj;
                }
                boolean z2 = jSONObject2 != null && jSONObject2.optInt("schema", 0) == 1 && Intrinsics.areEqual(jSONObject2.optString("localPropSha256"), strOptString2);
                if (jSONObject.optBoolean("rootPurged", false)) {
                    z = true;
                } else {
                    if (z2) {
                        jSONObject2.getClass();
                        if (jSONObject2.optBoolean("rootPurged", false) && jSONObject2.optBoolean("vaultUploaded", false)) {
                            z = true;
                        }
                    }
                    z = false;
                }
                if (jSONObject.optInt("schema", 0) == 1 && jSONObject.optBoolean("verified", false) && ArraysKt.toSet(new String[]{"install", "rollback"}).contains(strOptString) && (Intrinsics.areEqual(strOptString, "rollback") || jSONObject.optInt("jniCount", 0) > 0)) {
                    Regex regex = HEX64;
                    strOptString2.getClass();
                    if (regex.matches(strOptString2) && jOptLong > 0 && z) {
                        if (!StringsKt__StringsJVMKt.startsWith(StringsKt.trim(read(file, "done", 1024L)).toString(), "INSTALL_COMMITTED; vivo_cn_camera_ok", false)) {
                            throw new IllegalStateException("vivo_cn_camera_incomplete");
                        }
                        objCreateFailure = Boolean.TRUE;
                        Boolean bool2 = Boolean.FALSE;
                        boolean z3 = objCreateFailure instanceof Result.Failure;
                        Object obj2 = objCreateFailure;
                        if (z3) {
                            obj2 = bool2;
                        }
                        Boolean bool3 = (Boolean) obj2;
                        boolean zBooleanValue = bool3.booleanValue();
                        synchronized (cacheLock) {
                            verdictCache.put(cacheKey, bool3);
                        }
                        return zBooleanValue;
                    }
                }
                throw new IllegalStateException("vivo_cn_camera_incomplete");
            } catch (Throwable th2) {
                objCreateFailure = ResultKt.createFailure(th2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0122  */
    public static String vivoDeviceNoticeAcceptanceFailure(RomProfile romProfile, File file) {
        Object objCreateFailure;
        Object objCreateFailure2;
        JSONObject jSONObject;
        file.getClass();
        romProfile.getClass();
        if (!romProfile.getVivoDeviceNotice()) {
            return "not_device_notice_profile";
        }
        try {
            Path path = new File(file, "vivo.device_notice.failed").toPath();
            LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
            if (!Files.notExists(path, linkOption)) {
                throw new IllegalStateException("vivo_device_notice_failed");
            }
            if (!Files.notExists(new File(file, "vivo.trust.failed").toPath(), linkOption)) {
                throw new IllegalStateException("vivo_trust_restore");
            }
            String str = read(file, "session.plan", 4096L);
            String string = StringsKt.trim(read(file, "session.sha", 4096L)).toString();
            if (HEX64.matches(string)) {
                Charset charset = Charsets.UTF_8;
                byte[] bytes = str.getBytes(charset);
                bytes.getClass();
                if (RomProfileKt.sha256(bytes).equals(string)) {
                    List list = SequencesKt.toList(StringsKt.lineSequence(str));
                    if (list.size() != 7 || !Intrinsics.areEqual(list.get(0), "CMT_VIVO_SESSION_1") || !Intrinsics.areEqual(list.get(1), romProfile.hash) || StringsKt.isBlank((CharSequence) list.get(3))) {
                        throw new IllegalStateException("vivo_plan_binding_header");
                    }
                    String string2 = StringsKt.trim(read(file, "source.slot", 4096L)).toString();
                    if (!ArraysKt.toSet(new String[]{"a", "b"}).contains(string2) || !Intrinsics.areEqual(list.get(4), string2)) {
                        throw new IllegalStateException("vivo_plan_binding_slot");
                    }
                    if (!Intrinsics.areEqual(StringsKt.trim(read(file, "data.policy", 4096L)).toString(), "keep") || !Intrinsics.areEqual(list.get(5), "keep")) {
                        throw new IllegalStateException("vivo_plan_binding_policy");
                    }
                    JSONObject jSONObject2 = new JSONObject(read(file, "vivo.device_notice.ok", 4096L));
                    File file2 = new File(file, "vivo.device_notice.finalized.json");
                    boolean zIsRegularFile = Files.isRegularFile(file2.toPath(), linkOption);
                    objCreateFailure = null;
                    if (zIsRegularFile) {
                        long length = file2.length();
                        if (1 > length || length >= 4097) {
                            file2 = null;
                        }
                    } else {
                        file2 = null;
                    }
                    if (file2 != null) {
                        try {
                            objCreateFailure2 = new JSONObject(FilesKt.readText(file2, charset));
                        } catch (Throwable th) {
                            objCreateFailure2 = ResultKt.createFailure(th);
                        }
                        if (objCreateFailure2 instanceof Result.Failure) {
                            objCreateFailure2 = null;
                        }
                        jSONObject = (JSONObject) objCreateFailure2;
                    } else {
                        jSONObject = null;
                    }
                    boolean z = jSONObject2.optBoolean("rootPurged", false) || (jSONObject != null && jSONObject.optInt("schema", 0) == 1 && jSONObject.optBoolean("rootPurged", false));
                    if (jSONObject2.optInt("schema", 0) != 1 || !jSONObject2.optBoolean("verified", false)) {
                        throw new IllegalStateException("vivo_device_notice_ok_invalid");
                    }
                    if (!z) {
                        throw new IllegalStateException("vivo_device_notice_root_purge_missing");
                    }
                    if (!StringsKt__StringsJVMKt.startsWith(StringsKt.trim(read(file, "done", 1024L)).toString(), "INSTALL_COMMITTED; vivo_device_notice_ok", false)) {
                        throw new IllegalStateException("vivo_device_notice_done_invalid");
                    }
                }
            }
            throw new IllegalStateException("vivo_plan_binding_sha");
        } catch (Throwable th2) {
            objCreateFailure = ResultKt.createFailure(th2);
        }
        Throwable thM691exceptionOrNullimpl = Result.m691exceptionOrNullimpl(objCreateFailure);
        if (thM691exceptionOrNullimpl != null) {
            String message = thM691exceptionOrNullimpl.getMessage();
            objCreateFailure = message != null ? StringsKt.take(120, message) : thM691exceptionOrNullimpl.getClass().getSimpleName();
        }
        return (String) objCreateFailure;
    }

    public static boolean vivoDeviceNoticeAccepted(RomProfile romProfile, File file) {
        file.getClass();
        romProfile.getClass();
        if (!romProfile.getVivoDeviceNotice()) {
            return false;
        }
        CacheKey cacheKey = cacheKey(file, "vivo_device_notice_accepted", romProfile.hash);
        Object obj = cacheLock;
        synchronized (obj) {
            InstallCompletion$verdictCache$1 installCompletion$verdictCache$1 = verdictCache;
            Boolean bool = (Boolean) installCompletion$verdictCache$1.get(cacheKey);
            if (bool != null) {
                return bool.booleanValue();
            }
            boolean z = vivoDeviceNoticeAcceptanceFailure(romProfile, file) == null;
            synchronized (obj) {
                installCompletion$verdictCache$1.put(cacheKey, Boolean.valueOf(z));
            }
            return z;
        }
    }

    public static boolean vivoPostFixRetryable(RomProfile romProfile, File file) {
        file.getClass();
        romProfile.getClass();
        if (!romProfile.isVivo()) {
            return false;
        }
        Path pathM = ErrorCode$EnumUnboxingLocalUtility.m(file, "vivo.postfix.failed");
        LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
        boolean zIsRegularFile = Files.isRegularFile(pathM, linkOption);
        if (romProfile.getVivoRegionSwitch()) {
            if (!zIsRegularFile && !Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, "vivo.region_switch.started"), linkOption)) {
                return false;
            }
        } else if (!zIsRegularFile || !Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, "vivo.ue.ksuccess"), linkOption)) {
            return false;
        }
        return Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file, "done"), linkOption) && Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file, "vivo.postfix.ok"), linkOption) && Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file, "vivo.trust.failed"), linkOption);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0083  */
    public static boolean vivoPreloadStage2Accepted(RomProfile romProfile, File file) {
        Object objCreateFailure;
        Object objCreateFailure2;
        boolean z;
        file.getClass();
        romProfile.getClass();
        if (!romProfile.getVivoPreloadStage2()) {
            return false;
        }
        CacheKey cacheKey = cacheKey(file, "vivo_preload_stage2_accepted", romProfile.hash);
        synchronized (cacheLock) {
            Boolean bool = (Boolean) verdictCache.get(cacheKey);
            if (bool != null) {
                return bool.booleanValue();
            }
            try {
                verifyVivoStandaloneSessionAndReceipt(file, romProfile, "vivo.preload_stage2.failed", "vivo_preload_stage2_failed", true, true, 4095L);
                JSONObject jSONObject = new JSONObject(read(file, "vivo.preload_stage2.ok", 4096L));
                String strOptString = jSONObject.optString("localPropSha256");
                long jOptLong = jSONObject.optLong("localPropBytes", -1L);
                File file2 = new File(file, "vivo.preload_stage2.finalized.json");
                JSONObject jSONObject2 = null;
                Object obj = null;
                if (Files.isRegularFile(file2.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                    long length = file2.length();
                    if (1 > length || length >= 4097) {
                        file2 = null;
                    }
                } else {
                    file2 = null;
                }
                if (file2 != null) {
                    try {
                        objCreateFailure2 = new JSONObject(FilesKt.readText(file2, Charsets.UTF_8));
                    } catch (Throwable th) {
                        objCreateFailure2 = ResultKt.createFailure(th);
                    }
                    if (!(objCreateFailure2 instanceof Result.Failure)) {
                        obj = objCreateFailure2;
                    }
                    jSONObject2 = (JSONObject) obj;
                }
                boolean z2 = jSONObject2 != null && jSONObject2.optInt("schema", 0) == 1 && Intrinsics.areEqual(jSONObject2.optString("localPropSha256"), strOptString);
                if (jSONObject.optBoolean("rootPurged", false)) {
                    z = true;
                } else {
                    if (z2) {
                        jSONObject2.getClass();
                        if (jSONObject2.optBoolean("rootPurged", false) && jSONObject2.optBoolean("vaultUploaded", false)) {
                            z = true;
                        }
                    }
                    z = false;
                }
                if (jSONObject.optInt("schema", 0) == 1 && jSONObject.optBoolean("verified", false)) {
                    Regex regex = HEX64;
                    strOptString.getClass();
                    if (regex.matches(strOptString) && jOptLong > 0 && z) {
                        if (!StringsKt__StringsJVMKt.startsWith(StringsKt.trim(read(file, "done", 1024L)).toString(), "INSTALL_COMMITTED; vivo_preload_stage2_ok", false)) {
                            throw new IllegalStateException("vivo_preload_stage2_incomplete");
                        }
                        objCreateFailure = Boolean.TRUE;
                        Boolean bool2 = Boolean.FALSE;
                        boolean z3 = objCreateFailure instanceof Result.Failure;
                        Object obj2 = objCreateFailure;
                        if (z3) {
                            obj2 = bool2;
                        }
                        Boolean bool3 = (Boolean) obj2;
                        boolean zBooleanValue = bool3.booleanValue();
                        synchronized (cacheLock) {
                            verdictCache.put(cacheKey, bool3);
                        }
                        return zBooleanValue;
                    }
                }
                throw new IllegalStateException("vivo_preload_stage2_incomplete");
            } catch (Throwable th2) {
                objCreateFailure = ResultKt.createFailure(th2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    public static boolean vivoRfUpgradeAccepted(RomProfile romProfile, File file) {
        Object objCreateFailure;
        Object objCreateFailure2;
        file.getClass();
        romProfile.getClass();
        if (!romProfile.getVivoRfUpgrade()) {
            return false;
        }
        CacheKey cacheKey = cacheKey(file, "vivo_rf_upgrade_accepted", romProfile.hash);
        synchronized (cacheLock) {
            Boolean bool = (Boolean) verdictCache.get(cacheKey);
            if (bool != null) {
                return bool.booleanValue();
            }
            try {
                verifyVivoStandaloneSessionAndReceipt(file, romProfile, "vivo.rf_upgrade.failed", "vivo_rf_upgrade_failed", true, true, 4095L);
                parseVivoRfUpgradeOk$app(romProfile, file);
                JSONObject jSONObject = new JSONObject(read(file, "vivo.rf_upgrade.ok", 8192L));
                File file2 = new File(file, "vivo.rf_upgrade.finalized.json");
                JSONObject jSONObject2 = null;
                Object obj = null;
                if (Files.isRegularFile(file2.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                    long length = file2.length();
                    if (1 > length || length >= 4097) {
                        file2 = null;
                    }
                } else {
                    file2 = null;
                }
                if (file2 != null) {
                    try {
                        objCreateFailure2 = new JSONObject(FilesKt.readText(file2, Charsets.UTF_8));
                    } catch (Throwable th) {
                        objCreateFailure2 = ResultKt.createFailure(th);
                    }
                    if (!(objCreateFailure2 instanceof Result.Failure)) {
                        obj = objCreateFailure2;
                    }
                    jSONObject2 = (JSONObject) obj;
                }
                if (!jSONObject.optBoolean("rootPurged", false) && (jSONObject2 == null || jSONObject2.optInt("schema", 0) != 1 || !jSONObject2.optBoolean("rootPurged", false) || !jSONObject2.optBoolean("vaultUploaded", false))) {
                    throw new IllegalStateException("vivo_rf_upgrade_incomplete");
                }
                if (!StringsKt__StringsJVMKt.startsWith(StringsKt.trim(read(file, "done", 1024L)).toString(), "INSTALL_COMMITTED; vivo_rf_upgrade_ok;", false)) {
                    throw new IllegalStateException("vivo_rf_upgrade_incomplete");
                }
                objCreateFailure = Boolean.TRUE;
                Boolean bool2 = Boolean.FALSE;
                boolean z = objCreateFailure instanceof Result.Failure;
                Object obj2 = objCreateFailure;
                if (z) {
                    obj2 = bool2;
                }
                Boolean bool3 = (Boolean) obj2;
                boolean zBooleanValue = bool3.booleanValue();
                synchronized (cacheLock) {
                    verdictCache.put(cacheKey, bool3);
                }
                return zBooleanValue;
            } catch (Throwable th2) {
                objCreateFailure = ResultKt.createFailure(th2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:67:0x010f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x0111  */
    /* JADX WARN: Code duplicated, block: B:69:0x0112  */
    /* JADX WARN: Code duplicated, block: B:70:0x0114  */
    public static boolean vivoSm31Stage2Accepted(RomProfile romProfile, File file) {
        Object objCreateFailure;
        Object objCreateFailure2;
        boolean z;
        boolean z2;
        file.getClass();
        romProfile.getClass();
        if (!romProfile.getVivoSm31Stage2()) {
            return false;
        }
        CacheKey cacheKey = cacheKey(file, "vivo_sm31_stage2_accepted", romProfile.hash);
        synchronized (cacheLock) {
            Boolean bool = (Boolean) verdictCache.get(cacheKey);
            if (bool != null) {
                return bool.booleanValue();
            }
            try {
                verifyVivoStandaloneSessionAndReceipt(file, romProfile, "vivo.sm31.failed", "vivo_sm31_failed", true, true, 4095L);
                JSONObject jSONObject = new JSONObject(read(file, "vivo.sm31.ok", 4096L));
                String strOptString = jSONObject.optString("sm31Sha256");
                if (strOptString.length() == 0) {
                    strOptString = jSONObject.optString("sm31_sha256");
                }
                boolean z3 = jSONObject.optBoolean("alreadyHealthy", false) || jSONObject.optBoolean("already_healthy", false);
                boolean z4 = jSONObject.optBoolean("md1Ready", false) || StringsKt__StringsJVMKt.equals(jSONObject.optString("md1_status"), "ready") || StringsKt__StringsJVMKt.equals(jSONObject.optString("md1Status"), "ready");
                File file2 = new File(file, "vivo.sm31.finalized.json");
                JSONObject jSONObject2 = null;
                Object obj = null;
                if (Files.isRegularFile(file2.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                    long length = file2.length();
                    if (1 > length || length >= 4097) {
                        file2 = null;
                    }
                } else {
                    file2 = null;
                }
                if (file2 != null) {
                    try {
                        objCreateFailure2 = new JSONObject(FilesKt.readText(file2, Charsets.UTF_8));
                    } catch (Throwable th) {
                        objCreateFailure2 = ResultKt.createFailure(th);
                    }
                    if (!(objCreateFailure2 instanceof Result.Failure)) {
                        obj = objCreateFailure2;
                    }
                    jSONObject2 = (JSONObject) obj;
                }
                boolean z5 = jSONObject2 != null && jSONObject2.optInt("schema", 0) == 1 && Intrinsics.areEqual(jSONObject2.optString("sm31Sha256"), strOptString);
                if (jSONObject.optBoolean("vaultUploaded", false)) {
                    z = true;
                } else if (z5) {
                    jSONObject2.getClass();
                    if (jSONObject2.optBoolean("vaultUploaded", false)) {
                        z = true;
                    } else if (z3) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else if (z3) {
                    z = true;
                } else {
                    z = false;
                }
                if (jSONObject.optBoolean("rootPurged", false)) {
                    z2 = true;
                } else {
                    if (z5) {
                        jSONObject2.getClass();
                        if (jSONObject2.optBoolean("rootPurged", false)) {
                            z2 = true;
                        }
                    }
                    z2 = false;
                }
                if (jSONObject.optInt("schema", 0) == 1 && jSONObject.optBoolean("verified", false)) {
                    Regex regex = HEX64;
                    strOptString.getClass();
                    if (regex.matches(strOptString) && z4 && z && z2) {
                        if (!StringsKt__StringsJVMKt.startsWith(StringsKt.trim(read(file, "done", 1024L)).toString(), "INSTALL_COMMITTED; vivo_sm31_ok;", false)) {
                            throw new IllegalStateException("vivo_sm31_incomplete");
                        }
                        objCreateFailure = Boolean.TRUE;
                        Boolean bool2 = Boolean.FALSE;
                        boolean z6 = objCreateFailure instanceof Result.Failure;
                        Object obj2 = objCreateFailure;
                        if (z6) {
                            obj2 = bool2;
                        }
                        Boolean bool3 = (Boolean) obj2;
                        boolean zBooleanValue = bool3.booleanValue();
                        synchronized (cacheLock) {
                            verdictCache.put(cacheKey, bool3);
                        }
                        return zBooleanValue;
                    }
                }
                throw new IllegalStateException("vivo_sm31_incomplete");
            } catch (Throwable th2) {
                objCreateFailure = ResultKt.createFailure(th2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0148  */
    public static boolean vivoZaloAudioAccepted(RomProfile romProfile, File file) {
        Object objCreateFailure;
        Object objCreateFailure2;
        file.getClass();
        romProfile.getClass();
        if (!romProfile.getVivoZaloAudio()) {
            return false;
        }
        CacheKey cacheKey = cacheKey(file, "vivo_zalo_audio_accepted", romProfile.hash);
        synchronized (cacheLock) {
            Boolean bool = (Boolean) verdictCache.get(cacheKey);
            if (bool != null) {
                return bool.booleanValue();
            }
            try {
                Path path = new File(file, "vivo.zalo_audio.failed").toPath();
                LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
                if (!Files.notExists(path, linkOption)) {
                    throw new IllegalStateException("vivo_zalo_audio_failed");
                }
                if (!Files.notExists(new File(file, "vivo.trust.failed").toPath(), linkOption)) {
                    throw new IllegalStateException("vivo_trust_restore");
                }
                String str = read(file, "session.plan", 4096L);
                String string = StringsKt.trim(read(file, "session.sha", 4096L)).toString();
                if (HEX64.matches(string)) {
                    Charset charset = Charsets.UTF_8;
                    byte[] bytes = str.getBytes(charset);
                    bytes.getClass();
                    if (RomProfileKt.sha256(bytes).equals(string)) {
                        List list = SequencesKt.toList(StringsKt.lineSequence(str));
                        if (list.size() != 7 || !Intrinsics.areEqual(list.get(0), "CMT_VIVO_SESSION_1") || !Intrinsics.areEqual(list.get(1), romProfile.hash) || StringsKt.isBlank((CharSequence) list.get(3))) {
                            throw new IllegalStateException("vivo_plan_binding");
                        }
                        String string2 = StringsKt.trim(read(file, "source.slot", 4096L)).toString();
                        if (!ArraysKt.toSet(new String[]{"a", "b"}).contains(string2) || !Intrinsics.areEqual(list.get(4), string2)) {
                            throw new IllegalStateException("vivo_plan_binding");
                        }
                        if (!Intrinsics.areEqual(StringsKt.trim(read(file, "data.policy", 4096L)).toString(), "keep") || !Intrinsics.areEqual(list.get(5), "keep")) {
                            throw new IllegalStateException("vivo_plan_binding");
                        }
                        JSONObject jSONObject = new JSONObject(read(file, "vivo.zalo_audio.ok", 4096L));
                        String strOptString = jSONObject.optString("mode");
                        File file2 = new File(file, "vivo.zalo_audio.finalized.json");
                        JSONObject jSONObject2 = null;
                        Object obj = null;
                        if (Files.isRegularFile(file2.toPath(), linkOption)) {
                            long length = file2.length();
                            if (1 > length || length >= 4097) {
                                file2 = null;
                            }
                        } else {
                            file2 = null;
                        }
                        if (file2 != null) {
                            try {
                                objCreateFailure2 = new JSONObject(FilesKt.readText(file2, charset));
                            } catch (Throwable th) {
                                objCreateFailure2 = ResultKt.createFailure(th);
                            }
                            if (!(objCreateFailure2 instanceof Result.Failure)) {
                                obj = objCreateFailure2;
                            }
                            jSONObject2 = (JSONObject) obj;
                        }
                        boolean z = jSONObject.optBoolean("rootPurged", false) || (jSONObject2 != null && jSONObject2.optInt("schema", 0) == 1 && Intrinsics.areEqual(jSONObject2.optString("mode"), strOptString) && jSONObject2.optBoolean("rootPurged", false));
                        if (jSONObject.optInt("schema", 0) != 1 || !jSONObject.optBoolean("verified", false) || !ArraysKt.toSet(new String[]{"apply", "revert"}).contains(strOptString) || !z) {
                            throw new IllegalStateException("vivo_zalo_audio_incomplete");
                        }
                        if (!StringsKt__StringsJVMKt.startsWith(StringsKt.trim(read(file, "done", 1024L)).toString(), "INSTALL_COMMITTED; vivo_zalo_audio_ok", false)) {
                            throw new IllegalStateException("vivo_zalo_audio_incomplete");
                        }
                        objCreateFailure = Boolean.TRUE;
                    }
                }
                throw new IllegalStateException("vivo_plan_binding");
            } catch (Throwable th2) {
                objCreateFailure = ResultKt.createFailure(th2);
            }
            Boolean bool2 = Boolean.FALSE;
            boolean z2 = objCreateFailure instanceof Result.Failure;
            Object obj2 = objCreateFailure;
            if (z2) {
                obj2 = bool2;
            }
            Boolean bool3 = (Boolean) obj2;
            boolean zBooleanValue = bool3.booleanValue();
            synchronized (cacheLock) {
                verdictCache.put(cacheKey, bool3);
            }
            return zBooleanValue;
        }
    }
}
