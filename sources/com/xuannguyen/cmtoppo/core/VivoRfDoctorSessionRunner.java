package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.xuannguyen.cmtoppo.DeviceInfo;
import com.xuannguyen.cmtoppo.MainViewModel$$ExternalSyntheticLambda4;
import java.io.File;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.UnsignedKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoRfDoctorSessionRunner {
    public static final List HEARTBEATS = UnsignedKt.listOf((Object[]) new String[]{"Chuyên gia AI đang đối chiếu độ ổn định tín hiệu thu phát 2 SIM trên máy...", "AI đang tính toán cấu hình băng tần 4G/5G tối ưu cho vùng sóng hiện tại...", "Quá trình phân tích AI chuyên sâu đang tiếp tục — vui lòng giữ màn hình sáng..."});
    public static final Regex RAW_LIVE_LOG_JARGON_RE = new Regex("\\b(?:-?\\d+(?:\\.\\d+)?\\s*dBm|\\d+(?:\\.\\d+)?\\s*Mbps|\\d+(?:\\.\\d+)?%\\s*mất gói|4x4\\s*MIMO|RF139|MTU(?:\\s*\\d+\\s*B)?|RSRP(?:/SINR)?|SINR|FBRX|MIPI|ML1A|ML1B|ML6B|NT00|AA01|EL8L|EPBSEH|E5GOPT|ETXANT|ERAT|0x[0-9a-f]{4}|mml1_utas(?:\\.c(?::\\d+)?)?|ASSERT|CCCI|MIPC|CALIBRAT)\\b", RegexOption.IGNORE_CASE);
    public Function0 clockMs;
    public Function2 sleepMs;

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class SessionInput {
        public final String activeRfMode;
        public final InstallCompletion.VivoRfUpgradeEvidence baselineEvidence;
        public final String capturedDiagJson;
        public final int currentAppliedRev;
        public final MainViewModel$$ExternalSyntheticLambda4 currentInstallPercent;
        public final String deviceHash;
        public final DeviceInfo deviceInfo;
        public final boolean isDeepReoptimizeRun;
        public final File job;
        public final File localDiagFile;
        public final RomProfile profile;
        public final VivoVerifiedBomsBundle rfVerifiedProfiles;
        public final String stockOrigin;
        public final String userSymptom;

        public SessionInput(File file, RomProfile romProfile, DeviceInfo deviceInfo, String str, String str2, boolean z, String str3, File file2, VivoVerifiedBomsBundle vivoVerifiedBomsBundle, InstallCompletion.VivoRfUpgradeEvidence vivoRfUpgradeEvidence, String str4, String str5, int i, MainViewModel$$ExternalSyntheticLambda4 mainViewModel$$ExternalSyntheticLambda4) {
            file.getClass();
            romProfile.getClass();
            deviceInfo.getClass();
            str2.getClass();
            file2.getClass();
            this.job = file;
            this.profile = romProfile;
            this.deviceInfo = deviceInfo;
            this.deviceHash = str;
            this.activeRfMode = str2;
            this.isDeepReoptimizeRun = z;
            this.userSymptom = str3;
            this.localDiagFile = file2;
            this.rfVerifiedProfiles = vivoVerifiedBomsBundle;
            this.baselineEvidence = vivoRfUpgradeEvidence;
            this.capturedDiagJson = str4;
            this.stockOrigin = str5;
            this.currentAppliedRev = i;
            this.currentInstallPercent = mainViewModel$$ExternalSyntheticLambda4;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof SessionInput) {
                SessionInput sessionInput = (SessionInput) obj;
                return Intrinsics.areEqual(this.job, sessionInput.job) && Intrinsics.areEqual(this.profile, sessionInput.profile) && Intrinsics.areEqual(this.deviceInfo, sessionInput.deviceInfo) && this.deviceHash.equals(sessionInput.deviceHash) && Intrinsics.areEqual(this.activeRfMode, sessionInput.activeRfMode) && this.isDeepReoptimizeRun == sessionInput.isDeepReoptimizeRun && this.userSymptom.equals(sessionInput.userSymptom) && Intrinsics.areEqual(this.localDiagFile, sessionInput.localDiagFile) && Intrinsics.areEqual(this.rfVerifiedProfiles, sessionInput.rfVerifiedProfiles) && this.baselineEvidence.equals(sessionInput.baselineEvidence) && Intrinsics.areEqual(this.capturedDiagJson, sessionInput.capturedDiagJson) && Intrinsics.areEqual(this.stockOrigin, sessionInput.stockOrigin) && this.currentAppliedRev == sessionInput.currentAppliedRev && this.currentInstallPercent == sessionInput.currentInstallPercent;
            }
            return false;
        }

        public final int hashCode() {
            int iHashCode = (this.localDiagFile.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((this.deviceInfo.hashCode() + ((this.profile.hashCode() + (this.job.hashCode() * 31)) * 31)) * 31, 31, this.deviceHash), 31, this.activeRfMode), 31, this.isDeepReoptimizeRun), 31, this.userSymptom)) * 31;
            VivoVerifiedBomsBundle vivoVerifiedBomsBundle = this.rfVerifiedProfiles;
            int iHashCode2 = (this.baselineEvidence.hashCode() + ((iHashCode + (vivoVerifiedBomsBundle == null ? 0 : vivoVerifiedBomsBundle.hashCode())) * 31)) * 31;
            String str = this.capturedDiagJson;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.stockOrigin;
            return this.currentInstallPercent.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.currentAppliedRev, (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("SessionInput(job=");
            sb.append(this.job);
            sb.append(", profile=");
            sb.append(this.profile);
            sb.append(", deviceInfo=");
            sb.append(this.deviceInfo);
            sb.append(", deviceHash=");
            sb.append(this.deviceHash);
            sb.append(", activeRfMode=");
            ErrorCode$EnumUnboxingLocalUtility.m(sb, this.activeRfMode, ", isDeepReoptimizeRun=", this.isDeepReoptimizeRun, ", userSymptom=");
            sb.append(this.userSymptom);
            sb.append(", localDiagFile=");
            sb.append(this.localDiagFile);
            sb.append(", rfVerifiedProfiles=");
            sb.append(this.rfVerifiedProfiles);
            sb.append(", baselineEvidence=");
            sb.append(this.baselineEvidence);
            sb.append(", capturedDiagJson=");
            ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.capturedDiagJson, ", stockOrigin=", this.stockOrigin, ", currentAppliedRev=");
            sb.append(this.currentAppliedRev);
            sb.append(", currentInstallPercent=");
            sb.append(this.currentInstallPercent);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: com.xuannguyen.cmtoppo.core.VivoRfDoctorSessionRunner$runInlineOptimization$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class AnonymousClass1 extends ContinuationImpl {
        public int I$0;
        public int I$1;
        public int I$2;
        public int I$3;
        public int I$4;
        public int I$5;
        public int I$6;
        public int I$7;
        public int I$8;
        public long J$0;
        public long J$1;
        public long J$2;
        public long J$3;
        public long J$4;
        public long J$5;
        public long J$6;
        public long J$7;
        public long J$8;
        public long J$9;
        public SessionInput L$0;
        public FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1 L$1;
        public String L$11;
        public Ref$ObjectRef L$14;
        public String L$15;
        public HashSet L$16;
        public HashSet L$17;
        public HashSet L$18;
        public InstallCompletion.VivoRfUpgradeEvidence L$19;
        public File L$2;
        public List L$20;
        public VivoRfVerifySummary L$21;
        public Ref$IntRef L$22;
        public Ref$IntRef L$23;
        public VivoRfDiagnosisPollResult L$24;
        public Object L$25;
        public Ref$ObjectRef L$26;
        public String L$28;
        public InstallCompletion.VivoRfUpgradeEvidence L$3;
        public String L$4;
        public String L$5;
        public String L$6;
        public String L$7;
        public boolean Z$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VivoRfDoctorSessionRunner.this.runInlineOptimization(null, null, this);
        }
    }

    public static final void runInlineOptimization$restoreBaselineJobMarkers(String str, String str2, String str3, String str4, File file) {
        Iterator it = UnsignedKt.listOf((Object[]) new String[]{"worker.failure", "worker.first-failure", "vivo.rf_upgrade.failed"}).iterator();
        while (it.hasNext()) {
            try {
                new File(file, (String) it.next()).delete();
            } catch (Throwable th) {
                ResultKt.createFailure(th);
            }
        }
        if (str != null && !StringsKt.isBlank(str)) {
            try {
                SimUpgrade simUpgrade = JobStore.Companion;
                SimUpgrade.atomic(new File(file, "vivo.rf_upgrade.ok"), str);
            } catch (Throwable th2) {
                ResultKt.createFailure(th2);
            }
        }
        if (str2 != null && !StringsKt.isBlank(str2)) {
            try {
                SimUpgrade simUpgrade2 = JobStore.Companion;
                SimUpgrade.atomic(new File(file, "done"), str2);
            } catch (Throwable th3) {
                ResultKt.createFailure(th3);
            }
        }
        if (str3 != null && !StringsKt.isBlank(str3)) {
            try {
                SimUpgrade simUpgrade3 = JobStore.Companion;
                SimUpgrade.atomic(new File(file, "status.json"), str3);
            } catch (Throwable th4) {
                ResultKt.createFailure(th4);
            }
        }
        if (str4 == null || StringsKt.isBlank(str4)) {
            return;
        }
        try {
            SimUpgrade simUpgrade4 = JobStore.Companion;
            SimUpgrade.atomic(new File(file, "engine.step"), str4);
        } catch (Throwable th5) {
            ResultKt.createFailure(th5);
        }
    }

    /* JADX WARN: Not initialized variable reg: 70, insn: 0x067d: MOVE (r8 I:??[OBJECT, ARRAY]) = (r70 I:??[OBJECT, ARRAY]), block:B:57:0x067d */
    /* JADX WARN: Not initialized variable reg: 71, insn: 0x067f: MOVE (r14 I:??[OBJECT, ARRAY]) = (r71 I:??[OBJECT, ARRAY]), block:B:57:0x067d */
    /* JADX WARN: Not initialized variable reg: 72, insn: 0x0681: MOVE (r9 I:??[OBJECT, ARRAY]) = (r72 I:??[OBJECT, ARRAY]), block:B:57:0x067d */
    /* JADX WARN: Not initialized variable reg: 73, insn: 0x0683: MOVE (r1 I:??[OBJECT, ARRAY]) = (r73 I:??[OBJECT, ARRAY]), block:B:57:0x067d */
    /* JADX WARN: Not initialized variable reg: 74, insn: 0x0685: MOVE (r28 I:??[OBJECT, ARRAY]) = (r74 I:??[OBJECT, ARRAY]), block:B:57:0x067d */
    /* JADX WARN: Not initialized variable reg: 75, insn: 0x0687: MOVE (r15 I:??[OBJECT, ARRAY]) = (r75 I:??[OBJECT, ARRAY]), block:B:57:0x067d */
    /* JADX WARN: Not initialized variable reg: 76, insn: 0x0678: MOVE (r3 I:??[OBJECT, ARRAY]) = (r76 I:??[OBJECT, ARRAY]), block:B:55:0x0678 */
    /* JADX WARN: Not initialized variable reg: 76, insn: 0x0689: MOVE (r3 I:??[OBJECT, ARRAY]) = (r76 I:??[OBJECT, ARRAY]), block:B:57:0x067d */
    /* JADX WARN: Not initialized variable reg: 76, insn: 0x068e: MOVE (r3 I:??[OBJECT, ARRAY]) = (r76 I:??[OBJECT, ARRAY]), block:B:59:0x068e */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1395:0x2e58 -> B:1978:0x0dbd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1647:0x3596 -> B:1978:0x0dbd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1692:0x3711 -> B:1693:0x373b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:493:0x162e -> B:2069:0x11ba). Please report as a decompilation issue!!! */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 145581. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final java.lang.Object runInlineOptimization(com.xuannguyen.cmtoppo.core.VivoRfDoctorSessionRunner.SessionInput r219, com.xuannguyen.cmtoppo.core.FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1 r220, kotlin.coroutines.jvm.internal.ContinuationImpl r221) {
        /*
            Method dump skipped, instruction units count: 14558
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.core.VivoRfDoctorSessionRunner.runInlineOptimization(com.xuannguyen.cmtoppo.core.VivoRfDoctorSessionRunner$SessionInput, com.xuannguyen.cmtoppo.core.FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
