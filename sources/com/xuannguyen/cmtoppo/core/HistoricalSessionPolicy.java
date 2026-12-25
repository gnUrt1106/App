package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ComposerKt$$ExternalSyntheticLambda1;
import androidx.compose.ui.unit.DpKt;
import androidx.core.os.BundleKt;
import androidx.tracing.Trace;
import com.xuannguyen.cmtoppo.DeviceInfo;
import com.xuannguyen.cmtoppo.MainActivityKt$App$7$1;
import com.xuannguyen.cmtoppo.MainViewModel$$ExternalSyntheticLambda3;
import com.xuannguyen.cmtoppo.MainViewModel$observeWorker$interruptedStatus$2;
import com.xuannguyen.cmtoppo.service.Access;
import com.xuannguyen.cmtoppo.service.ServiceClient$post$1;
import java.io.File;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.nio.file.Files;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.ReversedListReadOnly;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class HistoricalSessionPolicy {
    public static final HistoricalSessionPolicy INSTANCE = new HistoricalSessionPolicy();
    public static final List diagnosticReportFiles = UnsignedKt.listOf((Object[]) new String[]{"preservation.backup.summary.json", "preservation.prepared.json", "preservation.observed.json", "preservation.de-diagnostic.json", "diagnostic-helper.json", "boot-diagnostic.json", "preservation.refresh.prepared.json"});

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class BridgeObserverPhaseClassification {
        public String bootDiagnosticPlan;
        public String effectiveBridgePhase;
        public boolean isBootCheck;
        public boolean isInspectingInterruptedWrite;
        public boolean isRestoringLegacyWorker;
        public String wirePhase;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BridgeObserverPhaseClassification)) {
                return false;
            }
            BridgeObserverPhaseClassification bridgeObserverPhaseClassification = (BridgeObserverPhaseClassification) obj;
            return this.isInspectingInterruptedWrite == bridgeObserverPhaseClassification.isInspectingInterruptedWrite && this.isRestoringLegacyWorker == bridgeObserverPhaseClassification.isRestoringLegacyWorker && this.isBootCheck == bridgeObserverPhaseClassification.isBootCheck && this.wirePhase.equals(bridgeObserverPhaseClassification.wirePhase) && this.effectiveBridgePhase.equals(bridgeObserverPhaseClassification.effectiveBridgePhase) && this.bootDiagnosticPlan.equals(bridgeObserverPhaseClassification.bootDiagnosticPlan);
        }

        public final int hashCode() {
            return this.bootDiagnosticPlan.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isInspectingInterruptedWrite) * 31, 31, this.isRestoringLegacyWorker), 31, this.isBootCheck), 31, this.wirePhase), 31, this.effectiveBridgePhase);
        }

        public final String toString() {
            boolean z = this.isInspectingInterruptedWrite;
            boolean z2 = this.isRestoringLegacyWorker;
            boolean z3 = this.isBootCheck;
            String str = this.wirePhase;
            String str2 = this.effectiveBridgePhase;
            String str3 = this.bootDiagnosticPlan;
            StringBuilder sb = new StringBuilder("BridgeObserverPhaseClassification(isInspectingInterruptedWrite=");
            sb.append(z);
            sb.append(", isRestoringLegacyWorker=");
            sb.append(z2);
            sb.append(", isBootCheck=");
            ErrorCode$EnumUnboxingLocalUtility.m(sb, z3, ", wirePhase=", str, ", effectiveBridgePhase=");
            sb.append(str2);
            sb.append(", bootDiagnosticPlan=");
            sb.append(str3);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class BridgeObserverVerifyRequest {
        public final BridgeObserverPhaseClassification classification;
        public final String deployedJob;
        public final ShellBridge$$ExternalSyntheticLambda3 deviceBinding;
        public final ShellBridge$$ExternalSyntheticLambda3 existingRootReady;
        public final byte[] helperBytes;
        public final InterruptedObserverHandle inspectableAccess;
        public final long nowEpochSeconds;
        public final String payloadHash;
        public final File privateJob;
        public final ShellBridge$$ExternalSyntheticLambda3 readBootCount;
        public final ShellBridge$$ExternalSyntheticLambda3 readBootSlotSuffix;
        public final ShellBridge$$ExternalSyntheticLambda8 readWorkerStatusJson;
        public final ShellBridge$deploy$promotedObserver$7 retainedLeasePrefix;
        public final boolean rootAttemptPending;
        public final RuntimePackage runtime;
        public final String sessionHash;

        public BridgeObserverVerifyRequest(BridgeObserverPhaseClassification bridgeObserverPhaseClassification, File file, RuntimePackage runtimePackage, String str, byte[] bArr, String str2, String str3, boolean z, ShellBridge$$ExternalSyntheticLambda3 shellBridge$$ExternalSyntheticLambda3, ShellBridge$$ExternalSyntheticLambda3 shellBridge$$ExternalSyntheticLambda4, MainViewModel$$ExternalSyntheticLambda3 mainViewModel$$ExternalSyntheticLambda3, ShellBridge$$ExternalSyntheticLambda3 shellBridge$$ExternalSyntheticLambda5, ShellBridge$$ExternalSyntheticLambda3 shellBridge$$ExternalSyntheticLambda6, ShellBridge$$ExternalSyntheticLambda8 shellBridge$$ExternalSyntheticLambda8, ShellBridge$deploy$promotedObserver$7 shellBridge$deploy$promotedObserver$7, InterruptedObserverHandle interruptedObserverHandle) {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            str3.getClass();
            this.classification = bridgeObserverPhaseClassification;
            this.privateJob = file;
            this.runtime = runtimePackage;
            this.sessionHash = str;
            this.helperBytes = bArr;
            this.payloadHash = str2;
            this.deployedJob = str3;
            this.rootAttemptPending = z;
            this.existingRootReady = shellBridge$$ExternalSyntheticLambda3;
            this.deviceBinding = shellBridge$$ExternalSyntheticLambda4;
            this.readBootCount = shellBridge$$ExternalSyntheticLambda5;
            this.readBootSlotSuffix = shellBridge$$ExternalSyntheticLambda6;
            this.readWorkerStatusJson = shellBridge$$ExternalSyntheticLambda8;
            this.retainedLeasePrefix = shellBridge$deploy$promotedObserver$7;
            this.inspectableAccess = interruptedObserverHandle;
            this.nowEpochSeconds = jCurrentTimeMillis;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class InterruptedObserverHandle {
        public String operation;
        public String path;
        public String plan;
        public RuntimePackage runtime;
        public String slot;

        static {
            Regex regex = RuntimePackage.RELEASE_LABEL;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof InterruptedObserverHandle) {
                InterruptedObserverHandle interruptedObserverHandle = (InterruptedObserverHandle) obj;
                if (Intrinsics.areEqual(this.path, interruptedObserverHandle.path) && this.runtime == interruptedObserverHandle.runtime && this.plan.equals(interruptedObserverHandle.plan) && this.slot.equals(interruptedObserverHandle.slot) && this.operation.equals(interruptedObserverHandle.operation)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return this.operation.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((this.runtime.hashCode() + (this.path.hashCode() * 31)) * 31, 31, this.plan), 31, this.slot);
        }

        public final String toString() {
            String str = this.path;
            RuntimePackage runtimePackage = this.runtime;
            String str2 = this.plan;
            String str3 = this.slot;
            String str4 = this.operation;
            StringBuilder sb = new StringBuilder("InterruptedObserverHandle(path=");
            sb.append(str);
            sb.append(", runtime=");
            sb.append(runtimePackage);
            sb.append(", plan=");
            ObjectListKt$$ExternalSyntheticOutline0.m(sb, str2, ", slot=", str3, ", operation=");
            return ObjectListKt$$ExternalSyntheticOutline0.m(sb, str4, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class InterruptedWriteProbeRequest {
        public Access access;
        public MainViewModel$observeWorker$interruptedStatus$2 acknowledgeCheckRootToken;
        public boolean bootCompleted;
        public int bootCount;
        public boolean bootStateAllowed;
        public long bootWaitSeconds;
        public String bootstrapHash;
        public String currentSlot;
        public MainActivityKt$App$7$1 deployCheckRoot;
        public boolean inspectRestart;
        public File job;
        public String ordinaryStatusJson;
        public String retainedPlanHash;
        public RuntimePackage runtime;
        public IShellBridge service;
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class PreservationPlanNotice {
        public String logTrimmedBody;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof PreservationPlanNotice) && Intrinsics.areEqual(this.logTrimmedBody, ((PreservationPlanNotice) obj).logTrimmedBody);
        }

        public final int hashCode() {
            String str = this.logTrimmedBody;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public final String toString() {
            return ObjectListKt$$ExternalSyntheticOutline0.m("PreservationPlanNotice(logTrimmedBody=", this.logTrimmedBody, ")");
        }
    }

    /* JADX INFO: renamed from: com.xuannguyen.cmtoppo.core.HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class AnonymousClass1 extends ContinuationImpl {
        public int I$0;
        public long J$0;
        public File L$1;
        public MainViewModel$observeWorker$interruptedStatus$2 L$10;
        public String L$11;
        public String L$12;
        public String L$13;
        public String L$14;
        public String L$15;
        public File L$16;
        public String L$18;
        public boolean Z$0;
        public boolean Z$1;
        public boolean Z$2;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HistoricalSessionPolicy.this.probeInterruptedWriteIfEligible(null, this);
        }
    }

    public static boolean allowsLegacyUnsharedPreloaderRepair(String str) {
        return str.equals("4e0ebb8e-e566-488d-a872-2c817b0a3f15");
    }

    public static JSONObject archivedExpectedProof(File file, int i, JSONObject jSONObject) {
        file.getClass();
        LinkedHashMap linkedHashMap = DormantSecondaryAdmission.original;
        if (!DpKt.applies(jSONObject)) {
            return DormantSecondaryAdmission.record(file, ObjectListKt$$ExternalSyntheticOutline0.m("preservation.users.", i, ".proof.json"), 16384L);
        }
        return DpKt.record(file, "preservation-private/refresh/users." + i + ".proof.json", 16384);
    }

    public static JSONObject archivedProbeRequest(File file, int i, String str, JSONObject jSONObject) throws JSONException, IOException {
        file.getClass();
        LinkedHashMap linkedHashMap = DormantSecondaryAdmission.original;
        if (!DpKt.applies(jSONObject)) {
            JSONObject jSONObjectRecord = DormantSecondaryAdmission.record(file, ObjectListKt$$ExternalSyntheticOutline0.m("preservation.users.", i, ".intent.json"), 16384L);
            DormantSecondaryAdmission.requireOriginal(jSONObjectRecord);
            if (!Intrinsics.areEqual(jSONObjectRecord.getString("session"), file.getName()) || jSONObjectRecord.getInt("userId") != i) {
                Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                return null;
            }
            if (!ErrorCode$EnumUnboxingLocalUtility.m726m("[a-f0-9]{64}", str)) {
                Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                return null;
            }
            JSONObject jSONObjectPut = jSONObjectRecord.put("observerApkSha256", str);
            jSONObjectPut.getClass();
            return jSONObjectPut;
        }
        if (!Intrinsics.areEqual(file.getName(), "4e0ebb8e-e566-488d-a872-2c817b0a3f15") || !ArraysKt.toSet(new Integer[]{0, 999}).contains(Integer.valueOf(i)) || !ErrorCode$EnumUnboxingLocalUtility.m726m("[a-f0-9]{64}", str)) {
            Util$$ExternalSyntheticLambda2.m$1("Check failed.");
            return null;
        }
        JSONObject jSONObjectRecord2 = DpKt.record(file, "preservation-private/refresh/users." + i + ".intent.json", 16384);
        DpKt.requireProbe(jSONObjectRecord2);
        if (jSONObjectRecord2.getInt("userId") != i) {
            Util$$ExternalSyntheticLambda2.m$1("Check failed.");
            return null;
        }
        JSONObject jSONObjectPut2 = jSONObjectRecord2.put("observerApkSha256", str);
        jSONObjectPut2.getClass();
        return jSONObjectPut2;
    }

    public static BridgeObserverPhaseClassification classifyBridgeDeployPhase(String str, String str2) {
        boolean zEquals = str.equals("check-root");
        boolean zEquals2 = str.equals("worker-access");
        boolean z = str.equals("boot-check") || zEquals2;
        if (zEquals || z) {
            str = "root";
        }
        String str3 = z ? "boot-check" : str;
        if (zEquals2) {
            str2 = "2dccdbf9b82bbeccd58339f7df7c95fad80735049b8bc585a94356f3ea474512";
        } else if (!z) {
            str2 = "";
        }
        BridgeObserverPhaseClassification bridgeObserverPhaseClassification = new BridgeObserverPhaseClassification();
        bridgeObserverPhaseClassification.isInspectingInterruptedWrite = zEquals;
        bridgeObserverPhaseClassification.isRestoringLegacyWorker = zEquals2;
        bridgeObserverPhaseClassification.isBootCheck = z;
        bridgeObserverPhaseClassification.wirePhase = str;
        bridgeObserverPhaseClassification.effectiveBridgePhase = str3;
        bridgeObserverPhaseClassification.bootDiagnosticPlan = str2;
        VarHandle.storeStoreFence();
        return bridgeObserverPhaseClassification;
    }

    public static InterruptedObserverHandle createInterruptedWriteObserver(String str, RuntimePackage runtimePackage, String str2, String str3, String str4) {
        str.getClass();
        if (!Intrinsics.areEqual(runtimePackage.getProfile().id, "v2_x9pro_glo17_102_full_keep") || !runtimePackage.getProfile().getKeepLab() || runtimePackage.getProfile().wipeData) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return null;
        }
        if (!ArraysKt.toSet(new String[]{"a", "b"}).contains(str3) || !ErrorCode$EnumUnboxingLocalUtility.m726m("[a-f0-9]{64}", str2)) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return null;
        }
        String name = new File(str).getName();
        boolean zAreEqual = Intrinsics.areEqual(name, "02a4ce72-44a3-4dd9-a7cf-e7c441c422bd");
        if (zAreEqual && (!str2.equals("1bb0b09f41e4a62d6eac94be1dcc98a8b3ed91d303bf09557cf691d54c42c3e0") || !Intrinsics.areEqual(runtimePackage.getProfile().hash, "74358356fc8e04b6c9640f6e378ff43961a9c66cfd46cf722db7cfdac55c1bc8") || !str3.equals("a"))) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return null;
        }
        name.getClass();
        String str5 = runtimePackage.getProfile().hash;
        String str6 = runtimePackage.getProfile().effectiveContractHash;
        str6.getClass();
        String str7 = zAreEqual ? "finalize" : "write";
        str5.getClass();
        byte[] bytes = CollectionsKt.joinToString$default(UnsignedKt.listOf((Object[]) new String[]{name, str5, str6, str2, str7}), "|", null, null, null, 62).getBytes(Charsets.UTF_8);
        bytes.getClass();
        String strSha256 = RomProfileKt.sha256(bytes);
        if (!str4.equals(strSha256)) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return null;
        }
        InterruptedObserverHandle interruptedObserverHandle = new InterruptedObserverHandle();
        interruptedObserverHandle.path = str;
        interruptedObserverHandle.runtime = runtimePackage;
        interruptedObserverHandle.plan = str2;
        interruptedObserverHandle.slot = str3;
        interruptedObserverHandle.operation = strSha256;
        VarHandle.storeStoreFence();
        return interruptedObserverHandle;
    }

    public static final String inspectInterruptedWriteOnBridge$query(ComposerKt$$ExternalSyntheticLambda1 composerKt$$ExternalSyntheticLambda1, String str, ServiceClient$post$1 serviceClient$post$1, InterruptedObserverHandle interruptedObserverHandle, String str2) {
        return (String) composerKt$$ExternalSyntheticLambda1.invoke(str + " " + str2 + " " + serviceClient$post$1.invoke(interruptedObserverHandle.path), 15);
    }

    public static final Integer inspectInterruptedWriteOnBridge$readHal(Map map, JSONObject jSONObject, String str, ComposerKt$$ExternalSyntheticLambda1 composerKt$$ExternalSyntheticLambda1, String str2, Integer num) {
        String str3;
        String str4;
        Long longOrNull;
        int iIntValue = ((Number) MapsKt__MapsKt.getValue(map, str2)).intValue();
        if (jSONObject.getInt(str2) != iIntValue) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return null;
        }
        if (num == null) {
            str3 = "";
        } else {
            str3 = " i32 " + num;
        }
        String str5 = (String) composerKt$$ExternalSyntheticLambda1.invoke("/system/bin/service call " + str + " " + iIntValue + str3, 5);
        str5.getClass();
        Pattern patternCompile = Pattern.compile("Result:\\s*Parcel\\(\\s*00000000\\s+([0-9a-fA-F]{8})\\s+'[^']*'\\s*\\)");
        patternCompile.getClass();
        String string = StringsKt.trim(str5).toString();
        string.getClass();
        Matcher matcher = patternCompile.matcher(string);
        matcher.getClass();
        MatcherMatchResult matcherMatchResult = !matcher.matches() ? null : new MatcherMatchResult(matcher, string);
        if (matcherMatchResult != null && (str4 = (String) ((ReversedListReadOnly) matcherMatchResult.getGroupValues()).get(1)) != null && (longOrNull = StringsKt__StringsJVMKt.toLongOrNull(16, str4)) != null) {
            long jLongValue = longOrNull.longValue();
            if (0 > jLongValue || jLongValue >= 2147483648L) {
                longOrNull = null;
            }
            if (longOrNull != null) {
                return Integer.valueOf((int) longOrNull.longValue());
            }
        }
        return null;
    }

    public static boolean isArchivedSpaceTrial(RomProfile romProfile, String str) {
        romProfile.getClass();
        LinkedHashMap linkedHashMap = DormantSecondaryAdmission.original;
        return DormantSecondaryAdmission.applies(romProfile.dormantSecondaryTrial) || DormantSecondaryAdmission.glo(str, romProfile.hash);
    }

    public static boolean isBinderTransactionAllowedForPhase(int i, String str) {
        str.getClass();
        return !str.equals("boot-check") || ArraysKt.toSet(new Integer[]{0, 1, 5, 7, 9, 10, 11, 13, 20, 21, 22, 23, 24, 28, 38, 16777114}).contains(Integer.valueOf(i + (-1)));
    }

    public static PreservationPlanNotice parsePreservationPlanNotice(File file, RomProfile romProfile, String str) {
        file.getClass();
        String strRemovePrefix = null;
        if (!StringsKt__StringsJVMKt.startsWith(str, "CMT_SPACE_PRESERVATION_PREPARED\n", false)) {
            return null;
        }
        if (!BundleKt.hasReviewReceipt(romProfile, file)) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_SPACE_PRESERVATION_UNCONFIRMED");
            return null;
        }
        String name = file.getName();
        name.getClass();
        String str2 = romProfile.hash;
        str2.getClass();
        if (name.equals("4e0ebb8e-e566-488d-a872-2c817b0a3f15") && str2.equals("e89de93ecb82a79559deac41a139a2efde1c27660492451925a82ba12329d07b")) {
            strRemovePrefix = StringsKt.removePrefix("CMT_SPACE_PRESERVATION_PREPARED\n", str);
        }
        PreservationPlanNotice preservationPlanNotice = new PreservationPlanNotice();
        preservationPlanNotice.logTrimmedBody = strRemovePrefix;
        VarHandle.storeStoreFence();
        return preservationPlanNotice;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object probeInterruptedWriteIfEligible$finishInspection(File file, Function3 function3, File file2, IShellBridge iShellBridge, ContinuationImpl continuationImpl) throws Throwable {
        HistoricalSessionPolicy$probeInterruptedWriteIfEligible$finishInspection$1 historicalSessionPolicy$probeInterruptedWriteIfEligible$finishInspection$1;
        if (continuationImpl instanceof HistoricalSessionPolicy$probeInterruptedWriteIfEligible$finishInspection$1) {
            historicalSessionPolicy$probeInterruptedWriteIfEligible$finishInspection$1 = (HistoricalSessionPolicy$probeInterruptedWriteIfEligible$finishInspection$1) continuationImpl;
            int i = historicalSessionPolicy$probeInterruptedWriteIfEligible$finishInspection$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                historicalSessionPolicy$probeInterruptedWriteIfEligible$finishInspection$1.label = i - Integer.MIN_VALUE;
            } else {
                historicalSessionPolicy$probeInterruptedWriteIfEligible$finishInspection$1 = new HistoricalSessionPolicy$probeInterruptedWriteIfEligible$finishInspection$1(continuationImpl);
            }
        } else {
            historicalSessionPolicy$probeInterruptedWriteIfEligible$finishInspection$1 = new HistoricalSessionPolicy$probeInterruptedWriteIfEligible$finishInspection$1(continuationImpl);
        }
        Object obj = historicalSessionPolicy$probeInterruptedWriteIfEligible$finishInspection$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = historicalSessionPolicy$probeInterruptedWriteIfEligible$finishInspection$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                Object boundedText = TuplesKt.readBoundedText(file, "interrupted-access.token", 1024);
                if (boundedText != null && iShellBridge.rootAvailable()) {
                    historicalSessionPolicy$probeInterruptedWriteIfEligible$finishInspection$1.L$2 = file2;
                    historicalSessionPolicy$probeInterruptedWriteIfEligible$finishInspection$1.label = 1;
                    if (function3.invoke(iShellBridge, boundedText, historicalSessionPolicy$probeInterruptedWriteIfEligible$finishInspection$1) == obj2) {
                        return obj2;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i2 != 1) {
                Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            file2 = historicalSessionPolicy$probeInterruptedWriteIfEligible$finishInspection$1.L$2;
            ResultKt.throwOnFailure(obj);
            Files.deleteIfExists(file2.toPath());
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
        return Unit.INSTANCE;
    }

    public static void requireFreshSourceRefreshReady(File file, RomProfile romProfile, int i) {
        file.getClass();
        romProfile.getClass();
        String name = file.getName();
        name.getClass();
        if (!SimUpgrade.applies(name, romProfile.hash) || i != 69 || romProfile.wipeData || !Intrinsics.areEqual(StringsKt.trim(SimUpgrade.text(file, "data.policy", 128)).toString(), "keep") || !Intrinsics.areEqual(StringsKt.trim(SimUpgrade.text(file, "source.slot", 128)).toString(), "a") || !Intrinsics.areEqual(StringsKt.trim(SimUpgrade.text(file, "session.sha", 128)).toString(), "99f87205e467613cbeb829f214066e3d8e9b78d2a27fdffacda14da043828741") || !Intrinsics.areEqual(StringsKt.trim(SimUpgrade.text(file, "profile.sha", 128)).toString(), "e89de93ecb82a79559deac41a139a2efde1c27660492451925a82ba12329d07b") || !Intrinsics.areEqual(StringsKt.trim(SimUpgrade.text(file, "effective-contract.sha", 128)).toString(), romProfile.effectiveContractHash)) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_SPACE_REFRESH_SCOPE");
            return;
        }
        SimUpgrade.requireObserverRefreshReady$default(JobStore.Companion, file, romProfile.dormantSecondaryTrial, 12);
        if (Intrinsics.areEqual(DormantSecondaryAdmission.requireArchive(file).getString("archiveSha256"), "799707e92be7e14edd1fbab935a85d0868efb0fbb12d81d4074f0f8fc3304fe6")) {
            return;
        }
        Util$$ExternalSyntheticLambda2.m$1("Check failed.");
    }

    public static void requireNotFreshSourceReviewOnly(String str, String str2) {
        str.getClass();
        str2.getClass();
        String name = new File(str).getName();
        name.getClass();
        if (name.equals("4e0ebb8e-e566-488d-a872-2c817b0a3f15") && str2.equals("e89de93ecb82a79559deac41a139a2efde1c27660492451925a82ba12329d07b")) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_SPACE_REFRESH_REVIEW_REQUIRED");
        }
    }

    public static int requiredMinClientForTrial(JSONObject jSONObject) {
        jSONObject.getClass();
        if (jSONObject.optInt("schema") == 2 && Intrinsics.areEqual(jSONObject.optString("session"), "4e0ebb8e-e566-488d-a872-2c817b0a3f15") && Intrinsics.areEqual(jSONObject.optString("archiveSha256"), "e615f42634d97715b83920b5339e34b55e7bc0884cbc03a436020bde27da4c25")) {
            return 436;
        }
        if (DormantSecondaryAdmission.x8ProReviewed(jSONObject)) {
            return 423;
        }
        if (DormantSecondaryAdmission.x8Cn16(jSONObject)) {
            return 399;
        }
        if (DormantSecondaryAdmission.x8(jSONObject)) {
            return 396;
        }
        return DormantSecondaryAdmission.applies(jSONObject) ? 370 : 326;
    }

    public static boolean requiresExistingRootForSession(RomProfile romProfile, String str) {
        JSONObject jSONObject;
        romProfile.getClass();
        String str2 = romProfile.hash;
        str2.getClass();
        if (str.equals("4e0ebb8e-e566-488d-a872-2c817b0a3f15") && str2.equals("e89de93ecb82a79559deac41a139a2efde1c27660492451925a82ba12329d07b")) {
            return true;
        }
        return str.equals("4e0ebb8e-e566-488d-a872-2c817b0a3f15") && (jSONObject = romProfile.dormantSecondaryTrial) != null && jSONObject.optInt("schema") == 2 && Intrinsics.areEqual(jSONObject.optString("session"), "4e0ebb8e-e566-488d-a872-2c817b0a3f15") && Intrinsics.areEqual(jSONObject.optString("archiveSha256"), "e615f42634d97715b83920b5339e34b55e7bc0884cbc03a436020bde27da4c25");
    }

    public static void validateParentProfileForTrialUpgrade(RomProfile romProfile, String str) throws JSONException {
        String string;
        str.getClass();
        LinkedHashMap linkedHashMap = DormantSecondaryAdmission.original;
        JSONObject jSONObject = romProfile.dormantSecondaryTrial;
        if (DormantSecondaryAdmission.applies(jSONObject)) {
            if (jSONObject == null) {
                Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
                return;
            }
            if (jSONObject.optInt("schema") == 2 && Intrinsics.areEqual(jSONObject.optString("session"), "4e0ebb8e-e566-488d-a872-2c817b0a3f15") && Intrinsics.areEqual(jSONObject.optString("archiveSha256"), "e615f42634d97715b83920b5339e34b55e7bc0884cbc03a436020bde27da4c25")) {
                string = "e89de93ecb82a79559deac41a139a2efde1c27660492451925a82ba12329d07b";
            } else {
                String string2 = jSONObject.getString("session");
                string2.getClass();
                string = DormantSecondaryAdmission.binding(string2).getString("profileSha256");
            }
            if (str.equals(string)) {
                return;
            }
            Util$$ExternalSyntheticLambda2.m("CMT_SPACE_ADMISSION_PARENT");
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0074  */
    public static void validateProfileTrialRecipe(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        boolean z;
        jSONObject.getClass();
        jSONObject2.getClass();
        if (!DormantSecondaryAdmission.applies(jSONObject2)) {
            if (Intrinsics.areEqual(jSONObject.getString("id"), "v2_x9pro_glo17_102_full_keep") && Intrinsics.areEqual(jSONObject.getString("sourceFingerprint"), jSONObject.getString("targetFingerprint"))) {
                return;
            }
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return;
        }
        String string = jSONObject.getString("id");
        int i = jSONObject.getInt("runtimeRevision");
        String string2 = jSONObject.getString("sourceVersion");
        String string3 = jSONObject.getString("targetVersion");
        boolean z2 = false;
        boolean z3 = Intrinsics.areEqual(string, "v2_x9pro_cn17_105_glo17_102_keep") && i == 14 && Intrinsics.areEqual(string2, "PLG110_17.0.0.105(CN01)") && Intrinsics.areEqual(string3, "CPH2791_17.0.0.102(EX01)");
        int i2 = 4;
        if (DormantSecondaryAdmission.x8(jSONObject2) && Intrinsics.areEqual(string, "v2_x8pro_cn17_103_glo17_keep")) {
            if (i == (DormantSecondaryAdmission.x8ProReviewed(jSONObject2) ? 5 : 4) && Intrinsics.areEqual(string2, "PKC110_17.0.0.103(CN01)") && Intrinsics.areEqual(string3, "CPH2659_17.0.0.101(EX01)")) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (DormantSecondaryAdmission.x8Cn16(jSONObject2) && Intrinsics.areEqual(string, "v2_x8_cn16_500_glo17_keep")) {
            if (jSONObject2.optInt("schema") == 2 && Intrinsics.areEqual(jSONObject2.optString("session"), "4e0ebb8e-e566-488d-a872-2c817b0a3f15") && Intrinsics.areEqual(jSONObject2.optString("archiveSha256"), "e615f42634d97715b83920b5339e34b55e7bc0884cbc03a436020bde27da4c25")) {
                i2 = 5;
            }
            if (i == i2 && Intrinsics.areEqual(string2, "PKB110_16.0.10.500(CN01)") && Intrinsics.areEqual(string3, "CPH2651_17.0.0.121(EX01)")) {
                z2 = true;
            }
        }
        if (z3 || z || z2) {
            return;
        }
        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
    }

    public static Pair verifyBootDiagnosticSourceAndBuildScript(String str, String str2, String str3, RomProfile romProfile, DeviceInfo deviceInfo, ShellBridge$$ExternalSyntheticLambda3 shellBridge$$ExternalSyntheticLambda3) throws JSONException {
        boolean zSourceMatches;
        str.getClass();
        str3.getClass();
        romProfile.getClass();
        String name = new File(str).getName();
        if (Intrinsics.areEqual(name, "d08bd9a1-528d-4f8e-97b4-2a872bb491f4") && Intrinsics.areEqual(romProfile.hash, "8ab0437c3381661b27b5eab289dfc7f9832fbc0dc387c91b2ca869cdd59cc8b2")) {
            if (!str2.equals("2dccdbf9b82bbeccd58339f7df7c95fad80735049b8bc585a94356f3ea474512") || !str3.equals("9d9719fc1aa1e617e8e7543d89298f929a2524e13138f696e050351459791ff3")) {
                Util$$ExternalSyntheticLambda2.m$1("Check failed.");
                return null;
            }
            zSourceMatches = Trace.matches(name, romProfile, deviceInfo, ((Number) shellBridge$$ExternalSyntheticLambda3.invoke()).intValue());
        } else {
            zSourceMatches = DpKt.sourceMatches(deviceInfo, romProfile);
        }
        Boolean boolValueOf = Boolean.valueOf(zSourceMatches);
        JSONObject jSONObject = new JSONObject(new String(romProfile.raw, Charsets.UTF_8)).getJSONObject("device").getJSONObject("bootHal");
        if (!Intrinsics.areEqual(jSONObject.getString("service"), "android.hardware.boot.IBootControl/default") || jSONObject.getInt("version") != 1) {
            Util$$ExternalSyntheticLambda2.m$1("Check failed.");
            return null;
        }
        for (Map.Entry entry : MapsKt__MapsKt.mapOf(new Pair("versionCode", 16777215), new Pair("active", 1), new Pair("current", 2), new Pair("slots", 3), new Pair("merge", 4), new Pair("bootable", 6), new Pair("successful", 7)).entrySet()) {
            String str4 = (String) entry.getKey();
            if (jSONObject.getInt(str4) != ((Number) entry.getValue()).intValue()) {
                Util$$ExternalSyntheticLambda2.m$1("CMT_BOOT_CHECK_HAL_CHANGED");
                return null;
            }
        }
        return new Pair(boolValueOf, "set -eu\ntest -f /data/local/tmp/.cmtoppo.lock && test ! -L /data/local/tmp/.cmtoppo.lock\nexec 8< /data/local/tmp/.cmtoppo.lock\n/system/bin/flock -n 0 <&8\necho CMT_BOOT_CHECK_HAL\nversion=$(/system/bin/service call android.hardware.boot.IBootControl/default 16777215)\nprintf '%s\\n' \"$version\"\nprintf '%s\\n' \"$version\" | /system/bin/grep -Eq \"Result: Parcel\\([[:space:]]*00000000[[:space:]]+00000001([[:space:]]|$)\"\nfor args in \"1\" \"2\" \"3\" \"4\" \"6 i32 0\" \"6 i32 1\" \"7 i32 0\" \"7 i32 1\"; do\n    echo \"call=$args\"\n    /system/bin/service call android.hardware.boot.IBootControl/default $args\ndone\necho CMT_BOOT_CHECK_SNAPSHOT\nif test -f /metadata/ota/state && test ! -L /metadata/ota/state; then\n    /system/bin/stat -c 'state_bytes=%s' /metadata/ota/state\n    /system/bin/sha256sum /metadata/ota/state\n    /system/bin/head -c 1024 /metadata/ota/state | /system/bin/base64\nelse echo state_absent; fi\n/system/bin/ls -1A /metadata/ota/snapshots 2>&1 | /system/bin/head -64 || true\necho CMT_BOOT_CHECK_MISC\n/system/bin/dd if=/dev/block/by-name/misc bs=1 skip=2048 count=64 2>/dev/null | /system/bin/base64\necho CMT_BOOT_CHECK_PRELOADER\nfor part in preloader_raw_a preloader_raw_b; do\n    path=/dev/block/by-name/$part\n    if test -b \"$path\"; then\n        bytes=$(/system/bin/blockdev --getsize64 \"$path\")\n        echo \"$part bytes=$bytes\"\n        case \"$bytes\" in ''|*[!0-9]*) exit 1;; esac\n        if test \"$bytes\" -gt 0 && test \"$bytes\" -le 8388608; then /system/bin/sha256sum \"$path\"; else echo size_not_qualified; fi\n    else echo \"$part unavailable\"; fi\ndone\necho CMT_BOOT_CHECK_PSTORE\ncount=0\nfor file in /sys/fs/pstore/console-ramoops* /sys/fs/pstore/dmesg-ramoops*; do\n    if test -f \"$file\" && test ! -L \"$file\"; then\n        echo \"$file\"\n        /system/bin/tail -c 1200 \"$file\" 2>&1 || true\n        count=$((count+1)); test \"$count\" -lt 2 || break\n    fi\ndone\ntest \"$count\" -gt 0 || echo pstore_no_records\necho CMT_BOOT_CHECK_END");
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x0331, code lost:
    
        if (r0.contains(com.xuannguyen.cmtoppo.core.SimUpgrade.parse(r2)) == false) goto L125;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.xuannguyen.cmtoppo.core.HistoricalSessionPolicy.InterruptedObserverHandle verifyBridgeObserverDeploy(com.xuannguyen.cmtoppo.core.HistoricalSessionPolicy.BridgeObserverVerifyRequest r32) {
        /*
            Method dump skipped, instruction units count: 831
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.core.HistoricalSessionPolicy.verifyBridgeObserverDeploy(com.xuannguyen.cmtoppo.core.HistoricalSessionPolicy$BridgeObserverVerifyRequest):com.xuannguyen.cmtoppo.core.HistoricalSessionPolicy$InterruptedObserverHandle");
    }

    /* JADX WARN: Code duplicated, block: B:112:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:88:0x0266 A[Catch: Exception -> 0x0284, TryCatch #6 {Exception -> 0x0284, blocks: (B:86:0x025c, B:88:0x0266, B:96:0x0289, B:91:0x027c, B:92:0x0283), top: B:131:0x025c }] */
    /* JADX WARN: Code duplicated, block: B:90:0x027b  */
    /* JADX WARN: Code duplicated, block: B:91:0x027c A[Catch: Exception -> 0x0284, TryCatch #6 {Exception -> 0x0284, blocks: (B:86:0x025c, B:88:0x0266, B:96:0x0289, B:91:0x027c, B:92:0x0283), top: B:131:0x025c }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0287  */
    /* JADX WARN: Code duplicated, block: B:99:0x02c4 A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01b3, code lost:
    
        if (probeInterruptedWriteIfEligible$finishInspection(r1, r5, r9, r5, r2) == r3) goto L98;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object probeInterruptedWriteIfEligible(com.xuannguyen.cmtoppo.core.HistoricalSessionPolicy.InterruptedWriteProbeRequest r31, kotlin.coroutines.jvm.internal.ContinuationImpl r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 787
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.core.HistoricalSessionPolicy.probeInterruptedWriteIfEligible(com.xuannguyen.cmtoppo.core.HistoricalSessionPolicy$InterruptedWriteProbeRequest, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
