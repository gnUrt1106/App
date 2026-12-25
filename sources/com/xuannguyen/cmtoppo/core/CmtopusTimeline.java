package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.xuannguyen.cmtoppo.BuildConfig;
import com.xuannguyen.cmtoppo.MainViewModel$$ExternalSyntheticLambda26;
import com.xuannguyen.cmtoppo.UiTextKt$$ExternalSyntheticLambda0;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.invoke.VarHandle;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.ReversedListReadOnly;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.ConstrainedOnceSequence;
import kotlin.sequences.FilteringSequence;
import kotlin.sequences.SequencesKt;
import kotlin.sequences.TransformingSequence$iterator$1;
import kotlin.text.Charsets;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.conscrypt.PSKKeyManager;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class CmtopusTimeline {
    public static final Regex ANSI_ESCAPE;
    public static final Regex EXPLICIT_VIVO_STEP_FAILURE;
    public static final List FAILURE_DIAGNOSTIC_FILES;
    public static final Regex FAILURE_HEAD_LINE;
    public static final Set NON_ERROR_CMT_MARKERS;
    public static final Set NON_FATAL_ERROR_EVENTS;
    public static final List REFUSAL_DETAIL_PREFIXES;
    public static final Regex ROOT_PROGRESS_LINE;
    public static final Regex SPECIFIC_CMT_CODE;
    public static final List EVENT_NAMES = UnsignedKt.listOf((Object[]) new String[]{"SESSION_CREATED", "IDENTITY_CAPTURED", "KEEP_GATE_PASSED", "KEEP_GATE_HIDDEN", "CATALOG_PINNED", "RECEIPT_CREATED", "RECEIPT_UPLOAD_ATTEMPTED", "PRECHECK_PASSED", "PRECHECK_REFUSED", "ENGINE_VERIFY_STARTED", "ENGINE_VERIFY_RESULT", "ENGINE_ALLOCATE_STARTED", "ENGINE_ALLOCATE_RESULT", "ENGINE_UPDATE_STARTED", "ENGINE_PROGRESS", "ENGINE_COMMITTED", "ENGINE_FAILED", "SLOT_SWITCH_REQUESTED", "SLOT_SWITCH_RESULT", "COMPLETED", "RESTORE_OTA_RESULT", "ROOT_CLEANUP_RESULT", "ROOT_CLEANUP_FAILED", "REBOOT_REQUESTED", "TARGET_FINGERPRINT_SEEN", "ADMIN_SUPPORT_REQUIRED"});
    public static final List EVENT_KEYS = UnsignedKt.listOf((Object[]) new String[]{"name", "jobId", "flowId", "at", "stage", "catalogVersion", "catalogSha256", "recipeSha256", "payloadSha256", "sourceFamily", "targetFamily", "slot", "progress", "reason", "error"});
    public static final Regex HEX64 = new Regex("[a-f0-9]{64}");
    public static final Regex FAMILY = new Regex("[A-Za-z0-9._-]{1,40}");
    public static final Object lock = new Object();
    public static final List WATCHED = UnsignedKt.listOf((Object[]) new String[]{"engine.verify.log", "engine.update.log", "engine.update.ok", "engine.installed", "engine.capacity.done", "write.started", "engine.switch.requested", "engine.activated"});
    public static final List PHASES = UnsignedKt.listOf((Object[]) new String[]{"engine_verifying", "engine_installing", "engine_installed", "engine_activating", "engine_activated"});
    public static final List POST_WRITE_OR_ADMITTED_MARKERS = UnsignedKt.listOf((Object[]) new String[]{"write.started", "install.commit.json", "done", "worker.requested", "run.admission.requested", "engine.step", "engine.session", "engine.update.log", "engine.update.ok", "engine.installed", "engine.activated", "engine.switch.requested", "wipe.authorized", "wipe.requested", "wipe.ok", "vivo.ue.ksuccess", "vivo.postfix.ok", "vivo.postfix.failed", "vivo.region_switch.started", "vivo.sm31.started", "vivo.sm31.ok", "vivo.sm31.failed", "vivo.preload.started", "vivo.rf_upgrade.started", "vivo.cn_camera.started", "vivo.zalo_audio.started", "vivo.device_notice.started", "reboot.pending", "reboot.requested"});

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class Ctx {
        public String catalogSha256;
        public Integer catalogVersion;
        public String flowId;
        public String payloadSha256;
        public String recipeSha256;
        public String slot;
        public String sourceFamily;
        public String targetFamily;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Ctx)) {
                return false;
            }
            Ctx ctx = (Ctx) obj;
            return Intrinsics.areEqual(this.flowId, ctx.flowId) && Intrinsics.areEqual(this.catalogVersion, ctx.catalogVersion) && Intrinsics.areEqual(this.catalogSha256, ctx.catalogSha256) && Intrinsics.areEqual(this.recipeSha256, ctx.recipeSha256) && Intrinsics.areEqual(this.payloadSha256, ctx.payloadSha256) && Intrinsics.areEqual(this.sourceFamily, ctx.sourceFamily) && Intrinsics.areEqual(this.targetFamily, ctx.targetFamily) && Intrinsics.areEqual(this.slot, ctx.slot);
        }

        public final int hashCode() {
            int iHashCode = this.flowId.hashCode() * 31;
            Integer num = this.catalogVersion;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            String str = this.catalogSha256;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.recipeSha256;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.payloadSha256;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.sourceFamily;
            int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.targetFamily;
            int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.slot;
            return iHashCode7 + (str6 != null ? str6.hashCode() : 0);
        }

        public final String toString() {
            String str = this.flowId;
            Integer num = this.catalogVersion;
            String str2 = this.catalogSha256;
            String str3 = this.recipeSha256;
            String str4 = this.payloadSha256;
            String str5 = this.sourceFamily;
            String str6 = this.targetFamily;
            String str7 = this.slot;
            StringBuilder sb = new StringBuilder("Ctx(flowId=");
            sb.append(str);
            sb.append(", catalogVersion=");
            sb.append(num);
            sb.append(", catalogSha256=");
            ObjectListKt$$ExternalSyntheticOutline0.m(sb, str2, ", recipeSha256=", str3, ", payloadSha256=");
            ObjectListKt$$ExternalSyntheticOutline0.m(sb, str4, ", sourceFamily=", str5, ", targetFamily=");
            sb.append(str6);
            sb.append(", slot=");
            sb.append(str7);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class Obs {
        public long bytes;
        public JSONObject cleanup;
        public boolean committed;
        public String failure;
        public Set files;
        public boolean fingerprintSeen;
        public String otaOutcome;
        public String phase;
        public boolean rebootRequested;
        public String step;
        public String support;
        public long total;
        public boolean wipe;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Obs)) {
                return false;
            }
            Obs obs = (Obs) obj;
            return this.phase.equals(obs.phase) && this.bytes == obs.bytes && this.total == obs.total && this.files.equals(obs.files) && this.step.equals(obs.step) && Intrinsics.areEqual(this.failure, obs.failure) && this.committed == obs.committed && this.wipe == obs.wipe && Intrinsics.areEqual(this.otaOutcome, obs.otaOutcome) && Intrinsics.areEqual(this.cleanup, obs.cleanup) && this.fingerprintSeen == obs.fingerprintSeen && Intrinsics.areEqual(this.support, obs.support) && this.rebootRequested == obs.rebootRequested;
        }

        public final int hashCode() {
            int iM = ObjectListKt$$ExternalSyntheticOutline0.m((this.files.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.total, ObjectListKt$$ExternalSyntheticOutline0.m(this.bytes, this.phase.hashCode() * 31, 31), 31)) * 31, 31, this.step);
            String str = this.failure;
            int iM2 = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((iM + (str == null ? 0 : str.hashCode())) * 31, 31, this.committed), 31, this.wipe);
            String str2 = this.otaOutcome;
            int iHashCode = (iM2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            JSONObject jSONObject = this.cleanup;
            int iM3 = ObjectListKt$$ExternalSyntheticOutline0.m((iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31, 31, this.fingerprintSeen);
            String str3 = this.support;
            return Boolean.hashCode(this.rebootRequested) + ((iM3 + (str3 != null ? str3.hashCode() : 0)) * 31);
        }

        public final String toString() {
            String str = this.phase;
            long j = this.bytes;
            long j2 = this.total;
            Set set = this.files;
            String str2 = this.step;
            String str3 = this.failure;
            boolean z = this.committed;
            boolean z2 = this.wipe;
            String str4 = this.otaOutcome;
            JSONObject jSONObject = this.cleanup;
            boolean z3 = this.fingerprintSeen;
            String str5 = this.support;
            boolean z4 = this.rebootRequested;
            StringBuilder sb = new StringBuilder("Obs(phase=");
            sb.append(str);
            sb.append(", bytes=");
            sb.append(j);
            ErrorCode$EnumUnboxingLocalUtility.m(sb, ", total=", j2, ", files=");
            sb.append(set);
            sb.append(", step=");
            sb.append(str2);
            sb.append(", failure=");
            ErrorCode$EnumUnboxingLocalUtility.m(sb, str3, ", committed=", z, ", wipe=");
            ErrorCode$EnumUnboxingLocalUtility.m(sb, z2, ", otaOutcome=", str4, ", cleanup=");
            sb.append(jSONObject);
            sb.append(", fingerprintSeen=");
            sb.append(z3);
            sb.append(", support=");
            sb.append(str5);
            sb.append(", rebootRequested=");
            sb.append(z4);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class Planned {
        public final Pair error;
        public final String name;
        public final Integer progress;
        public final String reason;
        public final String stage;

        public Planned(String str, String str2, Integer num, String str3, Pair pair, int i) {
            num = (i & 4) != 0 ? null : num;
            pair = (i & 16) != 0 ? null : pair;
            this.name = str;
            this.stage = str2;
            this.progress = num;
            this.reason = str3;
            this.error = pair;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Planned)) {
                return false;
            }
            Planned planned = (Planned) obj;
            return this.name.equals(planned.name) && this.stage.equals(planned.stage) && Intrinsics.areEqual(this.progress, planned.progress) && Intrinsics.areEqual(this.reason, planned.reason) && Intrinsics.areEqual(this.error, planned.error);
        }

        public final int hashCode() {
            int iM = ObjectListKt$$ExternalSyntheticOutline0.m(this.name.hashCode() * 31, 31, this.stage);
            Integer num = this.progress;
            int iHashCode = (iM + (num == null ? 0 : num.hashCode())) * 31;
            String str = this.reason;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Pair pair = this.error;
            return iHashCode2 + (pair != null ? pair.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("Planned(name=", this.name, ", stage=", this.stage, ", progress=");
            sbM3m.append(this.progress);
            sbM3m.append(", reason=");
            sbM3m.append(this.reason);
            sbM3m.append(", error=");
            sbM3m.append(this.error);
            sbM3m.append(")");
            return sbM3m.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class Trigger {
        public static final /* synthetic */ Trigger[] $VALUES;
        public static final Trigger Committed;
        public static final Trigger Failure;
        public static final Trigger FingerprintSeen;
        public static final Trigger RebootRequested;
        public static final Trigger Receipt;

        static {
            Trigger trigger = new Trigger("Receipt", 0);
            Receipt = trigger;
            Trigger trigger2 = new Trigger("Failure", 1);
            Failure = trigger2;
            Trigger trigger3 = new Trigger("Committed", 2);
            Committed = trigger3;
            Trigger trigger4 = new Trigger("RebootRequested", 3);
            RebootRequested = trigger4;
            Trigger trigger5 = new Trigger("FingerprintSeen", 4);
            FingerprintSeen = trigger5;
            Trigger[] triggerArr = {trigger, trigger2, trigger3, trigger4, trigger5};
            $VALUES = triggerArr;
            ResultKt.enumEntries(triggerArr);
        }

        public static Trigger valueOf(String str) {
            return (Trigger) Enum.valueOf(Trigger.class, str);
        }

        public static Trigger[] values() {
            return (Trigger[]) $VALUES.clone();
        }
    }

    static {
        Iterator it = ArraysKt.toSet(new RegexOption[]{RegexOption.IGNORE_CASE, RegexOption.MULTILINE}).iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= ((RegexOption) it.next()).value;
        }
        if ((i & 2) != 0) {
            i |= 64;
        }
        Pattern patternCompile = Pattern.compile("(?:(?:REFUSED|FAILED)(?:/[A-Z]+)?:\\s*|^\\s*)(vivo_(?:rf|sm31|preload|cn_camera|zalo_audio|device_notice|factory_global)_[a-z0-9_]{1,48})\\b", i);
        patternCompile.getClass();
        Regex regex = new Regex();
        regex.nativePattern = patternCompile;
        VarHandle.storeStoreFence();
        EXPLICIT_VIVO_STEP_FAILURE = regex;
        NON_ERROR_CMT_MARKERS = ArraysKt.toSet(new String[]{"CMT_DIAGNOSTICS", "CMT_USERS_FAILED", "CMT_USERS_EXIT", "CMT_USER_PROFILE", "CMT_USER_ID", "CMT_USERS_LAYOUT", "CMT_USERS_OK", "CMT_USERS_PARKED_OK", "CMT_USERS_SYSTEM_SPACE_DIAGNOSTIC", "CMT_OTA_PREPARE_CHECKED", "CMT_ERROR", "CMT_ENGINE_BCB_OBSERVED", "CMT_ROOT_SETTLE", "CMT_ROOT_SETTLE_DONE", "CMT_ROOT_CHANNEL_READY", "CMT_ROOT_CHANNEL_REUSED", "CMT_ROOT_AGENT_READY", "CMT_SECONDARY_BASELINE"});
        SPECIFIC_CMT_CODE = new Regex("\\b(CMT_(?:USERS|SPACE|ART|STAGED|OTA|ROOT|FACTORY|KEEP|SYSTEM_SPACE|DORMANT|POSTBOOT)_[A-Z0-9_]{2,50})\\b");
        REFUSAL_DETAIL_PREFIXES = UnsignedKt.listOf((Object[]) new String[]{"CMT_USER_PROFILE ", "CMT_USER_ID ", "CMT_USERS_LAYOUT ", "CMT_ERROR=", "block path=", "block_readonly path="});
        ROOT_PROGRESS_LINE = new Regex("^CMT_(?:ROOT_(?:SETTLE|SETTLE_DONE|CHANNEL_READY|CHANNEL_REUSED|AGENT_READY|SUPERVISOR)|P98260_SUPERVISOR)\\b.*");
        FAILURE_HEAD_LINE = new Regex("^(?:REFUSED|FAILED)(?:/[A-Z]+)?:|^CMT_USERS_FAILED:|^CMT_SPACE_PRESERVATION_FAILED\\b");
        ANSI_ESCAPE = new Regex("\u001b\\[[0-?]*[ -/]*[@-~]");
        NON_FATAL_ERROR_EVENTS = TuplesKt.setOf("RECEIPT_UPLOAD_ATTEMPTED");
        FAILURE_DIAGNOSTIC_FILES = UnsignedKt.listOf((Object[]) new String[]{"worker-observation.json", "status.json", "worker.first-failure", "executor.state", "execution.jsonl", "worker.failure", "session-receipt.failure", "art-inspect.json", "users.before.json", "worker.log", "root-live.log", "root-exhausted.log", "app-log.jsonl", "x9u-inspect.json", "x9u-plan.json", "x9u-prewrite-receipt.json", "x9u-verify.json", "keep-finish.log", "keep-display-preboot.log", "keep-display-preboot.ok", "vivo.postfix.ok", "vivo.postfix.failed", "vivo-backup-meta.json", "vivo.sm31.ok", "vivo.sm31.failed", "vivo-sm31-backup.json", "vivo.sm31.finalized.json"});
    }

    public static boolean append$default(File file, Ctx ctx, String str, String str2, Integer num, String str3, Pair pair, boolean z, int i) {
        Integer num2 = (i & 16) != 0 ? null : num;
        String str4 = (i & 32) != 0 ? null : str3;
        Pair pair2 = (i & 64) != 0 ? null : pair;
        Instant instantNow = Instant.now();
        instantNow.getClass();
        file.getClass();
        str.getClass();
        str2.getClass();
        synchronized (lock) {
            String name = file.getName();
            name.getClass();
            JSONObject jSONObjectEvent = event(name, ctx, str, str2, instantNow, num2, str4, pair2);
            String name2 = file.getName();
            name2.getClass();
            String strProblem = problem(jSONObjectEvent, name2, ctx.flowId);
            int i2 = 0;
            if (strProblem != null) {
                return false;
            }
            List list = read(file);
            if (z && !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (Intrinsics.areEqual(((JSONObject) it.next()).getString("name"), str)) {
                        return false;
                    }
                }
            }
            String str5 = jSONObjectEvent + "\n";
            if (list.size() >= 400) {
                Iterator it2 = list.iterator();
                int i3 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i3 = -1;
                        break;
                    }
                    if (Intrinsics.areEqual(((JSONObject) it2.next()).getString("name"), "ENGINE_PROGRESS")) {
                        break;
                    }
                    i3++;
                }
                Integer numValueOf = Integer.valueOf(i3);
                if (i3 < 0) {
                    numValueOf = null;
                }
                int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
                ArrayList arrayList = new ArrayList();
                Iterator it3 = list.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        ArrayList arrayListPlus = CollectionsKt.plus(arrayList, jSONObjectEvent);
                        SimUpgrade simUpgrade = JobStore.Companion;
                        SimUpgrade.atomic(new File(file, "events.jsonl"), CollectionsKt.joinToString$default(arrayListPlus, "", null, null, new UiTextKt$$ExternalSyntheticLambda0((byte) 21), 30));
                        break;
                    }
                    Object next = it3.next();
                    int i4 = i2 + 1;
                    if (i2 < 0) {
                        UnsignedKt.throwIndexOverflow();
                        throw null;
                    }
                    if (i2 != iIntValue) {
                        arrayList.add(next);
                    }
                    i2 = i4;
                }
            } else {
                FileOutputStream fileOutputStream = new FileOutputStream(new File(file, "events.jsonl"), true);
                try {
                    byte[] bytes = str5.getBytes(Charsets.UTF_8);
                    bytes.getClass();
                    fileOutputStream.write(bytes);
                    fileOutputStream.getFD().sync();
                    fileOutputStream.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        ResultKt.closeFinally(fileOutputStream, th);
                        throw th2;
                    }
                }
            }
            return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009b  */
    public static Ctx context(File file, RomProfile romProfile, String str) {
        Object objCreateFailure;
        Object objCreateFailure2;
        Integer numValueOf;
        String strOptString;
        String strOptString2;
        file.getClass();
        romProfile.getClass();
        try {
            objCreateFailure = new JSONObject(FilesKt.readText(new File(file, "timeline.pin.json"), Charsets.UTF_8));
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = null;
        }
        JSONObject jSONObject = (JSONObject) objCreateFailure;
        try {
            File file2 = new File(file, "engine-package.json");
            if (!Files.isRegularFile(file2.toPath(), LinkOption.NOFOLLOW_LINKS) || file2.length() > 2097152) {
                throw new IllegalStateException("Check failed.");
            }
            JSONObject jSONObject2 = new JSONObject(FilesKt.readText(file2, Charsets.UTF_8)).getJSONObject("files");
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("payload.bin");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = jSONObject2.optJSONObject("outer.zip");
            }
            objCreateFailure2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.getString("sha256") : null;
            if (objCreateFailure2 instanceof Result.Failure) {
                objCreateFailure2 = null;
            }
            String str2 = (String) objCreateFailure2;
            String str3 = romProfile.id;
            if (jSONObject != null) {
                int iOptInt = jSONObject.optInt("catalogVersion", 0);
                numValueOf = Integer.valueOf(iOptInt);
                if (iOptInt < 1) {
                    numValueOf = null;
                }
            } else {
                numValueOf = null;
            }
            Regex regex = HEX64;
            if (jSONObject == null || (strOptString = jSONObject.optString("catalogSha256")) == null || !regex.matches(strOptString)) {
                strOptString = null;
            }
            String str4 = romProfile.hash;
            if (!regex.matches(str4)) {
                str4 = null;
            }
            if (str2 == null || !regex.matches(str2)) {
                str2 = null;
            }
            if (jSONObject == null || (strOptString2 = jSONObject.optString("sourceFamily")) == null || !FAMILY.matches(strOptString2)) {
                strOptString2 = null;
            }
            String str5 = romProfile.targetVersion;
            str5.getClass();
            Pair pairSourceRegionFamily = EnginePackageKt.sourceRegionFamily(str5);
            String str6 = pairSourceRegionFamily != null ? (String) pairSourceRegionFamily.second : null;
            str3.getClass();
            Ctx ctx = new Ctx();
            ctx.flowId = str3;
            ctx.catalogVersion = numValueOf;
            ctx.catalogSha256 = strOptString;
            ctx.recipeSha256 = str4;
            ctx.payloadSha256 = str2;
            ctx.sourceFamily = strOptString2;
            ctx.targetFamily = str6;
            ctx.slot = str;
            VarHandle.storeStoreFence();
            return ctx;
        } catch (Throwable th2) {
            objCreateFailure2 = ResultKt.createFailure(th2);
        }
    }

    public static JSONObject event(String str, Ctx ctx, String str2, String str3, Instant instant, Integer num, String str4, Pair pair) throws JSONException {
        str2.getClass();
        str3.getClass();
        JSONObject jSONObjectPut = new JSONObject().put("name", str2).put("jobId", str).put("flowId", ctx.flowId).put("at", instant.toString()).put("stage", str3);
        Integer num2 = ctx.catalogVersion;
        if (num2 != null) {
            jSONObjectPut.put("catalogVersion", num2.intValue());
        }
        String str5 = ctx.catalogSha256;
        if (str5 != null) {
            jSONObjectPut.put("catalogSha256", str5);
        }
        String str6 = ctx.recipeSha256;
        if (str6 != null) {
            jSONObjectPut.put("recipeSha256", str6);
        }
        String str7 = ctx.payloadSha256;
        if (str7 != null) {
            jSONObjectPut.put("payloadSha256", str7);
        }
        String str8 = ctx.sourceFamily;
        if (str8 != null) {
            jSONObjectPut.put("sourceFamily", str8);
        }
        String str9 = ctx.targetFamily;
        if (str9 != null) {
            jSONObjectPut.put("targetFamily", str9);
        }
        String str10 = ctx.slot;
        if (str10 != null) {
            String lowerCase = str10.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (!UnsignedKt.listOf((Object[]) new String[]{"a", "b"}).contains(lowerCase)) {
                lowerCase = null;
            }
            if (lowerCase != null) {
                jSONObjectPut.put("slot", lowerCase);
            }
        }
        if (num != null) {
            jSONObjectPut.put("progress", UnsignedKt.coerceIn(num.intValue(), 0, 100));
        }
        if (str4 != null) {
            List list = ErrorReport.files;
            jSONObjectPut.put("reason", StringsKt.take(200, ErrorReport.redact$app(str4)));
        }
        if (pair != null) {
            String str11 = (String) pair.first;
            String str12 = (String) pair.second;
            JSONObject jSONObject = new JSONObject();
            String upperCase = str11.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            Pattern patternCompile = Pattern.compile("[^A-Z0-9_]");
            patternCompile.getClass();
            String strReplaceAll = patternCompile.matcher(upperCase).replaceAll("_");
            strReplaceAll.getClass();
            String strTake = StringsKt.take(64, strReplaceAll);
            if (strTake.length() == 0) {
                strTake = "UNKNOWN";
            }
            JSONObject jSONObjectPut2 = jSONObject.put("code", strTake);
            if (str12 != null) {
                List list2 = ErrorReport.files;
                jSONObjectPut2.put("message", StringsKt.take(512, ErrorReport.redact$app(str12)));
            }
            jSONObjectPut.put("error", jSONObjectPut2);
        }
        jSONObjectPut.getClass();
        return jSONObjectPut;
    }

    public static String explicitCheckCodeOrNull(String str) {
        Set set;
        String str2;
        List listListOf;
        String str3;
        String str4;
        String str5;
        str.getClass();
        if (!StringsKt.isBlank(str)) {
            RegexOption regexOption = RegexOption.IGNORE_CASE;
            Pattern patternCompile = Pattern.compile("(?:REFUSED|FAILED)(?:/[A-Z]+)?:\\s*((?:engine|x9u|vivo)_[a-z0-9_]{1,56})\\b", UnsignedKt.ensureUnicodeCase(2));
            patternCompile.getClass();
            Matcher matcher = patternCompile.matcher(str);
            matcher.getClass();
            MatcherMatchResult matcherMatchResultFindNext = ResultKt.findNext(matcher, 0, str);
            if (matcherMatchResultFindNext != null && (str5 = (String) ((ReversedListReadOnly) matcherMatchResultFindNext.getGroupValues()).get(1)) != null) {
                String upperCase = str5.toUpperCase(Locale.ROOT);
                upperCase.getClass();
                return upperCase;
            }
            Pattern patternCompile2 = Pattern.compile("\\bCMT_ERROR=([A-Z0-9_]{2,64})\\b");
            patternCompile2.getClass();
            Matcher matcher2 = patternCompile2.matcher(str);
            matcher2.getClass();
            MatcherMatchResult matcherMatchResultFindNext2 = ResultKt.findNext(matcher2, 0, str);
            if (matcherMatchResultFindNext2 != null && (str4 = (String) ((ReversedListReadOnly) matcherMatchResultFindNext2.getGroupValues()).get(1)) != null) {
                String upperCase2 = str4.toUpperCase(Locale.ROOT);
                upperCase2.getClass();
                return upperCase2;
            }
            Iterator it = SequencesKt.map(Regex.findAll$default(SPECIFIC_CMT_CODE, str), new UiTextKt$$ExternalSyntheticLambda0((byte) 20)).iterator();
            Object obj = null;
            while (true) {
                TransformingSequence$iterator$1 transformingSequence$iterator$1 = (TransformingSequence$iterator$1) it;
                boolean zHasNext = transformingSequence$iterator$1.iterator.hasNext();
                set = NON_ERROR_CMT_MARKERS;
                if (!zHasNext) {
                    break;
                }
                Object next = transformingSequence$iterator$1.next();
                if (!set.contains((String) next)) {
                    obj = next;
                }
            }
            String str6 = (String) obj;
            if (str6 != null) {
                return StringsKt.take(64, str6);
            }
            Pattern patternCompile3 = Pattern.compile("(?:REFUSED|FAILED)(?:/[A-Z]+)?:\\s*([A-Za-z][A-Za-z0-9]*(?:_[A-Za-z0-9]+)+)\\b");
            patternCompile3.getClass();
            Matcher matcher3 = patternCompile3.matcher(str);
            matcher3.getClass();
            MatcherMatchResult matcherMatchResultFindNext3 = ResultKt.findNext(matcher3, 0, str);
            if (matcherMatchResultFindNext3 != null && (str3 = (String) ((ReversedListReadOnly) matcherMatchResultFindNext3.getGroupValues()).get(1)) != null) {
                String upperCase3 = str3.toUpperCase(Locale.ROOT);
                upperCase3.getClass();
                return StringsKt.take(64, upperCase3);
            }
            Pattern patternCompile4 = Pattern.compile("(?:REFUSED|FAILED)(?:/[A-Z]+)?:\\s*([^\r\n]+)");
            patternCompile4.getClass();
            Matcher matcher4 = patternCompile4.matcher(str);
            matcher4.getClass();
            MatcherMatchResult matcherMatchResultFindNext4 = ResultKt.findNext(matcher4, 0, str);
            if (matcherMatchResultFindNext4 != null) {
                String string = StringsKt.trim(StringsKt.substringBefore$default(StringsKt.substringBefore$default(StringsKt.substringBefore$default(StringsKt.substringBefore$default(StringsKt.substringBefore$default((String) ((ReversedListReadOnly) matcherMatchResultFindNext4.getGroupValues()).get(1), '('), ';'), ':'), ','), '[')).toString();
                Pattern patternCompile5 = Pattern.compile("[\\s/\\-]+");
                patternCompile5.getClass();
                string.getClass();
                Matcher matcher5 = patternCompile5.matcher(string);
                if (matcher5.find()) {
                    ArrayList arrayList = new ArrayList(10);
                    int iEnd = 0;
                    do {
                        arrayList.add(string.subSequence(iEnd, matcher5.start()).toString());
                        iEnd = matcher5.end();
                    } while (matcher5.find());
                    arrayList.add(string.subSequence(iEnd, string.length()).toString());
                    listListOf = arrayList;
                } else {
                    listListOf = UnsignedKt.listOf(string.toString());
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : listListOf) {
                    String str7 = (String) obj2;
                    if (str7.length() > 0 && !StringsKt.contains$default((CharSequence) str7, '=')) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2));
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    String str8 = (String) obj3;
                    Pattern patternCompile6 = Pattern.compile("[^A-Za-z0-9_]");
                    patternCompile6.getClass();
                    str8.getClass();
                    String strReplaceAll = patternCompile6.matcher(str8).replaceAll("");
                    strReplaceAll.getClass();
                    arrayList3.add(strReplaceAll);
                }
                ArrayList arrayList4 = new ArrayList();
                int size2 = arrayList3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj4 = arrayList3.get(i2);
                    i2++;
                    if (((String) obj4).length() > 0) {
                        arrayList4.add(obj4);
                    }
                }
                if (!arrayList4.isEmpty()) {
                    String upperCase4 = CollectionsKt.joinToString$default(arrayList4, "_", null, null, null, 62).toUpperCase(Locale.ROOT);
                    upperCase4.getClass();
                    Pattern patternCompile7 = Pattern.compile("_+");
                    patternCompile7.getClass();
                    String strReplaceAll2 = patternCompile7.matcher(upperCase4).replaceAll("_");
                    strReplaceAll2.getClass();
                    String strTrim = StringsKt.trim(strReplaceAll2, '_');
                    if (strTrim.length() > 64) {
                        strTrim = StringsKt.trimEnd(StringsKt.take(64, strTrim), '_');
                    }
                    if (strTrim.length() > 0) {
                        return strTrim;
                    }
                }
            }
            Pattern patternCompile8 = Pattern.compile("^\\s*([A-Z][A-Z0-9]*(?:_[A-Z0-9]+)+)\\b");
            patternCompile8.getClass();
            Matcher matcher6 = patternCompile8.matcher(str);
            matcher6.getClass();
            MatcherMatchResult matcherMatchResultFindNext5 = ResultKt.findNext(matcher6, 0, str);
            if (matcherMatchResultFindNext5 != null && (str2 = (String) ((ReversedListReadOnly) matcherMatchResultFindNext5.getGroupValues()).get(1)) != null && !set.contains(str2)) {
                return StringsKt.take(64, str2);
            }
        }
        return null;
    }

    public static Obs observe(File file, boolean z, boolean z2, String str, boolean z3) {
        Object objCreateFailure;
        Object objCreateFailure2;
        Object objCreateFailure3;
        String str2;
        Object objCreateFailure4;
        file.getClass();
        try {
            objCreateFailure = new JSONObject(FilesKt.readText(new File(file, "status.json"), Charsets.UTF_8));
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = null;
        }
        JSONObject jSONObject = (JSONObject) objCreateFailure;
        try {
            objCreateFailure2 = StringsKt.substringAfterLast$default(StringsKt.trimEnd(FilesKt.readText(new File(file, "engine.step"), Charsets.UTF_8), '\n'), '\n');
        } catch (Throwable th2) {
            objCreateFailure2 = ResultKt.createFailure(th2);
        }
        if (objCreateFailure2 instanceof Result.Failure) {
            objCreateFailure2 = "";
        }
        String str3 = (String) objCreateFailure2;
        if (z3) {
            try {
                String strOptString = new JSONObject(FilesKt.readText(new File(file, "ota-restore.json"), Charsets.UTF_8)).optString("outcome");
                strOptString.getClass();
                int length = strOptString.length();
                objCreateFailure3 = strOptString;
                if (length <= 0) {
                    objCreateFailure3 = null;
                }
            } catch (Throwable th3) {
                objCreateFailure3 = ResultKt.createFailure(th3);
            }
            boolean z4 = objCreateFailure3 instanceof Result.Failure;
            Object obj = objCreateFailure3;
            if (z4) {
                obj = null;
            }
            str2 = (String) obj;
        } else {
            str2 = null;
        }
        Path pathM = ErrorCode$EnumUnboxingLocalUtility.m(file, "target-fingerprint.seen");
        LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
        boolean zNotExists = Files.notExists(pathM, linkOption);
        boolean z5 = !zNotExists;
        boolean z6 = !zNotExists || Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, "reboot.requested"), linkOption) || Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, "keep-power.json"), linkOption);
        String strOptString2 = jSONObject != null ? jSONObject.optString("phase") : null;
        String str4 = strOptString2 != null ? strOptString2 : "";
        long jOptLong = jSONObject != null ? jSONObject.optLong("bytes") : 0L;
        long jOptLong2 = jSONObject != null ? jSONObject.optLong("total", 1L) : 1L;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : WATCHED) {
            if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file, (String) obj2), LinkOption.NOFOLLOW_LINKS)) {
                arrayList.add(obj2);
            }
        }
        Set set = CollectionsKt.toSet(arrayList);
        try {
            File file2 = new File(file, "worker.failure");
            if (!safe(file2)) {
                file2 = null;
            }
            objCreateFailure4 = file2 != null ? FilesKt.readText(file2, Charsets.UTF_8) : null;
        } catch (Throwable th4) {
            objCreateFailure4 = ResultKt.createFailure(th4);
        }
        Object obj3 = objCreateFailure4 instanceof Result.Failure ? null : objCreateFailure4;
        JSONObject jSONObjectCleanup = SimUpgrade.cleanup(file);
        Obs obs = new Obs();
        obs.phase = str4;
        obs.bytes = jOptLong;
        obs.total = jOptLong2;
        obs.files = set;
        obs.step = str3;
        obs.failure = (String) obj3;
        obs.committed = z;
        obs.wipe = z2;
        obs.otaOutcome = str2;
        obs.cleanup = jSONObjectCleanup;
        obs.fingerprintSeen = z5;
        obs.support = str;
        obs.rebootRequested = z6;
        VarHandle.storeStoreFence();
        return obs;
    }

    public static void pin(File file, RomProfile romProfile, String str, Integer num) throws JSONException {
        Object objCreateFailure;
        byte[] bArr;
        file.getClass();
        romProfile.getClass();
        str.getClass();
        if (Files.exists(new File(file, "timeline.pin.json").toPath(), LinkOption.NOFOLLOW_LINKS)) {
            return;
        }
        File file2 = new File(file, "runtime-package.json");
        if (!safe(file2)) {
            file2 = null;
        }
        if (file2 != null) {
            try {
                objCreateFailure = FilesKt.readBytes(file2);
            } catch (Throwable th) {
                objCreateFailure = ResultKt.createFailure(th);
            }
            if (objCreateFailure instanceof Result.Failure) {
                objCreateFailure = null;
            }
            bArr = (byte[]) objCreateFailure;
        } else {
            bArr = null;
        }
        JSONObject jSONObjectM = ErrorCode$EnumUnboxingLocalUtility.m(1, "schema");
        Pair pairSourceRegionFamily = EnginePackageKt.sourceRegionFamily(str);
        Object obj = pairSourceRegionFamily != null ? (String) pairSourceRegionFamily.second : null;
        if (obj == null) {
            obj = JSONObject.NULL;
        }
        JSONObject jSONObjectPut = jSONObjectM.put("sourceFamily", obj);
        if (num != null) {
            jSONObjectPut.put("catalogVersion", num.intValue());
        }
        if (bArr != null) {
            jSONObjectPut.put("catalogSha256", RomProfileKt.sha256(bArr));
        }
        SimUpgrade simUpgrade = JobStore.Companion;
        ErrorCode$EnumUnboxingLocalUtility.m(new File(file, "timeline.pin.json"), jSONObjectPut);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0278  */
    /* JADX WARN: Code duplicated, block: B:115:0x027c  */
    /* JADX WARN: Code duplicated, block: B:117:0x0284  */
    /* JADX WARN: Code duplicated, block: B:118:0x0288  */
    /* JADX WARN: Code duplicated, block: B:120:0x0290  */
    /* JADX WARN: Code duplicated, block: B:121:0x0294  */
    /* JADX WARN: Code duplicated, block: B:128:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:130:0x02db  */
    /* JADX WARN: Code duplicated, block: B:131:0x02de  */
    /* JADX WARN: Code duplicated, block: B:133:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:140:0x031f  */
    /* JADX WARN: Code duplicated, block: B:176:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:187:0x0429 A[PHI: r16
      0x0429: PHI (r16v6 java.util.ArrayList) = (r16v5 java.util.ArrayList), (r16v7 java.util.ArrayList) binds: [B:185:0x0426, B:182:0x041d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:81:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:88:0x01b9  */
    public static ArrayList plan(Obs obs, List list) {
        boolean z;
        ArrayList arrayList;
        boolean z2;
        ArrayList arrayList2;
        String str;
        JSONObject jSONObject;
        String strOptString;
        ArrayList arrayList3;
        String str2;
        Pair pair;
        String str3;
        String upperCase;
        MatcherMatchResult matcherMatchResultFind$default;
        String str4;
        Object objPrevious;
        Integer numValueOf;
        String str5 = obs.support;
        JSONObject jSONObject2 = obs.cleanup;
        boolean z3 = obs.wipe;
        String str6 = obs.otaOutcome;
        String str7 = obs.failure;
        String str8 = obs.phase;
        Set set = obs.files;
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList4.add(((JSONObject) it.next()).getString("name"));
        }
        Set set2 = CollectionsKt.toSet(arrayList4);
        ArrayList arrayList5 = new ArrayList();
        List list2 = PHASES;
        int iIndexOf = list2.indexOf(str8);
        if (iIndexOf < 0) {
            Set set3 = set;
            if (!(set3 instanceof Collection) || !set3.isEmpty()) {
                Iterator it2 = set3.iterator();
                while (it2.hasNext()) {
                    if (StringsKt__StringsJVMKt.startsWith((String) it2.next(), "engine.", false)) {
                        iIndexOf = 0;
                        break;
                    }
                }
            }
        }
        if (iIndexOf >= 0 || set.contains("engine.verify.log")) {
            plan$once$default(set2, arrayList5, "ENGINE_VERIFY_STARTED", "VERIFY", null, null, 48);
        }
        if (set.contains("engine.verify.log")) {
            if (iIndexOf < 1) {
                Set set4 = set;
                if (!(set4 instanceof Collection) || !set4.isEmpty()) {
                    Iterator it3 = set4.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            z = z3;
                            if (!UnsignedKt.listOf((Object[]) new String[]{"engine.update.log", "engine.update.ok", "engine.installed"}).contains((String) it3.next())) {
                                z3 = z;
                            }
                        }
                    }
                }
                z = z3;
            } else {
                z = z3;
            }
            plan$once$default(set2, arrayList5, "ENGINE_VERIFY_RESULT", "VERIFY", null, "accepted", 16);
        } else {
            z = z3;
        }
        if (set.contains("engine.capacity.done")) {
            plan$once$default(set2, arrayList5, "ENGINE_ALLOCATE_STARTED", "ALLOCATE", null, "inferred from engine.capacity.done", 16);
            plan$once$default(set2, arrayList5, "ENGINE_ALLOCATE_RESULT", "ALLOCATE", null, "done", 16);
        }
        if (iIndexOf >= 1) {
            plan$once$default(set2, arrayList5, "ENGINE_UPDATE_STARTED", "UPDATE", null, null, 48);
            break;
        }
        Set set5 = set;
        if (!(set5 instanceof Collection) || !set5.isEmpty()) {
            Iterator it4 = set5.iterator();
            while (it4.hasNext()) {
                if (UnsignedKt.listOf((Object[]) new String[]{"engine.update.log", "write.started"}).contains((String) it4.next())) {
                    plan$once$default(set2, arrayList5, "ENGINE_UPDATE_STARTED", "UPDATE", null, null, 48);
                    break;
                }
            }
        }
        if (iIndexOf < 0 || !list2.contains(str8)) {
            arrayList = arrayList5;
            z2 = false;
        } else {
            long j = obs.total;
            int iCoerceIn = j > 0 ? UnsignedKt.coerceIn((int) ((obs.bytes * 100) / j), 0, 100) : 0;
            ListIterator listIterator = list.listIterator(list.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!Intrinsics.areEqual(((JSONObject) objPrevious).getString("name"), "ENGINE_PROGRESS"));
            JSONObject jSONObject3 = (JSONObject) objPrevious;
            String strOptString2 = jSONObject3 != null ? jSONObject3.optString("reason") : null;
            if (jSONObject3 != null) {
                int iOptInt = jSONObject3.optInt("progress", -1);
                numValueOf = Integer.valueOf(iOptInt);
                if (iOptInt < 0) {
                    numValueOf = null;
                }
            } else {
                numValueOf = null;
            }
            if (!Intrinsics.areEqual(strOptString2, str8) || numValueOf == null || iCoerceIn / 10 > numValueOf.intValue() / 10) {
                int i = iCoerceIn;
                String upperCase2 = StringsKt.removePrefix("engine_", str8).toUpperCase(Locale.ROOT);
                upperCase2.getClass();
                z2 = false;
                arrayList = arrayList5;
                arrayList.add(new Planned("ENGINE_PROGRESS", upperCase2, Integer.valueOf(i), str8, null, 16));
            } else {
                arrayList = arrayList5;
                z2 = false;
            }
        }
        if (set.contains("engine.switch.requested")) {
            arrayList2 = arrayList;
            plan$once$default(set2, arrayList2, "SLOT_SWITCH_REQUESTED", "ACTIVATE", null, null, 48);
        } else {
            arrayList2 = arrayList;
        }
        if (set.contains("engine.activated")) {
            plan$once$default(set2, arrayList2, "SLOT_SWITCH_RESULT", "ACTIVATE", null, "activated", 16);
        }
        ArrayList arrayList6 = arrayList2;
        if (str7 != null && !StringsKt.isBlank(str7)) {
            byte[] bytes = str7.getBytes(Charsets.UTF_8);
            bytes.getClass();
            String strConcat = "failure:".concat(StringsKt.take(12, RomProfileKt.sha256(bytes)));
            if (list.isEmpty()) {
                str3 = obs.step;
                if (StringsKt.contains(str7, "engine_capacity", z2)) {
                    upperCase = "ENGINE_ALLOCATE_REFUSED";
                } else if (StringsKt.contains(str7, "vivo_sm31_mint_timeout", z2)) {
                    upperCase = "VIVO_SM31_MINT_TIMEOUT";
                } else if (StringsKt.contains(str7, "vivo_sm31_discover_timeout", z2)) {
                    upperCase = "VIVO_SM31_DISCOVER_TIMEOUT";
                } else if (!UnsignedKt.listOf((Object[]) new String[]{"vivo_rf_upgrade", "vivo_sm31_stage2", "vivo_sm31_mint", "vivo_sm31_restore", "vivo_preload_stage2", "vivo_cn_camera", "vivo_zalo_audio", "vivo_device_notice"}).contains(str3) && (matcherMatchResultFind$default = Regex.find$default(EXPLICIT_VIVO_STEP_FAILURE, str7)) != null && (str4 = (String) ((ReversedListReadOnly) matcherMatchResultFind$default.getGroupValues()).get(1)) != null) {
                    upperCase = str4.toUpperCase(Locale.ROOT);
                    upperCase.getClass();
                } else if (str3.equals("verify")) {
                    upperCase = "ENGINE_VERIFY_REFUSED";
                } else if (!str3.equals("update") || str3.equals("vivo_update_engine")) {
                    upperCase = "ENGINE_WRITE_FAILED";
                } else {
                    upperCase = UnsignedKt.listOf((Object[]) new String[]{"readback", "activate_guard", "switch", "activate_check", "vivo_post_fix", "vivo_sm31_stage2", "vivo_sm31_mint", "vivo_sm31_restore", "vivo_rf_upgrade", "vivo_preload_stage2", "vivo_cn_camera", "vivo_zalo_audio", "vivo_device_notice", "vivo_done"}).contains(str3) ? "COMMIT_OR_SLOT_FAILED" : "PRECHECK_REFUSED";
                }
                arrayList6.add(new Planned("ENGINE_FAILED", "FAILED", null, strConcat, new Pair(upperCase, refusalDetail(str7)), 4));
            } else {
                Iterator it5 = list.iterator();
                while (true) {
                    if (it5.hasNext()) {
                        JSONObject jSONObject4 = (JSONObject) it5.next();
                        if (!Intrinsics.areEqual(jSONObject4.getString("name"), "ENGINE_FAILED") || !Intrinsics.areEqual(jSONObject4.optString("reason"), strConcat)) {
                        }
                    } else {
                        str3 = obs.step;
                        if (StringsKt.contains(str7, "engine_capacity", z2)) {
                            upperCase = "ENGINE_ALLOCATE_REFUSED";
                        } else if (StringsKt.contains(str7, "vivo_sm31_mint_timeout", z2)) {
                            upperCase = "VIVO_SM31_MINT_TIMEOUT";
                        } else if (StringsKt.contains(str7, "vivo_sm31_discover_timeout", z2)) {
                            upperCase = "VIVO_SM31_DISCOVER_TIMEOUT";
                        } else if (!UnsignedKt.listOf((Object[]) new String[]{"vivo_rf_upgrade", "vivo_sm31_stage2", "vivo_sm31_mint", "vivo_sm31_restore", "vivo_preload_stage2", "vivo_cn_camera", "vivo_zalo_audio", "vivo_device_notice"}).contains(str3)) {
                            if (str3.equals("verify")) {
                                upperCase = "ENGINE_VERIFY_REFUSED";
                            } else if (str3.equals("update")) {
                                upperCase = "ENGINE_WRITE_FAILED";
                            } else {
                                upperCase = "ENGINE_WRITE_FAILED";
                            }
                        } else if (str3.equals("verify")) {
                            upperCase = "ENGINE_VERIFY_REFUSED";
                        } else if (str3.equals("update")) {
                            upperCase = "ENGINE_WRITE_FAILED";
                        } else {
                            upperCase = "ENGINE_WRITE_FAILED";
                        }
                        arrayList6.add(new Planned("ENGINE_FAILED", "FAILED", null, strConcat, new Pair(upperCase, refusalDetail(str7)), 4));
                    }
                }
            }
        }
        if (obs.committed) {
            plan$once$default(set2, arrayList6, "ENGINE_COMMITTED", "COMMIT", null, null, 48);
            if (z) {
                plan$once$default(set2, arrayList6, "COMPLETED", "COMMIT", null, "wipe: done at INSTALL_COMMITTED", 16);
            }
            arrayList6 = arrayList6;
        }
        if (str6 == null) {
            str = null;
        } else {
            if (!list.isEmpty()) {
                Iterator it6 = list.iterator();
                while (true) {
                    if (it6.hasNext()) {
                        JSONObject jSONObject5 = (JSONObject) it6.next();
                        if (Intrinsics.areEqual(jSONObject5.getString("name"), "RESTORE_OTA_RESULT") && Intrinsics.areEqual(jSONObject5.optString("reason"), str6)) {
                            str = null;
                        }
                    }
                }
            }
            String str9 = obs.otaOutcome;
            if (UnsignedKt.listOf((Object[]) new String[]{"RESTORED", "NOT_BLOCKED", "KEPT_BLOCKED"}).contains(str6)) {
                str = null;
                pair = null;
            } else {
                String strConcat2 = "RESTORE_OTA_".concat(str6);
                str = null;
                pair = new Pair(strConcat2, null);
            }
            arrayList6.add(new Planned("RESTORE_OTA_RESULT", "COMPLETION", null, str9, pair, 4));
        }
        if (jSONObject2 != null) {
            jSONObject = jSONObject2;
            strOptString = jSONObject.optString("outcome");
        } else {
            jSONObject = jSONObject2;
            strOptString = str;
        }
        if (strOptString == null) {
            arrayList3 = arrayList6;
        } else {
            int iHashCode = strOptString.hashCode();
            if (iHashCode == 2104194) {
                arrayList3 = arrayList6;
                if (strOptString.equals("DONE")) {
                    String lowerCase = strOptString.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    plan$once$default(set2, arrayList3, "ROOT_CLEANUP_RESULT", "COMPLETION", null, lowerCase, 16);
                }
            } else if (iHashCode == 1417290950) {
                arrayList3 = arrayList6;
                if (strOptString.equals("UNCONFIRMED")) {
                    String lowerCase2 = strOptString.toLowerCase(Locale.ROOT);
                    lowerCase2.getClass();
                    plan$once$default(set2, arrayList3, "ROOT_CLEANUP_RESULT", "COMPLETION", null, lowerCase2, 16);
                }
            } else if (iHashCode == 2066319421 && strOptString.equals("FAILED")) {
                arrayList3 = arrayList6;
                plan$once$default(set2, arrayList3, "ROOT_CLEANUP_FAILED", "COMPLETION", new Pair("ROOT_CLEANUP_FAILED", jSONObject.optString("detail")), null, 32);
            } else {
                arrayList3 = arrayList6;
            }
        }
        if ((Intrinsics.areEqual(strOptString, "DONE") || Intrinsics.areEqual(strOptString, "UNCONFIRMED")) && obs.rebootRequested) {
            plan$once$default(set2, arrayList3, "REBOOT_REQUESTED", "COMPLETION", null, null, 48);
            if (!z) {
                plan$once$default(set2, arrayList3, "COMPLETED", "COMPLETION", null, "keep: install committed, cleanup, reboot requested", 16);
            }
        }
        if (obs.fingerprintSeen) {
            plan$once$default(set2, arrayList3, "TARGET_FINGERPRINT_SEEN", "POSTBOOT", null, null, 48);
        }
        ArrayList arrayList7 = arrayList3;
        if (str5 != null) {
            if (!list.isEmpty()) {
                Iterator it7 = list.iterator();
                while (true) {
                    if (!it7.hasNext()) {
                        String str10 = obs.support;
                        arrayList7.add(new Planned("ADMIN_SUPPORT_REQUIRED", "SUPPORT", null, str10, new Pair("ADMIN_SUPPORT_REQUIRED", str10), 4));
                        break;
                    }
                    JSONObject jSONObject6 = (JSONObject) it7.next();
                    if (Intrinsics.areEqual(jSONObject6.getString("name"), "ADMIN_SUPPORT_REQUIRED")) {
                        str2 = str5;
                        if (Intrinsics.areEqual(jSONObject6.optString("reason"), str2)) {
                            break;
                        }
                    } else {
                        str2 = str5;
                    }
                    str5 = str2;
                }
            } else {
                String str11 = obs.support;
                arrayList7.add(new Planned("ADMIN_SUPPORT_REQUIRED", "SUPPORT", null, str11, new Pair("ADMIN_SUPPORT_REQUIRED", str11), 4));
                break;
            }
        }
        return arrayList7;
    }

    public static void plan$once$default(Set set, ArrayList arrayList, String str, String str2, Pair pair, String str3, int i) {
        Pair pair2 = (i & 16) != 0 ? null : pair;
        String str4 = (i & 32) != 0 ? null : str3;
        if (set.contains(str)) {
            return;
        }
        arrayList.add(new Planned(str, str2, null, str4, pair2, 4));
    }

    public static String problem(JSONObject jSONObject, String str, String str2) throws JSONException {
        Object objCreateFailure;
        int i;
        str2.getClass();
        Iterator<String> itKeys = jSONObject.keys();
        itKeys.getClass();
        List list = SequencesKt.toList(SequencesKt.asSequence(itKeys));
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!EVENT_KEYS.contains((String) it.next())) {
                    return "unknown key";
                }
            }
        }
        if (!EVENT_NAMES.contains(jSONObject.optString("name"))) {
            return "name";
        }
        if (!Intrinsics.areEqual(jSONObject.opt("jobId"), str) || !ErrorCode$EnumUnboxingLocalUtility.m726m("[a-f0-9-]{36}", str)) {
            return "jobId";
        }
        String str3 = "flowId";
        if (Intrinsics.areEqual(jSONObject.opt("flowId"), str2) && ErrorCode$EnumUnboxingLocalUtility.m726m("v2_[a-z0-9_]+", str2) && str2.length() <= 80) {
            str3 = "at";
            Object objOpt = jSONObject.opt("at");
            if ((objOpt instanceof String) && ((String) objOpt).length() <= 40) {
                try {
                    objCreateFailure = Instant.parse((CharSequence) objOpt);
                } catch (Throwable th) {
                    objCreateFailure = ResultKt.createFailure(th);
                }
                if (!(objCreateFailure instanceof Result.Failure)) {
                    str3 = "stage";
                    Object objOpt2 = jSONObject.opt("stage");
                    if (objOpt2 instanceof String) {
                        Pattern patternCompile = Pattern.compile("[A-Za-z0-9_]{1,40}");
                        patternCompile.getClass();
                        if (patternCompile.matcher((CharSequence) objOpt2).matches()) {
                            if (jSONObject.has("catalogVersion") && (!(jSONObject.opt("catalogVersion") instanceof Integer) || jSONObject.getInt("catalogVersion") < 1)) {
                                return "catalogVersion";
                            }
                            for (String str4 : UnsignedKt.listOf((Object[]) new String[]{"catalogSha256", "recipeSha256", "payloadSha256"})) {
                                if (jSONObject.has(str4)) {
                                    if (jSONObject.opt(str4) instanceof String) {
                                        String string = jSONObject.getString(str4);
                                        string.getClass();
                                        if (!HEX64.matches(string)) {
                                        }
                                    }
                                    return str4;
                                }
                            }
                            for (String str5 : UnsignedKt.listOf((Object[]) new String[]{"sourceFamily", "targetFamily"})) {
                                if (jSONObject.has(str5)) {
                                    if (jSONObject.opt(str5) instanceof String) {
                                        String string2 = jSONObject.getString(str5);
                                        string2.getClass();
                                        if (!FAMILY.matches(string2)) {
                                        }
                                    }
                                    return str5;
                                }
                            }
                            if (jSONObject.has("slot") && !CollectionsKt.contains(UnsignedKt.listOf((Object[]) new String[]{"a", "b"}), jSONObject.opt("slot"))) {
                                return "slot";
                            }
                            if (jSONObject.has("progress") && (!(jSONObject.opt("progress") instanceof Integer) || (i = jSONObject.getInt("progress")) < 0 || i >= 101)) {
                                return "progress";
                            }
                            if (jSONObject.has("reason") && (!(jSONObject.opt("reason") instanceof String) || jSONObject.getString("reason").length() > 200)) {
                                return "reason";
                            }
                            if (jSONObject.has("error")) {
                                Object objOpt3 = jSONObject.opt("error");
                                JSONObject jSONObject2 = objOpt3 instanceof JSONObject ? (JSONObject) objOpt3 : null;
                                if (jSONObject2 == null) {
                                    return "error";
                                }
                                Iterator<String> itKeys2 = jSONObject2.keys();
                                itKeys2.getClass();
                                Iterator it2 = ((ConstrainedOnceSequence) SequencesKt.asSequence(itKeys2)).iterator();
                                while (it2.hasNext()) {
                                    if (!UnsignedKt.listOf((Object[]) new String[]{"code", "message"}).contains((String) it2.next())) {
                                        return "error key";
                                    }
                                }
                                if (!(jSONObject2.opt("code") instanceof String)) {
                                    return "error.code";
                                }
                                Pattern patternCompile2 = Pattern.compile("[A-Z0-9_]{1,64}");
                                patternCompile2.getClass();
                                String string3 = jSONObject2.getString("code");
                                string3.getClass();
                                if (!patternCompile2.matcher(string3).matches()) {
                                    return "error.code";
                                }
                                if (jSONObject2.has("message") && (!(jSONObject2.opt("message") instanceof String) || jSONObject2.getString("message").length() > 512)) {
                                    return "error.message";
                                }
                            }
                            return null;
                        }
                    }
                }
            }
        }
        return str3;
    }

    public static List read(File file) {
        Object objCreateFailure;
        Object objCreateFailure2;
        file.getClass();
        synchronized (lock) {
            File file2 = new File(file, "events.jsonl");
            if (!safe(file2)) {
                return EmptyList.INSTANCE;
            }
            try {
                objCreateFailure = FilesKt.readLines$default(file2);
            } catch (Throwable th) {
                objCreateFailure = ResultKt.createFailure(th);
            }
            if (objCreateFailure instanceof Result.Failure) {
                objCreateFailure = null;
            }
            Iterable iterable = (List) objCreateFailure;
            if (iterable == null) {
                iterable = EmptyList.INSTANCE;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                try {
                    objCreateFailure2 = new JSONObject((String) it.next());
                } catch (Throwable th2) {
                    objCreateFailure2 = ResultKt.createFailure(th2);
                }
                if (objCreateFailure2 instanceof Result.Failure) {
                    objCreateFailure2 = null;
                }
                JSONObject jSONObject = (JSONObject) objCreateFailure2;
                if (jSONObject != null) {
                    arrayList.add(jSONObject);
                }
            }
            return arrayList;
        }
    }

    public static String refusalDetail(String str) {
        Regex regex;
        List list;
        str.getClass();
        List<String> list2 = SequencesKt.toList(new FilteringSequence(SequencesKt.map(StringsKt.lineSequence(ANSI_ESCAPE.replace(str, "")), new UiTextKt$$ExternalSyntheticLambda0((byte) 22)), true, new UiTextKt$$ExternalSyntheticLambda0((byte) 23)));
        Object obj = null;
        if (list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list2.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            regex = ROOT_PROGRESS_LINE;
            if (!zHasNext) {
                break;
            }
            Object next = it.next();
            String str2 = (String) next;
            if (!regex.matches(str2) && !StringsKt__StringsJVMKt.startsWith(str2, "{", false)) {
                arrayList.add(next);
            }
        }
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (listIterator.hasPrevious()) {
            Object objPrevious = listIterator.previous();
            if (FAILURE_HEAD_LINE.containsMatchIn((String) objPrevious)) {
                obj = objPrevious;
                break;
            }
        }
        String str3 = (String) obj;
        if (str3 == null) {
            str3 = arrayList.isEmpty() ? (String) CollectionsKt.last(list2) : (regex.matches((CharSequence) CollectionsKt.first(list2)) || StringsKt__StringsJVMKt.startsWith((String) CollectionsKt.first(list2), "{", false)) ? (String) CollectionsKt.last(arrayList) : (String) CollectionsKt.first((List) arrayList);
        }
        StringBuilder sb = new StringBuilder(StringsKt.take(512, str3));
        for (String str4 : list2) {
            if (!Intrinsics.areEqual(str4, str3) && ((list = REFUSAL_DETAIL_PREFIXES) == null || !list.isEmpty())) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    if (StringsKt__StringsJVMKt.startsWith(str4, (String) it2.next(), false)) {
                        if (str4.length() + sb.length() + 1 > 512) {
                            break;
                        }
                        sb.append('\n');
                        sb.append(str4);
                        break;
                    }
                }
            }
        }
        return sb.toString();
    }

    public static JSONObject report(File file, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List list, MainViewModel$$ExternalSyntheticLambda26 mainViewModel$$ExternalSyntheticLambda26, MainViewModel$$ExternalSyntheticLambda26 mainViewModel$$ExternalSyntheticLambda27) throws JSONException {
        file.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        int size = list.size();
        if (1 > size || size >= 401) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return null;
        }
        int i = 131072;
        int i2 = 24576;
        while (true) {
            if ((mainViewModel$$ExternalSyntheticLambda26 == null || i < 1024) && (mainViewModel$$ExternalSyntheticLambda27 == null || i2 < 1024)) {
                break;
            }
            JSONObject jSONObject = (mainViewModel$$ExternalSyntheticLambda26 == null || i < 1024) ? null : (JSONObject) mainViewModel$$ExternalSyntheticLambda26.invoke(Integer.valueOf(i));
            JSONObject jSONObject2 = (mainViewModel$$ExternalSyntheticLambda27 == null || i2 < 1024) ? new JSONObject() : (JSONObject) mainViewModel$$ExternalSyntheticLambda27.invoke(Integer.valueOf(i2));
            JSONObject jSONObjectReport$body = report$body(str, str2, str3, file, str8, str4, str5, str6, str7, list, jSONObject, jSONObject2);
            String string = jSONObjectReport$body.toString();
            string.getClass();
            byte[] bytes = string.getBytes(Charsets.UTF_8);
            bytes.getClass();
            if (bytes.length > 261120) {
                if (jSONObject != null && i >= 1024) {
                    i = (i * 3) / 4;
                }
                if (jSONObject2.length() > 0 && i2 >= 1024) {
                    i2 = (i2 * 3) / 4;
                }
                if (jSONObject != null || jSONObject2.length() != 0) {
                }
            }
            return jSONObjectReport$body;
        }
        JSONObject jSONObjectReport$body2 = report$body(str, str2, str3, file, str8, str4, str5, str6, str7, list, null, new JSONObject());
        jSONObjectReport$body2.getClass();
        return jSONObjectReport$body2;
    }

    public static final JSONObject report$body(String str, String str2, String str3, File file, String str4, String str5, String str6, String str7, String str8, List list, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("appVersion", BuildConfig.VERSION_NAME).put("profile", str).put("fingerprint", StringsKt.take(512, str2)).put("kernel", StringsKt.take(PSKKeyManager.MAX_KEY_LENGTH_BYTES, str3)).put("sessionId", file.getName());
        List list2 = ErrorReport.files;
        JSONObject jSONObjectPut2 = jSONObjectPut.put("error", StringsKt.take(2048, ErrorReport.redact$app(str4))).put("files", jSONObject2).put("model", StringsKt.take(160, ErrorReport.redact$app(str5))).put("romVersion", StringsKt.take(160, ErrorReport.redact$app(str6))).put("projectId", StringsKt.take(80, ErrorReport.redact$app(str7))).put("workflowStep", StringsKt.take(80, str8)).put("reportSchema", 3).put("events", new JSONArray((Collection) list));
        if (jSONObject != null) {
            jSONObjectPut2.put("engineLog", jSONObject);
        }
        return jSONObjectPut2;
    }

    public static String reportErrorCode(Trigger trigger, List list) throws JSONException {
        String string;
        Object objPrevious;
        Object objPrevious2;
        JSONObject jSONObject;
        if (trigger != Trigger.Failure) {
            return "";
        }
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            string = null;
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            JSONObject jSONObject2 = (JSONObject) objPrevious;
            if (jSONObject2.has("error") && !NON_FATAL_ERROR_EVENTS.contains(jSONObject2.optString("name"))) {
                break;
            }
        }
        JSONObject jSONObject3 = (JSONObject) objPrevious;
        if (jSONObject3 != null) {
            String string2 = jSONObject3.getJSONObject("error").getString("code");
            string2.getClass();
            return string2;
        }
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((JSONObject) it.next()).optString("name"), "ADMIN_SUPPORT_REQUIRED")) {
                    return "ADMIN_SUPPORT_REQUIRED";
                }
            }
        }
        ListIterator listIterator2 = list.listIterator(list.size());
        do {
            if (!listIterator2.hasPrevious()) {
                objPrevious2 = null;
                break;
            }
            objPrevious2 = listIterator2.previous();
        } while (!((JSONObject) objPrevious2).has("error"));
        JSONObject jSONObject4 = (JSONObject) objPrevious2;
        if (jSONObject4 != null && (jSONObject = jSONObject4.getJSONObject("error")) != null) {
            string = jSONObject.getString("code");
        }
        return string == null ? "" : string;
    }

    public static boolean safe(File file) {
        return Files.isRegularFile(file.toPath(), LinkOption.NOFOLLOW_LINKS) && file.length() <= 1048576;
    }
}
