package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.tracing.Trace;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class OplusExSystemServiceRestore {
    public static final Regex UUID_DIR_REGEX = new Regex("^[a-f0-9-]{36}$");
    public static final Regex BOOT_ID_REGEX = new Regex("^[a-f0-9-]{8,64}$");
    public static final Set DISABLING_PRELOAD_HASHES = ArraysKt.toSet(new String[]{"7d4888356b8010c8e73f5c518933f9ec2e3f8e2558fa7b600fe9f929f2c32836", "1ec3e5987670fdc0e8446d8545dc328b39e6b920aaf678f555d977cf218a99fc", "694ec6554c161374c74bbfeb9fa4a186937bcd2916198556805465e83caa2126", "c3863077736b6078b4bc8631b21c5547a2976c8e28e6267071a30f0cc182153c"});
    public static final List LIST_DISABLED_ARGV = UnsignedKt.listOf((Object[]) new String[]{"/system/bin/pm", "list", "packages", "-d", "--user", "0"});
    public static final List ENABLE_ARGV = UnsignedKt.listOf((Object[]) new String[]{"/system/bin/pm", "enable", "--user", "0", "com.oplus.exsystemservice"});
    public static final List START_SCREENSHOT_SERVICE_ARGV = UnsignedKt.listOf((Object[]) new String[]{"/system/bin/am", "start-service", "--user", "0", "-n", "com.oplus.exsystemservice/.OplusIsolatedSystemService"});

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class MarkerRecord {
        public String bootId;
        public String jobId;
        public String preloadSha256;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MarkerRecord)) {
                return false;
            }
            MarkerRecord markerRecord = (MarkerRecord) obj;
            return Intrinsics.areEqual(this.preloadSha256, markerRecord.preloadSha256) && Intrinsics.areEqual(this.bootId, markerRecord.bootId) && Intrinsics.areEqual(this.jobId, markerRecord.jobId);
        }

        public final int hashCode() {
            return this.jobId.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.preloadSha256.hashCode() * 31, 31, this.bootId);
        }

        public final String toString() {
            String str = this.preloadSha256;
            String str2 = this.bootId;
            return ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m3m("MarkerRecord(preloadSha256=", str, ", bootId=", str2, ", jobId="), this.jobId, ")");
        }
    }

    public static Trace evaluatePostboot(boolean z, int i, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, String str, MarkerRecord markerRecord, boolean z7) {
        str.getClass();
        if (z) {
            OplusExSystemServiceRestore$PostbootGate$Skip oplusExSystemServiceRestore$PostbootGate$Skip = new OplusExSystemServiceRestore$PostbootGate$Skip();
            oplusExSystemServiceRestore$PostbootGate$Skip.reason = "vivo";
            VarHandle.storeStoreFence();
            return oplusExSystemServiceRestore$PostbootGate$Skip;
        }
        if (i != 2000 || z2 || z3) {
            OplusExSystemServiceRestore$PostbootGate$Skip oplusExSystemServiceRestore$PostbootGate$Skip2 = new OplusExSystemServiceRestore$PostbootGate$Skip();
            oplusExSystemServiceRestore$PostbootGate$Skip2.reason = "precondition";
            VarHandle.storeStoreFence();
            return oplusExSystemServiceRestore$PostbootGate$Skip2;
        }
        if (z4) {
            OplusExSystemServiceRestore$PostbootGate$Skip oplusExSystemServiceRestore$PostbootGate$Skip3 = new OplusExSystemServiceRestore$PostbootGate$Skip();
            oplusExSystemServiceRestore$PostbootGate$Skip3.reason = "root_active";
            VarHandle.storeStoreFence();
            return oplusExSystemServiceRestore$PostbootGate$Skip3;
        }
        if (!z5) {
            OplusExSystemServiceRestore$PostbootGate$Skip oplusExSystemServiceRestore$PostbootGate$Skip4 = new OplusExSystemServiceRestore$PostbootGate$Skip();
            oplusExSystemServiceRestore$PostbootGate$Skip4.reason = "boot_incomplete";
            VarHandle.storeStoreFence();
            return oplusExSystemServiceRestore$PostbootGate$Skip4;
        }
        if (!z6) {
            OplusExSystemServiceRestore$PostbootGate$Skip oplusExSystemServiceRestore$PostbootGate$Skip5 = new OplusExSystemServiceRestore$PostbootGate$Skip();
            oplusExSystemServiceRestore$PostbootGate$Skip5.reason = "selinux_not_enforcing";
            VarHandle.storeStoreFence();
            return oplusExSystemServiceRestore$PostbootGate$Skip5;
        }
        if (markerRecord != null) {
            if (!BOOT_ID_REGEX.matches(StringsKt.trim(str).toString())) {
                OplusExSystemServiceRestore$PostbootGate$Skip oplusExSystemServiceRestore$PostbootGate$Skip6 = new OplusExSystemServiceRestore$PostbootGate$Skip();
                oplusExSystemServiceRestore$PostbootGate$Skip6.reason = "boot_id_unreadable";
                VarHandle.storeStoreFence();
                return oplusExSystemServiceRestore$PostbootGate$Skip6;
            }
        }
        if (markerRecord != null && Intrinsics.areEqual(markerRecord.bootId, StringsKt.trim(str).toString())) {
            OplusExSystemServiceRestore$PostbootGate$Skip oplusExSystemServiceRestore$PostbootGate$Skip7 = new OplusExSystemServiceRestore$PostbootGate$Skip();
            oplusExSystemServiceRestore$PostbootGate$Skip7.reason = "same_boot_marker";
            VarHandle.storeStoreFence();
            return oplusExSystemServiceRestore$PostbootGate$Skip7;
        }
        if (markerRecord != null) {
            OplusExSystemServiceRestore$PostbootGate$Proceed oplusExSystemServiceRestore$PostbootGate$Proceed = new OplusExSystemServiceRestore$PostbootGate$Proceed();
            oplusExSystemServiceRestore$PostbootGate$Proceed.trigger = "marker";
            VarHandle.storeStoreFence();
            return oplusExSystemServiceRestore$PostbootGate$Proceed;
        }
        if (!z7) {
            return OplusExSystemServiceRestore$PostbootGate$NotApplicable.INSTANCE;
        }
        OplusExSystemServiceRestore$PostbootGate$Proceed oplusExSystemServiceRestore$PostbootGate$Proceed2 = new OplusExSystemServiceRestore$PostbootGate$Proceed();
        oplusExSystemServiceRestore$PostbootGate$Proceed2.trigger = "completed_keep_fallback";
        VarHandle.storeStoreFence();
        return oplusExSystemServiceRestore$PostbootGate$Proceed2;
    }

    public static MarkerRecord parseMarkerJson(String str) {
        Object objCreateFailure;
        try {
            if (str.length() > 2048) {
                objCreateFailure = null;
            } else {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.optInt("schema", -1) == 1) {
                    String strOptString = jSONObject.optString("preloadSha256");
                    strOptString.getClass();
                    String string = StringsKt.trim(strOptString).toString();
                    String strOptString2 = jSONObject.optString("bootId");
                    strOptString2.getClass();
                    String string2 = StringsKt.trim(strOptString2).toString();
                    String strOptString3 = jSONObject.optString("jobId");
                    strOptString3.getClass();
                    String string3 = StringsKt.trim(strOptString3).toString();
                    string.getClass();
                    if (DISABLING_PRELOAD_HASHES.contains(string) && BOOT_ID_REGEX.matches(string2) && (string3.length() != 0 && string3.length() <= 128)) {
                        MarkerRecord markerRecord = new MarkerRecord();
                        markerRecord.preloadSha256 = string;
                        markerRecord.bootId = string2;
                        markerRecord.jobId = string3;
                        VarHandle.storeStoreFence();
                        objCreateFailure = markerRecord;
                    }
                }
                objCreateFailure = null;
            }
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        return (MarkerRecord) (objCreateFailure instanceof Result.Failure ? null : objCreateFailure);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0047  */
    public static String readJsonRootSha256(File file) {
        Object objCreateFailure;
        try {
            if (Files.isRegularFile(file.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                long length = file.length();
                if (1 > length || length >= 65537) {
                    objCreateFailure = null;
                } else {
                    String strOptString = new JSONObject(FilesKt.readText(file, Charsets.UTF_8)).optString("rootSha256");
                    strOptString.getClass();
                    String string = StringsKt.trim(strOptString).toString();
                    int length2 = string.length();
                    objCreateFailure = string;
                    if (length2 != 64) {
                        objCreateFailure = null;
                    }
                }
            } else {
                objCreateFailure = null;
            }
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        return (String) (objCreateFailure instanceof Result.Failure ? null : objCreateFailure);
    }

    public static boolean shouldRecordMarkerAfterRootOnce(String str, Boolean bool, Boolean bool2) {
        str.getClass();
        return DISABLING_PRELOAD_HASHES.contains(str) && Intrinsics.areEqual(bool, Boolean.FALSE) && Intrinsics.areEqual(bool2, Boolean.TRUE);
    }
}
