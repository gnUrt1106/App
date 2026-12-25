package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.xuannguyen.cmtoppo.ErrorState;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.invoke.VarHandle;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.nio.charset.Charset;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.ReversedListReadOnly;
import kotlin.collections.SetsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.ConstrainedOnceSequence;
import kotlin.text.Charsets;
import kotlin.text.LinesIterator;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.conscrypt.PSKKeyManager;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class SessionLedger {
    public static final List BASE_DIAGNOSTIC_MARKER_NAMES;
    public static final Set EXECUTION_LEASE_PHASES;
    public static final Regex LAUNCHER_BACKUP_RE;
    public static final Set NON_IMAGE_REQUESTED_OR_OK;
    public static final List OEM_DIAGNOSTIC_MARKER_NAMES;
    public static final List OEM_PRE_UPDATE_ABORT_STALE_MARKERS;
    public static final Set OEM_TIER2_MUTATION_MARKERS;
    public static final List OEM_UPDATE_STARTED_MARKERS;
    public static final Set OEM_UPDATE_STARTED_STEPS;
    public static final Set TIER1_PREWRITE_MARKERS;
    public static final Set TIER2_MUTATION_MARKERS;
    public static final Regex VIVO_FAILURE_CODE_RE;
    public static final Set VIVO_STARTED_STEPS;
    public static final Object jvmLeaseProbeLock;
    public static final Regex HEX64 = new Regex("[a-f0-9]{64}");
    public static final Regex HEX32 = new Regex("[a-f0-9]{32}");
    public static final Regex USER_PROOF_RE = new Regex("users\\.([0-9]+)\\.(intent|proof)\\.json");
    public static final Regex USER_ALL_RE = new Regex("users\\.([0-9]+)\\.(intent|proof|launcher)\\.json");

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class ParsedLeaseWire {
        public String bootStamp;
        public String phase;
        public int pid;
        public String profileHash;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ParsedLeaseWire)) {
                return false;
            }
            ParsedLeaseWire parsedLeaseWire = (ParsedLeaseWire) obj;
            return this.profileHash.equals(parsedLeaseWire.profileHash) && this.phase.equals(parsedLeaseWire.phase) && this.pid == parsedLeaseWire.pid && this.bootStamp.equals(parsedLeaseWire.bootStamp);
        }

        public final int hashCode() {
            return this.bootStamp.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.pid, ObjectListKt$$ExternalSyntheticOutline0.m(this.profileHash.hashCode() * 31, 31, this.phase), 31);
        }

        public final String toString() {
            String str = this.profileHash;
            String str2 = this.phase;
            int i = this.pid;
            String str3 = this.bootStamp;
            StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("ParsedLeaseWire(profileHash=", str, ", phase=", str2, ", pid=");
            sbM3m.append(i);
            sbM3m.append(", bootStamp=");
            sbM3m.append(str3);
            sbM3m.append(")");
            return sbM3m.toString();
        }
    }

    static {
        String strQuote = Pattern.quote("launcher-prepare-before-");
        strQuote.getClass();
        LAUNCHER_BACKUP_RE = new Regex(strQuote.concat("([a-f0-9]{64})"));
        VIVO_FAILURE_CODE_RE = new Regex("(?:REFUSED/FAILED: |^)(vivo_[a-z0-9_]+)\\b", RegexOption.MULTILINE);
        jvmLeaseProbeLock = new Object();
        EXECUTION_LEASE_PHASES = ArraysKt.toSet(new String[]{"run", "vivo-run", "post-fix", "vivo-post-fix", "vivo-backup-dump", "preflight", "quarantine", "prepare", "write", "verify", "finalize", "activate", "engine-cancel", "cleanup", "ota-reset", "reboot", "reboot-check"});
        TIER2_MUTATION_MARKERS = ArraysKt.toSet(new String[]{"write.started", "quarantine.requested", "quarantine.ok", "begin.requested", "allocate.requested", "cow.allocate.requested", "allocated.ok", "prepared.ok", "cow.mode", "labels.ok", "userdata.reserve.ok", "verified.ok", "art.prepare.requested", "art-run.json", "art-cleanup.json", "art-target-boot.json", "art-postboot.json", "finalize.requested", "finalized.ok", "activate.requested", "activated.ok", "apex.late.requested", "apex.late.ok", "wipe.requested", "wipe.ok", "misc.before-wipe", "resize.ok", "rescue.installed", "snapshot.cleanup.requested", "snapshot.cleanup.plan", "snapshot.cleanup.ok", "snapshot.cleanup.cancelled", "sim-done.pending", "capacity.started", "x10-guard.started", "recovery.armed.json", "recovery-status.json", "recovery.binding", "recovery.armed.sha", "keep-display.json", "keep-display.intent", "keep-display.ok", "keep-display-preboot.log", "keep-display-preboot.intent", "keep-display-preboot.ok", "postboot-display.before", "postboot-display.ok", "postboot.json", "install.commit.json", "reboot.requested", "done", "x9u.started", "x9u.super_sync.started", "x9u-verify.json", "vivo.stock.cert", "vivo.ue.ksuccess", "vivo.postfix.ok", "vivo.postfix.failed", "vivo.trust.failed", "vivo.region_switch.started", "vivo.region_switch.ok", "vivo.region_switch.failed", "vivo.sm31.started", "vivo.sm31.ok", "vivo.sm31.failed", "vivo.sm31.finalized.json", "vivo.rf_upgrade.started", "vivo.rf_upgrade.ok", "vivo.rf_upgrade.failed", "vivo.preload_stage2.started", "vivo.preload_stage2.ok", "vivo.preload_stage2.failed", "vivo.cn_camera.started", "vivo.cn_camera.ok", "vivo.cn_camera.failed", "vivo.zalo_audio.started", "vivo.zalo_audio.ok", "vivo.zalo_audio.failed", "vivo.device_notice.started", "vivo.device_notice.ok", "vivo.device_notice.failed", "vivo.device_notice.finalized.json"});
        OEM_TIER2_MUTATION_MARKERS = ArraysKt.toSet(new String[]{"engine.session", "engine.step", "engine.reconcile", "engine.trust.lock", "engine.trust.failed", "engine.stock.cert", "engine.capacity.done", "engine.verify.log", "engine.update.log", "engine.update.ok", "engine.installed", "engine.snapshot.before_switch", "engine.switch.requested", "engine.activated", "engine.cancel.intent", "engine.cancelled"});
        TIER1_PREWRITE_MARKERS = ArraysKt.toSet(new String[]{"run.admission.requested", "worker.requested", "executor.request", "executor.state", "operation.prepare", "preflight.ok", "identity.admitted", "keep-canary.requested", "keep-canary.json", "keep-canary.bin", "key-generation.requested"});
        NON_IMAGE_REQUESTED_OR_OK = ArraysKt.toSet(new String[]{"package.ok", "rescue.ok", "ota.prepare.requested", "ota.prepare.ok", "ota.reset.requested", "ota.reset.ok", "run.admission.requested", "worker.requested", "root.requested", "preflight.ok", "keep-canary.requested", "key-generation.requested", "vivo.outer.staged"});
        VIVO_STARTED_STEPS = ArraysKt.toSet(new String[]{"vivo_update_engine", "vivo_post_fix", "vivo_region_switch", "vivo_sm31_stage2", "vivo_sm31_safety_backup", "vivo_sm31_discover", "vivo_sm31_mint", "vivo_sm31_restore", "vivo_sm31_md1_wait", "vivo_sm31_done", "vivo_rf_upgrade", "vivo_rf_upgrade_done", "vivo_preload_stage2", "vivo_cn_camera", "vivo_done"});
        OEM_UPDATE_STARTED_MARKERS = UnsignedKt.listOf((Object[]) new String[]{"engine.update.ok", "engine.installed", "engine.activated", "vivo.ue.ksuccess", "vivo.region_switch.started", "vivo.sm31.started", "vivo.rf_upgrade.started", "vivo.preload_stage2.started"});
        OEM_UPDATE_STARTED_STEPS = ArraysKt.toSet(new String[]{"update", "readback", "activate_guard", "switch", "activate_check", "vivo_update_engine", "vivo_post_fix", "vivo_region_switch", "vivo_sm31_stage2", "vivo_sm31_safety_backup", "vivo_sm31_discover", "vivo_sm31_mint", "vivo_sm31_restore", "vivo_sm31_md1_wait", "vivo_sm31_done", "vivo_rf_upgrade", "vivo_rf_upgrade_done", "vivo_preload_stage2", "vivo_cn_camera", "vivo_done"});
        BASE_DIAGNOSTIC_MARKER_NAMES = UnsignedKt.listOf((Object[]) new String[]{"run.admission.requested", "worker.requested", "preflight.ok", "allocated.ok", "write.started", "verified.ok", "finalize.requested", "finalized.ok", "activate.requested", "activated.ok", "done", "snapshot.cleanup.requested", "snapshot.cleanup.ok"});
        OEM_DIAGNOSTIC_MARKER_NAMES = UnsignedKt.listOf((Object[]) new String[]{"engine.session", "engine.step", "engine.reconcile", "engine.trust.failed", "engine.installed", "engine.activated"});
        OEM_PRE_UPDATE_ABORT_STALE_MARKERS = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "worker.failure", "worker.first-failure", "status.json", "worker-observation.json", "written.boot-count", "keep.auto-retire", "run.admission.requested", "executor.request", "executor.state", "execution.jsonl", "operation.prepare", "operation.write", "preflight.ok", "misc.before", "engine.client.sha", "dryrun.boot", "write.started", "engine.session", "engine.stock.cert", "engine.step", "engine.reconcile", "engine.gpt.before", "engine.protected.before", "engine.trust.lock", "engine.identity", "engine.verify.log"});
    }

    public static void clearUnlockedWorkerLease(File file) {
        file.getClass();
        synchronized (jvmLeaseProbeLock) {
            if (probeLeaseLocked(file) instanceof LeaseProof.LockedLive) {
                throw new IllegalStateException("CMT_WORKER_RUNNING_THIS_JOB: kiểm tra trạng thái phiên trước khi tiếp tục");
            }
            Path path = new File(file, "worker.lease").toPath();
            try {
                if (!Files.isDirectory(path, LinkOption.NOFOLLOW_LINKS)) {
                    Files.deleteIfExists(path);
                }
            } catch (Throwable th) {
                ResultKt.createFailure(th);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:265:0x031e  */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x0331, code lost:
    
        if (kotlin.collections.ArraysKt.toSet(new java.lang.String[]{"a", "b"}).contains(r5.get(4)) != false) goto L270;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.xuannguyen.cmtoppo.core.EngineResume computeEngineResume(com.xuannguyen.cmtoppo.core.RawJobDiskFacts r22, com.xuannguyen.cmtoppo.core.RomProfile r23, com.xuannguyen.cmtoppo.core.WorkerObservation r24, java.lang.String r25, java.lang.String r26, java.lang.Boolean r27, boolean r28, boolean r29, boolean r30, boolean r31, boolean r32, boolean r33, boolean r34, boolean r35) {
        /*
            Method dump skipped, instruction units count: 1426
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.core.SessionLedger.computeEngineResume(com.xuannguyen.cmtoppo.core.RawJobDiskFacts, com.xuannguyen.cmtoppo.core.RomProfile, com.xuannguyen.cmtoppo.core.WorkerObservation, java.lang.String, java.lang.String, java.lang.Boolean, boolean, boolean, boolean, boolean, boolean, boolean, boolean, boolean):com.xuannguyen.cmtoppo.core.EngineResume");
    }

    public static String currentBootStamp() {
        Object objCreateFailure;
        Object next;
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(new File("/proc/stat")), Charsets.UTF_8), 8192);
            try {
                Iterator it = ((ConstrainedOnceSequence) UnsignedKt.lineSequence(bufferedReader)).iterator();
                do {
                    if (!it.hasNext()) {
                        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
                    }
                    next = it.next();
                } while (!StringsKt__StringsJVMKt.startsWith((String) next, "btime ", false));
                String string = StringsKt.trim(StringsKt.removePrefix("btime ", (String) next)).toString();
                bufferedReader.close();
                String str = "btime:" + string;
                Set set = KeepDataFinish.temporarySuHashes;
                if (!KeepDataFinish.validBootStamp(str)) {
                    throw new IllegalStateException("Check failed.");
                }
                objCreateFailure = str;
                boolean z = objCreateFailure instanceof Result.Failure;
                Object obj = objCreateFailure;
                if (z) {
                    obj = "";
                }
                return (String) obj;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    ResultKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            objCreateFailure = ResultKt.createFailure(th3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0160  */
    /* JADX WARN: Code duplicated, block: B:103:0x016c  */
    /* JADX WARN: Code duplicated, block: B:105:0x0189  */
    /* JADX WARN: Code duplicated, block: B:109:0x0125 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x0153 A[EDGE_INSN: B:132:0x0153->B:95:0x0153 BREAK  A[LOOP:1: B:74:0x0107->B:135:0x0107], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x01a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x01a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x0107 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x0107 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x01a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x01a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:? A[LOOP:2: B:101:0x0166->B:141:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:76:0x0110  */
    /* JADX WARN: Code duplicated, block: B:85:0x0134  */
    /* JADX WARN: Code duplicated, block: B:89:0x013a  */
    /* JADX WARN: Code duplicated, block: B:91:0x0146  */
    /* JADX WARN: Code duplicated, block: B:95:0x0153 A[EDGE_INSN: B:132:0x0153->B:95:0x0153 BREAK  A[LOOP:1: B:74:0x0107->B:135:0x0107]] */
    /* JADX WARN: Code duplicated, block: B:97:0x015b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:99:0x015e A[DONT_INVERT] */
    /* JADX WARN: Instruction removed from duplicated block: B:103:0x016c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:105:0x0189, please report this as an issue */
    public static boolean detectCrossedWriteBoundary(RawJobDiskFacts rawJobDiskFacts, RomProfile romProfile) {
        Iterator it;
        LinesIterator linesIterator;
        String string;
        Object objCreateFailure;
        JSONObject jSONObject;
        String strOptString;
        String strTrimEnd;
        boolean z = rawJobDiskFacts.isOemContract;
        String str = rawJobDiskFacts.executionJsonlRaw;
        String str2 = rawJobDiskFacts.executorStateRaw;
        Map map = rawJobDiskFacts.entries;
        boolean z2 = z || (romProfile != null && romProfile.getOemEngine());
        boolean z3 = rawJobDiskFacts.isVivoContract || (romProfile != null && romProfile.isVivo());
        String str3 = rawJobDiskFacts.engineStepRaw;
        String strSubstringAfterLast$default = (str3 == null || (strTrimEnd = StringsKt.trimEnd(str3, '\n')) == null) ? null : StringsKt.substringAfterLast$default(strTrimEnd, '\n');
        if (strSubstringAfterLast$default == null) {
            strSubstringAfterLast$default = "";
        }
        for (String str4 : map.keySet()) {
            if (!TIER2_MUTATION_MARKERS.contains(str4)) {
                if (Intrinsics.areEqual(str4, "engine.step")) {
                    if (VIVO_STARTED_STEPS.contains(strSubstringAfterLast$default) || (z2 && !z3)) {
                    }
                } else if ((!z2 || !OEM_TIER2_MUTATION_MARKERS.contains(str4)) && (!StringsKt__StringsJVMKt.startsWith(str4, "operation.", false) || str4.equals("operation.prepare"))) {
                    if (StringsKt__StringsJVMKt.endsWith(str4, ".requested", false) || StringsKt__StringsJVMKt.endsWith(str4, ".ok", false)) {
                        if (NON_IMAGE_REQUESTED_OR_OK.contains(str4) || StringsKt__StringsJVMKt.startsWith(str4, "boot-check-", false) || StringsKt__StringsJVMKt.startsWith(str4, "interrupted-access-", false)) {
                        }
                    }
                }
            }
            return true;
        }
        if (str2 == null) {
            if (map.containsKey("executor.state")) {
                if (str == null) {
                    if (map.containsKey("execution.jsonl")) {
                        if (romProfile != null) {
                            for (RomImage romImage : romProfile.images) {
                                if (!map.containsKey(romImage.name + ".requested")) {
                                    if (map.containsKey(romImage.name + ".ok")) {
                                    }
                                }
                            }
                        }
                        return false;
                    }
                    if (romProfile != null) {
                        while (r13.hasNext()) {
                            if (!map.containsKey(romImage.name + ".requested")) {
                                if (map.containsKey(romImage.name + ".ok")) {
                                }
                            }
                        }
                    }
                    return false;
                }
                it = StringsKt.lineSequence(str).iterator();
                while (true) {
                    linesIterator = (LinesIterator) it;
                    if (!linesIterator.hasNext()) {
                        break;
                        break;
                    }
                    string = StringsKt.trim((String) linesIterator.next()).toString();
                    if (string.length() != 0) {
                        objCreateFailure = new JSONObject(string);
                        if (objCreateFailure instanceof Result.Failure) {
                            objCreateFailure = null;
                        }
                        jSONObject = (JSONObject) objCreateFailure;
                        if (jSONObject != null) {
                            strOptString = jSONObject.optString("verb");
                            if (strOptString.length() == 0) {
                                strOptString = jSONObject.optString("operation");
                            }
                            if (!Intrinsics.areEqual(strOptString, "prepare")) {
                            }
                        }
                    }
                }
                if (map.containsKey("execution.jsonl")) {
                    if (romProfile != null) {
                        while (r13.hasNext()) {
                            if (!map.containsKey(romImage.name + ".requested")) {
                                if (map.containsKey(romImage.name + ".ok")) {
                                }
                            }
                        }
                    }
                    return false;
                }
                if (romProfile != null) {
                    while (r13.hasNext()) {
                        if (!map.containsKey(romImage.name + ".requested")) {
                            if (map.containsKey(romImage.name + ".ok")) {
                            }
                        }
                    }
                }
                return false;
            }
            if (str == null) {
                if (map.containsKey("execution.jsonl")) {
                    if (romProfile != null) {
                        while (r13.hasNext()) {
                            if (!map.containsKey(romImage.name + ".requested")) {
                                if (map.containsKey(romImage.name + ".ok")) {
                                }
                            }
                        }
                    }
                    return false;
                }
                if (romProfile != null) {
                    while (r13.hasNext()) {
                        if (!map.containsKey(romImage.name + ".requested")) {
                            if (map.containsKey(romImage.name + ".ok")) {
                            }
                        }
                    }
                }
                return false;
            }
            it = StringsKt.lineSequence(str).iterator();
            while (true) {
                linesIterator = (LinesIterator) it;
                if (!linesIterator.hasNext()) {
                    break;
                    break;
                }
                string = StringsKt.trim((String) linesIterator.next()).toString();
                if (string.length() != 0) {
                    objCreateFailure = new JSONObject(string);
                    if (objCreateFailure instanceof Result.Failure) {
                        objCreateFailure = null;
                    }
                    jSONObject = (JSONObject) objCreateFailure;
                    if (jSONObject != null) {
                        strOptString = jSONObject.optString("verb");
                        if (strOptString.length() == 0) {
                            strOptString = jSONObject.optString("operation");
                        }
                        if (!Intrinsics.areEqual(strOptString, "prepare")) {
                        }
                    }
                }
            }
            if (map.containsKey("execution.jsonl")) {
                if (romProfile != null) {
                    while (r13.hasNext()) {
                        if (!map.containsKey(romImage.name + ".requested")) {
                            if (map.containsKey(romImage.name + ".ok")) {
                            }
                        }
                    }
                }
                return false;
            }
            if (romProfile != null) {
                while (r13.hasNext()) {
                    if (!map.containsKey(romImage.name + ".requested")) {
                        if (map.containsKey(romImage.name + ".ok")) {
                        }
                    }
                }
            }
            return false;
        }
        List listLines = StringsKt.lines(StringsKt.trimEnd(str2, '\r', '\n'));
        if (listLines.size() >= 7 && Intrinsics.areEqual(listLines.get(0), "CMT_OPERATION_2") && Intrinsics.areEqual(listLines.get(6), "prepare")) {
            if (map.containsKey("executor.state") || str2 != null) {
                if (str == null) {
                    if (map.containsKey("execution.jsonl")) {
                        if (romProfile != null) {
                            while (r13.hasNext()) {
                                if (!map.containsKey(romImage.name + ".requested")) {
                                    if (map.containsKey(romImage.name + ".ok")) {
                                    }
                                }
                            }
                        }
                        return false;
                    }
                    if (romProfile != null) {
                        while (r13.hasNext()) {
                            if (!map.containsKey(romImage.name + ".requested")) {
                                if (map.containsKey(romImage.name + ".ok")) {
                                }
                            }
                        }
                    }
                    return false;
                }
                it = StringsKt.lineSequence(str).iterator();
                while (true) {
                    linesIterator = (LinesIterator) it;
                    if (!linesIterator.hasNext()) {
                        break;
                    }
                    string = StringsKt.trim((String) linesIterator.next()).toString();
                    if (string.length() != 0) {
                        try {
                            objCreateFailure = new JSONObject(string);
                        } catch (Throwable th) {
                            objCreateFailure = ResultKt.createFailure(th);
                        }
                        if (objCreateFailure instanceof Result.Failure) {
                            objCreateFailure = null;
                        }
                        jSONObject = (JSONObject) objCreateFailure;
                        if (jSONObject != null) {
                            strOptString = jSONObject.optString("verb");
                            if (strOptString.length() == 0) {
                                strOptString = jSONObject.optString("operation");
                            }
                            if (!Intrinsics.areEqual(strOptString, "prepare")) {
                            }
                        }
                    }
                }
                if (map.containsKey("execution.jsonl") || str != null) {
                    if (romProfile != null) {
                        while (r13.hasNext()) {
                            if (!map.containsKey(romImage.name + ".requested")) {
                                if (map.containsKey(romImage.name + ".ok")) {
                                }
                            }
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean evaluateCanCancelEngine(RawJobDiskFacts rawJobDiskFacts, RomProfile romProfile, EngineResume engineResume, String str) {
        Object objCreateFailure;
        String str2;
        String str3;
        try {
            boolean zIsOemEngineOwned$default = isOemEngineOwned$default(rawJobDiskFacts);
            if (romProfile.getOemEngine() && zIsOemEngineOwned$default && ArraysKt.toSet(new EngineResume[]{EngineResume.STOP, EngineResume.SOURCE_REBOOTED}).contains(engineResume) && (str2 = rawJobDiskFacts.engineSessionRaw) != null) {
                List listSplit$default = StringsKt.split$default(StringsKt.removeSuffix(str2, "\n"), new char[]{'\n'});
                if (listSplit$default.size() == 5 && Intrinsics.areEqual(listSplit$default.get(0), "CMT_ENGINE_2")) {
                    List listSubList = listSplit$default.subList(1, 3);
                    if (listSubList == null || !listSubList.isEmpty()) {
                        Iterator it = listSubList.iterator();
                        do {
                            if (it.hasNext()) {
                            }
                        } while (HEX64.matches((String) it.next()));
                    }
                    Set set = KeepDataFinish.temporarySuHashes;
                    if (!KeepDataFinish.validBootStamp((String) listSplit$default.get(3)) || !ArraysKt.toSet(new String[]{"a", "b"}).contains(listSplit$default.get(4)) || !StringsKt__StringsJVMKt.equals(str, (String) listSplit$default.get(4)) || (str3 = rawJobDiskFacts.engineStepRaw) == null || !StringsKt__StringsJVMKt.startsWith(str3, str2, false) || !UnsignedKt.listOf((Object[]) new String[]{"guard\n", "verify\n", "update\n", "readback\n", "activate_guard\n"}).contains(StringsKt.removePrefix(str2, str3))) {
                        break;
                        break;
                        break;
                        break;
                        break;
                        break;
                    }
                    List listListOf = UnsignedKt.listOf((Object[]) new String[]{"engine.switch.requested", "engine.activated", "activated.ok", "apex.late.requested", "apex.late.ok", "engine.trust.failed", "done"});
                    if (!listListOf.isEmpty()) {
                        Iterator it2 = listListOf.iterator();
                        while (it2.hasNext()) {
                            if (rawJobDiskFacts.has((String) it2.next())) {
                                break;
                            }
                        }
                    }
                    objCreateFailure = Boolean.valueOf(Intrinsics.areEqual(rawJobDiskFacts.contractHasCapacity, Boolean.FALSE));
                    Object obj = Boolean.FALSE;
                    if (objCreateFailure instanceof Result.Failure) {
                        objCreateFailure = obj;
                    }
                    return ((Boolean) objCreateFailure).booleanValue();
                }
            }
            return false;
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
    }

    public static boolean evaluateEngineCancelled(RawJobDiskFacts rawJobDiskFacts) {
        Object objCreateFailure;
        try {
            File file = rawJobDiskFacts.jobDir;
            if (file != null) {
                if (!rawJobDiskFacts.isOemContract) {
                    throw new IllegalStateException("Check failed.");
                }
                String str = rawJobDiskFacts.engineCancelledRaw;
                if (str != null) {
                    JSONObject jSONObject = new JSONObject(str);
                    String str2 = rawJobDiskFacts.profileSha;
                    str2.getClass();
                    String str3 = rawJobDiskFacts.effectiveContractSha;
                    str3.getClass();
                    String str4 = rawJobDiskFacts.sessionSha;
                    str4.getClass();
                    String str5 = rawJobDiskFacts.usersProfileRaw;
                    str5.getClass();
                    Charset charset = Charsets.UTF_8;
                    byte[] bytes = str5.getBytes(charset);
                    bytes.getClass();
                    if (!RomProfileKt.sha256(bytes).equals(str2)) {
                        throw new IllegalStateException("Check failed.");
                    }
                    byte[] bytes2 = str5.getBytes(charset);
                    bytes2.getClass();
                    RomProfile romProfile = new RomProfile(bytes2, null, null, null, null, 30);
                    if (!romProfile.getOemEngine() || !Intrinsics.areEqual(romProfile.effectiveContractHash, str3)) {
                        throw new IllegalStateException("Check failed.");
                    }
                    String str6 = rawJobDiskFacts.effectiveContractRaw;
                    str6.getClass();
                    byte[] bytes3 = str6.getBytes(charset);
                    bytes3.getClass();
                    if (!RomProfileKt.sha256(bytes3).equals(str3)) {
                        throw new IllegalStateException("Check failed.");
                    }
                    String str7 = rawJobDiskFacts.sessionPlanRaw;
                    str7.getClass();
                    byte[] bytes4 = str7.getBytes(charset);
                    bytes4.getClass();
                    if (!RomProfileKt.sha256(bytes4).equals(str4)) {
                        throw new IllegalStateException("Check failed.");
                    }
                    String str8 = rawJobDiskFacts.engineSessionRaw;
                    str8.getClass();
                    List listSplit$default = StringsKt.split$default(StringsKt.removeSuffix(str8, "\n"), new char[]{'\n'});
                    if (listSplit$default.size() == 5 && Intrinsics.areEqual(listSplit$default.get(0), "CMT_ENGINE_2")) {
                        Set set = KeepDataFinish.temporarySuHashes;
                        if (KeepDataFinish.validBootStamp((String) listSplit$default.get(3))) {
                            String boundedText = TuplesKt.readBoundedText(file, "contract.json", 262144);
                            boundedText.getClass();
                            String boundedText2 = TuplesKt.readBoundedText(file, "engine.approval", 1024);
                            boundedText2.getClass();
                            Object obj = listSplit$default.get(1);
                            byte[] bytes5 = boundedText.getBytes(charset);
                            bytes5.getClass();
                            if (Intrinsics.areEqual(obj, RomProfileKt.sha256(bytes5))) {
                                Object obj2 = listSplit$default.get(2);
                                byte[] bytes6 = boundedText2.getBytes(charset);
                                bytes6.getClass();
                                if (Intrinsics.areEqual(obj2, RomProfileKt.sha256(bytes6))) {
                                    if (jSONObject.getInt("schema") == 1 && Intrinsics.areEqual(jSONObject.getString("phase"), "CANCELLED") && Intrinsics.areEqual(jSONObject.getString("session"), file.getName()) && Intrinsics.areEqual(jSONObject.getString("profileSha256"), str2) && Intrinsics.areEqual(jSONObject.getString("contractSha256"), str3) && Intrinsics.areEqual(jSONObject.getString("planSha256"), str4)) {
                                        String string = jSONObject.getString("engineSessionSha256");
                                        byte[] bytes7 = str8.getBytes(charset);
                                        bytes7.getClass();
                                        if (Intrinsics.areEqual(string, RomProfileKt.sha256(bytes7)) && Intrinsics.areEqual(jSONObject.getString("sourceSlot"), listSplit$default.get(4)) && Intrinsics.areEqual(listSplit$default.get(4), rawJobDiskFacts.sourceSlot) && ArraysKt.toSet(new String[]{"a", "b"}).contains(listSplit$default.get(4))) {
                                            String string2 = jSONObject.getString("bootStamp");
                                            string2.getClass();
                                            if (!KeepDataFinish.validBootStamp(string2) || jSONObject.getBoolean("bootChanged") != (!string2.equals(listSplit$default.get(3)))) {
                                                throw new IllegalStateException("Check failed.");
                                            }
                                            if (!Intrinsics.areEqual(jSONObject.getString("engine"), "IDLE") || jSONObject.getInt("snapshot") != 0 || jSONObject.getInt("merge") != 0) {
                                                throw new IllegalStateException("Check failed.");
                                            }
                                            Iterator it = UnsignedKt.listOf((Object[]) new String[]{"bcbEmpty", "sourceSuccessful", "hashesUnchanged", "gptUnchanged", "stockCert", "allocationsReleased"}).iterator();
                                            while (it.hasNext()) {
                                                if (!jSONObject.getBoolean((String) it.next())) {
                                                    throw new IllegalStateException("Check failed.");
                                                }
                                            }
                                            String string3 = jSONObject.getString("helperSha256");
                                            Regex regex = HEX64;
                                            string3.getClass();
                                            if (!regex.matches(string3)) {
                                                throw new IllegalStateException("Check failed.");
                                            }
                                            String str9 = rawJobDiskFacts.executorRequestRaw;
                                            str9.getClass();
                                            List listLines = StringsKt.lines(StringsKt.trimEnd(str9).toString());
                                            if (listLines.size() != 7 || !CollectionsKt.take(listLines, 5).equals(UnsignedKt.listOf((Object[]) new String[]{"CMT_EXECUTOR_REQUEST_2", str2, str3, str4, string3}))) {
                                                throw new IllegalStateException("Check failed.");
                                            }
                                            String str10 = rawJobDiskFacts.operationEngineCancelRaw;
                                            str10.getClass();
                                            List listLines2 = StringsKt.lines(StringsKt.trimEnd(str10).toString());
                                            if (listLines2.size() == 11) {
                                                List listTake = CollectionsKt.take(listLines2, 8);
                                                String str11 = file.getName() + "|" + str2 + "|" + str3 + "|" + str4 + "|engine_cancel";
                                                Charset charset2 = Charsets.UTF_8;
                                                byte[] bytes8 = str11.getBytes(charset2);
                                                bytes8.getClass();
                                                if (listTake.equals(UnsignedKt.listOf((Object[]) new String[]{"CMT_OPERATION_2", RomProfileKt.sha256(bytes8), str2, str3, str4, string3, "engine_cancel", "14"})) && HEX32.matches((CharSequence) listLines2.get(8)) && Intrinsics.areEqual(listLines2.get(9), "COMMITTED")) {
                                                    Object obj3 = listLines2.get(10);
                                                    byte[] bytes9 = str.getBytes(charset2);
                                                    bytes9.getClass();
                                                    if (Intrinsics.areEqual(obj3, RomProfileKt.sha256(bytes9))) {
                                                        List listListOf = UnsignedKt.listOf((Object[]) new String[]{"engine.switch.requested", "engine.activated", "activated.ok", "done"});
                                                        if (!listListOf.isEmpty()) {
                                                            Iterator it2 = listListOf.iterator();
                                                            while (it2.hasNext()) {
                                                                if (rawJobDiskFacts.has((String) it2.next())) {
                                                                    throw new IllegalStateException("Check failed.");
                                                                }
                                                            }
                                                        }
                                                        objCreateFailure = Boolean.TRUE;
                                                        Object obj4 = Boolean.FALSE;
                                                        if (objCreateFailure instanceof Result.Failure) {
                                                            objCreateFailure = obj4;
                                                        }
                                                        return ((Boolean) objCreateFailure).booleanValue();
                                                    }
                                                }
                                            }
                                            throw new IllegalStateException("Check failed.");
                                        }
                                    }
                                    throw new IllegalStateException("Check failed.");
                                }
                            }
                            throw new IllegalStateException("Check failed.");
                        }
                    }
                    throw new IllegalStateException("Check failed.");
                }
            }
            return false;
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
    }

    public static boolean evaluateIncompleteLauncherPrepare(File file, RawJobDiskFacts rawJobDiskFacts, boolean z) {
        Object objCreateFailure;
        int i;
        String str;
        String str2;
        String str3;
        String str4;
        Regex regex = HEX64;
        if (!z) {
            return false;
        }
        try {
            boolean zIsOemEngineOwned$default = isOemEngineOwned$default(rawJobDiskFacts);
            Map map = rawJobDiskFacts.entries;
            if (zIsOemEngineOwned$default) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            String boundedText = TuplesKt.readBoundedText(file, "users.apk.sha", 128);
            String string = boundedText != null ? StringsKt.trim(boundedText).toString() : null;
            String str5 = "";
            if (string == null) {
                string = "";
            }
            if (!regex.matches(string)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            LinkedHashSet linkedHashSetPlus = SetsKt.plus(SetsKt.plus(SetsKt.plus(TIER1_PREWRITE_MARKERS, TIER2_MUTATION_MARKERS), OEM_TIER2_MUTATION_MARKERS), ArraysKt.toSet(new String[]{"users.prepared.json", "ota.prepare.ok", "prepare.apk", "prepare.apk.sha", "preservation-private", "preservation.backup.json", "preservation.prepared.json", "art-source.json"}));
            if (!linkedHashSetPlus.isEmpty()) {
                Iterator it = linkedHashSetPlus.iterator();
                while (it.hasNext()) {
                    if (rawJobDiskFacts.has((String) it.next())) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                }
            }
            String str6 = rawJobDiskFacts.profileSha;
            if (str6 == null) {
                str6 = "";
            }
            String str7 = rawJobDiskFacts.effectiveContractSha;
            if (str7 == null) {
                str7 = "";
            }
            String str8 = rawJobDiskFacts.sessionSha;
            if (str8 != null) {
                str5 = str8;
            }
            List listListOf = UnsignedKt.listOf((Object[]) new String[]{str6, str7, str5});
            if (!listListOf.isEmpty()) {
                Iterator it2 = listListOf.iterator();
                while (it2.hasNext()) {
                    if (!regex.matches((String) it2.next())) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                }
            }
            if (!Intrinsics.areEqual(TuplesKt.readBoundedText(file, "ota.prepare.requested", PSKKeyManager.MAX_KEY_LENGTH_BYTES), str6 + "\n" + str7 + "\n" + str5 + "\n")) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            Iterator it3 = UnsignedKt.listOf((Object[]) new String[]{"ota.before.json", "ota.after.json"}).iterator();
            while (true) {
                long j = 1;
                if (it3.hasNext()) {
                    String str9 = (String) it3.next();
                    if (rawJobDiskFacts.isRegular(str9)) {
                        long jSizeOf = rawJobDiskFacts.sizeOf(str9);
                        if (1 > jSizeOf || jSizeOf >= 262145) {
                        }
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                if (map.containsKey("users.before.json")) {
                    if (rawJobDiskFacts.isRegular("users.before.json")) {
                        long jSizeOf2 = rawJobDiskFacts.sizeOf("users.before.json");
                        if (1 <= jSizeOf2 && jSizeOf2 < 2097153) {
                            String str10 = str5;
                            i = 1;
                            str = str10;
                            String str11 = str6;
                            String str12 = str7;
                            evaluateIncompleteLauncherPrepare$lambda$68$requireBound(file, str11, str12, str, new JSONObject(FilesKt.readText(new File(file, "users.before.json"), Charsets.UTF_8)), string);
                            str2 = string;
                            str3 = str11;
                            str4 = str12;
                            j = 1;
                        }
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                String str13 = str5;
                i = 1;
                str = str13;
                String str14 = str6;
                str2 = string;
                Set setKeySet = map.keySet();
                ArrayList arrayList = new ArrayList();
                Iterator it4 = setKeySet.iterator();
                while (it4.hasNext()) {
                    MatcherMatchResult matcherMatchResultMatchEntire = LAUNCHER_BACKUP_RE.matchEntire((String) it4.next());
                    if (matcherMatchResultMatchEntire != null) {
                        arrayList.add(matcherMatchResultMatchEntire);
                    }
                }
                if (arrayList.size() != 1) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                String str15 = (String) ((ReversedListReadOnly) ((MatcherMatchResult) CollectionsKt.single(arrayList)).getGroupValues()).get(1);
                if (!Intrinsics.areEqual(str15, str2)) {
                    byte[] bytes = str15.getBytes(Charsets.UTF_8);
                    bytes.getClass();
                    String str16 = "users.apk.sha.before-" + RomProfileKt.sha256(bytes);
                    if (rawJobDiskFacts.isRegular(str16)) {
                        String boundedText2 = TuplesKt.readBoundedText(file, str16, PSKKeyManager.MAX_KEY_LENGTH_BYTES);
                        if (Intrinsics.areEqual(boundedText2 != null ? StringsKt.trim(boundedText2).toString() : null, str15)) {
                        }
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                File file2 = new File(file, ((MatcherMatchResult) CollectionsKt.single(arrayList)).getValue() + "/users.before.json");
                if (Files.isRegularFile(file2.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                    long length = file2.length();
                    if (1 <= length && length < 2097153) {
                        JSONObject jSONObject = new JSONObject(FilesKt.readText(file2, Charsets.UTF_8));
                        str3 = str14;
                        str4 = str7;
                        evaluateIncompleteLauncherPrepare$lambda$68$requireBound(file, str3, str4, str, jSONObject, str15);
                    }
                }
                throw new IllegalArgumentException("Failed requirement.");
                boolean z2 = false;
                for (Map.Entry entry : map.entrySet()) {
                    String str17 = (String) entry.getKey();
                    DiskEntryMeta diskEntryMeta = (DiskEntryMeta) entry.getValue();
                    MatcherMatchResult matcherMatchResultMatchEntire2 = USER_ALL_RE.matchEntire(str17);
                    if (matcherMatchResultMatchEntire2 != null) {
                        int i2 = Integer.parseInt((String) ((ReversedListReadOnly) matcherMatchResultMatchEntire2.getGroupValues()).get(i));
                        String str18 = (String) ((ReversedListReadOnly) matcherMatchResultMatchEntire2.getGroupValues()).get(2);
                        if (i2 != 0 && (995 > i2 || i2 >= 1000)) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        boolean z3 = diskEntryMeta.kind == EntryKind.REGULAR;
                        long j2 = diskEntryMeta.size;
                        if (!z3) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        int iHashCode = str18.hashCode();
                        if (iHashCode != -1407250528) {
                            if (iHashCode != -1183762788) {
                                if (iHashCode == 106940740 && str18.equals("proof") && (i2 != 0 || j > j2 || j2 >= 16385)) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                            } else if (str18.equals("intent")) {
                                if (j > j2 || j2 >= 16385) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                JSONObject jSONObject2 = new JSONObject(FilesKt.readText(new File(file, str17), Charsets.UTF_8));
                                String str19 = str2;
                                evaluateIncompleteLauncherPrepare$lambda$68$requireBound(file, str3, str4, str, jSONObject2, str19);
                                str2 = str19;
                                if (jSONObject2.getInt("userId") != i2) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                            }
                        } else if (str18.equals("launcher")) {
                            if (995 > i2 || i2 >= 1000 || j > j2 || j2 >= 1025) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            JSONObject jSONObject3 = new JSONObject(FilesKt.readText(new File(file, str17), Charsets.UTF_8));
                            if (jSONObject3.getInt("userId") != i2 || jSONObject3.getInt("before") != 0 || jSONObject3.getInt("after") != 2) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            if (Intrinsics.areEqual(jSONObject3.getString("state"), "INTENT")) {
                                z2 = true;
                            }
                        }
                    }
                    i = 1;
                }
                if (!z2) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                objCreateFailure = Boolean.TRUE;
                break;
            }
            Object obj = Boolean.FALSE;
            if (objCreateFailure instanceof Result.Failure) {
                objCreateFailure = obj;
            }
            return ((Boolean) objCreateFailure).booleanValue();
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
    }

    public static final void evaluateIncompleteLauncherPrepare$lambda$68$requireBound(File file, String str, String str2, String str3, JSONObject jSONObject, String str4) {
        if (Intrinsics.areEqual(jSONObject.getString("session"), file.getName()) && Intrinsics.areEqual(jSONObject.getString("profileSha256"), str) && Intrinsics.areEqual(jSONObject.getString("contractSha256"), str2) && Intrinsics.areEqual(jSONObject.getString("planSha256"), str3) && Intrinsics.areEqual(jSONObject.getString("probeApkSha256"), str4)) {
            return;
        }
        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:112:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:116:0x01fa A[Catch: all -> 0x033a, TryCatch #0 {all -> 0x033a, blocks: (B:3:0x0006, B:7:0x0011, B:9:0x0015, B:12:0x001b, B:15:0x0023, B:18:0x002d, B:20:0x0031, B:24:0x003f, B:27:0x0047, B:30:0x005c, B:33:0x0068, B:36:0x0074, B:38:0x007a, B:40:0x0080, B:42:0x0086, B:51:0x00dd, B:53:0x00e7, B:68:0x012b, B:70:0x0131, B:73:0x0141, B:77:0x0153, B:80:0x015b, B:82:0x016e, B:84:0x0178, B:86:0x0182, B:89:0x0190, B:92:0x019a, B:95:0x01a0, B:97:0x01b4, B:99:0x01be, B:103:0x01cb, B:105:0x01d1, B:107:0x01db, B:109:0x01e5, B:116:0x01fa, B:118:0x0202, B:121:0x0208, B:122:0x0210, B:124:0x0219, B:127:0x022e, B:129:0x023f, B:130:0x0245, B:132:0x024b, B:134:0x0251, B:137:0x025e, B:139:0x0264, B:142:0x026c, B:144:0x0272, B:147:0x0278, B:149:0x0292, B:151:0x029e, B:153:0x02a6, B:162:0x02c7, B:164:0x02d5, B:168:0x02ef, B:171:0x02f6, B:174:0x0303, B:176:0x0309, B:179:0x030e, B:181:0x0314, B:184:0x031b, B:156:0x02ad, B:157:0x02b1, B:159:0x02b7, B:187:0x0336, B:56:0x00f1, B:57:0x00f5, B:59:0x00fb, B:61:0x0109, B:63:0x0111, B:65:0x0119, B:45:0x00c5, B:46:0x00c9, B:48:0x00cf), top: B:197:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x0202 A[Catch: all -> 0x033a, TryCatch #0 {all -> 0x033a, blocks: (B:3:0x0006, B:7:0x0011, B:9:0x0015, B:12:0x001b, B:15:0x0023, B:18:0x002d, B:20:0x0031, B:24:0x003f, B:27:0x0047, B:30:0x005c, B:33:0x0068, B:36:0x0074, B:38:0x007a, B:40:0x0080, B:42:0x0086, B:51:0x00dd, B:53:0x00e7, B:68:0x012b, B:70:0x0131, B:73:0x0141, B:77:0x0153, B:80:0x015b, B:82:0x016e, B:84:0x0178, B:86:0x0182, B:89:0x0190, B:92:0x019a, B:95:0x01a0, B:97:0x01b4, B:99:0x01be, B:103:0x01cb, B:105:0x01d1, B:107:0x01db, B:109:0x01e5, B:116:0x01fa, B:118:0x0202, B:121:0x0208, B:122:0x0210, B:124:0x0219, B:127:0x022e, B:129:0x023f, B:130:0x0245, B:132:0x024b, B:134:0x0251, B:137:0x025e, B:139:0x0264, B:142:0x026c, B:144:0x0272, B:147:0x0278, B:149:0x0292, B:151:0x029e, B:153:0x02a6, B:162:0x02c7, B:164:0x02d5, B:168:0x02ef, B:171:0x02f6, B:174:0x0303, B:176:0x0309, B:179:0x030e, B:181:0x0314, B:184:0x031b, B:156:0x02ad, B:157:0x02b1, B:159:0x02b7, B:187:0x0336, B:56:0x00f1, B:57:0x00f5, B:59:0x00fb, B:61:0x0109, B:63:0x0111, B:65:0x0119, B:45:0x00c5, B:46:0x00c9, B:48:0x00cf), top: B:197:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x0206 A[EDGE_INSN: B:120:0x0206->B:189:0x0339 BREAK  A[LOOP:3: B:46:0x00c9->B:222:?]] */
    /* JADX WARN: Code duplicated, block: B:121:0x0208 A[Catch: all -> 0x033a, TryCatch #0 {all -> 0x033a, blocks: (B:3:0x0006, B:7:0x0011, B:9:0x0015, B:12:0x001b, B:15:0x0023, B:18:0x002d, B:20:0x0031, B:24:0x003f, B:27:0x0047, B:30:0x005c, B:33:0x0068, B:36:0x0074, B:38:0x007a, B:40:0x0080, B:42:0x0086, B:51:0x00dd, B:53:0x00e7, B:68:0x012b, B:70:0x0131, B:73:0x0141, B:77:0x0153, B:80:0x015b, B:82:0x016e, B:84:0x0178, B:86:0x0182, B:89:0x0190, B:92:0x019a, B:95:0x01a0, B:97:0x01b4, B:99:0x01be, B:103:0x01cb, B:105:0x01d1, B:107:0x01db, B:109:0x01e5, B:116:0x01fa, B:118:0x0202, B:121:0x0208, B:122:0x0210, B:124:0x0219, B:127:0x022e, B:129:0x023f, B:130:0x0245, B:132:0x024b, B:134:0x0251, B:137:0x025e, B:139:0x0264, B:142:0x026c, B:144:0x0272, B:147:0x0278, B:149:0x0292, B:151:0x029e, B:153:0x02a6, B:162:0x02c7, B:164:0x02d5, B:168:0x02ef, B:171:0x02f6, B:174:0x0303, B:176:0x0309, B:179:0x030e, B:181:0x0314, B:184:0x031b, B:156:0x02ad, B:157:0x02b1, B:159:0x02b7, B:187:0x0336, B:56:0x00f1, B:57:0x00f5, B:59:0x00fb, B:61:0x0109, B:63:0x0111, B:65:0x0119, B:45:0x00c5, B:46:0x00c9, B:48:0x00cf), top: B:197:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x0219 A[Catch: all -> 0x033a, TryCatch #0 {all -> 0x033a, blocks: (B:3:0x0006, B:7:0x0011, B:9:0x0015, B:12:0x001b, B:15:0x0023, B:18:0x002d, B:20:0x0031, B:24:0x003f, B:27:0x0047, B:30:0x005c, B:33:0x0068, B:36:0x0074, B:38:0x007a, B:40:0x0080, B:42:0x0086, B:51:0x00dd, B:53:0x00e7, B:68:0x012b, B:70:0x0131, B:73:0x0141, B:77:0x0153, B:80:0x015b, B:82:0x016e, B:84:0x0178, B:86:0x0182, B:89:0x0190, B:92:0x019a, B:95:0x01a0, B:97:0x01b4, B:99:0x01be, B:103:0x01cb, B:105:0x01d1, B:107:0x01db, B:109:0x01e5, B:116:0x01fa, B:118:0x0202, B:121:0x0208, B:122:0x0210, B:124:0x0219, B:127:0x022e, B:129:0x023f, B:130:0x0245, B:132:0x024b, B:134:0x0251, B:137:0x025e, B:139:0x0264, B:142:0x026c, B:144:0x0272, B:147:0x0278, B:149:0x0292, B:151:0x029e, B:153:0x02a6, B:162:0x02c7, B:164:0x02d5, B:168:0x02ef, B:171:0x02f6, B:174:0x0303, B:176:0x0309, B:179:0x030e, B:181:0x0314, B:184:0x031b, B:156:0x02ad, B:157:0x02b1, B:159:0x02b7, B:187:0x0336, B:56:0x00f1, B:57:0x00f5, B:59:0x00fb, B:61:0x0109, B:63:0x0111, B:65:0x0119, B:45:0x00c5, B:46:0x00c9, B:48:0x00cf), top: B:197:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x023f A[Catch: all -> 0x033a, TryCatch #0 {all -> 0x033a, blocks: (B:3:0x0006, B:7:0x0011, B:9:0x0015, B:12:0x001b, B:15:0x0023, B:18:0x002d, B:20:0x0031, B:24:0x003f, B:27:0x0047, B:30:0x005c, B:33:0x0068, B:36:0x0074, B:38:0x007a, B:40:0x0080, B:42:0x0086, B:51:0x00dd, B:53:0x00e7, B:68:0x012b, B:70:0x0131, B:73:0x0141, B:77:0x0153, B:80:0x015b, B:82:0x016e, B:84:0x0178, B:86:0x0182, B:89:0x0190, B:92:0x019a, B:95:0x01a0, B:97:0x01b4, B:99:0x01be, B:103:0x01cb, B:105:0x01d1, B:107:0x01db, B:109:0x01e5, B:116:0x01fa, B:118:0x0202, B:121:0x0208, B:122:0x0210, B:124:0x0219, B:127:0x022e, B:129:0x023f, B:130:0x0245, B:132:0x024b, B:134:0x0251, B:137:0x025e, B:139:0x0264, B:142:0x026c, B:144:0x0272, B:147:0x0278, B:149:0x0292, B:151:0x029e, B:153:0x02a6, B:162:0x02c7, B:164:0x02d5, B:168:0x02ef, B:171:0x02f6, B:174:0x0303, B:176:0x0309, B:179:0x030e, B:181:0x0314, B:184:0x031b, B:156:0x02ad, B:157:0x02b1, B:159:0x02b7, B:187:0x0336, B:56:0x00f1, B:57:0x00f5, B:59:0x00fb, B:61:0x0109, B:63:0x0111, B:65:0x0119, B:45:0x00c5, B:46:0x00c9, B:48:0x00cf), top: B:197:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x025e A[Catch: all -> 0x033a, EDGE_INSN: B:199:0x025e->B:137:0x025e BREAK  A[LOOP:0: B:122:0x0210->B:205:0x0210], TryCatch #0 {all -> 0x033a, blocks: (B:3:0x0006, B:7:0x0011, B:9:0x0015, B:12:0x001b, B:15:0x0023, B:18:0x002d, B:20:0x0031, B:24:0x003f, B:27:0x0047, B:30:0x005c, B:33:0x0068, B:36:0x0074, B:38:0x007a, B:40:0x0080, B:42:0x0086, B:51:0x00dd, B:53:0x00e7, B:68:0x012b, B:70:0x0131, B:73:0x0141, B:77:0x0153, B:80:0x015b, B:82:0x016e, B:84:0x0178, B:86:0x0182, B:89:0x0190, B:92:0x019a, B:95:0x01a0, B:97:0x01b4, B:99:0x01be, B:103:0x01cb, B:105:0x01d1, B:107:0x01db, B:109:0x01e5, B:116:0x01fa, B:118:0x0202, B:121:0x0208, B:122:0x0210, B:124:0x0219, B:127:0x022e, B:129:0x023f, B:130:0x0245, B:132:0x024b, B:134:0x0251, B:137:0x025e, B:139:0x0264, B:142:0x026c, B:144:0x0272, B:147:0x0278, B:149:0x0292, B:151:0x029e, B:153:0x02a6, B:162:0x02c7, B:164:0x02d5, B:168:0x02ef, B:171:0x02f6, B:174:0x0303, B:176:0x0309, B:179:0x030e, B:181:0x0314, B:184:0x031b, B:156:0x02ad, B:157:0x02b1, B:159:0x02b7, B:187:0x0336, B:56:0x00f1, B:57:0x00f5, B:59:0x00fb, B:61:0x0109, B:63:0x0111, B:65:0x0119, B:45:0x00c5, B:46:0x00c9, B:48:0x00cf), top: B:197:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x0264 A[Catch: all -> 0x033a, TryCatch #0 {all -> 0x033a, blocks: (B:3:0x0006, B:7:0x0011, B:9:0x0015, B:12:0x001b, B:15:0x0023, B:18:0x002d, B:20:0x0031, B:24:0x003f, B:27:0x0047, B:30:0x005c, B:33:0x0068, B:36:0x0074, B:38:0x007a, B:40:0x0080, B:42:0x0086, B:51:0x00dd, B:53:0x00e7, B:68:0x012b, B:70:0x0131, B:73:0x0141, B:77:0x0153, B:80:0x015b, B:82:0x016e, B:84:0x0178, B:86:0x0182, B:89:0x0190, B:92:0x019a, B:95:0x01a0, B:97:0x01b4, B:99:0x01be, B:103:0x01cb, B:105:0x01d1, B:107:0x01db, B:109:0x01e5, B:116:0x01fa, B:118:0x0202, B:121:0x0208, B:122:0x0210, B:124:0x0219, B:127:0x022e, B:129:0x023f, B:130:0x0245, B:132:0x024b, B:134:0x0251, B:137:0x025e, B:139:0x0264, B:142:0x026c, B:144:0x0272, B:147:0x0278, B:149:0x0292, B:151:0x029e, B:153:0x02a6, B:162:0x02c7, B:164:0x02d5, B:168:0x02ef, B:171:0x02f6, B:174:0x0303, B:176:0x0309, B:179:0x030e, B:181:0x0314, B:184:0x031b, B:156:0x02ad, B:157:0x02b1, B:159:0x02b7, B:187:0x0336, B:56:0x00f1, B:57:0x00f5, B:59:0x00fb, B:61:0x0109, B:63:0x0111, B:65:0x0119, B:45:0x00c5, B:46:0x00c9, B:48:0x00cf), top: B:197:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x026c A[Catch: all -> 0x033a, TryCatch #0 {all -> 0x033a, blocks: (B:3:0x0006, B:7:0x0011, B:9:0x0015, B:12:0x001b, B:15:0x0023, B:18:0x002d, B:20:0x0031, B:24:0x003f, B:27:0x0047, B:30:0x005c, B:33:0x0068, B:36:0x0074, B:38:0x007a, B:40:0x0080, B:42:0x0086, B:51:0x00dd, B:53:0x00e7, B:68:0x012b, B:70:0x0131, B:73:0x0141, B:77:0x0153, B:80:0x015b, B:82:0x016e, B:84:0x0178, B:86:0x0182, B:89:0x0190, B:92:0x019a, B:95:0x01a0, B:97:0x01b4, B:99:0x01be, B:103:0x01cb, B:105:0x01d1, B:107:0x01db, B:109:0x01e5, B:116:0x01fa, B:118:0x0202, B:121:0x0208, B:122:0x0210, B:124:0x0219, B:127:0x022e, B:129:0x023f, B:130:0x0245, B:132:0x024b, B:134:0x0251, B:137:0x025e, B:139:0x0264, B:142:0x026c, B:144:0x0272, B:147:0x0278, B:149:0x0292, B:151:0x029e, B:153:0x02a6, B:162:0x02c7, B:164:0x02d5, B:168:0x02ef, B:171:0x02f6, B:174:0x0303, B:176:0x0309, B:179:0x030e, B:181:0x0314, B:184:0x031b, B:156:0x02ad, B:157:0x02b1, B:159:0x02b7, B:187:0x0336, B:56:0x00f1, B:57:0x00f5, B:59:0x00fb, B:61:0x0109, B:63:0x0111, B:65:0x0119, B:45:0x00c5, B:46:0x00c9, B:48:0x00cf), top: B:197:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x0272 A[Catch: all -> 0x033a, TryCatch #0 {all -> 0x033a, blocks: (B:3:0x0006, B:7:0x0011, B:9:0x0015, B:12:0x001b, B:15:0x0023, B:18:0x002d, B:20:0x0031, B:24:0x003f, B:27:0x0047, B:30:0x005c, B:33:0x0068, B:36:0x0074, B:38:0x007a, B:40:0x0080, B:42:0x0086, B:51:0x00dd, B:53:0x00e7, B:68:0x012b, B:70:0x0131, B:73:0x0141, B:77:0x0153, B:80:0x015b, B:82:0x016e, B:84:0x0178, B:86:0x0182, B:89:0x0190, B:92:0x019a, B:95:0x01a0, B:97:0x01b4, B:99:0x01be, B:103:0x01cb, B:105:0x01d1, B:107:0x01db, B:109:0x01e5, B:116:0x01fa, B:118:0x0202, B:121:0x0208, B:122:0x0210, B:124:0x0219, B:127:0x022e, B:129:0x023f, B:130:0x0245, B:132:0x024b, B:134:0x0251, B:137:0x025e, B:139:0x0264, B:142:0x026c, B:144:0x0272, B:147:0x0278, B:149:0x0292, B:151:0x029e, B:153:0x02a6, B:162:0x02c7, B:164:0x02d5, B:168:0x02ef, B:171:0x02f6, B:174:0x0303, B:176:0x0309, B:179:0x030e, B:181:0x0314, B:184:0x031b, B:156:0x02ad, B:157:0x02b1, B:159:0x02b7, B:187:0x0336, B:56:0x00f1, B:57:0x00f5, B:59:0x00fb, B:61:0x0109, B:63:0x0111, B:65:0x0119, B:45:0x00c5, B:46:0x00c9, B:48:0x00cf), top: B:197:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x0276 A[EDGE_INSN: B:146:0x0276->B:189:0x0339 BREAK  A[LOOP:3: B:46:0x00c9->B:222:?]] */
    /* JADX WARN: Code duplicated, block: B:147:0x0278 A[Catch: all -> 0x033a, TryCatch #0 {all -> 0x033a, blocks: (B:3:0x0006, B:7:0x0011, B:9:0x0015, B:12:0x001b, B:15:0x0023, B:18:0x002d, B:20:0x0031, B:24:0x003f, B:27:0x0047, B:30:0x005c, B:33:0x0068, B:36:0x0074, B:38:0x007a, B:40:0x0080, B:42:0x0086, B:51:0x00dd, B:53:0x00e7, B:68:0x012b, B:70:0x0131, B:73:0x0141, B:77:0x0153, B:80:0x015b, B:82:0x016e, B:84:0x0178, B:86:0x0182, B:89:0x0190, B:92:0x019a, B:95:0x01a0, B:97:0x01b4, B:99:0x01be, B:103:0x01cb, B:105:0x01d1, B:107:0x01db, B:109:0x01e5, B:116:0x01fa, B:118:0x0202, B:121:0x0208, B:122:0x0210, B:124:0x0219, B:127:0x022e, B:129:0x023f, B:130:0x0245, B:132:0x024b, B:134:0x0251, B:137:0x025e, B:139:0x0264, B:142:0x026c, B:144:0x0272, B:147:0x0278, B:149:0x0292, B:151:0x029e, B:153:0x02a6, B:162:0x02c7, B:164:0x02d5, B:168:0x02ef, B:171:0x02f6, B:174:0x0303, B:176:0x0309, B:179:0x030e, B:181:0x0314, B:184:0x031b, B:156:0x02ad, B:157:0x02b1, B:159:0x02b7, B:187:0x0336, B:56:0x00f1, B:57:0x00f5, B:59:0x00fb, B:61:0x0109, B:63:0x0111, B:65:0x0119, B:45:0x00c5, B:46:0x00c9, B:48:0x00cf), top: B:197:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:149:0x0292 A[Catch: all -> 0x033a, TryCatch #0 {all -> 0x033a, blocks: (B:3:0x0006, B:7:0x0011, B:9:0x0015, B:12:0x001b, B:15:0x0023, B:18:0x002d, B:20:0x0031, B:24:0x003f, B:27:0x0047, B:30:0x005c, B:33:0x0068, B:36:0x0074, B:38:0x007a, B:40:0x0080, B:42:0x0086, B:51:0x00dd, B:53:0x00e7, B:68:0x012b, B:70:0x0131, B:73:0x0141, B:77:0x0153, B:80:0x015b, B:82:0x016e, B:84:0x0178, B:86:0x0182, B:89:0x0190, B:92:0x019a, B:95:0x01a0, B:97:0x01b4, B:99:0x01be, B:103:0x01cb, B:105:0x01d1, B:107:0x01db, B:109:0x01e5, B:116:0x01fa, B:118:0x0202, B:121:0x0208, B:122:0x0210, B:124:0x0219, B:127:0x022e, B:129:0x023f, B:130:0x0245, B:132:0x024b, B:134:0x0251, B:137:0x025e, B:139:0x0264, B:142:0x026c, B:144:0x0272, B:147:0x0278, B:149:0x0292, B:151:0x029e, B:153:0x02a6, B:162:0x02c7, B:164:0x02d5, B:168:0x02ef, B:171:0x02f6, B:174:0x0303, B:176:0x0309, B:179:0x030e, B:181:0x0314, B:184:0x031b, B:156:0x02ad, B:157:0x02b1, B:159:0x02b7, B:187:0x0336, B:56:0x00f1, B:57:0x00f5, B:59:0x00fb, B:61:0x0109, B:63:0x0111, B:65:0x0119, B:45:0x00c5, B:46:0x00c9, B:48:0x00cf), top: B:197:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:153:0x02a6 A[Catch: all -> 0x033a, TryCatch #0 {all -> 0x033a, blocks: (B:3:0x0006, B:7:0x0011, B:9:0x0015, B:12:0x001b, B:15:0x0023, B:18:0x002d, B:20:0x0031, B:24:0x003f, B:27:0x0047, B:30:0x005c, B:33:0x0068, B:36:0x0074, B:38:0x007a, B:40:0x0080, B:42:0x0086, B:51:0x00dd, B:53:0x00e7, B:68:0x012b, B:70:0x0131, B:73:0x0141, B:77:0x0153, B:80:0x015b, B:82:0x016e, B:84:0x0178, B:86:0x0182, B:89:0x0190, B:92:0x019a, B:95:0x01a0, B:97:0x01b4, B:99:0x01be, B:103:0x01cb, B:105:0x01d1, B:107:0x01db, B:109:0x01e5, B:116:0x01fa, B:118:0x0202, B:121:0x0208, B:122:0x0210, B:124:0x0219, B:127:0x022e, B:129:0x023f, B:130:0x0245, B:132:0x024b, B:134:0x0251, B:137:0x025e, B:139:0x0264, B:142:0x026c, B:144:0x0272, B:147:0x0278, B:149:0x0292, B:151:0x029e, B:153:0x02a6, B:162:0x02c7, B:164:0x02d5, B:168:0x02ef, B:171:0x02f6, B:174:0x0303, B:176:0x0309, B:179:0x030e, B:181:0x0314, B:184:0x031b, B:156:0x02ad, B:157:0x02b1, B:159:0x02b7, B:187:0x0336, B:56:0x00f1, B:57:0x00f5, B:59:0x00fb, B:61:0x0109, B:63:0x0111, B:65:0x0119, B:45:0x00c5, B:46:0x00c9, B:48:0x00cf), top: B:197:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x02ad A[Catch: all -> 0x033a, TryCatch #0 {all -> 0x033a, blocks: (B:3:0x0006, B:7:0x0011, B:9:0x0015, B:12:0x001b, B:15:0x0023, B:18:0x002d, B:20:0x0031, B:24:0x003f, B:27:0x0047, B:30:0x005c, B:33:0x0068, B:36:0x0074, B:38:0x007a, B:40:0x0080, B:42:0x0086, B:51:0x00dd, B:53:0x00e7, B:68:0x012b, B:70:0x0131, B:73:0x0141, B:77:0x0153, B:80:0x015b, B:82:0x016e, B:84:0x0178, B:86:0x0182, B:89:0x0190, B:92:0x019a, B:95:0x01a0, B:97:0x01b4, B:99:0x01be, B:103:0x01cb, B:105:0x01d1, B:107:0x01db, B:109:0x01e5, B:116:0x01fa, B:118:0x0202, B:121:0x0208, B:122:0x0210, B:124:0x0219, B:127:0x022e, B:129:0x023f, B:130:0x0245, B:132:0x024b, B:134:0x0251, B:137:0x025e, B:139:0x0264, B:142:0x026c, B:144:0x0272, B:147:0x0278, B:149:0x0292, B:151:0x029e, B:153:0x02a6, B:162:0x02c7, B:164:0x02d5, B:168:0x02ef, B:171:0x02f6, B:174:0x0303, B:176:0x0309, B:179:0x030e, B:181:0x0314, B:184:0x031b, B:156:0x02ad, B:157:0x02b1, B:159:0x02b7, B:187:0x0336, B:56:0x00f1, B:57:0x00f5, B:59:0x00fb, B:61:0x0109, B:63:0x0111, B:65:0x0119, B:45:0x00c5, B:46:0x00c9, B:48:0x00cf), top: B:197:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:159:0x02b7 A[Catch: all -> 0x033a, TryCatch #0 {all -> 0x033a, blocks: (B:3:0x0006, B:7:0x0011, B:9:0x0015, B:12:0x001b, B:15:0x0023, B:18:0x002d, B:20:0x0031, B:24:0x003f, B:27:0x0047, B:30:0x005c, B:33:0x0068, B:36:0x0074, B:38:0x007a, B:40:0x0080, B:42:0x0086, B:51:0x00dd, B:53:0x00e7, B:68:0x012b, B:70:0x0131, B:73:0x0141, B:77:0x0153, B:80:0x015b, B:82:0x016e, B:84:0x0178, B:86:0x0182, B:89:0x0190, B:92:0x019a, B:95:0x01a0, B:97:0x01b4, B:99:0x01be, B:103:0x01cb, B:105:0x01d1, B:107:0x01db, B:109:0x01e5, B:116:0x01fa, B:118:0x0202, B:121:0x0208, B:122:0x0210, B:124:0x0219, B:127:0x022e, B:129:0x023f, B:130:0x0245, B:132:0x024b, B:134:0x0251, B:137:0x025e, B:139:0x0264, B:142:0x026c, B:144:0x0272, B:147:0x0278, B:149:0x0292, B:151:0x029e, B:153:0x02a6, B:162:0x02c7, B:164:0x02d5, B:168:0x02ef, B:171:0x02f6, B:174:0x0303, B:176:0x0309, B:179:0x030e, B:181:0x0314, B:184:0x031b, B:156:0x02ad, B:157:0x02b1, B:159:0x02b7, B:187:0x0336, B:56:0x00f1, B:57:0x00f5, B:59:0x00fb, B:61:0x0109, B:63:0x0111, B:65:0x0119, B:45:0x00c5, B:46:0x00c9, B:48:0x00cf), top: B:197:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x02d5 A[Catch: all -> 0x033a, TryCatch #0 {all -> 0x033a, blocks: (B:3:0x0006, B:7:0x0011, B:9:0x0015, B:12:0x001b, B:15:0x0023, B:18:0x002d, B:20:0x0031, B:24:0x003f, B:27:0x0047, B:30:0x005c, B:33:0x0068, B:36:0x0074, B:38:0x007a, B:40:0x0080, B:42:0x0086, B:51:0x00dd, B:53:0x00e7, B:68:0x012b, B:70:0x0131, B:73:0x0141, B:77:0x0153, B:80:0x015b, B:82:0x016e, B:84:0x0178, B:86:0x0182, B:89:0x0190, B:92:0x019a, B:95:0x01a0, B:97:0x01b4, B:99:0x01be, B:103:0x01cb, B:105:0x01d1, B:107:0x01db, B:109:0x01e5, B:116:0x01fa, B:118:0x0202, B:121:0x0208, B:122:0x0210, B:124:0x0219, B:127:0x022e, B:129:0x023f, B:130:0x0245, B:132:0x024b, B:134:0x0251, B:137:0x025e, B:139:0x0264, B:142:0x026c, B:144:0x0272, B:147:0x0278, B:149:0x0292, B:151:0x029e, B:153:0x02a6, B:162:0x02c7, B:164:0x02d5, B:168:0x02ef, B:171:0x02f6, B:174:0x0303, B:176:0x0309, B:179:0x030e, B:181:0x0314, B:184:0x031b, B:156:0x02ad, B:157:0x02b1, B:159:0x02b7, B:187:0x0336, B:56:0x00f1, B:57:0x00f5, B:59:0x00fb, B:61:0x0109, B:63:0x0111, B:65:0x0119, B:45:0x00c5, B:46:0x00c9, B:48:0x00cf), top: B:197:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:176:0x0309 A[Catch: all -> 0x033a, TryCatch #0 {all -> 0x033a, blocks: (B:3:0x0006, B:7:0x0011, B:9:0x0015, B:12:0x001b, B:15:0x0023, B:18:0x002d, B:20:0x0031, B:24:0x003f, B:27:0x0047, B:30:0x005c, B:33:0x0068, B:36:0x0074, B:38:0x007a, B:40:0x0080, B:42:0x0086, B:51:0x00dd, B:53:0x00e7, B:68:0x012b, B:70:0x0131, B:73:0x0141, B:77:0x0153, B:80:0x015b, B:82:0x016e, B:84:0x0178, B:86:0x0182, B:89:0x0190, B:92:0x019a, B:95:0x01a0, B:97:0x01b4, B:99:0x01be, B:103:0x01cb, B:105:0x01d1, B:107:0x01db, B:109:0x01e5, B:116:0x01fa, B:118:0x0202, B:121:0x0208, B:122:0x0210, B:124:0x0219, B:127:0x022e, B:129:0x023f, B:130:0x0245, B:132:0x024b, B:134:0x0251, B:137:0x025e, B:139:0x0264, B:142:0x026c, B:144:0x0272, B:147:0x0278, B:149:0x0292, B:151:0x029e, B:153:0x02a6, B:162:0x02c7, B:164:0x02d5, B:168:0x02ef, B:171:0x02f6, B:174:0x0303, B:176:0x0309, B:179:0x030e, B:181:0x0314, B:184:0x031b, B:156:0x02ad, B:157:0x02b1, B:159:0x02b7, B:187:0x0336, B:56:0x00f1, B:57:0x00f5, B:59:0x00fb, B:61:0x0109, B:63:0x0111, B:65:0x0119, B:45:0x00c5, B:46:0x00c9, B:48:0x00cf), top: B:197:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:178:0x030d A[ADDED_TO_REGION, EDGE_INSN: B:178:0x030d->B:189:0x0339 BREAK  A[LOOP:3: B:46:0x00c9->B:222:?]] */
    /* JADX WARN: Code duplicated, block: B:179:0x030e A[Catch: all -> 0x033a, TryCatch #0 {all -> 0x033a, blocks: (B:3:0x0006, B:7:0x0011, B:9:0x0015, B:12:0x001b, B:15:0x0023, B:18:0x002d, B:20:0x0031, B:24:0x003f, B:27:0x0047, B:30:0x005c, B:33:0x0068, B:36:0x0074, B:38:0x007a, B:40:0x0080, B:42:0x0086, B:51:0x00dd, B:53:0x00e7, B:68:0x012b, B:70:0x0131, B:73:0x0141, B:77:0x0153, B:80:0x015b, B:82:0x016e, B:84:0x0178, B:86:0x0182, B:89:0x0190, B:92:0x019a, B:95:0x01a0, B:97:0x01b4, B:99:0x01be, B:103:0x01cb, B:105:0x01d1, B:107:0x01db, B:109:0x01e5, B:116:0x01fa, B:118:0x0202, B:121:0x0208, B:122:0x0210, B:124:0x0219, B:127:0x022e, B:129:0x023f, B:130:0x0245, B:132:0x024b, B:134:0x0251, B:137:0x025e, B:139:0x0264, B:142:0x026c, B:144:0x0272, B:147:0x0278, B:149:0x0292, B:151:0x029e, B:153:0x02a6, B:162:0x02c7, B:164:0x02d5, B:168:0x02ef, B:171:0x02f6, B:174:0x0303, B:176:0x0309, B:179:0x030e, B:181:0x0314, B:184:0x031b, B:156:0x02ad, B:157:0x02b1, B:159:0x02b7, B:187:0x0336, B:56:0x00f1, B:57:0x00f5, B:59:0x00fb, B:61:0x0109, B:63:0x0111, B:65:0x0119, B:45:0x00c5, B:46:0x00c9, B:48:0x00cf), top: B:197:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:194:0x0345  */
    /* JADX WARN: Code duplicated, block: B:199:0x025e A[EDGE_INSN: B:199:0x025e->B:137:0x025e BREAK  A[LOOP:0: B:122:0x0210->B:205:0x0210], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x022e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x024b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x022d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x0210 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x02c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0190 A[Catch: all -> 0x033a, TRY_LEAVE, TryCatch #0 {all -> 0x033a, blocks: (B:3:0x0006, B:7:0x0011, B:9:0x0015, B:12:0x001b, B:15:0x0023, B:18:0x002d, B:20:0x0031, B:24:0x003f, B:27:0x0047, B:30:0x005c, B:33:0x0068, B:36:0x0074, B:38:0x007a, B:40:0x0080, B:42:0x0086, B:51:0x00dd, B:53:0x00e7, B:68:0x012b, B:70:0x0131, B:73:0x0141, B:77:0x0153, B:80:0x015b, B:82:0x016e, B:84:0x0178, B:86:0x0182, B:89:0x0190, B:92:0x019a, B:95:0x01a0, B:97:0x01b4, B:99:0x01be, B:103:0x01cb, B:105:0x01d1, B:107:0x01db, B:109:0x01e5, B:116:0x01fa, B:118:0x0202, B:121:0x0208, B:122:0x0210, B:124:0x0219, B:127:0x022e, B:129:0x023f, B:130:0x0245, B:132:0x024b, B:134:0x0251, B:137:0x025e, B:139:0x0264, B:142:0x026c, B:144:0x0272, B:147:0x0278, B:149:0x0292, B:151:0x029e, B:153:0x02a6, B:162:0x02c7, B:164:0x02d5, B:168:0x02ef, B:171:0x02f6, B:174:0x0303, B:176:0x0309, B:179:0x030e, B:181:0x0314, B:184:0x031b, B:156:0x02ad, B:157:0x02b1, B:159:0x02b7, B:187:0x0336, B:56:0x00f1, B:57:0x00f5, B:59:0x00fb, B:61:0x0109, B:63:0x0111, B:65:0x0119, B:45:0x00c5, B:46:0x00c9, B:48:0x00cf), top: B:197:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x019a A[Catch: all -> 0x033a, TRY_ENTER, TryCatch #0 {all -> 0x033a, blocks: (B:3:0x0006, B:7:0x0011, B:9:0x0015, B:12:0x001b, B:15:0x0023, B:18:0x002d, B:20:0x0031, B:24:0x003f, B:27:0x0047, B:30:0x005c, B:33:0x0068, B:36:0x0074, B:38:0x007a, B:40:0x0080, B:42:0x0086, B:51:0x00dd, B:53:0x00e7, B:68:0x012b, B:70:0x0131, B:73:0x0141, B:77:0x0153, B:80:0x015b, B:82:0x016e, B:84:0x0178, B:86:0x0182, B:89:0x0190, B:92:0x019a, B:95:0x01a0, B:97:0x01b4, B:99:0x01be, B:103:0x01cb, B:105:0x01d1, B:107:0x01db, B:109:0x01e5, B:116:0x01fa, B:118:0x0202, B:121:0x0208, B:122:0x0210, B:124:0x0219, B:127:0x022e, B:129:0x023f, B:130:0x0245, B:132:0x024b, B:134:0x0251, B:137:0x025e, B:139:0x0264, B:142:0x026c, B:144:0x0272, B:147:0x0278, B:149:0x0292, B:151:0x029e, B:153:0x02a6, B:162:0x02c7, B:164:0x02d5, B:168:0x02ef, B:171:0x02f6, B:174:0x0303, B:176:0x0309, B:179:0x030e, B:181:0x0314, B:184:0x031b, B:156:0x02ad, B:157:0x02b1, B:159:0x02b7, B:187:0x0336, B:56:0x00f1, B:57:0x00f5, B:59:0x00fb, B:61:0x0109, B:63:0x0111, B:65:0x0119, B:45:0x00c5, B:46:0x00c9, B:48:0x00cf), top: B:197:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x019e A[EDGE_INSN: B:94:0x019e->B:189:0x0339 BREAK  A[LOOP:3: B:46:0x00c9->B:222:?]] */
    /* JADX WARN: Code duplicated, block: B:95:0x01a0 A[Catch: all -> 0x033a, TryCatch #0 {all -> 0x033a, blocks: (B:3:0x0006, B:7:0x0011, B:9:0x0015, B:12:0x001b, B:15:0x0023, B:18:0x002d, B:20:0x0031, B:24:0x003f, B:27:0x0047, B:30:0x005c, B:33:0x0068, B:36:0x0074, B:38:0x007a, B:40:0x0080, B:42:0x0086, B:51:0x00dd, B:53:0x00e7, B:68:0x012b, B:70:0x0131, B:73:0x0141, B:77:0x0153, B:80:0x015b, B:82:0x016e, B:84:0x0178, B:86:0x0182, B:89:0x0190, B:92:0x019a, B:95:0x01a0, B:97:0x01b4, B:99:0x01be, B:103:0x01cb, B:105:0x01d1, B:107:0x01db, B:109:0x01e5, B:116:0x01fa, B:118:0x0202, B:121:0x0208, B:122:0x0210, B:124:0x0219, B:127:0x022e, B:129:0x023f, B:130:0x0245, B:132:0x024b, B:134:0x0251, B:137:0x025e, B:139:0x0264, B:142:0x026c, B:144:0x0272, B:147:0x0278, B:149:0x0292, B:151:0x029e, B:153:0x02a6, B:162:0x02c7, B:164:0x02d5, B:168:0x02ef, B:171:0x02f6, B:174:0x0303, B:176:0x0309, B:179:0x030e, B:181:0x0314, B:184:0x031b, B:156:0x02ad, B:157:0x02b1, B:159:0x02b7, B:187:0x0336, B:56:0x00f1, B:57:0x00f5, B:59:0x00fb, B:61:0x0109, B:63:0x0111, B:65:0x0119, B:45:0x00c5, B:46:0x00c9, B:48:0x00cf), top: B:197:0x0006 }] */
    public static boolean evaluateOemPreUpdateAbort(RawJobDiskFacts rawJobDiskFacts) {
        Object objCreateFailure;
        Object obj;
        String str;
        List listSplit$default;
        List listSubList;
        Iterator it;
        String str2;
        String str3;
        Iterator it2;
        LinesIterator linesIterator;
        String string;
        JSONObject jSONObject;
        String strOptString;
        String str4;
        List listLines;
        boolean z;
        boolean z2;
        try {
            File file = rawJobDiskFacts.jobDir;
            String str5 = rawJobDiskFacts.sourceSlot;
            Map map = rawJobDiskFacts.entries;
            if (file != null && rawJobDiskFacts.isOemContract && !rawJobDiskFacts.isVivoContract && !(rawJobDiskFacts.lease instanceof LeaseProof.LockedLive) && rawJobDiskFacts.isRegular("worker.failure")) {
                String str6 = rawJobDiskFacts.workerFailureRaw;
                String string2 = str6 != null ? StringsKt.trim(str6).toString() : null;
                if (string2 == null) {
                    string2 = "";
                }
                if (string2.length() != 0) {
                    Pattern patternCompile = Pattern.compile("\\bengine_(reconcile_stop|trust_restore|capacity_[a-z_]+)\\b");
                    patternCompile.getClass();
                    if (!patternCompile.matcher(string2).find() && !Intrinsics.areEqual(rawJobDiskFacts.engineReconcile, "STOP_AND_REPORT") && (map.containsKey("write.started") || map.containsKey("engine.session") || map.containsKey("engine.step") || map.containsKey("operation.write"))) {
                        List listListOf = UnsignedKt.listOf((Object[]) new String[]{"done", "quarantine.requested", "quarantine.ok", "keep.refused", "engine.update.log", "engine.update.ok", "engine.installed", "engine.snapshot.before_switch", "engine.switch.requested", "engine.activated", "activated.ok", "verified.ok", "finalized.ok", "apex.late.requested", "apex.late.ok", "install.commit.json", "engine.trust.failed", "engine.capacity.done", "capacity.started", "x10-guard.started", "resize.ok", "engine.cancel.intent", "engine.cancelled", "reboot.requested"});
                        if (!listListOf.isEmpty()) {
                            Iterator it3 = listListOf.iterator();
                            do {
                                if (it3.hasNext()) {
                                }
                            } while (!rawJobDiskFacts.has((String) it3.next()));
                        }
                        Set setKeySet = map.keySet();
                        if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
                            Iterator it4 = setKeySet.iterator();
                            while (true) {
                                if (!it4.hasNext()) {
                                    break;
                                }
                                String str7 = (String) it4.next();
                                if (StringsKt__StringsJVMKt.startsWith(str7, "ec.", false) || StringsKt__StringsJVMKt.startsWith(str7, "capacity.", false) || (StringsKt__StringsJVMKt.startsWith(str7, "operation.", false) && !ArraysKt.toSet(new String[]{"operation.prepare", "operation.write"}).contains(str7))) {
                                    break;
                                    break;
                                    break;
                                }
                            }
                        }
                        if (map.containsKey("write.started") && !Intrinsics.areEqual(TuplesKt.readBoundedText(file, "write.started", 128), "OEM update dispatch admitted\n")) {
                            break;
                        }
                        if (!map.containsKey("operation.write")) {
                            if (!map.containsKey("executor.state")) {
                                if (!map.containsKey("execution.jsonl")) {
                                    if (map.containsKey("engine.step") && !map.containsKey("engine.session")) {
                                        break;
                                    }
                                    if (map.containsKey("engine.session")) {
                                        str = rawJobDiskFacts.engineSessionRaw;
                                        if (str != null) {
                                            listSplit$default = StringsKt.split$default(StringsKt.trimEnd(str, '\n'), new char[]{'\n'});
                                            if (listSplit$default.size() != 5 || !Intrinsics.areEqual(listSplit$default.get(0), "CMT_ENGINE_2")) {
                                                break;
                                                break;
                                            }
                                            listSubList = listSplit$default.subList(1, 3);
                                            if (listSubList != null || !listSubList.isEmpty()) {
                                                it = listSubList.iterator();
                                                do {
                                                    if (it.hasNext()) {
                                                    }
                                                } while (HEX64.matches((String) it.next()));
                                            }
                                            Set set = KeepDataFinish.temporarySuHashes;
                                            if (!KeepDataFinish.validBootStamp((String) listSplit$default.get(3)) || !ArraysKt.toSet(new String[]{"a", "b"}).contains(listSplit$default.get(4)) || (str5 != null && !StringsKt.isBlank(str5) && !str5.equalsIgnoreCase((String) listSplit$default.get(4)))) {
                                                break;
                                                break;
                                                break;
                                            }
                                            if (map.containsKey("engine.step")) {
                                                str2 = rawJobDiskFacts.engineStepRaw;
                                                if (str2 != null) {
                                                    break;
                                                }
                                                if (StringsKt__StringsJVMKt.startsWith(str2, str, false)) {
                                                    break;
                                                }
                                                if (!StringsKt__StringsJVMKt.endsWith(str2, "\n", false) || !ArraysKt.toSet(new String[]{"guard", "verify"}).contains(StringsKt.removeSuffix(StringsKt.removePrefix(str, str2), "\n"))) {
                                                    break;
                                                }
                                            }
                                        } else {
                                            break;
                                        }
                                    }
                                    objCreateFailure = Boolean.TRUE;
                                    obj = Boolean.FALSE;
                                    if (objCreateFailure instanceof Result.Failure) {
                                        objCreateFailure = obj;
                                    }
                                    return ((Boolean) objCreateFailure).booleanValue();
                                }
                                str3 = rawJobDiskFacts.executionJsonlRaw;
                                if (str3 == null) {
                                    break;
                                }
                                it2 = StringsKt.lineSequence(str3).iterator();
                                while (true) {
                                    linesIterator = (LinesIterator) it2;
                                    if (!linesIterator.hasNext()) {
                                        break;
                                    }
                                    string = StringsKt.trim((String) linesIterator.next()).toString();
                                    if (string.length() != 0) {
                                        jSONObject = new JSONObject(string);
                                        strOptString = jSONObject.optString("verb");
                                        if (strOptString.length() == 0) {
                                            strOptString = jSONObject.optString("operation");
                                        }
                                        if (Intrinsics.areEqual(strOptString, "prepare") && (!Intrinsics.areEqual(strOptString, "write") || !Intrinsics.areEqual(jSONObject.optString("outcome"), "INTENT"))) {
                                            break;
                                        }
                                    }
                                }
                                if (map.containsKey("engine.step")) {
                                    if (map.containsKey("engine.session")) {
                                        str = rawJobDiskFacts.engineSessionRaw;
                                        if (str != null) {
                                            listSplit$default = StringsKt.split$default(StringsKt.trimEnd(str, '\n'), new char[]{'\n'});
                                            if (listSplit$default.size() != 5) {
                                                break;
                                            }
                                            listSubList = listSplit$default.subList(1, 3);
                                            if (listSubList != null) {
                                                it = listSubList.iterator();
                                                do {
                                                    if (it.hasNext()) {
                                                        Set set2 = KeepDataFinish.temporarySuHashes;
                                                        if (!KeepDataFinish.validBootStamp((String) listSplit$default.get(3))) {
                                                            break;
                                                        }
                                                        if (map.containsKey("engine.step")) {
                                                            str2 = rawJobDiskFacts.engineStepRaw;
                                                            if (str2 != null) {
                                                                break;
                                                                break;
                                                            }
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                } while (HEX64.matches((String) it.next()));
                                            } else {
                                                it = listSubList.iterator();
                                                do {
                                                    if (it.hasNext()) {
                                                        Set set3 = KeepDataFinish.temporarySuHashes;
                                                        if (!KeepDataFinish.validBootStamp((String) listSplit$default.get(3))) {
                                                            break;
                                                        }
                                                        if (map.containsKey("engine.step")) {
                                                            str2 = rawJobDiskFacts.engineStepRaw;
                                                            if (str2 != null) {
                                                                break;
                                                                break;
                                                            }
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                } while (HEX64.matches((String) it.next()));
                                            }
                                        } else {
                                            break;
                                            break;
                                        }
                                    }
                                    objCreateFailure = Boolean.TRUE;
                                    obj = Boolean.FALSE;
                                    if (objCreateFailure instanceof Result.Failure) {
                                        objCreateFailure = obj;
                                    }
                                    return ((Boolean) objCreateFailure).booleanValue();
                                }
                                if (map.containsKey("engine.session")) {
                                    str = rawJobDiskFacts.engineSessionRaw;
                                    if (str != null) {
                                        listSplit$default = StringsKt.split$default(StringsKt.trimEnd(str, '\n'), new char[]{'\n'});
                                        if (listSplit$default.size() != 5) {
                                            break;
                                        }
                                        listSubList = listSplit$default.subList(1, 3);
                                        if (listSubList != null) {
                                            it = listSubList.iterator();
                                            do {
                                                if (it.hasNext()) {
                                                    Set set4 = KeepDataFinish.temporarySuHashes;
                                                    if (!KeepDataFinish.validBootStamp((String) listSplit$default.get(3))) {
                                                        break;
                                                    }
                                                    if (map.containsKey("engine.step")) {
                                                        str2 = rawJobDiskFacts.engineStepRaw;
                                                        if (str2 != null) {
                                                            break;
                                                            break;
                                                        }
                                                        break;
                                                        break;
                                                    }
                                                }
                                            } while (HEX64.matches((String) it.next()));
                                        } else {
                                            it = listSubList.iterator();
                                            do {
                                                if (it.hasNext()) {
                                                    Set set5 = KeepDataFinish.temporarySuHashes;
                                                    if (!KeepDataFinish.validBootStamp((String) listSplit$default.get(3))) {
                                                        break;
                                                    }
                                                    if (map.containsKey("engine.step")) {
                                                        str2 = rawJobDiskFacts.engineStepRaw;
                                                        if (str2 != null || StringsKt__StringsJVMKt.startsWith(str2, str, false) || !StringsKt__StringsJVMKt.endsWith(str2, "\n", false)) {
                                                            break;
                                                            break;
                                                            break;
                                                        }
                                                        break;
                                                        break;
                                                    }
                                                }
                                            } while (HEX64.matches((String) it.next()));
                                        }
                                    } else {
                                        break;
                                        break;
                                    }
                                }
                                objCreateFailure = Boolean.TRUE;
                                obj = Boolean.FALSE;
                                if (objCreateFailure instanceof Result.Failure) {
                                    objCreateFailure = obj;
                                }
                                return ((Boolean) objCreateFailure).booleanValue();
                            }
                            str4 = rawJobDiskFacts.executorStateRaw;
                            if (str4 != null) {
                                listLines = StringsKt.lines(StringsKt.trimEnd(str4, '\r', '\n'));
                                if (listLines.size() < 7 && Intrinsics.areEqual(listLines.get(0), "CMT_OPERATION_2") && Intrinsics.areEqual(listLines.get(6), "prepare")) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (listLines.size() != 11 && Intrinsics.areEqual(listLines.get(0), "CMT_OPERATION_2") && Intrinsics.areEqual(listLines.get(6), "write") && Intrinsics.areEqual(listLines.get(9), "INTENT")) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z && !z2) {
                                    break;
                                }
                                if (!map.containsKey("execution.jsonl")) {
                                    if (map.containsKey("engine.step")) {
                                        if (map.containsKey("engine.session")) {
                                            str = rawJobDiskFacts.engineSessionRaw;
                                            if (str != null) {
                                                listSplit$default = StringsKt.split$default(StringsKt.trimEnd(str, '\n'), new char[]{'\n'});
                                                if (listSplit$default.size() != 5) {
                                                    break;
                                                }
                                                listSubList = listSplit$default.subList(1, 3);
                                                if (listSubList != null) {
                                                    it = listSubList.iterator();
                                                    do {
                                                        if (it.hasNext()) {
                                                            Set set6 = KeepDataFinish.temporarySuHashes;
                                                            if (!KeepDataFinish.validBootStamp((String) listSplit$default.get(3))) {
                                                                break;
                                                            }
                                                            if (map.containsKey("engine.step")) {
                                                                str2 = rawJobDiskFacts.engineStepRaw;
                                                                if (str2 != null) {
                                                                    break;
                                                                    break;
                                                                }
                                                                break;
                                                                break;
                                                            }
                                                        }
                                                    } while (HEX64.matches((String) it.next()));
                                                } else {
                                                    it = listSubList.iterator();
                                                    do {
                                                        if (it.hasNext()) {
                                                            Set set7 = KeepDataFinish.temporarySuHashes;
                                                            if (!KeepDataFinish.validBootStamp((String) listSplit$default.get(3))) {
                                                                break;
                                                            }
                                                            if (map.containsKey("engine.step")) {
                                                                str2 = rawJobDiskFacts.engineStepRaw;
                                                                if (str2 != null) {
                                                                    break;
                                                                    break;
                                                                }
                                                                break;
                                                                break;
                                                            }
                                                        }
                                                    } while (HEX64.matches((String) it.next()));
                                                }
                                            } else {
                                                break;
                                                break;
                                            }
                                        }
                                        objCreateFailure = Boolean.TRUE;
                                        obj = Boolean.FALSE;
                                        if (objCreateFailure instanceof Result.Failure) {
                                            objCreateFailure = obj;
                                        }
                                        return ((Boolean) objCreateFailure).booleanValue();
                                    }
                                    if (map.containsKey("engine.session")) {
                                        str = rawJobDiskFacts.engineSessionRaw;
                                        if (str != null) {
                                            listSplit$default = StringsKt.split$default(StringsKt.trimEnd(str, '\n'), new char[]{'\n'});
                                            if (listSplit$default.size() != 5) {
                                                break;
                                            }
                                            listSubList = listSplit$default.subList(1, 3);
                                            if (listSubList != null) {
                                                it = listSubList.iterator();
                                                do {
                                                    if (it.hasNext()) {
                                                        Set set8 = KeepDataFinish.temporarySuHashes;
                                                        if (!KeepDataFinish.validBootStamp((String) listSplit$default.get(3))) {
                                                            break;
                                                        }
                                                        if (map.containsKey("engine.step")) {
                                                            str2 = rawJobDiskFacts.engineStepRaw;
                                                            if (str2 != null) {
                                                                break;
                                                                break;
                                                            }
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                } while (HEX64.matches((String) it.next()));
                                            } else {
                                                it = listSubList.iterator();
                                                do {
                                                    if (it.hasNext()) {
                                                        Set set9 = KeepDataFinish.temporarySuHashes;
                                                        if (!KeepDataFinish.validBootStamp((String) listSplit$default.get(3))) {
                                                            break;
                                                        }
                                                        if (map.containsKey("engine.step")) {
                                                            str2 = rawJobDiskFacts.engineStepRaw;
                                                            if (str2 != null) {
                                                                break;
                                                                break;
                                                            }
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                } while (HEX64.matches((String) it.next()));
                                            }
                                        } else {
                                            break;
                                            break;
                                        }
                                    }
                                    objCreateFailure = Boolean.TRUE;
                                    obj = Boolean.FALSE;
                                    if (objCreateFailure instanceof Result.Failure) {
                                        objCreateFailure = obj;
                                    }
                                    return ((Boolean) objCreateFailure).booleanValue();
                                }
                                str3 = rawJobDiskFacts.executionJsonlRaw;
                                if (str3 == null) {
                                    break;
                                    break;
                                }
                                it2 = StringsKt.lineSequence(str3).iterator();
                                while (true) {
                                    linesIterator = (LinesIterator) it2;
                                    if (!linesIterator.hasNext()) {
                                        break;
                                        break;
                                    }
                                    string = StringsKt.trim((String) linesIterator.next()).toString();
                                    if (string.length() != 0) {
                                        jSONObject = new JSONObject(string);
                                        strOptString = jSONObject.optString("verb");
                                        if (strOptString.length() == 0) {
                                            strOptString = jSONObject.optString("operation");
                                        }
                                        if (Intrinsics.areEqual(strOptString, "prepare")) {
                                            break;
                                        }
                                        continue;
                                    }
                                }
                                if (map.containsKey("engine.step")) {
                                    if (map.containsKey("engine.session")) {
                                        str = rawJobDiskFacts.engineSessionRaw;
                                        if (str != null) {
                                            listSplit$default = StringsKt.split$default(StringsKt.trimEnd(str, '\n'), new char[]{'\n'});
                                            if (listSplit$default.size() != 5) {
                                                break;
                                            }
                                            listSubList = listSplit$default.subList(1, 3);
                                            if (listSubList != null) {
                                                it = listSubList.iterator();
                                                do {
                                                    if (it.hasNext()) {
                                                        Set set10 = KeepDataFinish.temporarySuHashes;
                                                        if (!KeepDataFinish.validBootStamp((String) listSplit$default.get(3))) {
                                                            break;
                                                        }
                                                        if (map.containsKey("engine.step")) {
                                                            str2 = rawJobDiskFacts.engineStepRaw;
                                                            if (str2 != null) {
                                                                break;
                                                                break;
                                                            }
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                } while (HEX64.matches((String) it.next()));
                                            } else {
                                                it = listSubList.iterator();
                                                do {
                                                    if (it.hasNext()) {
                                                        Set set11 = KeepDataFinish.temporarySuHashes;
                                                        if (!KeepDataFinish.validBootStamp((String) listSplit$default.get(3))) {
                                                            break;
                                                        }
                                                        if (map.containsKey("engine.step")) {
                                                            str2 = rawJobDiskFacts.engineStepRaw;
                                                            if (str2 != null) {
                                                                break;
                                                                break;
                                                            }
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                } while (HEX64.matches((String) it.next()));
                                            }
                                        } else {
                                            break;
                                            break;
                                        }
                                    }
                                    objCreateFailure = Boolean.TRUE;
                                    obj = Boolean.FALSE;
                                    if (objCreateFailure instanceof Result.Failure) {
                                        objCreateFailure = obj;
                                    }
                                    return ((Boolean) objCreateFailure).booleanValue();
                                }
                                if (map.containsKey("engine.session")) {
                                    str = rawJobDiskFacts.engineSessionRaw;
                                    if (str != null) {
                                        listSplit$default = StringsKt.split$default(StringsKt.trimEnd(str, '\n'), new char[]{'\n'});
                                        if (listSplit$default.size() != 5) {
                                            break;
                                        }
                                        listSubList = listSplit$default.subList(1, 3);
                                        if (listSubList != null) {
                                            it = listSubList.iterator();
                                            do {
                                                if (it.hasNext()) {
                                                    Set set12 = KeepDataFinish.temporarySuHashes;
                                                    if (!KeepDataFinish.validBootStamp((String) listSplit$default.get(3))) {
                                                        break;
                                                    }
                                                    if (map.containsKey("engine.step")) {
                                                        str2 = rawJobDiskFacts.engineStepRaw;
                                                        if (str2 != null) {
                                                            break;
                                                            break;
                                                        }
                                                        break;
                                                        break;
                                                    }
                                                }
                                            } while (HEX64.matches((String) it.next()));
                                        } else {
                                            it = listSubList.iterator();
                                            do {
                                                if (it.hasNext()) {
                                                    Set set13 = KeepDataFinish.temporarySuHashes;
                                                    if (!KeepDataFinish.validBootStamp((String) listSplit$default.get(3))) {
                                                        break;
                                                    }
                                                    if (map.containsKey("engine.step")) {
                                                        str2 = rawJobDiskFacts.engineStepRaw;
                                                        if (str2 != null) {
                                                            break;
                                                            break;
                                                        }
                                                        break;
                                                        break;
                                                    }
                                                }
                                            } while (HEX64.matches((String) it.next()));
                                        }
                                    } else {
                                        break;
                                        break;
                                    }
                                }
                                objCreateFailure = Boolean.TRUE;
                                obj = Boolean.FALSE;
                                if (objCreateFailure instanceof Result.Failure) {
                                    objCreateFailure = obj;
                                }
                                return ((Boolean) objCreateFailure).booleanValue();
                            }
                            break;
                        }
                        String boundedText = TuplesKt.readBoundedText(file, "operation.write", 2048);
                        if (boundedText != null) {
                            List listLines2 = StringsKt.lines(StringsKt.trimEnd(boundedText, '\r', '\n'));
                            if (listLines2.size() != 11 || !Intrinsics.areEqual(listLines2.get(0), "CMT_OPERATION_2") || !Intrinsics.areEqual(listLines2.get(6), "write") || !Intrinsics.areEqual(listLines2.get(9), "INTENT")) {
                                break;
                                break;
                                break;
                                break;
                            }
                            if (!map.containsKey("executor.state")) {
                                if (!map.containsKey("execution.jsonl")) {
                                    if (map.containsKey("engine.step")) {
                                        if (map.containsKey("engine.session")) {
                                            str = rawJobDiskFacts.engineSessionRaw;
                                            if (str != null) {
                                                listSplit$default = StringsKt.split$default(StringsKt.trimEnd(str, '\n'), new char[]{'\n'});
                                                if (listSplit$default.size() != 5) {
                                                    break;
                                                }
                                                listSubList = listSplit$default.subList(1, 3);
                                                if (listSubList != null) {
                                                    it = listSubList.iterator();
                                                    do {
                                                        if (it.hasNext()) {
                                                            Set set14 = KeepDataFinish.temporarySuHashes;
                                                            if (!KeepDataFinish.validBootStamp((String) listSplit$default.get(3))) {
                                                                break;
                                                            }
                                                            if (map.containsKey("engine.step")) {
                                                                str2 = rawJobDiskFacts.engineStepRaw;
                                                                if (str2 != null) {
                                                                    break;
                                                                    break;
                                                                }
                                                                break;
                                                                break;
                                                            }
                                                        }
                                                    } while (HEX64.matches((String) it.next()));
                                                } else {
                                                    it = listSubList.iterator();
                                                    do {
                                                        if (it.hasNext()) {
                                                            Set set15 = KeepDataFinish.temporarySuHashes;
                                                            if (!KeepDataFinish.validBootStamp((String) listSplit$default.get(3))) {
                                                                break;
                                                            }
                                                            if (map.containsKey("engine.step")) {
                                                                str2 = rawJobDiskFacts.engineStepRaw;
                                                                if (str2 != null) {
                                                                    break;
                                                                    break;
                                                                }
                                                                break;
                                                                break;
                                                            }
                                                        }
                                                    } while (HEX64.matches((String) it.next()));
                                                }
                                            } else {
                                                break;
                                                break;
                                            }
                                        }
                                        objCreateFailure = Boolean.TRUE;
                                        obj = Boolean.FALSE;
                                        if (objCreateFailure instanceof Result.Failure) {
                                            objCreateFailure = obj;
                                        }
                                        return ((Boolean) objCreateFailure).booleanValue();
                                    }
                                    if (map.containsKey("engine.session")) {
                                        str = rawJobDiskFacts.engineSessionRaw;
                                        if (str != null) {
                                            listSplit$default = StringsKt.split$default(StringsKt.trimEnd(str, '\n'), new char[]{'\n'});
                                            if (listSplit$default.size() != 5) {
                                                break;
                                            }
                                            listSubList = listSplit$default.subList(1, 3);
                                            if (listSubList != null) {
                                                it = listSubList.iterator();
                                                do {
                                                    if (it.hasNext()) {
                                                        Set set16 = KeepDataFinish.temporarySuHashes;
                                                        if (!KeepDataFinish.validBootStamp((String) listSplit$default.get(3))) {
                                                            break;
                                                        }
                                                        if (map.containsKey("engine.step")) {
                                                            str2 = rawJobDiskFacts.engineStepRaw;
                                                            if (str2 != null) {
                                                                break;
                                                                break;
                                                            }
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                } while (HEX64.matches((String) it.next()));
                                            } else {
                                                it = listSubList.iterator();
                                                do {
                                                    if (it.hasNext()) {
                                                        Set set17 = KeepDataFinish.temporarySuHashes;
                                                        if (!KeepDataFinish.validBootStamp((String) listSplit$default.get(3))) {
                                                            break;
                                                        }
                                                        if (map.containsKey("engine.step")) {
                                                            str2 = rawJobDiskFacts.engineStepRaw;
                                                            if (str2 != null) {
                                                                break;
                                                                break;
                                                            }
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                } while (HEX64.matches((String) it.next()));
                                            }
                                        } else {
                                            break;
                                            break;
                                        }
                                    }
                                    objCreateFailure = Boolean.TRUE;
                                    obj = Boolean.FALSE;
                                    if (objCreateFailure instanceof Result.Failure) {
                                        objCreateFailure = obj;
                                    }
                                    return ((Boolean) objCreateFailure).booleanValue();
                                }
                                str3 = rawJobDiskFacts.executionJsonlRaw;
                                if (str3 == null) {
                                    break;
                                    break;
                                }
                                it2 = StringsKt.lineSequence(str3).iterator();
                                while (true) {
                                    linesIterator = (LinesIterator) it2;
                                    if (!linesIterator.hasNext()) {
                                        break;
                                        break;
                                    }
                                    string = StringsKt.trim((String) linesIterator.next()).toString();
                                    if (string.length() != 0) {
                                        jSONObject = new JSONObject(string);
                                        strOptString = jSONObject.optString("verb");
                                        if (strOptString.length() == 0) {
                                            strOptString = jSONObject.optString("operation");
                                        }
                                        if (Intrinsics.areEqual(strOptString, "prepare")) {
                                            break;
                                            break;
                                        }
                                        continue;
                                    }
                                }
                                if (map.containsKey("engine.step")) {
                                    if (map.containsKey("engine.session")) {
                                        str = rawJobDiskFacts.engineSessionRaw;
                                        if (str != null) {
                                            listSplit$default = StringsKt.split$default(StringsKt.trimEnd(str, '\n'), new char[]{'\n'});
                                            if (listSplit$default.size() != 5) {
                                                break;
                                            }
                                            listSubList = listSplit$default.subList(1, 3);
                                            if (listSubList != null) {
                                                it = listSubList.iterator();
                                                do {
                                                    if (it.hasNext()) {
                                                        Set set18 = KeepDataFinish.temporarySuHashes;
                                                        if (!KeepDataFinish.validBootStamp((String) listSplit$default.get(3))) {
                                                            break;
                                                        }
                                                        if (map.containsKey("engine.step")) {
                                                            str2 = rawJobDiskFacts.engineStepRaw;
                                                            if (str2 != null) {
                                                                break;
                                                                break;
                                                            }
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                } while (HEX64.matches((String) it.next()));
                                            } else {
                                                it = listSubList.iterator();
                                                do {
                                                    if (it.hasNext()) {
                                                        Set set19 = KeepDataFinish.temporarySuHashes;
                                                        if (!KeepDataFinish.validBootStamp((String) listSplit$default.get(3))) {
                                                            break;
                                                        }
                                                        if (map.containsKey("engine.step")) {
                                                            str2 = rawJobDiskFacts.engineStepRaw;
                                                            if (str2 != null) {
                                                                break;
                                                                break;
                                                            }
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                } while (HEX64.matches((String) it.next()));
                                            }
                                        } else {
                                            break;
                                            break;
                                        }
                                    }
                                    objCreateFailure = Boolean.TRUE;
                                    obj = Boolean.FALSE;
                                    if (objCreateFailure instanceof Result.Failure) {
                                        objCreateFailure = obj;
                                    }
                                    return ((Boolean) objCreateFailure).booleanValue();
                                }
                                if (map.containsKey("engine.session")) {
                                    str = rawJobDiskFacts.engineSessionRaw;
                                    if (str != null) {
                                        listSplit$default = StringsKt.split$default(StringsKt.trimEnd(str, '\n'), new char[]{'\n'});
                                        if (listSplit$default.size() != 5) {
                                            break;
                                        }
                                        listSubList = listSplit$default.subList(1, 3);
                                        if (listSubList != null) {
                                            it = listSubList.iterator();
                                            do {
                                                if (it.hasNext()) {
                                                    Set set110 = KeepDataFinish.temporarySuHashes;
                                                    if (!KeepDataFinish.validBootStamp((String) listSplit$default.get(3))) {
                                                        break;
                                                    }
                                                    if (map.containsKey("engine.step")) {
                                                        str2 = rawJobDiskFacts.engineStepRaw;
                                                        if (str2 != null) {
                                                            break;
                                                            break;
                                                        }
                                                        break;
                                                        break;
                                                    }
                                                }
                                            } while (HEX64.matches((String) it.next()));
                                        } else {
                                            it = listSubList.iterator();
                                            do {
                                                if (it.hasNext()) {
                                                    Set set111 = KeepDataFinish.temporarySuHashes;
                                                    if (!KeepDataFinish.validBootStamp((String) listSplit$default.get(3))) {
                                                        break;
                                                    }
                                                    if (map.containsKey("engine.step")) {
                                                        str2 = rawJobDiskFacts.engineStepRaw;
                                                        if (str2 != null) {
                                                            break;
                                                            break;
                                                        }
                                                        break;
                                                        break;
                                                    }
                                                }
                                            } while (HEX64.matches((String) it.next()));
                                        }
                                    } else {
                                        break;
                                        break;
                                    }
                                }
                                objCreateFailure = Boolean.TRUE;
                                obj = Boolean.FALSE;
                                if (objCreateFailure instanceof Result.Failure) {
                                    objCreateFailure = obj;
                                }
                                return ((Boolean) objCreateFailure).booleanValue();
                            }
                            str4 = rawJobDiskFacts.executorStateRaw;
                            if (str4 != null) {
                                break;
                                break;
                            }
                            listLines = StringsKt.lines(StringsKt.trimEnd(str4, '\r', '\n'));
                            if (listLines.size() < 7) {
                                z = false;
                            } else {
                                z = false;
                            }
                            if (listLines.size() != 11) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            if (z) {
                                if (!map.containsKey("execution.jsonl")) {
                                    if (map.containsKey("engine.step")) {
                                        if (map.containsKey("engine.session")) {
                                            str = rawJobDiskFacts.engineSessionRaw;
                                            if (str != null) {
                                                listSplit$default = StringsKt.split$default(StringsKt.trimEnd(str, '\n'), new char[]{'\n'});
                                                if (listSplit$default.size() != 5) {
                                                    break;
                                                }
                                                listSubList = listSplit$default.subList(1, 3);
                                                if (listSubList != null) {
                                                    it = listSubList.iterator();
                                                    do {
                                                        if (it.hasNext()) {
                                                            Set set112 = KeepDataFinish.temporarySuHashes;
                                                            if (!KeepDataFinish.validBootStamp((String) listSplit$default.get(3))) {
                                                                break;
                                                            }
                                                            if (map.containsKey("engine.step")) {
                                                                str2 = rawJobDiskFacts.engineStepRaw;
                                                                if (str2 != null) {
                                                                    break;
                                                                    break;
                                                                }
                                                                break;
                                                                break;
                                                            }
                                                        }
                                                    } while (HEX64.matches((String) it.next()));
                                                } else {
                                                    it = listSubList.iterator();
                                                    do {
                                                        if (it.hasNext()) {
                                                            Set set113 = KeepDataFinish.temporarySuHashes;
                                                            if (!KeepDataFinish.validBootStamp((String) listSplit$default.get(3))) {
                                                                break;
                                                            }
                                                            if (map.containsKey("engine.step")) {
                                                                str2 = rawJobDiskFacts.engineStepRaw;
                                                                if (str2 != null) {
                                                                    break;
                                                                    break;
                                                                }
                                                                break;
                                                                break;
                                                            }
                                                        }
                                                    } while (HEX64.matches((String) it.next()));
                                                }
                                            } else {
                                                break;
                                                break;
                                            }
                                        }
                                        objCreateFailure = Boolean.TRUE;
                                        obj = Boolean.FALSE;
                                        if (objCreateFailure instanceof Result.Failure) {
                                            objCreateFailure = obj;
                                        }
                                        return ((Boolean) objCreateFailure).booleanValue();
                                    }
                                    if (map.containsKey("engine.session")) {
                                        str = rawJobDiskFacts.engineSessionRaw;
                                        if (str != null) {
                                            listSplit$default = StringsKt.split$default(StringsKt.trimEnd(str, '\n'), new char[]{'\n'});
                                            if (listSplit$default.size() != 5) {
                                                break;
                                            }
                                            listSubList = listSplit$default.subList(1, 3);
                                            if (listSubList != null) {
                                                it = listSubList.iterator();
                                                do {
                                                    if (it.hasNext()) {
                                                        Set set114 = KeepDataFinish.temporarySuHashes;
                                                        if (!KeepDataFinish.validBootStamp((String) listSplit$default.get(3))) {
                                                            break;
                                                        }
                                                        if (map.containsKey("engine.step")) {
                                                            str2 = rawJobDiskFacts.engineStepRaw;
                                                            if (str2 != null) {
                                                                break;
                                                                break;
                                                            }
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                } while (HEX64.matches((String) it.next()));
                                            } else {
                                                it = listSubList.iterator();
                                                do {
                                                    if (it.hasNext()) {
                                                        Set set115 = KeepDataFinish.temporarySuHashes;
                                                        if (!KeepDataFinish.validBootStamp((String) listSplit$default.get(3))) {
                                                            break;
                                                        }
                                                        if (map.containsKey("engine.step")) {
                                                            str2 = rawJobDiskFacts.engineStepRaw;
                                                            if (str2 != null) {
                                                                break;
                                                                break;
                                                            }
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                } while (HEX64.matches((String) it.next()));
                                            }
                                        } else {
                                            break;
                                            break;
                                        }
                                    }
                                    objCreateFailure = Boolean.TRUE;
                                    obj = Boolean.FALSE;
                                    if (objCreateFailure instanceof Result.Failure) {
                                        objCreateFailure = obj;
                                    }
                                    return ((Boolean) objCreateFailure).booleanValue();
                                }
                                str3 = rawJobDiskFacts.executionJsonlRaw;
                                if (str3 == null) {
                                    break;
                                    break;
                                }
                                it2 = StringsKt.lineSequence(str3).iterator();
                                while (true) {
                                    linesIterator = (LinesIterator) it2;
                                    if (!linesIterator.hasNext()) {
                                        break;
                                        break;
                                    }
                                    string = StringsKt.trim((String) linesIterator.next()).toString();
                                    if (string.length() != 0) {
                                        jSONObject = new JSONObject(string);
                                        strOptString = jSONObject.optString("verb");
                                        if (strOptString.length() == 0) {
                                            strOptString = jSONObject.optString("operation");
                                        }
                                        if (Intrinsics.areEqual(strOptString, "prepare")) {
                                            break;
                                            break;
                                        }
                                        continue;
                                    }
                                }
                                if (map.containsKey("engine.step")) {
                                    if (map.containsKey("engine.session")) {
                                        str = rawJobDiskFacts.engineSessionRaw;
                                        if (str != null) {
                                            listSplit$default = StringsKt.split$default(StringsKt.trimEnd(str, '\n'), new char[]{'\n'});
                                            if (listSplit$default.size() != 5) {
                                                break;
                                            }
                                            listSubList = listSplit$default.subList(1, 3);
                                            if (listSubList != null) {
                                                it = listSubList.iterator();
                                                do {
                                                    if (it.hasNext()) {
                                                        Set set116 = KeepDataFinish.temporarySuHashes;
                                                        if (!KeepDataFinish.validBootStamp((String) listSplit$default.get(3))) {
                                                            break;
                                                        }
                                                        if (map.containsKey("engine.step")) {
                                                            str2 = rawJobDiskFacts.engineStepRaw;
                                                            if (str2 != null) {
                                                                break;
                                                                break;
                                                            }
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                } while (HEX64.matches((String) it.next()));
                                            } else {
                                                it = listSubList.iterator();
                                                do {
                                                    if (it.hasNext()) {
                                                        Set set117 = KeepDataFinish.temporarySuHashes;
                                                        if (!KeepDataFinish.validBootStamp((String) listSplit$default.get(3))) {
                                                            break;
                                                        }
                                                        if (map.containsKey("engine.step")) {
                                                            str2 = rawJobDiskFacts.engineStepRaw;
                                                            if (str2 != null) {
                                                                break;
                                                                break;
                                                            }
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                } while (HEX64.matches((String) it.next()));
                                            }
                                        } else {
                                            break;
                                            break;
                                        }
                                    }
                                    objCreateFailure = Boolean.TRUE;
                                    obj = Boolean.FALSE;
                                    if (objCreateFailure instanceof Result.Failure) {
                                        objCreateFailure = obj;
                                    }
                                    return ((Boolean) objCreateFailure).booleanValue();
                                }
                                if (map.containsKey("engine.session")) {
                                    str = rawJobDiskFacts.engineSessionRaw;
                                    if (str != null) {
                                        listSplit$default = StringsKt.split$default(StringsKt.trimEnd(str, '\n'), new char[]{'\n'});
                                        if (listSplit$default.size() != 5) {
                                            break;
                                        }
                                        listSubList = listSplit$default.subList(1, 3);
                                        if (listSubList != null) {
                                            it = listSubList.iterator();
                                            do {
                                                if (it.hasNext()) {
                                                    Set set118 = KeepDataFinish.temporarySuHashes;
                                                    if (!KeepDataFinish.validBootStamp((String) listSplit$default.get(3))) {
                                                        break;
                                                    }
                                                    if (map.containsKey("engine.step")) {
                                                        str2 = rawJobDiskFacts.engineStepRaw;
                                                        if (str2 != null) {
                                                            break;
                                                            break;
                                                        }
                                                        break;
                                                        break;
                                                    }
                                                }
                                            } while (HEX64.matches((String) it.next()));
                                        } else {
                                            it = listSubList.iterator();
                                            do {
                                                if (it.hasNext()) {
                                                    Set set119 = KeepDataFinish.temporarySuHashes;
                                                    if (!KeepDataFinish.validBootStamp((String) listSplit$default.get(3))) {
                                                        break;
                                                    }
                                                    if (map.containsKey("engine.step")) {
                                                        str2 = rawJobDiskFacts.engineStepRaw;
                                                        if (str2 != null) {
                                                            break;
                                                            break;
                                                        }
                                                        break;
                                                        break;
                                                    }
                                                }
                                            } while (HEX64.matches((String) it.next()));
                                        }
                                    } else {
                                        break;
                                        break;
                                    }
                                }
                                objCreateFailure = Boolean.TRUE;
                                obj = Boolean.FALSE;
                                if (objCreateFailure instanceof Result.Failure) {
                                    objCreateFailure = obj;
                                }
                                return ((Boolean) objCreateFailure).booleanValue();
                            }
                            if (!map.containsKey("execution.jsonl")) {
                                if (map.containsKey("engine.step")) {
                                    if (map.containsKey("engine.session")) {
                                        str = rawJobDiskFacts.engineSessionRaw;
                                        if (str != null) {
                                            listSplit$default = StringsKt.split$default(StringsKt.trimEnd(str, '\n'), new char[]{'\n'});
                                            if (listSplit$default.size() != 5) {
                                                break;
                                            }
                                            listSubList = listSplit$default.subList(1, 3);
                                            if (listSubList != null) {
                                                it = listSubList.iterator();
                                                do {
                                                    if (it.hasNext()) {
                                                        Set set1110 = KeepDataFinish.temporarySuHashes;
                                                        if (!KeepDataFinish.validBootStamp((String) listSplit$default.get(3))) {
                                                            break;
                                                        }
                                                        if (map.containsKey("engine.step")) {
                                                            str2 = rawJobDiskFacts.engineStepRaw;
                                                            if (str2 != null) {
                                                                break;
                                                                break;
                                                            }
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                } while (HEX64.matches((String) it.next()));
                                            } else {
                                                it = listSubList.iterator();
                                                do {
                                                    if (it.hasNext()) {
                                                        Set set1111 = KeepDataFinish.temporarySuHashes;
                                                        if (!KeepDataFinish.validBootStamp((String) listSplit$default.get(3))) {
                                                            break;
                                                        }
                                                        if (map.containsKey("engine.step")) {
                                                            str2 = rawJobDiskFacts.engineStepRaw;
                                                            if (str2 != null) {
                                                                break;
                                                                break;
                                                            }
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                } while (HEX64.matches((String) it.next()));
                                            }
                                        } else {
                                            break;
                                            break;
                                        }
                                    }
                                    objCreateFailure = Boolean.TRUE;
                                    obj = Boolean.FALSE;
                                    if (objCreateFailure instanceof Result.Failure) {
                                        objCreateFailure = obj;
                                    }
                                    return ((Boolean) objCreateFailure).booleanValue();
                                }
                                if (map.containsKey("engine.session")) {
                                    str = rawJobDiskFacts.engineSessionRaw;
                                    if (str != null) {
                                        listSplit$default = StringsKt.split$default(StringsKt.trimEnd(str, '\n'), new char[]{'\n'});
                                        if (listSplit$default.size() != 5) {
                                            break;
                                        }
                                        listSubList = listSplit$default.subList(1, 3);
                                        if (listSubList != null) {
                                            it = listSubList.iterator();
                                            do {
                                                if (it.hasNext()) {
                                                    Set set1112 = KeepDataFinish.temporarySuHashes;
                                                    if (!KeepDataFinish.validBootStamp((String) listSplit$default.get(3))) {
                                                        break;
                                                    }
                                                    if (map.containsKey("engine.step")) {
                                                        str2 = rawJobDiskFacts.engineStepRaw;
                                                        if (str2 != null) {
                                                            break;
                                                            break;
                                                        }
                                                        break;
                                                        break;
                                                    }
                                                }
                                            } while (HEX64.matches((String) it.next()));
                                        } else {
                                            it = listSubList.iterator();
                                            do {
                                                if (it.hasNext()) {
                                                    Set set1113 = KeepDataFinish.temporarySuHashes;
                                                    if (!KeepDataFinish.validBootStamp((String) listSplit$default.get(3))) {
                                                        break;
                                                    }
                                                    if (map.containsKey("engine.step")) {
                                                        str2 = rawJobDiskFacts.engineStepRaw;
                                                        if (str2 != null) {
                                                            break;
                                                            break;
                                                        }
                                                        break;
                                                        break;
                                                    }
                                                }
                                            } while (HEX64.matches((String) it.next()));
                                        }
                                    } else {
                                        break;
                                        break;
                                    }
                                }
                                objCreateFailure = Boolean.TRUE;
                                obj = Boolean.FALSE;
                                if (objCreateFailure instanceof Result.Failure) {
                                    objCreateFailure = obj;
                                }
                                return ((Boolean) objCreateFailure).booleanValue();
                            }
                            str3 = rawJobDiskFacts.executionJsonlRaw;
                            if (str3 == null) {
                                break;
                                break;
                            }
                            it2 = StringsKt.lineSequence(str3).iterator();
                            while (true) {
                                linesIterator = (LinesIterator) it2;
                                if (!linesIterator.hasNext()) {
                                    break;
                                    break;
                                }
                                string = StringsKt.trim((String) linesIterator.next()).toString();
                                if (string.length() != 0) {
                                    jSONObject = new JSONObject(string);
                                    strOptString = jSONObject.optString("verb");
                                    if (strOptString.length() == 0) {
                                        strOptString = jSONObject.optString("operation");
                                    }
                                    if (Intrinsics.areEqual(strOptString, "prepare")) {
                                        break;
                                        break;
                                    }
                                    continue;
                                }
                            }
                            if (map.containsKey("engine.step")) {
                                if (map.containsKey("engine.session")) {
                                    str = rawJobDiskFacts.engineSessionRaw;
                                    if (str != null) {
                                        listSplit$default = StringsKt.split$default(StringsKt.trimEnd(str, '\n'), new char[]{'\n'});
                                        if (listSplit$default.size() != 5) {
                                            break;
                                        }
                                        listSubList = listSplit$default.subList(1, 3);
                                        if (listSubList != null) {
                                            it = listSubList.iterator();
                                            do {
                                                if (it.hasNext()) {
                                                    Set set1114 = KeepDataFinish.temporarySuHashes;
                                                    if (!KeepDataFinish.validBootStamp((String) listSplit$default.get(3))) {
                                                        break;
                                                    }
                                                    if (map.containsKey("engine.step")) {
                                                        str2 = rawJobDiskFacts.engineStepRaw;
                                                        if (str2 != null) {
                                                            break;
                                                            break;
                                                        }
                                                        break;
                                                        break;
                                                    }
                                                }
                                            } while (HEX64.matches((String) it.next()));
                                        } else {
                                            it = listSubList.iterator();
                                            do {
                                                if (it.hasNext()) {
                                                    Set set1115 = KeepDataFinish.temporarySuHashes;
                                                    if (!KeepDataFinish.validBootStamp((String) listSplit$default.get(3))) {
                                                        break;
                                                    }
                                                    if (map.containsKey("engine.step")) {
                                                        str2 = rawJobDiskFacts.engineStepRaw;
                                                        if (str2 != null) {
                                                            break;
                                                            break;
                                                        }
                                                        break;
                                                        break;
                                                    }
                                                }
                                            } while (HEX64.matches((String) it.next()));
                                        }
                                    } else {
                                        break;
                                        break;
                                    }
                                }
                                objCreateFailure = Boolean.TRUE;
                                obj = Boolean.FALSE;
                                if (objCreateFailure instanceof Result.Failure) {
                                    objCreateFailure = obj;
                                }
                                return ((Boolean) objCreateFailure).booleanValue();
                            }
                            if (map.containsKey("engine.session")) {
                                str = rawJobDiskFacts.engineSessionRaw;
                                if (str != null) {
                                    listSplit$default = StringsKt.split$default(StringsKt.trimEnd(str, '\n'), new char[]{'\n'});
                                    if (listSplit$default.size() != 5) {
                                        break;
                                    }
                                    listSubList = listSplit$default.subList(1, 3);
                                    if (listSubList != null) {
                                        it = listSubList.iterator();
                                        do {
                                            if (it.hasNext()) {
                                                Set set1116 = KeepDataFinish.temporarySuHashes;
                                                if (!KeepDataFinish.validBootStamp((String) listSplit$default.get(3))) {
                                                    break;
                                                }
                                                if (map.containsKey("engine.step")) {
                                                    str2 = rawJobDiskFacts.engineStepRaw;
                                                    if (str2 != null) {
                                                        break;
                                                        break;
                                                    }
                                                    break;
                                                    break;
                                                }
                                            }
                                        } while (HEX64.matches((String) it.next()));
                                    } else {
                                        it = listSubList.iterator();
                                        do {
                                            if (it.hasNext()) {
                                                Set set1117 = KeepDataFinish.temporarySuHashes;
                                                if (!KeepDataFinish.validBootStamp((String) listSplit$default.get(3))) {
                                                    break;
                                                }
                                                if (map.containsKey("engine.step")) {
                                                    str2 = rawJobDiskFacts.engineStepRaw;
                                                    if (str2 != null) {
                                                        break;
                                                        break;
                                                    }
                                                    break;
                                                    break;
                                                }
                                            }
                                        } while (HEX64.matches((String) it.next()));
                                    }
                                } else {
                                    break;
                                    break;
                                }
                            }
                            objCreateFailure = Boolean.TRUE;
                            obj = Boolean.FALSE;
                            if (objCreateFailure instanceof Result.Failure) {
                                objCreateFailure = obj;
                            }
                            return ((Boolean) objCreateFailure).booleanValue();
                        }
                        break;
                    }
                }
            }
            return false;
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
    }

    public static boolean evaluateVivoSm31CleanRollback(RawJobDiskFacts rawJobDiskFacts) {
        Object objCreateFailure;
        String str;
        try {
            rawJobDiskFacts.getClass();
            Map map = rawJobDiskFacts.entries;
            boolean z = false;
            if (!map.containsKey("done") && !map.containsKey("vivo.sm31.ok") && !map.containsKey("vivo.trust.failed") && (str = rawJobDiskFacts.vivoSm31FailedRaw) != null) {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.optInt("schema", 0) == 1 && Intrinsics.areEqual(jSONObject.optString("direction"), "global_sm31_stage2") && Intrinsics.areEqual(jSONObject.optString("detail"), "rollback_ok") && ArraysKt.toSet(new String[]{"vivo_sm31_discover_timeout", "vivo_sm31_mint_timeout", "vivo_sm31_invalid_bin", "vivo_sm31_arm", "vivo_sm31_stage"}).contains(jSONObject.optString("reason"))) {
                    z = true;
                }
                objCreateFailure = Boolean.valueOf(z);
                Object obj = Boolean.FALSE;
                if (objCreateFailure instanceof Result.Failure) {
                    objCreateFailure = obj;
                }
                return ((Boolean) objCreateFailure).booleanValue();
            }
            return false;
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00db, code lost:
    
        if (r0.matcher(r12).find() != false) goto L59;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean evaluateVivoUeOverheatAbort(com.xuannguyen.cmtoppo.core.RawJobDiskFacts r12) {
        /*
            Method dump skipped, instruction units count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.core.SessionLedger.evaluateVivoUeOverheatAbort(com.xuannguyen.cmtoppo.core.RawJobDiskFacts):boolean");
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00ea A[Catch: all -> 0x011c, TryCatch #0 {all -> 0x011c, blocks: (B:3:0x000a, B:6:0x0011, B:15:0x004e, B:17:0x0053, B:19:0x005f, B:23:0x0069, B:26:0x0073, B:28:0x007d, B:31:0x0083, B:33:0x008b, B:35:0x0093, B:38:0x009c, B:41:0x00a1, B:44:0x00aa, B:48:0x00bf, B:50:0x00d6, B:58:0x00ea, B:60:0x00f0, B:63:0x00f7, B:65:0x00ff, B:71:0x0117, B:67:0x0107, B:70:0x0111, B:53:0x00dd, B:55:0x00e3, B:9:0x0036, B:10:0x003a, B:12:0x0040), top: B:80:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00f0 A[Catch: all -> 0x011c, TryCatch #0 {all -> 0x011c, blocks: (B:3:0x000a, B:6:0x0011, B:15:0x004e, B:17:0x0053, B:19:0x005f, B:23:0x0069, B:26:0x0073, B:28:0x007d, B:31:0x0083, B:33:0x008b, B:35:0x0093, B:38:0x009c, B:41:0x00a1, B:44:0x00aa, B:48:0x00bf, B:50:0x00d6, B:58:0x00ea, B:60:0x00f0, B:63:0x00f7, B:65:0x00ff, B:71:0x0117, B:67:0x0107, B:70:0x0111, B:53:0x00dd, B:55:0x00e3, B:9:0x0036, B:10:0x003a, B:12:0x0040), top: B:80:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:63:0x00f7 A[Catch: all -> 0x011c, TryCatch #0 {all -> 0x011c, blocks: (B:3:0x000a, B:6:0x0011, B:15:0x004e, B:17:0x0053, B:19:0x005f, B:23:0x0069, B:26:0x0073, B:28:0x007d, B:31:0x0083, B:33:0x008b, B:35:0x0093, B:38:0x009c, B:41:0x00a1, B:44:0x00aa, B:48:0x00bf, B:50:0x00d6, B:58:0x00ea, B:60:0x00f0, B:63:0x00f7, B:65:0x00ff, B:71:0x0117, B:67:0x0107, B:70:0x0111, B:53:0x00dd, B:55:0x00e3, B:9:0x0036, B:10:0x003a, B:12:0x0040), top: B:80:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0111 A[Catch: all -> 0x011c, TryCatch #0 {all -> 0x011c, blocks: (B:3:0x000a, B:6:0x0011, B:15:0x004e, B:17:0x0053, B:19:0x005f, B:23:0x0069, B:26:0x0073, B:28:0x007d, B:31:0x0083, B:33:0x008b, B:35:0x0093, B:38:0x009c, B:41:0x00a1, B:44:0x00aa, B:48:0x00bf, B:50:0x00d6, B:58:0x00ea, B:60:0x00f0, B:63:0x00f7, B:65:0x00ff, B:71:0x0117, B:67:0x0107, B:70:0x0111, B:53:0x00dd, B:55:0x00e3, B:9:0x0036, B:10:0x003a, B:12:0x0040), top: B:80:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0127  */
    public static boolean evaluateVivoUePreKSuccessReboot(RawJobDiskFacts rawJobDiskFacts, String str, String str2, Boolean bool, boolean z) {
        Object objCreateFailure;
        Object obj;
        String str3;
        String str4;
        String strTrimEnd;
        try {
            boolean zAreEqual = false;
            if (rawJobDiskFacts.isOemContract) {
                List listListOf = UnsignedKt.listOf((Object[]) new String[]{"done", "write.started", "engine.session", "engine.update.ok", "engine.installed", "engine.activated", "vivo.ue.ksuccess", "vivo.postfix.ok", "vivo.postfix.failed", "vivo.trust.failed", "worker.failure"});
                if (!listListOf.isEmpty()) {
                    Iterator it = listListOf.iterator();
                    do {
                        if (it.hasNext()) {
                        }
                    } while (!rawJobDiskFacts.has((String) it.next()));
                }
                String str5 = rawJobDiskFacts.engineStepRaw;
                String strSubstringAfterLast$default = (str5 == null || (strTrimEnd = StringsKt.trimEnd(str5, '\n')) == null) ? null : StringsKt.substringAfterLast$default(strTrimEnd, '\n');
                if (strSubstringAfterLast$default == null) {
                    strSubstringAfterLast$default = "";
                }
                if (!strSubstringAfterLast$default.equals("vivo_update_engine") || ((rawJobDiskFacts.entries.containsKey("engine.update.log") && ((str4 = rawJobDiskFacts.engineUpdateLogRaw) == null || StringsKt.contains(str4, "ErrorCode::kSuccess", false) || StringsKt.contains(str4, "kSuccess (0)", false) || StringsKt.contains(str4, "UPDATE_STATUS_UPDATED_NEED_REBOOT", false))) || (str3 = rawJobDiskFacts.probeBoot) == null)) {
                    break;
                    break;
                    break;
                    break;
                    break;
                    break;
                }
                Set set = KeepDataFinish.temporarySuHashes;
                if (!KeepDataFinish.validBootStamp(str3)) {
                    break;
                }
                String str6 = rawJobDiskFacts.sourceSlot;
                if (!CollectionsKt.contains(ArraysKt.toSet(new String[]{"a", "b"}), str6)) {
                    break;
                }
                if (!z) {
                    if (!StringsKt.isBlank(str2) && !str2.equalsIgnoreCase(str6)) {
                        break;
                    }
                    if (StringsKt.isBlank(str)) {
                        if (KeepDataFinish.validBootStamp(str)) {
                            break;
                        }
                        zAreEqual = str.equals(str3) ? true : true;
                    } else {
                        zAreEqual = Intrinsics.areEqual(bool, Boolean.TRUE);
                    }
                    objCreateFailure = Boolean.valueOf(zAreEqual);
                    obj = Boolean.FALSE;
                    if (objCreateFailure instanceof Result.Failure) {
                        objCreateFailure = obj;
                    }
                    return ((Boolean) objCreateFailure).booleanValue();
                }
                Set set2 = ArraysKt.toSet(new String[]{"a", "b"});
                String lowerCase = str2.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                if (!set2.contains(lowerCase) || !str2.equalsIgnoreCase(str6)) {
                    break;
                    break;
                }
                if (StringsKt.isBlank(str)) {
                    zAreEqual = Intrinsics.areEqual(bool, Boolean.TRUE);
                } else {
                    if (KeepDataFinish.validBootStamp(str)) {
                        break;
                    }
                    if ((str.equals(str3) && !Intrinsics.areEqual(bool, Boolean.FALSE)) || Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    }
                }
                objCreateFailure = Boolean.valueOf(zAreEqual);
                obj = Boolean.FALSE;
                if (objCreateFailure instanceof Result.Failure) {
                    objCreateFailure = obj;
                }
                return ((Boolean) objCreateFailure).booleanValue();
            }
            return false;
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
    }

    public static boolean hasDoneMarker(File file) {
        Object objCreateFailure;
        if (file != null) {
            try {
                objCreateFailure = Boolean.valueOf(!Files.notExists(new File(file, "done").toPath(), LinkOption.NOFOLLOW_LINKS));
            } catch (Throwable th) {
                objCreateFailure = ResultKt.createFailure(th);
            }
            Object obj = Boolean.FALSE;
            if (objCreateFailure instanceof Result.Failure) {
                objCreateFailure = obj;
            }
            if (((Boolean) objCreateFailure).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static boolean hasWriteStarted(File file) {
        Object objCreateFailure;
        if (file != null) {
            try {
                objCreateFailure = Boolean.valueOf(!Files.notExists(new File(file, "write.started").toPath(), LinkOption.NOFOLLOW_LINKS));
            } catch (Throwable th) {
                objCreateFailure = ResultKt.createFailure(th);
            }
            Object obj = Boolean.FALSE;
            if (objCreateFailure instanceof Result.Failure) {
                objCreateFailure = obj;
            }
            if (((Boolean) objCreateFailure).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static boolean isOemEngineOwned(RawJobDiskFacts rawJobDiskFacts, boolean z) {
        boolean z2 = rawJobDiskFacts.isOemContract;
        Map map = rawJobDiskFacts.entries;
        if (z2) {
            return (map.containsKey("engine.session") || map.containsKey("engine.step") || map.containsKey("write.started")) && !z;
        }
        return false;
    }

    public static /* synthetic */ boolean isOemEngineOwned$default(RawJobDiskFacts rawJobDiskFacts) {
        return isOemEngineOwned(rawJobDiskFacts, evaluateVivoUeOverheatAbort(rawJobDiskFacts));
    }

    public static boolean isOemPreUpdateFailedAbort(File file) {
        RawJobDiskFacts rawJobDiskFactsScanDiskFacts = scanDiskFacts(file);
        if (rawJobDiskFactsScanDiskFacts.isDirectory) {
            return evaluateOemPreUpdateAbort(rawJobDiskFactsScanDiskFacts);
        }
        return false;
    }

    public static boolean isReplaceableBeforeWriteOrEngine(File file, boolean z) {
        file.getClass();
        RawJobDiskFacts rawJobDiskFactsScanDiskFacts = scanDiskFacts(file);
        boolean z2 = rawJobDiskFactsScanDiskFacts.isDirectory;
        Map map = rawJobDiskFactsScanDiskFacts.entries;
        if (z2) {
            return ((z && map.containsKey("done")) || map.containsKey("write.started") || map.containsKey("engine.session") || map.containsKey("engine.step") || isOemEngineOwned$default(rawJobDiskFactsScanDiskFacts)) ? false : true;
        }
        return false;
    }

    public static boolean isVerifiedExitedExecutionLease$app(LeaseProof.UnlockedExited unlockedExited, boolean z, String str, String str2) {
        boolean z2;
        unlockedExited.getClass();
        String str3 = unlockedExited.bootStamp;
        String str4 = unlockedExited.profileHash;
        String str5 = unlockedExited.phase;
        str5.getClass();
        if (EXECUTION_LEASE_PHASES.contains(str5)) {
            z2 = true;
        } else {
            z2 = StringsKt__StringsJVMKt.startsWith(str5, "x9u_", false) ? !ArraysKt.toSet(new String[]{"x9u_probe", "x9u_inspect", "x9u_plan", "x9u_dry-run", "x9u_running", "x9u_status"}).contains(str5) : false;
        }
        return z2 && (str == null || StringsKt.isBlank(str) || StringsKt.isBlank(str4) || str4.equals(str)) && ((str2 == null || StringsKt.isBlank(str2) || StringsKt.isBlank(str3) || str3.equals(str2)) && (!z || str5.equals("engine-cancel")));
    }

    public static WorkerProbeReading observeViaBridge(IShellBridge iShellBridge, File file, boolean z, Function0 function0) throws JSONException {
        Object objCreateFailure;
        String str;
        Object objCreateFailure2;
        Object objCreateFailure3;
        Object objCreateFailure4;
        iShellBridge.getClass();
        file.getClass();
        String strWorkerStatus = iShellBridge.workerStatus(file.getAbsolutePath());
        WorkerObservation.Companion.getClass();
        WorkerObservation workerObservation = SimUpgrade.parse(strWorkerStatus);
        try {
            objCreateFailure = Boolean.valueOf(Intrinsics.areEqual(new JSONObject(strWorkerStatus).optString("observation"), "retained_worker_v1"));
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        Object obj = Boolean.FALSE;
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = obj;
        }
        boolean zBooleanValue = ((Boolean) objCreateFailure).booleanValue();
        if (workerObservation == WorkerObservation.UNKNOWN && !zBooleanValue && function0 != null) {
            try {
                objCreateFailure4 = (String) function0.invoke();
            } catch (Throwable th2) {
                objCreateFailure4 = ResultKt.createFailure(th2);
            }
            Throwable thM691exceptionOrNullimpl = Result.m691exceptionOrNullimpl(objCreateFailure4);
            if (thM691exceptionOrNullimpl != null) {
                JSONObject jSONObjectPut = ErrorCode$EnumUnboxingLocalUtility.m724m("state", "UNKNOWN").put("cause", thM691exceptionOrNullimpl.getClass().getSimpleName());
                List list = ErrorReport.files;
                String message = thM691exceptionOrNullimpl.getMessage();
                if (message == null) {
                    message = "";
                }
                objCreateFailure4 = jSONObjectPut.put("detail", StringsKt.take(1500, ErrorReport.redact$app(message))).toString();
                objCreateFailure4.getClass();
            }
            strWorkerStatus = (String) objCreateFailure4;
        }
        WorkerObservation.Companion.getClass();
        if (SimUpgrade.parse(strWorkerStatus) == WorkerObservation.UNKNOWN) {
            LeaseProof leaseProofProbeLease = probeLease(file);
            if (leaseProofProbeLease instanceof LeaseProof.LockedLive) {
                str = ((LeaseProof.LockedLive) leaseProofProbeLease).bootStamp;
                strWorkerStatus = "RUNNING_THIS_JOB";
                if (StringsKt.isBlank(str)) {
                }
            } else if (leaseProofProbeLease instanceof LeaseProof.UnlockedExited) {
                LeaseProof.UnlockedExited unlockedExited = (LeaseProof.UnlockedExited) leaseProofProbeLease;
                try {
                    objCreateFailure3 = Boolean.valueOf(!Files.notExists(new File(file, "engine.cancel.intent").toPath(), LinkOption.NOFOLLOW_LINKS));
                } catch (Throwable th3) {
                    objCreateFailure3 = ResultKt.createFailure(th3);
                }
                Object obj2 = Boolean.FALSE;
                if (objCreateFailure3 instanceof Result.Failure) {
                    objCreateFailure3 = obj2;
                }
                if (isVerifiedExitedExecutionLease$app(unlockedExited, ((Boolean) objCreateFailure3).booleanValue(), null, null)) {
                    strWorkerStatus = "IDLE";
                }
            }
            str = null;
        } else {
            str = null;
        }
        if (z) {
            try {
                objCreateFailure2 = new JSONObject(iShellBridge.identity()).optString("bootStamp");
            } catch (Throwable th4) {
                objCreateFailure2 = ResultKt.createFailure(th4);
            }
            if (objCreateFailure2 instanceof Result.Failure) {
                objCreateFailure2 = null;
            }
            String str2 = (String) objCreateFailure2;
            if (str2 != null) {
                String str3 = StringsKt.isBlank(str2) ? null : str2;
                if (str3 != null) {
                    str = str3;
                }
            }
        }
        strWorkerStatus.getClass();
        return new WorkerProbeReading(strWorkerStatus, str);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static ParsedLeaseWire parseLeaseWire(String str) {
        List listLines = StringsKt.lines(StringsKt.trimEnd(str, '\r', '\n'));
        if (listLines.isEmpty() || !Intrinsics.areEqual(listLines.get(0), "CMT_WORKER_LEASE_1")) {
            return null;
        }
        String str2 = "";
        String str3 = "";
        int iIntValue = -1;
        String str4 = str3;
        for (String str5 : CollectionsKt.drop(listLines, 1)) {
            int iIndexOf$default = StringsKt.indexOf$default(str5, '=', 0, 6);
            if (iIndexOf$default <= 0) {
                return null;
            }
            String strSubstring = str5.substring(0, iIndexOf$default);
            String strSubstring2 = str5.substring(iIndexOf$default + 1);
            switch (strSubstring.hashCode()) {
                case -309425751:
                    if (strSubstring.equals("profile")) {
                        str2 = strSubstring2;
                    }
                    break;
                case 110987:
                    if (strSubstring.equals("pid")) {
                        Integer intOrNull = StringsKt__StringsJVMKt.toIntOrNull(strSubstring2);
                        if (intOrNull == null) {
                            return null;
                        }
                        iIntValue = intOrNull.intValue();
                    } else {
                        continue;
                    }
                    break;
                case 3029746:
                    if (strSubstring.equals("boot")) {
                        str3 = strSubstring2;
                    }
                    break;
                case 106629499:
                    if (strSubstring.equals("phase")) {
                        str4 = strSubstring2;
                    }
                    break;
            }
        }
        if ((str2.length() > 0 && !HEX64.matches(str2)) || StringsKt.isBlank(str4) || iIntValue <= 0) {
            return null;
        }
        if (str3.length() > 0) {
            Set set = KeepDataFinish.temporarySuHashes;
            if (!KeepDataFinish.validBootStamp(str3)) {
                return null;
            }
        }
        ParsedLeaseWire parsedLeaseWire = new ParsedLeaseWire();
        parsedLeaseWire.profileHash = str2;
        parsedLeaseWire.phase = str4;
        parsedLeaseWire.pid = iIntValue;
        parsedLeaseWire.bootStamp = str3;
        VarHandle.storeStoreFence();
        return parsedLeaseWire;
    }

    public static LeaseProof probeLease(File file) {
        LeaseProof leaseProofProbeLeaseLocked;
        if (file == null) {
            return LeaseProof.Absent.INSTANCE;
        }
        synchronized (jvmLeaseProbeLock) {
            leaseProofProbeLeaseLocked = probeLeaseLocked(file);
        }
        return leaseProofProbeLeaseLocked;
    }

    public static LeaseProof probeLeaseLocked(File file) {
        Object objCreateFailure;
        Object objCreateFailure2;
        int i;
        try {
            objCreateFailure = Boolean.valueOf(Files.isDirectory(file.toPath(), LinkOption.NOFOLLOW_LINKS));
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        Object obj = Boolean.FALSE;
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = obj;
        }
        if (((Boolean) objCreateFailure).booleanValue()) {
            Path pathM = ErrorCode$EnumUnboxingLocalUtility.m(file, "worker.lease");
            for (int i2 = 0; i2 < 2; i2++) {
                try {
                    try {
                        LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
                        BasicFileAttributes attributes = Files.readAttributes(pathM, (Class<BasicFileAttributes>) BasicFileAttributes.class, linkOption);
                        if (attributes.isRegularFile() && !attributes.isSymbolicLink()) {
                            long size = attributes.size();
                            if (1 <= size && size < 2049) {
                                Object objFileKey = null;
                                try {
                                    Object attribute = Files.getAttribute(pathM, "unix:nlink", linkOption);
                                    objCreateFailure2 = attribute instanceof Integer ? (Integer) attribute : null;
                                } catch (Throwable th2) {
                                    objCreateFailure2 = ResultKt.createFailure(th2);
                                }
                                if (objCreateFailure2 instanceof Result.Failure) {
                                    objCreateFailure2 = null;
                                }
                                Integer num = (Integer) objCreateFailure2;
                                if (num != null && num.intValue() != 1) {
                                    LeaseProof.Unreadable unreadable = new LeaseProof.Unreadable();
                                    unreadable.reason = "hardlink";
                                    VarHandle.storeStoreFence();
                                    return unreadable;
                                }
                                Object objFileKey2 = attributes.fileKey();
                                try {
                                    FileChannel fileChannelOpen = FileChannel.open(pathM, StandardOpenOption.READ, LinkOption.NOFOLLOW_LINKS);
                                    try {
                                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(2048);
                                        int i3 = 0;
                                        while (byteBufferAllocate.hasRemaining() && (i = fileChannelOpen.read(byteBufferAllocate, i3)) > 0) {
                                            i3 += i;
                                        }
                                        if (i3 <= 0) {
                                            LeaseProof.Unreadable unreadable2 = new LeaseProof.Unreadable();
                                            unreadable2.reason = "empty";
                                            VarHandle.storeStoreFence();
                                            ResultKt.closeFinally(fileChannelOpen, (Throwable) null);
                                            return unreadable2;
                                        }
                                        byte[] bArrArray = byteBufferAllocate.array();
                                        bArrArray.getClass();
                                        ParsedLeaseWire leaseWire = parseLeaseWire(new String(bArrArray, 0, i3, Charsets.UTF_8));
                                        if (leaseWire == null) {
                                            LeaseProof.Unreadable unreadable3 = new LeaseProof.Unreadable();
                                            unreadable3.reason = "malformed_wire";
                                            VarHandle.storeStoreFence();
                                            ResultKt.closeFinally(fileChannelOpen, (Throwable) null);
                                            return unreadable3;
                                        }
                                        try {
                                            FileLock fileLockTryLock = fileChannelOpen.tryLock(0L, Long.MAX_VALUE, true);
                                            if (fileLockTryLock == null) {
                                                String str = leaseWire.profileHash;
                                                String str2 = leaseWire.phase;
                                                int i4 = leaseWire.pid;
                                                String str3 = leaseWire.bootStamp;
                                                LeaseProof.LockedLive lockedLive = new LeaseProof.LockedLive();
                                                lockedLive.profileHash = str;
                                                lockedLive.phase = str2;
                                                lockedLive.pid = i4;
                                                lockedLive.bootStamp = str3;
                                                VarHandle.storeStoreFence();
                                                fileChannelOpen.close();
                                                return lockedLive;
                                            }
                                            fileLockTryLock.release();
                                            try {
                                                objFileKey = Files.readAttributes(pathM, BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS).fileKey();
                                            } catch (NoSuchFileException unused) {
                                            }
                                            if (objFileKey2 == null || Intrinsics.areEqual(objFileKey, objFileKey2)) {
                                                String str4 = leaseWire.profileHash;
                                                String str5 = leaseWire.phase;
                                                int i5 = leaseWire.pid;
                                                String str6 = leaseWire.bootStamp;
                                                LeaseProof.UnlockedExited unlockedExited = new LeaseProof.UnlockedExited();
                                                unlockedExited.profileHash = str4;
                                                unlockedExited.phase = str5;
                                                unlockedExited.pid = i5;
                                                unlockedExited.bootStamp = str6;
                                                VarHandle.storeStoreFence();
                                                fileChannelOpen.close();
                                                return unlockedExited;
                                            }
                                            if (i2 != 0) {
                                                LeaseProof.Unreadable unreadable4 = new LeaseProof.Unreadable();
                                                unreadable4.reason = "inode_rotated";
                                                VarHandle.storeStoreFence();
                                                fileChannelOpen.close();
                                                return unreadable4;
                                            }
                                            fileChannelOpen.close();
                                        } catch (OverlappingFileLockException unused2) {
                                            LeaseProof.Unreadable unreadable5 = new LeaseProof.Unreadable();
                                            unreadable5.reason = "overlapping_lock";
                                            VarHandle.storeStoreFence();
                                            ResultKt.closeFinally(fileChannelOpen, (Throwable) null);
                                            return unreadable5;
                                        }
                                    } catch (Throwable th3) {
                                        try {
                                            throw th3;
                                        } catch (Throwable th4) {
                                            ResultKt.closeFinally(fileChannelOpen, th3);
                                            throw th4;
                                        }
                                    }
                                } catch (Exception e) {
                                    String simpleName = e.getClass().getSimpleName();
                                    LeaseProof.Unreadable unreadable6 = new LeaseProof.Unreadable();
                                    unreadable6.reason = simpleName;
                                    VarHandle.storeStoreFence();
                                    return unreadable6;
                                }
                            }
                        }
                        LeaseProof.Unreadable unreadable7 = new LeaseProof.Unreadable();
                        unreadable7.reason = "invalid_stat";
                        VarHandle.storeStoreFence();
                        return unreadable7;
                    } catch (IOException e2) {
                        String simpleName2 = e2.getClass().getSimpleName();
                        LeaseProof.Unreadable unreadable8 = new LeaseProof.Unreadable();
                        unreadable8.reason = simpleName2;
                        VarHandle.storeStoreFence();
                        return unreadable8;
                    }
                } catch (NoSuchFileException unused3) {
                }
            }
            LeaseProof.Unreadable unreadable9 = new LeaseProof.Unreadable();
            unreadable9.reason = "retry_exhausted";
            VarHandle.storeStoreFence();
            return unreadable9;
        }
        return LeaseProof.Absent.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x018d  */
    /* JADX WARN: Code duplicated, block: B:113:0x0193  */
    /* JADX WARN: Code duplicated, block: B:115:0x019a  */
    /* JADX WARN: Code duplicated, block: B:116:0x019c  */
    /* JADX WARN: Code duplicated, block: B:119:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:133:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:135:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:138:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:140:0x0200  */
    /* JADX WARN: Code duplicated, block: B:141:0x0203  */
    /* JADX WARN: Code duplicated, block: B:144:0x020b  */
    /* JADX WARN: Code duplicated, block: B:146:0x020e  */
    /* JADX WARN: Code duplicated, block: B:149:0x0216  */
    /* JADX WARN: Code duplicated, block: B:150:0x0219 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:151:0x021b  */
    /* JADX WARN: Code duplicated, block: B:152:0x021e  */
    /* JADX WARN: Code duplicated, block: B:153:0x0220  */
    /* JADX WARN: Code duplicated, block: B:178:0x0260  */
    /* JADX WARN: Code duplicated, block: B:181:0x0270  */
    /* JADX WARN: Code duplicated, block: B:184:0x027d  */
    /* JADX WARN: Code duplicated, block: B:187:0x0287  */
    /* JADX WARN: Code duplicated, block: B:190:0x0298 A[LOOP:9: B:185:0x0281->B:190:0x0298, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:193:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:196:0x02af  */
    /* JADX WARN: Code duplicated, block: B:199:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:202:0x02cb A[LOOP:8: B:197:0x02b3->B:202:0x02cb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:206:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:218:0x030e  */
    /* JADX WARN: Code duplicated, block: B:220:0x0312 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:224:0x031a  */
    /* JADX WARN: Code duplicated, block: B:227:0x0323  */
    /* JADX WARN: Code duplicated, block: B:228:0x032d  */
    /* JADX WARN: Code duplicated, block: B:231:0x0354  */
    /* JADX WARN: Code duplicated, block: B:237:0x036b  */
    /* JADX WARN: Code duplicated, block: B:240:0x0380  */
    /* JADX WARN: Code duplicated, block: B:245:0x0397  */
    /* JADX WARN: Code duplicated, block: B:248:0x039f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:250:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:252:0x03a6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:265:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:268:0x03cd A[PHI: r0
      0x03cd: PHI (r0v205 com.xuannguyen.cmtoppo.core.CleanRecovery) = (r0v52 com.xuannguyen.cmtoppo.core.CleanRecovery), (r0v54 com.xuannguyen.cmtoppo.core.CleanRecovery) binds: [B:267:0x03cb, B:276:0x03e6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:269:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:270:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:279:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:282:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:284:0x03fa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:299:0x041f  */
    /* JADX WARN: Code duplicated, block: B:302:0x0429  */
    /* JADX WARN: Code duplicated, block: B:304:0x0434  */
    /* JADX WARN: Code duplicated, block: B:307:0x0439  */
    /* JADX WARN: Code duplicated, block: B:312:0x0444  */
    /* JADX WARN: Code duplicated, block: B:315:0x0449  */
    /* JADX WARN: Code duplicated, block: B:316:0x044c  */
    /* JADX WARN: Code duplicated, block: B:317:0x044e A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:318:0x0451 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:323:0x045b  */
    /* JADX WARN: Code duplicated, block: B:325:0x045f  */
    /* JADX WARN: Code duplicated, block: B:329:0x046f A[Catch: all -> 0x05a4, TRY_LEAVE, TryCatch #3 {all -> 0x05a4, blocks: (B:327:0x0469, B:329:0x046f), top: B:686:0x0469 }] */
    /* JADX WARN: Code duplicated, block: B:347:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:355:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:358:0x0510 A[Catch: all -> 0x049a, TryCatch #9 {all -> 0x049a, blocks: (B:338:0x0495, B:348:0x04b0, B:351:0x04ba, B:356:0x04c2, B:358:0x0510, B:360:0x051b, B:362:0x0521, B:364:0x0528, B:374:0x0555, B:376:0x055f, B:379:0x056a, B:380:0x056e, B:382:0x0574, B:367:0x0533, B:369:0x053a, B:372:0x054f, B:373:0x0554), top: B:696:0x0495 }] */
    /* JADX WARN: Code duplicated, block: B:359:0x0519  */
    /* JADX WARN: Code duplicated, block: B:362:0x0521 A[Catch: all -> 0x049a, TryCatch #9 {all -> 0x049a, blocks: (B:338:0x0495, B:348:0x04b0, B:351:0x04ba, B:356:0x04c2, B:358:0x0510, B:360:0x051b, B:362:0x0521, B:364:0x0528, B:374:0x0555, B:376:0x055f, B:379:0x056a, B:380:0x056e, B:382:0x0574, B:367:0x0533, B:369:0x053a, B:372:0x054f, B:373:0x0554), top: B:696:0x0495 }] */
    /* JADX WARN: Code duplicated, block: B:363:0x0526  */
    /* JADX WARN: Code duplicated, block: B:366:0x0532  */
    /* JADX WARN: Code duplicated, block: B:367:0x0533 A[Catch: all -> 0x049a, TryCatch #9 {all -> 0x049a, blocks: (B:338:0x0495, B:348:0x04b0, B:351:0x04ba, B:356:0x04c2, B:358:0x0510, B:360:0x051b, B:362:0x0521, B:364:0x0528, B:374:0x0555, B:376:0x055f, B:379:0x056a, B:380:0x056e, B:382:0x0574, B:367:0x0533, B:369:0x053a, B:372:0x054f, B:373:0x0554), top: B:696:0x0495 }] */
    /* JADX WARN: Code duplicated, block: B:369:0x053a A[Catch: all -> 0x049a, TryCatch #9 {all -> 0x049a, blocks: (B:338:0x0495, B:348:0x04b0, B:351:0x04ba, B:356:0x04c2, B:358:0x0510, B:360:0x051b, B:362:0x0521, B:364:0x0528, B:374:0x0555, B:376:0x055f, B:379:0x056a, B:380:0x056e, B:382:0x0574, B:367:0x0533, B:369:0x053a, B:372:0x054f, B:373:0x0554), top: B:696:0x0495 }] */
    /* JADX WARN: Code duplicated, block: B:371:0x054c A[LOOP:7: B:368:0x0538->B:371:0x054c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:379:0x056a A[Catch: all -> 0x049a, TryCatch #9 {all -> 0x049a, blocks: (B:338:0x0495, B:348:0x04b0, B:351:0x04ba, B:356:0x04c2, B:358:0x0510, B:360:0x051b, B:362:0x0521, B:364:0x0528, B:374:0x0555, B:376:0x055f, B:379:0x056a, B:380:0x056e, B:382:0x0574, B:367:0x0533, B:369:0x053a, B:372:0x054f, B:373:0x0554), top: B:696:0x0495 }] */
    /* JADX WARN: Code duplicated, block: B:382:0x0574 A[Catch: all -> 0x049a, TRY_LEAVE, TryCatch #9 {all -> 0x049a, blocks: (B:338:0x0495, B:348:0x04b0, B:351:0x04ba, B:356:0x04c2, B:358:0x0510, B:360:0x051b, B:362:0x0521, B:364:0x0528, B:374:0x0555, B:376:0x055f, B:379:0x056a, B:380:0x056e, B:382:0x0574, B:367:0x0533, B:369:0x053a, B:372:0x054f, B:373:0x0554), top: B:696:0x0495 }] */
    /* JADX WARN: Code duplicated, block: B:386:0x0581 A[LOOP:6: B:380:0x056e->B:386:0x0581, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:395:0x059a A[Catch: all -> 0x0588, TryCatch #6 {all -> 0x0588, blocks: (B:391:0x058a, B:393:0x0592, B:396:0x05a1, B:395:0x059a, B:384:0x057b, B:387:0x0582, B:388:0x0587, B:399:0x05ab), top: B:691:0x046d }] */
    /* JADX WARN: Code duplicated, block: B:404:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:409:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:411:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:414:0x060c  */
    /* JADX WARN: Code duplicated, block: B:417:0x0615  */
    /* JADX WARN: Code duplicated, block: B:420:0x061b  */
    /* JADX WARN: Code duplicated, block: B:423:0x0624  */
    /* JADX WARN: Code duplicated, block: B:426:0x062e  */
    /* JADX WARN: Code duplicated, block: B:431:0x0640  */
    /* JADX WARN: Code duplicated, block: B:433:0x064d  */
    /* JADX WARN: Code duplicated, block: B:434:0x0652  */
    /* JADX WARN: Code duplicated, block: B:436:0x0656  */
    /* JADX WARN: Code duplicated, block: B:440:0x066a  */
    /* JADX WARN: Code duplicated, block: B:442:0x0675  */
    /* JADX WARN: Code duplicated, block: B:444:0x067f  */
    /* JADX WARN: Code duplicated, block: B:446:0x0689  */
    /* JADX WARN: Code duplicated, block: B:489:0x0734  */
    /* JADX WARN: Code duplicated, block: B:492:0x073e  */
    /* JADX WARN: Code duplicated, block: B:495:0x0747 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:496:0x0749  */
    /* JADX WARN: Code duplicated, block: B:497:0x074c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:498:0x074e  */
    /* JADX WARN: Code duplicated, block: B:499:0x0751  */
    /* JADX WARN: Code duplicated, block: B:501:0x0759 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:505:0x0766  */
    /* JADX WARN: Code duplicated, block: B:532:0x07ad  */
    /* JADX WARN: Code duplicated, block: B:539:0x07be  */
    /* JADX WARN: Code duplicated, block: B:551:0x07e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:563:0x07fe  */
    /* JADX WARN: Code duplicated, block: B:565:0x0802  */
    /* JADX WARN: Code duplicated, block: B:580:0x0839  */
    /* JADX WARN: Code duplicated, block: B:583:0x083f  */
    /* JADX WARN: Code duplicated, block: B:588:0x0856 A[LOOP:0: B:586:0x0850->B:588:0x0856, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:591:0x0866  */
    /* JADX WARN: Code duplicated, block: B:596:0x0874 A[Catch: all -> 0x08b6, TRY_ENTER, TryCatch #5 {all -> 0x08b6, blocks: (B:593:0x086a, B:596:0x0874, B:612:0x08b8, B:614:0x08bc, B:615:0x08c7, B:617:0x08cd, B:599:0x087b, B:600:0x087f, B:602:0x0885), top: B:689:0x086a }] */
    /* JADX WARN: Code duplicated, block: B:598:0x087a  */
    /* JADX WARN: Code duplicated, block: B:599:0x087b A[Catch: all -> 0x08b6, TryCatch #5 {all -> 0x08b6, blocks: (B:593:0x086a, B:596:0x0874, B:612:0x08b8, B:614:0x08bc, B:615:0x08c7, B:617:0x08cd, B:599:0x087b, B:600:0x087f, B:602:0x0885), top: B:689:0x086a }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:602:0x0885 A[Catch: all -> 0x08b6, TryCatch #5 {all -> 0x08b6, blocks: (B:593:0x086a, B:596:0x0874, B:612:0x08b8, B:614:0x08bc, B:615:0x08c7, B:617:0x08cd, B:599:0x087b, B:600:0x087f, B:602:0x0885), top: B:689:0x086a }] */
    /* JADX WARN: Code duplicated, block: B:604:0x08a1 A[LOOP:3: B:600:0x087f->B:604:0x08a1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:614:0x08bc A[Catch: all -> 0x08b6, TryCatch #5 {all -> 0x08b6, blocks: (B:593:0x086a, B:596:0x0874, B:612:0x08b8, B:614:0x08bc, B:615:0x08c7, B:617:0x08cd, B:599:0x087b, B:600:0x087f, B:602:0x0885), top: B:689:0x086a }] */
    /* JADX WARN: Code duplicated, block: B:617:0x08cd A[Catch: all -> 0x08b6, TRY_LEAVE, TryCatch #5 {all -> 0x08b6, blocks: (B:593:0x086a, B:596:0x0874, B:612:0x08b8, B:614:0x08bc, B:615:0x08c7, B:617:0x08cd, B:599:0x087b, B:600:0x087f, B:602:0x0885), top: B:689:0x086a }] */
    /* JADX WARN: Code duplicated, block: B:628:0x0919 A[Catch: all -> 0x0909, TryCatch #8 {all -> 0x0909, blocks: (B:621:0x08df, B:626:0x090d, B:628:0x0919, B:629:0x091b, B:630:0x0930, B:632:0x0936, B:634:0x0946, B:635:0x094f, B:643:0x096a), top: B:694:0x08df }] */
    /* JADX WARN: Code duplicated, block: B:632:0x0936 A[Catch: all -> 0x0909, TryCatch #8 {all -> 0x0909, blocks: (B:621:0x08df, B:626:0x090d, B:628:0x0919, B:629:0x091b, B:630:0x0930, B:632:0x0936, B:634:0x0946, B:635:0x094f, B:643:0x096a), top: B:694:0x08df }] */
    /* JADX WARN: Code duplicated, block: B:634:0x0946 A[Catch: all -> 0x0909, TryCatch #8 {all -> 0x0909, blocks: (B:621:0x08df, B:626:0x090d, B:628:0x0919, B:629:0x091b, B:630:0x0930, B:632:0x0936, B:634:0x0946, B:635:0x094f, B:643:0x096a), top: B:694:0x08df }] */
    /* JADX WARN: Code duplicated, block: B:635:0x094f A[Catch: all -> 0x0909, TryCatch #8 {all -> 0x0909, blocks: (B:621:0x08df, B:626:0x090d, B:628:0x0919, B:629:0x091b, B:630:0x0930, B:632:0x0936, B:634:0x0946, B:635:0x094f, B:643:0x096a), top: B:694:0x08df }] */
    /* JADX WARN: Code duplicated, block: B:637:0x0957  */
    /* JADX WARN: Code duplicated, block: B:639:0x095c  */
    /* JADX WARN: Code duplicated, block: B:641:0x0961  */
    /* JADX WARN: Code duplicated, block: B:642:0x0964  */
    /* JADX WARN: Code duplicated, block: B:655:0x09cd  */
    /* JADX WARN: Code duplicated, block: B:656:0x09ce A[Catch: all -> 0x0996, TryCatch #4 {all -> 0x0996, blocks: (B:647:0x0972, B:653:0x099b, B:656:0x09ce, B:657:0x09d5, B:658:0x09d6, B:659:0x09e3, B:660:0x09e4, B:661:0x09e9), top: B:688:0x0872 }] */
    /* JADX WARN: Code duplicated, block: B:658:0x09d6 A[Catch: all -> 0x0996, TryCatch #4 {all -> 0x0996, blocks: (B:647:0x0972, B:653:0x099b, B:656:0x09ce, B:657:0x09d5, B:658:0x09d6, B:659:0x09e3, B:660:0x09e4, B:661:0x09e9), top: B:688:0x0872 }] */
    /* JADX WARN: Code duplicated, block: B:665:0x09f2  */
    /* JADX WARN: Code duplicated, block: B:668:0x09fe A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:671:0x0a05  */
    /* JADX WARN: Code duplicated, block: B:684:0x01bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:705:0x08a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:708:0x0621 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:709:0x063a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:710:? A[LOOP:5: B:424:0x0628->B:710:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:711:0x0582 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:714:0x054f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:715:0x02ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:716:0x02c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:717:0x027a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:718:0x02c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0106  */
    /* JADX WARN: Code duplicated, block: B:79:0x0127  */
    /* JADX WARN: Code duplicated, block: B:82:0x0131  */
    /* JADX WARN: Code duplicated, block: B:84:0x0137  */
    /* JADX WARN: Code duplicated, block: B:93:0x0151  */
    /* JADX WARN: Code duplicated, block: B:94:0x0153  */
    /* JADX WARN: Code duplicated, block: B:97:0x0166  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5, types: [com.xuannguyen.cmtoppo.core.LedgerStage] */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v12 */
    /* JADX WARN: Type inference failed for: r19v14 */
    /* JADX WARN: Type inference failed for: r19v15 */
    /* JADX WARN: Type inference failed for: r19v18 */
    /* JADX WARN: Type inference failed for: r19v19 */
    /* JADX WARN: Type inference failed for: r19v20 */
    /* JADX WARN: Type inference failed for: r19v21 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r21v4, types: [com.xuannguyen.cmtoppo.core.WorkerObservation] */
    /* JADX WARN: Type inference failed for: r24v18 */
    /* JADX WARN: Type inference failed for: r24v19 */
    /* JADX WARN: Type inference failed for: r24v20 */
    /* JADX WARN: Type inference failed for: r24v21 */
    /* JADX WARN: Type inference failed for: r24v4 */
    /* JADX WARN: Type inference failed for: r24v6 */
    /* JADX WARN: Type inference failed for: r46v1, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r55v0 */
    /* JADX WARN: Type inference failed for: r55v10 */
    /* JADX WARN: Type inference failed for: r55v11 */
    /* JADX WARN: Type inference failed for: r55v12 */
    /* JADX WARN: Type inference failed for: r55v13 */
    /* JADX WARN: Type inference failed for: r55v14 */
    /* JADX WARN: Type inference failed for: r55v15 */
    /* JADX WARN: Type inference failed for: r55v16 */
    /* JADX WARN: Type inference failed for: r55v17 */
    /* JADX WARN: Type inference failed for: r55v2 */
    /* JADX WARN: Type inference failed for: r55v4 */
    /* JADX WARN: Type inference failed for: r55v5 */
    /* JADX WARN: Type inference failed for: r55v7 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r91v0 */
    /* JADX WARN: Type inference failed for: r95v0 */
    /* JADX WARN: Type inference failed for: r95v1 */
    /* JADX WARN: Type inference failed for: r95v2 */
    /* JADX WARN: Type inference failed for: r95v3 */
    /* JADX WARN: Type inference failed for: r95v4 */
    /* JADX WARN: Type inference failed for: r95v5 */
    public static LedgerVerdict project(RawJobDiskFacts rawJobDiskFacts, LedgerQuery ledgerQuery) {
        int i;
        Object obj;
        char c;
        String str;
        String str2;
        Boolean boolValueOf;
        Boolean bool;
        String str3;
        Boolean bool2;
        Boolean bool3;
        boolean zEvaluateVivoUePreKSuccessReboot;
        boolean z;
        Boolean bool4;
        boolean zIsRegular;
        boolean z2;
        boolean zIsRegular2;
        boolean zDetectCrossedWriteBoundary;
        String str4;
        Object obj2;
        Object objCreateFailure;
        boolean z3;
        Object obj3;
        int iIntValue;
        boolean z4;
        CleanRecovery cleanRecovery;
        Set set;
        Iterator it;
        LeaseProof leaseProof;
        boolean z5;
        Boolean bool5;
        String str5;
        boolean z6;
        boolean z7;
        String str6;
        String lowerCase;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        CleanRecovery cleanRecovery2;
        CleanRecovery cleanRecovery3;
        boolean z12;
        boolean z13;
        WorkerObservation workerObservation;
        ?? r55;
        ?? r19;
        WorkerObservation workerObservation2;
        Boolean bool6;
        ?? r56;
        ?? r57;
        ?? r110;
        WorkerObservation workerObservation3;
        ?? r58;
        ?? r111;
        Object objCreateFailure2;
        WorkerObservation workerObservation4;
        boolean z14;
        Object obj4;
        boolean zEvaluateVivoSm31CleanRollback;
        boolean z15;
        Boolean bool7;
        String strSubstringAfterLast$default;
        Boolean bool8;
        boolean z16;
        List listListOf;
        List listListOf2;
        ArrayList arrayListPlus;
        int size;
        int i2;
        Object obj5;
        ArrayList arrayList;
        Set setKeySet;
        Iterator it2;
        ?? r95;
        ?? r6;
        File file;
        ?? r18;
        boolean z17;
        boolean z18;
        LeaseProof leaseProof2;
        WorkerObservation workerObservation5;
        EngineResume engineResumeComputeEngineResume;
        boolean z19;
        List list;
        Iterator it3;
        boolean zContains;
        File file2;
        boolean zEvaluateIncompleteLauncherPrepare;
        Map map;
        String str7;
        Object obj6;
        PrepProgress prepProgress;
        PrepProgress prepProgress2;
        ?? r4;
        LedgerStage ledgerStage;
        ?? r96;
        ?? r5;
        LedgerStage ledgerStage2;
        Object obj7;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        WorkerObservation workerObservation6;
        LedgerStage ledgerStage3;
        LedgerStage ledgerStage4;
        ?? r24;
        Object obj8;
        Object objCreateFailure3;
        boolean z24;
        Object obj9;
        boolean z25;
        ?? r25;
        Object obj10;
        LedgerStage ledgerStage5;
        WorkerObservation workerObservation7;
        WorkerObservation workerObservation8;
        Pattern patternCompile;
        ArrayList arrayList2;
        WorkerObservation workerObservation9;
        LedgerStage ledgerStage6;
        JSONObject jSONObject;
        Iterator it4;
        int i3;
        String string;
        byte[] bytes;
        String str8;
        DiskEntryMeta diskEntryMeta;
        int iOrdinal;
        Iterator it5;
        String str9;
        List list2;
        ArrayList arrayList3;
        Iterator it6;
        String strSubstringAfterLast$default2;
        String strTrimEnd;
        Set setKeySet2;
        Iterator it7;
        Iterator it8;
        LeaseProof.UnlockedExited unlockedExited;
        boolean zContainsKey;
        String str10;
        List listSplit$default;
        int i4;
        WorkerObservation workerObservation10 = ledgerQuery.bridgeObservation;
        String str11 = ledgerQuery.currentSlot;
        File file3 = rawJobDiskFacts.jobDir;
        String str12 = rawJobDiskFacts.engineStepRaw;
        Map map2 = rawJobDiskFacts.entries;
        if (file3 == null || !rawJobDiskFacts.isDirectory) {
            WorkerObservation workerObservation11 = WorkerObservation.UNKNOWN;
            if (workerObservation10 != workerObservation11) {
                workerObservation11 = WorkerObservation.NOT_STARTED;
            }
            LedgerStage ledgerStage7 = LedgerStage.ABSENT;
            LedgerVerdict ledgerVerdict = new LedgerVerdict(file3, workerObservation11, -20);
            ledgerVerdict.contextToken = new ErrorState(rawJobDiskFacts, ledgerQuery);
            return ledgerVerdict;
        }
        RomProfile romProfile = ledgerQuery.profile;
        String str13 = ledgerQuery.knownBootStamp;
        LeaseProof leaseProof3 = rawJobDiskFacts.lease;
        boolean z26 = rawJobDiskFacts.isOemContract;
        String str14 = "engine.session";
        boolean z27 = map2.containsKey("engine.session") || map2.containsKey("engine.step");
        boolean zEvaluateVivoSm31CleanRollback2 = evaluateVivoSm31CleanRollback(rawJobDiskFacts);
        boolean zEvaluateVivoUeOverheatAbort = evaluateVivoUeOverheatAbort(rawJobDiskFacts);
        boolean zEvaluateEngineCancelled = evaluateEngineCancelled(rawJobDiskFacts);
        boolean zIsOemEngineOwned = isOemEngineOwned(rawJobDiskFacts, zEvaluateVivoUeOverheatAbort);
        Boolean boolValueOf2 = ledgerQuery.explicitRebooted;
        List<String> list3 = null;
        list3 = null;
        if (boolValueOf2 == null) {
            int i5 = rawJobDiskFacts.writtenBootCount;
            i = 0;
            boolValueOf2 = (i5 < 0 || (i4 = ledgerQuery.bootCount) < 0) ? null : Boolean.valueOf(i4 > i5);
        } else {
            i = 0;
        }
        String strCurrentBootStamp = ledgerQuery.localProcBootStamp;
        if (strCurrentBootStamp == null) {
            strCurrentBootStamp = currentBootStamp();
        }
        boolean z28 = leaseProof3 instanceof LeaseProof.LockedLive;
        LeaseProof.LockedLive lockedLive = z28 ? (LeaseProof.LockedLive) leaseProof3 : null;
        String str15 = lockedLive != null ? lockedLive.bootStamp : null;
        if (str15 == null) {
            str15 = "";
        }
        if (StringsKt.isBlank(strCurrentBootStamp)) {
            strCurrentBootStamp = StringsKt.isBlank(str13) ? !StringsKt.isBlank(str15) ? str15 : "" : str13;
        }
        boolean zContainsKey2 = map2.containsKey("engine.session");
        List list4 = EmptyList.INSTANCE;
        try {
            try {
                if (zContainsKey2) {
                    String str16 = rawJobDiskFacts.engineSessionRaw;
                    obj = "engine.step";
                    if (str16 != null) {
                        c = '\n';
                        char[] cArr = new char[1];
                        cArr[i] = '\n';
                        String strTrimEnd2 = StringsKt.trimEnd(str16, cArr);
                        if (strTrimEnd2 != null) {
                            char[] cArr2 = new char[1];
                            cArr2[i] = '\n';
                            listSplit$default = StringsKt.split$default(strTrimEnd2, cArr2);
                        }
                        if (listSplit$default == null) {
                            listSplit$default = list4;
                        }
                        if (listSplit$default.size() != 5 && Intrinsics.areEqual(listSplit$default.get(i), "CMT_ENGINE_2")) {
                            str = (String) listSplit$default.get(3);
                        }
                        if (!StringsKt.isBlank(strCurrentBootStamp) || StringsKt.isBlank(str2)) {
                            boolValueOf = null;
                        } else {
                            Set set2 = KeepDataFinish.temporarySuHashes;
                            if (KeepDataFinish.validBootStamp(strCurrentBootStamp) && KeepDataFinish.validBootStamp(str2)) {
                                boolValueOf = Boolean.valueOf(!strCurrentBootStamp.equals(str2));
                            } else {
                                boolValueOf = null;
                            }
                        }
                        bool = Boolean.TRUE;
                        if (!Intrinsics.areEqual(boolValueOf, bool) || Intrinsics.areEqual(boolValueOf2, bool)) {
                            str3 = str2;
                            bool2 = bool;
                        } else {
                            str3 = str2;
                            bool2 = Boolean.FALSE;
                            if (!Intrinsics.areEqual(boolValueOf, bool2) && !Intrinsics.areEqual(boolValueOf2, bool2)) {
                                bool2 = null;
                            }
                        }
                        if (boolValueOf2 == null) {
                            bool3 = bool2;
                        } else {
                            bool3 = boolValueOf2;
                        }
                        ?? r112 = 1;
                        zEvaluateVivoUePreKSuccessReboot = evaluateVivoUePreKSuccessReboot(rawJobDiskFacts, strCurrentBootStamp, str11, bool3, !StringsKt.isBlank(str11));
                        if (romProfile == null && Intrinsics.areEqual(boolValueOf2, bool) && ((romProfile.getVivoRfUpgrade() || romProfile.getVivoCnCamera() || romProfile.getVivoZaloAudio() || romProfile.getVivoDeviceNotice()) && !map2.containsKey("vivo.trust.failed"))) {
                            z = true;
                        } else {
                            z = false;
                        }
                        bool4 = ledgerQuery.completedOverride;
                        if (bool4 != null) {
                            zIsRegular = bool4.booleanValue();
                        } else if (romProfile == null && romProfile.isVivo()) {
                            zIsRegular = InstallCompletion.accepted(romProfile, file3);
                        } else {
                            zIsRegular = rawJobDiskFacts.isRegular("done");
                        }
                        z2 = zIsRegular;
                        zIsRegular2 = rawJobDiskFacts.isRegular("keep.refused");
                        zDetectCrossedWriteBoundary = detectCrossedWriteBoundary(rawJobDiskFacts, romProfile);
                        str4 = rawJobDiskFacts.statusJsonRaw;
                        if (str4 != null) {
                            try {
                                obj2 = "vivo.trust.failed";
                                try {
                                    objCreateFailure = Integer.valueOf(new JSONObject(str4).optInt("pid", 0));
                                } catch (Throwable th) {
                                    th = th;
                                    objCreateFailure = ResultKt.createFailure(th);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                obj2 = "vivo.trust.failed";
                            }
                            z3 = objCreateFailure instanceof Result.Failure;
                            obj3 = objCreateFailure;
                            if (z3) {
                                obj3 = 0;
                            }
                            iIntValue = ((Number) obj3).intValue();
                        } else {
                            obj2 = "vivo.trust.failed";
                            iIntValue = 0;
                        }
                        if (leaseProof3 instanceof LeaseProof.UnlockedExited) {
                            unlockedExited = (LeaseProof.UnlockedExited) leaseProof3;
                            zContainsKey = map2.containsKey("engine.cancel.intent");
                            if (romProfile != null) {
                                str10 = romProfile.hash;
                            } else {
                                str10 = null;
                            }
                            if (isVerifiedExitedExecutionLease$app(unlockedExited, zContainsKey, str10, strCurrentBootStamp)) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                        } else {
                            z4 = false;
                        }
                        boolean zEvaluateVivoUePreKSuccessReboot2 = evaluateVivoUePreKSuccessReboot(rawJobDiskFacts, strCurrentBootStamp, str11, boolValueOf2, true);
                        if (z2) {
                            cleanRecovery = CleanRecovery.NONE;
                        } else if (zEvaluateEngineCancelled) {
                            cleanRecovery = CleanRecovery.ENGINE_CANCELLED;
                        } else if (!z28 || workerObservation10 == WorkerObservation.RUNNING_THIS_JOB) {
                            cleanRecovery = CleanRecovery.NONE;
                        } else if (romProfile != null && romProfile.isVivo() && romProfile.getOemEngine() && zEvaluateVivoUePreKSuccessReboot2) {
                            cleanRecovery = CleanRecovery.VIVO_UE_PRE_KSUCCESS_REBOOT;
                        } else if ((romProfile == null || (romProfile.isVivo() && romProfile.getOemEngine())) && zEvaluateVivoUeOverheatAbort) {
                            cleanRecovery = CleanRecovery.VIVO_UE_OVERHEAT_ABORT;
                        } else if ((romProfile == null || romProfile.getVivoSm31Stage2()) && zEvaluateVivoSm31CleanRollback2) {
                            cleanRecovery = CleanRecovery.SM31_CLEAN_ROLLBACK;
                        } else {
                            cleanRecovery = z ? CleanRecovery.VIVO_IN_PLACE_REBOOT : CleanRecovery.NONE;
                        }
                        set = TIER1_PREWRITE_MARKERS;
                        if ((set instanceof Collection) || !set.isEmpty()) {
                            it = set.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    leaseProof = leaseProof3;
                                    if (!rawJobDiskFacts.has((String) it.next())) {
                                        leaseProof3 = leaseProof;
                                    }
                                } else {
                                    leaseProof = leaseProof3;
                                    setKeySet2 = map2.keySet();
                                    if ((setKeySet2 instanceof Collection) || !setKeySet2.isEmpty()) {
                                        it7 = setKeySet2.iterator();
                                        while (true) {
                                            if (it7.hasNext()) {
                                                it8 = it7;
                                                if (StringsKt__StringsJVMKt.startsWith((String) it7.next(), "operation.", false)) {
                                                    it7 = it8;
                                                }
                                            }
                                        }
                                    }
                                    z5 = false;
                                }
                                z5 = true;
                            }
                        } else {
                            leaseProof = leaseProof3;
                            setKeySet2 = map2.keySet();
                            if (setKeySet2 instanceof Collection) {
                                it7 = setKeySet2.iterator();
                                while (true) {
                                    if (it7.hasNext()) {
                                        it8 = it7;
                                        if (StringsKt__StringsJVMKt.startsWith((String) it7.next(), "operation.", false)) {
                                            it7 = it8;
                                        } else {
                                            z5 = true;
                                        }
                                    }
                                }
                            } else {
                                it7 = setKeySet2.iterator();
                                while (true) {
                                    if (it7.hasNext()) {
                                        it8 = it7;
                                        if (StringsKt__StringsJVMKt.startsWith((String) it7.next(), "operation.", false)) {
                                            z5 = true;
                                        } else {
                                            it7 = it8;
                                        }
                                    }
                                }
                            }
                            z5 = false;
                        }
                        bool5 = boolValueOf2;
                        boolean z29 = z4;
                        str5 = strCurrentBootStamp;
                        if (!map2.containsKey("ota.prepare.requested") || map2.containsKey("ota.prepare.ok") || map2.containsKey("users.before.json") || map2.containsKey("users.prepared.json") || map2.containsKey("prepare.apk") || map2.containsKey("prepare.apk.sha")) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (!z5 || z6) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        str6 = rawJobDiskFacts.sourceSlot;
                        if (str6 != null) {
                            lowerCase = str6.toLowerCase(Locale.ROOT);
                            lowerCase.getClass();
                        } else {
                            lowerCase = null;
                        }
                        String lowerCase2 = str11.toLowerCase(Locale.ROOT);
                        lowerCase2.getClass();
                        if (CollectionsKt.contains(ArraysKt.toSet(new String[]{"a", "b"}), lowerCase) || !ArraysKt.toSet(new String[]{"a", "b"}).contains(lowerCase2) || lowerCase2.equals(lowerCase)) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        boolean z30 = z8;
                        if (CollectionsKt.contains(ArraysKt.toSet(new String[]{"a", "b"}), lowerCase) || !ArraysKt.toSet(new String[]{"a", "b"}).contains(lowerCase2) || lowerCase2.equals(lowerCase)) {
                            z9 = false;
                        } else {
                            z9 = true;
                        }
                        if (evaluateOemPreUpdateAbort(rawJobDiskFacts) || z9) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        if (!z2 || zIsRegular2 || zDetectCrossedWriteBoundary || !z5 || z28 || workerObservation10 == WorkerObservation.RUNNING_THIS_JOB || !z30 || !(z29 || Intrinsics.areEqual(bool2, Boolean.TRUE) || workerObservation10 == WorkerObservation.IDLE)) {
                            z11 = false;
                        } else {
                            z11 = true;
                        }
                        cleanRecovery2 = CleanRecovery.NONE;
                        if (cleanRecovery != cleanRecovery2) {
                            cleanRecovery3 = cleanRecovery;
                        } else if (z11 || !(map2.containsKey("worker.requested") || map2.containsKey("operation.prepare") || map2.containsKey("preflight.ok"))) {
                            cleanRecovery3 = cleanRecovery2;
                        } else {
                            cleanRecovery = CleanRecovery.PRE_WRITE_INTERRUPTED;
                            cleanRecovery3 = cleanRecovery;
                        }
                        if (zDetectCrossedWriteBoundary || cleanRecovery3.isActive()) {
                            z12 = false;
                        } else {
                            z12 = true;
                        }
                        if (!z2 || zIsRegular2 || z12 || !z7 || z28 || workerObservation10 == WorkerObservation.RUNNING_THIS_JOB || !z30 || !(z29 || Intrinsics.areEqual(bool2, Boolean.TRUE) || workerObservation10 == WorkerObservation.IDLE || cleanRecovery3.isRetryableAbortOrReboot())) {
                            z13 = false;
                        } else {
                            z13 = true;
                        }
                        if (!z28) {
                            workerObservation = WorkerObservation.RUNNING_THIS_JOB;
                            if (workerObservation10 == workerObservation && workerObservation10 != (workerObservation = WorkerObservation.RUNNING_OTHER_JOB)) {
                                if (cleanRecovery3.isRetryableAbortOrReboot()) {
                                    workerObservation = WorkerObservation.IDLE;
                                    if (workerObservation10 != workerObservation) {
                                        workerObservation = WorkerObservation.NOT_STARTED;
                                    }
                                } else if (!z13 || z29) {
                                    workerObservation = WorkerObservation.IDLE;
                                } else if (ledgerQuery.bridgeRetained && workerObservation10 == WorkerObservation.UNKNOWN) {
                                    JSONObject jSONObject2 = ledgerQuery.dormantSecondaryTrial;
                                    try {
                                        zEvaluateVivoSm31CleanRollback = evaluateVivoSm31CleanRollback(rawJobDiskFacts);
                                        try {
                                            if (!zEvaluateVivoSm31CleanRollback || evaluateVivoUeOverheatAbort(rawJobDiskFacts)) {
                                                r57 = workerObservation10;
                                                r110 = bool2;
                                                str14 = null;
                                                workerObservation3 = WorkerObservation.NOT_STARTED;
                                            } else {
                                                workerObservation2 = workerObservation10;
                                                boolean z31 = rawJobDiskFacts.isOemContract;
                                                if (str12 != null) {
                                                    z15 = z31;
                                                    bool6 = bool2;
                                                    try {
                                                        String strTrimEnd3 = StringsKt.trimEnd(str12, c);
                                                        bool7 = bool6;
                                                        if (strTrimEnd3 != null) {
                                                            try {
                                                                strSubstringAfterLast$default = StringsKt.substringAfterLast$default(strTrimEnd3, c);
                                                                bool8 = bool6;
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                str14 = null;
                                                                r112 = bool6;
                                                                r56 = workerObservation2;
                                                                objCreateFailure2 = ResultKt.createFailure(th);
                                                                r111 = r112;
                                                                r58 = r56;
                                                            }
                                                        }
                                                        if (strSubstringAfterLast$default == null) {
                                                            strSubstringAfterLast$default = "";
                                                        }
                                                        if (!VIVO_STARTED_STEPS.contains(strSubstringAfterLast$default) || (z15 && !rawJobDiskFacts.isVivoContract)) {
                                                            z16 = true;
                                                        } else {
                                                            z16 = false;
                                                        }
                                                        List listListOf3 = UnsignedKt.listOf((Object[]) new String[]{"run.admission.requested", "worker.requested", "preflight.ok", "quarantine.requested", "quarantine.ok", "begin.requested", "allocate.requested", "cow.allocate.requested", "allocated.ok", "prepared.ok", "write.started", "verified.ok", "art.prepare.requested", "finalize.requested", "finalized.ok", "activate.requested", "activated.ok", "done", "executor.request", "executor.state", "snapshot.cleanup.requested", "snapshot.cleanup.plan", "resize.ok", "rescue.installed", "identity.admitted", "keep-canary.requested", "keep-canary.json", "keep-canary.bin", "x9u.started", "x9u.super_sync.started", "sim-done.pending", "capacity.started", "x10-guard.started", "vivo.stock.cert"});
                                                        if (z15) {
                                                            listListOf = UnsignedKt.listOf((Object[]) new String[]{"engine.session", "engine.trust.failed"});
                                                        } else {
                                                            listListOf = list4;
                                                        }
                                                        ArrayList arrayListPlus2 = CollectionsKt.plus((Collection) listListOf3, (Iterable) listListOf);
                                                        if (z16) {
                                                            listListOf2 = UnsignedKt.listOf(obj);
                                                        } else {
                                                            listListOf2 = list4;
                                                        }
                                                        arrayListPlus = CollectionsKt.plus((Collection) arrayListPlus2, (Iterable) listListOf2);
                                                        if (arrayListPlus.isEmpty()) {
                                                            size = arrayListPlus.size();
                                                            i2 = 0;
                                                            while (i2 < size) {
                                                                obj5 = arrayListPlus.get(i2);
                                                                i2++;
                                                                arrayList = arrayListPlus;
                                                                if (!rawJobDiskFacts.has((String) obj5)) {
                                                                    throw new IllegalStateException("Check failed.");
                                                                }
                                                                arrayListPlus = arrayList;
                                                            }
                                                        }
                                                        setKeySet = map2.keySet();
                                                        if ((setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
                                                            it2 = setKeySet.iterator();
                                                            while (it2.hasNext()) {
                                                                if (StringsKt__StringsJVMKt.startsWith((String) it2.next(), "operation.", false)) {
                                                                    throw new IllegalStateException("Check failed.");
                                                                }
                                                            }
                                                        }
                                                        str14 = null;
                                                        if (map2.containsKey("identity.wire") || map2.containsKey("identity.sig")) {
                                                            SimUpgrade.requireObserverRefreshReady$default(JobStore.Companion, file3, jSONObject2, 12);
                                                        }
                                                        objCreateFailure2 = WorkerObservation.NOT_STARTED;
                                                        r111 = bool8;
                                                        r58 = workerObservation2;
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                    }
                                                    workerObservation4 = WorkerObservation.UNKNOWN;
                                                    z14 = objCreateFailure2 instanceof Result.Failure;
                                                    obj4 = objCreateFailure2;
                                                    if (z14) {
                                                        obj4 = workerObservation4;
                                                    }
                                                    workerObservation3 = (WorkerObservation) obj4;
                                                    r110 = r111;
                                                    r57 = r58;
                                                } else {
                                                    z15 = z31;
                                                    bool7 = bool2;
                                                }
                                                strSubstringAfterLast$default = null;
                                                bool8 = bool7;
                                                if (strSubstringAfterLast$default == null) {
                                                    strSubstringAfterLast$default = "";
                                                }
                                                if (VIVO_STARTED_STEPS.contains(strSubstringAfterLast$default)) {
                                                    z16 = true;
                                                } else {
                                                    z16 = true;
                                                }
                                                List listListOf4 = UnsignedKt.listOf((Object[]) new String[]{"run.admission.requested", "worker.requested", "preflight.ok", "quarantine.requested", "quarantine.ok", "begin.requested", "allocate.requested", "cow.allocate.requested", "allocated.ok", "prepared.ok", "write.started", "verified.ok", "art.prepare.requested", "finalize.requested", "finalized.ok", "activate.requested", "activated.ok", "done", "executor.request", "executor.state", "snapshot.cleanup.requested", "snapshot.cleanup.plan", "resize.ok", "rescue.installed", "identity.admitted", "keep-canary.requested", "keep-canary.json", "keep-canary.bin", "x9u.started", "x9u.super_sync.started", "sim-done.pending", "capacity.started", "x10-guard.started", "vivo.stock.cert"});
                                                if (z15) {
                                                    listListOf = UnsignedKt.listOf((Object[]) new String[]{"engine.session", "engine.trust.failed"});
                                                } else {
                                                    listListOf = list4;
                                                }
                                                ArrayList arrayListPlus3 = CollectionsKt.plus((Collection) listListOf4, (Iterable) listListOf);
                                                if (z16) {
                                                    listListOf2 = UnsignedKt.listOf(obj);
                                                } else {
                                                    listListOf2 = list4;
                                                }
                                                arrayListPlus = CollectionsKt.plus((Collection) arrayListPlus3, (Iterable) listListOf2);
                                                if (arrayListPlus.isEmpty()) {
                                                    size = arrayListPlus.size();
                                                    i2 = 0;
                                                    while (i2 < size) {
                                                        obj5 = arrayListPlus.get(i2);
                                                        i2++;
                                                        arrayList = arrayListPlus;
                                                        if (!rawJobDiskFacts.has((String) obj5)) {
                                                            throw new IllegalStateException("Check failed.");
                                                        }
                                                        arrayListPlus = arrayList;
                                                    }
                                                }
                                                setKeySet = map2.keySet();
                                                if (setKeySet instanceof Collection) {
                                                    it2 = setKeySet.iterator();
                                                    while (it2.hasNext()) {
                                                        if (StringsKt__StringsJVMKt.startsWith((String) it2.next(), "operation.", false)) {
                                                            throw new IllegalStateException("Check failed.");
                                                        }
                                                    }
                                                } else {
                                                    it2 = setKeySet.iterator();
                                                    while (it2.hasNext()) {
                                                        if (StringsKt__StringsJVMKt.startsWith((String) it2.next(), "operation.", false)) {
                                                            throw new IllegalStateException("Check failed.");
                                                        }
                                                    }
                                                }
                                                str14 = null;
                                                if (map2.containsKey("identity.wire")) {
                                                    SimUpgrade.requireObserverRefreshReady$default(JobStore.Companion, file3, jSONObject2, 12);
                                                } else {
                                                    SimUpgrade.requireObserverRefreshReady$default(JobStore.Companion, file3, jSONObject2, 12);
                                                }
                                                objCreateFailure2 = WorkerObservation.NOT_STARTED;
                                                r111 = bool8;
                                                r58 = workerObservation2;
                                                workerObservation4 = WorkerObservation.UNKNOWN;
                                                z14 = objCreateFailure2 instanceof Result.Failure;
                                                obj4 = objCreateFailure2;
                                                if (z14) {
                                                    obj4 = workerObservation4;
                                                }
                                                workerObservation3 = (WorkerObservation) obj4;
                                                r110 = r111;
                                                r57 = r58;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            r56 = zEvaluateVivoSm31CleanRollback;
                                            objCreateFailure2 = ResultKt.createFailure(th);
                                            r111 = r112;
                                            r58 = r56;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        workerObservation2 = workerObservation10;
                                        bool6 = bool2;
                                    }
                                    workerObservation10 = workerObservation3;
                                    r19 = r110;
                                    r55 = r57;
                                } else {
                                    r55 = workerObservation10;
                                    r19 = bool2;
                                    str14 = null;
                                }
                            }
                            String str17 = ledgerQuery.currentSlot;
                            if (bool5 == null) {
                                ?? r7 = r19;
                                r95 = r7;
                                r6 = r7;
                            } else {
                                r95 = r19;
                                r6 = bool5;
                            }
                            file = file3;
                            r18 = str14;
                            z17 = zEvaluateEngineCancelled;
                            Object obj11 = obj2;
                            z18 = z;
                            leaseProof2 = leaseProof;
                            ?? r91 = r55;
                            workerObservation5 = workerObservation10;
                            engineResumeComputeEngineResume = computeEngineResume(rawJobDiskFacts, romProfile, workerObservation5, str5, str17, r6, z17, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot2, z18, z10, z12, z29);
                            if (romProfile == null && evaluateCanCancelEngine(rawJobDiskFacts, romProfile, engineResumeComputeEngineResume, str11)) {
                                z19 = true;
                            } else {
                                z19 = r18 == true ? 1 : 0;
                            }
                            list = OEM_UPDATE_STARTED_MARKERS;
                            if (list == null && list.isEmpty()) {
                                if (str12 != null) {
                                    char[] cArr3 = new char[1];
                                    cArr3[r18 == true ? 1 : 0] = '\n';
                                    strTrimEnd = StringsKt.trimEnd(str12, cArr3);
                                    if (strTrimEnd != null) {
                                        strSubstringAfterLast$default2 = StringsKt.substringAfterLast$default(strTrimEnd, '\n');
                                    } else {
                                        strSubstringAfterLast$default2 = null;
                                    }
                                } else {
                                    strSubstringAfterLast$default2 = null;
                                }
                                if (strSubstringAfterLast$default2 == null) {
                                    strSubstringAfterLast$default2 = "";
                                }
                                zContains = OEM_UPDATE_STARTED_STEPS.contains(strSubstringAfterLast$default2);
                            } else {
                                it3 = list.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        if (str12 != null) {
                                            char[] cArr4 = new char[1];
                                            cArr4[r18 == true ? 1 : 0] = '\n';
                                            strTrimEnd = StringsKt.trimEnd(str12, cArr4);
                                            if (strTrimEnd != null) {
                                                strSubstringAfterLast$default2 = StringsKt.substringAfterLast$default(strTrimEnd, '\n');
                                            } else {
                                                strSubstringAfterLast$default2 = null;
                                            }
                                        } else {
                                            strSubstringAfterLast$default2 = null;
                                        }
                                        if (strSubstringAfterLast$default2 == null) {
                                            strSubstringAfterLast$default2 = "";
                                        }
                                        zContains = OEM_UPDATE_STARTED_STEPS.contains(strSubstringAfterLast$default2);
                                    } else if (rawJobDiskFacts.has((String) it3.next())) {
                                        zContains = true;
                                    }
                                }
                            }
                            file2 = file;
                            zEvaluateIncompleteLauncherPrepare = evaluateIncompleteLauncherPrepare(file2, rawJobDiskFacts, ledgerQuery.allowLauncherRecovery);
                            if (zEvaluateIncompleteLauncherPrepare) {
                                prepProgress = PrepProgress.KEEP_LAUNCHER_INTENT_INTERRUPTED;
                                str7 = str5;
                                map = map2;
                                obj6 = "users.prepared.json";
                            } else {
                                map = map2;
                                if (map.containsKey("users.before.json")) {
                                    str7 = str5;
                                    obj6 = "users.prepared.json";
                                } else {
                                    obj6 = "users.prepared.json";
                                    if (map.containsKey(obj6) && !map.containsKey("ota.prepare.requested") && !map.containsKey("ota.prepare.ok") && !map.containsKey("ota.before.json") && !map.containsKey("ota.after.json") && !map.containsKey("prepare.apk") && !map.containsKey("prepare.apk.sha") && !map.containsKey("preservation-private") && !map.containsKey("preservation.backup.json") && !map.containsKey("preservation.prepared.json")) {
                                        Set setKeySet3 = map.keySet();
                                        if (!(setKeySet3 instanceof Collection) || !setKeySet3.isEmpty()) {
                                            str7 = str5;
                                            str7 = str5;
                                            Iterator it9 = setKeySet3.iterator();
                                            while (true) {
                                                if (it9.hasNext()) {
                                                    Iterator it10 = it9;
                                                    if (!USER_ALL_RE.matches((String) it9.next())) {
                                                        it9 = it10;
                                                    }
                                                }
                                            }
                                        }
                                        str7 = str5;
                                        prepProgress = (map.containsKey("session.plan") || map.containsKey("session.sha") || map.containsKey("resolved-session.json") || map.containsKey("sim-session.json") || map.containsKey("x9u-plan.json")) ? PrepProgress.PLAN_SEALED : PrepProgress.CLEAN_DRAFT;
                                    }
                                }
                                str7 = str5;
                                str7 = str5;
                                str7 = str5;
                                str7 = str5;
                                str7 = str5;
                                str7 = str5;
                                str7 = str5;
                                str7 = str5;
                                str7 = str5;
                                str7 = str5;
                                prepProgress = PrepProgress.KEEP_STAGED;
                            }
                            prepProgress2 = prepProgress;
                            if (z2) {
                                ledgerStage = LedgerStage.COMMITTED;
                            } else {
                                if (z17) {
                                    if (zIsRegular2) {
                                        ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                                    } else {
                                        if (!engineResumeComputeEngineResume.getSupportOnly() || ((z26 && map.containsKey("engine.trust.failed")) || map.containsKey(obj11))) {
                                            r4 = r95;
                                            ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                                        } else {
                                            if (z12 || !z9) {
                                                r5 = r95;
                                            } else {
                                                ?? r8 = r95;
                                                if (Intrinsics.areEqual(r8, Boolean.TRUE) || z5) {
                                                    r5 = r8;
                                                    ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                                                    r4 = r8;
                                                }
                                            }
                                            if (cleanRecovery3.isRetryableAbortOrReboot()) {
                                                ledgerStage = LedgerStage.PRE_WRITE_RETRYABLE;
                                                r4 = r5;
                                            } else if (!z12 && z13) {
                                                ledgerStage = LedgerStage.PRE_WRITE_RETRYABLE;
                                                r4 = r5;
                                            } else if (!z12 && z5) {
                                                ledgerStage = LedgerStage.PRE_WRITE_IN_FLIGHT;
                                                r4 = r5;
                                            } else if (z12) {
                                                ledgerStage = LedgerStage.WRITE_ACTIVE_OR_RESUMABLE;
                                                r4 = r5;
                                            } else {
                                                ledgerStage = LedgerStage.UNSTARTED;
                                                r4 = r5;
                                            }
                                        }
                                        r96 = r4;
                                    }
                                    ledgerStage2 = ledgerStage;
                                    if (z2 && !cleanRecovery3.isActive() && ((!z10 || z28 || r91 == WorkerObservation.RUNNING_THIS_JOB) && ledgerStage2 != LedgerStage.PRE_WRITE_RETRYABLE)) {
                                        obj7 = "worker.requested";
                                        if (map.containsKey(obj7) || map.containsKey("quarantine.requested") || map.containsKey(obj6)) {
                                            z20 = true;
                                        }
                                        if (!z2 || z17 || zEvaluateVivoSm31CleanRollback2 || z18 || zIsRegular2) {
                                            z21 = true;
                                        } else {
                                            if (!z5 && !zDetectCrossedWriteBoundary) {
                                                SimUpgrade simUpgrade = JobStore.Companion;
                                                if (simUpgrade.canRefreshSource(file2) || simUpgrade.unstartedReplaceableOrderDraft(file2)) {
                                                    z21 = true;
                                                }
                                            }
                                            z21 = r18 == true ? 1 : 0;
                                        }
                                        if (z2 && !cleanRecovery3.isActive()) {
                                            z22 = zContains;
                                            if (!ArraysKt.toSet(new LedgerStage[]{LedgerStage.UNSTARTED, LedgerStage.PRE_WRITE_RETRYABLE, LedgerStage.ENGINE_CANCELLED}).contains(ledgerStage2) && !z28 && ((!z29 || (zIsOemEngineOwned && StringsKt.isBlank(str7))) && (workerObservation5 == WorkerObservation.UNKNOWN || (zIsOemEngineOwned && StringsKt.isBlank(str7))))) {
                                                z23 = true;
                                            }
                                            if (romProfile != null && (list2 = romProfile.images) != null) {
                                                arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2));
                                                it6 = list2.iterator();
                                                while (it6.hasNext()) {
                                                    arrayList3.add(((RomImage) it6.next()).name);
                                                }
                                                list3 = arrayList3;
                                            }
                                            if (list3 == null) {
                                                list3 = list4;
                                            }
                                            if (list3.size() <= 128) {
                                                if (list3.isEmpty()) {
                                                    for (String str18 : list3) {
                                                        patternCompile = Pattern.compile("[A-Za-z0-9_]{1,64}");
                                                        patternCompile.getClass();
                                                        str18.getClass();
                                                        if (patternCompile.matcher(str18).matches()) {
                                                        }
                                                    }
                                                }
                                                if (rawJobDiskFacts.isDirectory) {
                                                    throw new IllegalArgumentException("Failed requirement.");
                                                }
                                                List list5 = BASE_DIAGNOSTIC_MARKER_NAMES;
                                                arrayList2 = new ArrayList();
                                                workerObservation5 = workerObservation5;
                                                ledgerStage2 = ledgerStage2;
                                                for (String str19 : list3) {
                                                    workerObservation9 = workerObservation5;
                                                    try {
                                                        StringBuilder sb = new StringBuilder();
                                                        sb.append(str19);
                                                        ledgerStage6 = ledgerStage2;
                                                        try {
                                                            sb.append(".requested");
                                                            CollectionsKt__MutableCollectionsKt.addAll(UnsignedKt.listOf((Object[]) new String[]{sb.toString(), str19 + ".ok"}), arrayList2);
                                                            workerObservation5 = workerObservation9;
                                                            ledgerStage2 = ledgerStage6;
                                                        } catch (Throwable th7) {
                                                            th = th7;
                                                            workerObservation8 = workerObservation9;
                                                            ledgerStage4 = ledgerStage6;
                                                        }
                                                    } catch (Throwable th8) {
                                                        th = th8;
                                                        ledgerStage3 = ledgerStage2;
                                                        workerObservation6 = workerObservation9;
                                                    }
                                                }
                                                workerObservation9 = workerObservation5;
                                                ledgerStage6 = ledgerStage2;
                                                ArrayList arrayListPlus4 = CollectionsKt.plus((Collection) list5, (Iterable) arrayList2);
                                                if (rawJobDiskFacts.isOemContract) {
                                                    list4 = OEM_DIAGNOSTIC_MARKER_NAMES;
                                                }
                                                List listDistinct = CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayListPlus4, (Iterable) list4));
                                                jSONObject = new JSONObject();
                                                it4 = listDistinct.iterator();
                                                i3 = r18 == true ? 1 : 0;
                                                while (it4.hasNext()) {
                                                    str8 = (String) it4.next();
                                                    diskEntryMeta = (DiskEntryMeta) rawJobDiskFacts.entries.get(str8);
                                                    if (diskEntryMeta == null) {
                                                        i3++;
                                                        it5 = it4;
                                                        zEvaluateEngineCancelled = z17;
                                                    } else {
                                                        iOrdinal = diskEntryMeta.kind.ordinal();
                                                        if (iOrdinal != 0) {
                                                            it5 = it4;
                                                            if (iOrdinal != 1) {
                                                                str9 = "other";
                                                            } else {
                                                                str9 = "symlink";
                                                            }
                                                        } else {
                                                            it5 = it4;
                                                            str9 = "file";
                                                        }
                                                        zEvaluateEngineCancelled = z17;
                                                        try {
                                                            jSONObject = jSONObject;
                                                            jSONObject.put(str8, str9 + ":" + diskEntryMeta.size + ":" + diskEntryMeta.mtimeMs);
                                                        } catch (Throwable th9) {
                                                            th = th9;
                                                            workerObservation7 = workerObservation9;
                                                            ledgerStage5 = ledgerStage6;
                                                        }
                                                    }
                                                    it4 = it5;
                                                    z17 = zEvaluateEngineCancelled;
                                                    file2 = file2;
                                                }
                                                zEvaluateEngineCancelled = z17;
                                                file = file2;
                                                string = new JSONObject().put("scope", "local_markers_only").put("present", jSONObject).put("absentCount", i3).toString();
                                                string.getClass();
                                                bytes = string.getBytes(Charsets.UTF_8);
                                                bytes.getClass();
                                                if (bytes.length <= 8192) {
                                                    throw new IllegalStateException("Check failed.");
                                                }
                                                objCreateFailure3 = string;
                                                obj8 = workerObservation9;
                                                r24 = ledgerStage6;
                                                z24 = objCreateFailure3 instanceof Result.Failure;
                                                obj9 = objCreateFailure3;
                                                if (z24) {
                                                    obj9 = "{\"scope\":\"local_markers_only\",\"present\":{},\"absentCount\":0}";
                                                }
                                                String str20 = (String) obj9;
                                                if (zIsOemEngineOwned || zEvaluateVivoUePreKSuccessReboot) {
                                                    z25 = r18 == true ? 1 : 0;
                                                } else {
                                                    z25 = true;
                                                }
                                                LedgerVerdict ledgerVerdict2 = new LedgerVerdict(file, r24, prepProgress2, z12, obj8, leaseProof2, cleanRecovery3, engineResumeComputeEngineResume, z26, z27, z25, zEvaluateEngineCancelled, z22, z19, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot, z18, map.containsKey("preflight.ok"), map.containsKey("probe.boot"), map.containsKey(obj7), map.containsKey("quarantine.requested"), map.containsKey("root.requested"), zIsRegular2, rawJobDiskFacts.sourceSlot, str3, str7, rawJobDiskFacts.writtenBootCount, bool5, r96, iIntValue, rawJobDiskFacts.statusJsonRaw, z20, z21, zEvaluateIncompleteLauncherPrepare, z23, str20);
                                                ledgerVerdict2.contextToken = new ErrorState(rawJobDiskFacts, ledgerQuery);
                                                return ledgerVerdict2;
                                            }
                                            throw new IllegalArgumentException("Failed requirement.");
                                        }
                                        z22 = zContains;
                                        z23 = r18 == true ? 1 : 0;
                                        if (romProfile != null) {
                                            arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2));
                                            it6 = list2.iterator();
                                            while (it6.hasNext()) {
                                                arrayList3.add(((RomImage) it6.next()).name);
                                            }
                                            list3 = arrayList3;
                                        }
                                        if (list3 == null) {
                                            list3 = list4;
                                        }
                                        if (list3.size() <= 128) {
                                            if (list3.isEmpty()) {
                                                while (r2.hasNext()) {
                                                    patternCompile = Pattern.compile("[A-Za-z0-9_]{1,64}");
                                                    patternCompile.getClass();
                                                    str18.getClass();
                                                    if (patternCompile.matcher(str18).matches()) {
                                                    }
                                                }
                                            }
                                            if (rawJobDiskFacts.isDirectory) {
                                                throw new IllegalArgumentException("Failed requirement.");
                                            }
                                            List list6 = BASE_DIAGNOSTIC_MARKER_NAMES;
                                            arrayList2 = new ArrayList();
                                            workerObservation5 = workerObservation5;
                                            ledgerStage2 = ledgerStage2;
                                            while (r11.hasNext()) {
                                                workerObservation9 = workerObservation5;
                                                StringBuilder sb2 = new StringBuilder();
                                                sb2.append(str19);
                                                ledgerStage6 = ledgerStage2;
                                                sb2.append(".requested");
                                                CollectionsKt__MutableCollectionsKt.addAll(UnsignedKt.listOf((Object[]) new String[]{sb2.toString(), str19 + ".ok"}), arrayList2);
                                                workerObservation5 = workerObservation9;
                                                ledgerStage2 = ledgerStage6;
                                            }
                                            workerObservation9 = workerObservation5;
                                            ledgerStage6 = ledgerStage2;
                                            ArrayList arrayListPlus5 = CollectionsKt.plus((Collection) list6, (Iterable) arrayList2);
                                            if (rawJobDiskFacts.isOemContract) {
                                                list4 = OEM_DIAGNOSTIC_MARKER_NAMES;
                                            }
                                            List listDistinct2 = CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayListPlus5, (Iterable) list4));
                                            jSONObject = new JSONObject();
                                            it4 = listDistinct2.iterator();
                                            i3 = r18 == true ? 1 : 0;
                                            while (it4.hasNext()) {
                                                str8 = (String) it4.next();
                                                diskEntryMeta = (DiskEntryMeta) rawJobDiskFacts.entries.get(str8);
                                                if (diskEntryMeta == null) {
                                                    i3++;
                                                    it5 = it4;
                                                    zEvaluateEngineCancelled = z17;
                                                } else {
                                                    iOrdinal = diskEntryMeta.kind.ordinal();
                                                    if (iOrdinal != 0) {
                                                        it5 = it4;
                                                        if (iOrdinal != 1) {
                                                            str9 = "other";
                                                        } else {
                                                            str9 = "symlink";
                                                        }
                                                    } else {
                                                        it5 = it4;
                                                        str9 = "file";
                                                    }
                                                    zEvaluateEngineCancelled = z17;
                                                    jSONObject = jSONObject;
                                                    jSONObject.put(str8, str9 + ":" + diskEntryMeta.size + ":" + diskEntryMeta.mtimeMs);
                                                }
                                                it4 = it5;
                                                z17 = zEvaluateEngineCancelled;
                                                file2 = file2;
                                            }
                                            zEvaluateEngineCancelled = z17;
                                            file = file2;
                                            string = new JSONObject().put("scope", "local_markers_only").put("present", jSONObject).put("absentCount", i3).toString();
                                            string.getClass();
                                            bytes = string.getBytes(Charsets.UTF_8);
                                            bytes.getClass();
                                            if (bytes.length <= 8192) {
                                                throw new IllegalStateException("Check failed.");
                                            }
                                            objCreateFailure3 = string;
                                            obj8 = workerObservation9;
                                            r24 = ledgerStage6;
                                            z24 = objCreateFailure3 instanceof Result.Failure;
                                            obj9 = objCreateFailure3;
                                            if (z24) {
                                                obj9 = "{\"scope\":\"local_markers_only\",\"present\":{},\"absentCount\":0}";
                                            }
                                            String str21 = (String) obj9;
                                            if (zIsOemEngineOwned) {
                                                z25 = r18 == true ? 1 : 0;
                                            } else {
                                                z25 = r18 == true ? 1 : 0;
                                            }
                                            LedgerVerdict ledgerVerdict3 = new LedgerVerdict(file, r24, prepProgress2, z12, obj8, leaseProof2, cleanRecovery3, engineResumeComputeEngineResume, z26, z27, z25, zEvaluateEngineCancelled, z22, z19, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot, z18, map.containsKey("preflight.ok"), map.containsKey("probe.boot"), map.containsKey(obj7), map.containsKey("quarantine.requested"), map.containsKey("root.requested"), zIsRegular2, rawJobDiskFacts.sourceSlot, str3, str7, rawJobDiskFacts.writtenBootCount, bool5, r96, iIntValue, rawJobDiskFacts.statusJsonRaw, z20, z21, zEvaluateIncompleteLauncherPrepare, z23, str21);
                                            ledgerVerdict3.contextToken = new ErrorState(rawJobDiskFacts, ledgerQuery);
                                            return ledgerVerdict3;
                                        }
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    obj7 = "worker.requested";
                                    z20 = r18 == true ? 1 : 0;
                                    if (z2) {
                                        z21 = true;
                                    } else {
                                        z21 = true;
                                    }
                                    if (z2) {
                                        z22 = zContains;
                                        z23 = r18 == true ? 1 : 0;
                                    } else {
                                        z22 = zContains;
                                        z23 = r18 == true ? 1 : 0;
                                    }
                                    if (romProfile != null) {
                                        arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2));
                                        it6 = list2.iterator();
                                        while (it6.hasNext()) {
                                            arrayList3.add(((RomImage) it6.next()).name);
                                        }
                                        list3 = arrayList3;
                                    }
                                    if (list3 == null) {
                                        list3 = list4;
                                    }
                                    if (list3.size() <= 128) {
                                        if (list3.isEmpty()) {
                                            while (r2.hasNext()) {
                                                patternCompile = Pattern.compile("[A-Za-z0-9_]{1,64}");
                                                patternCompile.getClass();
                                                str18.getClass();
                                                if (patternCompile.matcher(str18).matches()) {
                                                }
                                            }
                                        }
                                        if (rawJobDiskFacts.isDirectory) {
                                            throw new IllegalArgumentException("Failed requirement.");
                                        }
                                        List list7 = BASE_DIAGNOSTIC_MARKER_NAMES;
                                        arrayList2 = new ArrayList();
                                        workerObservation5 = workerObservation5;
                                        ledgerStage2 = ledgerStage2;
                                        while (r11.hasNext()) {
                                            workerObservation9 = workerObservation5;
                                            StringBuilder sb3 = new StringBuilder();
                                            sb3.append(str19);
                                            ledgerStage6 = ledgerStage2;
                                            sb3.append(".requested");
                                            CollectionsKt__MutableCollectionsKt.addAll(UnsignedKt.listOf((Object[]) new String[]{sb3.toString(), str19 + ".ok"}), arrayList2);
                                            workerObservation5 = workerObservation9;
                                            ledgerStage2 = ledgerStage6;
                                        }
                                        workerObservation9 = workerObservation5;
                                        ledgerStage6 = ledgerStage2;
                                        ArrayList arrayListPlus6 = CollectionsKt.plus((Collection) list7, (Iterable) arrayList2);
                                        if (rawJobDiskFacts.isOemContract) {
                                            list4 = OEM_DIAGNOSTIC_MARKER_NAMES;
                                        }
                                        List listDistinct3 = CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayListPlus6, (Iterable) list4));
                                        jSONObject = new JSONObject();
                                        it4 = listDistinct3.iterator();
                                        i3 = r18 == true ? 1 : 0;
                                        while (it4.hasNext()) {
                                            str8 = (String) it4.next();
                                            diskEntryMeta = (DiskEntryMeta) rawJobDiskFacts.entries.get(str8);
                                            if (diskEntryMeta == null) {
                                                i3++;
                                                it5 = it4;
                                                zEvaluateEngineCancelled = z17;
                                            } else {
                                                iOrdinal = diskEntryMeta.kind.ordinal();
                                                if (iOrdinal != 0) {
                                                    it5 = it4;
                                                    if (iOrdinal != 1) {
                                                        str9 = "other";
                                                    } else {
                                                        str9 = "symlink";
                                                    }
                                                } else {
                                                    it5 = it4;
                                                    str9 = "file";
                                                }
                                                zEvaluateEngineCancelled = z17;
                                                jSONObject = jSONObject;
                                                jSONObject.put(str8, str9 + ":" + diskEntryMeta.size + ":" + diskEntryMeta.mtimeMs);
                                            }
                                            it4 = it5;
                                            z17 = zEvaluateEngineCancelled;
                                            file2 = file2;
                                        }
                                        zEvaluateEngineCancelled = z17;
                                        file = file2;
                                        string = new JSONObject().put("scope", "local_markers_only").put("present", jSONObject).put("absentCount", i3).toString();
                                        string.getClass();
                                        bytes = string.getBytes(Charsets.UTF_8);
                                        bytes.getClass();
                                        if (bytes.length <= 8192) {
                                            throw new IllegalStateException("Check failed.");
                                        }
                                        objCreateFailure3 = string;
                                        obj8 = workerObservation9;
                                        r24 = ledgerStage6;
                                        z24 = objCreateFailure3 instanceof Result.Failure;
                                        obj9 = objCreateFailure3;
                                        if (z24) {
                                            obj9 = "{\"scope\":\"local_markers_only\",\"present\":{},\"absentCount\":0}";
                                        }
                                        String str22 = (String) obj9;
                                        if (zIsOemEngineOwned) {
                                            z25 = r18 == true ? 1 : 0;
                                        } else {
                                            z25 = r18 == true ? 1 : 0;
                                        }
                                        LedgerVerdict ledgerVerdict4 = new LedgerVerdict(file, r24, prepProgress2, z12, obj8, leaseProof2, cleanRecovery3, engineResumeComputeEngineResume, z26, z27, z25, zEvaluateEngineCancelled, z22, z19, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot, z18, map.containsKey("preflight.ok"), map.containsKey("probe.boot"), map.containsKey(obj7), map.containsKey("quarantine.requested"), map.containsKey("root.requested"), zIsRegular2, rawJobDiskFacts.sourceSlot, str3, str7, rawJobDiskFacts.writtenBootCount, bool5, r96, iIntValue, rawJobDiskFacts.statusJsonRaw, z20, z21, zEvaluateIncompleteLauncherPrepare, z23, str22);
                                        ledgerVerdict4.contextToken = new ErrorState(rawJobDiskFacts, ledgerQuery);
                                        return ledgerVerdict4;
                                    }
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                ledgerStage = LedgerStage.ENGINE_CANCELLED;
                            }
                            r96 = r95;
                            ledgerStage2 = ledgerStage;
                            if (z2) {
                                obj7 = "worker.requested";
                                z20 = r18 == true ? 1 : 0;
                            } else {
                                obj7 = "worker.requested";
                                z20 = r18 == true ? 1 : 0;
                            }
                            if (z2) {
                                z21 = true;
                            } else {
                                z21 = true;
                            }
                            if (z2) {
                                z22 = zContains;
                                z23 = r18 == true ? 1 : 0;
                            } else {
                                z22 = zContains;
                                z23 = r18 == true ? 1 : 0;
                            }
                            if (romProfile != null) {
                                arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2));
                                it6 = list2.iterator();
                                while (it6.hasNext()) {
                                    arrayList3.add(((RomImage) it6.next()).name);
                                }
                                list3 = arrayList3;
                            }
                            if (list3 == null) {
                                list3 = list4;
                            }
                            if (list3.size() <= 128) {
                                if (list3.isEmpty()) {
                                    while (r2.hasNext()) {
                                        patternCompile = Pattern.compile("[A-Za-z0-9_]{1,64}");
                                        patternCompile.getClass();
                                        str18.getClass();
                                        if (patternCompile.matcher(str18).matches()) {
                                        }
                                    }
                                }
                                if (rawJobDiskFacts.isDirectory) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                List list8 = BASE_DIAGNOSTIC_MARKER_NAMES;
                                arrayList2 = new ArrayList();
                                workerObservation5 = workerObservation5;
                                ledgerStage2 = ledgerStage2;
                                while (r11.hasNext()) {
                                    workerObservation9 = workerObservation5;
                                    StringBuilder sb4 = new StringBuilder();
                                    sb4.append(str19);
                                    ledgerStage6 = ledgerStage2;
                                    sb4.append(".requested");
                                    CollectionsKt__MutableCollectionsKt.addAll(UnsignedKt.listOf((Object[]) new String[]{sb4.toString(), str19 + ".ok"}), arrayList2);
                                    workerObservation5 = workerObservation9;
                                    ledgerStage2 = ledgerStage6;
                                }
                                workerObservation9 = workerObservation5;
                                ledgerStage6 = ledgerStage2;
                                ArrayList arrayListPlus7 = CollectionsKt.plus((Collection) list8, (Iterable) arrayList2);
                                if (rawJobDiskFacts.isOemContract) {
                                    list4 = OEM_DIAGNOSTIC_MARKER_NAMES;
                                }
                                List listDistinct4 = CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayListPlus7, (Iterable) list4));
                                jSONObject = new JSONObject();
                                it4 = listDistinct4.iterator();
                                i3 = r18 == true ? 1 : 0;
                                while (it4.hasNext()) {
                                    str8 = (String) it4.next();
                                    diskEntryMeta = (DiskEntryMeta) rawJobDiskFacts.entries.get(str8);
                                    if (diskEntryMeta == null) {
                                        i3++;
                                        it5 = it4;
                                        zEvaluateEngineCancelled = z17;
                                    } else {
                                        iOrdinal = diskEntryMeta.kind.ordinal();
                                        if (iOrdinal != 0) {
                                            it5 = it4;
                                            if (iOrdinal != 1) {
                                                str9 = "other";
                                            } else {
                                                str9 = "symlink";
                                            }
                                        } else {
                                            it5 = it4;
                                            str9 = "file";
                                        }
                                        zEvaluateEngineCancelled = z17;
                                        jSONObject = jSONObject;
                                        jSONObject.put(str8, str9 + ":" + diskEntryMeta.size + ":" + diskEntryMeta.mtimeMs);
                                    }
                                    it4 = it5;
                                    z17 = zEvaluateEngineCancelled;
                                    file2 = file2;
                                }
                                zEvaluateEngineCancelled = z17;
                                file = file2;
                                string = new JSONObject().put("scope", "local_markers_only").put("present", jSONObject).put("absentCount", i3).toString();
                                string.getClass();
                                bytes = string.getBytes(Charsets.UTF_8);
                                bytes.getClass();
                                if (bytes.length <= 8192) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                objCreateFailure3 = string;
                                obj8 = workerObservation9;
                                r24 = ledgerStage6;
                                z24 = objCreateFailure3 instanceof Result.Failure;
                                obj9 = objCreateFailure3;
                                if (z24) {
                                    obj9 = "{\"scope\":\"local_markers_only\",\"present\":{},\"absentCount\":0}";
                                }
                                String str23 = (String) obj9;
                                if (zIsOemEngineOwned) {
                                    z25 = r18 == true ? 1 : 0;
                                } else {
                                    z25 = r18 == true ? 1 : 0;
                                }
                                LedgerVerdict ledgerVerdict5 = new LedgerVerdict(file, r24, prepProgress2, z12, obj8, leaseProof2, cleanRecovery3, engineResumeComputeEngineResume, z26, z27, z25, zEvaluateEngineCancelled, z22, z19, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot, z18, map.containsKey("preflight.ok"), map.containsKey("probe.boot"), map.containsKey(obj7), map.containsKey("quarantine.requested"), map.containsKey("root.requested"), zIsRegular2, rawJobDiskFacts.sourceSlot, str3, str7, rawJobDiskFacts.writtenBootCount, bool5, r96, iIntValue, rawJobDiskFacts.statusJsonRaw, z20, z21, zEvaluateIncompleteLauncherPrepare, z23, str23);
                                ledgerVerdict5.contextToken = new ErrorState(rawJobDiskFacts, ledgerQuery);
                                return ledgerVerdict5;
                            }
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        workerObservation = WorkerObservation.RUNNING_THIS_JOB;
                        r55 = workerObservation10;
                        r19 = bool2;
                        str14 = null;
                        workerObservation10 = workerObservation;
                        String str110 = ledgerQuery.currentSlot;
                        if (bool5 == null) {
                            ?? r9 = r19;
                            r95 = r9;
                            r6 = r9;
                        } else {
                            r95 = r19;
                            r6 = bool5;
                        }
                        file = file3;
                        r18 = str14;
                        z17 = zEvaluateEngineCancelled;
                        Object obj12 = obj2;
                        z18 = z;
                        leaseProof2 = leaseProof;
                        ?? r92 = r55;
                        workerObservation5 = workerObservation10;
                        engineResumeComputeEngineResume = computeEngineResume(rawJobDiskFacts, romProfile, workerObservation5, str5, str110, r6, z17, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot2, z18, z10, z12, z29);
                        if (romProfile == null) {
                            z19 = r18 == true ? 1 : 0;
                        } else {
                            z19 = r18 == true ? 1 : 0;
                        }
                        list = OEM_UPDATE_STARTED_MARKERS;
                        if (list == null) {
                            it3 = list.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    if (str12 != null) {
                                        char[] cArr5 = new char[1];
                                        cArr5[r18 == true ? 1 : 0] = '\n';
                                        strTrimEnd = StringsKt.trimEnd(str12, cArr5);
                                        if (strTrimEnd != null) {
                                            strSubstringAfterLast$default2 = StringsKt.substringAfterLast$default(strTrimEnd, '\n');
                                        } else {
                                            strSubstringAfterLast$default2 = null;
                                        }
                                    } else {
                                        strSubstringAfterLast$default2 = null;
                                    }
                                    if (strSubstringAfterLast$default2 == null) {
                                        strSubstringAfterLast$default2 = "";
                                    }
                                    zContains = OEM_UPDATE_STARTED_STEPS.contains(strSubstringAfterLast$default2);
                                } else if (rawJobDiskFacts.has((String) it3.next())) {
                                    zContains = true;
                                }
                            }
                        } else {
                            it3 = list.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    if (str12 != null) {
                                        char[] cArr6 = new char[1];
                                        cArr6[r18 == true ? 1 : 0] = '\n';
                                        strTrimEnd = StringsKt.trimEnd(str12, cArr6);
                                        if (strTrimEnd != null) {
                                            strSubstringAfterLast$default2 = StringsKt.substringAfterLast$default(strTrimEnd, '\n');
                                        } else {
                                            strSubstringAfterLast$default2 = null;
                                        }
                                    } else {
                                        strSubstringAfterLast$default2 = null;
                                    }
                                    if (strSubstringAfterLast$default2 == null) {
                                        strSubstringAfterLast$default2 = "";
                                    }
                                    zContains = OEM_UPDATE_STARTED_STEPS.contains(strSubstringAfterLast$default2);
                                } else if (rawJobDiskFacts.has((String) it3.next())) {
                                    zContains = true;
                                }
                            }
                        }
                        file2 = file;
                        zEvaluateIncompleteLauncherPrepare = evaluateIncompleteLauncherPrepare(file2, rawJobDiskFacts, ledgerQuery.allowLauncherRecovery);
                        if (zEvaluateIncompleteLauncherPrepare) {
                            prepProgress = PrepProgress.KEEP_LAUNCHER_INTENT_INTERRUPTED;
                            str7 = str5;
                            map = map2;
                            obj6 = "users.prepared.json";
                        } else {
                            map = map2;
                            if (map.containsKey("users.before.json")) {
                                obj6 = "users.prepared.json";
                                if (map.containsKey(obj6)) {
                                }
                            } else {
                                str7 = str5;
                                obj6 = "users.prepared.json";
                            }
                            str7 = str5;
                            str7 = str5;
                            str7 = str5;
                            str7 = str5;
                            str7 = str5;
                            str7 = str5;
                            str7 = str5;
                            str7 = str5;
                            str7 = str5;
                            str7 = str5;
                            prepProgress = PrepProgress.KEEP_STAGED;
                        }
                        prepProgress2 = prepProgress;
                        if (z2) {
                            ledgerStage = LedgerStage.COMMITTED;
                        } else {
                            if (z17) {
                                if (zIsRegular2) {
                                    ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                                } else {
                                    if (engineResumeComputeEngineResume.getSupportOnly()) {
                                        r4 = r95;
                                        ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                                    } else {
                                        r4 = r95;
                                        ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                                    }
                                    r96 = r4;
                                }
                                ledgerStage2 = ledgerStage;
                                if (z2) {
                                    obj7 = "worker.requested";
                                    z20 = r18 == true ? 1 : 0;
                                } else {
                                    obj7 = "worker.requested";
                                    z20 = r18 == true ? 1 : 0;
                                }
                                if (z2) {
                                    z21 = true;
                                } else {
                                    z21 = true;
                                }
                                if (z2) {
                                    z22 = zContains;
                                    z23 = r18 == true ? 1 : 0;
                                } else {
                                    z22 = zContains;
                                    z23 = r18 == true ? 1 : 0;
                                }
                                if (romProfile != null) {
                                    arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2));
                                    it6 = list2.iterator();
                                    while (it6.hasNext()) {
                                        arrayList3.add(((RomImage) it6.next()).name);
                                    }
                                    list3 = arrayList3;
                                }
                                if (list3 == null) {
                                    list3 = list4;
                                }
                                if (list3.size() <= 128) {
                                    if (list3.isEmpty()) {
                                        while (r2.hasNext()) {
                                            patternCompile = Pattern.compile("[A-Za-z0-9_]{1,64}");
                                            patternCompile.getClass();
                                            str18.getClass();
                                            if (patternCompile.matcher(str18).matches()) {
                                            }
                                        }
                                    }
                                    if (rawJobDiskFacts.isDirectory) {
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    List list9 = BASE_DIAGNOSTIC_MARKER_NAMES;
                                    arrayList2 = new ArrayList();
                                    workerObservation5 = workerObservation5;
                                    ledgerStage2 = ledgerStage2;
                                    while (r11.hasNext()) {
                                        workerObservation9 = workerObservation5;
                                        StringBuilder sb5 = new StringBuilder();
                                        sb5.append(str19);
                                        ledgerStage6 = ledgerStage2;
                                        sb5.append(".requested");
                                        CollectionsKt__MutableCollectionsKt.addAll(UnsignedKt.listOf((Object[]) new String[]{sb5.toString(), str19 + ".ok"}), arrayList2);
                                        workerObservation5 = workerObservation9;
                                        ledgerStage2 = ledgerStage6;
                                    }
                                    workerObservation9 = workerObservation5;
                                    ledgerStage6 = ledgerStage2;
                                    ArrayList arrayListPlus8 = CollectionsKt.plus((Collection) list9, (Iterable) arrayList2);
                                    if (rawJobDiskFacts.isOemContract) {
                                        list4 = OEM_DIAGNOSTIC_MARKER_NAMES;
                                    }
                                    List listDistinct5 = CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayListPlus8, (Iterable) list4));
                                    jSONObject = new JSONObject();
                                    it4 = listDistinct5.iterator();
                                    i3 = r18 == true ? 1 : 0;
                                    while (it4.hasNext()) {
                                        str8 = (String) it4.next();
                                        diskEntryMeta = (DiskEntryMeta) rawJobDiskFacts.entries.get(str8);
                                        if (diskEntryMeta == null) {
                                            i3++;
                                            it5 = it4;
                                            zEvaluateEngineCancelled = z17;
                                        } else {
                                            iOrdinal = diskEntryMeta.kind.ordinal();
                                            if (iOrdinal != 0) {
                                                it5 = it4;
                                                if (iOrdinal != 1) {
                                                    str9 = "other";
                                                } else {
                                                    str9 = "symlink";
                                                }
                                            } else {
                                                it5 = it4;
                                                str9 = "file";
                                            }
                                            zEvaluateEngineCancelled = z17;
                                            jSONObject = jSONObject;
                                            jSONObject.put(str8, str9 + ":" + diskEntryMeta.size + ":" + diskEntryMeta.mtimeMs);
                                        }
                                        it4 = it5;
                                        z17 = zEvaluateEngineCancelled;
                                        file2 = file2;
                                    }
                                    zEvaluateEngineCancelled = z17;
                                    file = file2;
                                    string = new JSONObject().put("scope", "local_markers_only").put("present", jSONObject).put("absentCount", i3).toString();
                                    string.getClass();
                                    bytes = string.getBytes(Charsets.UTF_8);
                                    bytes.getClass();
                                    if (bytes.length <= 8192) {
                                        throw new IllegalStateException("Check failed.");
                                    }
                                    objCreateFailure3 = string;
                                    obj8 = workerObservation9;
                                    r24 = ledgerStage6;
                                    z24 = objCreateFailure3 instanceof Result.Failure;
                                    obj9 = objCreateFailure3;
                                    if (z24) {
                                        obj9 = "{\"scope\":\"local_markers_only\",\"present\":{},\"absentCount\":0}";
                                    }
                                    String str24 = (String) obj9;
                                    if (zIsOemEngineOwned) {
                                        z25 = r18 == true ? 1 : 0;
                                    } else {
                                        z25 = r18 == true ? 1 : 0;
                                    }
                                    LedgerVerdict ledgerVerdict6 = new LedgerVerdict(file, r24, prepProgress2, z12, obj8, leaseProof2, cleanRecovery3, engineResumeComputeEngineResume, z26, z27, z25, zEvaluateEngineCancelled, z22, z19, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot, z18, map.containsKey("preflight.ok"), map.containsKey("probe.boot"), map.containsKey(obj7), map.containsKey("quarantine.requested"), map.containsKey("root.requested"), zIsRegular2, rawJobDiskFacts.sourceSlot, str3, str7, rawJobDiskFacts.writtenBootCount, bool5, r96, iIntValue, rawJobDiskFacts.statusJsonRaw, z20, z21, zEvaluateIncompleteLauncherPrepare, z23, str24);
                                    ledgerVerdict6.contextToken = new ErrorState(rawJobDiskFacts, ledgerQuery);
                                    return ledgerVerdict6;
                                }
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            ledgerStage = LedgerStage.ENGINE_CANCELLED;
                        }
                        r96 = r95;
                        ledgerStage2 = ledgerStage;
                        if (z2) {
                            obj7 = "worker.requested";
                            z20 = r18 == true ? 1 : 0;
                        } else {
                            obj7 = "worker.requested";
                            z20 = r18 == true ? 1 : 0;
                        }
                        if (z2) {
                            z21 = true;
                        } else {
                            z21 = true;
                        }
                        if (z2) {
                            z22 = zContains;
                            z23 = r18 == true ? 1 : 0;
                        } else {
                            z22 = zContains;
                            z23 = r18 == true ? 1 : 0;
                        }
                        if (romProfile != null) {
                            arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2));
                            it6 = list2.iterator();
                            while (it6.hasNext()) {
                                arrayList3.add(((RomImage) it6.next()).name);
                            }
                            list3 = arrayList3;
                        }
                        if (list3 == null) {
                            list3 = list4;
                        }
                        if (list3.size() <= 128) {
                            if (list3.isEmpty()) {
                                while (r2.hasNext()) {
                                    patternCompile = Pattern.compile("[A-Za-z0-9_]{1,64}");
                                    patternCompile.getClass();
                                    str18.getClass();
                                    if (patternCompile.matcher(str18).matches()) {
                                    }
                                }
                            }
                            if (rawJobDiskFacts.isDirectory) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            List list10 = BASE_DIAGNOSTIC_MARKER_NAMES;
                            arrayList2 = new ArrayList();
                            workerObservation5 = workerObservation5;
                            ledgerStage2 = ledgerStage2;
                            while (r11.hasNext()) {
                                workerObservation9 = workerObservation5;
                                StringBuilder sb6 = new StringBuilder();
                                sb6.append(str19);
                                ledgerStage6 = ledgerStage2;
                                sb6.append(".requested");
                                CollectionsKt__MutableCollectionsKt.addAll(UnsignedKt.listOf((Object[]) new String[]{sb6.toString(), str19 + ".ok"}), arrayList2);
                                workerObservation5 = workerObservation9;
                                ledgerStage2 = ledgerStage6;
                            }
                            workerObservation9 = workerObservation5;
                            ledgerStage6 = ledgerStage2;
                            ArrayList arrayListPlus9 = CollectionsKt.plus((Collection) list10, (Iterable) arrayList2);
                            if (rawJobDiskFacts.isOemContract) {
                                list4 = OEM_DIAGNOSTIC_MARKER_NAMES;
                            }
                            List listDistinct6 = CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayListPlus9, (Iterable) list4));
                            jSONObject = new JSONObject();
                            it4 = listDistinct6.iterator();
                            i3 = r18 == true ? 1 : 0;
                            while (it4.hasNext()) {
                                str8 = (String) it4.next();
                                diskEntryMeta = (DiskEntryMeta) rawJobDiskFacts.entries.get(str8);
                                if (diskEntryMeta == null) {
                                    i3++;
                                    it5 = it4;
                                    zEvaluateEngineCancelled = z17;
                                } else {
                                    iOrdinal = diskEntryMeta.kind.ordinal();
                                    if (iOrdinal != 0) {
                                        it5 = it4;
                                        if (iOrdinal != 1) {
                                            str9 = "other";
                                        } else {
                                            str9 = "symlink";
                                        }
                                    } else {
                                        it5 = it4;
                                        str9 = "file";
                                    }
                                    zEvaluateEngineCancelled = z17;
                                    jSONObject = jSONObject;
                                    jSONObject.put(str8, str9 + ":" + diskEntryMeta.size + ":" + diskEntryMeta.mtimeMs);
                                }
                                it4 = it5;
                                z17 = zEvaluateEngineCancelled;
                                file2 = file2;
                            }
                            zEvaluateEngineCancelled = z17;
                            file = file2;
                            string = new JSONObject().put("scope", "local_markers_only").put("present", jSONObject).put("absentCount", i3).toString();
                            string.getClass();
                            bytes = string.getBytes(Charsets.UTF_8);
                            bytes.getClass();
                            if (bytes.length <= 8192) {
                                throw new IllegalStateException("Check failed.");
                            }
                            objCreateFailure3 = string;
                            obj8 = workerObservation9;
                            r24 = ledgerStage6;
                            z24 = objCreateFailure3 instanceof Result.Failure;
                            obj9 = objCreateFailure3;
                            if (z24) {
                                obj9 = "{\"scope\":\"local_markers_only\",\"present\":{},\"absentCount\":0}";
                            }
                            String str25 = (String) obj9;
                            if (zIsOemEngineOwned) {
                                z25 = r18 == true ? 1 : 0;
                            } else {
                                z25 = r18 == true ? 1 : 0;
                            }
                            LedgerVerdict ledgerVerdict7 = new LedgerVerdict(file, r24, prepProgress2, z12, obj8, leaseProof2, cleanRecovery3, engineResumeComputeEngineResume, z26, z27, z25, zEvaluateEngineCancelled, z22, z19, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot, z18, map.containsKey("preflight.ok"), map.containsKey("probe.boot"), map.containsKey(obj7), map.containsKey("quarantine.requested"), map.containsKey("root.requested"), zIsRegular2, rawJobDiskFacts.sourceSlot, str3, str7, rawJobDiskFacts.writtenBootCount, bool5, r96, iIntValue, rawJobDiskFacts.statusJsonRaw, z20, z21, zEvaluateIncompleteLauncherPrepare, z23, str25);
                            ledgerVerdict7.contextToken = new ErrorState(rawJobDiskFacts, ledgerQuery);
                            return ledgerVerdict7;
                        }
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    c = '\n';
                    listSplit$default = null;
                    if (listSplit$default == null) {
                        listSplit$default = list4;
                    }
                    if (listSplit$default.size() != 5) {
                    }
                    if (StringsKt.isBlank(strCurrentBootStamp)) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = null;
                    }
                    bool = Boolean.TRUE;
                    if (Intrinsics.areEqual(boolValueOf, bool)) {
                        str3 = str2;
                        bool2 = bool;
                    } else {
                        str3 = str2;
                        bool2 = bool;
                    }
                    if (boolValueOf2 == null) {
                        bool3 = bool2;
                    } else {
                        bool3 = boolValueOf2;
                    }
                    ?? r113 = 1;
                    zEvaluateVivoUePreKSuccessReboot = evaluateVivoUePreKSuccessReboot(rawJobDiskFacts, strCurrentBootStamp, str11, bool3, !StringsKt.isBlank(str11));
                    if (romProfile == null) {
                        z = false;
                    } else {
                        z = false;
                    }
                    bool4 = ledgerQuery.completedOverride;
                    if (bool4 != null) {
                        zIsRegular = bool4.booleanValue();
                    } else if (romProfile == null) {
                        zIsRegular = rawJobDiskFacts.isRegular("done");
                    } else {
                        zIsRegular = rawJobDiskFacts.isRegular("done");
                    }
                    z2 = zIsRegular;
                    zIsRegular2 = rawJobDiskFacts.isRegular("keep.refused");
                    zDetectCrossedWriteBoundary = detectCrossedWriteBoundary(rawJobDiskFacts, romProfile);
                    str4 = rawJobDiskFacts.statusJsonRaw;
                    if (str4 != null) {
                        obj2 = "vivo.trust.failed";
                        objCreateFailure = Integer.valueOf(new JSONObject(str4).optInt("pid", 0));
                        z3 = objCreateFailure instanceof Result.Failure;
                        obj3 = objCreateFailure;
                        if (z3) {
                            obj3 = 0;
                        }
                        iIntValue = ((Number) obj3).intValue();
                    } else {
                        obj2 = "vivo.trust.failed";
                        iIntValue = 0;
                    }
                    if (leaseProof3 instanceof LeaseProof.UnlockedExited) {
                        unlockedExited = (LeaseProof.UnlockedExited) leaseProof3;
                        zContainsKey = map2.containsKey("engine.cancel.intent");
                        if (romProfile != null) {
                            str10 = romProfile.hash;
                        } else {
                            str10 = null;
                        }
                        if (isVerifiedExitedExecutionLease$app(unlockedExited, zContainsKey, str10, strCurrentBootStamp)) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    } else {
                        z4 = false;
                    }
                    boolean zEvaluateVivoUePreKSuccessReboot3 = evaluateVivoUePreKSuccessReboot(rawJobDiskFacts, strCurrentBootStamp, str11, boolValueOf2, true);
                    if (z2) {
                        cleanRecovery = CleanRecovery.NONE;
                    } else if (zEvaluateEngineCancelled) {
                        cleanRecovery = CleanRecovery.ENGINE_CANCELLED;
                    } else if (z28) {
                        cleanRecovery = CleanRecovery.NONE;
                    } else {
                        cleanRecovery = CleanRecovery.NONE;
                    }
                    set = TIER1_PREWRITE_MARKERS;
                    if (set instanceof Collection) {
                        it = set.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                leaseProof = leaseProof3;
                                setKeySet2 = map2.keySet();
                                if (setKeySet2 instanceof Collection) {
                                    it7 = setKeySet2.iterator();
                                    while (true) {
                                        if (it7.hasNext()) {
                                            it8 = it7;
                                            if (StringsKt__StringsJVMKt.startsWith((String) it7.next(), "operation.", false)) {
                                                it7 = it8;
                                            }
                                        }
                                    }
                                } else {
                                    it7 = setKeySet2.iterator();
                                    while (true) {
                                        if (it7.hasNext()) {
                                            it8 = it7;
                                            if (StringsKt__StringsJVMKt.startsWith((String) it7.next(), "operation.", false)) {
                                                it7 = it8;
                                            }
                                        }
                                    }
                                }
                                z5 = false;
                                bool5 = boolValueOf2;
                                boolean z210 = z4;
                                str5 = strCurrentBootStamp;
                                if (map2.containsKey("ota.prepare.requested")) {
                                    z6 = true;
                                } else {
                                    z6 = true;
                                }
                                if (z5) {
                                    z7 = true;
                                } else {
                                    z7 = true;
                                }
                                str6 = rawJobDiskFacts.sourceSlot;
                                if (str6 != null) {
                                    lowerCase = str6.toLowerCase(Locale.ROOT);
                                    lowerCase.getClass();
                                } else {
                                    lowerCase = null;
                                }
                                String lowerCase3 = str11.toLowerCase(Locale.ROOT);
                                lowerCase3.getClass();
                                if (CollectionsKt.contains(ArraysKt.toSet(new String[]{"a", "b"}), lowerCase)) {
                                    z8 = true;
                                } else {
                                    z8 = true;
                                }
                                boolean z32 = z8;
                                if (CollectionsKt.contains(ArraysKt.toSet(new String[]{"a", "b"}), lowerCase)) {
                                    z9 = false;
                                } else {
                                    z9 = false;
                                }
                                if (evaluateOemPreUpdateAbort(rawJobDiskFacts)) {
                                    z10 = false;
                                } else {
                                    z10 = false;
                                }
                                if (z2) {
                                    z11 = false;
                                } else {
                                    z11 = false;
                                }
                                cleanRecovery2 = CleanRecovery.NONE;
                                if (cleanRecovery != cleanRecovery2) {
                                    if (z11) {
                                    }
                                    cleanRecovery3 = cleanRecovery2;
                                } else {
                                    cleanRecovery3 = cleanRecovery;
                                }
                                if (zDetectCrossedWriteBoundary) {
                                    z12 = false;
                                } else {
                                    z12 = false;
                                }
                                if (z2) {
                                    z13 = false;
                                } else {
                                    z13 = false;
                                }
                                if (!z28) {
                                    workerObservation = WorkerObservation.RUNNING_THIS_JOB;
                                    if (workerObservation10 == workerObservation) {
                                        if (cleanRecovery3.isRetryableAbortOrReboot()) {
                                            workerObservation = WorkerObservation.IDLE;
                                            if (workerObservation10 != workerObservation) {
                                                workerObservation = WorkerObservation.NOT_STARTED;
                                            }
                                        } else if (!z13) {
                                            workerObservation = WorkerObservation.IDLE;
                                        } else if (ledgerQuery.bridgeRetained) {
                                            r55 = workerObservation10;
                                            r19 = bool2;
                                            str14 = null;
                                        } else {
                                            JSONObject jSONObject3 = ledgerQuery.dormantSecondaryTrial;
                                            zEvaluateVivoSm31CleanRollback = evaluateVivoSm31CleanRollback(rawJobDiskFacts);
                                            if (zEvaluateVivoSm31CleanRollback) {
                                            }
                                            r57 = workerObservation10;
                                            r110 = bool2;
                                            str14 = null;
                                            workerObservation3 = WorkerObservation.NOT_STARTED;
                                            workerObservation10 = workerObservation3;
                                            r19 = r110;
                                            r55 = r57;
                                        }
                                    }
                                    String str111 = ledgerQuery.currentSlot;
                                    if (bool5 == null) {
                                        ?? r10 = r19;
                                        r95 = r10;
                                        r6 = r10;
                                    } else {
                                        r95 = r19;
                                        r6 = bool5;
                                    }
                                    file = file3;
                                    r18 = str14;
                                    z17 = zEvaluateEngineCancelled;
                                    Object obj13 = obj2;
                                    z18 = z;
                                    leaseProof2 = leaseProof;
                                    ?? r93 = r55;
                                    workerObservation5 = workerObservation10;
                                    engineResumeComputeEngineResume = computeEngineResume(rawJobDiskFacts, romProfile, workerObservation5, str5, str111, r6, z17, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot3, z18, z10, z12, z210);
                                    if (romProfile == null) {
                                        z19 = r18 == true ? 1 : 0;
                                    } else {
                                        z19 = r18 == true ? 1 : 0;
                                    }
                                    list = OEM_UPDATE_STARTED_MARKERS;
                                    if (list == null) {
                                        it3 = list.iterator();
                                        while (true) {
                                            if (!it3.hasNext()) {
                                                if (str12 != null) {
                                                    char[] cArr7 = new char[1];
                                                    cArr7[r18 == true ? 1 : 0] = '\n';
                                                    strTrimEnd = StringsKt.trimEnd(str12, cArr7);
                                                    if (strTrimEnd != null) {
                                                        strSubstringAfterLast$default2 = StringsKt.substringAfterLast$default(strTrimEnd, '\n');
                                                    } else {
                                                        strSubstringAfterLast$default2 = null;
                                                    }
                                                } else {
                                                    strSubstringAfterLast$default2 = null;
                                                }
                                                if (strSubstringAfterLast$default2 == null) {
                                                    strSubstringAfterLast$default2 = "";
                                                }
                                                zContains = OEM_UPDATE_STARTED_STEPS.contains(strSubstringAfterLast$default2);
                                            } else if (rawJobDiskFacts.has((String) it3.next())) {
                                                zContains = true;
                                            }
                                        }
                                    } else {
                                        it3 = list.iterator();
                                        while (true) {
                                            if (!it3.hasNext()) {
                                                if (str12 != null) {
                                                    char[] cArr8 = new char[1];
                                                    cArr8[r18 == true ? 1 : 0] = '\n';
                                                    strTrimEnd = StringsKt.trimEnd(str12, cArr8);
                                                    if (strTrimEnd != null) {
                                                        strSubstringAfterLast$default2 = StringsKt.substringAfterLast$default(strTrimEnd, '\n');
                                                    } else {
                                                        strSubstringAfterLast$default2 = null;
                                                    }
                                                } else {
                                                    strSubstringAfterLast$default2 = null;
                                                }
                                                if (strSubstringAfterLast$default2 == null) {
                                                    strSubstringAfterLast$default2 = "";
                                                }
                                                zContains = OEM_UPDATE_STARTED_STEPS.contains(strSubstringAfterLast$default2);
                                            } else if (rawJobDiskFacts.has((String) it3.next())) {
                                                zContains = true;
                                            }
                                        }
                                    }
                                    file2 = file;
                                    zEvaluateIncompleteLauncherPrepare = evaluateIncompleteLauncherPrepare(file2, rawJobDiskFacts, ledgerQuery.allowLauncherRecovery);
                                    if (zEvaluateIncompleteLauncherPrepare) {
                                        prepProgress = PrepProgress.KEEP_LAUNCHER_INTENT_INTERRUPTED;
                                        str7 = str5;
                                        map = map2;
                                        obj6 = "users.prepared.json";
                                    } else {
                                        map = map2;
                                        if (map.containsKey("users.before.json")) {
                                            obj6 = "users.prepared.json";
                                            if (map.containsKey(obj6)) {
                                            }
                                        } else {
                                            str7 = str5;
                                            obj6 = "users.prepared.json";
                                        }
                                        str7 = str5;
                                        str7 = str5;
                                        str7 = str5;
                                        str7 = str5;
                                        str7 = str5;
                                        str7 = str5;
                                        str7 = str5;
                                        str7 = str5;
                                        str7 = str5;
                                        str7 = str5;
                                        prepProgress = PrepProgress.KEEP_STAGED;
                                    }
                                    prepProgress2 = prepProgress;
                                    if (z2) {
                                        ledgerStage = LedgerStage.COMMITTED;
                                    } else {
                                        if (z17) {
                                            if (zIsRegular2) {
                                                ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                                            } else {
                                                if (engineResumeComputeEngineResume.getSupportOnly()) {
                                                    r4 = r95;
                                                    ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                                                } else {
                                                    r4 = r95;
                                                    ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                                                }
                                                r96 = r4;
                                            }
                                            ledgerStage2 = ledgerStage;
                                            if (z2) {
                                                obj7 = "worker.requested";
                                                z20 = r18 == true ? 1 : 0;
                                            } else {
                                                obj7 = "worker.requested";
                                                z20 = r18 == true ? 1 : 0;
                                            }
                                            if (z2) {
                                                z21 = true;
                                            } else {
                                                z21 = true;
                                            }
                                            if (z2) {
                                                z22 = zContains;
                                                z23 = r18 == true ? 1 : 0;
                                            } else {
                                                z22 = zContains;
                                                z23 = r18 == true ? 1 : 0;
                                            }
                                            if (romProfile != null) {
                                                arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2));
                                                it6 = list2.iterator();
                                                while (it6.hasNext()) {
                                                    arrayList3.add(((RomImage) it6.next()).name);
                                                }
                                                list3 = arrayList3;
                                            }
                                            if (list3 == null) {
                                                list3 = list4;
                                            }
                                            if (list3.size() <= 128) {
                                                if (list3.isEmpty()) {
                                                    while (r2.hasNext()) {
                                                        patternCompile = Pattern.compile("[A-Za-z0-9_]{1,64}");
                                                        patternCompile.getClass();
                                                        str18.getClass();
                                                        if (patternCompile.matcher(str18).matches()) {
                                                        }
                                                    }
                                                }
                                                if (rawJobDiskFacts.isDirectory) {
                                                    throw new IllegalArgumentException("Failed requirement.");
                                                }
                                                List list11 = BASE_DIAGNOSTIC_MARKER_NAMES;
                                                arrayList2 = new ArrayList();
                                                workerObservation5 = workerObservation5;
                                                ledgerStage2 = ledgerStage2;
                                                while (r11.hasNext()) {
                                                    workerObservation9 = workerObservation5;
                                                    StringBuilder sb7 = new StringBuilder();
                                                    sb7.append(str19);
                                                    ledgerStage6 = ledgerStage2;
                                                    sb7.append(".requested");
                                                    CollectionsKt__MutableCollectionsKt.addAll(UnsignedKt.listOf((Object[]) new String[]{sb7.toString(), str19 + ".ok"}), arrayList2);
                                                    workerObservation5 = workerObservation9;
                                                    ledgerStage2 = ledgerStage6;
                                                }
                                                workerObservation9 = workerObservation5;
                                                ledgerStage6 = ledgerStage2;
                                                ArrayList arrayListPlus10 = CollectionsKt.plus((Collection) list11, (Iterable) arrayList2);
                                                if (rawJobDiskFacts.isOemContract) {
                                                    list4 = OEM_DIAGNOSTIC_MARKER_NAMES;
                                                }
                                                List listDistinct7 = CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayListPlus10, (Iterable) list4));
                                                jSONObject = new JSONObject();
                                                it4 = listDistinct7.iterator();
                                                i3 = r18 == true ? 1 : 0;
                                                while (it4.hasNext()) {
                                                    str8 = (String) it4.next();
                                                    diskEntryMeta = (DiskEntryMeta) rawJobDiskFacts.entries.get(str8);
                                                    if (diskEntryMeta == null) {
                                                        i3++;
                                                        it5 = it4;
                                                        zEvaluateEngineCancelled = z17;
                                                    } else {
                                                        iOrdinal = diskEntryMeta.kind.ordinal();
                                                        if (iOrdinal != 0) {
                                                            it5 = it4;
                                                            if (iOrdinal != 1) {
                                                                str9 = "other";
                                                            } else {
                                                                str9 = "symlink";
                                                            }
                                                        } else {
                                                            it5 = it4;
                                                            str9 = "file";
                                                        }
                                                        zEvaluateEngineCancelled = z17;
                                                        jSONObject = jSONObject;
                                                        jSONObject.put(str8, str9 + ":" + diskEntryMeta.size + ":" + diskEntryMeta.mtimeMs);
                                                    }
                                                    it4 = it5;
                                                    z17 = zEvaluateEngineCancelled;
                                                    file2 = file2;
                                                }
                                                zEvaluateEngineCancelled = z17;
                                                file = file2;
                                                string = new JSONObject().put("scope", "local_markers_only").put("present", jSONObject).put("absentCount", i3).toString();
                                                string.getClass();
                                                bytes = string.getBytes(Charsets.UTF_8);
                                                bytes.getClass();
                                                if (bytes.length <= 8192) {
                                                    throw new IllegalStateException("Check failed.");
                                                }
                                                objCreateFailure3 = string;
                                                obj8 = workerObservation9;
                                                r24 = ledgerStage6;
                                                z24 = objCreateFailure3 instanceof Result.Failure;
                                                obj9 = objCreateFailure3;
                                                if (z24) {
                                                    obj9 = "{\"scope\":\"local_markers_only\",\"present\":{},\"absentCount\":0}";
                                                }
                                                String str26 = (String) obj9;
                                                if (zIsOemEngineOwned) {
                                                    z25 = r18 == true ? 1 : 0;
                                                } else {
                                                    z25 = r18 == true ? 1 : 0;
                                                }
                                                LedgerVerdict ledgerVerdict8 = new LedgerVerdict(file, r24, prepProgress2, z12, obj8, leaseProof2, cleanRecovery3, engineResumeComputeEngineResume, z26, z27, z25, zEvaluateEngineCancelled, z22, z19, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot, z18, map.containsKey("preflight.ok"), map.containsKey("probe.boot"), map.containsKey(obj7), map.containsKey("quarantine.requested"), map.containsKey("root.requested"), zIsRegular2, rawJobDiskFacts.sourceSlot, str3, str7, rawJobDiskFacts.writtenBootCount, bool5, r96, iIntValue, rawJobDiskFacts.statusJsonRaw, z20, z21, zEvaluateIncompleteLauncherPrepare, z23, str26);
                                                ledgerVerdict8.contextToken = new ErrorState(rawJobDiskFacts, ledgerQuery);
                                                return ledgerVerdict8;
                                            }
                                            throw new IllegalArgumentException("Failed requirement.");
                                        }
                                        ledgerStage = LedgerStage.ENGINE_CANCELLED;
                                    }
                                    r96 = r95;
                                    ledgerStage2 = ledgerStage;
                                    if (z2) {
                                        obj7 = "worker.requested";
                                        z20 = r18 == true ? 1 : 0;
                                    } else {
                                        obj7 = "worker.requested";
                                        z20 = r18 == true ? 1 : 0;
                                    }
                                    if (z2) {
                                        z21 = true;
                                    } else {
                                        z21 = true;
                                    }
                                    if (z2) {
                                        z22 = zContains;
                                        z23 = r18 == true ? 1 : 0;
                                    } else {
                                        z22 = zContains;
                                        z23 = r18 == true ? 1 : 0;
                                    }
                                    if (romProfile != null) {
                                        arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2));
                                        it6 = list2.iterator();
                                        while (it6.hasNext()) {
                                            arrayList3.add(((RomImage) it6.next()).name);
                                        }
                                        list3 = arrayList3;
                                    }
                                    if (list3 == null) {
                                        list3 = list4;
                                    }
                                    if (list3.size() <= 128) {
                                        if (list3.isEmpty()) {
                                            while (r2.hasNext()) {
                                                patternCompile = Pattern.compile("[A-Za-z0-9_]{1,64}");
                                                patternCompile.getClass();
                                                str18.getClass();
                                                if (patternCompile.matcher(str18).matches()) {
                                                }
                                            }
                                        }
                                        if (rawJobDiskFacts.isDirectory) {
                                            throw new IllegalArgumentException("Failed requirement.");
                                        }
                                        List list12 = BASE_DIAGNOSTIC_MARKER_NAMES;
                                        arrayList2 = new ArrayList();
                                        workerObservation5 = workerObservation5;
                                        ledgerStage2 = ledgerStage2;
                                        while (r11.hasNext()) {
                                            workerObservation9 = workerObservation5;
                                            StringBuilder sb8 = new StringBuilder();
                                            sb8.append(str19);
                                            ledgerStage6 = ledgerStage2;
                                            sb8.append(".requested");
                                            CollectionsKt__MutableCollectionsKt.addAll(UnsignedKt.listOf((Object[]) new String[]{sb8.toString(), str19 + ".ok"}), arrayList2);
                                            workerObservation5 = workerObservation9;
                                            ledgerStage2 = ledgerStage6;
                                        }
                                        workerObservation9 = workerObservation5;
                                        ledgerStage6 = ledgerStage2;
                                        ArrayList arrayListPlus11 = CollectionsKt.plus((Collection) list12, (Iterable) arrayList2);
                                        if (rawJobDiskFacts.isOemContract) {
                                            list4 = OEM_DIAGNOSTIC_MARKER_NAMES;
                                        }
                                        List listDistinct8 = CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayListPlus11, (Iterable) list4));
                                        jSONObject = new JSONObject();
                                        it4 = listDistinct8.iterator();
                                        i3 = r18 == true ? 1 : 0;
                                        while (it4.hasNext()) {
                                            str8 = (String) it4.next();
                                            diskEntryMeta = (DiskEntryMeta) rawJobDiskFacts.entries.get(str8);
                                            if (diskEntryMeta == null) {
                                                i3++;
                                                it5 = it4;
                                                zEvaluateEngineCancelled = z17;
                                            } else {
                                                iOrdinal = diskEntryMeta.kind.ordinal();
                                                if (iOrdinal != 0) {
                                                    it5 = it4;
                                                    if (iOrdinal != 1) {
                                                        str9 = "other";
                                                    } else {
                                                        str9 = "symlink";
                                                    }
                                                } else {
                                                    it5 = it4;
                                                    str9 = "file";
                                                }
                                                zEvaluateEngineCancelled = z17;
                                                jSONObject = jSONObject;
                                                jSONObject.put(str8, str9 + ":" + diskEntryMeta.size + ":" + diskEntryMeta.mtimeMs);
                                            }
                                            it4 = it5;
                                            z17 = zEvaluateEngineCancelled;
                                            file2 = file2;
                                        }
                                        zEvaluateEngineCancelled = z17;
                                        file = file2;
                                        string = new JSONObject().put("scope", "local_markers_only").put("present", jSONObject).put("absentCount", i3).toString();
                                        string.getClass();
                                        bytes = string.getBytes(Charsets.UTF_8);
                                        bytes.getClass();
                                        if (bytes.length <= 8192) {
                                            throw new IllegalStateException("Check failed.");
                                        }
                                        objCreateFailure3 = string;
                                        obj8 = workerObservation9;
                                        r24 = ledgerStage6;
                                        z24 = objCreateFailure3 instanceof Result.Failure;
                                        obj9 = objCreateFailure3;
                                        if (z24) {
                                            obj9 = "{\"scope\":\"local_markers_only\",\"present\":{},\"absentCount\":0}";
                                        }
                                        String str27 = (String) obj9;
                                        if (zIsOemEngineOwned) {
                                            z25 = r18 == true ? 1 : 0;
                                        } else {
                                            z25 = r18 == true ? 1 : 0;
                                        }
                                        LedgerVerdict ledgerVerdict9 = new LedgerVerdict(file, r24, prepProgress2, z12, obj8, leaseProof2, cleanRecovery3, engineResumeComputeEngineResume, z26, z27, z25, zEvaluateEngineCancelled, z22, z19, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot, z18, map.containsKey("preflight.ok"), map.containsKey("probe.boot"), map.containsKey(obj7), map.containsKey("quarantine.requested"), map.containsKey("root.requested"), zIsRegular2, rawJobDiskFacts.sourceSlot, str3, str7, rawJobDiskFacts.writtenBootCount, bool5, r96, iIntValue, rawJobDiskFacts.statusJsonRaw, z20, z21, zEvaluateIncompleteLauncherPrepare, z23, str27);
                                        ledgerVerdict9.contextToken = new ErrorState(rawJobDiskFacts, ledgerQuery);
                                        return ledgerVerdict9;
                                    }
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                workerObservation = WorkerObservation.RUNNING_THIS_JOB;
                                r55 = workerObservation10;
                                r19 = bool2;
                                str14 = null;
                                workerObservation10 = workerObservation;
                                String str112 = ledgerQuery.currentSlot;
                                if (bool5 == null) {
                                    ?? r11 = r19;
                                    r95 = r11;
                                    r6 = r11;
                                } else {
                                    r95 = r19;
                                    r6 = bool5;
                                }
                                file = file3;
                                r18 = str14;
                                z17 = zEvaluateEngineCancelled;
                                Object obj14 = obj2;
                                z18 = z;
                                leaseProof2 = leaseProof;
                                ?? r94 = r55;
                                workerObservation5 = workerObservation10;
                                engineResumeComputeEngineResume = computeEngineResume(rawJobDiskFacts, romProfile, workerObservation5, str5, str112, r6, z17, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot3, z18, z10, z12, z210);
                                if (romProfile == null) {
                                    z19 = r18 == true ? 1 : 0;
                                } else {
                                    z19 = r18 == true ? 1 : 0;
                                }
                                list = OEM_UPDATE_STARTED_MARKERS;
                                if (list == null) {
                                    it3 = list.iterator();
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            if (str12 != null) {
                                                char[] cArr9 = new char[1];
                                                cArr9[r18 == true ? 1 : 0] = '\n';
                                                strTrimEnd = StringsKt.trimEnd(str12, cArr9);
                                                if (strTrimEnd != null) {
                                                    strSubstringAfterLast$default2 = StringsKt.substringAfterLast$default(strTrimEnd, '\n');
                                                } else {
                                                    strSubstringAfterLast$default2 = null;
                                                }
                                            } else {
                                                strSubstringAfterLast$default2 = null;
                                            }
                                            if (strSubstringAfterLast$default2 == null) {
                                                strSubstringAfterLast$default2 = "";
                                            }
                                            zContains = OEM_UPDATE_STARTED_STEPS.contains(strSubstringAfterLast$default2);
                                        } else if (rawJobDiskFacts.has((String) it3.next())) {
                                            zContains = true;
                                        }
                                    }
                                } else {
                                    it3 = list.iterator();
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            if (str12 != null) {
                                                char[] cArr10 = new char[1];
                                                cArr10[r18 == true ? 1 : 0] = '\n';
                                                strTrimEnd = StringsKt.trimEnd(str12, cArr10);
                                                if (strTrimEnd != null) {
                                                    strSubstringAfterLast$default2 = StringsKt.substringAfterLast$default(strTrimEnd, '\n');
                                                } else {
                                                    strSubstringAfterLast$default2 = null;
                                                }
                                            } else {
                                                strSubstringAfterLast$default2 = null;
                                            }
                                            if (strSubstringAfterLast$default2 == null) {
                                                strSubstringAfterLast$default2 = "";
                                            }
                                            zContains = OEM_UPDATE_STARTED_STEPS.contains(strSubstringAfterLast$default2);
                                        } else if (rawJobDiskFacts.has((String) it3.next())) {
                                            zContains = true;
                                        }
                                    }
                                }
                                file2 = file;
                                zEvaluateIncompleteLauncherPrepare = evaluateIncompleteLauncherPrepare(file2, rawJobDiskFacts, ledgerQuery.allowLauncherRecovery);
                                if (zEvaluateIncompleteLauncherPrepare) {
                                    prepProgress = PrepProgress.KEEP_LAUNCHER_INTENT_INTERRUPTED;
                                    str7 = str5;
                                    map = map2;
                                    obj6 = "users.prepared.json";
                                } else {
                                    map = map2;
                                    if (map.containsKey("users.before.json")) {
                                        obj6 = "users.prepared.json";
                                        if (map.containsKey(obj6)) {
                                        }
                                    } else {
                                        str7 = str5;
                                        obj6 = "users.prepared.json";
                                    }
                                    str7 = str5;
                                    str7 = str5;
                                    str7 = str5;
                                    str7 = str5;
                                    str7 = str5;
                                    str7 = str5;
                                    str7 = str5;
                                    str7 = str5;
                                    str7 = str5;
                                    str7 = str5;
                                    prepProgress = PrepProgress.KEEP_STAGED;
                                }
                                prepProgress2 = prepProgress;
                                if (z2) {
                                    ledgerStage = LedgerStage.COMMITTED;
                                } else {
                                    if (z17) {
                                        if (zIsRegular2) {
                                            ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                                        } else {
                                            if (engineResumeComputeEngineResume.getSupportOnly()) {
                                                r4 = r95;
                                                ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                                            } else {
                                                r4 = r95;
                                                ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                                            }
                                            r96 = r4;
                                        }
                                        ledgerStage2 = ledgerStage;
                                        if (z2) {
                                            obj7 = "worker.requested";
                                            z20 = r18 == true ? 1 : 0;
                                        } else {
                                            obj7 = "worker.requested";
                                            z20 = r18 == true ? 1 : 0;
                                        }
                                        if (z2) {
                                            z21 = true;
                                        } else {
                                            z21 = true;
                                        }
                                        if (z2) {
                                            z22 = zContains;
                                            z23 = r18 == true ? 1 : 0;
                                        } else {
                                            z22 = zContains;
                                            z23 = r18 == true ? 1 : 0;
                                        }
                                        if (romProfile != null) {
                                            arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2));
                                            it6 = list2.iterator();
                                            while (it6.hasNext()) {
                                                arrayList3.add(((RomImage) it6.next()).name);
                                            }
                                            list3 = arrayList3;
                                        }
                                        if (list3 == null) {
                                            list3 = list4;
                                        }
                                        if (list3.size() <= 128) {
                                            if (list3.isEmpty()) {
                                                while (r2.hasNext()) {
                                                    patternCompile = Pattern.compile("[A-Za-z0-9_]{1,64}");
                                                    patternCompile.getClass();
                                                    str18.getClass();
                                                    if (patternCompile.matcher(str18).matches()) {
                                                    }
                                                }
                                            }
                                            if (rawJobDiskFacts.isDirectory) {
                                                throw new IllegalArgumentException("Failed requirement.");
                                            }
                                            List list13 = BASE_DIAGNOSTIC_MARKER_NAMES;
                                            arrayList2 = new ArrayList();
                                            workerObservation5 = workerObservation5;
                                            ledgerStage2 = ledgerStage2;
                                            while (r11.hasNext()) {
                                                workerObservation9 = workerObservation5;
                                                StringBuilder sb9 = new StringBuilder();
                                                sb9.append(str19);
                                                ledgerStage6 = ledgerStage2;
                                                sb9.append(".requested");
                                                CollectionsKt__MutableCollectionsKt.addAll(UnsignedKt.listOf((Object[]) new String[]{sb9.toString(), str19 + ".ok"}), arrayList2);
                                                workerObservation5 = workerObservation9;
                                                ledgerStage2 = ledgerStage6;
                                            }
                                            workerObservation9 = workerObservation5;
                                            ledgerStage6 = ledgerStage2;
                                            ArrayList arrayListPlus12 = CollectionsKt.plus((Collection) list13, (Iterable) arrayList2);
                                            if (rawJobDiskFacts.isOemContract) {
                                                list4 = OEM_DIAGNOSTIC_MARKER_NAMES;
                                            }
                                            List listDistinct9 = CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayListPlus12, (Iterable) list4));
                                            jSONObject = new JSONObject();
                                            it4 = listDistinct9.iterator();
                                            i3 = r18 == true ? 1 : 0;
                                            while (it4.hasNext()) {
                                                str8 = (String) it4.next();
                                                diskEntryMeta = (DiskEntryMeta) rawJobDiskFacts.entries.get(str8);
                                                if (diskEntryMeta == null) {
                                                    i3++;
                                                    it5 = it4;
                                                    zEvaluateEngineCancelled = z17;
                                                } else {
                                                    iOrdinal = diskEntryMeta.kind.ordinal();
                                                    if (iOrdinal != 0) {
                                                        it5 = it4;
                                                        if (iOrdinal != 1) {
                                                            str9 = "other";
                                                        } else {
                                                            str9 = "symlink";
                                                        }
                                                    } else {
                                                        it5 = it4;
                                                        str9 = "file";
                                                    }
                                                    zEvaluateEngineCancelled = z17;
                                                    jSONObject = jSONObject;
                                                    jSONObject.put(str8, str9 + ":" + diskEntryMeta.size + ":" + diskEntryMeta.mtimeMs);
                                                }
                                                it4 = it5;
                                                z17 = zEvaluateEngineCancelled;
                                                file2 = file2;
                                            }
                                            zEvaluateEngineCancelled = z17;
                                            file = file2;
                                            string = new JSONObject().put("scope", "local_markers_only").put("present", jSONObject).put("absentCount", i3).toString();
                                            string.getClass();
                                            bytes = string.getBytes(Charsets.UTF_8);
                                            bytes.getClass();
                                            if (bytes.length <= 8192) {
                                                throw new IllegalStateException("Check failed.");
                                            }
                                            objCreateFailure3 = string;
                                            obj8 = workerObservation9;
                                            r24 = ledgerStage6;
                                            z24 = objCreateFailure3 instanceof Result.Failure;
                                            obj9 = objCreateFailure3;
                                            if (z24) {
                                                obj9 = "{\"scope\":\"local_markers_only\",\"present\":{},\"absentCount\":0}";
                                            }
                                            String str28 = (String) obj9;
                                            if (zIsOemEngineOwned) {
                                                z25 = r18 == true ? 1 : 0;
                                            } else {
                                                z25 = r18 == true ? 1 : 0;
                                            }
                                            LedgerVerdict ledgerVerdict10 = new LedgerVerdict(file, r24, prepProgress2, z12, obj8, leaseProof2, cleanRecovery3, engineResumeComputeEngineResume, z26, z27, z25, zEvaluateEngineCancelled, z22, z19, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot, z18, map.containsKey("preflight.ok"), map.containsKey("probe.boot"), map.containsKey(obj7), map.containsKey("quarantine.requested"), map.containsKey("root.requested"), zIsRegular2, rawJobDiskFacts.sourceSlot, str3, str7, rawJobDiskFacts.writtenBootCount, bool5, r96, iIntValue, rawJobDiskFacts.statusJsonRaw, z20, z21, zEvaluateIncompleteLauncherPrepare, z23, str28);
                                            ledgerVerdict10.contextToken = new ErrorState(rawJobDiskFacts, ledgerQuery);
                                            return ledgerVerdict10;
                                        }
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    ledgerStage = LedgerStage.ENGINE_CANCELLED;
                                }
                                r96 = r95;
                                ledgerStage2 = ledgerStage;
                                if (z2) {
                                    obj7 = "worker.requested";
                                    z20 = r18 == true ? 1 : 0;
                                } else {
                                    obj7 = "worker.requested";
                                    z20 = r18 == true ? 1 : 0;
                                }
                                if (z2) {
                                    z21 = true;
                                } else {
                                    z21 = true;
                                }
                                if (z2) {
                                    z22 = zContains;
                                    z23 = r18 == true ? 1 : 0;
                                } else {
                                    z22 = zContains;
                                    z23 = r18 == true ? 1 : 0;
                                }
                                if (romProfile != null) {
                                    arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2));
                                    it6 = list2.iterator();
                                    while (it6.hasNext()) {
                                        arrayList3.add(((RomImage) it6.next()).name);
                                    }
                                    list3 = arrayList3;
                                }
                                if (list3 == null) {
                                    list3 = list4;
                                }
                                if (list3.size() <= 128) {
                                    if (list3.isEmpty()) {
                                        while (r2.hasNext()) {
                                            patternCompile = Pattern.compile("[A-Za-z0-9_]{1,64}");
                                            patternCompile.getClass();
                                            str18.getClass();
                                            if (patternCompile.matcher(str18).matches()) {
                                            }
                                        }
                                    }
                                    if (rawJobDiskFacts.isDirectory) {
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    List list14 = BASE_DIAGNOSTIC_MARKER_NAMES;
                                    arrayList2 = new ArrayList();
                                    workerObservation5 = workerObservation5;
                                    ledgerStage2 = ledgerStage2;
                                    while (r11.hasNext()) {
                                        workerObservation9 = workerObservation5;
                                        StringBuilder sb10 = new StringBuilder();
                                        sb10.append(str19);
                                        ledgerStage6 = ledgerStage2;
                                        sb10.append(".requested");
                                        CollectionsKt__MutableCollectionsKt.addAll(UnsignedKt.listOf((Object[]) new String[]{sb10.toString(), str19 + ".ok"}), arrayList2);
                                        workerObservation5 = workerObservation9;
                                        ledgerStage2 = ledgerStage6;
                                    }
                                    workerObservation9 = workerObservation5;
                                    ledgerStage6 = ledgerStage2;
                                    ArrayList arrayListPlus13 = CollectionsKt.plus((Collection) list14, (Iterable) arrayList2);
                                    if (rawJobDiskFacts.isOemContract) {
                                        list4 = OEM_DIAGNOSTIC_MARKER_NAMES;
                                    }
                                    List listDistinct10 = CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayListPlus13, (Iterable) list4));
                                    jSONObject = new JSONObject();
                                    it4 = listDistinct10.iterator();
                                    i3 = r18 == true ? 1 : 0;
                                    while (it4.hasNext()) {
                                        str8 = (String) it4.next();
                                        diskEntryMeta = (DiskEntryMeta) rawJobDiskFacts.entries.get(str8);
                                        if (diskEntryMeta == null) {
                                            i3++;
                                            it5 = it4;
                                            zEvaluateEngineCancelled = z17;
                                        } else {
                                            iOrdinal = diskEntryMeta.kind.ordinal();
                                            if (iOrdinal != 0) {
                                                it5 = it4;
                                                if (iOrdinal != 1) {
                                                    str9 = "other";
                                                } else {
                                                    str9 = "symlink";
                                                }
                                            } else {
                                                it5 = it4;
                                                str9 = "file";
                                            }
                                            zEvaluateEngineCancelled = z17;
                                            jSONObject = jSONObject;
                                            jSONObject.put(str8, str9 + ":" + diskEntryMeta.size + ":" + diskEntryMeta.mtimeMs);
                                        }
                                        it4 = it5;
                                        z17 = zEvaluateEngineCancelled;
                                        file2 = file2;
                                    }
                                    zEvaluateEngineCancelled = z17;
                                    file = file2;
                                    string = new JSONObject().put("scope", "local_markers_only").put("present", jSONObject).put("absentCount", i3).toString();
                                    string.getClass();
                                    bytes = string.getBytes(Charsets.UTF_8);
                                    bytes.getClass();
                                    if (bytes.length <= 8192) {
                                        throw new IllegalStateException("Check failed.");
                                    }
                                    objCreateFailure3 = string;
                                    obj8 = workerObservation9;
                                    r24 = ledgerStage6;
                                    z24 = objCreateFailure3 instanceof Result.Failure;
                                    obj9 = objCreateFailure3;
                                    if (z24) {
                                        obj9 = "{\"scope\":\"local_markers_only\",\"present\":{},\"absentCount\":0}";
                                    }
                                    String str29 = (String) obj9;
                                    if (zIsOemEngineOwned) {
                                        z25 = r18 == true ? 1 : 0;
                                    } else {
                                        z25 = r18 == true ? 1 : 0;
                                    }
                                    LedgerVerdict ledgerVerdict11 = new LedgerVerdict(file, r24, prepProgress2, z12, obj8, leaseProof2, cleanRecovery3, engineResumeComputeEngineResume, z26, z27, z25, zEvaluateEngineCancelled, z22, z19, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot, z18, map.containsKey("preflight.ok"), map.containsKey("probe.boot"), map.containsKey(obj7), map.containsKey("quarantine.requested"), map.containsKey("root.requested"), zIsRegular2, rawJobDiskFacts.sourceSlot, str3, str7, rawJobDiskFacts.writtenBootCount, bool5, r96, iIntValue, rawJobDiskFacts.statusJsonRaw, z20, z21, zEvaluateIncompleteLauncherPrepare, z23, str29);
                                    ledgerVerdict11.contextToken = new ErrorState(rawJobDiskFacts, ledgerQuery);
                                    return ledgerVerdict11;
                                }
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            leaseProof = leaseProof3;
                            if (!rawJobDiskFacts.has((String) it.next())) {
                                leaseProof3 = leaseProof;
                            }
                        }
                    } else {
                        it = set.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                leaseProof = leaseProof3;
                                setKeySet2 = map2.keySet();
                                if (setKeySet2 instanceof Collection) {
                                    it7 = setKeySet2.iterator();
                                    while (true) {
                                        if (it7.hasNext()) {
                                            it8 = it7;
                                            if (StringsKt__StringsJVMKt.startsWith((String) it7.next(), "operation.", false)) {
                                                it7 = it8;
                                            }
                                        }
                                    }
                                } else {
                                    it7 = setKeySet2.iterator();
                                    while (true) {
                                        if (it7.hasNext()) {
                                            it8 = it7;
                                            if (StringsKt__StringsJVMKt.startsWith((String) it7.next(), "operation.", false)) {
                                                it7 = it8;
                                            }
                                        }
                                    }
                                }
                                z5 = false;
                                bool5 = boolValueOf2;
                                boolean z211 = z4;
                                str5 = strCurrentBootStamp;
                                if (map2.containsKey("ota.prepare.requested")) {
                                    z6 = true;
                                } else {
                                    z6 = true;
                                }
                                if (z5) {
                                    z7 = true;
                                } else {
                                    z7 = true;
                                }
                                str6 = rawJobDiskFacts.sourceSlot;
                                if (str6 != null) {
                                    lowerCase = str6.toLowerCase(Locale.ROOT);
                                    lowerCase.getClass();
                                } else {
                                    lowerCase = null;
                                }
                                String lowerCase4 = str11.toLowerCase(Locale.ROOT);
                                lowerCase4.getClass();
                                if (CollectionsKt.contains(ArraysKt.toSet(new String[]{"a", "b"}), lowerCase)) {
                                    z8 = true;
                                } else {
                                    z8 = true;
                                }
                                boolean z33 = z8;
                                if (CollectionsKt.contains(ArraysKt.toSet(new String[]{"a", "b"}), lowerCase)) {
                                    z9 = false;
                                } else {
                                    z9 = false;
                                }
                                if (evaluateOemPreUpdateAbort(rawJobDiskFacts)) {
                                    z10 = false;
                                } else {
                                    z10 = false;
                                }
                                if (z2) {
                                    z11 = false;
                                } else {
                                    z11 = false;
                                }
                                cleanRecovery2 = CleanRecovery.NONE;
                                if (cleanRecovery != cleanRecovery2) {
                                    if (z11) {
                                    }
                                    cleanRecovery3 = cleanRecovery2;
                                } else {
                                    cleanRecovery3 = cleanRecovery;
                                }
                                if (zDetectCrossedWriteBoundary) {
                                    z12 = false;
                                } else {
                                    z12 = false;
                                }
                                if (z2) {
                                    z13 = false;
                                } else {
                                    z13 = false;
                                }
                                if (!z28) {
                                    workerObservation = WorkerObservation.RUNNING_THIS_JOB;
                                    if (workerObservation10 == workerObservation) {
                                        if (cleanRecovery3.isRetryableAbortOrReboot()) {
                                            workerObservation = WorkerObservation.IDLE;
                                            if (workerObservation10 != workerObservation) {
                                                workerObservation = WorkerObservation.NOT_STARTED;
                                            }
                                        } else if (!z13) {
                                            workerObservation = WorkerObservation.IDLE;
                                        } else if (ledgerQuery.bridgeRetained) {
                                            r55 = workerObservation10;
                                            r19 = bool2;
                                            str14 = null;
                                        } else {
                                            JSONObject jSONObject4 = ledgerQuery.dormantSecondaryTrial;
                                            zEvaluateVivoSm31CleanRollback = evaluateVivoSm31CleanRollback(rawJobDiskFacts);
                                            if (zEvaluateVivoSm31CleanRollback) {
                                            }
                                            r57 = workerObservation10;
                                            r110 = bool2;
                                            str14 = null;
                                            workerObservation3 = WorkerObservation.NOT_STARTED;
                                            workerObservation10 = workerObservation3;
                                            r19 = r110;
                                            r55 = r57;
                                        }
                                    }
                                    String str113 = ledgerQuery.currentSlot;
                                    if (bool5 == null) {
                                        ?? r12 = r19;
                                        r95 = r12;
                                        r6 = r12;
                                    } else {
                                        r95 = r19;
                                        r6 = bool5;
                                    }
                                    file = file3;
                                    r18 = str14;
                                    z17 = zEvaluateEngineCancelled;
                                    Object obj15 = obj2;
                                    z18 = z;
                                    leaseProof2 = leaseProof;
                                    ?? r97 = r55;
                                    workerObservation5 = workerObservation10;
                                    engineResumeComputeEngineResume = computeEngineResume(rawJobDiskFacts, romProfile, workerObservation5, str5, str113, r6, z17, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot3, z18, z10, z12, z211);
                                    if (romProfile == null) {
                                        z19 = r18 == true ? 1 : 0;
                                    } else {
                                        z19 = r18 == true ? 1 : 0;
                                    }
                                    list = OEM_UPDATE_STARTED_MARKERS;
                                    if (list == null) {
                                        it3 = list.iterator();
                                        while (true) {
                                            if (!it3.hasNext()) {
                                                if (str12 != null) {
                                                    char[] cArr11 = new char[1];
                                                    cArr11[r18 == true ? 1 : 0] = '\n';
                                                    strTrimEnd = StringsKt.trimEnd(str12, cArr11);
                                                    if (strTrimEnd != null) {
                                                        strSubstringAfterLast$default2 = StringsKt.substringAfterLast$default(strTrimEnd, '\n');
                                                    } else {
                                                        strSubstringAfterLast$default2 = null;
                                                    }
                                                } else {
                                                    strSubstringAfterLast$default2 = null;
                                                }
                                                if (strSubstringAfterLast$default2 == null) {
                                                    strSubstringAfterLast$default2 = "";
                                                }
                                                zContains = OEM_UPDATE_STARTED_STEPS.contains(strSubstringAfterLast$default2);
                                            } else if (rawJobDiskFacts.has((String) it3.next())) {
                                                zContains = true;
                                            }
                                        }
                                    } else {
                                        it3 = list.iterator();
                                        while (true) {
                                            if (!it3.hasNext()) {
                                                if (str12 != null) {
                                                    char[] cArr12 = new char[1];
                                                    cArr12[r18 == true ? 1 : 0] = '\n';
                                                    strTrimEnd = StringsKt.trimEnd(str12, cArr12);
                                                    if (strTrimEnd != null) {
                                                        strSubstringAfterLast$default2 = StringsKt.substringAfterLast$default(strTrimEnd, '\n');
                                                    } else {
                                                        strSubstringAfterLast$default2 = null;
                                                    }
                                                } else {
                                                    strSubstringAfterLast$default2 = null;
                                                }
                                                if (strSubstringAfterLast$default2 == null) {
                                                    strSubstringAfterLast$default2 = "";
                                                }
                                                zContains = OEM_UPDATE_STARTED_STEPS.contains(strSubstringAfterLast$default2);
                                            } else if (rawJobDiskFacts.has((String) it3.next())) {
                                                zContains = true;
                                            }
                                        }
                                    }
                                    file2 = file;
                                    zEvaluateIncompleteLauncherPrepare = evaluateIncompleteLauncherPrepare(file2, rawJobDiskFacts, ledgerQuery.allowLauncherRecovery);
                                    if (zEvaluateIncompleteLauncherPrepare) {
                                        prepProgress = PrepProgress.KEEP_LAUNCHER_INTENT_INTERRUPTED;
                                        str7 = str5;
                                        map = map2;
                                        obj6 = "users.prepared.json";
                                    } else {
                                        map = map2;
                                        if (map.containsKey("users.before.json")) {
                                            obj6 = "users.prepared.json";
                                            if (map.containsKey(obj6)) {
                                            }
                                        } else {
                                            str7 = str5;
                                            obj6 = "users.prepared.json";
                                        }
                                        str7 = str5;
                                        str7 = str5;
                                        str7 = str5;
                                        str7 = str5;
                                        str7 = str5;
                                        str7 = str5;
                                        str7 = str5;
                                        str7 = str5;
                                        str7 = str5;
                                        str7 = str5;
                                        prepProgress = PrepProgress.KEEP_STAGED;
                                    }
                                    prepProgress2 = prepProgress;
                                    if (z2) {
                                        ledgerStage = LedgerStage.COMMITTED;
                                    } else {
                                        if (z17) {
                                            if (zIsRegular2) {
                                                ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                                            } else {
                                                if (engineResumeComputeEngineResume.getSupportOnly()) {
                                                    r4 = r95;
                                                    ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                                                } else {
                                                    r4 = r95;
                                                    ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                                                }
                                                r96 = r4;
                                            }
                                            ledgerStage2 = ledgerStage;
                                            if (z2) {
                                                obj7 = "worker.requested";
                                                z20 = r18 == true ? 1 : 0;
                                            } else {
                                                obj7 = "worker.requested";
                                                z20 = r18 == true ? 1 : 0;
                                            }
                                            if (z2) {
                                                z21 = true;
                                            } else {
                                                z21 = true;
                                            }
                                            if (z2) {
                                                z22 = zContains;
                                                z23 = r18 == true ? 1 : 0;
                                            } else {
                                                z22 = zContains;
                                                z23 = r18 == true ? 1 : 0;
                                            }
                                            if (romProfile != null) {
                                                arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2));
                                                it6 = list2.iterator();
                                                while (it6.hasNext()) {
                                                    arrayList3.add(((RomImage) it6.next()).name);
                                                }
                                                list3 = arrayList3;
                                            }
                                            if (list3 == null) {
                                                list3 = list4;
                                            }
                                            if (list3.size() <= 128) {
                                                if (list3.isEmpty()) {
                                                    while (r2.hasNext()) {
                                                        patternCompile = Pattern.compile("[A-Za-z0-9_]{1,64}");
                                                        patternCompile.getClass();
                                                        str18.getClass();
                                                        if (patternCompile.matcher(str18).matches()) {
                                                        }
                                                    }
                                                }
                                                if (rawJobDiskFacts.isDirectory) {
                                                    throw new IllegalArgumentException("Failed requirement.");
                                                }
                                                List list15 = BASE_DIAGNOSTIC_MARKER_NAMES;
                                                arrayList2 = new ArrayList();
                                                workerObservation5 = workerObservation5;
                                                ledgerStage2 = ledgerStage2;
                                                while (r11.hasNext()) {
                                                    workerObservation9 = workerObservation5;
                                                    StringBuilder sb11 = new StringBuilder();
                                                    sb11.append(str19);
                                                    ledgerStage6 = ledgerStage2;
                                                    sb11.append(".requested");
                                                    CollectionsKt__MutableCollectionsKt.addAll(UnsignedKt.listOf((Object[]) new String[]{sb11.toString(), str19 + ".ok"}), arrayList2);
                                                    workerObservation5 = workerObservation9;
                                                    ledgerStage2 = ledgerStage6;
                                                }
                                                workerObservation9 = workerObservation5;
                                                ledgerStage6 = ledgerStage2;
                                                ArrayList arrayListPlus14 = CollectionsKt.plus((Collection) list15, (Iterable) arrayList2);
                                                if (rawJobDiskFacts.isOemContract) {
                                                    list4 = OEM_DIAGNOSTIC_MARKER_NAMES;
                                                }
                                                List listDistinct11 = CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayListPlus14, (Iterable) list4));
                                                jSONObject = new JSONObject();
                                                it4 = listDistinct11.iterator();
                                                i3 = r18 == true ? 1 : 0;
                                                while (it4.hasNext()) {
                                                    str8 = (String) it4.next();
                                                    diskEntryMeta = (DiskEntryMeta) rawJobDiskFacts.entries.get(str8);
                                                    if (diskEntryMeta == null) {
                                                        i3++;
                                                        it5 = it4;
                                                        zEvaluateEngineCancelled = z17;
                                                    } else {
                                                        iOrdinal = diskEntryMeta.kind.ordinal();
                                                        if (iOrdinal != 0) {
                                                            it5 = it4;
                                                            if (iOrdinal != 1) {
                                                                str9 = "other";
                                                            } else {
                                                                str9 = "symlink";
                                                            }
                                                        } else {
                                                            it5 = it4;
                                                            str9 = "file";
                                                        }
                                                        zEvaluateEngineCancelled = z17;
                                                        jSONObject = jSONObject;
                                                        jSONObject.put(str8, str9 + ":" + diskEntryMeta.size + ":" + diskEntryMeta.mtimeMs);
                                                    }
                                                    it4 = it5;
                                                    z17 = zEvaluateEngineCancelled;
                                                    file2 = file2;
                                                }
                                                zEvaluateEngineCancelled = z17;
                                                file = file2;
                                                string = new JSONObject().put("scope", "local_markers_only").put("present", jSONObject).put("absentCount", i3).toString();
                                                string.getClass();
                                                bytes = string.getBytes(Charsets.UTF_8);
                                                bytes.getClass();
                                                if (bytes.length <= 8192) {
                                                    throw new IllegalStateException("Check failed.");
                                                }
                                                objCreateFailure3 = string;
                                                obj8 = workerObservation9;
                                                r24 = ledgerStage6;
                                                z24 = objCreateFailure3 instanceof Result.Failure;
                                                obj9 = objCreateFailure3;
                                                if (z24) {
                                                    obj9 = "{\"scope\":\"local_markers_only\",\"present\":{},\"absentCount\":0}";
                                                }
                                                String str210 = (String) obj9;
                                                if (zIsOemEngineOwned) {
                                                    z25 = r18 == true ? 1 : 0;
                                                } else {
                                                    z25 = r18 == true ? 1 : 0;
                                                }
                                                LedgerVerdict ledgerVerdict12 = new LedgerVerdict(file, r24, prepProgress2, z12, obj8, leaseProof2, cleanRecovery3, engineResumeComputeEngineResume, z26, z27, z25, zEvaluateEngineCancelled, z22, z19, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot, z18, map.containsKey("preflight.ok"), map.containsKey("probe.boot"), map.containsKey(obj7), map.containsKey("quarantine.requested"), map.containsKey("root.requested"), zIsRegular2, rawJobDiskFacts.sourceSlot, str3, str7, rawJobDiskFacts.writtenBootCount, bool5, r96, iIntValue, rawJobDiskFacts.statusJsonRaw, z20, z21, zEvaluateIncompleteLauncherPrepare, z23, str210);
                                                ledgerVerdict12.contextToken = new ErrorState(rawJobDiskFacts, ledgerQuery);
                                                return ledgerVerdict12;
                                            }
                                            throw new IllegalArgumentException("Failed requirement.");
                                        }
                                        ledgerStage = LedgerStage.ENGINE_CANCELLED;
                                    }
                                    r96 = r95;
                                    ledgerStage2 = ledgerStage;
                                    if (z2) {
                                        obj7 = "worker.requested";
                                        z20 = r18 == true ? 1 : 0;
                                    } else {
                                        obj7 = "worker.requested";
                                        z20 = r18 == true ? 1 : 0;
                                    }
                                    if (z2) {
                                        z21 = true;
                                    } else {
                                        z21 = true;
                                    }
                                    if (z2) {
                                        z22 = zContains;
                                        z23 = r18 == true ? 1 : 0;
                                    } else {
                                        z22 = zContains;
                                        z23 = r18 == true ? 1 : 0;
                                    }
                                    if (romProfile != null) {
                                        arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2));
                                        it6 = list2.iterator();
                                        while (it6.hasNext()) {
                                            arrayList3.add(((RomImage) it6.next()).name);
                                        }
                                        list3 = arrayList3;
                                    }
                                    if (list3 == null) {
                                        list3 = list4;
                                    }
                                    if (list3.size() <= 128) {
                                        if (list3.isEmpty()) {
                                            while (r2.hasNext()) {
                                                patternCompile = Pattern.compile("[A-Za-z0-9_]{1,64}");
                                                patternCompile.getClass();
                                                str18.getClass();
                                                if (patternCompile.matcher(str18).matches()) {
                                                }
                                            }
                                        }
                                        if (rawJobDiskFacts.isDirectory) {
                                            throw new IllegalArgumentException("Failed requirement.");
                                        }
                                        List list16 = BASE_DIAGNOSTIC_MARKER_NAMES;
                                        arrayList2 = new ArrayList();
                                        workerObservation5 = workerObservation5;
                                        ledgerStage2 = ledgerStage2;
                                        while (r11.hasNext()) {
                                            workerObservation9 = workerObservation5;
                                            StringBuilder sb12 = new StringBuilder();
                                            sb12.append(str19);
                                            ledgerStage6 = ledgerStage2;
                                            sb12.append(".requested");
                                            CollectionsKt__MutableCollectionsKt.addAll(UnsignedKt.listOf((Object[]) new String[]{sb12.toString(), str19 + ".ok"}), arrayList2);
                                            workerObservation5 = workerObservation9;
                                            ledgerStage2 = ledgerStage6;
                                        }
                                        workerObservation9 = workerObservation5;
                                        ledgerStage6 = ledgerStage2;
                                        ArrayList arrayListPlus15 = CollectionsKt.plus((Collection) list16, (Iterable) arrayList2);
                                        if (rawJobDiskFacts.isOemContract) {
                                            list4 = OEM_DIAGNOSTIC_MARKER_NAMES;
                                        }
                                        List listDistinct12 = CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayListPlus15, (Iterable) list4));
                                        jSONObject = new JSONObject();
                                        it4 = listDistinct12.iterator();
                                        i3 = r18 == true ? 1 : 0;
                                        while (it4.hasNext()) {
                                            str8 = (String) it4.next();
                                            diskEntryMeta = (DiskEntryMeta) rawJobDiskFacts.entries.get(str8);
                                            if (diskEntryMeta == null) {
                                                i3++;
                                                it5 = it4;
                                                zEvaluateEngineCancelled = z17;
                                            } else {
                                                iOrdinal = diskEntryMeta.kind.ordinal();
                                                if (iOrdinal != 0) {
                                                    it5 = it4;
                                                    if (iOrdinal != 1) {
                                                        str9 = "other";
                                                    } else {
                                                        str9 = "symlink";
                                                    }
                                                } else {
                                                    it5 = it4;
                                                    str9 = "file";
                                                }
                                                zEvaluateEngineCancelled = z17;
                                                jSONObject = jSONObject;
                                                jSONObject.put(str8, str9 + ":" + diskEntryMeta.size + ":" + diskEntryMeta.mtimeMs);
                                            }
                                            it4 = it5;
                                            z17 = zEvaluateEngineCancelled;
                                            file2 = file2;
                                        }
                                        zEvaluateEngineCancelled = z17;
                                        file = file2;
                                        string = new JSONObject().put("scope", "local_markers_only").put("present", jSONObject).put("absentCount", i3).toString();
                                        string.getClass();
                                        bytes = string.getBytes(Charsets.UTF_8);
                                        bytes.getClass();
                                        if (bytes.length <= 8192) {
                                            throw new IllegalStateException("Check failed.");
                                        }
                                        objCreateFailure3 = string;
                                        obj8 = workerObservation9;
                                        r24 = ledgerStage6;
                                        z24 = objCreateFailure3 instanceof Result.Failure;
                                        obj9 = objCreateFailure3;
                                        if (z24) {
                                            obj9 = "{\"scope\":\"local_markers_only\",\"present\":{},\"absentCount\":0}";
                                        }
                                        String str211 = (String) obj9;
                                        if (zIsOemEngineOwned) {
                                            z25 = r18 == true ? 1 : 0;
                                        } else {
                                            z25 = r18 == true ? 1 : 0;
                                        }
                                        LedgerVerdict ledgerVerdict13 = new LedgerVerdict(file, r24, prepProgress2, z12, obj8, leaseProof2, cleanRecovery3, engineResumeComputeEngineResume, z26, z27, z25, zEvaluateEngineCancelled, z22, z19, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot, z18, map.containsKey("preflight.ok"), map.containsKey("probe.boot"), map.containsKey(obj7), map.containsKey("quarantine.requested"), map.containsKey("root.requested"), zIsRegular2, rawJobDiskFacts.sourceSlot, str3, str7, rawJobDiskFacts.writtenBootCount, bool5, r96, iIntValue, rawJobDiskFacts.statusJsonRaw, z20, z21, zEvaluateIncompleteLauncherPrepare, z23, str211);
                                        ledgerVerdict13.contextToken = new ErrorState(rawJobDiskFacts, ledgerQuery);
                                        return ledgerVerdict13;
                                    }
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                workerObservation = WorkerObservation.RUNNING_THIS_JOB;
                                r55 = workerObservation10;
                                r19 = bool2;
                                str14 = null;
                                workerObservation10 = workerObservation;
                                String str114 = ledgerQuery.currentSlot;
                                if (bool5 == null) {
                                    ?? r13 = r19;
                                    r95 = r13;
                                    r6 = r13;
                                } else {
                                    r95 = r19;
                                    r6 = bool5;
                                }
                                file = file3;
                                r18 = str14;
                                z17 = zEvaluateEngineCancelled;
                                Object obj16 = obj2;
                                z18 = z;
                                leaseProof2 = leaseProof;
                                ?? r98 = r55;
                                workerObservation5 = workerObservation10;
                                engineResumeComputeEngineResume = computeEngineResume(rawJobDiskFacts, romProfile, workerObservation5, str5, str114, r6, z17, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot3, z18, z10, z12, z211);
                                if (romProfile == null) {
                                    z19 = r18 == true ? 1 : 0;
                                } else {
                                    z19 = r18 == true ? 1 : 0;
                                }
                                list = OEM_UPDATE_STARTED_MARKERS;
                                if (list == null) {
                                    it3 = list.iterator();
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            if (str12 != null) {
                                                char[] cArr13 = new char[1];
                                                cArr13[r18 == true ? 1 : 0] = '\n';
                                                strTrimEnd = StringsKt.trimEnd(str12, cArr13);
                                                if (strTrimEnd != null) {
                                                    strSubstringAfterLast$default2 = StringsKt.substringAfterLast$default(strTrimEnd, '\n');
                                                } else {
                                                    strSubstringAfterLast$default2 = null;
                                                }
                                            } else {
                                                strSubstringAfterLast$default2 = null;
                                            }
                                            if (strSubstringAfterLast$default2 == null) {
                                                strSubstringAfterLast$default2 = "";
                                            }
                                            zContains = OEM_UPDATE_STARTED_STEPS.contains(strSubstringAfterLast$default2);
                                        } else if (rawJobDiskFacts.has((String) it3.next())) {
                                            zContains = true;
                                        }
                                    }
                                } else {
                                    it3 = list.iterator();
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            if (str12 != null) {
                                                char[] cArr14 = new char[1];
                                                cArr14[r18 == true ? 1 : 0] = '\n';
                                                strTrimEnd = StringsKt.trimEnd(str12, cArr14);
                                                if (strTrimEnd != null) {
                                                    strSubstringAfterLast$default2 = StringsKt.substringAfterLast$default(strTrimEnd, '\n');
                                                } else {
                                                    strSubstringAfterLast$default2 = null;
                                                }
                                            } else {
                                                strSubstringAfterLast$default2 = null;
                                            }
                                            if (strSubstringAfterLast$default2 == null) {
                                                strSubstringAfterLast$default2 = "";
                                            }
                                            zContains = OEM_UPDATE_STARTED_STEPS.contains(strSubstringAfterLast$default2);
                                        } else if (rawJobDiskFacts.has((String) it3.next())) {
                                            zContains = true;
                                        }
                                    }
                                }
                                file2 = file;
                                zEvaluateIncompleteLauncherPrepare = evaluateIncompleteLauncherPrepare(file2, rawJobDiskFacts, ledgerQuery.allowLauncherRecovery);
                                if (zEvaluateIncompleteLauncherPrepare) {
                                    prepProgress = PrepProgress.KEEP_LAUNCHER_INTENT_INTERRUPTED;
                                    str7 = str5;
                                    map = map2;
                                    obj6 = "users.prepared.json";
                                } else {
                                    map = map2;
                                    if (map.containsKey("users.before.json")) {
                                        obj6 = "users.prepared.json";
                                        if (map.containsKey(obj6)) {
                                        }
                                    } else {
                                        str7 = str5;
                                        obj6 = "users.prepared.json";
                                    }
                                    str7 = str5;
                                    str7 = str5;
                                    str7 = str5;
                                    str7 = str5;
                                    str7 = str5;
                                    str7 = str5;
                                    str7 = str5;
                                    str7 = str5;
                                    str7 = str5;
                                    str7 = str5;
                                    prepProgress = PrepProgress.KEEP_STAGED;
                                }
                                prepProgress2 = prepProgress;
                                if (z2) {
                                    ledgerStage = LedgerStage.COMMITTED;
                                } else {
                                    if (z17) {
                                        if (zIsRegular2) {
                                            ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                                        } else {
                                            if (engineResumeComputeEngineResume.getSupportOnly()) {
                                                r4 = r95;
                                                ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                                            } else {
                                                r4 = r95;
                                                ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                                            }
                                            r96 = r4;
                                        }
                                        ledgerStage2 = ledgerStage;
                                        if (z2) {
                                            obj7 = "worker.requested";
                                            z20 = r18 == true ? 1 : 0;
                                        } else {
                                            obj7 = "worker.requested";
                                            z20 = r18 == true ? 1 : 0;
                                        }
                                        if (z2) {
                                            z21 = true;
                                        } else {
                                            z21 = true;
                                        }
                                        if (z2) {
                                            z22 = zContains;
                                            z23 = r18 == true ? 1 : 0;
                                        } else {
                                            z22 = zContains;
                                            z23 = r18 == true ? 1 : 0;
                                        }
                                        if (romProfile != null) {
                                            arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2));
                                            it6 = list2.iterator();
                                            while (it6.hasNext()) {
                                                arrayList3.add(((RomImage) it6.next()).name);
                                            }
                                            list3 = arrayList3;
                                        }
                                        if (list3 == null) {
                                            list3 = list4;
                                        }
                                        if (list3.size() <= 128) {
                                            if (list3.isEmpty()) {
                                                while (r2.hasNext()) {
                                                    patternCompile = Pattern.compile("[A-Za-z0-9_]{1,64}");
                                                    patternCompile.getClass();
                                                    str18.getClass();
                                                    if (patternCompile.matcher(str18).matches()) {
                                                    }
                                                }
                                            }
                                            if (rawJobDiskFacts.isDirectory) {
                                                throw new IllegalArgumentException("Failed requirement.");
                                            }
                                            List list17 = BASE_DIAGNOSTIC_MARKER_NAMES;
                                            arrayList2 = new ArrayList();
                                            workerObservation5 = workerObservation5;
                                            ledgerStage2 = ledgerStage2;
                                            while (r11.hasNext()) {
                                                workerObservation9 = workerObservation5;
                                                StringBuilder sb13 = new StringBuilder();
                                                sb13.append(str19);
                                                ledgerStage6 = ledgerStage2;
                                                sb13.append(".requested");
                                                CollectionsKt__MutableCollectionsKt.addAll(UnsignedKt.listOf((Object[]) new String[]{sb13.toString(), str19 + ".ok"}), arrayList2);
                                                workerObservation5 = workerObservation9;
                                                ledgerStage2 = ledgerStage6;
                                            }
                                            workerObservation9 = workerObservation5;
                                            ledgerStage6 = ledgerStage2;
                                            ArrayList arrayListPlus16 = CollectionsKt.plus((Collection) list17, (Iterable) arrayList2);
                                            if (rawJobDiskFacts.isOemContract) {
                                                list4 = OEM_DIAGNOSTIC_MARKER_NAMES;
                                            }
                                            List listDistinct13 = CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayListPlus16, (Iterable) list4));
                                            jSONObject = new JSONObject();
                                            it4 = listDistinct13.iterator();
                                            i3 = r18 == true ? 1 : 0;
                                            while (it4.hasNext()) {
                                                str8 = (String) it4.next();
                                                diskEntryMeta = (DiskEntryMeta) rawJobDiskFacts.entries.get(str8);
                                                if (diskEntryMeta == null) {
                                                    i3++;
                                                    it5 = it4;
                                                    zEvaluateEngineCancelled = z17;
                                                } else {
                                                    iOrdinal = diskEntryMeta.kind.ordinal();
                                                    if (iOrdinal != 0) {
                                                        it5 = it4;
                                                        if (iOrdinal != 1) {
                                                            str9 = "other";
                                                        } else {
                                                            str9 = "symlink";
                                                        }
                                                    } else {
                                                        it5 = it4;
                                                        str9 = "file";
                                                    }
                                                    zEvaluateEngineCancelled = z17;
                                                    jSONObject = jSONObject;
                                                    jSONObject.put(str8, str9 + ":" + diskEntryMeta.size + ":" + diskEntryMeta.mtimeMs);
                                                }
                                                it4 = it5;
                                                z17 = zEvaluateEngineCancelled;
                                                file2 = file2;
                                            }
                                            zEvaluateEngineCancelled = z17;
                                            file = file2;
                                            string = new JSONObject().put("scope", "local_markers_only").put("present", jSONObject).put("absentCount", i3).toString();
                                            string.getClass();
                                            bytes = string.getBytes(Charsets.UTF_8);
                                            bytes.getClass();
                                            if (bytes.length <= 8192) {
                                                throw new IllegalStateException("Check failed.");
                                            }
                                            objCreateFailure3 = string;
                                            obj8 = workerObservation9;
                                            r24 = ledgerStage6;
                                            z24 = objCreateFailure3 instanceof Result.Failure;
                                            obj9 = objCreateFailure3;
                                            if (z24) {
                                                obj9 = "{\"scope\":\"local_markers_only\",\"present\":{},\"absentCount\":0}";
                                            }
                                            String str212 = (String) obj9;
                                            if (zIsOemEngineOwned) {
                                                z25 = r18 == true ? 1 : 0;
                                            } else {
                                                z25 = r18 == true ? 1 : 0;
                                            }
                                            LedgerVerdict ledgerVerdict14 = new LedgerVerdict(file, r24, prepProgress2, z12, obj8, leaseProof2, cleanRecovery3, engineResumeComputeEngineResume, z26, z27, z25, zEvaluateEngineCancelled, z22, z19, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot, z18, map.containsKey("preflight.ok"), map.containsKey("probe.boot"), map.containsKey(obj7), map.containsKey("quarantine.requested"), map.containsKey("root.requested"), zIsRegular2, rawJobDiskFacts.sourceSlot, str3, str7, rawJobDiskFacts.writtenBootCount, bool5, r96, iIntValue, rawJobDiskFacts.statusJsonRaw, z20, z21, zEvaluateIncompleteLauncherPrepare, z23, str212);
                                            ledgerVerdict14.contextToken = new ErrorState(rawJobDiskFacts, ledgerQuery);
                                            return ledgerVerdict14;
                                        }
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    ledgerStage = LedgerStage.ENGINE_CANCELLED;
                                }
                                r96 = r95;
                                ledgerStage2 = ledgerStage;
                                if (z2) {
                                    obj7 = "worker.requested";
                                    z20 = r18 == true ? 1 : 0;
                                } else {
                                    obj7 = "worker.requested";
                                    z20 = r18 == true ? 1 : 0;
                                }
                                if (z2) {
                                    z21 = true;
                                } else {
                                    z21 = true;
                                }
                                if (z2) {
                                    z22 = zContains;
                                    z23 = r18 == true ? 1 : 0;
                                } else {
                                    z22 = zContains;
                                    z23 = r18 == true ? 1 : 0;
                                }
                                if (romProfile != null) {
                                    arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2));
                                    it6 = list2.iterator();
                                    while (it6.hasNext()) {
                                        arrayList3.add(((RomImage) it6.next()).name);
                                    }
                                    list3 = arrayList3;
                                }
                                if (list3 == null) {
                                    list3 = list4;
                                }
                                if (list3.size() <= 128) {
                                    if (list3.isEmpty()) {
                                        while (r2.hasNext()) {
                                            patternCompile = Pattern.compile("[A-Za-z0-9_]{1,64}");
                                            patternCompile.getClass();
                                            str18.getClass();
                                            if (patternCompile.matcher(str18).matches()) {
                                            }
                                        }
                                    }
                                    if (rawJobDiskFacts.isDirectory) {
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    List list18 = BASE_DIAGNOSTIC_MARKER_NAMES;
                                    arrayList2 = new ArrayList();
                                    workerObservation5 = workerObservation5;
                                    ledgerStage2 = ledgerStage2;
                                    while (r11.hasNext()) {
                                        workerObservation9 = workerObservation5;
                                        StringBuilder sb14 = new StringBuilder();
                                        sb14.append(str19);
                                        ledgerStage6 = ledgerStage2;
                                        sb14.append(".requested");
                                        CollectionsKt__MutableCollectionsKt.addAll(UnsignedKt.listOf((Object[]) new String[]{sb14.toString(), str19 + ".ok"}), arrayList2);
                                        workerObservation5 = workerObservation9;
                                        ledgerStage2 = ledgerStage6;
                                    }
                                    workerObservation9 = workerObservation5;
                                    ledgerStage6 = ledgerStage2;
                                    ArrayList arrayListPlus17 = CollectionsKt.plus((Collection) list18, (Iterable) arrayList2);
                                    if (rawJobDiskFacts.isOemContract) {
                                        list4 = OEM_DIAGNOSTIC_MARKER_NAMES;
                                    }
                                    List listDistinct14 = CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayListPlus17, (Iterable) list4));
                                    jSONObject = new JSONObject();
                                    it4 = listDistinct14.iterator();
                                    i3 = r18 == true ? 1 : 0;
                                    while (it4.hasNext()) {
                                        str8 = (String) it4.next();
                                        diskEntryMeta = (DiskEntryMeta) rawJobDiskFacts.entries.get(str8);
                                        if (diskEntryMeta == null) {
                                            i3++;
                                            it5 = it4;
                                            zEvaluateEngineCancelled = z17;
                                        } else {
                                            iOrdinal = diskEntryMeta.kind.ordinal();
                                            if (iOrdinal != 0) {
                                                it5 = it4;
                                                if (iOrdinal != 1) {
                                                    str9 = "other";
                                                } else {
                                                    str9 = "symlink";
                                                }
                                            } else {
                                                it5 = it4;
                                                str9 = "file";
                                            }
                                            zEvaluateEngineCancelled = z17;
                                            jSONObject = jSONObject;
                                            jSONObject.put(str8, str9 + ":" + diskEntryMeta.size + ":" + diskEntryMeta.mtimeMs);
                                        }
                                        it4 = it5;
                                        z17 = zEvaluateEngineCancelled;
                                        file2 = file2;
                                    }
                                    zEvaluateEngineCancelled = z17;
                                    file = file2;
                                    string = new JSONObject().put("scope", "local_markers_only").put("present", jSONObject).put("absentCount", i3).toString();
                                    string.getClass();
                                    bytes = string.getBytes(Charsets.UTF_8);
                                    bytes.getClass();
                                    if (bytes.length <= 8192) {
                                        throw new IllegalStateException("Check failed.");
                                    }
                                    objCreateFailure3 = string;
                                    obj8 = workerObservation9;
                                    r24 = ledgerStage6;
                                    z24 = objCreateFailure3 instanceof Result.Failure;
                                    obj9 = objCreateFailure3;
                                    if (z24) {
                                        obj9 = "{\"scope\":\"local_markers_only\",\"present\":{},\"absentCount\":0}";
                                    }
                                    String str213 = (String) obj9;
                                    if (zIsOemEngineOwned) {
                                        z25 = r18 == true ? 1 : 0;
                                    } else {
                                        z25 = r18 == true ? 1 : 0;
                                    }
                                    LedgerVerdict ledgerVerdict15 = new LedgerVerdict(file, r24, prepProgress2, z12, obj8, leaseProof2, cleanRecovery3, engineResumeComputeEngineResume, z26, z27, z25, zEvaluateEngineCancelled, z22, z19, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot, z18, map.containsKey("preflight.ok"), map.containsKey("probe.boot"), map.containsKey(obj7), map.containsKey("quarantine.requested"), map.containsKey("root.requested"), zIsRegular2, rawJobDiskFacts.sourceSlot, str3, str7, rawJobDiskFacts.writtenBootCount, bool5, r96, iIntValue, rawJobDiskFacts.statusJsonRaw, z20, z21, zEvaluateIncompleteLauncherPrepare, z23, str213);
                                    ledgerVerdict15.contextToken = new ErrorState(rawJobDiskFacts, ledgerQuery);
                                    return ledgerVerdict15;
                                }
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            leaseProof = leaseProof3;
                            if (!rawJobDiskFacts.has((String) it.next())) {
                                leaseProof3 = leaseProof;
                            }
                        }
                    }
                    z5 = true;
                    bool5 = boolValueOf2;
                    boolean z212 = z4;
                    str5 = strCurrentBootStamp;
                    if (map2.containsKey("ota.prepare.requested")) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (z5) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    str6 = rawJobDiskFacts.sourceSlot;
                    if (str6 != null) {
                        lowerCase = str6.toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                    } else {
                        lowerCase = null;
                    }
                    String lowerCase5 = str11.toLowerCase(Locale.ROOT);
                    lowerCase5.getClass();
                    if (CollectionsKt.contains(ArraysKt.toSet(new String[]{"a", "b"}), lowerCase)) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    boolean z34 = z8;
                    if (CollectionsKt.contains(ArraysKt.toSet(new String[]{"a", "b"}), lowerCase)) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                    if (evaluateOemPreUpdateAbort(rawJobDiskFacts)) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    if (z2) {
                        z11 = false;
                    } else {
                        z11 = false;
                    }
                    cleanRecovery2 = CleanRecovery.NONE;
                    if (cleanRecovery != cleanRecovery2) {
                        if (z11) {
                        }
                        cleanRecovery3 = cleanRecovery2;
                    } else {
                        cleanRecovery3 = cleanRecovery;
                    }
                    if (zDetectCrossedWriteBoundary) {
                        z12 = false;
                    } else {
                        z12 = false;
                    }
                    if (z2) {
                        z13 = false;
                    } else {
                        z13 = false;
                    }
                    if (!z28) {
                        workerObservation = WorkerObservation.RUNNING_THIS_JOB;
                        if (workerObservation10 == workerObservation) {
                            if (cleanRecovery3.isRetryableAbortOrReboot()) {
                                workerObservation = WorkerObservation.IDLE;
                                if (workerObservation10 != workerObservation) {
                                    workerObservation = WorkerObservation.NOT_STARTED;
                                }
                            } else if (!z13) {
                                workerObservation = WorkerObservation.IDLE;
                            } else if (ledgerQuery.bridgeRetained) {
                                r55 = workerObservation10;
                                r19 = bool2;
                                str14 = null;
                            } else {
                                JSONObject jSONObject5 = ledgerQuery.dormantSecondaryTrial;
                                zEvaluateVivoSm31CleanRollback = evaluateVivoSm31CleanRollback(rawJobDiskFacts);
                                if (zEvaluateVivoSm31CleanRollback) {
                                }
                                r57 = workerObservation10;
                                r110 = bool2;
                                str14 = null;
                                workerObservation3 = WorkerObservation.NOT_STARTED;
                                workerObservation10 = workerObservation3;
                                r19 = r110;
                                r55 = r57;
                            }
                        }
                        String str115 = ledgerQuery.currentSlot;
                        if (bool5 == null) {
                            ?? r14 = r19;
                            r95 = r14;
                            r6 = r14;
                        } else {
                            r95 = r19;
                            r6 = bool5;
                        }
                        file = file3;
                        r18 = str14;
                        z17 = zEvaluateEngineCancelled;
                        Object obj17 = obj2;
                        z18 = z;
                        leaseProof2 = leaseProof;
                        ?? r99 = r55;
                        workerObservation5 = workerObservation10;
                        engineResumeComputeEngineResume = computeEngineResume(rawJobDiskFacts, romProfile, workerObservation5, str5, str115, r6, z17, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot3, z18, z10, z12, z212);
                        if (romProfile == null) {
                            z19 = r18 == true ? 1 : 0;
                        } else {
                            z19 = r18 == true ? 1 : 0;
                        }
                        list = OEM_UPDATE_STARTED_MARKERS;
                        if (list == null) {
                            it3 = list.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    if (str12 != null) {
                                        char[] cArr15 = new char[1];
                                        cArr15[r18 == true ? 1 : 0] = '\n';
                                        strTrimEnd = StringsKt.trimEnd(str12, cArr15);
                                        if (strTrimEnd != null) {
                                            strSubstringAfterLast$default2 = StringsKt.substringAfterLast$default(strTrimEnd, '\n');
                                        } else {
                                            strSubstringAfterLast$default2 = null;
                                        }
                                    } else {
                                        strSubstringAfterLast$default2 = null;
                                    }
                                    if (strSubstringAfterLast$default2 == null) {
                                        strSubstringAfterLast$default2 = "";
                                    }
                                    zContains = OEM_UPDATE_STARTED_STEPS.contains(strSubstringAfterLast$default2);
                                } else if (rawJobDiskFacts.has((String) it3.next())) {
                                    zContains = true;
                                }
                            }
                        } else {
                            it3 = list.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    if (str12 != null) {
                                        char[] cArr16 = new char[1];
                                        cArr16[r18 == true ? 1 : 0] = '\n';
                                        strTrimEnd = StringsKt.trimEnd(str12, cArr16);
                                        if (strTrimEnd != null) {
                                            strSubstringAfterLast$default2 = StringsKt.substringAfterLast$default(strTrimEnd, '\n');
                                        } else {
                                            strSubstringAfterLast$default2 = null;
                                        }
                                    } else {
                                        strSubstringAfterLast$default2 = null;
                                    }
                                    if (strSubstringAfterLast$default2 == null) {
                                        strSubstringAfterLast$default2 = "";
                                    }
                                    zContains = OEM_UPDATE_STARTED_STEPS.contains(strSubstringAfterLast$default2);
                                } else if (rawJobDiskFacts.has((String) it3.next())) {
                                    zContains = true;
                                }
                            }
                        }
                        file2 = file;
                        zEvaluateIncompleteLauncherPrepare = evaluateIncompleteLauncherPrepare(file2, rawJobDiskFacts, ledgerQuery.allowLauncherRecovery);
                        if (zEvaluateIncompleteLauncherPrepare) {
                            prepProgress = PrepProgress.KEEP_LAUNCHER_INTENT_INTERRUPTED;
                            str7 = str5;
                            map = map2;
                            obj6 = "users.prepared.json";
                        } else {
                            map = map2;
                            if (map.containsKey("users.before.json")) {
                                obj6 = "users.prepared.json";
                                if (map.containsKey(obj6)) {
                                }
                            } else {
                                str7 = str5;
                                obj6 = "users.prepared.json";
                            }
                            str7 = str5;
                            str7 = str5;
                            str7 = str5;
                            str7 = str5;
                            str7 = str5;
                            str7 = str5;
                            str7 = str5;
                            str7 = str5;
                            str7 = str5;
                            str7 = str5;
                            prepProgress = PrepProgress.KEEP_STAGED;
                        }
                        prepProgress2 = prepProgress;
                        if (z2) {
                            ledgerStage = LedgerStage.COMMITTED;
                        } else {
                            if (z17) {
                                if (zIsRegular2) {
                                    ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                                } else {
                                    if (engineResumeComputeEngineResume.getSupportOnly()) {
                                        r4 = r95;
                                        ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                                    } else {
                                        r4 = r95;
                                        ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                                    }
                                    r96 = r4;
                                }
                                ledgerStage2 = ledgerStage;
                                if (z2) {
                                    obj7 = "worker.requested";
                                    z20 = r18 == true ? 1 : 0;
                                } else {
                                    obj7 = "worker.requested";
                                    z20 = r18 == true ? 1 : 0;
                                }
                                if (z2) {
                                    z21 = true;
                                } else {
                                    z21 = true;
                                }
                                if (z2) {
                                    z22 = zContains;
                                    z23 = r18 == true ? 1 : 0;
                                } else {
                                    z22 = zContains;
                                    z23 = r18 == true ? 1 : 0;
                                }
                                if (romProfile != null) {
                                    arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2));
                                    it6 = list2.iterator();
                                    while (it6.hasNext()) {
                                        arrayList3.add(((RomImage) it6.next()).name);
                                    }
                                    list3 = arrayList3;
                                }
                                if (list3 == null) {
                                    list3 = list4;
                                }
                                if (list3.size() <= 128) {
                                    if (list3.isEmpty()) {
                                        while (r2.hasNext()) {
                                            patternCompile = Pattern.compile("[A-Za-z0-9_]{1,64}");
                                            patternCompile.getClass();
                                            str18.getClass();
                                            if (patternCompile.matcher(str18).matches()) {
                                            }
                                        }
                                    }
                                    if (rawJobDiskFacts.isDirectory) {
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    List list19 = BASE_DIAGNOSTIC_MARKER_NAMES;
                                    arrayList2 = new ArrayList();
                                    workerObservation5 = workerObservation5;
                                    ledgerStage2 = ledgerStage2;
                                    while (r11.hasNext()) {
                                        workerObservation9 = workerObservation5;
                                        StringBuilder sb15 = new StringBuilder();
                                        sb15.append(str19);
                                        ledgerStage6 = ledgerStage2;
                                        sb15.append(".requested");
                                        CollectionsKt__MutableCollectionsKt.addAll(UnsignedKt.listOf((Object[]) new String[]{sb15.toString(), str19 + ".ok"}), arrayList2);
                                        workerObservation5 = workerObservation9;
                                        ledgerStage2 = ledgerStage6;
                                    }
                                    workerObservation9 = workerObservation5;
                                    ledgerStage6 = ledgerStage2;
                                    ArrayList arrayListPlus18 = CollectionsKt.plus((Collection) list19, (Iterable) arrayList2);
                                    if (rawJobDiskFacts.isOemContract) {
                                        list4 = OEM_DIAGNOSTIC_MARKER_NAMES;
                                    }
                                    List listDistinct15 = CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayListPlus18, (Iterable) list4));
                                    jSONObject = new JSONObject();
                                    it4 = listDistinct15.iterator();
                                    i3 = r18 == true ? 1 : 0;
                                    while (it4.hasNext()) {
                                        str8 = (String) it4.next();
                                        diskEntryMeta = (DiskEntryMeta) rawJobDiskFacts.entries.get(str8);
                                        if (diskEntryMeta == null) {
                                            i3++;
                                            it5 = it4;
                                            zEvaluateEngineCancelled = z17;
                                        } else {
                                            iOrdinal = diskEntryMeta.kind.ordinal();
                                            if (iOrdinal != 0) {
                                                it5 = it4;
                                                if (iOrdinal != 1) {
                                                    str9 = "other";
                                                } else {
                                                    str9 = "symlink";
                                                }
                                            } else {
                                                it5 = it4;
                                                str9 = "file";
                                            }
                                            zEvaluateEngineCancelled = z17;
                                            jSONObject = jSONObject;
                                            jSONObject.put(str8, str9 + ":" + diskEntryMeta.size + ":" + diskEntryMeta.mtimeMs);
                                        }
                                        it4 = it5;
                                        z17 = zEvaluateEngineCancelled;
                                        file2 = file2;
                                    }
                                    zEvaluateEngineCancelled = z17;
                                    file = file2;
                                    string = new JSONObject().put("scope", "local_markers_only").put("present", jSONObject).put("absentCount", i3).toString();
                                    string.getClass();
                                    bytes = string.getBytes(Charsets.UTF_8);
                                    bytes.getClass();
                                    if (bytes.length <= 8192) {
                                        throw new IllegalStateException("Check failed.");
                                    }
                                    objCreateFailure3 = string;
                                    obj8 = workerObservation9;
                                    r24 = ledgerStage6;
                                    z24 = objCreateFailure3 instanceof Result.Failure;
                                    obj9 = objCreateFailure3;
                                    if (z24) {
                                        obj9 = "{\"scope\":\"local_markers_only\",\"present\":{},\"absentCount\":0}";
                                    }
                                    String str214 = (String) obj9;
                                    if (zIsOemEngineOwned) {
                                        z25 = r18 == true ? 1 : 0;
                                    } else {
                                        z25 = r18 == true ? 1 : 0;
                                    }
                                    LedgerVerdict ledgerVerdict16 = new LedgerVerdict(file, r24, prepProgress2, z12, obj8, leaseProof2, cleanRecovery3, engineResumeComputeEngineResume, z26, z27, z25, zEvaluateEngineCancelled, z22, z19, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot, z18, map.containsKey("preflight.ok"), map.containsKey("probe.boot"), map.containsKey(obj7), map.containsKey("quarantine.requested"), map.containsKey("root.requested"), zIsRegular2, rawJobDiskFacts.sourceSlot, str3, str7, rawJobDiskFacts.writtenBootCount, bool5, r96, iIntValue, rawJobDiskFacts.statusJsonRaw, z20, z21, zEvaluateIncompleteLauncherPrepare, z23, str214);
                                    ledgerVerdict16.contextToken = new ErrorState(rawJobDiskFacts, ledgerQuery);
                                    return ledgerVerdict16;
                                }
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            ledgerStage = LedgerStage.ENGINE_CANCELLED;
                        }
                        r96 = r95;
                        ledgerStage2 = ledgerStage;
                        if (z2) {
                            obj7 = "worker.requested";
                            z20 = r18 == true ? 1 : 0;
                        } else {
                            obj7 = "worker.requested";
                            z20 = r18 == true ? 1 : 0;
                        }
                        if (z2) {
                            z21 = true;
                        } else {
                            z21 = true;
                        }
                        if (z2) {
                            z22 = zContains;
                            z23 = r18 == true ? 1 : 0;
                        } else {
                            z22 = zContains;
                            z23 = r18 == true ? 1 : 0;
                        }
                        if (romProfile != null) {
                            arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2));
                            it6 = list2.iterator();
                            while (it6.hasNext()) {
                                arrayList3.add(((RomImage) it6.next()).name);
                            }
                            list3 = arrayList3;
                        }
                        if (list3 == null) {
                            list3 = list4;
                        }
                        if (list3.size() <= 128) {
                            if (list3.isEmpty()) {
                                while (r2.hasNext()) {
                                    patternCompile = Pattern.compile("[A-Za-z0-9_]{1,64}");
                                    patternCompile.getClass();
                                    str18.getClass();
                                    if (patternCompile.matcher(str18).matches()) {
                                    }
                                }
                            }
                            if (rawJobDiskFacts.isDirectory) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            List list110 = BASE_DIAGNOSTIC_MARKER_NAMES;
                            arrayList2 = new ArrayList();
                            workerObservation5 = workerObservation5;
                            ledgerStage2 = ledgerStage2;
                            while (r11.hasNext()) {
                                workerObservation9 = workerObservation5;
                                StringBuilder sb16 = new StringBuilder();
                                sb16.append(str19);
                                ledgerStage6 = ledgerStage2;
                                sb16.append(".requested");
                                CollectionsKt__MutableCollectionsKt.addAll(UnsignedKt.listOf((Object[]) new String[]{sb16.toString(), str19 + ".ok"}), arrayList2);
                                workerObservation5 = workerObservation9;
                                ledgerStage2 = ledgerStage6;
                            }
                            workerObservation9 = workerObservation5;
                            ledgerStage6 = ledgerStage2;
                            ArrayList arrayListPlus19 = CollectionsKt.plus((Collection) list110, (Iterable) arrayList2);
                            if (rawJobDiskFacts.isOemContract) {
                                list4 = OEM_DIAGNOSTIC_MARKER_NAMES;
                            }
                            List listDistinct16 = CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayListPlus19, (Iterable) list4));
                            jSONObject = new JSONObject();
                            it4 = listDistinct16.iterator();
                            i3 = r18 == true ? 1 : 0;
                            while (it4.hasNext()) {
                                str8 = (String) it4.next();
                                diskEntryMeta = (DiskEntryMeta) rawJobDiskFacts.entries.get(str8);
                                if (diskEntryMeta == null) {
                                    i3++;
                                    it5 = it4;
                                    zEvaluateEngineCancelled = z17;
                                } else {
                                    iOrdinal = diskEntryMeta.kind.ordinal();
                                    if (iOrdinal != 0) {
                                        it5 = it4;
                                        if (iOrdinal != 1) {
                                            str9 = "other";
                                        } else {
                                            str9 = "symlink";
                                        }
                                    } else {
                                        it5 = it4;
                                        str9 = "file";
                                    }
                                    zEvaluateEngineCancelled = z17;
                                    jSONObject = jSONObject;
                                    jSONObject.put(str8, str9 + ":" + diskEntryMeta.size + ":" + diskEntryMeta.mtimeMs);
                                }
                                it4 = it5;
                                z17 = zEvaluateEngineCancelled;
                                file2 = file2;
                            }
                            zEvaluateEngineCancelled = z17;
                            file = file2;
                            string = new JSONObject().put("scope", "local_markers_only").put("present", jSONObject).put("absentCount", i3).toString();
                            string.getClass();
                            bytes = string.getBytes(Charsets.UTF_8);
                            bytes.getClass();
                            if (bytes.length <= 8192) {
                                throw new IllegalStateException("Check failed.");
                            }
                            objCreateFailure3 = string;
                            obj8 = workerObservation9;
                            r24 = ledgerStage6;
                            z24 = objCreateFailure3 instanceof Result.Failure;
                            obj9 = objCreateFailure3;
                            if (z24) {
                                obj9 = "{\"scope\":\"local_markers_only\",\"present\":{},\"absentCount\":0}";
                            }
                            String str215 = (String) obj9;
                            if (zIsOemEngineOwned) {
                                z25 = r18 == true ? 1 : 0;
                            } else {
                                z25 = r18 == true ? 1 : 0;
                            }
                            LedgerVerdict ledgerVerdict17 = new LedgerVerdict(file, r24, prepProgress2, z12, obj8, leaseProof2, cleanRecovery3, engineResumeComputeEngineResume, z26, z27, z25, zEvaluateEngineCancelled, z22, z19, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot, z18, map.containsKey("preflight.ok"), map.containsKey("probe.boot"), map.containsKey(obj7), map.containsKey("quarantine.requested"), map.containsKey("root.requested"), zIsRegular2, rawJobDiskFacts.sourceSlot, str3, str7, rawJobDiskFacts.writtenBootCount, bool5, r96, iIntValue, rawJobDiskFacts.statusJsonRaw, z20, z21, zEvaluateIncompleteLauncherPrepare, z23, str215);
                            ledgerVerdict17.contextToken = new ErrorState(rawJobDiskFacts, ledgerQuery);
                            return ledgerVerdict17;
                        }
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    workerObservation = WorkerObservation.RUNNING_THIS_JOB;
                    r55 = workerObservation10;
                    r19 = bool2;
                    str14 = null;
                    workerObservation10 = workerObservation;
                    String str116 = ledgerQuery.currentSlot;
                    if (bool5 == null) {
                        ?? r15 = r19;
                        r95 = r15;
                        r6 = r15;
                    } else {
                        r95 = r19;
                        r6 = bool5;
                    }
                    file = file3;
                    r18 = str14;
                    z17 = zEvaluateEngineCancelled;
                    Object obj18 = obj2;
                    z18 = z;
                    leaseProof2 = leaseProof;
                    ?? r910 = r55;
                    workerObservation5 = workerObservation10;
                    engineResumeComputeEngineResume = computeEngineResume(rawJobDiskFacts, romProfile, workerObservation5, str5, str116, r6, z17, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot3, z18, z10, z12, z212);
                    if (romProfile == null) {
                        z19 = r18 == true ? 1 : 0;
                    } else {
                        z19 = r18 == true ? 1 : 0;
                    }
                    list = OEM_UPDATE_STARTED_MARKERS;
                    if (list == null) {
                        it3 = list.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                if (str12 != null) {
                                    char[] cArr17 = new char[1];
                                    cArr17[r18 == true ? 1 : 0] = '\n';
                                    strTrimEnd = StringsKt.trimEnd(str12, cArr17);
                                    if (strTrimEnd != null) {
                                        strSubstringAfterLast$default2 = StringsKt.substringAfterLast$default(strTrimEnd, '\n');
                                    } else {
                                        strSubstringAfterLast$default2 = null;
                                    }
                                } else {
                                    strSubstringAfterLast$default2 = null;
                                }
                                if (strSubstringAfterLast$default2 == null) {
                                    strSubstringAfterLast$default2 = "";
                                }
                                zContains = OEM_UPDATE_STARTED_STEPS.contains(strSubstringAfterLast$default2);
                            } else if (rawJobDiskFacts.has((String) it3.next())) {
                                zContains = true;
                            }
                        }
                    } else {
                        it3 = list.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                if (str12 != null) {
                                    char[] cArr18 = new char[1];
                                    cArr18[r18 == true ? 1 : 0] = '\n';
                                    strTrimEnd = StringsKt.trimEnd(str12, cArr18);
                                    if (strTrimEnd != null) {
                                        strSubstringAfterLast$default2 = StringsKt.substringAfterLast$default(strTrimEnd, '\n');
                                    } else {
                                        strSubstringAfterLast$default2 = null;
                                    }
                                } else {
                                    strSubstringAfterLast$default2 = null;
                                }
                                if (strSubstringAfterLast$default2 == null) {
                                    strSubstringAfterLast$default2 = "";
                                }
                                zContains = OEM_UPDATE_STARTED_STEPS.contains(strSubstringAfterLast$default2);
                            } else if (rawJobDiskFacts.has((String) it3.next())) {
                                zContains = true;
                            }
                        }
                    }
                    file2 = file;
                    zEvaluateIncompleteLauncherPrepare = evaluateIncompleteLauncherPrepare(file2, rawJobDiskFacts, ledgerQuery.allowLauncherRecovery);
                    if (zEvaluateIncompleteLauncherPrepare) {
                        prepProgress = PrepProgress.KEEP_LAUNCHER_INTENT_INTERRUPTED;
                        str7 = str5;
                        map = map2;
                        obj6 = "users.prepared.json";
                    } else {
                        map = map2;
                        if (map.containsKey("users.before.json")) {
                            obj6 = "users.prepared.json";
                            if (map.containsKey(obj6)) {
                            }
                        } else {
                            str7 = str5;
                            obj6 = "users.prepared.json";
                        }
                        str7 = str5;
                        str7 = str5;
                        str7 = str5;
                        str7 = str5;
                        str7 = str5;
                        str7 = str5;
                        str7 = str5;
                        str7 = str5;
                        str7 = str5;
                        str7 = str5;
                        prepProgress = PrepProgress.KEEP_STAGED;
                    }
                    prepProgress2 = prepProgress;
                    if (z2) {
                        ledgerStage = LedgerStage.COMMITTED;
                    } else {
                        if (z17) {
                            if (zIsRegular2) {
                                ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                            } else {
                                if (engineResumeComputeEngineResume.getSupportOnly()) {
                                    r4 = r95;
                                    ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                                } else {
                                    r4 = r95;
                                    ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                                }
                                r96 = r4;
                            }
                            ledgerStage2 = ledgerStage;
                            if (z2) {
                                obj7 = "worker.requested";
                                z20 = r18 == true ? 1 : 0;
                            } else {
                                obj7 = "worker.requested";
                                z20 = r18 == true ? 1 : 0;
                            }
                            if (z2) {
                                z21 = true;
                            } else {
                                z21 = true;
                            }
                            if (z2) {
                                z22 = zContains;
                                z23 = r18 == true ? 1 : 0;
                            } else {
                                z22 = zContains;
                                z23 = r18 == true ? 1 : 0;
                            }
                            if (romProfile != null) {
                                arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2));
                                it6 = list2.iterator();
                                while (it6.hasNext()) {
                                    arrayList3.add(((RomImage) it6.next()).name);
                                }
                                list3 = arrayList3;
                            }
                            if (list3 == null) {
                                list3 = list4;
                            }
                            if (list3.size() <= 128) {
                                if (list3.isEmpty()) {
                                    while (r2.hasNext()) {
                                        patternCompile = Pattern.compile("[A-Za-z0-9_]{1,64}");
                                        patternCompile.getClass();
                                        str18.getClass();
                                        if (patternCompile.matcher(str18).matches()) {
                                        }
                                    }
                                }
                                if (rawJobDiskFacts.isDirectory) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                List list111 = BASE_DIAGNOSTIC_MARKER_NAMES;
                                arrayList2 = new ArrayList();
                                workerObservation5 = workerObservation5;
                                ledgerStage2 = ledgerStage2;
                                while (r11.hasNext()) {
                                    workerObservation9 = workerObservation5;
                                    StringBuilder sb17 = new StringBuilder();
                                    sb17.append(str19);
                                    ledgerStage6 = ledgerStage2;
                                    sb17.append(".requested");
                                    CollectionsKt__MutableCollectionsKt.addAll(UnsignedKt.listOf((Object[]) new String[]{sb17.toString(), str19 + ".ok"}), arrayList2);
                                    workerObservation5 = workerObservation9;
                                    ledgerStage2 = ledgerStage6;
                                }
                                workerObservation9 = workerObservation5;
                                ledgerStage6 = ledgerStage2;
                                ArrayList arrayListPlus110 = CollectionsKt.plus((Collection) list111, (Iterable) arrayList2);
                                if (rawJobDiskFacts.isOemContract) {
                                    list4 = OEM_DIAGNOSTIC_MARKER_NAMES;
                                }
                                List listDistinct17 = CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayListPlus110, (Iterable) list4));
                                jSONObject = new JSONObject();
                                it4 = listDistinct17.iterator();
                                i3 = r18 == true ? 1 : 0;
                                while (it4.hasNext()) {
                                    str8 = (String) it4.next();
                                    diskEntryMeta = (DiskEntryMeta) rawJobDiskFacts.entries.get(str8);
                                    if (diskEntryMeta == null) {
                                        i3++;
                                        it5 = it4;
                                        zEvaluateEngineCancelled = z17;
                                    } else {
                                        iOrdinal = diskEntryMeta.kind.ordinal();
                                        if (iOrdinal != 0) {
                                            it5 = it4;
                                            if (iOrdinal != 1) {
                                                str9 = "other";
                                            } else {
                                                str9 = "symlink";
                                            }
                                        } else {
                                            it5 = it4;
                                            str9 = "file";
                                        }
                                        zEvaluateEngineCancelled = z17;
                                        jSONObject = jSONObject;
                                        jSONObject.put(str8, str9 + ":" + diskEntryMeta.size + ":" + diskEntryMeta.mtimeMs);
                                    }
                                    it4 = it5;
                                    z17 = zEvaluateEngineCancelled;
                                    file2 = file2;
                                }
                                zEvaluateEngineCancelled = z17;
                                file = file2;
                                string = new JSONObject().put("scope", "local_markers_only").put("present", jSONObject).put("absentCount", i3).toString();
                                string.getClass();
                                bytes = string.getBytes(Charsets.UTF_8);
                                bytes.getClass();
                                if (bytes.length <= 8192) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                objCreateFailure3 = string;
                                obj8 = workerObservation9;
                                r24 = ledgerStage6;
                                z24 = objCreateFailure3 instanceof Result.Failure;
                                obj9 = objCreateFailure3;
                                if (z24) {
                                    obj9 = "{\"scope\":\"local_markers_only\",\"present\":{},\"absentCount\":0}";
                                }
                                String str216 = (String) obj9;
                                if (zIsOemEngineOwned) {
                                    z25 = r18 == true ? 1 : 0;
                                } else {
                                    z25 = r18 == true ? 1 : 0;
                                }
                                LedgerVerdict ledgerVerdict18 = new LedgerVerdict(file, r24, prepProgress2, z12, obj8, leaseProof2, cleanRecovery3, engineResumeComputeEngineResume, z26, z27, z25, zEvaluateEngineCancelled, z22, z19, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot, z18, map.containsKey("preflight.ok"), map.containsKey("probe.boot"), map.containsKey(obj7), map.containsKey("quarantine.requested"), map.containsKey("root.requested"), zIsRegular2, rawJobDiskFacts.sourceSlot, str3, str7, rawJobDiskFacts.writtenBootCount, bool5, r96, iIntValue, rawJobDiskFacts.statusJsonRaw, z20, z21, zEvaluateIncompleteLauncherPrepare, z23, str216);
                                ledgerVerdict18.contextToken = new ErrorState(rawJobDiskFacts, ledgerQuery);
                                return ledgerVerdict18;
                            }
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        ledgerStage = LedgerStage.ENGINE_CANCELLED;
                    }
                    r96 = r95;
                    ledgerStage2 = ledgerStage;
                    if (z2) {
                        obj7 = "worker.requested";
                        z20 = r18 == true ? 1 : 0;
                    } else {
                        obj7 = "worker.requested";
                        z20 = r18 == true ? 1 : 0;
                    }
                    if (z2) {
                        z21 = true;
                    } else {
                        z21 = true;
                    }
                    if (z2) {
                        z22 = zContains;
                        z23 = r18 == true ? 1 : 0;
                    } else {
                        z22 = zContains;
                        z23 = r18 == true ? 1 : 0;
                    }
                    if (romProfile != null) {
                        arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2));
                        it6 = list2.iterator();
                        while (it6.hasNext()) {
                            arrayList3.add(((RomImage) it6.next()).name);
                        }
                        list3 = arrayList3;
                    }
                    if (list3 == null) {
                        list3 = list4;
                    }
                    if (list3.size() <= 128) {
                        if (list3.isEmpty()) {
                            while (r2.hasNext()) {
                                patternCompile = Pattern.compile("[A-Za-z0-9_]{1,64}");
                                patternCompile.getClass();
                                str18.getClass();
                                if (patternCompile.matcher(str18).matches()) {
                                }
                            }
                        }
                        if (rawJobDiskFacts.isDirectory) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        List list112 = BASE_DIAGNOSTIC_MARKER_NAMES;
                        arrayList2 = new ArrayList();
                        workerObservation5 = workerObservation5;
                        ledgerStage2 = ledgerStage2;
                        while (r11.hasNext()) {
                            workerObservation9 = workerObservation5;
                            StringBuilder sb18 = new StringBuilder();
                            sb18.append(str19);
                            ledgerStage6 = ledgerStage2;
                            sb18.append(".requested");
                            CollectionsKt__MutableCollectionsKt.addAll(UnsignedKt.listOf((Object[]) new String[]{sb18.toString(), str19 + ".ok"}), arrayList2);
                            workerObservation5 = workerObservation9;
                            ledgerStage2 = ledgerStage6;
                        }
                        workerObservation9 = workerObservation5;
                        ledgerStage6 = ledgerStage2;
                        ArrayList arrayListPlus111 = CollectionsKt.plus((Collection) list112, (Iterable) arrayList2);
                        if (rawJobDiskFacts.isOemContract) {
                            list4 = OEM_DIAGNOSTIC_MARKER_NAMES;
                        }
                        List listDistinct18 = CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayListPlus111, (Iterable) list4));
                        jSONObject = new JSONObject();
                        it4 = listDistinct18.iterator();
                        i3 = r18 == true ? 1 : 0;
                        while (it4.hasNext()) {
                            str8 = (String) it4.next();
                            diskEntryMeta = (DiskEntryMeta) rawJobDiskFacts.entries.get(str8);
                            if (diskEntryMeta == null) {
                                i3++;
                                it5 = it4;
                                zEvaluateEngineCancelled = z17;
                            } else {
                                iOrdinal = diskEntryMeta.kind.ordinal();
                                if (iOrdinal != 0) {
                                    it5 = it4;
                                    if (iOrdinal != 1) {
                                        str9 = "other";
                                    } else {
                                        str9 = "symlink";
                                    }
                                } else {
                                    it5 = it4;
                                    str9 = "file";
                                }
                                zEvaluateEngineCancelled = z17;
                                jSONObject = jSONObject;
                                jSONObject.put(str8, str9 + ":" + diskEntryMeta.size + ":" + diskEntryMeta.mtimeMs);
                            }
                            it4 = it5;
                            z17 = zEvaluateEngineCancelled;
                            file2 = file2;
                        }
                        zEvaluateEngineCancelled = z17;
                        file = file2;
                        string = new JSONObject().put("scope", "local_markers_only").put("present", jSONObject).put("absentCount", i3).toString();
                        string.getClass();
                        bytes = string.getBytes(Charsets.UTF_8);
                        bytes.getClass();
                        if (bytes.length <= 8192) {
                            throw new IllegalStateException("Check failed.");
                        }
                        objCreateFailure3 = string;
                        obj8 = workerObservation9;
                        r24 = ledgerStage6;
                        z24 = objCreateFailure3 instanceof Result.Failure;
                        obj9 = objCreateFailure3;
                        if (z24) {
                            obj9 = "{\"scope\":\"local_markers_only\",\"present\":{},\"absentCount\":0}";
                        }
                        String str217 = (String) obj9;
                        if (zIsOemEngineOwned) {
                            z25 = r18 == true ? 1 : 0;
                        } else {
                            z25 = r18 == true ? 1 : 0;
                        }
                        LedgerVerdict ledgerVerdict19 = new LedgerVerdict(file, r24, prepProgress2, z12, obj8, leaseProof2, cleanRecovery3, engineResumeComputeEngineResume, z26, z27, z25, zEvaluateEngineCancelled, z22, z19, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot, z18, map.containsKey("preflight.ok"), map.containsKey("probe.boot"), map.containsKey(obj7), map.containsKey("quarantine.requested"), map.containsKey("root.requested"), zIsRegular2, rawJobDiskFacts.sourceSlot, str3, str7, rawJobDiskFacts.writtenBootCount, bool5, r96, iIntValue, rawJobDiskFacts.statusJsonRaw, z20, z21, zEvaluateIncompleteLauncherPrepare, z23, str217);
                        ledgerVerdict19.contextToken = new ErrorState(rawJobDiskFacts, ledgerQuery);
                        return ledgerVerdict19;
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                obj = "engine.step";
                c = '\n';
                if (set instanceof Collection) {
                    it = set.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            leaseProof = leaseProof3;
                            setKeySet2 = map2.keySet();
                            if (setKeySet2 instanceof Collection) {
                                it7 = setKeySet2.iterator();
                                while (true) {
                                    if (it7.hasNext()) {
                                        it8 = it7;
                                        if (StringsKt__StringsJVMKt.startsWith((String) it7.next(), "operation.", false)) {
                                            it7 = it8;
                                        }
                                    }
                                }
                            } else {
                                it7 = setKeySet2.iterator();
                                while (true) {
                                    if (it7.hasNext()) {
                                        it8 = it7;
                                        if (StringsKt__StringsJVMKt.startsWith((String) it7.next(), "operation.", false)) {
                                            it7 = it8;
                                        }
                                    }
                                }
                            }
                            z5 = false;
                            bool5 = boolValueOf2;
                            boolean z213 = z4;
                            str5 = strCurrentBootStamp;
                            if (map2.containsKey("ota.prepare.requested")) {
                                z6 = true;
                            } else {
                                z6 = true;
                            }
                            if (z5) {
                                z7 = true;
                            } else {
                                z7 = true;
                            }
                            str6 = rawJobDiskFacts.sourceSlot;
                            if (str6 != null) {
                                lowerCase = str6.toLowerCase(Locale.ROOT);
                                lowerCase.getClass();
                            } else {
                                lowerCase = null;
                            }
                            String lowerCase6 = str11.toLowerCase(Locale.ROOT);
                            lowerCase6.getClass();
                            if (CollectionsKt.contains(ArraysKt.toSet(new String[]{"a", "b"}), lowerCase)) {
                                z8 = true;
                            } else {
                                z8 = true;
                            }
                            boolean z35 = z8;
                            if (CollectionsKt.contains(ArraysKt.toSet(new String[]{"a", "b"}), lowerCase)) {
                                z9 = false;
                            } else {
                                z9 = false;
                            }
                            if (evaluateOemPreUpdateAbort(rawJobDiskFacts)) {
                                z10 = false;
                            } else {
                                z10 = false;
                            }
                            if (z2) {
                                z11 = false;
                            } else {
                                z11 = false;
                            }
                            cleanRecovery2 = CleanRecovery.NONE;
                            if (cleanRecovery != cleanRecovery2) {
                                if (z11) {
                                }
                                cleanRecovery3 = cleanRecovery2;
                            } else {
                                cleanRecovery3 = cleanRecovery;
                            }
                            if (zDetectCrossedWriteBoundary) {
                                z12 = false;
                            } else {
                                z12 = false;
                            }
                            if (z2) {
                                z13 = false;
                            } else {
                                z13 = false;
                            }
                            if (!z28) {
                                workerObservation = WorkerObservation.RUNNING_THIS_JOB;
                                if (workerObservation10 == workerObservation) {
                                    if (cleanRecovery3.isRetryableAbortOrReboot()) {
                                        workerObservation = WorkerObservation.IDLE;
                                        if (workerObservation10 != workerObservation) {
                                            workerObservation = WorkerObservation.NOT_STARTED;
                                        }
                                    } else if (!z13) {
                                        workerObservation = WorkerObservation.IDLE;
                                    } else if (ledgerQuery.bridgeRetained) {
                                        r55 = workerObservation10;
                                        r19 = bool2;
                                        str14 = null;
                                    } else {
                                        JSONObject jSONObject6 = ledgerQuery.dormantSecondaryTrial;
                                        zEvaluateVivoSm31CleanRollback = evaluateVivoSm31CleanRollback(rawJobDiskFacts);
                                        if (zEvaluateVivoSm31CleanRollback) {
                                        }
                                        r57 = workerObservation10;
                                        r110 = bool2;
                                        str14 = null;
                                        workerObservation3 = WorkerObservation.NOT_STARTED;
                                        workerObservation10 = workerObservation3;
                                        r19 = r110;
                                        r55 = r57;
                                    }
                                }
                                String str117 = ledgerQuery.currentSlot;
                                if (bool5 == null) {
                                    ?? r16 = r19;
                                    r95 = r16;
                                    r6 = r16;
                                } else {
                                    r95 = r19;
                                    r6 = bool5;
                                }
                                file = file3;
                                r18 = str14;
                                z17 = zEvaluateEngineCancelled;
                                Object obj19 = obj2;
                                z18 = z;
                                leaseProof2 = leaseProof;
                                ?? r911 = r55;
                                workerObservation5 = workerObservation10;
                                engineResumeComputeEngineResume = computeEngineResume(rawJobDiskFacts, romProfile, workerObservation5, str5, str117, r6, z17, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot3, z18, z10, z12, z213);
                                if (romProfile == null) {
                                    z19 = r18 == true ? 1 : 0;
                                } else {
                                    z19 = r18 == true ? 1 : 0;
                                }
                                list = OEM_UPDATE_STARTED_MARKERS;
                                if (list == null) {
                                    it3 = list.iterator();
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            if (str12 != null) {
                                                char[] cArr19 = new char[1];
                                                cArr19[r18 == true ? 1 : 0] = '\n';
                                                strTrimEnd = StringsKt.trimEnd(str12, cArr19);
                                                if (strTrimEnd != null) {
                                                    strSubstringAfterLast$default2 = StringsKt.substringAfterLast$default(strTrimEnd, '\n');
                                                } else {
                                                    strSubstringAfterLast$default2 = null;
                                                }
                                            } else {
                                                strSubstringAfterLast$default2 = null;
                                            }
                                            if (strSubstringAfterLast$default2 == null) {
                                                strSubstringAfterLast$default2 = "";
                                            }
                                            zContains = OEM_UPDATE_STARTED_STEPS.contains(strSubstringAfterLast$default2);
                                        } else if (rawJobDiskFacts.has((String) it3.next())) {
                                            zContains = true;
                                        }
                                    }
                                } else {
                                    it3 = list.iterator();
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            if (str12 != null) {
                                                char[] cArr110 = new char[1];
                                                cArr110[r18 == true ? 1 : 0] = '\n';
                                                strTrimEnd = StringsKt.trimEnd(str12, cArr110);
                                                if (strTrimEnd != null) {
                                                    strSubstringAfterLast$default2 = StringsKt.substringAfterLast$default(strTrimEnd, '\n');
                                                } else {
                                                    strSubstringAfterLast$default2 = null;
                                                }
                                            } else {
                                                strSubstringAfterLast$default2 = null;
                                            }
                                            if (strSubstringAfterLast$default2 == null) {
                                                strSubstringAfterLast$default2 = "";
                                            }
                                            zContains = OEM_UPDATE_STARTED_STEPS.contains(strSubstringAfterLast$default2);
                                        } else if (rawJobDiskFacts.has((String) it3.next())) {
                                            zContains = true;
                                        }
                                    }
                                }
                                file2 = file;
                                zEvaluateIncompleteLauncherPrepare = evaluateIncompleteLauncherPrepare(file2, rawJobDiskFacts, ledgerQuery.allowLauncherRecovery);
                                if (zEvaluateIncompleteLauncherPrepare) {
                                    prepProgress = PrepProgress.KEEP_LAUNCHER_INTENT_INTERRUPTED;
                                    str7 = str5;
                                    map = map2;
                                    obj6 = "users.prepared.json";
                                } else {
                                    map = map2;
                                    if (map.containsKey("users.before.json")) {
                                        obj6 = "users.prepared.json";
                                        if (map.containsKey(obj6)) {
                                        }
                                    } else {
                                        str7 = str5;
                                        obj6 = "users.prepared.json";
                                    }
                                    str7 = str5;
                                    str7 = str5;
                                    str7 = str5;
                                    str7 = str5;
                                    str7 = str5;
                                    str7 = str5;
                                    str7 = str5;
                                    str7 = str5;
                                    str7 = str5;
                                    str7 = str5;
                                    prepProgress = PrepProgress.KEEP_STAGED;
                                }
                                prepProgress2 = prepProgress;
                                if (z2) {
                                    ledgerStage = LedgerStage.COMMITTED;
                                } else {
                                    if (z17) {
                                        if (zIsRegular2) {
                                            ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                                        } else {
                                            if (engineResumeComputeEngineResume.getSupportOnly()) {
                                                r4 = r95;
                                                ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                                            } else {
                                                r4 = r95;
                                                ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                                            }
                                            r96 = r4;
                                        }
                                        ledgerStage2 = ledgerStage;
                                        if (z2) {
                                            obj7 = "worker.requested";
                                            z20 = r18 == true ? 1 : 0;
                                        } else {
                                            obj7 = "worker.requested";
                                            z20 = r18 == true ? 1 : 0;
                                        }
                                        if (z2) {
                                            z21 = true;
                                        } else {
                                            z21 = true;
                                        }
                                        if (z2) {
                                            z22 = zContains;
                                            z23 = r18 == true ? 1 : 0;
                                        } else {
                                            z22 = zContains;
                                            z23 = r18 == true ? 1 : 0;
                                        }
                                        if (romProfile != null) {
                                            arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2));
                                            it6 = list2.iterator();
                                            while (it6.hasNext()) {
                                                arrayList3.add(((RomImage) it6.next()).name);
                                            }
                                            list3 = arrayList3;
                                        }
                                        if (list3 == null) {
                                            list3 = list4;
                                        }
                                        if (list3.size() <= 128) {
                                            if (list3.isEmpty()) {
                                                while (r2.hasNext()) {
                                                    patternCompile = Pattern.compile("[A-Za-z0-9_]{1,64}");
                                                    patternCompile.getClass();
                                                    str18.getClass();
                                                    if (patternCompile.matcher(str18).matches()) {
                                                    }
                                                }
                                            }
                                            if (rawJobDiskFacts.isDirectory) {
                                                throw new IllegalArgumentException("Failed requirement.");
                                            }
                                            List list113 = BASE_DIAGNOSTIC_MARKER_NAMES;
                                            arrayList2 = new ArrayList();
                                            workerObservation5 = workerObservation5;
                                            ledgerStage2 = ledgerStage2;
                                            while (r11.hasNext()) {
                                                workerObservation9 = workerObservation5;
                                                StringBuilder sb19 = new StringBuilder();
                                                sb19.append(str19);
                                                ledgerStage6 = ledgerStage2;
                                                sb19.append(".requested");
                                                CollectionsKt__MutableCollectionsKt.addAll(UnsignedKt.listOf((Object[]) new String[]{sb19.toString(), str19 + ".ok"}), arrayList2);
                                                workerObservation5 = workerObservation9;
                                                ledgerStage2 = ledgerStage6;
                                            }
                                            workerObservation9 = workerObservation5;
                                            ledgerStage6 = ledgerStage2;
                                            ArrayList arrayListPlus112 = CollectionsKt.plus((Collection) list113, (Iterable) arrayList2);
                                            if (rawJobDiskFacts.isOemContract) {
                                                list4 = OEM_DIAGNOSTIC_MARKER_NAMES;
                                            }
                                            List listDistinct19 = CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayListPlus112, (Iterable) list4));
                                            jSONObject = new JSONObject();
                                            it4 = listDistinct19.iterator();
                                            i3 = r18 == true ? 1 : 0;
                                            while (it4.hasNext()) {
                                                str8 = (String) it4.next();
                                                diskEntryMeta = (DiskEntryMeta) rawJobDiskFacts.entries.get(str8);
                                                if (diskEntryMeta == null) {
                                                    i3++;
                                                    it5 = it4;
                                                    zEvaluateEngineCancelled = z17;
                                                } else {
                                                    iOrdinal = diskEntryMeta.kind.ordinal();
                                                    if (iOrdinal != 0) {
                                                        it5 = it4;
                                                        if (iOrdinal != 1) {
                                                            str9 = "other";
                                                        } else {
                                                            str9 = "symlink";
                                                        }
                                                    } else {
                                                        it5 = it4;
                                                        str9 = "file";
                                                    }
                                                    zEvaluateEngineCancelled = z17;
                                                    jSONObject = jSONObject;
                                                    jSONObject.put(str8, str9 + ":" + diskEntryMeta.size + ":" + diskEntryMeta.mtimeMs);
                                                }
                                                it4 = it5;
                                                z17 = zEvaluateEngineCancelled;
                                                file2 = file2;
                                            }
                                            zEvaluateEngineCancelled = z17;
                                            file = file2;
                                            string = new JSONObject().put("scope", "local_markers_only").put("present", jSONObject).put("absentCount", i3).toString();
                                            string.getClass();
                                            bytes = string.getBytes(Charsets.UTF_8);
                                            bytes.getClass();
                                            if (bytes.length <= 8192) {
                                                throw new IllegalStateException("Check failed.");
                                            }
                                            objCreateFailure3 = string;
                                            obj8 = workerObservation9;
                                            r24 = ledgerStage6;
                                            z24 = objCreateFailure3 instanceof Result.Failure;
                                            obj9 = objCreateFailure3;
                                            if (z24) {
                                                obj9 = "{\"scope\":\"local_markers_only\",\"present\":{},\"absentCount\":0}";
                                            }
                                            String str218 = (String) obj9;
                                            if (zIsOemEngineOwned) {
                                                z25 = r18 == true ? 1 : 0;
                                            } else {
                                                z25 = r18 == true ? 1 : 0;
                                            }
                                            LedgerVerdict ledgerVerdict110 = new LedgerVerdict(file, r24, prepProgress2, z12, obj8, leaseProof2, cleanRecovery3, engineResumeComputeEngineResume, z26, z27, z25, zEvaluateEngineCancelled, z22, z19, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot, z18, map.containsKey("preflight.ok"), map.containsKey("probe.boot"), map.containsKey(obj7), map.containsKey("quarantine.requested"), map.containsKey("root.requested"), zIsRegular2, rawJobDiskFacts.sourceSlot, str3, str7, rawJobDiskFacts.writtenBootCount, bool5, r96, iIntValue, rawJobDiskFacts.statusJsonRaw, z20, z21, zEvaluateIncompleteLauncherPrepare, z23, str218);
                                            ledgerVerdict110.contextToken = new ErrorState(rawJobDiskFacts, ledgerQuery);
                                            return ledgerVerdict110;
                                        }
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    ledgerStage = LedgerStage.ENGINE_CANCELLED;
                                }
                                r96 = r95;
                                ledgerStage2 = ledgerStage;
                                if (z2) {
                                    obj7 = "worker.requested";
                                    z20 = r18 == true ? 1 : 0;
                                } else {
                                    obj7 = "worker.requested";
                                    z20 = r18 == true ? 1 : 0;
                                }
                                if (z2) {
                                    z21 = true;
                                } else {
                                    z21 = true;
                                }
                                if (z2) {
                                    z22 = zContains;
                                    z23 = r18 == true ? 1 : 0;
                                } else {
                                    z22 = zContains;
                                    z23 = r18 == true ? 1 : 0;
                                }
                                if (romProfile != null) {
                                    arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2));
                                    it6 = list2.iterator();
                                    while (it6.hasNext()) {
                                        arrayList3.add(((RomImage) it6.next()).name);
                                    }
                                    list3 = arrayList3;
                                }
                                if (list3 == null) {
                                    list3 = list4;
                                }
                                if (list3.size() <= 128) {
                                    if (list3.isEmpty()) {
                                        while (r2.hasNext()) {
                                            patternCompile = Pattern.compile("[A-Za-z0-9_]{1,64}");
                                            patternCompile.getClass();
                                            str18.getClass();
                                            if (patternCompile.matcher(str18).matches()) {
                                            }
                                        }
                                    }
                                    if (rawJobDiskFacts.isDirectory) {
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    List list114 = BASE_DIAGNOSTIC_MARKER_NAMES;
                                    arrayList2 = new ArrayList();
                                    workerObservation5 = workerObservation5;
                                    ledgerStage2 = ledgerStage2;
                                    while (r11.hasNext()) {
                                        workerObservation9 = workerObservation5;
                                        StringBuilder sb110 = new StringBuilder();
                                        sb110.append(str19);
                                        ledgerStage6 = ledgerStage2;
                                        sb110.append(".requested");
                                        CollectionsKt__MutableCollectionsKt.addAll(UnsignedKt.listOf((Object[]) new String[]{sb110.toString(), str19 + ".ok"}), arrayList2);
                                        workerObservation5 = workerObservation9;
                                        ledgerStage2 = ledgerStage6;
                                    }
                                    workerObservation9 = workerObservation5;
                                    ledgerStage6 = ledgerStage2;
                                    ArrayList arrayListPlus113 = CollectionsKt.plus((Collection) list114, (Iterable) arrayList2);
                                    if (rawJobDiskFacts.isOemContract) {
                                        list4 = OEM_DIAGNOSTIC_MARKER_NAMES;
                                    }
                                    List listDistinct110 = CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayListPlus113, (Iterable) list4));
                                    jSONObject = new JSONObject();
                                    it4 = listDistinct110.iterator();
                                    i3 = r18 == true ? 1 : 0;
                                    while (it4.hasNext()) {
                                        str8 = (String) it4.next();
                                        diskEntryMeta = (DiskEntryMeta) rawJobDiskFacts.entries.get(str8);
                                        if (diskEntryMeta == null) {
                                            i3++;
                                            it5 = it4;
                                            zEvaluateEngineCancelled = z17;
                                        } else {
                                            iOrdinal = diskEntryMeta.kind.ordinal();
                                            if (iOrdinal != 0) {
                                                it5 = it4;
                                                if (iOrdinal != 1) {
                                                    str9 = "other";
                                                } else {
                                                    str9 = "symlink";
                                                }
                                            } else {
                                                it5 = it4;
                                                str9 = "file";
                                            }
                                            zEvaluateEngineCancelled = z17;
                                            jSONObject = jSONObject;
                                            jSONObject.put(str8, str9 + ":" + diskEntryMeta.size + ":" + diskEntryMeta.mtimeMs);
                                        }
                                        it4 = it5;
                                        z17 = zEvaluateEngineCancelled;
                                        file2 = file2;
                                    }
                                    zEvaluateEngineCancelled = z17;
                                    file = file2;
                                    string = new JSONObject().put("scope", "local_markers_only").put("present", jSONObject).put("absentCount", i3).toString();
                                    string.getClass();
                                    bytes = string.getBytes(Charsets.UTF_8);
                                    bytes.getClass();
                                    if (bytes.length <= 8192) {
                                        throw new IllegalStateException("Check failed.");
                                    }
                                    objCreateFailure3 = string;
                                    obj8 = workerObservation9;
                                    r24 = ledgerStage6;
                                    z24 = objCreateFailure3 instanceof Result.Failure;
                                    obj9 = objCreateFailure3;
                                    if (z24) {
                                        obj9 = "{\"scope\":\"local_markers_only\",\"present\":{},\"absentCount\":0}";
                                    }
                                    String str219 = (String) obj9;
                                    if (zIsOemEngineOwned) {
                                        z25 = r18 == true ? 1 : 0;
                                    } else {
                                        z25 = r18 == true ? 1 : 0;
                                    }
                                    LedgerVerdict ledgerVerdict111 = new LedgerVerdict(file, r24, prepProgress2, z12, obj8, leaseProof2, cleanRecovery3, engineResumeComputeEngineResume, z26, z27, z25, zEvaluateEngineCancelled, z22, z19, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot, z18, map.containsKey("preflight.ok"), map.containsKey("probe.boot"), map.containsKey(obj7), map.containsKey("quarantine.requested"), map.containsKey("root.requested"), zIsRegular2, rawJobDiskFacts.sourceSlot, str3, str7, rawJobDiskFacts.writtenBootCount, bool5, r96, iIntValue, rawJobDiskFacts.statusJsonRaw, z20, z21, zEvaluateIncompleteLauncherPrepare, z23, str219);
                                    ledgerVerdict111.contextToken = new ErrorState(rawJobDiskFacts, ledgerQuery);
                                    return ledgerVerdict111;
                                }
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            workerObservation = WorkerObservation.RUNNING_THIS_JOB;
                            r55 = workerObservation10;
                            r19 = bool2;
                            str14 = null;
                            workerObservation10 = workerObservation;
                            String str118 = ledgerQuery.currentSlot;
                            if (bool5 == null) {
                                ?? r17 = r19;
                                r95 = r17;
                                r6 = r17;
                            } else {
                                r95 = r19;
                                r6 = bool5;
                            }
                            file = file3;
                            r18 = str14;
                            z17 = zEvaluateEngineCancelled;
                            Object obj110 = obj2;
                            z18 = z;
                            leaseProof2 = leaseProof;
                            ?? r912 = r55;
                            workerObservation5 = workerObservation10;
                            engineResumeComputeEngineResume = computeEngineResume(rawJobDiskFacts, romProfile, workerObservation5, str5, str118, r6, z17, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot3, z18, z10, z12, z213);
                            if (romProfile == null) {
                                z19 = r18 == true ? 1 : 0;
                            } else {
                                z19 = r18 == true ? 1 : 0;
                            }
                            list = OEM_UPDATE_STARTED_MARKERS;
                            if (list == null) {
                                it3 = list.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        if (str12 != null) {
                                            char[] cArr111 = new char[1];
                                            cArr111[r18 == true ? 1 : 0] = '\n';
                                            strTrimEnd = StringsKt.trimEnd(str12, cArr111);
                                            if (strTrimEnd != null) {
                                                strSubstringAfterLast$default2 = StringsKt.substringAfterLast$default(strTrimEnd, '\n');
                                            } else {
                                                strSubstringAfterLast$default2 = null;
                                            }
                                        } else {
                                            strSubstringAfterLast$default2 = null;
                                        }
                                        if (strSubstringAfterLast$default2 == null) {
                                            strSubstringAfterLast$default2 = "";
                                        }
                                        zContains = OEM_UPDATE_STARTED_STEPS.contains(strSubstringAfterLast$default2);
                                    } else if (rawJobDiskFacts.has((String) it3.next())) {
                                        zContains = true;
                                    }
                                }
                            } else {
                                it3 = list.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        if (str12 != null) {
                                            char[] cArr112 = new char[1];
                                            cArr112[r18 == true ? 1 : 0] = '\n';
                                            strTrimEnd = StringsKt.trimEnd(str12, cArr112);
                                            if (strTrimEnd != null) {
                                                strSubstringAfterLast$default2 = StringsKt.substringAfterLast$default(strTrimEnd, '\n');
                                            } else {
                                                strSubstringAfterLast$default2 = null;
                                            }
                                        } else {
                                            strSubstringAfterLast$default2 = null;
                                        }
                                        if (strSubstringAfterLast$default2 == null) {
                                            strSubstringAfterLast$default2 = "";
                                        }
                                        zContains = OEM_UPDATE_STARTED_STEPS.contains(strSubstringAfterLast$default2);
                                    } else if (rawJobDiskFacts.has((String) it3.next())) {
                                        zContains = true;
                                    }
                                }
                            }
                            file2 = file;
                            zEvaluateIncompleteLauncherPrepare = evaluateIncompleteLauncherPrepare(file2, rawJobDiskFacts, ledgerQuery.allowLauncherRecovery);
                            if (zEvaluateIncompleteLauncherPrepare) {
                                prepProgress = PrepProgress.KEEP_LAUNCHER_INTENT_INTERRUPTED;
                                str7 = str5;
                                map = map2;
                                obj6 = "users.prepared.json";
                            } else {
                                map = map2;
                                if (map.containsKey("users.before.json")) {
                                    obj6 = "users.prepared.json";
                                    if (map.containsKey(obj6)) {
                                    }
                                } else {
                                    str7 = str5;
                                    obj6 = "users.prepared.json";
                                }
                                str7 = str5;
                                str7 = str5;
                                str7 = str5;
                                str7 = str5;
                                str7 = str5;
                                str7 = str5;
                                str7 = str5;
                                str7 = str5;
                                str7 = str5;
                                str7 = str5;
                                prepProgress = PrepProgress.KEEP_STAGED;
                            }
                            prepProgress2 = prepProgress;
                            if (z2) {
                                ledgerStage = LedgerStage.COMMITTED;
                            } else {
                                if (z17) {
                                    if (zIsRegular2) {
                                        ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                                    } else {
                                        if (engineResumeComputeEngineResume.getSupportOnly()) {
                                            r4 = r95;
                                            ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                                        } else {
                                            r4 = r95;
                                            ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                                        }
                                        r96 = r4;
                                    }
                                    ledgerStage2 = ledgerStage;
                                    if (z2) {
                                        obj7 = "worker.requested";
                                        z20 = r18 == true ? 1 : 0;
                                    } else {
                                        obj7 = "worker.requested";
                                        z20 = r18 == true ? 1 : 0;
                                    }
                                    if (z2) {
                                        z21 = true;
                                    } else {
                                        z21 = true;
                                    }
                                    if (z2) {
                                        z22 = zContains;
                                        z23 = r18 == true ? 1 : 0;
                                    } else {
                                        z22 = zContains;
                                        z23 = r18 == true ? 1 : 0;
                                    }
                                    if (romProfile != null) {
                                        arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2));
                                        it6 = list2.iterator();
                                        while (it6.hasNext()) {
                                            arrayList3.add(((RomImage) it6.next()).name);
                                        }
                                        list3 = arrayList3;
                                    }
                                    if (list3 == null) {
                                        list3 = list4;
                                    }
                                    if (list3.size() <= 128) {
                                        if (list3.isEmpty()) {
                                            while (r2.hasNext()) {
                                                patternCompile = Pattern.compile("[A-Za-z0-9_]{1,64}");
                                                patternCompile.getClass();
                                                str18.getClass();
                                                if (patternCompile.matcher(str18).matches()) {
                                                }
                                            }
                                        }
                                        if (rawJobDiskFacts.isDirectory) {
                                            throw new IllegalArgumentException("Failed requirement.");
                                        }
                                        List list115 = BASE_DIAGNOSTIC_MARKER_NAMES;
                                        arrayList2 = new ArrayList();
                                        workerObservation5 = workerObservation5;
                                        ledgerStage2 = ledgerStage2;
                                        while (r11.hasNext()) {
                                            workerObservation9 = workerObservation5;
                                            StringBuilder sb111 = new StringBuilder();
                                            sb111.append(str19);
                                            ledgerStage6 = ledgerStage2;
                                            sb111.append(".requested");
                                            CollectionsKt__MutableCollectionsKt.addAll(UnsignedKt.listOf((Object[]) new String[]{sb111.toString(), str19 + ".ok"}), arrayList2);
                                            workerObservation5 = workerObservation9;
                                            ledgerStage2 = ledgerStage6;
                                        }
                                        workerObservation9 = workerObservation5;
                                        ledgerStage6 = ledgerStage2;
                                        ArrayList arrayListPlus114 = CollectionsKt.plus((Collection) list115, (Iterable) arrayList2);
                                        if (rawJobDiskFacts.isOemContract) {
                                            list4 = OEM_DIAGNOSTIC_MARKER_NAMES;
                                        }
                                        List listDistinct111 = CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayListPlus114, (Iterable) list4));
                                        jSONObject = new JSONObject();
                                        it4 = listDistinct111.iterator();
                                        i3 = r18 == true ? 1 : 0;
                                        while (it4.hasNext()) {
                                            str8 = (String) it4.next();
                                            diskEntryMeta = (DiskEntryMeta) rawJobDiskFacts.entries.get(str8);
                                            if (diskEntryMeta == null) {
                                                i3++;
                                                it5 = it4;
                                                zEvaluateEngineCancelled = z17;
                                            } else {
                                                iOrdinal = diskEntryMeta.kind.ordinal();
                                                if (iOrdinal != 0) {
                                                    it5 = it4;
                                                    if (iOrdinal != 1) {
                                                        str9 = "other";
                                                    } else {
                                                        str9 = "symlink";
                                                    }
                                                } else {
                                                    it5 = it4;
                                                    str9 = "file";
                                                }
                                                zEvaluateEngineCancelled = z17;
                                                jSONObject = jSONObject;
                                                jSONObject.put(str8, str9 + ":" + diskEntryMeta.size + ":" + diskEntryMeta.mtimeMs);
                                            }
                                            it4 = it5;
                                            z17 = zEvaluateEngineCancelled;
                                            file2 = file2;
                                        }
                                        zEvaluateEngineCancelled = z17;
                                        file = file2;
                                        string = new JSONObject().put("scope", "local_markers_only").put("present", jSONObject).put("absentCount", i3).toString();
                                        string.getClass();
                                        bytes = string.getBytes(Charsets.UTF_8);
                                        bytes.getClass();
                                        if (bytes.length <= 8192) {
                                            throw new IllegalStateException("Check failed.");
                                        }
                                        objCreateFailure3 = string;
                                        obj8 = workerObservation9;
                                        r24 = ledgerStage6;
                                        z24 = objCreateFailure3 instanceof Result.Failure;
                                        obj9 = objCreateFailure3;
                                        if (z24) {
                                            obj9 = "{\"scope\":\"local_markers_only\",\"present\":{},\"absentCount\":0}";
                                        }
                                        String str2110 = (String) obj9;
                                        if (zIsOemEngineOwned) {
                                            z25 = r18 == true ? 1 : 0;
                                        } else {
                                            z25 = r18 == true ? 1 : 0;
                                        }
                                        LedgerVerdict ledgerVerdict112 = new LedgerVerdict(file, r24, prepProgress2, z12, obj8, leaseProof2, cleanRecovery3, engineResumeComputeEngineResume, z26, z27, z25, zEvaluateEngineCancelled, z22, z19, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot, z18, map.containsKey("preflight.ok"), map.containsKey("probe.boot"), map.containsKey(obj7), map.containsKey("quarantine.requested"), map.containsKey("root.requested"), zIsRegular2, rawJobDiskFacts.sourceSlot, str3, str7, rawJobDiskFacts.writtenBootCount, bool5, r96, iIntValue, rawJobDiskFacts.statusJsonRaw, z20, z21, zEvaluateIncompleteLauncherPrepare, z23, str2110);
                                        ledgerVerdict112.contextToken = new ErrorState(rawJobDiskFacts, ledgerQuery);
                                        return ledgerVerdict112;
                                    }
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                ledgerStage = LedgerStage.ENGINE_CANCELLED;
                            }
                            r96 = r95;
                            ledgerStage2 = ledgerStage;
                            if (z2) {
                                obj7 = "worker.requested";
                                z20 = r18 == true ? 1 : 0;
                            } else {
                                obj7 = "worker.requested";
                                z20 = r18 == true ? 1 : 0;
                            }
                            if (z2) {
                                z21 = true;
                            } else {
                                z21 = true;
                            }
                            if (z2) {
                                z22 = zContains;
                                z23 = r18 == true ? 1 : 0;
                            } else {
                                z22 = zContains;
                                z23 = r18 == true ? 1 : 0;
                            }
                            if (romProfile != null) {
                                arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2));
                                it6 = list2.iterator();
                                while (it6.hasNext()) {
                                    arrayList3.add(((RomImage) it6.next()).name);
                                }
                                list3 = arrayList3;
                            }
                            if (list3 == null) {
                                list3 = list4;
                            }
                            if (list3.size() <= 128) {
                                if (list3.isEmpty()) {
                                    while (r2.hasNext()) {
                                        patternCompile = Pattern.compile("[A-Za-z0-9_]{1,64}");
                                        patternCompile.getClass();
                                        str18.getClass();
                                        if (patternCompile.matcher(str18).matches()) {
                                        }
                                    }
                                }
                                if (rawJobDiskFacts.isDirectory) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                List list116 = BASE_DIAGNOSTIC_MARKER_NAMES;
                                arrayList2 = new ArrayList();
                                workerObservation5 = workerObservation5;
                                ledgerStage2 = ledgerStage2;
                                while (r11.hasNext()) {
                                    workerObservation9 = workerObservation5;
                                    StringBuilder sb112 = new StringBuilder();
                                    sb112.append(str19);
                                    ledgerStage6 = ledgerStage2;
                                    sb112.append(".requested");
                                    CollectionsKt__MutableCollectionsKt.addAll(UnsignedKt.listOf((Object[]) new String[]{sb112.toString(), str19 + ".ok"}), arrayList2);
                                    workerObservation5 = workerObservation9;
                                    ledgerStage2 = ledgerStage6;
                                }
                                workerObservation9 = workerObservation5;
                                ledgerStage6 = ledgerStage2;
                                ArrayList arrayListPlus115 = CollectionsKt.plus((Collection) list116, (Iterable) arrayList2);
                                if (rawJobDiskFacts.isOemContract) {
                                    list4 = OEM_DIAGNOSTIC_MARKER_NAMES;
                                }
                                List listDistinct112 = CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayListPlus115, (Iterable) list4));
                                jSONObject = new JSONObject();
                                it4 = listDistinct112.iterator();
                                i3 = r18 == true ? 1 : 0;
                                while (it4.hasNext()) {
                                    str8 = (String) it4.next();
                                    diskEntryMeta = (DiskEntryMeta) rawJobDiskFacts.entries.get(str8);
                                    if (diskEntryMeta == null) {
                                        i3++;
                                        it5 = it4;
                                        zEvaluateEngineCancelled = z17;
                                    } else {
                                        iOrdinal = diskEntryMeta.kind.ordinal();
                                        if (iOrdinal != 0) {
                                            it5 = it4;
                                            if (iOrdinal != 1) {
                                                str9 = "other";
                                            } else {
                                                str9 = "symlink";
                                            }
                                        } else {
                                            it5 = it4;
                                            str9 = "file";
                                        }
                                        zEvaluateEngineCancelled = z17;
                                        jSONObject = jSONObject;
                                        jSONObject.put(str8, str9 + ":" + diskEntryMeta.size + ":" + diskEntryMeta.mtimeMs);
                                    }
                                    it4 = it5;
                                    z17 = zEvaluateEngineCancelled;
                                    file2 = file2;
                                }
                                zEvaluateEngineCancelled = z17;
                                file = file2;
                                string = new JSONObject().put("scope", "local_markers_only").put("present", jSONObject).put("absentCount", i3).toString();
                                string.getClass();
                                bytes = string.getBytes(Charsets.UTF_8);
                                bytes.getClass();
                                if (bytes.length <= 8192) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                objCreateFailure3 = string;
                                obj8 = workerObservation9;
                                r24 = ledgerStage6;
                                z24 = objCreateFailure3 instanceof Result.Failure;
                                obj9 = objCreateFailure3;
                                if (z24) {
                                    obj9 = "{\"scope\":\"local_markers_only\",\"present\":{},\"absentCount\":0}";
                                }
                                String str2111 = (String) obj9;
                                if (zIsOemEngineOwned) {
                                    z25 = r18 == true ? 1 : 0;
                                } else {
                                    z25 = r18 == true ? 1 : 0;
                                }
                                LedgerVerdict ledgerVerdict113 = new LedgerVerdict(file, r24, prepProgress2, z12, obj8, leaseProof2, cleanRecovery3, engineResumeComputeEngineResume, z26, z27, z25, zEvaluateEngineCancelled, z22, z19, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot, z18, map.containsKey("preflight.ok"), map.containsKey("probe.boot"), map.containsKey(obj7), map.containsKey("quarantine.requested"), map.containsKey("root.requested"), zIsRegular2, rawJobDiskFacts.sourceSlot, str3, str7, rawJobDiskFacts.writtenBootCount, bool5, r96, iIntValue, rawJobDiskFacts.statusJsonRaw, z20, z21, zEvaluateIncompleteLauncherPrepare, z23, str2111);
                                ledgerVerdict113.contextToken = new ErrorState(rawJobDiskFacts, ledgerQuery);
                                return ledgerVerdict113;
                            }
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        leaseProof = leaseProof3;
                        if (!rawJobDiskFacts.has((String) it.next())) {
                            leaseProof3 = leaseProof;
                        }
                    }
                } else {
                    it = set.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            leaseProof = leaseProof3;
                            setKeySet2 = map2.keySet();
                            if (setKeySet2 instanceof Collection) {
                                it7 = setKeySet2.iterator();
                                while (true) {
                                    if (it7.hasNext()) {
                                        it8 = it7;
                                        if (StringsKt__StringsJVMKt.startsWith((String) it7.next(), "operation.", false)) {
                                            it7 = it8;
                                        }
                                    }
                                }
                            } else {
                                it7 = setKeySet2.iterator();
                                while (true) {
                                    if (it7.hasNext()) {
                                        it8 = it7;
                                        if (StringsKt__StringsJVMKt.startsWith((String) it7.next(), "operation.", false)) {
                                            it7 = it8;
                                        }
                                    }
                                }
                            }
                            z5 = false;
                            bool5 = boolValueOf2;
                            boolean z214 = z4;
                            str5 = strCurrentBootStamp;
                            if (map2.containsKey("ota.prepare.requested")) {
                                z6 = true;
                            } else {
                                z6 = true;
                            }
                            if (z5) {
                                z7 = true;
                            } else {
                                z7 = true;
                            }
                            str6 = rawJobDiskFacts.sourceSlot;
                            if (str6 != null) {
                                lowerCase = str6.toLowerCase(Locale.ROOT);
                                lowerCase.getClass();
                            } else {
                                lowerCase = null;
                            }
                            String lowerCase7 = str11.toLowerCase(Locale.ROOT);
                            lowerCase7.getClass();
                            if (CollectionsKt.contains(ArraysKt.toSet(new String[]{"a", "b"}), lowerCase)) {
                                z8 = true;
                            } else {
                                z8 = true;
                            }
                            boolean z36 = z8;
                            if (CollectionsKt.contains(ArraysKt.toSet(new String[]{"a", "b"}), lowerCase)) {
                                z9 = false;
                            } else {
                                z9 = false;
                            }
                            if (evaluateOemPreUpdateAbort(rawJobDiskFacts)) {
                                z10 = false;
                            } else {
                                z10 = false;
                            }
                            if (z2) {
                                z11 = false;
                            } else {
                                z11 = false;
                            }
                            cleanRecovery2 = CleanRecovery.NONE;
                            if (cleanRecovery != cleanRecovery2) {
                                if (z11) {
                                }
                                cleanRecovery3 = cleanRecovery2;
                            } else {
                                cleanRecovery3 = cleanRecovery;
                            }
                            if (zDetectCrossedWriteBoundary) {
                                z12 = false;
                            } else {
                                z12 = false;
                            }
                            if (z2) {
                                z13 = false;
                            } else {
                                z13 = false;
                            }
                            if (!z28) {
                                workerObservation = WorkerObservation.RUNNING_THIS_JOB;
                                if (workerObservation10 == workerObservation) {
                                    if (cleanRecovery3.isRetryableAbortOrReboot()) {
                                        workerObservation = WorkerObservation.IDLE;
                                        if (workerObservation10 != workerObservation) {
                                            workerObservation = WorkerObservation.NOT_STARTED;
                                        }
                                    } else if (!z13) {
                                        workerObservation = WorkerObservation.IDLE;
                                    } else if (ledgerQuery.bridgeRetained) {
                                        r55 = workerObservation10;
                                        r19 = bool2;
                                        str14 = null;
                                    } else {
                                        JSONObject jSONObject7 = ledgerQuery.dormantSecondaryTrial;
                                        zEvaluateVivoSm31CleanRollback = evaluateVivoSm31CleanRollback(rawJobDiskFacts);
                                        if (zEvaluateVivoSm31CleanRollback) {
                                        }
                                        r57 = workerObservation10;
                                        r110 = bool2;
                                        str14 = null;
                                        workerObservation3 = WorkerObservation.NOT_STARTED;
                                        workerObservation10 = workerObservation3;
                                        r19 = r110;
                                        r55 = r57;
                                    }
                                }
                                String str119 = ledgerQuery.currentSlot;
                                if (bool5 == null) {
                                    ?? r114 = r19;
                                    r95 = r114;
                                    r6 = r114;
                                } else {
                                    r95 = r19;
                                    r6 = bool5;
                                }
                                file = file3;
                                r18 = str14;
                                z17 = zEvaluateEngineCancelled;
                                Object obj111 = obj2;
                                z18 = z;
                                leaseProof2 = leaseProof;
                                ?? r913 = r55;
                                workerObservation5 = workerObservation10;
                                engineResumeComputeEngineResume = computeEngineResume(rawJobDiskFacts, romProfile, workerObservation5, str5, str119, r6, z17, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot3, z18, z10, z12, z214);
                                if (romProfile == null) {
                                    z19 = r18 == true ? 1 : 0;
                                } else {
                                    z19 = r18 == true ? 1 : 0;
                                }
                                list = OEM_UPDATE_STARTED_MARKERS;
                                if (list == null) {
                                    it3 = list.iterator();
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            if (str12 != null) {
                                                char[] cArr113 = new char[1];
                                                cArr113[r18 == true ? 1 : 0] = '\n';
                                                strTrimEnd = StringsKt.trimEnd(str12, cArr113);
                                                if (strTrimEnd != null) {
                                                    strSubstringAfterLast$default2 = StringsKt.substringAfterLast$default(strTrimEnd, '\n');
                                                } else {
                                                    strSubstringAfterLast$default2 = null;
                                                }
                                            } else {
                                                strSubstringAfterLast$default2 = null;
                                            }
                                            if (strSubstringAfterLast$default2 == null) {
                                                strSubstringAfterLast$default2 = "";
                                            }
                                            zContains = OEM_UPDATE_STARTED_STEPS.contains(strSubstringAfterLast$default2);
                                        } else if (rawJobDiskFacts.has((String) it3.next())) {
                                            zContains = true;
                                        }
                                    }
                                } else {
                                    it3 = list.iterator();
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            if (str12 != null) {
                                                char[] cArr114 = new char[1];
                                                cArr114[r18 == true ? 1 : 0] = '\n';
                                                strTrimEnd = StringsKt.trimEnd(str12, cArr114);
                                                if (strTrimEnd != null) {
                                                    strSubstringAfterLast$default2 = StringsKt.substringAfterLast$default(strTrimEnd, '\n');
                                                } else {
                                                    strSubstringAfterLast$default2 = null;
                                                }
                                            } else {
                                                strSubstringAfterLast$default2 = null;
                                            }
                                            if (strSubstringAfterLast$default2 == null) {
                                                strSubstringAfterLast$default2 = "";
                                            }
                                            zContains = OEM_UPDATE_STARTED_STEPS.contains(strSubstringAfterLast$default2);
                                        } else if (rawJobDiskFacts.has((String) it3.next())) {
                                            zContains = true;
                                        }
                                    }
                                }
                                file2 = file;
                                zEvaluateIncompleteLauncherPrepare = evaluateIncompleteLauncherPrepare(file2, rawJobDiskFacts, ledgerQuery.allowLauncherRecovery);
                                if (zEvaluateIncompleteLauncherPrepare) {
                                    prepProgress = PrepProgress.KEEP_LAUNCHER_INTENT_INTERRUPTED;
                                    str7 = str5;
                                    map = map2;
                                    obj6 = "users.prepared.json";
                                } else {
                                    map = map2;
                                    if (map.containsKey("users.before.json")) {
                                        obj6 = "users.prepared.json";
                                        if (map.containsKey(obj6)) {
                                        }
                                    } else {
                                        str7 = str5;
                                        obj6 = "users.prepared.json";
                                    }
                                    str7 = str5;
                                    str7 = str5;
                                    str7 = str5;
                                    str7 = str5;
                                    str7 = str5;
                                    str7 = str5;
                                    str7 = str5;
                                    str7 = str5;
                                    str7 = str5;
                                    str7 = str5;
                                    prepProgress = PrepProgress.KEEP_STAGED;
                                }
                                prepProgress2 = prepProgress;
                                if (z2) {
                                    ledgerStage = LedgerStage.COMMITTED;
                                } else {
                                    if (z17) {
                                        if (zIsRegular2) {
                                            ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                                        } else {
                                            if (engineResumeComputeEngineResume.getSupportOnly()) {
                                                r4 = r95;
                                                ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                                            } else {
                                                r4 = r95;
                                                ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                                            }
                                            r96 = r4;
                                        }
                                        ledgerStage2 = ledgerStage;
                                        if (z2) {
                                            obj7 = "worker.requested";
                                            z20 = r18 == true ? 1 : 0;
                                        } else {
                                            obj7 = "worker.requested";
                                            z20 = r18 == true ? 1 : 0;
                                        }
                                        if (z2) {
                                            z21 = true;
                                        } else {
                                            z21 = true;
                                        }
                                        if (z2) {
                                            z22 = zContains;
                                            z23 = r18 == true ? 1 : 0;
                                        } else {
                                            z22 = zContains;
                                            z23 = r18 == true ? 1 : 0;
                                        }
                                        if (romProfile != null) {
                                            arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2));
                                            it6 = list2.iterator();
                                            while (it6.hasNext()) {
                                                arrayList3.add(((RomImage) it6.next()).name);
                                            }
                                            list3 = arrayList3;
                                        }
                                        if (list3 == null) {
                                            list3 = list4;
                                        }
                                        if (list3.size() <= 128) {
                                            if (list3.isEmpty()) {
                                                while (r2.hasNext()) {
                                                    patternCompile = Pattern.compile("[A-Za-z0-9_]{1,64}");
                                                    patternCompile.getClass();
                                                    str18.getClass();
                                                    if (patternCompile.matcher(str18).matches()) {
                                                    }
                                                }
                                            }
                                            if (rawJobDiskFacts.isDirectory) {
                                                throw new IllegalArgumentException("Failed requirement.");
                                            }
                                            List list117 = BASE_DIAGNOSTIC_MARKER_NAMES;
                                            arrayList2 = new ArrayList();
                                            workerObservation5 = workerObservation5;
                                            ledgerStage2 = ledgerStage2;
                                            while (r11.hasNext()) {
                                                workerObservation9 = workerObservation5;
                                                StringBuilder sb113 = new StringBuilder();
                                                sb113.append(str19);
                                                ledgerStage6 = ledgerStage2;
                                                sb113.append(".requested");
                                                CollectionsKt__MutableCollectionsKt.addAll(UnsignedKt.listOf((Object[]) new String[]{sb113.toString(), str19 + ".ok"}), arrayList2);
                                                workerObservation5 = workerObservation9;
                                                ledgerStage2 = ledgerStage6;
                                            }
                                            workerObservation9 = workerObservation5;
                                            ledgerStage6 = ledgerStage2;
                                            ArrayList arrayListPlus116 = CollectionsKt.plus((Collection) list117, (Iterable) arrayList2);
                                            if (rawJobDiskFacts.isOemContract) {
                                                list4 = OEM_DIAGNOSTIC_MARKER_NAMES;
                                            }
                                            List listDistinct113 = CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayListPlus116, (Iterable) list4));
                                            jSONObject = new JSONObject();
                                            it4 = listDistinct113.iterator();
                                            i3 = r18 == true ? 1 : 0;
                                            while (it4.hasNext()) {
                                                str8 = (String) it4.next();
                                                diskEntryMeta = (DiskEntryMeta) rawJobDiskFacts.entries.get(str8);
                                                if (diskEntryMeta == null) {
                                                    i3++;
                                                    it5 = it4;
                                                    zEvaluateEngineCancelled = z17;
                                                } else {
                                                    iOrdinal = diskEntryMeta.kind.ordinal();
                                                    if (iOrdinal != 0) {
                                                        it5 = it4;
                                                        if (iOrdinal != 1) {
                                                            str9 = "other";
                                                        } else {
                                                            str9 = "symlink";
                                                        }
                                                    } else {
                                                        it5 = it4;
                                                        str9 = "file";
                                                    }
                                                    zEvaluateEngineCancelled = z17;
                                                    jSONObject = jSONObject;
                                                    jSONObject.put(str8, str9 + ":" + diskEntryMeta.size + ":" + diskEntryMeta.mtimeMs);
                                                }
                                                it4 = it5;
                                                z17 = zEvaluateEngineCancelled;
                                                file2 = file2;
                                            }
                                            zEvaluateEngineCancelled = z17;
                                            file = file2;
                                            string = new JSONObject().put("scope", "local_markers_only").put("present", jSONObject).put("absentCount", i3).toString();
                                            string.getClass();
                                            bytes = string.getBytes(Charsets.UTF_8);
                                            bytes.getClass();
                                            if (bytes.length <= 8192) {
                                                throw new IllegalStateException("Check failed.");
                                            }
                                            objCreateFailure3 = string;
                                            obj8 = workerObservation9;
                                            r24 = ledgerStage6;
                                            z24 = objCreateFailure3 instanceof Result.Failure;
                                            obj9 = objCreateFailure3;
                                            if (z24) {
                                                obj9 = "{\"scope\":\"local_markers_only\",\"present\":{},\"absentCount\":0}";
                                            }
                                            String str2112 = (String) obj9;
                                            if (zIsOemEngineOwned) {
                                                z25 = r18 == true ? 1 : 0;
                                            } else {
                                                z25 = r18 == true ? 1 : 0;
                                            }
                                            LedgerVerdict ledgerVerdict114 = new LedgerVerdict(file, r24, prepProgress2, z12, obj8, leaseProof2, cleanRecovery3, engineResumeComputeEngineResume, z26, z27, z25, zEvaluateEngineCancelled, z22, z19, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot, z18, map.containsKey("preflight.ok"), map.containsKey("probe.boot"), map.containsKey(obj7), map.containsKey("quarantine.requested"), map.containsKey("root.requested"), zIsRegular2, rawJobDiskFacts.sourceSlot, str3, str7, rawJobDiskFacts.writtenBootCount, bool5, r96, iIntValue, rawJobDiskFacts.statusJsonRaw, z20, z21, zEvaluateIncompleteLauncherPrepare, z23, str2112);
                                            ledgerVerdict114.contextToken = new ErrorState(rawJobDiskFacts, ledgerQuery);
                                            return ledgerVerdict114;
                                        }
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    ledgerStage = LedgerStage.ENGINE_CANCELLED;
                                }
                                r96 = r95;
                                ledgerStage2 = ledgerStage;
                                if (z2) {
                                    obj7 = "worker.requested";
                                    z20 = r18 == true ? 1 : 0;
                                } else {
                                    obj7 = "worker.requested";
                                    z20 = r18 == true ? 1 : 0;
                                }
                                if (z2) {
                                    z21 = true;
                                } else {
                                    z21 = true;
                                }
                                if (z2) {
                                    z22 = zContains;
                                    z23 = r18 == true ? 1 : 0;
                                } else {
                                    z22 = zContains;
                                    z23 = r18 == true ? 1 : 0;
                                }
                                if (romProfile != null) {
                                    arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2));
                                    it6 = list2.iterator();
                                    while (it6.hasNext()) {
                                        arrayList3.add(((RomImage) it6.next()).name);
                                    }
                                    list3 = arrayList3;
                                }
                                if (list3 == null) {
                                    list3 = list4;
                                }
                                if (list3.size() <= 128) {
                                    if (list3.isEmpty()) {
                                        while (r2.hasNext()) {
                                            patternCompile = Pattern.compile("[A-Za-z0-9_]{1,64}");
                                            patternCompile.getClass();
                                            str18.getClass();
                                            if (patternCompile.matcher(str18).matches()) {
                                            }
                                        }
                                    }
                                    if (rawJobDiskFacts.isDirectory) {
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    List list118 = BASE_DIAGNOSTIC_MARKER_NAMES;
                                    arrayList2 = new ArrayList();
                                    workerObservation5 = workerObservation5;
                                    ledgerStage2 = ledgerStage2;
                                    while (r11.hasNext()) {
                                        workerObservation9 = workerObservation5;
                                        StringBuilder sb114 = new StringBuilder();
                                        sb114.append(str19);
                                        ledgerStage6 = ledgerStage2;
                                        sb114.append(".requested");
                                        CollectionsKt__MutableCollectionsKt.addAll(UnsignedKt.listOf((Object[]) new String[]{sb114.toString(), str19 + ".ok"}), arrayList2);
                                        workerObservation5 = workerObservation9;
                                        ledgerStage2 = ledgerStage6;
                                    }
                                    workerObservation9 = workerObservation5;
                                    ledgerStage6 = ledgerStage2;
                                    ArrayList arrayListPlus117 = CollectionsKt.plus((Collection) list118, (Iterable) arrayList2);
                                    if (rawJobDiskFacts.isOemContract) {
                                        list4 = OEM_DIAGNOSTIC_MARKER_NAMES;
                                    }
                                    List listDistinct114 = CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayListPlus117, (Iterable) list4));
                                    jSONObject = new JSONObject();
                                    it4 = listDistinct114.iterator();
                                    i3 = r18 == true ? 1 : 0;
                                    while (it4.hasNext()) {
                                        str8 = (String) it4.next();
                                        diskEntryMeta = (DiskEntryMeta) rawJobDiskFacts.entries.get(str8);
                                        if (diskEntryMeta == null) {
                                            i3++;
                                            it5 = it4;
                                            zEvaluateEngineCancelled = z17;
                                        } else {
                                            iOrdinal = diskEntryMeta.kind.ordinal();
                                            if (iOrdinal != 0) {
                                                it5 = it4;
                                                if (iOrdinal != 1) {
                                                    str9 = "other";
                                                } else {
                                                    str9 = "symlink";
                                                }
                                            } else {
                                                it5 = it4;
                                                str9 = "file";
                                            }
                                            zEvaluateEngineCancelled = z17;
                                            jSONObject = jSONObject;
                                            jSONObject.put(str8, str9 + ":" + diskEntryMeta.size + ":" + diskEntryMeta.mtimeMs);
                                        }
                                        it4 = it5;
                                        z17 = zEvaluateEngineCancelled;
                                        file2 = file2;
                                    }
                                    zEvaluateEngineCancelled = z17;
                                    file = file2;
                                    string = new JSONObject().put("scope", "local_markers_only").put("present", jSONObject).put("absentCount", i3).toString();
                                    string.getClass();
                                    bytes = string.getBytes(Charsets.UTF_8);
                                    bytes.getClass();
                                    if (bytes.length <= 8192) {
                                        throw new IllegalStateException("Check failed.");
                                    }
                                    objCreateFailure3 = string;
                                    obj8 = workerObservation9;
                                    r24 = ledgerStage6;
                                    z24 = objCreateFailure3 instanceof Result.Failure;
                                    obj9 = objCreateFailure3;
                                    if (z24) {
                                        obj9 = "{\"scope\":\"local_markers_only\",\"present\":{},\"absentCount\":0}";
                                    }
                                    String str2113 = (String) obj9;
                                    if (zIsOemEngineOwned) {
                                        z25 = r18 == true ? 1 : 0;
                                    } else {
                                        z25 = r18 == true ? 1 : 0;
                                    }
                                    LedgerVerdict ledgerVerdict115 = new LedgerVerdict(file, r24, prepProgress2, z12, obj8, leaseProof2, cleanRecovery3, engineResumeComputeEngineResume, z26, z27, z25, zEvaluateEngineCancelled, z22, z19, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot, z18, map.containsKey("preflight.ok"), map.containsKey("probe.boot"), map.containsKey(obj7), map.containsKey("quarantine.requested"), map.containsKey("root.requested"), zIsRegular2, rawJobDiskFacts.sourceSlot, str3, str7, rawJobDiskFacts.writtenBootCount, bool5, r96, iIntValue, rawJobDiskFacts.statusJsonRaw, z20, z21, zEvaluateIncompleteLauncherPrepare, z23, str2113);
                                    ledgerVerdict115.contextToken = new ErrorState(rawJobDiskFacts, ledgerQuery);
                                    return ledgerVerdict115;
                                }
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            workerObservation = WorkerObservation.RUNNING_THIS_JOB;
                            r55 = workerObservation10;
                            r19 = bool2;
                            str14 = null;
                            workerObservation10 = workerObservation;
                            String str1110 = ledgerQuery.currentSlot;
                            if (bool5 == null) {
                                ?? r115 = r19;
                                r95 = r115;
                                r6 = r115;
                            } else {
                                r95 = r19;
                                r6 = bool5;
                            }
                            file = file3;
                            r18 = str14;
                            z17 = zEvaluateEngineCancelled;
                            Object obj112 = obj2;
                            z18 = z;
                            leaseProof2 = leaseProof;
                            ?? r914 = r55;
                            workerObservation5 = workerObservation10;
                            engineResumeComputeEngineResume = computeEngineResume(rawJobDiskFacts, romProfile, workerObservation5, str5, str1110, r6, z17, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot3, z18, z10, z12, z214);
                            if (romProfile == null) {
                                z19 = r18 == true ? 1 : 0;
                            } else {
                                z19 = r18 == true ? 1 : 0;
                            }
                            list = OEM_UPDATE_STARTED_MARKERS;
                            if (list == null) {
                                it3 = list.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        if (str12 != null) {
                                            char[] cArr115 = new char[1];
                                            cArr115[r18 == true ? 1 : 0] = '\n';
                                            strTrimEnd = StringsKt.trimEnd(str12, cArr115);
                                            if (strTrimEnd != null) {
                                                strSubstringAfterLast$default2 = StringsKt.substringAfterLast$default(strTrimEnd, '\n');
                                            } else {
                                                strSubstringAfterLast$default2 = null;
                                            }
                                        } else {
                                            strSubstringAfterLast$default2 = null;
                                        }
                                        if (strSubstringAfterLast$default2 == null) {
                                            strSubstringAfterLast$default2 = "";
                                        }
                                        zContains = OEM_UPDATE_STARTED_STEPS.contains(strSubstringAfterLast$default2);
                                    } else if (rawJobDiskFacts.has((String) it3.next())) {
                                        zContains = true;
                                    }
                                }
                            } else {
                                it3 = list.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        if (str12 != null) {
                                            char[] cArr116 = new char[1];
                                            cArr116[r18 == true ? 1 : 0] = '\n';
                                            strTrimEnd = StringsKt.trimEnd(str12, cArr116);
                                            if (strTrimEnd != null) {
                                                strSubstringAfterLast$default2 = StringsKt.substringAfterLast$default(strTrimEnd, '\n');
                                            } else {
                                                strSubstringAfterLast$default2 = null;
                                            }
                                        } else {
                                            strSubstringAfterLast$default2 = null;
                                        }
                                        if (strSubstringAfterLast$default2 == null) {
                                            strSubstringAfterLast$default2 = "";
                                        }
                                        zContains = OEM_UPDATE_STARTED_STEPS.contains(strSubstringAfterLast$default2);
                                    } else if (rawJobDiskFacts.has((String) it3.next())) {
                                        zContains = true;
                                    }
                                }
                            }
                            file2 = file;
                            zEvaluateIncompleteLauncherPrepare = evaluateIncompleteLauncherPrepare(file2, rawJobDiskFacts, ledgerQuery.allowLauncherRecovery);
                            if (zEvaluateIncompleteLauncherPrepare) {
                                prepProgress = PrepProgress.KEEP_LAUNCHER_INTENT_INTERRUPTED;
                                str7 = str5;
                                map = map2;
                                obj6 = "users.prepared.json";
                            } else {
                                map = map2;
                                if (map.containsKey("users.before.json")) {
                                    obj6 = "users.prepared.json";
                                    if (map.containsKey(obj6)) {
                                    }
                                } else {
                                    str7 = str5;
                                    obj6 = "users.prepared.json";
                                }
                                str7 = str5;
                                str7 = str5;
                                str7 = str5;
                                str7 = str5;
                                str7 = str5;
                                str7 = str5;
                                str7 = str5;
                                str7 = str5;
                                str7 = str5;
                                str7 = str5;
                                prepProgress = PrepProgress.KEEP_STAGED;
                            }
                            prepProgress2 = prepProgress;
                            if (z2) {
                                ledgerStage = LedgerStage.COMMITTED;
                            } else {
                                if (z17) {
                                    if (zIsRegular2) {
                                        ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                                    } else {
                                        if (engineResumeComputeEngineResume.getSupportOnly()) {
                                            r4 = r95;
                                            ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                                        } else {
                                            r4 = r95;
                                            ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                                        }
                                        r96 = r4;
                                    }
                                    ledgerStage2 = ledgerStage;
                                    if (z2) {
                                        obj7 = "worker.requested";
                                        z20 = r18 == true ? 1 : 0;
                                    } else {
                                        obj7 = "worker.requested";
                                        z20 = r18 == true ? 1 : 0;
                                    }
                                    if (z2) {
                                        z21 = true;
                                    } else {
                                        z21 = true;
                                    }
                                    if (z2) {
                                        z22 = zContains;
                                        z23 = r18 == true ? 1 : 0;
                                    } else {
                                        z22 = zContains;
                                        z23 = r18 == true ? 1 : 0;
                                    }
                                    if (romProfile != null) {
                                        arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2));
                                        it6 = list2.iterator();
                                        while (it6.hasNext()) {
                                            arrayList3.add(((RomImage) it6.next()).name);
                                        }
                                        list3 = arrayList3;
                                    }
                                    if (list3 == null) {
                                        list3 = list4;
                                    }
                                    if (list3.size() <= 128) {
                                        if (list3.isEmpty()) {
                                            while (r2.hasNext()) {
                                                patternCompile = Pattern.compile("[A-Za-z0-9_]{1,64}");
                                                patternCompile.getClass();
                                                str18.getClass();
                                                if (patternCompile.matcher(str18).matches()) {
                                                }
                                            }
                                        }
                                        if (rawJobDiskFacts.isDirectory) {
                                            throw new IllegalArgumentException("Failed requirement.");
                                        }
                                        List list119 = BASE_DIAGNOSTIC_MARKER_NAMES;
                                        arrayList2 = new ArrayList();
                                        workerObservation5 = workerObservation5;
                                        ledgerStage2 = ledgerStage2;
                                        while (r11.hasNext()) {
                                            workerObservation9 = workerObservation5;
                                            StringBuilder sb115 = new StringBuilder();
                                            sb115.append(str19);
                                            ledgerStage6 = ledgerStage2;
                                            sb115.append(".requested");
                                            CollectionsKt__MutableCollectionsKt.addAll(UnsignedKt.listOf((Object[]) new String[]{sb115.toString(), str19 + ".ok"}), arrayList2);
                                            workerObservation5 = workerObservation9;
                                            ledgerStage2 = ledgerStage6;
                                        }
                                        workerObservation9 = workerObservation5;
                                        ledgerStage6 = ledgerStage2;
                                        ArrayList arrayListPlus118 = CollectionsKt.plus((Collection) list119, (Iterable) arrayList2);
                                        if (rawJobDiskFacts.isOemContract) {
                                            list4 = OEM_DIAGNOSTIC_MARKER_NAMES;
                                        }
                                        List listDistinct115 = CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayListPlus118, (Iterable) list4));
                                        jSONObject = new JSONObject();
                                        it4 = listDistinct115.iterator();
                                        i3 = r18 == true ? 1 : 0;
                                        while (it4.hasNext()) {
                                            str8 = (String) it4.next();
                                            diskEntryMeta = (DiskEntryMeta) rawJobDiskFacts.entries.get(str8);
                                            if (diskEntryMeta == null) {
                                                i3++;
                                                it5 = it4;
                                                zEvaluateEngineCancelled = z17;
                                            } else {
                                                iOrdinal = diskEntryMeta.kind.ordinal();
                                                if (iOrdinal != 0) {
                                                    it5 = it4;
                                                    if (iOrdinal != 1) {
                                                        str9 = "other";
                                                    } else {
                                                        str9 = "symlink";
                                                    }
                                                } else {
                                                    it5 = it4;
                                                    str9 = "file";
                                                }
                                                zEvaluateEngineCancelled = z17;
                                                jSONObject = jSONObject;
                                                jSONObject.put(str8, str9 + ":" + diskEntryMeta.size + ":" + diskEntryMeta.mtimeMs);
                                            }
                                            it4 = it5;
                                            z17 = zEvaluateEngineCancelled;
                                            file2 = file2;
                                        }
                                        zEvaluateEngineCancelled = z17;
                                        file = file2;
                                        string = new JSONObject().put("scope", "local_markers_only").put("present", jSONObject).put("absentCount", i3).toString();
                                        string.getClass();
                                        bytes = string.getBytes(Charsets.UTF_8);
                                        bytes.getClass();
                                        if (bytes.length <= 8192) {
                                            throw new IllegalStateException("Check failed.");
                                        }
                                        objCreateFailure3 = string;
                                        obj8 = workerObservation9;
                                        r24 = ledgerStage6;
                                        z24 = objCreateFailure3 instanceof Result.Failure;
                                        obj9 = objCreateFailure3;
                                        if (z24) {
                                            obj9 = "{\"scope\":\"local_markers_only\",\"present\":{},\"absentCount\":0}";
                                        }
                                        String str2114 = (String) obj9;
                                        if (zIsOemEngineOwned) {
                                            z25 = r18 == true ? 1 : 0;
                                        } else {
                                            z25 = r18 == true ? 1 : 0;
                                        }
                                        LedgerVerdict ledgerVerdict116 = new LedgerVerdict(file, r24, prepProgress2, z12, obj8, leaseProof2, cleanRecovery3, engineResumeComputeEngineResume, z26, z27, z25, zEvaluateEngineCancelled, z22, z19, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot, z18, map.containsKey("preflight.ok"), map.containsKey("probe.boot"), map.containsKey(obj7), map.containsKey("quarantine.requested"), map.containsKey("root.requested"), zIsRegular2, rawJobDiskFacts.sourceSlot, str3, str7, rawJobDiskFacts.writtenBootCount, bool5, r96, iIntValue, rawJobDiskFacts.statusJsonRaw, z20, z21, zEvaluateIncompleteLauncherPrepare, z23, str2114);
                                        ledgerVerdict116.contextToken = new ErrorState(rawJobDiskFacts, ledgerQuery);
                                        return ledgerVerdict116;
                                    }
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                ledgerStage = LedgerStage.ENGINE_CANCELLED;
                            }
                            r96 = r95;
                            ledgerStage2 = ledgerStage;
                            if (z2) {
                                obj7 = "worker.requested";
                                z20 = r18 == true ? 1 : 0;
                            } else {
                                obj7 = "worker.requested";
                                z20 = r18 == true ? 1 : 0;
                            }
                            if (z2) {
                                z21 = true;
                            } else {
                                z21 = true;
                            }
                            if (z2) {
                                z22 = zContains;
                                z23 = r18 == true ? 1 : 0;
                            } else {
                                z22 = zContains;
                                z23 = r18 == true ? 1 : 0;
                            }
                            if (romProfile != null) {
                                arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2));
                                it6 = list2.iterator();
                                while (it6.hasNext()) {
                                    arrayList3.add(((RomImage) it6.next()).name);
                                }
                                list3 = arrayList3;
                            }
                            if (list3 == null) {
                                list3 = list4;
                            }
                            if (list3.size() <= 128) {
                                if (list3.isEmpty()) {
                                    while (r2.hasNext()) {
                                        patternCompile = Pattern.compile("[A-Za-z0-9_]{1,64}");
                                        patternCompile.getClass();
                                        str18.getClass();
                                        if (patternCompile.matcher(str18).matches()) {
                                        }
                                    }
                                }
                                if (rawJobDiskFacts.isDirectory) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                List list1110 = BASE_DIAGNOSTIC_MARKER_NAMES;
                                arrayList2 = new ArrayList();
                                workerObservation5 = workerObservation5;
                                ledgerStage2 = ledgerStage2;
                                while (r11.hasNext()) {
                                    workerObservation9 = workerObservation5;
                                    StringBuilder sb116 = new StringBuilder();
                                    sb116.append(str19);
                                    ledgerStage6 = ledgerStage2;
                                    sb116.append(".requested");
                                    CollectionsKt__MutableCollectionsKt.addAll(UnsignedKt.listOf((Object[]) new String[]{sb116.toString(), str19 + ".ok"}), arrayList2);
                                    workerObservation5 = workerObservation9;
                                    ledgerStage2 = ledgerStage6;
                                }
                                workerObservation9 = workerObservation5;
                                ledgerStage6 = ledgerStage2;
                                ArrayList arrayListPlus119 = CollectionsKt.plus((Collection) list1110, (Iterable) arrayList2);
                                if (rawJobDiskFacts.isOemContract) {
                                    list4 = OEM_DIAGNOSTIC_MARKER_NAMES;
                                }
                                List listDistinct116 = CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayListPlus119, (Iterable) list4));
                                jSONObject = new JSONObject();
                                it4 = listDistinct116.iterator();
                                i3 = r18 == true ? 1 : 0;
                                while (it4.hasNext()) {
                                    str8 = (String) it4.next();
                                    diskEntryMeta = (DiskEntryMeta) rawJobDiskFacts.entries.get(str8);
                                    if (diskEntryMeta == null) {
                                        i3++;
                                        it5 = it4;
                                        zEvaluateEngineCancelled = z17;
                                    } else {
                                        iOrdinal = diskEntryMeta.kind.ordinal();
                                        if (iOrdinal != 0) {
                                            it5 = it4;
                                            if (iOrdinal != 1) {
                                                str9 = "other";
                                            } else {
                                                str9 = "symlink";
                                            }
                                        } else {
                                            it5 = it4;
                                            str9 = "file";
                                        }
                                        zEvaluateEngineCancelled = z17;
                                        jSONObject = jSONObject;
                                        jSONObject.put(str8, str9 + ":" + diskEntryMeta.size + ":" + diskEntryMeta.mtimeMs);
                                    }
                                    it4 = it5;
                                    z17 = zEvaluateEngineCancelled;
                                    file2 = file2;
                                }
                                zEvaluateEngineCancelled = z17;
                                file = file2;
                                string = new JSONObject().put("scope", "local_markers_only").put("present", jSONObject).put("absentCount", i3).toString();
                                string.getClass();
                                bytes = string.getBytes(Charsets.UTF_8);
                                bytes.getClass();
                                if (bytes.length <= 8192) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                objCreateFailure3 = string;
                                obj8 = workerObservation9;
                                r24 = ledgerStage6;
                                z24 = objCreateFailure3 instanceof Result.Failure;
                                obj9 = objCreateFailure3;
                                if (z24) {
                                    obj9 = "{\"scope\":\"local_markers_only\",\"present\":{},\"absentCount\":0}";
                                }
                                String str2115 = (String) obj9;
                                if (zIsOemEngineOwned) {
                                    z25 = r18 == true ? 1 : 0;
                                } else {
                                    z25 = r18 == true ? 1 : 0;
                                }
                                LedgerVerdict ledgerVerdict117 = new LedgerVerdict(file, r24, prepProgress2, z12, obj8, leaseProof2, cleanRecovery3, engineResumeComputeEngineResume, z26, z27, z25, zEvaluateEngineCancelled, z22, z19, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot, z18, map.containsKey("preflight.ok"), map.containsKey("probe.boot"), map.containsKey(obj7), map.containsKey("quarantine.requested"), map.containsKey("root.requested"), zIsRegular2, rawJobDiskFacts.sourceSlot, str3, str7, rawJobDiskFacts.writtenBootCount, bool5, r96, iIntValue, rawJobDiskFacts.statusJsonRaw, z20, z21, zEvaluateIncompleteLauncherPrepare, z23, str2115);
                                ledgerVerdict117.contextToken = new ErrorState(rawJobDiskFacts, ledgerQuery);
                                return ledgerVerdict117;
                            }
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        leaseProof = leaseProof3;
                        if (!rawJobDiskFacts.has((String) it.next())) {
                            leaseProof3 = leaseProof;
                        }
                    }
                }
                if (!z28) {
                    workerObservation = WorkerObservation.RUNNING_THIS_JOB;
                    if (workerObservation10 == workerObservation) {
                        if (cleanRecovery3.isRetryableAbortOrReboot()) {
                            workerObservation = WorkerObservation.IDLE;
                            if (workerObservation10 != workerObservation) {
                                workerObservation = WorkerObservation.NOT_STARTED;
                            }
                        } else if (!z13) {
                            workerObservation = WorkerObservation.IDLE;
                        } else if (ledgerQuery.bridgeRetained) {
                            r55 = workerObservation10;
                            r19 = bool2;
                            str14 = null;
                        } else {
                            JSONObject jSONObject8 = ledgerQuery.dormantSecondaryTrial;
                            zEvaluateVivoSm31CleanRollback = evaluateVivoSm31CleanRollback(rawJobDiskFacts);
                            if (zEvaluateVivoSm31CleanRollback) {
                            }
                            r57 = workerObservation10;
                            r110 = bool2;
                            str14 = null;
                            workerObservation3 = WorkerObservation.NOT_STARTED;
                            workerObservation10 = workerObservation3;
                            r19 = r110;
                            r55 = r57;
                        }
                    }
                    String str1111 = ledgerQuery.currentSlot;
                    if (bool5 == null) {
                        ?? r116 = r19;
                        r95 = r116;
                        r6 = r116;
                    } else {
                        r95 = r19;
                        r6 = bool5;
                    }
                    file = file3;
                    r18 = str14;
                    z17 = zEvaluateEngineCancelled;
                    Object obj113 = obj2;
                    z18 = z;
                    leaseProof2 = leaseProof;
                    ?? r915 = r55;
                    workerObservation5 = workerObservation10;
                    engineResumeComputeEngineResume = computeEngineResume(rawJobDiskFacts, romProfile, workerObservation5, str5, str1111, r6, z17, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot3, z18, z10, z12, z214);
                    if (romProfile == null) {
                        z19 = r18 == true ? 1 : 0;
                    } else {
                        z19 = r18 == true ? 1 : 0;
                    }
                    list = OEM_UPDATE_STARTED_MARKERS;
                    if (list == null) {
                        it3 = list.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                if (str12 != null) {
                                    char[] cArr117 = new char[1];
                                    cArr117[r18 == true ? 1 : 0] = '\n';
                                    strTrimEnd = StringsKt.trimEnd(str12, cArr117);
                                    if (strTrimEnd != null) {
                                        strSubstringAfterLast$default2 = StringsKt.substringAfterLast$default(strTrimEnd, '\n');
                                    } else {
                                        strSubstringAfterLast$default2 = null;
                                    }
                                } else {
                                    strSubstringAfterLast$default2 = null;
                                }
                                if (strSubstringAfterLast$default2 == null) {
                                    strSubstringAfterLast$default2 = "";
                                }
                                zContains = OEM_UPDATE_STARTED_STEPS.contains(strSubstringAfterLast$default2);
                            } else if (rawJobDiskFacts.has((String) it3.next())) {
                                zContains = true;
                            }
                        }
                    } else {
                        it3 = list.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                if (str12 != null) {
                                    char[] cArr118 = new char[1];
                                    cArr118[r18 == true ? 1 : 0] = '\n';
                                    strTrimEnd = StringsKt.trimEnd(str12, cArr118);
                                    if (strTrimEnd != null) {
                                        strSubstringAfterLast$default2 = StringsKt.substringAfterLast$default(strTrimEnd, '\n');
                                    } else {
                                        strSubstringAfterLast$default2 = null;
                                    }
                                } else {
                                    strSubstringAfterLast$default2 = null;
                                }
                                if (strSubstringAfterLast$default2 == null) {
                                    strSubstringAfterLast$default2 = "";
                                }
                                zContains = OEM_UPDATE_STARTED_STEPS.contains(strSubstringAfterLast$default2);
                            } else if (rawJobDiskFacts.has((String) it3.next())) {
                                zContains = true;
                            }
                        }
                    }
                    file2 = file;
                    zEvaluateIncompleteLauncherPrepare = evaluateIncompleteLauncherPrepare(file2, rawJobDiskFacts, ledgerQuery.allowLauncherRecovery);
                    if (zEvaluateIncompleteLauncherPrepare) {
                        prepProgress = PrepProgress.KEEP_LAUNCHER_INTENT_INTERRUPTED;
                        str7 = str5;
                        map = map2;
                        obj6 = "users.prepared.json";
                    } else {
                        map = map2;
                        if (map.containsKey("users.before.json")) {
                            obj6 = "users.prepared.json";
                            if (map.containsKey(obj6)) {
                            }
                        } else {
                            str7 = str5;
                            obj6 = "users.prepared.json";
                        }
                        str7 = str5;
                        str7 = str5;
                        str7 = str5;
                        str7 = str5;
                        str7 = str5;
                        str7 = str5;
                        str7 = str5;
                        str7 = str5;
                        str7 = str5;
                        str7 = str5;
                        prepProgress = PrepProgress.KEEP_STAGED;
                    }
                    prepProgress2 = prepProgress;
                    if (z2) {
                        ledgerStage = LedgerStage.COMMITTED;
                    } else {
                        if (z17) {
                            if (zIsRegular2) {
                                ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                            } else {
                                if (engineResumeComputeEngineResume.getSupportOnly()) {
                                    r4 = r95;
                                    ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                                } else {
                                    r4 = r95;
                                    ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                                }
                                r96 = r4;
                            }
                            ledgerStage2 = ledgerStage;
                            if (z2) {
                                obj7 = "worker.requested";
                                z20 = r18 == true ? 1 : 0;
                            } else {
                                obj7 = "worker.requested";
                                z20 = r18 == true ? 1 : 0;
                            }
                            if (z2) {
                                z21 = true;
                            } else {
                                z21 = true;
                            }
                            if (z2) {
                                z22 = zContains;
                                z23 = r18 == true ? 1 : 0;
                            } else {
                                z22 = zContains;
                                z23 = r18 == true ? 1 : 0;
                            }
                            if (romProfile != null) {
                                arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2));
                                it6 = list2.iterator();
                                while (it6.hasNext()) {
                                    arrayList3.add(((RomImage) it6.next()).name);
                                }
                                list3 = arrayList3;
                            }
                            if (list3 == null) {
                                list3 = list4;
                            }
                            if (list3.size() <= 128) {
                                if (list3.isEmpty()) {
                                    while (r2.hasNext()) {
                                        patternCompile = Pattern.compile("[A-Za-z0-9_]{1,64}");
                                        patternCompile.getClass();
                                        str18.getClass();
                                        if (patternCompile.matcher(str18).matches()) {
                                        }
                                    }
                                }
                                if (rawJobDiskFacts.isDirectory) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                List list1111 = BASE_DIAGNOSTIC_MARKER_NAMES;
                                arrayList2 = new ArrayList();
                                workerObservation5 = workerObservation5;
                                ledgerStage2 = ledgerStage2;
                                while (r11.hasNext()) {
                                    workerObservation9 = workerObservation5;
                                    StringBuilder sb117 = new StringBuilder();
                                    sb117.append(str19);
                                    ledgerStage6 = ledgerStage2;
                                    sb117.append(".requested");
                                    CollectionsKt__MutableCollectionsKt.addAll(UnsignedKt.listOf((Object[]) new String[]{sb117.toString(), str19 + ".ok"}), arrayList2);
                                    workerObservation5 = workerObservation9;
                                    ledgerStage2 = ledgerStage6;
                                }
                                workerObservation9 = workerObservation5;
                                ledgerStage6 = ledgerStage2;
                                ArrayList arrayListPlus1110 = CollectionsKt.plus((Collection) list1111, (Iterable) arrayList2);
                                if (rawJobDiskFacts.isOemContract) {
                                    list4 = OEM_DIAGNOSTIC_MARKER_NAMES;
                                }
                                List listDistinct117 = CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayListPlus1110, (Iterable) list4));
                                jSONObject = new JSONObject();
                                it4 = listDistinct117.iterator();
                                i3 = r18 == true ? 1 : 0;
                                while (it4.hasNext()) {
                                    str8 = (String) it4.next();
                                    diskEntryMeta = (DiskEntryMeta) rawJobDiskFacts.entries.get(str8);
                                    if (diskEntryMeta == null) {
                                        i3++;
                                        it5 = it4;
                                        zEvaluateEngineCancelled = z17;
                                    } else {
                                        iOrdinal = diskEntryMeta.kind.ordinal();
                                        if (iOrdinal != 0) {
                                            it5 = it4;
                                            if (iOrdinal != 1) {
                                                str9 = "other";
                                            } else {
                                                str9 = "symlink";
                                            }
                                        } else {
                                            it5 = it4;
                                            str9 = "file";
                                        }
                                        zEvaluateEngineCancelled = z17;
                                        jSONObject = jSONObject;
                                        jSONObject.put(str8, str9 + ":" + diskEntryMeta.size + ":" + diskEntryMeta.mtimeMs);
                                    }
                                    it4 = it5;
                                    z17 = zEvaluateEngineCancelled;
                                    file2 = file2;
                                }
                                zEvaluateEngineCancelled = z17;
                                file = file2;
                                string = new JSONObject().put("scope", "local_markers_only").put("present", jSONObject).put("absentCount", i3).toString();
                                string.getClass();
                                bytes = string.getBytes(Charsets.UTF_8);
                                bytes.getClass();
                                if (bytes.length <= 8192) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                objCreateFailure3 = string;
                                obj8 = workerObservation9;
                                r24 = ledgerStage6;
                                z24 = objCreateFailure3 instanceof Result.Failure;
                                obj9 = objCreateFailure3;
                                if (z24) {
                                    obj9 = "{\"scope\":\"local_markers_only\",\"present\":{},\"absentCount\":0}";
                                }
                                String str2116 = (String) obj9;
                                if (zIsOemEngineOwned) {
                                    z25 = r18 == true ? 1 : 0;
                                } else {
                                    z25 = r18 == true ? 1 : 0;
                                }
                                LedgerVerdict ledgerVerdict118 = new LedgerVerdict(file, r24, prepProgress2, z12, obj8, leaseProof2, cleanRecovery3, engineResumeComputeEngineResume, z26, z27, z25, zEvaluateEngineCancelled, z22, z19, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot, z18, map.containsKey("preflight.ok"), map.containsKey("probe.boot"), map.containsKey(obj7), map.containsKey("quarantine.requested"), map.containsKey("root.requested"), zIsRegular2, rawJobDiskFacts.sourceSlot, str3, str7, rawJobDiskFacts.writtenBootCount, bool5, r96, iIntValue, rawJobDiskFacts.statusJsonRaw, z20, z21, zEvaluateIncompleteLauncherPrepare, z23, str2116);
                                ledgerVerdict118.contextToken = new ErrorState(rawJobDiskFacts, ledgerQuery);
                                return ledgerVerdict118;
                            }
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        ledgerStage = LedgerStage.ENGINE_CANCELLED;
                    }
                    r96 = r95;
                    ledgerStage2 = ledgerStage;
                    if (z2) {
                        obj7 = "worker.requested";
                        z20 = r18 == true ? 1 : 0;
                    } else {
                        obj7 = "worker.requested";
                        z20 = r18 == true ? 1 : 0;
                    }
                    if (z2) {
                        z21 = true;
                    } else {
                        z21 = true;
                    }
                    if (z2) {
                        z22 = zContains;
                        z23 = r18 == true ? 1 : 0;
                    } else {
                        z22 = zContains;
                        z23 = r18 == true ? 1 : 0;
                    }
                    if (romProfile != null) {
                        arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2));
                        it6 = list2.iterator();
                        while (it6.hasNext()) {
                            arrayList3.add(((RomImage) it6.next()).name);
                        }
                        list3 = arrayList3;
                    }
                    if (list3 == null) {
                        list3 = list4;
                    }
                    if (list3.size() <= 128) {
                        if (list3.isEmpty()) {
                            while (r2.hasNext()) {
                                patternCompile = Pattern.compile("[A-Za-z0-9_]{1,64}");
                                patternCompile.getClass();
                                str18.getClass();
                                if (patternCompile.matcher(str18).matches()) {
                                }
                            }
                        }
                        if (rawJobDiskFacts.isDirectory) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        List list1112 = BASE_DIAGNOSTIC_MARKER_NAMES;
                        arrayList2 = new ArrayList();
                        workerObservation5 = workerObservation5;
                        ledgerStage2 = ledgerStage2;
                        while (r11.hasNext()) {
                            workerObservation9 = workerObservation5;
                            StringBuilder sb118 = new StringBuilder();
                            sb118.append(str19);
                            ledgerStage6 = ledgerStage2;
                            sb118.append(".requested");
                            CollectionsKt__MutableCollectionsKt.addAll(UnsignedKt.listOf((Object[]) new String[]{sb118.toString(), str19 + ".ok"}), arrayList2);
                            workerObservation5 = workerObservation9;
                            ledgerStage2 = ledgerStage6;
                        }
                        workerObservation9 = workerObservation5;
                        ledgerStage6 = ledgerStage2;
                        ArrayList arrayListPlus1111 = CollectionsKt.plus((Collection) list1112, (Iterable) arrayList2);
                        if (rawJobDiskFacts.isOemContract) {
                            list4 = OEM_DIAGNOSTIC_MARKER_NAMES;
                        }
                        List listDistinct118 = CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayListPlus1111, (Iterable) list4));
                        jSONObject = new JSONObject();
                        it4 = listDistinct118.iterator();
                        i3 = r18 == true ? 1 : 0;
                        while (it4.hasNext()) {
                            str8 = (String) it4.next();
                            diskEntryMeta = (DiskEntryMeta) rawJobDiskFacts.entries.get(str8);
                            if (diskEntryMeta == null) {
                                i3++;
                                it5 = it4;
                                zEvaluateEngineCancelled = z17;
                            } else {
                                iOrdinal = diskEntryMeta.kind.ordinal();
                                if (iOrdinal != 0) {
                                    it5 = it4;
                                    if (iOrdinal != 1) {
                                        str9 = "other";
                                    } else {
                                        str9 = "symlink";
                                    }
                                } else {
                                    it5 = it4;
                                    str9 = "file";
                                }
                                zEvaluateEngineCancelled = z17;
                                jSONObject = jSONObject;
                                jSONObject.put(str8, str9 + ":" + diskEntryMeta.size + ":" + diskEntryMeta.mtimeMs);
                            }
                            it4 = it5;
                            z17 = zEvaluateEngineCancelled;
                            file2 = file2;
                        }
                        zEvaluateEngineCancelled = z17;
                        file = file2;
                        string = new JSONObject().put("scope", "local_markers_only").put("present", jSONObject).put("absentCount", i3).toString();
                        string.getClass();
                        bytes = string.getBytes(Charsets.UTF_8);
                        bytes.getClass();
                        if (bytes.length <= 8192) {
                            throw new IllegalStateException("Check failed.");
                        }
                        objCreateFailure3 = string;
                        obj8 = workerObservation9;
                        r24 = ledgerStage6;
                        z24 = objCreateFailure3 instanceof Result.Failure;
                        obj9 = objCreateFailure3;
                        if (z24) {
                            obj9 = "{\"scope\":\"local_markers_only\",\"present\":{},\"absentCount\":0}";
                        }
                        String str2117 = (String) obj9;
                        if (zIsOemEngineOwned) {
                            z25 = r18 == true ? 1 : 0;
                        } else {
                            z25 = r18 == true ? 1 : 0;
                        }
                        LedgerVerdict ledgerVerdict119 = new LedgerVerdict(file, r24, prepProgress2, z12, obj8, leaseProof2, cleanRecovery3, engineResumeComputeEngineResume, z26, z27, z25, zEvaluateEngineCancelled, z22, z19, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot, z18, map.containsKey("preflight.ok"), map.containsKey("probe.boot"), map.containsKey(obj7), map.containsKey("quarantine.requested"), map.containsKey("root.requested"), zIsRegular2, rawJobDiskFacts.sourceSlot, str3, str7, rawJobDiskFacts.writtenBootCount, bool5, r96, iIntValue, rawJobDiskFacts.statusJsonRaw, z20, z21, zEvaluateIncompleteLauncherPrepare, z23, str2117);
                        ledgerVerdict119.contextToken = new ErrorState(rawJobDiskFacts, ledgerQuery);
                        return ledgerVerdict119;
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                workerObservation = WorkerObservation.RUNNING_THIS_JOB;
                if (z2) {
                    ledgerStage = LedgerStage.COMMITTED;
                } else {
                    if (z17) {
                        if (zIsRegular2) {
                            ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                        } else {
                            if (engineResumeComputeEngineResume.getSupportOnly()) {
                                r4 = r95;
                                ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                            } else {
                                r4 = r95;
                                ledgerStage = LedgerStage.STOPPED_NEEDS_SUPPORT;
                            }
                            r96 = r4;
                        }
                        ledgerStage2 = ledgerStage;
                        if (z2) {
                            obj7 = "worker.requested";
                            z20 = r18 == true ? 1 : 0;
                        } else {
                            obj7 = "worker.requested";
                            z20 = r18 == true ? 1 : 0;
                        }
                        if (z2) {
                            z21 = true;
                        } else {
                            z21 = true;
                        }
                        if (z2) {
                            z22 = zContains;
                            z23 = r18 == true ? 1 : 0;
                        } else {
                            z22 = zContains;
                            z23 = r18 == true ? 1 : 0;
                        }
                        if (romProfile != null) {
                            arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2));
                            it6 = list2.iterator();
                            while (it6.hasNext()) {
                                arrayList3.add(((RomImage) it6.next()).name);
                            }
                            list3 = arrayList3;
                        }
                        if (list3 == null) {
                            list3 = list4;
                        }
                        if (list3.size() <= 128) {
                            if (list3.isEmpty()) {
                                while (r2.hasNext()) {
                                    patternCompile = Pattern.compile("[A-Za-z0-9_]{1,64}");
                                    patternCompile.getClass();
                                    str18.getClass();
                                    if (patternCompile.matcher(str18).matches()) {
                                    }
                                }
                            }
                            if (rawJobDiskFacts.isDirectory) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            List list1113 = BASE_DIAGNOSTIC_MARKER_NAMES;
                            arrayList2 = new ArrayList();
                            workerObservation5 = workerObservation5;
                            ledgerStage2 = ledgerStage2;
                            while (r11.hasNext()) {
                                workerObservation9 = workerObservation5;
                                StringBuilder sb119 = new StringBuilder();
                                sb119.append(str19);
                                ledgerStage6 = ledgerStage2;
                                sb119.append(".requested");
                                CollectionsKt__MutableCollectionsKt.addAll(UnsignedKt.listOf((Object[]) new String[]{sb119.toString(), str19 + ".ok"}), arrayList2);
                                workerObservation5 = workerObservation9;
                                ledgerStage2 = ledgerStage6;
                            }
                            workerObservation9 = workerObservation5;
                            ledgerStage6 = ledgerStage2;
                            ArrayList arrayListPlus1112 = CollectionsKt.plus((Collection) list1113, (Iterable) arrayList2);
                            if (rawJobDiskFacts.isOemContract) {
                                list4 = OEM_DIAGNOSTIC_MARKER_NAMES;
                            }
                            List listDistinct119 = CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayListPlus1112, (Iterable) list4));
                            jSONObject = new JSONObject();
                            it4 = listDistinct119.iterator();
                            i3 = r18 == true ? 1 : 0;
                            while (it4.hasNext()) {
                                str8 = (String) it4.next();
                                diskEntryMeta = (DiskEntryMeta) rawJobDiskFacts.entries.get(str8);
                                if (diskEntryMeta == null) {
                                    i3++;
                                    it5 = it4;
                                    zEvaluateEngineCancelled = z17;
                                } else {
                                    iOrdinal = diskEntryMeta.kind.ordinal();
                                    if (iOrdinal != 0) {
                                        it5 = it4;
                                        if (iOrdinal != 1) {
                                            str9 = "other";
                                        } else {
                                            str9 = "symlink";
                                        }
                                    } else {
                                        it5 = it4;
                                        str9 = "file";
                                    }
                                    zEvaluateEngineCancelled = z17;
                                    jSONObject = jSONObject;
                                    jSONObject.put(str8, str9 + ":" + diskEntryMeta.size + ":" + diskEntryMeta.mtimeMs);
                                }
                                it4 = it5;
                                z17 = zEvaluateEngineCancelled;
                                file2 = file2;
                            }
                            zEvaluateEngineCancelled = z17;
                            file = file2;
                            string = new JSONObject().put("scope", "local_markers_only").put("present", jSONObject).put("absentCount", i3).toString();
                            string.getClass();
                            bytes = string.getBytes(Charsets.UTF_8);
                            bytes.getClass();
                            if (bytes.length <= 8192) {
                                throw new IllegalStateException("Check failed.");
                            }
                            objCreateFailure3 = string;
                            obj8 = workerObservation9;
                            r24 = ledgerStage6;
                            z24 = objCreateFailure3 instanceof Result.Failure;
                            obj9 = objCreateFailure3;
                            if (z24) {
                                obj9 = "{\"scope\":\"local_markers_only\",\"present\":{},\"absentCount\":0}";
                            }
                            String str2118 = (String) obj9;
                            if (zIsOemEngineOwned) {
                                z25 = r18 == true ? 1 : 0;
                            } else {
                                z25 = r18 == true ? 1 : 0;
                            }
                            LedgerVerdict ledgerVerdict1110 = new LedgerVerdict(file, r24, prepProgress2, z12, obj8, leaseProof2, cleanRecovery3, engineResumeComputeEngineResume, z26, z27, z25, zEvaluateEngineCancelled, z22, z19, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot, z18, map.containsKey("preflight.ok"), map.containsKey("probe.boot"), map.containsKey(obj7), map.containsKey("quarantine.requested"), map.containsKey("root.requested"), zIsRegular2, rawJobDiskFacts.sourceSlot, str3, str7, rawJobDiskFacts.writtenBootCount, bool5, r96, iIntValue, rawJobDiskFacts.statusJsonRaw, z20, z21, zEvaluateIncompleteLauncherPrepare, z23, str2118);
                            ledgerVerdict1110.contextToken = new ErrorState(rawJobDiskFacts, ledgerQuery);
                            return ledgerVerdict1110;
                        }
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    ledgerStage = LedgerStage.ENGINE_CANCELLED;
                }
                if (list3.size() <= 128) {
                    if (list3.isEmpty()) {
                        while (r2.hasNext()) {
                            patternCompile = Pattern.compile("[A-Za-z0-9_]{1,64}");
                            patternCompile.getClass();
                            str18.getClass();
                            if (patternCompile.matcher(str18).matches()) {
                            }
                        }
                    }
                    if (rawJobDiskFacts.isDirectory) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    List list1114 = BASE_DIAGNOSTIC_MARKER_NAMES;
                    arrayList2 = new ArrayList();
                    workerObservation5 = workerObservation5;
                    ledgerStage2 = ledgerStage2;
                    while (r11.hasNext()) {
                        workerObservation9 = workerObservation5;
                        StringBuilder sb1110 = new StringBuilder();
                        sb1110.append(str19);
                        ledgerStage6 = ledgerStage2;
                        sb1110.append(".requested");
                        CollectionsKt__MutableCollectionsKt.addAll(UnsignedKt.listOf((Object[]) new String[]{sb1110.toString(), str19 + ".ok"}), arrayList2);
                        workerObservation5 = workerObservation9;
                        ledgerStage2 = ledgerStage6;
                    }
                    workerObservation9 = workerObservation5;
                    ledgerStage6 = ledgerStage2;
                    ArrayList arrayListPlus1113 = CollectionsKt.plus((Collection) list1114, (Iterable) arrayList2);
                    if (rawJobDiskFacts.isOemContract) {
                        list4 = OEM_DIAGNOSTIC_MARKER_NAMES;
                    }
                    List listDistinct1110 = CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayListPlus1113, (Iterable) list4));
                    jSONObject = new JSONObject();
                    it4 = listDistinct1110.iterator();
                    i3 = r18 == true ? 1 : 0;
                    while (it4.hasNext()) {
                        str8 = (String) it4.next();
                        diskEntryMeta = (DiskEntryMeta) rawJobDiskFacts.entries.get(str8);
                        if (diskEntryMeta == null) {
                            i3++;
                            it5 = it4;
                            zEvaluateEngineCancelled = z17;
                        } else {
                            iOrdinal = diskEntryMeta.kind.ordinal();
                            if (iOrdinal != 0) {
                                it5 = it4;
                                if (iOrdinal != 1) {
                                    str9 = "other";
                                } else {
                                    str9 = "symlink";
                                }
                            } else {
                                it5 = it4;
                                str9 = "file";
                            }
                            zEvaluateEngineCancelled = z17;
                            jSONObject = jSONObject;
                            jSONObject.put(str8, str9 + ":" + diskEntryMeta.size + ":" + diskEntryMeta.mtimeMs);
                        }
                        it4 = it5;
                        z17 = zEvaluateEngineCancelled;
                        file2 = file2;
                    }
                    zEvaluateEngineCancelled = z17;
                    file = file2;
                    string = new JSONObject().put("scope", "local_markers_only").put("present", jSONObject).put("absentCount", i3).toString();
                    string.getClass();
                    bytes = string.getBytes(Charsets.UTF_8);
                    bytes.getClass();
                    if (bytes.length <= 8192) {
                        throw new IllegalStateException("Check failed.");
                    }
                    objCreateFailure3 = string;
                    obj8 = workerObservation9;
                    r24 = ledgerStage6;
                    z24 = objCreateFailure3 instanceof Result.Failure;
                    obj9 = objCreateFailure3;
                    if (z24) {
                        obj9 = "{\"scope\":\"local_markers_only\",\"present\":{},\"absentCount\":0}";
                    }
                    String str2119 = (String) obj9;
                    if (zIsOemEngineOwned) {
                        z25 = r18 == true ? 1 : 0;
                    } else {
                        z25 = r18 == true ? 1 : 0;
                    }
                    LedgerVerdict ledgerVerdict1111 = new LedgerVerdict(file, r24, prepProgress2, z12, obj8, leaseProof2, cleanRecovery3, engineResumeComputeEngineResume, z26, z27, z25, zEvaluateEngineCancelled, z22, z19, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot, z18, map.containsKey("preflight.ok"), map.containsKey("probe.boot"), map.containsKey(obj7), map.containsKey("quarantine.requested"), map.containsKey("root.requested"), zIsRegular2, rawJobDiskFacts.sourceSlot, str3, str7, rawJobDiskFacts.writtenBootCount, bool5, r96, iIntValue, rawJobDiskFacts.statusJsonRaw, z20, z21, zEvaluateIncompleteLauncherPrepare, z23, str2119);
                    ledgerVerdict1111.contextToken = new ErrorState(rawJobDiskFacts, ledgerQuery);
                    return ledgerVerdict1111;
                    ledgerStage4 = ledgerStage3;
                    workerObservation8 = workerObservation6;
                    zEvaluateEngineCancelled = z17;
                    workerObservation7 = workerObservation8;
                    ledgerStage5 = ledgerStage4;
                    file = file2;
                    obj10 = workerObservation7;
                    r25 = ledgerStage5;
                    objCreateFailure3 = ResultKt.createFailure(th);
                    obj8 = obj10;
                    r24 = r25;
                    z24 = objCreateFailure3 instanceof Result.Failure;
                    obj9 = objCreateFailure3;
                    if (z24) {
                        obj9 = "{\"scope\":\"local_markers_only\",\"present\":{},\"absentCount\":0}";
                    }
                    String str21110 = (String) obj9;
                    if (zIsOemEngineOwned) {
                        z25 = r18 == true ? 1 : 0;
                    } else {
                        z25 = r18 == true ? 1 : 0;
                    }
                    LedgerVerdict ledgerVerdict1112 = new LedgerVerdict(file, r24, prepProgress2, z12, obj8, leaseProof2, cleanRecovery3, engineResumeComputeEngineResume, z26, z27, z25, zEvaluateEngineCancelled, z22, z19, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot, z18, map.containsKey("preflight.ok"), map.containsKey("probe.boot"), map.containsKey(obj7), map.containsKey("quarantine.requested"), map.containsKey("root.requested"), zIsRegular2, rawJobDiskFacts.sourceSlot, str3, str7, rawJobDiskFacts.writtenBootCount, bool5, r96, iIntValue, rawJobDiskFacts.statusJsonRaw, z20, z21, zEvaluateIncompleteLauncherPrepare, z23, str21110);
                    ledgerVerdict1112.contextToken = new ErrorState(rawJobDiskFacts, ledgerQuery);
                    return ledgerVerdict1112;
                }
                throw new IllegalArgumentException("Failed requirement.");
            } catch (Throwable th10) {
                th = th10;
                obj10 = list3;
                r25 = z2;
                objCreateFailure3 = ResultKt.createFailure(th);
                obj8 = obj10;
                r24 = r25;
            }
        } catch (Throwable th11) {
            th = th11;
            workerObservation6 = workerObservation5;
            ledgerStage3 = ledgerStage2;
        }
        str = rawJobDiskFacts.probeBoot;
        str2 = str == null ? "" : str;
        if (StringsKt.isBlank(strCurrentBootStamp)) {
            boolValueOf = null;
        } else {
            boolValueOf = null;
        }
        bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolValueOf, bool)) {
            str3 = str2;
            bool2 = bool;
        } else {
            str3 = str2;
            bool2 = bool;
        }
        if (boolValueOf2 == null) {
            bool3 = bool2;
        } else {
            bool3 = boolValueOf2;
        }
        ?? r117 = 1;
        zEvaluateVivoUePreKSuccessReboot = evaluateVivoUePreKSuccessReboot(rawJobDiskFacts, strCurrentBootStamp, str11, bool3, !StringsKt.isBlank(str11));
        if (romProfile == null) {
            z = false;
        } else {
            z = false;
        }
        bool4 = ledgerQuery.completedOverride;
        if (bool4 != null) {
            zIsRegular = bool4.booleanValue();
        } else if (romProfile == null) {
            zIsRegular = rawJobDiskFacts.isRegular("done");
        } else {
            zIsRegular = rawJobDiskFacts.isRegular("done");
        }
        z2 = zIsRegular;
        zIsRegular2 = rawJobDiskFacts.isRegular("keep.refused");
        zDetectCrossedWriteBoundary = detectCrossedWriteBoundary(rawJobDiskFacts, romProfile);
        str4 = rawJobDiskFacts.statusJsonRaw;
        if (str4 != null) {
            obj2 = "vivo.trust.failed";
            objCreateFailure = Integer.valueOf(new JSONObject(str4).optInt("pid", 0));
            z3 = objCreateFailure instanceof Result.Failure;
            obj3 = objCreateFailure;
            if (z3) {
                obj3 = 0;
            }
            iIntValue = ((Number) obj3).intValue();
        } else {
            obj2 = "vivo.trust.failed";
            iIntValue = 0;
        }
        if (leaseProof3 instanceof LeaseProof.UnlockedExited) {
            unlockedExited = (LeaseProof.UnlockedExited) leaseProof3;
            zContainsKey = map2.containsKey("engine.cancel.intent");
            if (romProfile != null) {
                str10 = romProfile.hash;
            } else {
                str10 = null;
            }
            if (isVerifiedExitedExecutionLease$app(unlockedExited, zContainsKey, str10, strCurrentBootStamp)) {
                z4 = true;
            } else {
                z4 = false;
            }
        } else {
            z4 = false;
        }
        boolean zEvaluateVivoUePreKSuccessReboot4 = evaluateVivoUePreKSuccessReboot(rawJobDiskFacts, strCurrentBootStamp, str11, boolValueOf2, true);
        if (z2) {
            cleanRecovery = CleanRecovery.NONE;
        } else if (zEvaluateEngineCancelled) {
            cleanRecovery = CleanRecovery.ENGINE_CANCELLED;
        } else if (z28) {
            cleanRecovery = CleanRecovery.NONE;
        } else {
            cleanRecovery = CleanRecovery.NONE;
        }
        set = TIER1_PREWRITE_MARKERS;
        z5 = true;
        bool5 = boolValueOf2;
        boolean z215 = z4;
        str5 = strCurrentBootStamp;
        if (map2.containsKey("ota.prepare.requested")) {
            z6 = true;
        } else {
            z6 = true;
        }
        if (z5) {
            z7 = true;
        } else {
            z7 = true;
        }
        str6 = rawJobDiskFacts.sourceSlot;
        if (str6 != null) {
            lowerCase = str6.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        } else {
            lowerCase = null;
        }
        String lowerCase8 = str11.toLowerCase(Locale.ROOT);
        lowerCase8.getClass();
        if (CollectionsKt.contains(ArraysKt.toSet(new String[]{"a", "b"}), lowerCase)) {
            z8 = true;
        } else {
            z8 = true;
        }
        boolean z37 = z8;
        if (CollectionsKt.contains(ArraysKt.toSet(new String[]{"a", "b"}), lowerCase)) {
            z9 = false;
        } else {
            z9 = false;
        }
        if (evaluateOemPreUpdateAbort(rawJobDiskFacts)) {
            z10 = false;
        } else {
            z10 = false;
        }
        if (z2) {
            z11 = false;
        } else {
            z11 = false;
        }
        cleanRecovery2 = CleanRecovery.NONE;
        if (cleanRecovery != cleanRecovery2) {
            if (z11) {
            }
            cleanRecovery3 = cleanRecovery2;
        } else {
            cleanRecovery3 = cleanRecovery;
        }
        if (zDetectCrossedWriteBoundary) {
            z12 = false;
        } else {
            z12 = false;
        }
        if (z2) {
            z13 = false;
        } else {
            z13 = false;
        }
        r55 = workerObservation10;
        r19 = bool2;
        str14 = null;
        workerObservation10 = workerObservation;
        String str1112 = ledgerQuery.currentSlot;
        if (bool5 == null) {
            ?? r118 = r19;
            r95 = r118;
            r6 = r118;
        } else {
            r95 = r19;
            r6 = bool5;
        }
        file = file3;
        r18 = str14;
        z17 = zEvaluateEngineCancelled;
        Object obj114 = obj2;
        z18 = z;
        leaseProof2 = leaseProof;
        ?? r916 = r55;
        workerObservation5 = workerObservation10;
        engineResumeComputeEngineResume = computeEngineResume(rawJobDiskFacts, romProfile, workerObservation5, str5, str1112, r6, z17, zEvaluateVivoSm31CleanRollback2, zEvaluateVivoUeOverheatAbort, zEvaluateVivoUePreKSuccessReboot4, z18, z10, z12, z215);
        if (romProfile == null) {
            z19 = r18 == true ? 1 : 0;
        } else {
            z19 = r18 == true ? 1 : 0;
        }
        list = OEM_UPDATE_STARTED_MARKERS;
        if (list == null) {
            it3 = list.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    if (str12 != null) {
                        char[] cArr119 = new char[1];
                        cArr119[r18 == true ? 1 : 0] = '\n';
                        strTrimEnd = StringsKt.trimEnd(str12, cArr119);
                        if (strTrimEnd != null) {
                            strSubstringAfterLast$default2 = StringsKt.substringAfterLast$default(strTrimEnd, '\n');
                        } else {
                            strSubstringAfterLast$default2 = null;
                        }
                    } else {
                        strSubstringAfterLast$default2 = null;
                    }
                    if (strSubstringAfterLast$default2 == null) {
                        strSubstringAfterLast$default2 = "";
                    }
                    zContains = OEM_UPDATE_STARTED_STEPS.contains(strSubstringAfterLast$default2);
                } else if (rawJobDiskFacts.has((String) it3.next())) {
                    zContains = true;
                }
            }
        } else {
            it3 = list.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    if (str12 != null) {
                        char[] cArr1110 = new char[1];
                        cArr1110[r18 == true ? 1 : 0] = '\n';
                        strTrimEnd = StringsKt.trimEnd(str12, cArr1110);
                        if (strTrimEnd != null) {
                            strSubstringAfterLast$default2 = StringsKt.substringAfterLast$default(strTrimEnd, '\n');
                        } else {
                            strSubstringAfterLast$default2 = null;
                        }
                    } else {
                        strSubstringAfterLast$default2 = null;
                    }
                    if (strSubstringAfterLast$default2 == null) {
                        strSubstringAfterLast$default2 = "";
                    }
                    zContains = OEM_UPDATE_STARTED_STEPS.contains(strSubstringAfterLast$default2);
                } else if (rawJobDiskFacts.has((String) it3.next())) {
                    zContains = true;
                }
            }
        }
        file2 = file;
        zEvaluateIncompleteLauncherPrepare = evaluateIncompleteLauncherPrepare(file2, rawJobDiskFacts, ledgerQuery.allowLauncherRecovery);
        if (zEvaluateIncompleteLauncherPrepare) {
            prepProgress = PrepProgress.KEEP_LAUNCHER_INTENT_INTERRUPTED;
            str7 = str5;
            map = map2;
            obj6 = "users.prepared.json";
        } else {
            map = map2;
            if (map.containsKey("users.before.json")) {
                obj6 = "users.prepared.json";
                if (map.containsKey(obj6)) {
                }
            } else {
                str7 = str5;
                obj6 = "users.prepared.json";
            }
            str7 = str5;
            str7 = str5;
            str7 = str5;
            str7 = str5;
            str7 = str5;
            str7 = str5;
            str7 = str5;
            str7 = str5;
            str7 = str5;
            str7 = str5;
            prepProgress = PrepProgress.KEEP_STAGED;
        }
        prepProgress2 = prepProgress;
        r96 = r95;
        ledgerStage2 = ledgerStage;
        if (z2) {
            obj7 = "worker.requested";
            z20 = r18 == true ? 1 : 0;
        } else {
            obj7 = "worker.requested";
            z20 = r18 == true ? 1 : 0;
        }
        if (z2) {
            z21 = true;
        } else {
            z21 = true;
        }
        if (z2) {
            z22 = zContains;
            z23 = r18 == true ? 1 : 0;
        } else {
            z22 = zContains;
            z23 = r18 == true ? 1 : 0;
        }
        if (romProfile != null) {
            arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2));
            it6 = list2.iterator();
            while (it6.hasNext()) {
                arrayList3.add(((RomImage) it6.next()).name);
            }
            list3 = arrayList3;
        }
        if (list3 == null) {
            list3 = list4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:171:0x0269  */
    /* JADX WARN: Code duplicated, block: B:87:0x011d  */
    public static RawJobDiskFacts scanDiskFacts(File file) {
        Object objCreateFailure;
        Object objCreateFailure2;
        JSONObject jSONObject;
        boolean z;
        Object objCreateFailure3;
        Boolean bool;
        int iIntValue;
        String string;
        Integer intOrNull;
        String strTrimEnd;
        String string2;
        Object objCreateFailure4;
        EntryKind entryKind;
        if (file == null) {
            return RawJobDiskFacts.EMPTY;
        }
        Path path = file.toPath();
        try {
            objCreateFailure = Boolean.valueOf(Files.isDirectory(path, LinkOption.NOFOLLOW_LINKS));
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        Object obj = Boolean.FALSE;
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = obj;
        }
        if (!((Boolean) objCreateFailure).booleanValue()) {
            return new RawJobDiskFacts(file, 1073741820);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(32);
        try {
            DirectoryStream<Path> directoryStreamNewDirectoryStream = Files.newDirectoryStream(path);
            try {
                Iterator<Path> it = directoryStreamNewDirectoryStream.iterator();
                it.getClass();
                while (it.hasNext()) {
                    Path next = it.next();
                    Path fileName = next.getFileName();
                    if (fileName != null && (string2 = fileName.toString()) != null) {
                        try {
                            objCreateFailure4 = Files.readAttributes(next, (Class<Object>) BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
                        } catch (Throwable th2) {
                            objCreateFailure4 = ResultKt.createFailure(th2);
                        }
                        if (objCreateFailure4 instanceof Result.Failure) {
                            objCreateFailure4 = null;
                        }
                        BasicFileAttributes basicFileAttributes = (BasicFileAttributes) objCreateFailure4;
                        if (basicFileAttributes != null) {
                            if (basicFileAttributes.isSymbolicLink()) {
                                entryKind = EntryKind.SYMLINK;
                            } else if (basicFileAttributes.isRegularFile()) {
                                entryKind = EntryKind.REGULAR;
                            } else {
                                entryKind = basicFileAttributes.isDirectory() ? EntryKind.DIRECTORY : EntryKind.OTHER;
                            }
                            long size = basicFileAttributes.size();
                            long millis = basicFileAttributes.lastModifiedTime().toMillis();
                            DiskEntryMeta diskEntryMeta = new DiskEntryMeta();
                            diskEntryMeta.kind = entryKind;
                            diskEntryMeta.size = size;
                            diskEntryMeta.mtimeMs = millis;
                            VarHandle.storeStoreFence();
                            linkedHashMap.put(string2, diskEntryMeta);
                        }
                    }
                }
                directoryStreamNewDirectoryStream.close();
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    ResultKt.closeFinally(directoryStreamNewDirectoryStream, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            ResultKt.createFailure(th5);
        }
        String strScanDiskFacts$readIfPresent = scanDiskFacts$readIfPresent(linkedHashMap, file, "effective-contract.json", 262144);
        if (strScanDiskFacts$readIfPresent != null) {
            try {
                objCreateFailure2 = new JSONObject(strScanDiskFacts$readIfPresent);
            } catch (Throwable th6) {
                objCreateFailure2 = ResultKt.createFailure(th6);
            }
            if (objCreateFailure2 instanceof Result.Failure) {
                objCreateFailure2 = null;
            }
            jSONObject = (JSONObject) objCreateFailure2;
        } else {
            jSONObject = null;
        }
        String strOptString = jSONObject != null ? jSONObject.optString("snapshotBackend") : null;
        if (strOptString == null) {
            strOptString = "";
        }
        boolean zEquals = strOptString.equals("oem_update_engine");
        boolean z2 = false;
        if (StringsKt__StringsJVMKt.startsWith(strOptString, "vivo_", false)) {
            z = true;
        } else {
            if (Intrinsics.areEqual(jSONObject != null ? jSONObject.optString("oem") : null, "vivo")) {
                z = true;
            } else {
                z = false;
            }
        }
        String strScanDiskFacts$readIfPresent2 = scanDiskFacts$readIfPresent(linkedHashMap, file, "engine.step", 1024);
        String strSubstringAfterLast$default = (strScanDiskFacts$readIfPresent2 == null || (strTrimEnd = StringsKt.trimEnd(strScanDiskFacts$readIfPresent2, '\n')) == null) ? null : StringsKt.substringAfterLast$default(strTrimEnd, '\n');
        String strScanDiskFacts$readIfPresent3 = (strSubstringAfterLast$default != null ? strSubstringAfterLast$default : "").equals("vivo_update_engine") ? scanDiskFacts$readIfPresent(linkedHashMap, file, "engine.update.log", 131072) : null;
        String strScanDiskFacts$readIfPresent4 = (linkedHashMap.containsKey("engine.session") || linkedHashMap.containsKey("engine.cancelled")) ? scanDiskFacts$readIfPresent(linkedHashMap, file, "contract.json", 262144) : null;
        if (strScanDiskFacts$readIfPresent4 != null) {
            try {
                objCreateFailure3 = Boolean.valueOf(new JSONObject(strScanDiskFacts$readIfPresent4).has("capacity"));
            } catch (Throwable th7) {
                objCreateFailure3 = ResultKt.createFailure(th7);
            }
            if (objCreateFailure3 instanceof Result.Failure) {
                objCreateFailure3 = null;
            }
            bool = (Boolean) objCreateFailure3;
        } else {
            bool = null;
        }
        DiskEntryMeta diskEntryMeta2 = (DiskEntryMeta) linkedHashMap.get("engine.cancelled");
        if (diskEntryMeta2 != null && diskEntryMeta2.kind == EntryKind.REGULAR) {
            z2 = true;
        }
        String strScanDiskFacts$readIfPresent5 = z2 ? scanDiskFacts$readIfPresent(linkedHashMap, file, "users.profile.json", 262144) : null;
        String strScanDiskFacts$readIfPresent6 = z2 ? scanDiskFacts$readIfPresent(linkedHashMap, file, "session.plan", 65536) : null;
        LeaseProof leaseProofProbeLease = linkedHashMap.containsKey("worker.lease") ? probeLease(file) : LeaseProof.Absent.INSTANCE;
        String strScanDiskFacts$readIfPresent7 = scanDiskFacts$readIfPresent(linkedHashMap, file, "profile.sha", PSKKeyManager.MAX_KEY_LENGTH_BYTES);
        String string3 = strScanDiskFacts$readIfPresent7 != null ? StringsKt.trim(strScanDiskFacts$readIfPresent7).toString() : null;
        String strScanDiskFacts$readIfPresent8 = scanDiskFacts$readIfPresent(linkedHashMap, file, "effective-contract.sha", PSKKeyManager.MAX_KEY_LENGTH_BYTES);
        String string4 = strScanDiskFacts$readIfPresent8 != null ? StringsKt.trim(strScanDiskFacts$readIfPresent8).toString() : null;
        String strScanDiskFacts$readIfPresent9 = scanDiskFacts$readIfPresent(linkedHashMap, file, "session.sha", PSKKeyManager.MAX_KEY_LENGTH_BYTES);
        String string5 = strScanDiskFacts$readIfPresent9 != null ? StringsKt.trim(strScanDiskFacts$readIfPresent9).toString() : null;
        String strScanDiskFacts$readIfPresent10 = scanDiskFacts$readIfPresent(linkedHashMap, file, "source.slot", 32);
        String string6 = strScanDiskFacts$readIfPresent10 != null ? StringsKt.trim(strScanDiskFacts$readIfPresent10).toString() : null;
        String strScanDiskFacts$readIfPresent11 = scanDiskFacts$readIfPresent(linkedHashMap, file, "probe.boot", PSKKeyManager.MAX_KEY_LENGTH_BYTES);
        String string7 = strScanDiskFacts$readIfPresent11 != null ? StringsKt.trim(strScanDiskFacts$readIfPresent11).toString() : null;
        LeaseProof leaseProof = leaseProofProbeLease;
        String strScanDiskFacts$readIfPresent12 = scanDiskFacts$readIfPresent(linkedHashMap, file, "dryrun.boot", PSKKeyManager.MAX_KEY_LENGTH_BYTES);
        String string8 = strScanDiskFacts$readIfPresent12 != null ? StringsKt.trim(strScanDiskFacts$readIfPresent12).toString() : null;
        String str = string3;
        String strScanDiskFacts$readIfPresent13 = scanDiskFacts$readIfPresent(linkedHashMap, file, "written.boot-count", 32);
        if (strScanDiskFacts$readIfPresent13 == null || (string = StringsKt.trim(strScanDiskFacts$readIfPresent13).toString()) == null) {
            iIntValue = -1;
        } else {
            if (!ErrorCode$EnumUnboxingLocalUtility.m726m("[0-9]{1,10}", string)) {
                string = null;
            }
            if (string == null || (intOrNull = StringsKt__StringsJVMKt.toIntOrNull(string)) == null) {
                iIntValue = -1;
            } else {
                iIntValue = intOrNull.intValue();
            }
        }
        String strScanDiskFacts$readIfPresent14 = scanDiskFacts$readIfPresent(linkedHashMap, file, "engine.session", 1024);
        String str2 = string8;
        String strScanDiskFacts$readIfPresent15 = scanDiskFacts$readIfPresent(linkedHashMap, file, "engine.reconcile", PSKKeyManager.MAX_KEY_LENGTH_BYTES);
        String string9 = strScanDiskFacts$readIfPresent15 != null ? StringsKt.trim(strScanDiskFacts$readIfPresent15).toString() : null;
        String strScanDiskFacts$readIfPresent16 = scanDiskFacts$readIfPresent(linkedHashMap, file, "engine.cancelled", 4096);
        String str3 = string9;
        String strScanDiskFacts$readIfPresent17 = scanDiskFacts$readIfPresent(linkedHashMap, file, "executor.request", 2048);
        int i = iIntValue;
        String strScanDiskFacts$readIfPresent18 = scanDiskFacts$readIfPresent(linkedHashMap, file, "executor.state", 2048);
        String strScanDiskFacts$readIfPresent19 = scanDiskFacts$readIfPresent(linkedHashMap, file, "execution.jsonl", 48000);
        String strScanDiskFacts$readIfPresent20 = z2 ? scanDiskFacts$readIfPresent(linkedHashMap, file, "operation.engine_cancel", 2048) : null;
        String strScanDiskFacts$readIfPresent21 = scanDiskFacts$readIfPresent(linkedHashMap, file, "worker.failure", 16384);
        String str4 = strScanDiskFacts$readIfPresent20;
        String strScanDiskFacts$readIfPresent22 = scanDiskFacts$readIfPresent(linkedHashMap, file, "status.json", 16384);
        String strScanDiskFacts$readIfPresent23 = scanDiskFacts$readIfPresent(linkedHashMap, file, "vivo.sm31.failed", 4096);
        String str5 = string7;
        String strScanDiskFacts$readIfPresent24 = scanDiskFacts$readIfPresent(linkedHashMap, file, "data.policy", 32);
        return new RawJobDiskFacts(file, true, linkedHashMap, leaseProof, str, string4, string5, string6, str5, str2, i, zEquals, z, strScanDiskFacts$readIfPresent14, strScanDiskFacts$readIfPresent2, str3, strScanDiskFacts$readIfPresent16, strScanDiskFacts$readIfPresent17, strScanDiskFacts$readIfPresent18, strScanDiskFacts$readIfPresent19, str4, strScanDiskFacts$readIfPresent21, strScanDiskFacts$readIfPresent22, strScanDiskFacts$readIfPresent23, strScanDiskFacts$readIfPresent3, bool, strScanDiskFacts$readIfPresent5, strScanDiskFacts$readIfPresent, strScanDiskFacts$readIfPresent6, strScanDiskFacts$readIfPresent24 != null ? StringsKt.trim(strScanDiskFacts$readIfPresent24).toString() : null);
    }

    public static final String scanDiskFacts$readIfPresent(LinkedHashMap linkedHashMap, File file, String str, int i) {
        DiskEntryMeta diskEntryMeta = (DiskEntryMeta) linkedHashMap.get(str);
        if (diskEntryMeta != null && diskEntryMeta.kind == EntryKind.REGULAR) {
            long j = i;
            long j2 = diskEntryMeta.size;
            if (1 <= j2 && j2 <= j) {
                return TuplesKt.readBoundedText(file, str, i);
            }
        }
        return null;
    }
}
