package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.unit.DpKt;
import androidx.tracing.Trace;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.DeviceInfo;
import com.xuannguyen.cmtoppo.DeviceKt;
import com.xuannguyen.cmtoppo.UiTextKt;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.VarHandle;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.ConstrainedOnceSequence;
import kotlin.sequences.SequencesKt;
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
public final class JobStore {
    public final RomProfile profile;
    public final File root;
    public static final SimUpgrade Companion = new SimUpgrade();
    public static final ConcurrentHashMap lockMonitors = new ConcurrentHashMap();
    public static final ConcurrentHashMap enginePackageCache = new ConcurrentHashMap();
    public static final ThreadLocal heldFileLocks = ThreadLocal.withInitial(new JobStore$$ExternalSyntheticLambda0());
    public static final ExecutorService logWriter = Executors.newSingleThreadExecutor(new JobStore$$ExternalSyntheticLambda1(0));

    public JobStore(RomProfile romProfile, File file) {
        romProfile.getClass();
        this.root = file;
        this.profile = romProfile;
        file.mkdirs();
    }

    public static File create$default(JobStore jobStore, String str, boolean z, boolean z2, UeCatalog.KernelRoot kernelRoot, int i) {
        File file;
        File fileCurrent;
        File fileCurrent2;
        File fileCurrent3;
        boolean z3 = (i & 2) != 0 ? jobStore.profile.wipeData : z;
        boolean z4 = (i & 4) != 0 ? false : z2;
        boolean z5 = (i & 8) != 0;
        UeCatalog.KernelRoot kernelRoot2 = (i & 16) != 0 ? null : kernelRoot;
        str.getClass();
        SimUpgrade simUpgrade = Companion;
        synchronized (SimUpgrade.monitorFor(jobStore.root, "root")) {
            if (z5) {
                try {
                    File fileCurrent4 = jobStore.current();
                    if (fileCurrent4 != null) {
                        if (SessionLedger.isOemEngineOwned$default(SessionLedger.scanDiskFacts(fileCurrent4)) && !SimUpgrade.cancelled(fileCurrent4) && !InstallCompletion.acceptedRecord(fileCurrent4)) {
                            throw new IllegalArgumentException("engine_owned_session");
                        }
                        File file2 = new File(fileCurrent4, "executor.protocol");
                        if (!file2.isFile()) {
                            file2 = null;
                        }
                        if (Intrinsics.areEqual(file2 != null ? StringsKt.trim(FilesKt.readText(file2, Charsets.UTF_8)).toString() : null, "2") && ((new File(fileCurrent4, "worker.requested").exists() || new File(fileCurrent4, "quarantine.requested").exists()) && !SimUpgrade.cancelled(fileCurrent4) && !InstallCompletion.acceptedRecord(fileCurrent4))) {
                            throw new IllegalArgumentException("Keep lab postboot verification is still pending; preserve the current job");
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            boolean z6 = z4 || jobStore.profile.getBootSetupRequired();
            if (!UnsignedKt.listOf((Object[]) new String[]{"A", "B"}).contains(str)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (z4 && jobStore.profile.rescueSetupHash == null) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (jobStore.profile.getModern()) {
                RomProfile romProfile = jobStore.profile;
                if (!romProfile.optionalWipe && z3 != romProfile.wipeData) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
            if (z5 && (fileCurrent3 = jobStore.current()) != null && new File(fileCurrent3, "service.json").exists() && !new File(fileCurrent3, "done").exists()) {
                Regex regex = SessionLedger.HEX64;
                if (!SessionLedger.project(SessionLedger.scanDiskFacts(fileCurrent3), new LedgerQuery(null, null, 0, null, "", null, false, null, null, 4079)).engineCancelled && !SimUpgrade.keepRefused(fileCurrent3) && !simUpgrade.unstartedReplaceableOrderDraft(fileCurrent3) && (jobStore.profile.wipeData || !jobStore.closedN6WipeDraft(fileCurrent3))) {
                    UiTextKt.failText(R.string.error_rom_locked, new Object[0]);
                    throw null;
                }
            }
            if (z5 && (fileCurrent2 = jobStore.current()) != null && ((new File(fileCurrent2, "worker.requested").exists() || new File(fileCurrent2, "quarantine.requested").exists()) && !new File(fileCurrent2, "done").exists())) {
                Regex regex2 = SessionLedger.HEX64;
                if (!SessionLedger.project(SessionLedger.scanDiskFacts(fileCurrent2), new LedgerQuery(null, null, 0, null, "", null, false, null, null, 4079)).engineCancelled) {
                    UiTextKt.failText(R.string.error_session_unfinished, new Object[0]);
                    throw null;
                }
            }
            if (z5 && (fileCurrent = jobStore.current()) != null && !new File(fileCurrent, "done").exists() && Files.notExists(new File(fileCurrent, "service.json").toPath(), LinkOption.NOFOLLOW_LINKS)) {
                FilesKt.deleteRecursively(new File(fileCurrent, "images"));
                FilesKt.deleteRecursively(new File(fileCurrent, "data"));
            }
            File fileCurrent5 = z5 ? jobStore.current() : null;
            file = new File(jobStore.root, UUID.randomUUID().toString());
            file.mkdir();
            File file3 = new File(file, "source.slot");
            Locale locale = Locale.ROOT;
            String lowerCase = str.toLowerCase(locale);
            lowerCase.getClass();
            SimUpgrade.atomic(file3, lowerCase.concat("\n"));
            SimUpgrade.atomic(new File(file, "profile.sha"), jobStore.profile.hash);
            if (jobStore.profile.getKeepLab()) {
                SimUpgrade.atomic(new File(file, "executor.protocol"), "2");
                File file4 = new File(file, "effective-contract.sha");
                String str2 = jobStore.profile.effectiveContractHash;
                str2.getClass();
                SimUpgrade.atomic(file4, str2);
                File file5 = new File(file, "effective-contract.json");
                String str3 = jobStore.profile.effectiveContract;
                str3.getClass();
                SimUpgrade.atomic(file5, str3);
                if (jobStore.profile.getPublicOem()) {
                    SimUpgrade.atomic(new File(file, "users.profile.json"), new String(jobStore.profile.raw, Charsets.UTF_8));
                }
            }
            RuntimePackage runtimePackage = jobStore.profile.runtime;
            if (runtimePackage != null) {
                SimUpgrade.atomic(new File(file, "runtime-package.json"), runtimePackage.envelope);
            }
            if (kernelRoot2 != null) {
                SimUpgrade.writePinnedRoot(file, kernelRoot2);
            }
            if (jobStore.profile.getModern()) {
                SimUpgrade.atomic(new File(file, "data.policy"), z3 ? "wipe" : "keep");
            }
            JSONObject jSONObjectPut = new JSONObject().put("id", file.getName()).put("profile", jobStore.profile.id).put("hash", jobStore.profile.hash).put("createdAt", System.currentTimeMillis());
            String str4 = jobStore.profile.rescueSetupHash;
            if (str4 != null) {
                if (!z6) {
                    str4 = "none";
                }
                SimUpgrade.atomic(new File(file, "rescue.policy"), str4);
                jSONObjectPut.put("rescueSetupSha256", str4);
            }
            if (jobStore.profile.getLegacyLayoutSession()) {
                jSONObjectPut.put("schemaVersion", 3).put("resizeTargetSuperBytes", jobStore.profile.resizeTargetBytes).put("resizeTargetGroupBytes", jobStore.profile.resizeTargetGroupBytes);
                File file6 = new File(file, "session.request");
                RomProfile romProfile2 = jobStore.profile;
                String lowerCase2 = str.toLowerCase(locale);
                lowerCase2.getClass();
                SimUpgrade.atomic(file6, SimUpgrade.ultraRequest(lowerCase2, romProfile2, file, z6 ? jobStore.profile.rescueSetupHash : null));
            }
            File file7 = new File(file, "session.json");
            String string = jSONObjectPut.toString();
            string.getClass();
            SimUpgrade.atomic(file7, string);
            if (z5) {
                File file8 = new File(jobStore.root, "current");
                String name = file.getName();
                name.getClass();
                SimUpgrade.atomic(file8, name);
            }
            if (fileCurrent5 != null) {
                SimUpgrade.releasePayload(fileCurrent5, true);
            }
        }
        return file;
    }

    public static void log$default(JobStore jobStore, File file, String str, JSONObject jSONObject, int i) throws JSONException {
        boolean z = (i & 4) == 0;
        if ((i & 8) != 0) {
            jSONObject = null;
        }
        jobStore.getClass();
        file.getClass();
        str.getClass();
        SimUpgrade.log(file, str, z, jSONObject);
    }

    public static boolean rebootPending(File file) {
        file.getClass();
        return !Files.notExists(new File(file, "reboot.pending").toPath(), LinkOption.NOFOLLOW_LINKS);
    }

    public static boolean vivoOuterStagedMarkerValid(File file, EnginePackage enginePackage) {
        Object objCreateFailure;
        try {
            VivoPackageSpec vivoPackageSpec = enginePackage.vivoPackage;
            boolean z = false;
            if (vivoPackageSpec != null) {
                File file2 = new File(file, "vivo.outer.staged");
                if (Files.isRegularFile(file2.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                    long length = file2.length();
                    if (1 <= length && length < 1025) {
                        List listSplit$default = StringsKt.split$default(StringsKt.trimEnd(FilesKt.readText(file2, Charsets.UTF_8), '\n'), new char[]{'\n'});
                        if (listSplit$default.size() == 4 && Intrinsics.areEqual(listSplit$default.get(0), "CMT_VIVO_OUTER_STAGED_1") && Intrinsics.areEqual(listSplit$default.get(1), vivoPackageSpec.outerZipFilename) && Intrinsics.areEqual(listSplit$default.get(2), String.valueOf(enginePackage.files.getJSONObject(enginePackage.getPayloadFileKey$app()).getLong("bytes"))) && Intrinsics.areEqual(listSplit$default.get(3), enginePackage.archive.hash)) {
                            z = true;
                        }
                        objCreateFailure = Boolean.valueOf(z);
                        Object obj = Boolean.FALSE;
                        if (objCreateFailure instanceof Result.Failure) {
                            objCreateFailure = obj;
                        }
                        return ((Boolean) objCreateFailure).booleanValue();
                    }
                }
            }
            return false;
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
    }

    public static Object withLock(File file, Function0 function0) {
        Object objInvoke;
        file.getClass();
        File file2 = new File(file, ".app.lock");
        String strCanonicalKey = SimUpgrade.canonicalKey(file2);
        Object obj = heldFileLocks.get();
        obj.getClass();
        HashSet hashSet = (HashSet) obj;
        if (hashSet.contains(strCanonicalKey)) {
            return function0.invoke();
        }
        synchronized (SimUpgrade.monitorFor(file2, "lock")) {
            hashSet.add(strCanonicalKey);
            try {
                FileChannel channel = new FileOutputStream(file2, true).getChannel();
                try {
                    FileLock fileLockLock = channel.lock();
                    try {
                        objInvoke = function0.invoke();
                        ResultKt.closeFinally(fileLockLock, (Throwable) null);
                        channel.close();
                        hashSet.remove(strCanonicalKey);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            ResultKt.closeFinally(fileLockLock, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        ResultKt.closeFinally(channel, th3);
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                hashSet.remove(strCanonicalKey);
                throw th5;
            }
        }
        return objInvoke;
    }

    public final boolean beginReboot(File file, int i) {
        file.getClass();
        JobStore$$ExternalSyntheticLambda7 jobStore$$ExternalSyntheticLambda7 = new JobStore$$ExternalSyntheticLambda7((byte) 1);
        jobStore$$ExternalSyntheticLambda7.f$1 = file;
        jobStore$$ExternalSyntheticLambda7.f$0 = this;
        jobStore$$ExternalSyntheticLambda7.f$2 = i;
        VarHandle.storeStoreFence();
        return ((Boolean) withLock(file, jobStore$$ExternalSyntheticLambda7)).booleanValue();
    }

    public final String bootstrapHash(File file) throws IOException {
        String strM;
        file.getClass();
        File file2 = new File(file, "data.policy");
        if (!file2.isFile()) {
            file2 = null;
        }
        String text = file2 != null ? FilesKt.readText(file2, Charsets.UTF_8) : null;
        String str = "wipe";
        boolean zAreEqual = Intrinsics.areEqual(text, "wipe");
        RomProfile romProfile = this.profile;
        if (!zAreEqual && (romProfile.getModern() || !romProfile.wipeData)) {
            str = "keep";
        }
        String strRescueSetupHash = SimUpgrade.rescueSetupHash(romProfile, file);
        String strRequestHash = SimUpgrade.requestHash(romProfile, file);
        if (romProfile.getLegacyLayoutSession()) {
            if (strRescueSetupHash == null) {
                strRescueSetupHash = "none";
            }
            strM = ObjectListKt$$ExternalSyntheticOutline0.m("rescue:", strRescueSetupHash, "\nrequest:", strRequestHash, "\n");
        } else {
            strM = "";
        }
        String name = file.getName();
        String str2 = romProfile.hash;
        StringBuilder sb = new StringBuilder();
        sb.append(name);
        sb.append("\n");
        sb.append(str2);
        sb.append("\n");
        sb.append(str);
        byte[] bytes = ObjectListKt$$ExternalSyntheticOutline0.m(sb, "\n", strM).getBytes(Charsets.UTF_8);
        bytes.getClass();
        return RomProfileKt.sha256(bytes);
    }

    public final boolean canCleanupSnapshot(File file) {
        Object objCreateFailure;
        boolean zCanCleanupCowSnapshot;
        RomProfile romProfile = this.profile;
        file.getClass();
        try {
            if (!romProfile.getModern() || romProfile.getSimUpgrade() || romProfile.getOemEngine()) {
                zCanCleanupCowSnapshot = false;
            } else {
                Regex regex = SessionLedger.HEX64;
                LedgerVerdict ledgerVerdictProject = SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(this.profile, null, 0, null, "", null, false, null, null, 4078));
                String str = romProfile.hash;
                List list = romProfile.images;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((RomImage) it.next()).name);
                }
                zCanCleanupCowSnapshot = ledgerVerdictProject.canCleanupCowSnapshot(str, arrayList);
            }
            objCreateFailure = Boolean.valueOf(zCanCleanupCowSnapshot);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        Object obj = Boolean.FALSE;
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = obj;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }

    public final boolean clearRetryableFailedAttempt(File file, int i) {
        file.getClass();
        JobStore$$ExternalSyntheticLambda7 jobStore$$ExternalSyntheticLambda7 = new JobStore$$ExternalSyntheticLambda7((byte) 0);
        jobStore$$ExternalSyntheticLambda7.f$0 = this;
        jobStore$$ExternalSyntheticLambda7.f$1 = file;
        jobStore$$ExternalSyntheticLambda7.f$2 = i;
        VarHandle.storeStoreFence();
        return ((Boolean) withLock(file, jobStore$$ExternalSyntheticLambda7)).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:110:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:114:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:118:0x020b  */
    /* JADX WARN: Code duplicated, block: B:123:0x0207 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x01ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x00be  */
    /* JADX WARN: Code duplicated, block: B:88:0x014f  */
    /* JADX WARN: Code duplicated, block: B:96:0x018e  */
    public final boolean clearRetryableFailedAttemptLocked(File file, int i) {
        Object objCreateFailure;
        boolean z;
        boolean z2;
        List listListOf;
        Iterator it;
        String string;
        boolean z3 = false;
        if ((ErrorCode$EnumUnboxingLocalUtility.m725m(file, "worker.requested") || ErrorCode$EnumUnboxingLocalUtility.m725m(file, "worker.failure")) && !ErrorCode$EnumUnboxingLocalUtility.m725m(file, "done") && !ErrorCode$EnumUnboxingLocalUtility.m725m(file, "quarantine.requested") && !ErrorCode$EnumUnboxingLocalUtility.m725m(file, "vivo.trust.failed")) {
            file.getClass();
            Regex regex = SessionLedger.HEX64;
            if (!SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(null, null, 0, null, "", null, false, null, null, 4079)).engineCancelled) {
                RomProfile romProfile = this.profile;
                if (!InstallCompletion.accepted(romProfile, file) && !(SessionLedger.probeLease(file) instanceof LeaseProof.LockedLive)) {
                    boolean z4 = romProfile.getSuperSync() && (romProfile.getVivoRfUpgrade() || romProfile.getVivoCnCamera() || romProfile.getVivoZaloAudio() || romProfile.getVivoDeviceNotice() || romProfile.getVivoSm31Stage2() || romProfile.getVivoPreloadStage2());
                    try {
                        File file2 = new File(file, "written.boot-count");
                        if (file2.isFile()) {
                            long length = file2.length();
                            if (1 > length || length >= 17) {
                                file2 = null;
                            }
                        } else {
                            file2 = null;
                        }
                        objCreateFailure = (file2 == null || (string = StringsKt.trim(FilesKt.readText(file2, Charsets.UTF_8)).toString()) == null) ? null : StringsKt__StringsJVMKt.toIntOrNull(string);
                    } catch (Throwable th) {
                        objCreateFailure = ResultKt.createFailure(th);
                    }
                    Integer num = (Integer) (objCreateFailure instanceof Result.Failure ? null : objCreateFailure);
                    int iIntValue = num != null ? num.intValue() : -1;
                    boolean z5 = i >= 0 && iIntValue >= 0 && i > iIntValue;
                    boolean z6 = new File(file, "worker.failure").isFile() || new File(file, "vivo.postfix.failed").isFile() || new File(file, "vivo.cn_camera.failed").isFile() || new File(file, "vivo.zalo_audio.failed").isFile() || new File(file, "vivo.device_notice.failed").isFile();
                    if (!romProfile.getOemEngine() || romProfile.isVivo()) {
                        z = false;
                    } else {
                        Regex regex2 = SessionLedger.HEX64;
                        if (SessionLedger.isOemPreUpdateFailedAbort(file)) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    if (ErrorCode$EnumUnboxingLocalUtility.m725m(file, "write.started")) {
                        z2 = false;
                    } else {
                        Regex regex3 = SessionLedger.HEX64;
                        if (SessionLedger.isOemEngineOwned$default(SessionLedger.scanDiskFacts(file))) {
                            z2 = false;
                        } else if (SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(null, null, 0, null, "", null, false, null, null, 4079)).hasEngineJournal) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                    }
                    if (z4) {
                        if (z6 || z5) {
                            if (z) {
                                listListOf = SessionLedger.OEM_PRE_UPDATE_ABORT_STALE_MARKERS;
                            } else {
                                listListOf = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "worker.first-failure", "vivo.postfix.failed", "vivo.cn_camera.failed", "vivo.zalo_audio.failed", "vivo.device_notice.failed", "engine.step", "status.json", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                            }
                            it = listListOf.iterator();
                            while (it.hasNext()) {
                                if (Files.deleteIfExists(new File(file, (String) it.next()).toPath())) {
                                    z3 = true;
                                }
                            }
                            if (z) {
                                Regex regex4 = SessionLedger.HEX64;
                                SessionLedger.clearUnlockedWorkerLease(file);
                            }
                        } else {
                            Regex regex5 = SessionLedger.HEX64;
                            if (SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(this.profile, null, i, null, null, null, false, null, null, 4090)).stage == LedgerStage.PRE_WRITE_RETRYABLE) {
                                if (z) {
                                    listListOf = SessionLedger.OEM_PRE_UPDATE_ABORT_STALE_MARKERS;
                                } else {
                                    listListOf = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "worker.first-failure", "vivo.postfix.failed", "vivo.cn_camera.failed", "vivo.zalo_audio.failed", "vivo.device_notice.failed", "engine.step", "status.json", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                                }
                                it = listListOf.iterator();
                                while (it.hasNext()) {
                                    if (Files.deleteIfExists(new File(file, (String) it.next()).toPath())) {
                                        z3 = true;
                                    }
                                }
                                if (z) {
                                    Regex regex6 = SessionLedger.HEX64;
                                    SessionLedger.clearUnlockedWorkerLease(file);
                                }
                            }
                        }
                    } else if (z || (z2 && (z6 || z5))) {
                        if (z) {
                            listListOf = SessionLedger.OEM_PRE_UPDATE_ABORT_STALE_MARKERS;
                        } else {
                            listListOf = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "worker.first-failure", "vivo.postfix.failed", "vivo.cn_camera.failed", "vivo.zalo_audio.failed", "vivo.device_notice.failed", "engine.step", "status.json", "run.admission.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok"});
                        }
                        it = listListOf.iterator();
                        while (it.hasNext()) {
                            if (Files.deleteIfExists(new File(file, (String) it.next()).toPath())) {
                                z3 = true;
                            }
                        }
                        if (z) {
                            Regex regex7 = SessionLedger.HEX64;
                            SessionLedger.clearUnlockedWorkerLease(file);
                        }
                    }
                }
            }
        }
        return z3;
    }

    public final void clearUnsentReboot(File file) {
        JobStore$$ExternalSyntheticLambda9 jobStore$$ExternalSyntheticLambda9 = new JobStore$$ExternalSyntheticLambda9((byte) 1);
        jobStore$$ExternalSyntheticLambda9.f$0 = file;
        jobStore$$ExternalSyntheticLambda9.f$1 = this;
        VarHandle.storeStoreFence();
        ((Boolean) withLock(file, jobStore$$ExternalSyntheticLambda9)).getClass();
    }

    public final boolean closedN6WipeDraft(File file) {
        Object objCreateFailure;
        RomProfile romProfile = this.profile;
        boolean z = false;
        if (!romProfile.getN6Lab() && !romProfile.getN6PublicTrial()) {
            return false;
        }
        try {
            File file2 = new File(file, "service.json");
            if (Files.isRegularFile(file2.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                long length = file2.length();
                if (1 <= length && length < 65537) {
                    Charset charset = Charsets.UTF_8;
                    JSONObject jSONObject = new JSONObject(FilesKt.readText(file2, charset));
                    if (!Intrinsics.areEqual(jSONObject.getString("sessionId"), file.getName()) || !Intrinsics.areEqual(jSONObject.getString("profile"), "v2_n6_cn17_glo17")) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    if (!FilesKt.readText(new File(file, "profile.sha"), charset).equals("177b13af5782d2b0f94543c53193d8d23e4f4bccc8d0bed7ea3fa554141ba8d0") || !FilesKt.readText(new File(file, "data.policy"), charset).equals("wipe")) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    if (!jSONObject.getBoolean("ownerApprovalOnly") || !Intrinsics.areEqual(jSONObject.getString("source"), "REQUEST") || !jSONObject.isNull("accessGrantId")) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    if (Intrinsics.areEqual(jSONObject.getString("state"), "REVOKED") && jSONObject.has("runIssued") && !jSONObject.getBoolean("runIssued")) {
                        z = true;
                    }
                    if (!z && (!Intrinsics.areEqual(jSONObject.getString("state"), "EXPIRED") || !jSONObject.isNull("expiresAt") || !ArraysKt.toSet(new String[]{"REJECTED", "EXPIRED"}).contains(jSONObject.getJSONObject("request").getString("state")))) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    List listListOf = UnsignedKt.listOf((Object[]) new String[]{"wipe.authorized", "root.requested"});
                    if (!listListOf.isEmpty()) {
                        Iterator it = listListOf.iterator();
                        while (it.hasNext()) {
                            if (!Files.notExists(new File(file, (String) it.next()).toPath(), LinkOption.NOFOLLOW_LINKS)) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                        }
                    }
                    SimUpgrade.requireUnstartedJob$default(file, z, null, 60);
                    objCreateFailure = Boolean.TRUE;
                    Object obj = Boolean.FALSE;
                    if (objCreateFailure instanceof Result.Failure) {
                        objCreateFailure = obj;
                    }
                    return ((Boolean) objCreateFailure).booleanValue();
                }
            }
            throw new IllegalArgumentException("Failed requirement.");
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
    }

    public final File current() {
        String strM;
        File file = this.root;
        File file2 = new File(file, "current");
        if (!file2.isFile()) {
            file2 = null;
        }
        if (file2 != null && (strM = ErrorCode$EnumUnboxingLocalUtility.m(file2, Charsets.UTF_8)) != null) {
            if (ErrorCode$EnumUnboxingLocalUtility.m726m("[a-f0-9-]{36}", strM)) {
                File file3 = new File(file, strM);
                if (file3.isDirectory()) {
                    return file3;
                }
            } else {
                Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            }
        }
        return null;
    }

    public final EnginePackage enginePackage(File file) {
        Object objCreateFailure;
        EnginePackage enginePackage;
        List enginePackages;
        FileTime fileTimeLastModifiedTime;
        file.getClass();
        RomProfile romProfile = this.profile;
        boolean publicOem = romProfile.getPublicOem();
        RuntimePackage runtimePackage = romProfile.runtime;
        if (!publicOem) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return null;
        }
        File file2 = new File(file, "engine-package.json");
        Path path = file2.toPath();
        LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
        if (Files.isRegularFile(path, linkOption)) {
            long length = file2.length();
            if (1 <= length && length < 2097153) {
                try {
                    objCreateFailure = Files.readAttributes(path, (Class<Object>) BasicFileAttributes.class, linkOption);
                } catch (Throwable th) {
                    objCreateFailure = ResultKt.createFailure(th);
                }
                if (objCreateFailure instanceof Result.Failure) {
                    objCreateFailure = null;
                }
                BasicFileAttributes basicFileAttributes = (BasicFileAttributes) objCreateFailure;
                String strCanonicalKey = SimUpgrade.canonicalKey(file);
                String str = romProfile.hash;
                String str2 = runtimePackage != null ? runtimePackage.packageHash : null;
                if (str2 == null) {
                    str2 = "";
                }
                long jLastModified = (basicFileAttributes == null || (fileTimeLastModifiedTime = basicFileAttributes.lastModifiedTime()) == null) ? file2.lastModified() : fileTimeLastModifiedTime.toMillis();
                long size = basicFileAttributes != null ? basicFileAttributes.size() : file2.length();
                Object objFileKey = basicFileAttributes != null ? basicFileAttributes.fileKey() : null;
                str.getClass();
                JobStore$Companion$EnginePackageCacheKey jobStore$Companion$EnginePackageCacheKey = new JobStore$Companion$EnginePackageCacheKey();
                jobStore$Companion$EnginePackageCacheKey.jobPath = strCanonicalKey;
                jobStore$Companion$EnginePackageCacheKey.profileHash = str;
                jobStore$Companion$EnginePackageCacheKey.runtimePackageHash = str2;
                jobStore$Companion$EnginePackageCacheKey.lastModified = jLastModified;
                jobStore$Companion$EnginePackageCacheKey.length = size;
                jobStore$Companion$EnginePackageCacheKey.fileKey = objFileKey;
                VarHandle.storeStoreFence();
                ConcurrentHashMap concurrentHashMap = enginePackageCache;
                EnginePackage enginePackage2 = (EnginePackage) concurrentHashMap.get(jobStore$Companion$EnginePackageCacheKey);
                if (enginePackage2 != null) {
                    return enginePackage2;
                }
                JSONObject jSONObject = new JSONObject(FilesKt.readText(file2, Charsets.UTF_8));
                boolean z = false;
                EnginePackage enginePackage3 = new EnginePackage(jSONObject, false);
                if (runtimePackage == null || (enginePackages = runtimePackage.getEnginePackages()) == null) {
                    enginePackage = null;
                } else {
                    Iterator it = enginePackages.iterator();
                    Object obj = null;
                    while (true) {
                        if (!it.hasNext()) {
                            if (!z) {
                                break;
                            }
                            break;
                        }
                        Object next = it.next();
                        if (Trace.encode(((EnginePackage) next).json).equals(Trace.encode(enginePackage3.json))) {
                            if (!z) {
                                z = true;
                                obj = next;
                            }
                        }
                        obj = null;
                        break;
                    }
                    enginePackage = (EnginePackage) obj;
                }
                if (enginePackage == null) {
                    Util$$ExternalSyntheticLambda2.m("engine_package_changed");
                    return null;
                }
                if (concurrentHashMap.size() >= 32) {
                    concurrentHashMap.clear();
                }
                concurrentHashMap.put(jobStore$Companion$EnginePackageCacheKey, enginePackage);
                return enginePackage;
            }
        }
        Util$$ExternalSyntheticLambda2.m("engine_package_missing");
        return null;
    }

    public final void markPackageReady(File file) {
        file.getClass();
        JobStore$$ExternalSyntheticLambda9 jobStore$$ExternalSyntheticLambda9 = new JobStore$$ExternalSyntheticLambda9((byte) 0);
        jobStore$$ExternalSyntheticLambda9.f$0 = file;
        jobStore$$ExternalSyntheticLambda9.f$1 = this;
        VarHandle.storeStoreFence();
        withLock(file, jobStore$$ExternalSyntheticLambda9);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00ee A[Catch: all -> 0x0181, TryCatch #0 {all -> 0x0181, blocks: (B:3:0x0007, B:5:0x0011, B:7:0x0017, B:12:0x0028, B:14:0x0030, B:16:0x0034, B:18:0x004f, B:21:0x0067, B:22:0x007a, B:24:0x0080, B:26:0x009c, B:28:0x00a2, B:30:0x00ac, B:32:0x00b2, B:34:0x00bc, B:37:0x00c4, B:39:0x00d4, B:42:0x00e7, B:44:0x00ee, B:46:0x00f6, B:51:0x0103, B:53:0x0110, B:55:0x0114, B:58:0x011b, B:59:0x011f, B:61:0x0125, B:63:0x0142, B:66:0x014d, B:68:0x0153, B:72:0x0163, B:74:0x016f, B:76:0x0175, B:79:0x017c), top: B:88:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0100  */
    /* JADX WARN: Code duplicated, block: B:66:0x014d A[Catch: all -> 0x0181, TryCatch #0 {all -> 0x0181, blocks: (B:3:0x0007, B:5:0x0011, B:7:0x0017, B:12:0x0028, B:14:0x0030, B:16:0x0034, B:18:0x004f, B:21:0x0067, B:22:0x007a, B:24:0x0080, B:26:0x009c, B:28:0x00a2, B:30:0x00ac, B:32:0x00b2, B:34:0x00bc, B:37:0x00c4, B:39:0x00d4, B:42:0x00e7, B:44:0x00ee, B:46:0x00f6, B:51:0x0103, B:53:0x0110, B:55:0x0114, B:58:0x011b, B:59:0x011f, B:61:0x0125, B:63:0x0142, B:66:0x014d, B:68:0x0153, B:72:0x0163, B:74:0x016f, B:76:0x0175, B:79:0x017c), top: B:88:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0153 A[Catch: all -> 0x0181, TryCatch #0 {all -> 0x0181, blocks: (B:3:0x0007, B:5:0x0011, B:7:0x0017, B:12:0x0028, B:14:0x0030, B:16:0x0034, B:18:0x004f, B:21:0x0067, B:22:0x007a, B:24:0x0080, B:26:0x009c, B:28:0x00a2, B:30:0x00ac, B:32:0x00b2, B:34:0x00bc, B:37:0x00c4, B:39:0x00d4, B:42:0x00e7, B:44:0x00ee, B:46:0x00f6, B:51:0x0103, B:53:0x0110, B:55:0x0114, B:58:0x011b, B:59:0x011f, B:61:0x0125, B:63:0x0142, B:66:0x014d, B:68:0x0153, B:72:0x0163, B:74:0x016f, B:76:0x0175, B:79:0x017c), top: B:88:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0160  */
    /* JADX WARN: Code duplicated, block: B:72:0x0163 A[Catch: all -> 0x0181, TryCatch #0 {all -> 0x0181, blocks: (B:3:0x0007, B:5:0x0011, B:7:0x0017, B:12:0x0028, B:14:0x0030, B:16:0x0034, B:18:0x004f, B:21:0x0067, B:22:0x007a, B:24:0x0080, B:26:0x009c, B:28:0x00a2, B:30:0x00ac, B:32:0x00b2, B:34:0x00bc, B:37:0x00c4, B:39:0x00d4, B:42:0x00e7, B:44:0x00ee, B:46:0x00f6, B:51:0x0103, B:53:0x0110, B:55:0x0114, B:58:0x011b, B:59:0x011f, B:61:0x0125, B:63:0x0142, B:66:0x014d, B:68:0x0153, B:72:0x0163, B:74:0x016f, B:76:0x0175, B:79:0x017c), top: B:88:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x016f A[Catch: all -> 0x0181, TryCatch #0 {all -> 0x0181, blocks: (B:3:0x0007, B:5:0x0011, B:7:0x0017, B:12:0x0028, B:14:0x0030, B:16:0x0034, B:18:0x004f, B:21:0x0067, B:22:0x007a, B:24:0x0080, B:26:0x009c, B:28:0x00a2, B:30:0x00ac, B:32:0x00b2, B:34:0x00bc, B:37:0x00c4, B:39:0x00d4, B:42:0x00e7, B:44:0x00ee, B:46:0x00f6, B:51:0x0103, B:53:0x0110, B:55:0x0114, B:58:0x011b, B:59:0x011f, B:61:0x0125, B:63:0x0142, B:66:0x014d, B:68:0x0153, B:72:0x0163, B:74:0x016f, B:76:0x0175, B:79:0x017c), top: B:88:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0175 A[Catch: all -> 0x0181, TryCatch #0 {all -> 0x0181, blocks: (B:3:0x0007, B:5:0x0011, B:7:0x0017, B:12:0x0028, B:14:0x0030, B:16:0x0034, B:18:0x004f, B:21:0x0067, B:22:0x007a, B:24:0x0080, B:26:0x009c, B:28:0x00a2, B:30:0x00ac, B:32:0x00b2, B:34:0x00bc, B:37:0x00c4, B:39:0x00d4, B:42:0x00e7, B:44:0x00ee, B:46:0x00f6, B:51:0x0103, B:53:0x0110, B:55:0x0114, B:58:0x011b, B:59:0x011f, B:61:0x0125, B:63:0x0142, B:66:0x014d, B:68:0x0153, B:72:0x0163, B:74:0x016f, B:76:0x0175, B:79:0x017c), top: B:88:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x017b  */
    public final boolean packageReady(File file, boolean z) {
        Object objCreateFailure;
        String str;
        File file2;
        boolean z2;
        List list;
        RomProfile romProfile = this.profile;
        file.getClass();
        try {
            SimUpgrade.requestHash(romProfile, file);
            EnginePackage enginePackage = romProfile.getPublicOem() ? enginePackage(file) : null;
            File file3 = new File(file, "package.ok");
            if (!file3.isFile()) {
                file3 = null;
            }
            String text = file3 != null ? FilesKt.readText(file3, Charsets.UTF_8) : null;
            String str2 = romProfile.hash;
            if (enginePackage != null) {
                str = "\n" + enginePackage.archive.hash + "\n" + enginePackage.approval;
            } else {
                str = "";
            }
            boolean zAreEqual = Intrinsics.areEqual(text, str2 + str);
            boolean z3 = false;
            if (zAreEqual) {
                if (enginePackage != null) {
                    JSONObject jSONObject = enginePackage.files;
                    Iterator<String> itKeys = jSONObject.keys();
                    itKeys.getClass();
                    Iterator it = ((ConstrainedOnceSequence) SequencesKt.asSequence(itKeys)).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            String str3 = (String) it.next();
                            str3.getClass();
                            File file4 = new File(file, enginePackage.stagedFileName$app(str3));
                            if (!str3.equals(enginePackage.getPayloadFileKey$app()) || !InstallCompletion.acceptedRecord(file)) {
                                if (!str3.equals(enginePackage.getPayloadFileKey$app()) || !romProfile.isVivo() || !Intrinsics.areEqual(romProfile.deliveryFormat, "raw_zip") || (!vivoOuterStagedMarkerValid(file, enginePackage) && !z)) {
                                    if (!Files.isRegularFile(file4.toPath(), LinkOption.NOFOLLOW_LINKS) || file4.length() != jSONObject.getJSONObject(str3).getLong("bytes")) {
                                    }
                                }
                            }
                        } else if (romProfile.getVivoCnCamera()) {
                            Map map = ReversibleFlowSession.BUILTIN_BOM_CAL_PLANS;
                            if (romProfile.getVivoCnCamera() || SimUpgrade.readCnCameraMode(file) != CnCameraMode.Rollback) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            if (z2 && !new File(file, "done").isFile() && ((list = romProfile.images) == null || !list.isEmpty())) {
                                Iterator it2 = list.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        RomImage romImage = (RomImage) it2.next();
                                        File file5 = new File(file, romImage.entry);
                                        if (!Files.isRegularFile(file5.toPath(), LinkOption.NOFOLLOW_LINKS) || file5.length() != romImage.bytes) {
                                        }
                                    } else if (romProfile.getSimUpgrade()) {
                                        File file6 = new File(file, "sim/manifest.json");
                                        if (file6.isFile()) {
                                        }
                                        if (file2 != null) {
                                            if (SimUpgrade.rescueSetupHash(romProfile, file) != null) {
                                                z3 = true;
                                            } else {
                                                z3 = true;
                                            }
                                        }
                                    } else if (SimUpgrade.rescueSetupHash(romProfile, file) != null) {
                                        z3 = true;
                                    } else {
                                        z3 = true;
                                    }
                                }
                            } else if (romProfile.getSimUpgrade()) {
                                File file7 = new File(file, "sim/manifest.json");
                                file2 = file7.isFile() ? file7 : null;
                                if (file2 != null && Arrays.equals(FilesKt.readBytes(file2), romProfile.simManifest)) {
                                    if (SimUpgrade.rescueSetupHash(romProfile, file) != null || DpKt.ready(romProfile, file)) {
                                        z3 = true;
                                    }
                                }
                            } else if (SimUpgrade.rescueSetupHash(romProfile, file) != null) {
                                z3 = true;
                            } else {
                                z3 = true;
                            }
                        } else if (romProfile.getSimUpgrade()) {
                            File file8 = new File(file, "sim/manifest.json");
                            if (file8.isFile()) {
                            }
                            if (file2 != null) {
                                if (SimUpgrade.rescueSetupHash(romProfile, file) != null) {
                                    z3 = true;
                                } else {
                                    z3 = true;
                                }
                            }
                        } else if (SimUpgrade.rescueSetupHash(romProfile, file) != null) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                    }
                } else if (romProfile.getVivoCnCamera()) {
                    Map map2 = ReversibleFlowSession.BUILTIN_BOM_CAL_PLANS;
                    if (romProfile.getVivoCnCamera()) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        if (romProfile.getSimUpgrade()) {
                            File file9 = new File(file, "sim/manifest.json");
                            if (file9.isFile()) {
                            }
                            if (file2 != null) {
                                if (SimUpgrade.rescueSetupHash(romProfile, file) != null) {
                                    z3 = true;
                                } else {
                                    z3 = true;
                                }
                            }
                        } else if (SimUpgrade.rescueSetupHash(romProfile, file) != null) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                    } else if (romProfile.getSimUpgrade()) {
                        File file10 = new File(file, "sim/manifest.json");
                        if (file10.isFile()) {
                        }
                        if (file2 != null) {
                            if (SimUpgrade.rescueSetupHash(romProfile, file) != null) {
                                z3 = true;
                            } else {
                                z3 = true;
                            }
                        }
                    } else if (SimUpgrade.rescueSetupHash(romProfile, file) != null) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                } else if (romProfile.getSimUpgrade()) {
                    File file11 = new File(file, "sim/manifest.json");
                    if (file11.isFile()) {
                    }
                    if (file2 != null) {
                        if (SimUpgrade.rescueSetupHash(romProfile, file) != null) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                    }
                } else if (SimUpgrade.rescueSetupHash(romProfile, file) != null) {
                    z3 = true;
                } else {
                    z3 = true;
                }
            }
            objCreateFailure = Boolean.valueOf(z3);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        Object obj = Boolean.FALSE;
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = obj;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }

    public final void prepareDeviceSource(File file, int i, Function1 function1) {
        file.getClass();
        JobStore$$ExternalSyntheticLambda3 jobStore$$ExternalSyntheticLambda3 = new JobStore$$ExternalSyntheticLambda3((byte) 1);
        jobStore$$ExternalSyntheticLambda3.f$0 = this;
        jobStore$$ExternalSyntheticLambda3.f$1 = file;
        jobStore$$ExternalSyntheticLambda3.f$2 = i;
        jobStore$$ExternalSyntheticLambda3.f$3 = function1;
        VarHandle.storeStoreFence();
        withLock(file, jobStore$$ExternalSyntheticLambda3);
    }

    public final void prepareRescue(File file, InputStream inputStream, Function0 function0) throws IOException {
        file.getClass();
        try {
            JobStore$$ExternalSyntheticLambda11 jobStore$$ExternalSyntheticLambda11 = new JobStore$$ExternalSyntheticLambda11((byte) 0);
            jobStore$$ExternalSyntheticLambda11.f$0 = inputStream;
            jobStore$$ExternalSyntheticLambda11.f$1 = this;
            jobStore$$ExternalSyntheticLambda11.f$2 = file;
            jobStore$$ExternalSyntheticLambda11.f$3 = function0;
            VarHandle.storeStoreFence();
            withLock(file, jobStore$$ExternalSyntheticLambda11);
            inputStream.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                ResultKt.closeFinally(inputStream, th);
                throw th2;
            }
        }
    }

    public final SessionReceipt readPreparedSession(File file, DeviceInfo deviceInfo) {
        Object objCreateFailure;
        file.getClass();
        deviceInfo.getClass();
        RomProfile romProfile = this.profile;
        SessionReceipt sessionReceipt = ResultKt.read(romProfile, file);
        if (sessionReceipt != null) {
            return sessionReceipt;
        }
        byte b = 0;
        boolean z = romProfile.isVivo() && romProfile.getOemEngine() && romProfile.getPublicOem() && Intrinsics.areEqual(romProfile.deliveryFormat, "raw_zip") && romProfile.wipeData;
        boolean vivoInPlaceFlow = romProfile.getVivoInPlaceFlow();
        if ((!z && !vivoInPlaceFlow) || !deviceInfo.isVivo() || !deviceInfo.bootCompleted || !DeviceKt.bootStateAllowed(deviceInfo, romProfile) || !ArraysKt.toSet(new String[]{"A", "B"}).contains(deviceInfo.slot)) {
            return null;
        }
        try {
            if (!ResultKt.vivoDeviceAdmittedForProfile(deviceInfo, romProfile, false)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (!romProfile.recognizesUe$app(deviceInfo.fingerprint, deviceInfo.version, deviceInfo.projectId)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            JobStore$$ExternalSyntheticLambda2 jobStore$$ExternalSyntheticLambda2 = new JobStore$$ExternalSyntheticLambda2(b);
            jobStore$$ExternalSyntheticLambda2.f$0 = this;
            jobStore$$ExternalSyntheticLambda2.f$1 = file;
            jobStore$$ExternalSyntheticLambda2.f$2 = deviceInfo;
            VarHandle.storeStoreFence();
            objCreateFailure = (SessionReceipt) withLock(file, jobStore$$ExternalSyntheticLambda2);
            return (SessionReceipt) (objCreateFailure instanceof Result.Failure ? null : objCreateFailure);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
    }

    public final String sessionHash(File file) {
        file.getClass();
        RomProfile romProfile = this.profile;
        if (!romProfile.getModern()) {
            return romProfile.hash;
        }
        SessionReceipt sessionReceipt = ResultKt.read(romProfile, file);
        if (sessionReceipt != null) {
            return sessionReceipt.hash;
        }
        return null;
    }

    public final boolean sourceMatches(File file, DeviceInfo deviceInfo) {
        Object objCreateFailure;
        ArrayList arrayListParts;
        ArrayList arrayListParts2;
        RomProfile romProfile = this.profile;
        file.getClass();
        deviceInfo.getClass();
        String str = deviceInfo.slot;
        String str2 = deviceInfo.version;
        String str3 = deviceInfo.fingerprint;
        try {
            File file2 = new File(file, romProfile.getSimUpgrade() ? "sim-session.json" : "session.plan");
            boolean z = false;
            if (!Files.notExists(file2.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                SessionReceipt preparedSession = readPreparedSession(file, deviceInfo);
                if (preparedSession != null) {
                    String str4 = preparedSession.sourceVersion;
                    String str5 = preparedSession.sourceFingerprint;
                    if (!romProfile.isVivo()) {
                        String strOptString = romProfile.getSimUpgrade() ? new JSONObject(FilesKt.readText(file2, Charsets.UTF_8)).optString("sourceKernel", romProfile.sourceKernel) : (String) FilesKt.readLines$default(file2).get(4);
                        if (Intrinsics.areEqual(str5, str3) && (arrayListParts = Trace.parts(str4)) != null && arrayListParts.equals(Trace.parts(str2)) && Intrinsics.areEqual(strOptString, deviceInfo.kernel) && StringsKt__StringsJVMKt.equals(StringsKt.trim(FilesKt.readText(new File(file, "source.slot"), Charsets.UTF_8)).toString(), str)) {
                            z = true;
                            break;
                        }
                    } else if (Intrinsics.areEqual(str5, str3) && (arrayListParts2 = Trace.parts(str4)) != null && arrayListParts2.equals(Trace.parts(str2)) && StringsKt__StringsJVMKt.equals(StringsKt.trim(FilesKt.readText(new File(file, "source.slot"), Charsets.UTF_8)).toString(), str)) {
                        z = true;
                        break;
                    }
                }
            } else {
                List listListOf = UnsignedKt.listOf((Object[]) new String[]{"session.sha", "resolved-session.json"});
                if (!listListOf.isEmpty()) {
                    Iterator it = listListOf.iterator();
                    do {
                        if (it.hasNext()) {
                        }
                    } while (Files.notExists(new File(file, (String) it.next()).toPath(), LinkOption.NOFOLLOW_LINKS));
                }
                z = true;
                break;
            }
            objCreateFailure = Boolean.valueOf(z);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        Object obj = Boolean.FALSE;
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = obj;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }
}
