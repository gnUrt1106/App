package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.snapshots.MutableSnapshot;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import androidx.core.os.BundleKt;
import com.xuannguyen.cmtoppo.DeviceInfo;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class ReversibleFlowSession {
    public boolean explicitCnCameraChoice;
    public boolean explicitZaloChoice;
    public File filesDir;
    public ParcelableSnapshotMutableState hasRfOriginRecord$delegate;
    public File jobsRoot;
    public File noBackupFilesDir;
    public volatile boolean persistedZaloLoaded;
    public volatile VivoZaloAudioPersistedState persistedZaloState;
    public volatile ProbedZaloAudio probedZaloAudio;
    public ParcelableSnapshotMutableState rfAppliedRev$delegate;
    public boolean stagedAcrossProfileSelect;
    public ParcelableSnapshotMutableState ui$delegate;
    public ParcelableSnapshotMutableState userRevertedToStock$delegate;
    public static final Map BUILTIN_BOM_CAL_PLANS = MapsKt__MapsKt.mapOf(new Pair("PD2502_CN_Set2", "pd2502_18"), new Pair("PD2509_CN_Set1", "pd2509_10"), new Pair("PD2509_CN_Set0_Qorvo", "pd2509_10"), new Pair("PD2405_CN_DRDI0", "pd2405_14"), new Pair("PD2415_CN_DRDI1", "none"));
    public static final List BASE_FORBIDDEN_MARKERS = UnsignedKt.listOf((Object[]) new String[]{"write.started", "worker.requested", "run.admission.requested", "quarantine.requested", "done"});
    public static final ReversibleFlowSession$Companion$WireLockSpec RF_LOCK_SPEC = new ReversibleFlowSession$Companion$WireLockSpec(256, "vivo_rf_mode.json", "vivo_rf_mode_locked", UnsignedKt.listOf((Object[]) new String[]{"vivo.rf_upgrade.started", "vivo.rf_upgrade.ok", "vivo.rf_upgrade.finalized.json"}));
    public static final ReversibleFlowSession$Companion$WireLockSpec ZALO_LOCK_SPEC = new ReversibleFlowSession$Companion$WireLockSpec(256, "vivo_zalo_audio_request.json", "vivo_zalo_audio_mode_locked", UnsignedKt.listOf("vivo.zalo_audio.started"));
    public static final ReversibleFlowSession$Companion$WireLockSpec CN_CAMERA_LOCK_SPEC = new ReversibleFlowSession$Companion$WireLockSpec(256, "vivo_cn_camera_request.json", "vivo_cn_camera_mode_locked", UnsignedKt.listOf("vivo.cn_camera.started"));
    public static final ReversibleFlowSession$Companion$WireLockSpec TARGET_OEM_LOCK_SPEC = new ReversibleFlowSession$Companion$WireLockSpec(64, "vivo_target_oem.txt", "vivo_target_oem_locked", UnsignedKt.listOf("service.json"));

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class ProbedZaloAudio {
        public int bootCount;
        public Boolean optimized;
        public String romVersion;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ProbedZaloAudio)) {
                return false;
            }
            ProbedZaloAudio probedZaloAudio = (ProbedZaloAudio) obj;
            return this.romVersion.equals(probedZaloAudio.romVersion) && this.bootCount == probedZaloAudio.bootCount && this.optimized.equals(probedZaloAudio.optimized);
        }

        public final int hashCode() {
            return this.optimized.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.bootCount, this.romVersion.hashCode() * 31, 31);
        }

        public final String toString() {
            return "ProbedZaloAudio(romVersion=" + this.romVersion + ", bootCount=" + this.bootCount + ", optimized=" + this.optimized + ")";
        }
    }

    public final IntentTransition applyCnCameraIntent(CnCameraMode cnCameraMode, FlowEnvironment flowEnvironment) {
        MutableSnapshot mutableSnapshotTakeNestedMutableSnapshot;
        Object objCreateFailure;
        MutableSnapshot mutableSnapshotTakeNestedMutableSnapshot2;
        RomProfile romProfile = flowEnvironment.profile;
        if (romProfile.getVivoCnCamera() && flowEnvironment.canReplaceRom && (cnCameraMode != CnCameraMode.Install || !flowEnvironment.cnCameraRollbackOnlyPaused)) {
            File file = flowEnvironment.activeJob;
            if (file != null && SimUpgrade.isFinishedReselectableJob(file)) {
                Snapshot snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
                MutableSnapshot mutableSnapshot = snapshotCurrentSnapshot instanceof MutableSnapshot ? (MutableSnapshot) snapshotCurrentSnapshot : null;
                if (mutableSnapshot == null || (mutableSnapshotTakeNestedMutableSnapshot2 = mutableSnapshot.takeNestedMutableSnapshot(null, null)) == null) {
                    Util$$ExternalSyntheticLambda2.m$1("Cannot create a mutable snapshot of an read-only snapshot");
                    return null;
                }
                try {
                    Snapshot snapshotMakeCurrent = mutableSnapshotTakeNestedMutableSnapshot2.makeCurrent();
                    try {
                        this.explicitCnCameraChoice = true;
                        this.stagedAcrossProfileSelect = true;
                        setUi(getUi().withCnCamera(cnCameraMode, null));
                        Snapshot.restoreCurrent(snapshotMakeCurrent);
                        mutableSnapshotTakeNestedMutableSnapshot2.apply().check();
                        mutableSnapshotTakeNestedMutableSnapshot2.dispose();
                        return new IntentTransition.RequiresFreshProfileJob(romProfile);
                    } catch (Throwable th) {
                        Snapshot.restoreCurrent(snapshotMakeCurrent);
                        throw th;
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        mutableSnapshotTakeNestedMutableSnapshot2.dispose();
                        throw th3;
                    }
                }
            }
            this.explicitCnCameraChoice = true;
            if (getUi().cnCameraMode != cnCameraMode || (file != null && SimUpgrade.readCnCameraMode(file) != cnCameraMode)) {
                if (file != null) {
                    if (SimUpgrade.canMutateWire(file, CN_CAMERA_LOCK_SPEC)) {
                        try {
                            SimUpgrade.writeCnCameraMode(file, cnCameraMode);
                            objCreateFailure = Unit.INSTANCE;
                        } catch (Throwable th4) {
                            objCreateFailure = ResultKt.createFailure(th4);
                        }
                        Throwable thM691exceptionOrNullimpl = Result.m691exceptionOrNullimpl(objCreateFailure);
                        if (thM691exceptionOrNullimpl != null) {
                            IntentTransition.Rejected rejected = new IntentTransition.Rejected();
                            rejected.cause = thM691exceptionOrNullimpl;
                            VarHandle.storeStoreFence();
                            return rejected;
                        }
                    }
                }
                ReversibleFlowUi ui = getUi();
                ReversibleFlowUi reversibleFlowUiWithCnCamera = ui.withCnCamera(cnCameraMode, ui.committedCnCameraMode);
                Snapshot snapshotCurrentSnapshot2 = SnapshotKt.currentSnapshot();
                MutableSnapshot mutableSnapshot2 = snapshotCurrentSnapshot2 instanceof MutableSnapshot ? (MutableSnapshot) snapshotCurrentSnapshot2 : null;
                if (mutableSnapshot2 == null || (mutableSnapshotTakeNestedMutableSnapshot = mutableSnapshot2.takeNestedMutableSnapshot(null, null)) == null) {
                    Util$$ExternalSyntheticLambda2.m$1("Cannot create a mutable snapshot of an read-only snapshot");
                    return null;
                }
                try {
                    Snapshot snapshotMakeCurrent2 = mutableSnapshotTakeNestedMutableSnapshot.makeCurrent();
                    try {
                        setUi(reversibleFlowUiWithCnCamera);
                        Snapshot.restoreCurrent(snapshotMakeCurrent2);
                        mutableSnapshotTakeNestedMutableSnapshot.apply().check();
                        mutableSnapshotTakeNestedMutableSnapshot.dispose();
                        return new IntentTransition.Applied(reversibleFlowUiWithCnCamera, file != null, true);
                    } catch (Throwable th5) {
                        Snapshot.restoreCurrent(snapshotMakeCurrent2);
                        throw th5;
                    }
                } catch (Throwable th6) {
                    try {
                        throw th6;
                    } catch (Throwable th7) {
                        mutableSnapshotTakeNestedMutableSnapshot.dispose();
                        throw th7;
                    }
                }
            }
        }
        return IntentTransition.Ignored.INSTANCE;
    }

    public final void ensurePrePreparePinned(File file, RomProfile romProfile, DeviceInfo deviceInfo) {
        file.getClass();
        romProfile.getClass();
        deviceInfo.getClass();
        if (romProfile.getVivoCnCamera()) {
            CnCameraMode cnCameraMode = getUi().cnCameraMode;
            CnCameraMode cnCameraMode2 = CnCameraMode.Rollback;
            if (cnCameraMode == cnCameraMode2 && SimUpgrade.canMutateWire(file, CN_CAMERA_LOCK_SPEC)) {
                SimUpgrade.writeCnCameraMode(file, cnCameraMode2);
            }
        }
        if (romProfile.getVivoZaloAudio() && SimUpgrade.canMutateWire(file, ZALO_LOCK_SPEC)) {
            ZaloAudioMode zaloAudioMode = getUi().zaloAudioMode;
            ZaloAudioMode zaloAudioMode2 = ZaloAudioMode.Revert;
            if (zaloAudioMode != zaloAudioMode2 || !Intrinsics.areEqual(deviceInfo.vivoZaloAudioOptimized, Boolean.TRUE)) {
                zaloAudioMode2 = ZaloAudioMode.Apply;
            }
            SimUpgrade.writeZaloAudioMode(file, zaloAudioMode2);
        }
        if (romProfile.getVivoRfUpgrade() && SimUpgrade.canMutateWire(file, RF_LOCK_SPEC)) {
            try {
                SimUpgrade.writeRfMode(file, getUi().rfMode);
            } catch (Throwable th) {
                ResultKt.createFailure(th);
            }
        }
    }

    public final boolean getHasRfOriginRecord() {
        return ((Boolean) this.hasRfOriginRecord$delegate.getValue()).booleanValue();
    }

    public final int getRfAppliedRev() {
        return ((Number) this.rfAppliedRev$delegate.getValue()).intValue();
    }

    public final ReversibleFlowUi getUi() {
        return (ReversibleFlowUi) this.ui$delegate.getValue();
    }

    public final boolean getUserRevertedToStock() {
        return ((Boolean) this.userRevertedToStock$delegate.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0212  */
    /* JADX WARN: Code duplicated, block: B:119:0x0218  */
    /* JADX WARN: Code duplicated, block: B:125:0x0247  */
    /* JADX WARN: Code duplicated, block: B:149:0x0239 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:0x0239 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:151:0x0224 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0058  */
    /* JADX WARN: Code duplicated, block: B:21:0x005a  */
    /* JADX WARN: Code duplicated, block: B:79:0x0183  */
    public final VivoZaloAudioPersistedState loadPersistedZaloAudioState() {
        VivoZaloAudioPersistedState vivoZaloAudioPersistedState;
        Object objCreateFailure;
        Iterator it;
        VivoZaloAudioPersistedState vivoZaloAudioPersistedState2;
        Object objCreateFailure2;
        Pair pair;
        Number number;
        File file;
        Object objCreateFailure3;
        if (!this.persistedZaloLoaded) {
            Set set = VivoZaloAudioFix.TIER_A_DEVICE_IDS;
            File file2 = this.noBackupFilesDir;
            File file3 = this.jobsRoot;
            String str = "rootPurged";
            File file4 = new File(file2, "vivo-zalo-audio-state.json");
            long j = 2;
            if (Files.isRegularFile(file4.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                long length = file4.length();
                if (2 <= length && length < 32769) {
                    try {
                        objCreateFailure3 = UnsignedKt.m699fromJson(FilesKt.readText(file4, Charsets.UTF_8));
                    } catch (Throwable th) {
                        objCreateFailure3 = ResultKt.createFailure(th);
                    }
                    if (objCreateFailure3 instanceof Result.Failure) {
                        objCreateFailure3 = null;
                    }
                    VivoZaloAudioPersistedState vivoZaloAudioPersistedState3 = (VivoZaloAudioPersistedState) objCreateFailure3;
                    if (vivoZaloAudioPersistedState3 != null) {
                        vivoZaloAudioPersistedState = vivoZaloAudioPersistedState3;
                    } else if (file3 == null) {
                        vivoZaloAudioPersistedState = null;
                    } else {
                        vivoZaloAudioPersistedState = null;
                    }
                } else if (file3 == null && file3.isDirectory()) {
                    try {
                        File[] fileArrListFiles = file3.listFiles(new VivoNvBackup$$ExternalSyntheticLambda0((byte) 4));
                        objCreateFailure = fileArrListFiles != null ? CollectionsKt.take(ArraysKt.sortedWith(fileArrListFiles, new RuntimeStore$profiles$$inlined$sortedBy$1((byte) 12)), 40) : null;
                    } catch (Throwable th2) {
                        objCreateFailure = ResultKt.createFailure(th2);
                    }
                    if (objCreateFailure instanceof Result.Failure) {
                        objCreateFailure = null;
                    }
                    List list = (List) objCreateFailure;
                    if (list == null) {
                        list = EmptyList.INSTANCE;
                    }
                    Iterator it2 = list.iterator();
                    long jLongValue = -1;
                    VivoZaloAudioPersistedState vivoZaloAudioPersistedState4 = null;
                    while (it2.hasNext()) {
                        File file5 = (File) it2.next();
                        Path pathM = ErrorCode$EnumUnboxingLocalUtility.m(file5, "vivo.zalo_audio.failed");
                        LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
                        j = j;
                        if (!Files.exists(pathM, linkOption)) {
                            File file6 = new File(file5, "done");
                            File file7 = new File(file5, "vivo.zalo_audio.ok");
                            if (Files.isRegularFile(file6.toPath(), linkOption) && Files.isRegularFile(file7.toPath(), linkOption)) {
                                long length2 = file6.length();
                                if (1 <= length2 && length2 < 1025) {
                                    long length3 = file7.length();
                                    if (j <= length3 && length3 < 4097) {
                                        try {
                                            Charset charset = Charsets.UTF_8;
                                            it = it2;
                                            try {
                                                if (StringsKt__StringsJVMKt.startsWith(StringsKt.trim(FilesKt.readText(file6, charset)).toString(), "INSTALL_COMMITTED; vivo_zalo_audio_ok", false)) {
                                                    JSONObject jSONObject = new JSONObject(FilesKt.readText(file7, charset));
                                                    String strOptString = jSONObject.optString("mode");
                                                    strOptString.getClass();
                                                    String string = StringsKt.trim(strOptString).toString();
                                                    vivoZaloAudioPersistedState2 = vivoZaloAudioPersistedState4;
                                                    try {
                                                        if (jSONObject.optInt("schema", 0) == 1 && jSONObject.optBoolean("verified", false) && ArraysKt.toSet(new String[]{"apply", "revert"}).contains(string)) {
                                                            File file8 = new File(file5, "vivo.zalo_audio.finalized.json");
                                                            if (Files.isRegularFile(file8.toPath(), linkOption)) {
                                                                long length4 = file8.length();
                                                                if (j > length4 || length4 >= 4097) {
                                                                    file = null;
                                                                } else {
                                                                    file = file8;
                                                                }
                                                            } else {
                                                                file = null;
                                                            }
                                                            JSONObject jSONObject2 = file != null ? new JSONObject(FilesKt.readText(file, charset)) : null;
                                                            if (!jSONObject.optBoolean(str, false)) {
                                                                if (jSONObject2 != null && jSONObject2.optInt("schema", 0) == 1) {
                                                                    String strOptString2 = jSONObject2.optString("mode");
                                                                    strOptString2.getClass();
                                                                    if (Intrinsics.areEqual(StringsKt.trim(strOptString2).toString(), string) && jSONObject2.optBoolean(str, false)) {
                                                                    }
                                                                }
                                                            }
                                                            if (!file8.isFile()) {
                                                                file8 = null;
                                                            }
                                                            str = str;
                                                            try {
                                                                long jMax = Math.max(file8 != null ? file8.lastModified() : 0L, Math.max(file7.lastModified(), file6.lastModified()));
                                                                objCreateFailure2 = new Pair(Long.valueOf(jMax), new VivoZaloAudioPersistedState(Intrinsics.areEqual(string, "apply"), string, "", jMax, null));
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                objCreateFailure2 = ResultKt.createFailure(th);
                                                            }
                                                            if (objCreateFailure2 instanceof Result.Failure) {
                                                                objCreateFailure2 = null;
                                                            }
                                                            pair = (Pair) objCreateFailure2;
                                                            if (pair != null) {
                                                                number = (Number) pair.first;
                                                                if (number.longValue() > jLongValue) {
                                                                    jLongValue = number.longValue();
                                                                    vivoZaloAudioPersistedState4 = (VivoZaloAudioPersistedState) pair.second;
                                                                    str = str;
                                                                    it2 = it;
                                                                }
                                                            }
                                                            str = str;
                                                            it2 = it;
                                                            vivoZaloAudioPersistedState4 = vivoZaloAudioPersistedState2;
                                                        }
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        str = str;
                                                    }
                                                } else {
                                                    vivoZaloAudioPersistedState2 = vivoZaloAudioPersistedState4;
                                                }
                                                objCreateFailure2 = null;
                                            } catch (Throwable th5) {
                                                th = th5;
                                                str = str;
                                                vivoZaloAudioPersistedState2 = vivoZaloAudioPersistedState4;
                                                objCreateFailure2 = ResultKt.createFailure(th);
                                                if (objCreateFailure2 instanceof Result.Failure) {
                                                    objCreateFailure2 = null;
                                                }
                                                pair = (Pair) objCreateFailure2;
                                                if (pair != null) {
                                                    number = (Number) pair.first;
                                                    if (number.longValue() > jLongValue) {
                                                        jLongValue = number.longValue();
                                                        vivoZaloAudioPersistedState4 = (VivoZaloAudioPersistedState) pair.second;
                                                        str = str;
                                                        it2 = it;
                                                    }
                                                }
                                                str = str;
                                                it2 = it;
                                                vivoZaloAudioPersistedState4 = vivoZaloAudioPersistedState2;
                                            }
                                        } catch (Throwable th6) {
                                            th = th6;
                                            it = it2;
                                        }
                                        if (objCreateFailure2 instanceof Result.Failure) {
                                            objCreateFailure2 = null;
                                        }
                                        pair = (Pair) objCreateFailure2;
                                        if (pair != null) {
                                            number = (Number) pair.first;
                                            if (number.longValue() > jLongValue) {
                                                jLongValue = number.longValue();
                                                vivoZaloAudioPersistedState4 = (VivoZaloAudioPersistedState) pair.second;
                                                str = str;
                                                it2 = it;
                                            }
                                        }
                                        str = str;
                                        it2 = it;
                                        vivoZaloAudioPersistedState4 = vivoZaloAudioPersistedState2;
                                    }
                                }
                            }
                        }
                        it = it2;
                        str = str;
                        vivoZaloAudioPersistedState2 = vivoZaloAudioPersistedState4;
                        str = str;
                        it2 = it;
                        vivoZaloAudioPersistedState4 = vivoZaloAudioPersistedState2;
                    }
                    vivoZaloAudioPersistedState = vivoZaloAudioPersistedState4;
                } else {
                    vivoZaloAudioPersistedState = null;
                }
            } else if (file3 == null) {
                vivoZaloAudioPersistedState = null;
            } else {
                vivoZaloAudioPersistedState = null;
            }
            this.persistedZaloState = vivoZaloAudioPersistedState;
            this.persistedZaloLoaded = true;
        }
        return this.persistedZaloState;
    }

    public final VivoZaloAudioPersistedState persistZaloAudioStatusToDisk(boolean z, String str, String str2, Integer num, VivoZaloAudioFixResult vivoZaloAudioFixResult) {
        String strM = ErrorCode$EnumUnboxingLocalUtility.m(str2, str2);
        int iIntValue = num.intValue();
        Boolean boolValueOf = Boolean.valueOf(z);
        strM.getClass();
        ProbedZaloAudio probedZaloAudio = new ProbedZaloAudio();
        probedZaloAudio.romVersion = strM;
        probedZaloAudio.bootCount = iIntValue;
        probedZaloAudio.optimized = boolValueOf;
        VarHandle.storeStoreFence();
        this.probedZaloAudio = probedZaloAudio;
        VivoZaloAudioPersistedState vivoZaloAudioPersistedState = new VivoZaloAudioPersistedState(z, str, strM, System.currentTimeMillis(), vivoZaloAudioFixResult);
        this.persistedZaloState = vivoZaloAudioPersistedState;
        this.persistedZaloLoaded = true;
        try {
            Set set = VivoZaloAudioFix.TIER_A_DEVICE_IDS;
            VivoZaloAudioFix.writePersistedState(this.noBackupFilesDir, vivoZaloAudioPersistedState);
            return vivoZaloAudioPersistedState;
        } catch (Throwable th) {
            ResultKt.createFailure(th);
            return vivoZaloAudioPersistedState;
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:184:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:185:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:187:0x02ed A[EDGE_INSN: B:187:0x02ed->B:210:0x0351 BREAK  A[LOOP:2: B:189:0x02fb->B:516:0x02fb]] */
    /* JADX WARN: Code duplicated, block: B:188:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:191:0x0301  */
    /* JADX WARN: Code duplicated, block: B:212:0x035d  */
    /* JADX WARN: Code duplicated, block: B:214:0x0363  */
    /* JADX WARN: Code duplicated, block: B:219:0x036e  */
    /* JADX WARN: Code duplicated, block: B:222:0x0377  */
    /* JADX WARN: Code duplicated, block: B:223:0x0381  */
    /* JADX WARN: Code duplicated, block: B:241:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:247:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:250:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:252:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:254:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:257:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:259:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:260:0x03df  */
    /* JADX WARN: Code duplicated, block: B:263:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:265:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:266:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:269:0x03fc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:271:0x0400  */
    /* JADX WARN: Code duplicated, block: B:274:0x0407 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:282:0x0417  */
    /* JADX WARN: Code duplicated, block: B:285:0x0425  */
    /* JADX WARN: Code duplicated, block: B:289:0x042f  */
    /* JADX WARN: Code duplicated, block: B:291:0x0432  */
    /* JADX WARN: Code duplicated, block: B:292:0x0435  */
    /* JADX WARN: Code duplicated, block: B:299:0x044b  */
    /* JADX WARN: Code duplicated, block: B:301:0x044f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:311:0x046a  */
    /* JADX WARN: Code duplicated, block: B:314:0x0471  */
    /* JADX WARN: Code duplicated, block: B:316:0x0477  */
    /* JADX WARN: Code duplicated, block: B:317:0x047f  */
    /* JADX WARN: Code duplicated, block: B:318:0x0481  */
    /* JADX WARN: Code duplicated, block: B:326:0x0496  */
    /* JADX WARN: Code duplicated, block: B:328:0x049a  */
    /* JADX WARN: Code duplicated, block: B:329:0x049f  */
    /* JADX WARN: Code duplicated, block: B:332:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:351:0x052b  */
    /* JADX WARN: Code duplicated, block: B:354:0x0544  */
    /* JADX WARN: Code duplicated, block: B:358:0x054e  */
    /* JADX WARN: Code duplicated, block: B:365:0x0563  */
    /* JADX WARN: Code duplicated, block: B:367:0x0567  */
    /* JADX WARN: Code duplicated, block: B:369:0x0571  */
    /* JADX WARN: Code duplicated, block: B:372:0x057e  */
    /* JADX WARN: Code duplicated, block: B:374:0x0582  */
    /* JADX WARN: Code duplicated, block: B:384:0x059d A[EDGE_INSN: B:384:0x059d->B:404:0x061f BREAK  A[LOOP:0: B:386:0x05b0->B:497:0x05b0]] */
    /* JADX WARN: Code duplicated, block: B:385:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:388:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:406:0x0625  */
    /* JADX WARN: Code duplicated, block: B:412:0x063b  */
    /* JADX WARN: Code duplicated, block: B:427:0x067b  */
    /* JADX WARN: Code duplicated, block: B:430:0x0689  */
    /* JADX WARN: Code duplicated, block: B:431:0x068c  */
    /* JADX WARN: Code duplicated, block: B:434:0x0694  */
    /* JADX WARN: Code duplicated, block: B:435:0x0697  */
    /* JADX WARN: Code duplicated, block: B:438:0x069f  */
    /* JADX WARN: Code duplicated, block: B:440:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:443:0x06b5  */
    /* JADX WARN: Code duplicated, block: B:444:0x06b8  */
    /* JADX WARN: Code duplicated, block: B:485:0x0590 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:493:0x059d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:494:0x05d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:498:0x05b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:502:0x0523 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:503:0x04d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:507:0x04af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:511:0x031c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:512:0x02ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:517:0x02fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x010e  */
    public final ReconcileOutcome reconcile(FlowEnvironment flowEnvironment) {
        boolean z;
        int rfAppliedRev;
        boolean hasRfOriginRecord;
        boolean userRevertedToStock;
        boolean z2;
        String strDefaultMarketFor;
        String strDefaultMarketFor2;
        boolean z3;
        boolean z4;
        boolean z5;
        Boolean bool;
        String str;
        Object objCreateFailure;
        String str2;
        String str3;
        Iterator it;
        File file;
        long length;
        Object objCreateFailure2;
        boolean zOptBoolean;
        RfMode rfMode;
        boolean z6;
        RfMode rfMode2;
        String rfCommittedRawMode;
        long j;
        ReversibleFlowSession reversibleFlowSession;
        CnCameraMode cnCameraMode;
        boolean z7;
        CnCameraMode cnCameraMode2;
        RfMode rfMode3;
        boolean z8;
        ZaloAudioMode zaloAudioMode;
        ZaloAudioMode zaloAudioMode2;
        int boundedInt;
        boolean z9;
        Object obj;
        boolean z10;
        ReversibleFlowSession reversibleFlowSession2;
        boolean zResolveRfNoRebootRequired;
        String str4;
        boolean z11;
        boolean z12;
        Snapshot snapshotCurrentSnapshot;
        MutableSnapshot mutableSnapshot;
        MutableSnapshot mutableSnapshotTakeNestedMutableSnapshot;
        File file2;
        ZaloAudioMode zaloAudioMode3;
        ZaloAudioMode zaloAudioMode4;
        ZaloAudioMode zaloAudioMode5;
        Iterator it2;
        File file3;
        long length2;
        Object objCreateFailure3;
        ZaloAudioMode zaloAudioModeM670fromWire;
        File file4;
        boolean z13;
        Iterator it3;
        CnCameraMode cnCameraModeFromWire;
        File file5;
        long length3;
        Object objCreateFailure4;
        File file6;
        String jsonModeRaw;
        RfMode rfModeM669fromWire;
        List listSupportedRfModes;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        Object next;
        Object objCreateFailure5;
        Object obj2;
        Object objCreateFailure6;
        boolean z19;
        Object objCreateFailure7;
        int iOptInt;
        boolean z20 = flowEnvironment.canReplaceRom;
        boolean z21 = flowEnvironment.isHomeScreen;
        boolean z22 = flowEnvironment.jobProgressedContext;
        RomProfile romProfile = flowEnvironment.profile;
        DeviceInfo deviceInfo = flowEnvironment.device;
        File file7 = flowEnvironment.activeJob;
        boolean zIsVivo = deviceInfo.isVivo();
        boolean z23 = deviceInfo.vivoCnCameraInstalled;
        Boolean bool2 = deviceInfo.vivoZaloAudioOptimized;
        String str5 = deviceInfo.version;
        File file8 = this.filesDir;
        if (zIsVivo) {
            VivoNvBackup vivoNvBackup = VivoNvBackup.INSTANCE;
            String strM = ErrorCode$EnumUnboxingLocalUtility.m(str5, str5);
            try {
                objCreateFailure6 = file8.listFiles(new VivoNvBackup$$ExternalSyntheticLambda0((byte) 2));
            } catch (Throwable th) {
                objCreateFailure6 = ResultKt.createFailure(th);
            }
            if (objCreateFailure6 instanceof Result.Failure) {
                objCreateFailure6 = null;
            }
            File[] fileArr = (File[]) objCreateFailure6;
            if (fileArr == null) {
                rfAppliedRev = 0;
            } else {
                int length4 = fileArr.length;
                int i = 0;
                int i2 = 0;
                while (i < length4) {
                    File file9 = fileArr[i];
                    int i3 = i;
                    try {
                        file9.getClass();
                        z19 = z22;
                        try {
                            JSONObject jSONObject = new JSONObject(FilesKt.readText(file9, Charsets.UTF_8));
                            String strOptString = jSONObject.optString("romVersion");
                            strOptString.getClass();
                            String string = StringsKt.trim(strOptString).toString();
                            if ((string.length() > 0 && strM.length() > 0 && !string.equalsIgnoreCase(strM)) || jSONObject.optInt("aiLoop", 0) < 1 || (iOptInt = jSONObject.optInt("rfAppliedRev", 0)) < 0) {
                                iOptInt = 0;
                            }
                            objCreateFailure7 = Integer.valueOf(iOptInt);
                        } catch (Throwable th2) {
                            th = th2;
                            objCreateFailure7 = ResultKt.createFailure(th);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        z19 = z22;
                    }
                    if (objCreateFailure7 instanceof Result.Failure) {
                        objCreateFailure7 = 0;
                    }
                    int iIntValue = ((Number) objCreateFailure7).intValue();
                    if (iIntValue > i2) {
                        i2 = iIntValue;
                    }
                    i = i3 + 1;
                    z22 = z19;
                }
                rfAppliedRev = i2;
            }
            z = z22;
        } else {
            z20 = z20;
            z21 = z21;
            z = z22;
            rfAppliedRev = getRfAppliedRev();
        }
        if (deviceInfo.isVivo()) {
            VivoNvBackup vivoNvBackup2 = VivoNvBackup.INSTANCE;
            try {
                File[] fileArrListFiles = file8.listFiles(new VivoNvBackup$$ExternalSyntheticLambda0((byte) 3));
                try {
                    if (fileArrListFiles != null) {
                        boolean z24 = (fileArrListFiles.length == 0) ^ true;
                        objCreateFailure5 = Boolean.valueOf(z24);
                        obj2 = Boolean.FALSE;
                        if (objCreateFailure5 instanceof Result.Failure) {
                            objCreateFailure5 = obj2;
                        }
                        hasRfOriginRecord = ((Boolean) objCreateFailure5).booleanValue();
                    }
                    objCreateFailure5 = Boolean.valueOf(z24);
                } catch (Throwable th4) {
                    th = th4;
                    objCreateFailure5 = ResultKt.createFailure(th);
                }
            } catch (Throwable th5) {
                th = th5;
            }
            obj2 = Boolean.FALSE;
            if (objCreateFailure5 instanceof Result.Failure) {
                objCreateFailure5 = obj2;
            }
            hasRfOriginRecord = ((Boolean) objCreateFailure5).booleanValue();
        } else {
            hasRfOriginRecord = getHasRfOriginRecord();
        }
        boolean z25 = hasRfOriginRecord;
        if (deviceInfo.isVivo()) {
            VivoNvBackup vivoNvBackup3 = VivoNvBackup.INSTANCE;
            userRevertedToStock = VivoNvBackup.isVivoRfUserRevertedToStock(file8);
        } else {
            userRevertedToStock = getUserRevertedToStock();
        }
        boolean z26 = userRevertedToStock;
        String strExcludedMarketFor = SimUpgrade.excludedMarketFor(deviceInfo, romProfile);
        String str6 = romProfile.deviceId;
        if (romProfile.isVivo() && flowEnvironment.readDiskTargetOem) {
            String targetOem = file7 != null ? SimUpgrade.readTargetOem(file7) : null;
            Map map = VivoMarketSelection.LABELS;
            String string2 = targetOem != null ? StringsKt.trim(targetOem).toString() : null;
            if (string2 == null) {
                string2 = "";
            }
            if (EnginePackageKt.isValidVivoTargetOem(string2, romProfile.getVivoDirection(), str6)) {
                Iterator it4 = VivoMarketSelection.marketsFor(romProfile).entrySet().iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        z2 = z26;
                        next = null;
                        break;
                    }
                    next = it4.next();
                    z2 = z26;
                    if (Intrinsics.areEqual(((Map.Entry) next).getValue(), string2)) {
                        break;
                    }
                    z26 = z2;
                }
                Map.Entry entry = (Map.Entry) next;
                strDefaultMarketFor = entry != null ? (String) entry.getKey() : null;
                if (strDefaultMarketFor == null) {
                    Map map2 = VivoMarketSelection.LABELS;
                    strDefaultMarketFor = VivoMarketSelection.defaultMarketFor(romProfile, strExcludedMarketFor);
                }
            } else {
                z2 = z26;
            }
            if (strDefaultMarketFor == null) {
                Map map3 = VivoMarketSelection.LABELS;
                strDefaultMarketFor = VivoMarketSelection.defaultMarketFor(romProfile, strExcludedMarketFor);
            }
        } else {
            z2 = z26;
            strDefaultMarketFor = getUi().targetMarket;
        }
        Map map4 = VivoMarketSelection.LABELS;
        Pair pairResolve = VivoMarketSelection.resolve(romProfile, strDefaultMarketFor, strExcludedMarketFor);
        if (pairResolve == null || (strDefaultMarketFor2 = (String) pairResolve.first) == null) {
            strDefaultMarketFor2 = VivoMarketSelection.defaultMarketFor(romProfile, strExcludedMarketFor);
        }
        String str7 = strDefaultMarketFor2;
        String str8 = pairResolve != null ? (String) pairResolve.second : null;
        String str9 = str8 == null ? "" : str8;
        if (deviceInfo.isVivo() && file7 == null && z21 && romProfile.getVivoRfUpgrade() && z20) {
            if (!SimUpgrade.isDeepGnssFlow(romProfile)) {
                if (!getUi().rfMode.isDeepExplicit()) {
                    VivoNvBackup vivoNvBackup4 = VivoNvBackup.INSTANCE;
                    if (VivoNvBackup.isVivoRfOptimizedOnDevice(deviceInfo, rfAppliedRev, z25)) {
                    }
                }
                z3 = false;
            }
            z3 = true;
        } else {
            z3 = false;
        }
        boolean z27 = deviceInfo.isVivo() && file7 == null && z21 && !flowEnvironment.explicitProfileChoice && romProfile.getVivoZaloAudio() && Intrinsics.areEqual(bool2, Boolean.TRUE) && z20;
        if (file7 != null) {
            z4 = z27;
            z5 = z3;
            bool = bool2;
            str = str5;
            Iterator it5 = UnsignedKt.listOf((Object[]) new Pair[]{new Pair("vivo.rf_upgrade.ok", "bomVariant"), new Pair("vivo.rf_upgrade.finalized.json", "bomVariant"), new Pair("vivo.postfix.ok", "rfUpgradeBomVariant"), new Pair("vivo.postfix.ok", "rfBomVariant")}).iterator();
            while (true) {
                if (it5.hasNext()) {
                    Pair pair = (Pair) it5.next();
                    String str10 = (String) pair.first;
                    String str11 = (String) pair.second;
                    File file10 = new File(file7, str10);
                    if (Files.isRegularFile(file10.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                        long length5 = file10.length();
                        if (1 <= length5 && length5 < 8193) {
                            try {
                                String strOptString2 = new JSONObject(FilesKt.readText(file10, Charsets.UTF_8)).optString(str11);
                                strOptString2.getClass();
                                objCreateFailure = StringsKt.trim(strOptString2).toString();
                            } catch (Throwable th6) {
                                objCreateFailure = ResultKt.createFailure(th6);
                            }
                            if (objCreateFailure instanceof Result.Failure) {
                                objCreateFailure = null;
                            }
                            str2 = (String) objCreateFailure;
                            if (str2 != null && !StringsKt.isBlank(str2) && !str2.equals("unknown") && !str2.equals("na")) {
                                break;
                            }
                        }
                    }
                }
            }
            if (str2 == null) {
                str3 = "";
            } else {
                str3 = str2;
            }
            if (file7 == null) {
                it = UnsignedKt.listOf((Object[]) new String[]{"vivo.rf_upgrade.ok", "vivo.rf_upgrade.finalized.json"}).iterator();
                while (true) {
                    if (it.hasNext()) {
                        zOptBoolean = false;
                        break;
                    }
                    file = new File(file7, (String) it.next());
                    if (Files.isRegularFile(file.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                        length = file.length();
                        if (1 <= length && length < 8193) {
                            try {
                                objCreateFailure2 = new JSONObject(FilesKt.readText(file, Charsets.UTF_8));
                            } catch (Throwable th7) {
                                objCreateFailure2 = ResultKt.createFailure(th7);
                            }
                            if (objCreateFailure2 instanceof Result.Failure) {
                                objCreateFailure2 = null;
                            }
                            JSONObject jSONObject2 = (JSONObject) objCreateFailure2;
                            if (jSONObject2 != null && jSONObject2.has("n41FallbackApplied")) {
                                zOptBoolean = jSONObject2.optBoolean("n41FallbackApplied", false);
                                break;
                            }
                        }
                    }
                }
            } else {
                zOptBoolean = false;
                break;
            }
            rfMode = getUi().rfMode;
            if (romProfile.getVivoRfUpgrade()) {
                rfCommittedRawMode = SimUpgrade.readRfCommittedRawMode(file7);
                if (rfCommittedRawMode == null) {
                    rfCommittedRawMode = "";
                }
                if (file7 != null || SimUpgrade.isFinishedJob(file7)) {
                    file6 = null;
                } else {
                    file6 = file7;
                }
                ReversibleFlowSession$Companion$WireLockSpec reversibleFlowSession$Companion$WireLockSpec = RF_LOCK_SPEC;
                jsonModeRaw = SimUpgrade.readJsonModeRaw(file6, reversibleFlowSession$Companion$WireLockSpec);
                if (jsonModeRaw != null) {
                    RfMode.Companion.getClass();
                    rfModeM669fromWire = SimUpgrade.m669fromWire(jsonModeRaw);
                } else {
                    rfModeM669fromWire = null;
                }
                if ((file6 == null && ((!SimUpgrade.canMutateWire(file6, reversibleFlowSession$Companion$WireLockSpec) || z) && rfModeM669fromWire != null)) || (rfModeM669fromWire != null && rfMode == RfMode.Vn && rfModeM669fromWire.isDeepExplicit())) {
                }
                listSupportedRfModes = SimUpgrade.supportedRfModes(romProfile, flowEnvironment.otaB28Models);
                if (rfMode == RfMode.ApplyRecipe || !flowEnvironment.hasPendingRfRecipe) {
                    z14 = false;
                } else {
                    z14 = true;
                }
                if (rfMode == RfMode.Revert || !SimUpgrade.isDeepGnssFlow(romProfile)) {
                    z15 = false;
                } else {
                    z15 = true;
                }
                if (rfMode.isDeepExplicit()) {
                    VivoNvBackup vivoNvBackup5 = VivoNvBackup.INSTANCE;
                    if (VivoNvBackup.isVivoRfOptimizedOnDevice(deviceInfo, rfAppliedRev, z25)) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                } else {
                    z16 = false;
                }
                if (rfMode == RfMode.Roam) {
                    VivoNvBackup vivoNvBackup6 = VivoNvBackup.INSTANCE;
                    if (VivoNvBackup.isVivoRfDoctorTierADevice(str6, "", "", "")) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                } else {
                    z17 = false;
                }
                if (rfMode == RfMode.DeepReoptimize) {
                    VivoNvBackup vivoNvBackup7 = VivoNvBackup.INSTANCE;
                    z6 = z25;
                    boolean z28 = VivoNvBackup.isVivoRfDoctorTierADevice(str6, deviceInfo.modelCode, deviceInfo.projectId, str);
                    if (rfModeM669fromWire == null && rfMode == rfModeM669fromWire) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    if (!listSupportedRfModes.contains(rfMode) && !z14 && !z15 && !z16 && !z17 && !z28 && !z18) {
                        rfMode = RfMode.Vn;
                    }
                    rfMode2 = rfMode;
                } else {
                    z6 = z25;
                }
                if (rfModeM669fromWire == null) {
                    z18 = false;
                } else {
                    z18 = false;
                }
                if (!listSupportedRfModes.contains(rfMode)) {
                    rfMode = RfMode.Vn;
                }
                rfMode2 = rfMode;
            } else {
                z6 = z25;
                rfMode2 = rfMode;
                rfCommittedRawMode = "";
            }
            if (romProfile.getVivoCnCamera()) {
                if (file7 != null || SimUpgrade.isFinishedJob(file7)) {
                    file4 = null;
                } else {
                    file4 = file7;
                }
                if (z23) {
                    cnCameraMode = CnCameraMode.Rollback;
                } else {
                    cnCameraMode = CnCameraMode.Install;
                }
                ReversibleFlowSession$Companion$WireLockSpec reversibleFlowSession$Companion$WireLockSpec2 = CN_CAMERA_LOCK_SPEC;
                if (file4 != null || (SimUpgrade.canMutateWire(file4, reversibleFlowSession$Companion$WireLockSpec2) && !z)) {
                    if (flowEnvironment.cnCameraRollbackOnlyPaused || !z23) {
                        reversibleFlowSession = this;
                        if (reversibleFlowSession.explicitCnCameraChoice) {
                            cnCameraMode = reversibleFlowSession.getUi().cnCameraMode;
                            z7 = false;
                        } else if (file4 == null && SimUpgrade.canMutateWire(file4, reversibleFlowSession$Companion$WireLockSpec2) && SimUpgrade.readCnCameraMode(file4) != cnCameraMode) {
                            try {
                                SimUpgrade.writeCnCameraMode(file4, cnCameraMode);
                                z13 = true;
                            } catch (Throwable th8) {
                                ResultKt.createFailure(th8);
                                z13 = false;
                            }
                        } else {
                            z13 = false;
                        }
                    } else {
                        if (file4 == null || !SimUpgrade.canMutateWire(file4, reversibleFlowSession$Companion$WireLockSpec2)) {
                            z13 = false;
                        } else {
                            CnCameraMode cnCameraMode3 = SimUpgrade.readCnCameraMode(file4);
                            CnCameraMode cnCameraMode4 = CnCameraMode.Rollback;
                            if (cnCameraMode3 != cnCameraMode4) {
                                try {
                                    SimUpgrade.writeCnCameraMode(file4, cnCameraMode4);
                                    z13 = true;
                                } catch (Throwable th9) {
                                    ResultKt.createFailure(th9);
                                    z13 = false;
                                }
                            } else {
                                z13 = false;
                            }
                        }
                        cnCameraMode = CnCameraMode.Rollback;
                        reversibleFlowSession = this;
                    }
                    z7 = z13;
                } else {
                    cnCameraMode = SimUpgrade.readCnCameraMode(file4);
                    z7 = false;
                    reversibleFlowSession = this;
                }
                if (file7 == null) {
                    it3 = UnsignedKt.listOf((Object[]) new String[]{"vivo.cn_camera.ok", "vivo.cn_camera.finalized.json"}).iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            j = 4097;
                            cnCameraModeFromWire = null;
                            break;
                        }
                        j = 4097;
                        file5 = new File(file7, (String) it3.next());
                        if (Files.isRegularFile(file5.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                            length3 = file5.length();
                            if (1 <= length3 && length3 < 4097) {
                                try {
                                    String strOptString3 = new JSONObject(FilesKt.readText(file5, Charsets.UTF_8)).optString("mode");
                                    strOptString3.getClass();
                                    objCreateFailure4 = StringsKt.trim(strOptString3).toString();
                                } catch (Throwable th10) {
                                    objCreateFailure4 = ResultKt.createFailure(th10);
                                }
                                if (objCreateFailure4 instanceof Result.Failure) {
                                    objCreateFailure4 = null;
                                }
                                String str12 = (String) objCreateFailure4;
                                if (CollectionsKt.contains(ArraysKt.toSet(new String[]{"install", "rollback"}), str12)) {
                                    CnCameraMode.Companion.getClass();
                                    cnCameraModeFromWire = SimUpgrade.fromWire(str12);
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    cnCameraModeFromWire = null;
                    j = 4097;
                }
                cnCameraMode2 = cnCameraModeFromWire;
            } else {
                j = 4097;
                reversibleFlowSession = this;
                reversibleFlowSession.explicitCnCameraChoice = false;
                cnCameraMode = reversibleFlowSession.getUi().cnCameraMode;
                z7 = false;
                cnCameraMode2 = null;
            }
            CnCameraMode cnCameraMode5 = cnCameraMode;
            if (romProfile.getVivoZaloAudio()) {
                if (file7 != null || SimUpgrade.isFinishedJob(file7)) {
                    file2 = null;
                } else {
                    file2 = file7;
                }
                ReversibleFlowSession$Companion$WireLockSpec reversibleFlowSession$Companion$WireLockSpec3 = ZALO_LOCK_SPEC;
                if (file2 == null && (!SimUpgrade.canMutateWire(file2, reversibleFlowSession$Companion$WireLockSpec3) || z)) {
                    zaloAudioMode = SimUpgrade.readZaloAudioMode(file2);
                    rfMode3 = rfMode2;
                } else if (reversibleFlowSession.explicitZaloChoice) {
                    zaloAudioMode5 = reversibleFlowSession.getUi().zaloAudioMode;
                    zaloAudioMode = ZaloAudioMode.Revert;
                    if (zaloAudioMode5 == zaloAudioMode) {
                        rfMode3 = rfMode2;
                        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
                        }
                    } else {
                        rfMode3 = rfMode2;
                    }
                    if (file2 != null && SimUpgrade.canMutateWire(file2, reversibleFlowSession$Companion$WireLockSpec3)) {
                        zaloAudioMode3 = SimUpgrade.readZaloAudioMode(file2);
                        zaloAudioMode4 = ZaloAudioMode.Apply;
                        if (zaloAudioMode3 != zaloAudioMode4) {
                            try {
                                SimUpgrade.writeZaloAudioMode(file2, zaloAudioMode4);
                            } catch (Throwable th11) {
                                ResultKt.createFailure(th11);
                            }
                        }
                    }
                    zaloAudioMode = ZaloAudioMode.Apply;
                } else {
                    rfMode3 = rfMode2;
                    if (file2 != null) {
                        zaloAudioMode3 = SimUpgrade.readZaloAudioMode(file2);
                        zaloAudioMode4 = ZaloAudioMode.Apply;
                        if (zaloAudioMode3 != zaloAudioMode4) {
                            SimUpgrade.writeZaloAudioMode(file2, zaloAudioMode4);
                        }
                    }
                    zaloAudioMode = ZaloAudioMode.Apply;
                }
                if (file7 == null) {
                    it2 = UnsignedKt.listOf((Object[]) new String[]{"vivo.zalo_audio.ok", "vivo.zalo_audio.finalized.json"}).iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            zaloAudioModeM670fromWire = null;
                            break;
                        }
                        file3 = new File(file7, (String) it2.next());
                        if (Files.isRegularFile(file3.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                            length2 = file3.length();
                            if (1 <= length2 && length2 < j) {
                                try {
                                    String strOptString4 = new JSONObject(FilesKt.readText(file3, Charsets.UTF_8)).optString("mode");
                                    strOptString4.getClass();
                                    objCreateFailure3 = StringsKt.trim(strOptString4).toString();
                                } catch (Throwable th12) {
                                    objCreateFailure3 = ResultKt.createFailure(th12);
                                }
                                if (objCreateFailure3 instanceof Result.Failure) {
                                    objCreateFailure3 = null;
                                }
                                String str13 = (String) objCreateFailure3;
                                if (CollectionsKt.contains(ArraysKt.toSet(new String[]{"apply", "revert"}), str13)) {
                                    ZaloAudioMode.Companion.getClass();
                                    zaloAudioModeM670fromWire = SimUpgrade.m670fromWire(str13);
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    zaloAudioModeM670fromWire = null;
                    break;
                }
                zaloAudioMode2 = zaloAudioModeM670fromWire;
                z8 = false;
            } else {
                rfMode3 = rfMode2;
                z8 = false;
                reversibleFlowSession.explicitZaloChoice = false;
                zaloAudioMode = ZaloAudioMode.Apply;
                zaloAudioMode2 = null;
            }
            ZaloAudioMode zaloAudioMode6 = zaloAudioMode;
            boundedInt = TuplesKt.readBoundedInt(file7);
            if (boundedInt >= 0 || flowEnvironment.bootCount <= boundedInt) {
                z9 = z8;
            } else {
                z9 = true;
            }
            if (romProfile.getVivoRfUpgrade() || SimUpgrade.isDeepGnssFlow(romProfile)) {
                obj = "revert";
                z10 = z7;
                reversibleFlowSession2 = reversibleFlowSession;
                zResolveRfNoRebootRequired = false;
            } else {
                SimUpgrade simUpgrade = RfMode.Companion;
                if (rfCommittedRawMode.equals("revert") || z9 || file7 == null || !SimUpgrade.isFinishedJob(file7)) {
                    obj = "revert";
                    z10 = z7;
                    reversibleFlowSession2 = reversibleFlowSession;
                    zResolveRfNoRebootRequired = false;
                } else {
                    PersistedVivoRfAiSummary persistedRfAiSummary = SimUpgrade.readPersistedRfAiSummary(file7);
                    if (persistedRfAiSummary != null) {
                        zResolveRfNoRebootRequired = persistedRfAiSummary.noRebootRequired;
                        obj = "revert";
                        z10 = z7;
                        reversibleFlowSession2 = reversibleFlowSession;
                    } else {
                        obj = "revert";
                        z10 = z7;
                        reversibleFlowSession2 = this;
                        zResolveRfNoRebootRequired = SimUpgrade.resolveRfNoRebootRequired(file7, romProfile, "", "", "", "", null, null);
                    }
                }
            }
            ReversibleFlowUi reversibleFlowUi = ReversibleFlowUi.Idle;
            SimUpgrade simUpgrade2 = RfMode.Companion;
            if (rfCommittedRawMode.equals(obj)) {
                str4 = "";
            } else {
                str4 = str3;
            }
            if (rfCommittedRawMode.equals(obj)) {
                z11 = false;
            } else {
                z11 = zOptBoolean;
            }
            if (rfCommittedRawMode.equals(obj)) {
                z12 = false;
            } else {
                z12 = zResolveRfNoRebootRequired;
            }
            ReversibleFlowUi reversibleFlowUiCreate$app = BundleKt.create$app(rfMode3, rfCommittedRawMode, str4, z11, z12, cnCameraMode5, cnCameraMode2, zaloAudioMode6, zaloAudioMode2, str7, str9);
            snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
            if (snapshotCurrentSnapshot instanceof MutableSnapshot) {
                mutableSnapshot = (MutableSnapshot) snapshotCurrentSnapshot;
            } else {
                mutableSnapshot = null;
            }
            if (mutableSnapshot != null || (mutableSnapshotTakeNestedMutableSnapshot = mutableSnapshot.takeNestedMutableSnapshot(null, null)) == null) {
                Util$$ExternalSyntheticLambda2.m$1("Cannot create a mutable snapshot of an read-only snapshot");
                return null;
            }
            try {
                Snapshot snapshotMakeCurrent = mutableSnapshotTakeNestedMutableSnapshot.makeCurrent();
                try {
                    reversibleFlowSession2.rfAppliedRev$delegate.setValue(Integer.valueOf(rfAppliedRev));
                    reversibleFlowSession2.hasRfOriginRecord$delegate.setValue(Boolean.valueOf(z6));
                    reversibleFlowSession2.userRevertedToStock$delegate.setValue(Boolean.valueOf(z2));
                    reversibleFlowSession2.setUi(reversibleFlowUiCreate$app);
                    Snapshot.restoreCurrent(snapshotMakeCurrent);
                    mutableSnapshotTakeNestedMutableSnapshot.apply().check();
                    mutableSnapshotTakeNestedMutableSnapshot.dispose();
                    ReconcileOutcome reconcileOutcome = new ReconcileOutcome();
                    reconcileOutcome.ui = reversibleFlowUiCreate$app;
                    reconcileOutcome.yieldFromRf = z5;
                    reconcileOutcome.yieldFromZalo = z4;
                    reconcileOutcome.invalidatePackageReady = z10;
                    VarHandle.storeStoreFence();
                    return reconcileOutcome;
                } catch (Throwable th13) {
                    Snapshot.restoreCurrent(snapshotMakeCurrent);
                    throw th13;
                }
            } catch (Throwable th14) {
                try {
                    throw th14;
                } catch (Throwable th15) {
                    mutableSnapshotTakeNestedMutableSnapshot.dispose();
                    throw th15;
                }
            }
        }
        z4 = z27;
        z5 = z3;
        bool = bool2;
        str = str5;
        str2 = null;
        if (str2 == null) {
            str3 = "";
        } else {
            str3 = str2;
        }
        if (file7 == null) {
            it = UnsignedKt.listOf((Object[]) new String[]{"vivo.rf_upgrade.ok", "vivo.rf_upgrade.finalized.json"}).iterator();
            while (true) {
                if (it.hasNext()) {
                    zOptBoolean = false;
                    break;
                }
                file = new File(file7, (String) it.next());
                if (Files.isRegularFile(file.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                    length = file.length();
                    if (1 <= length) {
                        continue;
                    }
                }
            }
        } else {
            zOptBoolean = false;
            break;
        }
        rfMode = getUi().rfMode;
        if (romProfile.getVivoRfUpgrade()) {
            rfCommittedRawMode = SimUpgrade.readRfCommittedRawMode(file7);
            if (rfCommittedRawMode == null) {
                rfCommittedRawMode = "";
            }
            if (file7 != null) {
                file6 = null;
            } else {
                file6 = null;
            }
            ReversibleFlowSession$Companion$WireLockSpec reversibleFlowSession$Companion$WireLockSpec4 = RF_LOCK_SPEC;
            jsonModeRaw = SimUpgrade.readJsonModeRaw(file6, reversibleFlowSession$Companion$WireLockSpec4);
            if (jsonModeRaw != null) {
                RfMode.Companion.getClass();
                rfModeM669fromWire = SimUpgrade.m669fromWire(jsonModeRaw);
            } else {
                rfModeM669fromWire = null;
            }
            rfMode = file6 == null ? rfModeM669fromWire : rfModeM669fromWire;
            listSupportedRfModes = SimUpgrade.supportedRfModes(romProfile, flowEnvironment.otaB28Models);
            if (rfMode == RfMode.ApplyRecipe) {
                z14 = false;
            } else {
                z14 = false;
            }
            if (rfMode == RfMode.Revert) {
                z15 = false;
            } else {
                z15 = false;
            }
            if (rfMode.isDeepExplicit()) {
                VivoNvBackup vivoNvBackup8 = VivoNvBackup.INSTANCE;
                if (VivoNvBackup.isVivoRfOptimizedOnDevice(deviceInfo, rfAppliedRev, z25)) {
                    z16 = true;
                } else {
                    z16 = false;
                }
            } else {
                z16 = false;
            }
            if (rfMode == RfMode.Roam) {
                VivoNvBackup vivoNvBackup9 = VivoNvBackup.INSTANCE;
                if (VivoNvBackup.isVivoRfDoctorTierADevice(str6, "", "", "")) {
                    z17 = true;
                } else {
                    z17 = false;
                }
            } else {
                z17 = false;
            }
            if (rfMode == RfMode.DeepReoptimize) {
                VivoNvBackup vivoNvBackup10 = VivoNvBackup.INSTANCE;
                z6 = z25;
                if (VivoNvBackup.isVivoRfDoctorTierADevice(str6, deviceInfo.modelCode, deviceInfo.projectId, str)) {
                }
                if (rfModeM669fromWire == null) {
                    z18 = false;
                } else {
                    z18 = false;
                }
                if (!listSupportedRfModes.contains(rfMode)) {
                    rfMode = RfMode.Vn;
                }
                rfMode2 = rfMode;
            } else {
                z6 = z25;
            }
            if (rfModeM669fromWire == null) {
                z18 = false;
            } else {
                z18 = false;
            }
            if (!listSupportedRfModes.contains(rfMode)) {
                rfMode = RfMode.Vn;
            }
            rfMode2 = rfMode;
        } else {
            z6 = z25;
            rfMode2 = rfMode;
            rfCommittedRawMode = "";
        }
        if (romProfile.getVivoCnCamera()) {
            if (file7 != null) {
                file4 = null;
            } else {
                file4 = null;
            }
            if (z23) {
                cnCameraMode = CnCameraMode.Rollback;
            } else {
                cnCameraMode = CnCameraMode.Install;
            }
            ReversibleFlowSession$Companion$WireLockSpec reversibleFlowSession$Companion$WireLockSpec5 = CN_CAMERA_LOCK_SPEC;
            if (file4 != null) {
                if (flowEnvironment.cnCameraRollbackOnlyPaused) {
                    reversibleFlowSession = this;
                    if (reversibleFlowSession.explicitCnCameraChoice) {
                        cnCameraMode = reversibleFlowSession.getUi().cnCameraMode;
                        z7 = false;
                    } else {
                        if (file4 == null) {
                            z13 = false;
                        } else {
                            z13 = false;
                        }
                        z7 = z13;
                    }
                } else {
                    reversibleFlowSession = this;
                    if (reversibleFlowSession.explicitCnCameraChoice) {
                        cnCameraMode = reversibleFlowSession.getUi().cnCameraMode;
                        z7 = false;
                    } else {
                        if (file4 == null) {
                            z13 = false;
                        } else {
                            z13 = false;
                        }
                        z7 = z13;
                    }
                }
            } else if (flowEnvironment.cnCameraRollbackOnlyPaused) {
                reversibleFlowSession = this;
                if (reversibleFlowSession.explicitCnCameraChoice) {
                    cnCameraMode = reversibleFlowSession.getUi().cnCameraMode;
                    z7 = false;
                } else {
                    if (file4 == null) {
                        z13 = false;
                    } else {
                        z13 = false;
                    }
                    z7 = z13;
                }
            } else {
                reversibleFlowSession = this;
                if (reversibleFlowSession.explicitCnCameraChoice) {
                    cnCameraMode = reversibleFlowSession.getUi().cnCameraMode;
                    z7 = false;
                } else {
                    if (file4 == null) {
                        z13 = false;
                    } else {
                        z13 = false;
                    }
                    z7 = z13;
                }
            }
            if (file7 == null) {
                it3 = UnsignedKt.listOf((Object[]) new String[]{"vivo.cn_camera.ok", "vivo.cn_camera.finalized.json"}).iterator();
                while (true) {
                    if (it3.hasNext()) {
                        j = 4097;
                        cnCameraModeFromWire = null;
                        break;
                    }
                    j = 4097;
                    file5 = new File(file7, (String) it3.next());
                    if (Files.isRegularFile(file5.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                        length3 = file5.length();
                        if (1 <= length3) {
                            continue;
                        }
                    }
                }
            } else {
                cnCameraModeFromWire = null;
                j = 4097;
            }
            cnCameraMode2 = cnCameraModeFromWire;
        } else {
            j = 4097;
            reversibleFlowSession = this;
            reversibleFlowSession.explicitCnCameraChoice = false;
            cnCameraMode = reversibleFlowSession.getUi().cnCameraMode;
            z7 = false;
            cnCameraMode2 = null;
        }
        CnCameraMode cnCameraMode6 = cnCameraMode;
        if (romProfile.getVivoZaloAudio()) {
            if (file7 != null) {
                file2 = null;
            } else {
                file2 = null;
            }
            ReversibleFlowSession$Companion$WireLockSpec reversibleFlowSession$Companion$WireLockSpec6 = ZALO_LOCK_SPEC;
            if (file2 == null) {
                if (reversibleFlowSession.explicitZaloChoice) {
                    zaloAudioMode5 = reversibleFlowSession.getUi().zaloAudioMode;
                    zaloAudioMode = ZaloAudioMode.Revert;
                    if (zaloAudioMode5 == zaloAudioMode) {
                        rfMode3 = rfMode2;
                        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
                        }
                    } else {
                        rfMode3 = rfMode2;
                    }
                    if (file2 != null) {
                        zaloAudioMode3 = SimUpgrade.readZaloAudioMode(file2);
                        zaloAudioMode4 = ZaloAudioMode.Apply;
                        if (zaloAudioMode3 != zaloAudioMode4) {
                            SimUpgrade.writeZaloAudioMode(file2, zaloAudioMode4);
                        }
                    }
                    zaloAudioMode = ZaloAudioMode.Apply;
                } else {
                    rfMode3 = rfMode2;
                    if (file2 != null) {
                        zaloAudioMode3 = SimUpgrade.readZaloAudioMode(file2);
                        zaloAudioMode4 = ZaloAudioMode.Apply;
                        if (zaloAudioMode3 != zaloAudioMode4) {
                            SimUpgrade.writeZaloAudioMode(file2, zaloAudioMode4);
                        }
                    }
                    zaloAudioMode = ZaloAudioMode.Apply;
                }
            } else if (reversibleFlowSession.explicitZaloChoice) {
                zaloAudioMode5 = reversibleFlowSession.getUi().zaloAudioMode;
                zaloAudioMode = ZaloAudioMode.Revert;
                if (zaloAudioMode5 == zaloAudioMode) {
                    rfMode3 = rfMode2;
                    if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    }
                } else {
                    rfMode3 = rfMode2;
                }
                if (file2 != null) {
                    zaloAudioMode3 = SimUpgrade.readZaloAudioMode(file2);
                    zaloAudioMode4 = ZaloAudioMode.Apply;
                    if (zaloAudioMode3 != zaloAudioMode4) {
                        SimUpgrade.writeZaloAudioMode(file2, zaloAudioMode4);
                    }
                }
                zaloAudioMode = ZaloAudioMode.Apply;
            } else {
                rfMode3 = rfMode2;
                if (file2 != null) {
                    zaloAudioMode3 = SimUpgrade.readZaloAudioMode(file2);
                    zaloAudioMode4 = ZaloAudioMode.Apply;
                    if (zaloAudioMode3 != zaloAudioMode4) {
                        SimUpgrade.writeZaloAudioMode(file2, zaloAudioMode4);
                    }
                }
                zaloAudioMode = ZaloAudioMode.Apply;
            }
            if (file7 == null) {
                it2 = UnsignedKt.listOf((Object[]) new String[]{"vivo.zalo_audio.ok", "vivo.zalo_audio.finalized.json"}).iterator();
                while (true) {
                    if (it2.hasNext()) {
                        zaloAudioModeM670fromWire = null;
                        break;
                    }
                    file3 = new File(file7, (String) it2.next());
                    if (Files.isRegularFile(file3.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                        length2 = file3.length();
                        if (1 <= length2) {
                            continue;
                        }
                    }
                }
            } else {
                zaloAudioModeM670fromWire = null;
                break;
            }
            zaloAudioMode2 = zaloAudioModeM670fromWire;
            z8 = false;
        } else {
            rfMode3 = rfMode2;
            z8 = false;
            reversibleFlowSession.explicitZaloChoice = false;
            zaloAudioMode = ZaloAudioMode.Apply;
            zaloAudioMode2 = null;
        }
        ZaloAudioMode zaloAudioMode7 = zaloAudioMode;
        boundedInt = TuplesKt.readBoundedInt(file7);
        if (boundedInt >= 0) {
            z9 = z8;
        } else {
            z9 = z8;
        }
        if (romProfile.getVivoRfUpgrade()) {
            obj = "revert";
            z10 = z7;
            reversibleFlowSession2 = reversibleFlowSession;
            zResolveRfNoRebootRequired = false;
        } else {
            obj = "revert";
            z10 = z7;
            reversibleFlowSession2 = reversibleFlowSession;
            zResolveRfNoRebootRequired = false;
        }
        ReversibleFlowUi reversibleFlowUi2 = ReversibleFlowUi.Idle;
        SimUpgrade simUpgrade3 = RfMode.Companion;
        if (rfCommittedRawMode.equals(obj)) {
            str4 = "";
        } else {
            str4 = str3;
        }
        if (rfCommittedRawMode.equals(obj)) {
            z11 = false;
        } else {
            z11 = zOptBoolean;
        }
        if (rfCommittedRawMode.equals(obj)) {
            z12 = false;
        } else {
            z12 = zResolveRfNoRebootRequired;
        }
        ReversibleFlowUi reversibleFlowUiCreate$app2 = BundleKt.create$app(rfMode3, rfCommittedRawMode, str4, z11, z12, cnCameraMode6, cnCameraMode2, zaloAudioMode7, zaloAudioMode2, str7, str9);
        snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
        if (snapshotCurrentSnapshot instanceof MutableSnapshot) {
            mutableSnapshot = (MutableSnapshot) snapshotCurrentSnapshot;
        } else {
            mutableSnapshot = null;
        }
        if (mutableSnapshot != null) {
        }
        Util$$ExternalSyntheticLambda2.m$1("Cannot create a mutable snapshot of an read-only snapshot");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b  */
    /* JADX WARN: Code duplicated, block: B:20:0x004f A[PHI: r1
      0x004f: PHI (r1v15 com.xuannguyen.cmtoppo.core.RfMode) = 
      (r1v14 com.xuannguyen.cmtoppo.core.RfMode)
      (r1v13 com.xuannguyen.cmtoppo.core.RfMode)
      (r1v12 com.xuannguyen.cmtoppo.core.RfMode)
      (r1v11 com.xuannguyen.cmtoppo.core.RfMode)
     binds: [B:34:0x007b, B:29:0x0068, B:24:0x0059, B:19:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x006b  */
    /* JADX WARN: Code duplicated, block: B:33:0x006f  */
    /* JADX WARN: Code duplicated, block: B:41:0x008d  */
    public final IntentTransition selectIntent(FlowIntent flowIntent, FlowEnvironment flowEnvironment) {
        MutableSnapshot mutableSnapshotTakeNestedMutableSnapshot;
        MutableSnapshot mutableSnapshotTakeNestedMutableSnapshot2;
        MutableSnapshot mutableSnapshotTakeNestedMutableSnapshot3;
        boolean vivoRfUpgrade;
        MutableSnapshot mutableSnapshotTakeNestedMutableSnapshot4;
        MutableSnapshot mutableSnapshotTakeNestedMutableSnapshot5;
        File file = flowEnvironment.activeJob;
        boolean z = flowEnvironment.canReplaceRom;
        DeviceInfo deviceInfo = flowEnvironment.device;
        RomProfile romProfile = flowEnvironment.profile;
        boolean z2 = flowIntent instanceof FlowIntent.RfWire;
        IntentTransition.Ignored ignored = IntentTransition.Ignored.INSTANCE;
        if (z2) {
            String str = ((FlowIntent.RfWire) flowIntent).rawMode;
            RfMode.Companion.getClass();
            RfMode rfModeM669fromWire = SimUpgrade.m669fromWire(str);
            if (rfModeM669fromWire != null && rfModeM669fromWire.isDeepExplicit() && z) {
                VivoNvBackup vivoNvBackup = VivoNvBackup.INSTANCE;
                if (!VivoNvBackup.isVivoRfOptimizedOnDevice(deviceInfo, getRfAppliedRev(), getHasRfOriginRecord())) {
                    vivoRfUpgrade = romProfile.getVivoRfUpgrade();
                    String str2 = romProfile.deviceId;
                    if (vivoRfUpgrade) {
                    }
                    return ignored;
                }
            } else {
                vivoRfUpgrade = romProfile.getVivoRfUpgrade();
                String str3 = romProfile.deviceId;
                if (vivoRfUpgrade || !z) {
                    return ignored;
                }
                RfMode rfMode = RfMode.ApplyRecipe;
                if ((rfModeM669fromWire == rfMode && flowEnvironment.hasPendingRfRecipe) || (rfModeM669fromWire == (rfMode = RfMode.Revert) && SimUpgrade.isDeepGnssFlow(romProfile))) {
                    rfModeM669fromWire = rfMode;
                } else {
                    rfMode = RfMode.Roam;
                    if (rfModeM669fromWire == rfMode) {
                        VivoNvBackup vivoNvBackup2 = VivoNvBackup.INSTANCE;
                        if (VivoNvBackup.isVivoRfDoctorTierADevice(str3, "", "", "")) {
                            rfModeM669fromWire = rfMode;
                        } else {
                            rfMode = RfMode.DeepReoptimize;
                            if (rfModeM669fromWire == rfMode) {
                                VivoNvBackup vivoNvBackup3 = VivoNvBackup.INSTANCE;
                                if (VivoNvBackup.isVivoRfDoctorTierADevice(str3, deviceInfo.modelCode, deviceInfo.projectId, deviceInfo.version)) {
                                    rfModeM669fromWire = rfMode;
                                }
                            }
                            List listSupportedRfModes = SimUpgrade.supportedRfModes(romProfile, flowEnvironment.otaB28Models);
                            if (rfModeM669fromWire != null || !listSupportedRfModes.contains(rfModeM669fromWire)) {
                                rfModeM669fromWire = RfMode.Vn;
                            }
                        }
                    } else {
                        rfMode = RfMode.DeepReoptimize;
                        if (rfModeM669fromWire == rfMode) {
                            VivoNvBackup vivoNvBackup4 = VivoNvBackup.INSTANCE;
                            if (VivoNvBackup.isVivoRfDoctorTierADevice(str3, deviceInfo.modelCode, deviceInfo.projectId, deviceInfo.version)) {
                                rfModeM669fromWire = rfMode;
                            }
                        }
                        List listSupportedRfModes2 = SimUpgrade.supportedRfModes(romProfile, flowEnvironment.otaB28Models);
                        if (rfModeM669fromWire != null) {
                            rfModeM669fromWire = RfMode.Vn;
                        } else {
                            rfModeM669fromWire = RfMode.Vn;
                        }
                    }
                }
            }
            if (romProfile.getVivoRfUpgrade() && file != null && SimUpgrade.isFinishedReselectableJob(file)) {
                Snapshot snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
                MutableSnapshot mutableSnapshot = snapshotCurrentSnapshot instanceof MutableSnapshot ? (MutableSnapshot) snapshotCurrentSnapshot : null;
                if (mutableSnapshot == null || (mutableSnapshotTakeNestedMutableSnapshot5 = mutableSnapshot.takeNestedMutableSnapshot(null, null)) == null) {
                    Util$$ExternalSyntheticLambda2.m$1("Cannot create a mutable snapshot of an read-only snapshot");
                    return null;
                }
                try {
                    Snapshot snapshotMakeCurrent = mutableSnapshotTakeNestedMutableSnapshot5.makeCurrent();
                    try {
                        this.stagedAcrossProfileSelect = true;
                        setUi(ReversibleFlowUi.withRf$default(getUi(), rfModeM669fromWire, 12));
                        Snapshot.restoreCurrent(snapshotMakeCurrent);
                        mutableSnapshotTakeNestedMutableSnapshot5.apply().check();
                        mutableSnapshotTakeNestedMutableSnapshot5.dispose();
                        IntentTransition.RequiresFreshProfileJob requiresFreshProfileJob = new IntentTransition.RequiresFreshProfileJob();
                        requiresFreshProfileJob.targetProfile = romProfile;
                        return requiresFreshProfileJob;
                    } catch (Throwable th) {
                        Snapshot.restoreCurrent(snapshotMakeCurrent);
                        throw th;
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        mutableSnapshotTakeNestedMutableSnapshot5.dispose();
                        throw th3;
                    }
                }
            }
            if (romProfile.getVivoRfUpgrade() && file != null && SimUpgrade.canMutateWire(file, RF_LOCK_SPEC)) {
                try {
                    SimUpgrade.writeRfMode(file, rfModeM669fromWire);
                } catch (Throwable th4) {
                    ResultKt.createFailure(th4);
                }
            }
            ReversibleFlowUi reversibleFlowUiWithRf$default = ReversibleFlowUi.withRf$default(getUi(), rfModeM669fromWire, 30);
            Snapshot snapshotCurrentSnapshot2 = SnapshotKt.currentSnapshot();
            MutableSnapshot mutableSnapshot2 = snapshotCurrentSnapshot2 instanceof MutableSnapshot ? (MutableSnapshot) snapshotCurrentSnapshot2 : null;
            if (mutableSnapshot2 == null || (mutableSnapshotTakeNestedMutableSnapshot4 = mutableSnapshot2.takeNestedMutableSnapshot(null, null)) == null) {
                Util$$ExternalSyntheticLambda2.m$1("Cannot create a mutable snapshot of an read-only snapshot");
                return null;
            }
            try {
                Snapshot snapshotMakeCurrent2 = mutableSnapshotTakeNestedMutableSnapshot4.makeCurrent();
                try {
                    setUi(reversibleFlowUiWithRf$default);
                    Snapshot.restoreCurrent(snapshotMakeCurrent2);
                    mutableSnapshotTakeNestedMutableSnapshot4.apply().check();
                    mutableSnapshotTakeNestedMutableSnapshot4.dispose();
                    return new IntentTransition.Applied(reversibleFlowUiWithRf$default, false, false);
                } catch (Throwable th5) {
                    Snapshot.restoreCurrent(snapshotMakeCurrent2);
                    throw th5;
                }
            } catch (Throwable th6) {
                try {
                    throw th6;
                } catch (Throwable th7) {
                    mutableSnapshotTakeNestedMutableSnapshot4.dispose();
                    throw th7;
                }
            }
        }
        if (flowIntent instanceof FlowIntent.CnCamera) {
            return applyCnCameraIntent(CnCameraMode.Rollback, flowEnvironment);
        }
        if (flowIntent instanceof FlowIntent.CnCameraWire) {
            SimUpgrade simUpgrade = CnCameraMode.Companion;
            String str4 = ((FlowIntent.CnCameraWire) flowIntent).rawMode;
            simUpgrade.getClass();
            CnCameraMode cnCameraModeFromWire = SimUpgrade.fromWire(str4);
            if (cnCameraModeFromWire != null) {
                return applyCnCameraIntent(cnCameraModeFromWire, flowEnvironment);
            }
        } else {
            boolean z3 = flowIntent instanceof FlowIntent.ZaloAudioRevert;
            Object objCreateFailure = Unit.INSTANCE;
            if (z3) {
                ZaloAudioMode zaloAudioMode = ((FlowIntent.ZaloAudioRevert) flowIntent).revert ? ZaloAudioMode.Revert : ZaloAudioMode.Apply;
                if (romProfile.getVivoZaloAudio() && z && (zaloAudioMode != ZaloAudioMode.Revert || Intrinsics.areEqual(deviceInfo.vivoZaloAudioOptimized, Boolean.TRUE))) {
                    if (file != null && SimUpgrade.isFinishedReselectableJob(file)) {
                        Snapshot snapshotCurrentSnapshot3 = SnapshotKt.currentSnapshot();
                        MutableSnapshot mutableSnapshot3 = snapshotCurrentSnapshot3 instanceof MutableSnapshot ? (MutableSnapshot) snapshotCurrentSnapshot3 : null;
                        if (mutableSnapshot3 == null || (mutableSnapshotTakeNestedMutableSnapshot3 = mutableSnapshot3.takeNestedMutableSnapshot(null, null)) == null) {
                            Util$$ExternalSyntheticLambda2.m$1("Cannot create a mutable snapshot of an read-only snapshot");
                            return null;
                        }
                        try {
                            Snapshot snapshotMakeCurrent3 = mutableSnapshotTakeNestedMutableSnapshot3.makeCurrent();
                            try {
                                this.explicitZaloChoice = true;
                                this.stagedAcrossProfileSelect = true;
                                setUi(getUi().withZaloAudio(zaloAudioMode, null));
                                Snapshot.restoreCurrent(snapshotMakeCurrent3);
                                mutableSnapshotTakeNestedMutableSnapshot3.apply().check();
                                mutableSnapshotTakeNestedMutableSnapshot3.dispose();
                                return new IntentTransition.RequiresFreshProfileJob(romProfile);
                            } catch (Throwable th8) {
                                Snapshot.restoreCurrent(snapshotMakeCurrent3);
                                throw th8;
                            }
                        } catch (Throwable th9) {
                            try {
                                throw th9;
                            } catch (Throwable th10) {
                                mutableSnapshotTakeNestedMutableSnapshot3.dispose();
                                throw th10;
                            }
                        }
                    }
                    this.explicitZaloChoice = true;
                    if (getUi().zaloAudioMode != zaloAudioMode || (file != null && SimUpgrade.readZaloAudioMode(file) != zaloAudioMode)) {
                        if (file != null) {
                            if (SimUpgrade.canMutateWire(file, ZALO_LOCK_SPEC)) {
                                try {
                                    SimUpgrade.writeZaloAudioMode(file, zaloAudioMode);
                                } catch (Throwable th11) {
                                    objCreateFailure = ResultKt.createFailure(th11);
                                }
                                Throwable thM691exceptionOrNullimpl = Result.m691exceptionOrNullimpl(objCreateFailure);
                                if (thM691exceptionOrNullimpl != null) {
                                    IntentTransition.Rejected rejected = new IntentTransition.Rejected();
                                    rejected.cause = thM691exceptionOrNullimpl;
                                    VarHandle.storeStoreFence();
                                    return rejected;
                                }
                            }
                        }
                        ReversibleFlowUi ui = getUi();
                        ReversibleFlowUi reversibleFlowUiWithZaloAudio = ui.withZaloAudio(zaloAudioMode, ui.committedZaloAudioMode);
                        Snapshot snapshotCurrentSnapshot4 = SnapshotKt.currentSnapshot();
                        MutableSnapshot mutableSnapshot4 = snapshotCurrentSnapshot4 instanceof MutableSnapshot ? (MutableSnapshot) snapshotCurrentSnapshot4 : null;
                        if (mutableSnapshot4 == null || (mutableSnapshotTakeNestedMutableSnapshot2 = mutableSnapshot4.takeNestedMutableSnapshot(null, null)) == null) {
                            Util$$ExternalSyntheticLambda2.m$1("Cannot create a mutable snapshot of an read-only snapshot");
                            return null;
                        }
                        try {
                            Snapshot snapshotMakeCurrent4 = mutableSnapshotTakeNestedMutableSnapshot2.makeCurrent();
                            try {
                                setUi(reversibleFlowUiWithZaloAudio);
                                Snapshot.restoreCurrent(snapshotMakeCurrent4);
                                mutableSnapshotTakeNestedMutableSnapshot2.apply().check();
                                mutableSnapshotTakeNestedMutableSnapshot2.dispose();
                                return new IntentTransition.Applied(reversibleFlowUiWithZaloAudio, file != null, true);
                            } catch (Throwable th12) {
                                Snapshot.restoreCurrent(snapshotMakeCurrent4);
                                throw th12;
                            }
                        } catch (Throwable th13) {
                            try {
                                throw th13;
                            } catch (Throwable th14) {
                                mutableSnapshotTakeNestedMutableSnapshot2.dispose();
                                throw th14;
                            }
                        }
                    }
                }
                return ignored;
            }
            if (!(flowIntent instanceof FlowIntent.TargetMarket)) {
                ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                return null;
            }
            String str5 = ((FlowIntent.TargetMarket) flowIntent).marketCode;
            if (romProfile.isVivo() && z) {
                String strExcludedMarketFor = SimUpgrade.excludedMarketFor(deviceInfo, romProfile);
                Map map = VivoMarketSelection.LABELS;
                Pair pairResolveStrict = VivoMarketSelection.resolveStrict(romProfile, str5, strExcludedMarketFor);
                if (pairResolveStrict != null) {
                    Object obj = pairResolveStrict.second;
                    if (file != null) {
                        if (SimUpgrade.canMutateWire(file, TARGET_OEM_LOCK_SPEC)) {
                            try {
                                SimUpgrade.writeTargetOem(file, (String) obj, VivoMarketSelection.marketsFor(romProfile));
                            } catch (Throwable th15) {
                                objCreateFailure = ResultKt.createFailure(th15);
                            }
                            Throwable thM691exceptionOrNullimpl2 = Result.m691exceptionOrNullimpl(objCreateFailure);
                            if (thM691exceptionOrNullimpl2 != null) {
                                IntentTransition.Rejected rejected2 = new IntentTransition.Rejected();
                                rejected2.cause = thM691exceptionOrNullimpl2;
                                VarHandle.storeStoreFence();
                                return rejected2;
                            }
                        }
                    }
                    ReversibleFlowUi reversibleFlowUiWithMarket = getUi().withMarket((String) pairResolveStrict.first, (String) obj);
                    Snapshot snapshotCurrentSnapshot5 = SnapshotKt.currentSnapshot();
                    MutableSnapshot mutableSnapshot5 = snapshotCurrentSnapshot5 instanceof MutableSnapshot ? (MutableSnapshot) snapshotCurrentSnapshot5 : null;
                    if (mutableSnapshot5 == null || (mutableSnapshotTakeNestedMutableSnapshot = mutableSnapshot5.takeNestedMutableSnapshot(null, null)) == null) {
                        Util$$ExternalSyntheticLambda2.m$1("Cannot create a mutable snapshot of an read-only snapshot");
                        return null;
                    }
                    try {
                        Snapshot snapshotMakeCurrent5 = mutableSnapshotTakeNestedMutableSnapshot.makeCurrent();
                        try {
                            setUi(reversibleFlowUiWithMarket);
                            Snapshot.restoreCurrent(snapshotMakeCurrent5);
                            mutableSnapshotTakeNestedMutableSnapshot.apply().check();
                            mutableSnapshotTakeNestedMutableSnapshot.dispose();
                            return new IntentTransition.Applied(reversibleFlowUiWithMarket, false, false);
                        } catch (Throwable th16) {
                            Snapshot.restoreCurrent(snapshotMakeCurrent5);
                            throw th16;
                        }
                    } catch (Throwable th17) {
                        try {
                            throw th17;
                        } catch (Throwable th18) {
                            mutableSnapshotTakeNestedMutableSnapshot.dispose();
                            throw th18;
                        }
                    }
                }
            }
        }
        return ignored;
    }

    public final void setUi(ReversibleFlowUi reversibleFlowUi) {
        this.ui$delegate.setValue(reversibleFlowUi);
    }

    public final void stageRfLaunch(RomProfile romProfile, RomProfile romProfile2, File file, RfMode rfMode) {
        MutableSnapshot mutableSnapshotTakeNestedMutableSnapshot;
        romProfile.getClass();
        romProfile2.getClass();
        Snapshot snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
        MutableSnapshot mutableSnapshot = snapshotCurrentSnapshot instanceof MutableSnapshot ? (MutableSnapshot) snapshotCurrentSnapshot : null;
        if (mutableSnapshot == null || (mutableSnapshotTakeNestedMutableSnapshot = mutableSnapshot.takeNestedMutableSnapshot(null, null)) == null) {
            Util$$ExternalSyntheticLambda2.m$1("Cannot create a mutable snapshot of an read-only snapshot");
            return;
        }
        try {
            Snapshot snapshotMakeCurrent = mutableSnapshotTakeNestedMutableSnapshot.makeCurrent();
            try {
                this.stagedAcrossProfileSelect = true;
                setUi(ReversibleFlowUi.withRf$default(getUi(), rfMode, 12));
                Snapshot.restoreCurrent(snapshotMakeCurrent);
                mutableSnapshotTakeNestedMutableSnapshot.apply().check();
                mutableSnapshotTakeNestedMutableSnapshot.dispose();
                if (!Intrinsics.areEqual(romProfile.hash, romProfile2.hash) || file == null || SimUpgrade.isFinishedReselectableJob(file) || !SimUpgrade.canMutateWire(file, RF_LOCK_SPEC)) {
                    return;
                }
                try {
                    SimUpgrade.writeRfMode(file, rfMode);
                } catch (Throwable th) {
                    ResultKt.createFailure(th);
                }
            } catch (Throwable th2) {
                Snapshot.restoreCurrent(snapshotMakeCurrent);
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                mutableSnapshotTakeNestedMutableSnapshot.dispose();
                throw th4;
            }
        }
    }
}
