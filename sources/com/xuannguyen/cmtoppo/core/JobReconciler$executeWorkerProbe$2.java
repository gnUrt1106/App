package com.xuannguyen.cmtoppo.core;

import com.xuannguyen.cmtoppo.DeviceInfo;
import com.xuannguyen.cmtoppo.MainViewModel$jobReconciler$1;
import com.xuannguyen.cmtoppo.service.Access;
import java.io.File;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class JobReconciler$executeWorkerProbe$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Access $access;
    public final /* synthetic */ int $bootCount;
    public final /* synthetic */ boolean $bootStateAllowedForProfile;
    public final /* synthetic */ long $bootWaitSeconds;
    public final /* synthetic */ DeviceInfo $device;
    public final /* synthetic */ boolean $inspectInterruptedWrite;
    public final /* synthetic */ File $jobDir;
    public final /* synthetic */ RomProfile $profile;
    public /* synthetic */ Object L$0;
    public String L$1;
    public Ref$ObjectRef L$2;
    public boolean label;
    public final /* synthetic */ JobReconciler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JobReconciler$executeWorkerProbe$2(JobReconciler jobReconciler, RomProfile romProfile, File file, int i, DeviceInfo deviceInfo, boolean z, Access access, boolean z2, long j, Continuation continuation) {
        super(2, continuation);
        this.this$0 = jobReconciler;
        this.$profile = romProfile;
        this.$jobDir = file;
        this.$bootCount = i;
        this.$device = deviceInfo;
        this.$inspectInterruptedWrite = z;
        this.$access = access;
        this.$bootStateAllowedForProfile = z2;
        this.$bootWaitSeconds = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        JobReconciler$executeWorkerProbe$2 jobReconciler$executeWorkerProbe$2 = new JobReconciler$executeWorkerProbe$2(this.this$0, this.$profile, this.$jobDir, this.$bootCount, this.$device, this.$inspectInterruptedWrite, this.$access, this.$bootStateAllowedForProfile, this.$bootWaitSeconds, continuation);
        jobReconciler$executeWorkerProbe$2.L$0 = obj;
        return jobReconciler$executeWorkerProbe$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((JobReconciler$executeWorkerProbe$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:110:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:111:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:113:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:116:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:117:0x0201  */
    /* JADX WARN: Code duplicated, block: B:120:0x020a  */
    /* JADX WARN: Code duplicated, block: B:121:0x0211  */
    /* JADX WARN: Code duplicated, block: B:124:0x021a  */
    /* JADX WARN: Code duplicated, block: B:125:0x021f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0222  */
    /* JADX WARN: Code duplicated, block: B:130:0x022c  */
    /* JADX WARN: Code duplicated, block: B:143:0x025e  */
    /* JADX WARN: Code duplicated, block: B:146:0x026a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:150:0x0280  */
    /* JADX WARN: Code duplicated, block: B:153:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:160:0x030e  */
    /* JADX WARN: Code duplicated, block: B:161:0x0311  */
    /* JADX WARN: Code duplicated, block: B:171:0x032b  */
    /* JADX WARN: Code duplicated, block: B:179:0x0351  */
    /* JADX WARN: Code duplicated, block: B:182:0x0356  */
    /* JADX WARN: Code duplicated, block: B:184:0x0384  */
    /* JADX WARN: Code duplicated, block: B:188:0x0391 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:201:0x03b5 A[Catch: all -> 0x03b3, TryCatch #11 {all -> 0x03b3, blocks: (B:186:0x038b, B:193:0x03a5, B:196:0x03aa, B:203:0x03bb, B:192:0x03a1, B:201:0x03b5, B:189:0x0393), top: B:257:0x038b, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:203:0x03bb A[Catch: all -> 0x03b3, TRY_LEAVE, TryCatch #11 {all -> 0x03b3, blocks: (B:186:0x038b, B:193:0x03a5, B:196:0x03aa, B:203:0x03bb, B:192:0x03a1, B:201:0x03b5, B:189:0x0393), top: B:257:0x038b, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:208:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:211:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:213:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:222:0x040f  */
    /* JADX WARN: Code duplicated, block: B:224:0x0413  */
    /* JADX WARN: Code duplicated, block: B:226:0x041b  */
    /* JADX WARN: Code duplicated, block: B:229:0x042b  */
    /* JADX WARN: Code duplicated, block: B:231:0x0433 A[PHI: r0
      0x0433: PHI (r0v69 java.lang.String) = (r0v68 java.lang.String), (r0v71 java.lang.String) binds: [B:228:0x0429, B:230:0x0431] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:232:0x0435  */
    /* JADX WARN: Code duplicated, block: B:239:0x01bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:0x0317 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x00e4 A[Catch: all -> 0x00e7, TryCatch #4 {all -> 0x00e7, blocks: (B:52:0x00de, B:54:0x00e4, B:57:0x00e9), top: B:243:0x00de }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0107  */
    /* JADX WARN: Code duplicated, block: B:72:0x011f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0150  */
    /* JADX WARN: Code duplicated, block: B:84:0x0163  */
    /* JADX WARN: Code duplicated, block: B:86:0x0170  */
    /* JADX WARN: Code duplicated, block: B:89:0x017e  */
    /* JADX WARN: Code duplicated, block: B:92:0x019b A[Catch: all -> 0x01a1, TRY_LEAVE, TryCatch #1 {all -> 0x01a1, blocks: (B:90:0x0191, B:92:0x019b), top: B:237:0x0191 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x01b0  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Ref$ObjectRef ref$ObjectRef;
        String str;
        Object objCreateFailure;
        Object objObserveWorker;
        Object objCreateFailure2;
        Throwable thM691exceptionOrNullimpl;
        String str2;
        File file;
        Object objCreateFailure3;
        JSONObject jSONObject;
        File file2;
        String str3;
        String strOptString;
        boolean zAreEqual;
        int i;
        String str4;
        String boundedText;
        Object objCreateFailure4;
        JSONObject jSONObjectPut;
        String string;
        String strOptString2;
        String strOptString3;
        boolean zAreEqual2;
        String strOptString4;
        boolean z;
        WorkerObservation workerObservation;
        String engineBootStamp;
        WorkerObservation workerObservation2;
        LedgerVerdict ledgerVerdictProject;
        boolean z2;
        Object objCreateFailure5;
        Throwable thM691exceptionOrNullimpl2;
        Object objCreateFailure6;
        JSONObject jSONObjectM724m;
        String str5;
        String str6;
        WorkerObservation workerObservation3;
        WorkerObservation workerObservation4;
        String str7;
        String str8;
        String boundedText2;
        Object objCreateFailure7;
        WorkerObservation workerObservation5;
        String string2;
        String message;
        String str9;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        boolean z3 = this.label;
        DeviceInfo deviceInfo = this.$device;
        JobReconciler jobReconciler = this.this$0;
        RomProfile romProfile = this.$profile;
        File file3 = this.$jobDir;
        if (!z3) {
            ResultKt.throwOnFailure(obj);
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            JobStore jobStore = jobReconciler.sessionStateStore.jobStore(romProfile);
            JSONObject boundedJson = TuplesKt.readBoundedJson(file3, "status.json", 16384);
            int iOptInt = boundedJson != null ? boundedJson.optInt("pid", 0) : 0;
            boolean z4 = romProfile.getOemEngine() || romProfile.getVivoRegionSwitch() || romProfile.getVivoSm31Stage2() || romProfile.getVivoRfUpgrade() || romProfile.getVivoPreloadStage2() || romProfile.getVivoCnCamera() || romProfile.getVivoZaloAudio() || romProfile.getVivoDeviceNotice();
            RomProfile romProfile2 = this.$profile;
            boolean z5 = this.$inspectInterruptedWrite;
            int i2 = this.$bootCount;
            Access access = this.$access;
            boolean z6 = this.$bootStateAllowedForProfile;
            long j = this.$bootWaitSeconds;
            try {
                MainViewModel$jobReconciler$1 mainViewModel$jobReconciler$1 = jobReconciler.workerRuntime;
                String strSessionHash = jobStore.sessionHash(file3);
                try {
                    objCreateFailure = jobStore.bootstrapHash(file3);
                } catch (Throwable th) {
                    objCreateFailure = ResultKt.createFailure(th);
                }
                if (objCreateFailure instanceof Result.Failure) {
                    objCreateFailure = null;
                }
                ref$ObjectRef = ref$ObjectRef2;
                try {
                    WorkerProbeRequest workerProbeRequest = new WorkerProbeRequest(file3, romProfile2, strSessionHash, (String) objCreateFailure, iOptInt, z4, z5, deviceInfo.slot, i2, access, deviceInfo.bootCompleted, z6, j);
                    this.L$0 = coroutineScope;
                    this.L$1 = "";
                    this.L$2 = ref$ObjectRef;
                    try {
                        this.label = true;
                        objObserveWorker = mainViewModel$jobReconciler$1.this$0.observeWorker(workerProbeRequest, this);
                        if (objObserveWorker == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        str = "";
                        WorkerProbeReading workerProbeReading = (WorkerProbeReading) objObserveWorker;
                        str9 = workerProbeReading.bootStamp;
                        if (str9 != null) {
                            ref$ObjectRef.element = str9;
                        }
                        objCreateFailure2 = workerProbeReading.rawStatusJson;
                    } catch (Throwable th2) {
                        th = th2;
                        str = "";
                        objCreateFailure2 = ResultKt.createFailure(th);
                        thM691exceptionOrNullimpl = Result.m691exceptionOrNullimpl(objCreateFailure2);
                        if (thM691exceptionOrNullimpl != null) {
                            JSONObject jSONObjectPut2 = ErrorCode$EnumUnboxingLocalUtility.m724m("state", "UNKNOWN").put("cause", thM691exceptionOrNullimpl.getClass().getSimpleName());
                            List list = ErrorReport.files;
                            message = thM691exceptionOrNullimpl.getMessage();
                            if (message == null) {
                                message = "";
                            }
                            objCreateFailure2 = jSONObjectPut2.put("detail", StringsKt.take(2048, ErrorReport.redact$app(message))).toString();
                            objCreateFailure2.getClass();
                        }
                        str2 = (String) objCreateFailure2;
                        file = new File(file3, "worker-observation.json");
                        objCreateFailure3 = new JSONObject(str2);
                        if (objCreateFailure3 instanceof Result.Failure) {
                            objCreateFailure3 = null;
                        }
                        jSONObject = (JSONObject) objCreateFailure3;
                        str3 = str;
                        file2 = new File(file3, "interrupted-write-check.json");
                        if (jSONObject != null) {
                            strOptString = jSONObject.optString("observation");
                        } else {
                            strOptString = null;
                        }
                        zAreEqual = Intrinsics.areEqual(strOptString, "interrupted_write_v1");
                        i = this.$bootCount;
                        if (zAreEqual) {
                            string2 = jSONObject.put("boot", i).toString();
                            string2.getClass();
                            if (!Intrinsics.areEqual(TuplesKt.readBoundedText(file3, "interrupted-write-check.json", 16384), string2)) {
                                SimUpgrade simUpgrade = JobStore.Companion;
                                SimUpgrade.atomic(file2, string2);
                            }
                            String strOptString5 = jSONObject.optString("cause");
                            strOptString5.getClass();
                            str4 = strOptString5;
                        } else {
                            str4 = str3;
                        }
                        boundedText = TuplesKt.readBoundedText(file3, "interrupted-write-check.json", 16384);
                        if (boundedText != null) {
                            objCreateFailure4 = new JSONObject(boundedText);
                            if (objCreateFailure4 instanceof Result.Failure) {
                                objCreateFailure4 = null;
                            }
                            JSONObject jSONObject2 = (JSONObject) objCreateFailure4;
                            if (jSONObject == null) {
                                JSONObject jSONObject3 = new JSONObject();
                                WorkerObservation.Companion.getClass();
                                jSONObjectPut = jSONObject3.put("state", SimUpgrade.parse(str2).name());
                            } else {
                                jSONObjectPut = jSONObject;
                            }
                            string = jSONObjectPut.put("lastInterruptedWriteCheck", jSONObject2).toString();
                        } else {
                            string = str2;
                        }
                        string.getClass();
                        if (jSONObject != null) {
                            strOptString2 = jSONObject.optString("observation");
                        } else {
                            strOptString2 = null;
                        }
                        boolean zAreEqual3 = Intrinsics.areEqual(strOptString2, "retained_worker_v1");
                        if (jSONObject != null) {
                            strOptString3 = jSONObject.optString("observedPhase");
                        } else {
                            strOptString3 = null;
                        }
                        zAreEqual2 = Intrinsics.areEqual(strOptString3, "root");
                        if (jSONObject != null) {
                            strOptString4 = jSONObject.optString("cause");
                        } else {
                            strOptString4 = null;
                        }
                        if (strOptString4 == null) {
                            strOptString4 = "";
                        }
                        if (TuplesKt.exists(file3, "worker.requested")) {
                            z = false;
                        } else {
                            z = false;
                        }
                        WorkerObservation.Companion.getClass();
                        workerObservation = SimUpgrade.parse(str2);
                        if (zAreEqual2) {
                            workerObservation = WorkerObservation.UNKNOWN;
                        }
                        WorkerObservation workerObservation6 = workerObservation;
                        Regex regex = SessionLedger.HEX64;
                        String strCurrentBootStamp = SessionLedger.currentBootStamp();
                        String str10 = deviceInfo.slot;
                        engineBootStamp = (String) ref$ObjectRef.element;
                        if (engineBootStamp == null) {
                            engineBootStamp = jobReconciler.getEngineBootStamp();
                        }
                        workerObservation2 = workerObservation6;
                        ledgerVerdictProject = SessionLedger.project(SessionLedger.scanDiskFacts(file3), new LedgerQuery(this.$profile, str10, this.$bootCount, engineBootStamp, strCurrentBootStamp, workerObservation6, zAreEqual3, null, romProfile.dormantSecondaryTrial, 3456));
                        if (zAreEqual2) {
                            boolean z7 = UnsignedKt.getLastQuery(ledgerVerdictProject).bridgeRetained;
                            String str11 = ledgerVerdictProject.effectiveBootStamp;
                            String str12 = UnsignedKt.getLastQuery(ledgerVerdictProject).currentSlot;
                            int i3 = UnsignedKt.getLastQuery(ledgerVerdictProject).bootCount;
                            str11.getClass();
                            str12.getClass();
                            RawJobDiskFacts facts = UnsignedKt.getFacts(ledgerVerdictProject);
                            LedgerQuery lastQuery = UnsignedKt.getLastQuery(ledgerVerdictProject);
                            ledgerVerdictProject = SessionLedger.project(facts, new LedgerQuery(lastQuery.profile, str12, i3, str11, lastQuery.localProcBootStamp, workerObservation5, z7, lastQuery.completedOverride, lastQuery.explicitRebooted, lastQuery.dormantSecondaryTrial, lastQuery.gloArchive, lastQuery.allowLauncherRecovery));
                            workerObservation2 = workerObservation5;
                        }
                        if (SimUpgrade.parse(string) == WorkerObservation.UNKNOWN) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            objCreateFailure5 = new JSONObject(ledgerVerdictProject.diagnosticMarkersJson);
                            thM691exceptionOrNullimpl2 = Result.m691exceptionOrNullimpl(objCreateFailure5);
                            if (thM691exceptionOrNullimpl2 != null) {
                                objCreateFailure5 = ErrorCode$EnumUnboxingLocalUtility.m724m("state", "UNOBSERVED").put("errorClass", thM691exceptionOrNullimpl2.getClass().getSimpleName());
                            }
                            JSONObject jSONObject4 = (JSONObject) objCreateFailure5;
                            objCreateFailure6 = new JSONObject(string);
                            if (objCreateFailure6 instanceof Result.Failure) {
                                objCreateFailure6 = null;
                            }
                            jSONObjectM724m = (JSONObject) objCreateFailure6;
                            if (jSONObjectM724m == null) {
                                jSONObjectM724m = ErrorCode$EnumUnboxingLocalUtility.m724m("state", "UNKNOWN");
                            }
                            jSONObjectM724m.remove("observedAt");
                            String string3 = jSONObjectM724m.put("localSession", jSONObject4).put("bootCount", i).toString();
                            String string4 = new JSONObject(string3).put("observedAt", System.currentTimeMillis()).toString();
                            string4.getClass();
                            str5 = string4;
                            str6 = string3;
                        } else {
                            str5 = string;
                            str6 = null;
                        }
                        boundedText2 = TuplesKt.readBoundedText(file3, "worker-observation.json", 32768);
                        if (!z2) {
                            if (!Intrinsics.areEqual(boundedText2, str5)) {
                                SimUpgrade simUpgrade2 = JobStore.Companion;
                                SimUpgrade.atomic(file, str5);
                            }
                        } else if (!Intrinsics.areEqual(boundedText2, str5)) {
                            SimUpgrade simUpgrade3 = JobStore.Companion;
                            SimUpgrade.atomic(file, str5);
                        }
                        workerObservation3 = WorkerObservation.UNKNOWN;
                        if (workerObservation2 == workerObservation3) {
                            workerObservation4 = ledgerVerdictProject.worker;
                        } else {
                            workerObservation4 = ledgerVerdictProject.worker;
                        }
                        if (workerObservation4 != workerObservation3) {
                            if (workerObservation4 == workerObservation3) {
                                jobReconciler.lastTerminalProbeKey = "";
                                jobReconciler.lastTerminalProbeAtMs = 0L;
                                jobReconciler.lastTerminalProbeCause = "";
                            } else {
                                jobReconciler.lastTerminalProbeKey = "";
                                jobReconciler.lastTerminalProbeAtMs = 0L;
                                jobReconciler.lastTerminalProbeCause = "";
                            }
                        } else if (workerObservation4 == workerObservation3) {
                            jobReconciler.lastTerminalProbeKey = "";
                            jobReconciler.lastTerminalProbeAtMs = 0L;
                            jobReconciler.lastTerminalProbeCause = "";
                        } else {
                            jobReconciler.lastTerminalProbeKey = "";
                            jobReconciler.lastTerminalProbeAtMs = 0L;
                            jobReconciler.lastTerminalProbeCause = "";
                        }
                        str7 = (String) ref$ObjectRef.element;
                        if (str7 == null) {
                            str7 = ledgerVerdictProject.effectiveBootStamp;
                            if (StringsKt.isBlank(str7)) {
                                str8 = null;
                            } else {
                                str8 = str7;
                            }
                        } else {
                            str8 = str7;
                        }
                        return new Triple(workerObservation4, str8, str4);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str = "";
                    objCreateFailure2 = ResultKt.createFailure(th);
                    thM691exceptionOrNullimpl = Result.m691exceptionOrNullimpl(objCreateFailure2);
                    if (thM691exceptionOrNullimpl != null) {
                        JSONObject jSONObjectPut3 = ErrorCode$EnumUnboxingLocalUtility.m724m("state", "UNKNOWN").put("cause", thM691exceptionOrNullimpl.getClass().getSimpleName());
                        List list2 = ErrorReport.files;
                        message = thM691exceptionOrNullimpl.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        objCreateFailure2 = jSONObjectPut3.put("detail", StringsKt.take(2048, ErrorReport.redact$app(message))).toString();
                        objCreateFailure2.getClass();
                    }
                    str2 = (String) objCreateFailure2;
                    file = new File(file3, "worker-observation.json");
                    objCreateFailure3 = new JSONObject(str2);
                    if (objCreateFailure3 instanceof Result.Failure) {
                        objCreateFailure3 = null;
                    }
                    jSONObject = (JSONObject) objCreateFailure3;
                    str3 = str;
                    file2 = new File(file3, "interrupted-write-check.json");
                    if (jSONObject != null) {
                        strOptString = jSONObject.optString("observation");
                    } else {
                        strOptString = null;
                    }
                    zAreEqual = Intrinsics.areEqual(strOptString, "interrupted_write_v1");
                    i = this.$bootCount;
                    if (zAreEqual) {
                        string2 = jSONObject.put("boot", i).toString();
                        string2.getClass();
                        if (!Intrinsics.areEqual(TuplesKt.readBoundedText(file3, "interrupted-write-check.json", 16384), string2)) {
                            SimUpgrade simUpgrade4 = JobStore.Companion;
                            SimUpgrade.atomic(file2, string2);
                        }
                        String strOptString6 = jSONObject.optString("cause");
                        strOptString6.getClass();
                        str4 = strOptString6;
                    } else {
                        str4 = str3;
                    }
                    boundedText = TuplesKt.readBoundedText(file3, "interrupted-write-check.json", 16384);
                    if (boundedText != null) {
                        objCreateFailure4 = new JSONObject(boundedText);
                        if (objCreateFailure4 instanceof Result.Failure) {
                            objCreateFailure4 = null;
                        }
                        JSONObject jSONObject5 = (JSONObject) objCreateFailure4;
                        if (jSONObject == null) {
                            JSONObject jSONObject6 = new JSONObject();
                            WorkerObservation.Companion.getClass();
                            jSONObjectPut = jSONObject6.put("state", SimUpgrade.parse(str2).name());
                        } else {
                            jSONObjectPut = jSONObject;
                        }
                        string = jSONObjectPut.put("lastInterruptedWriteCheck", jSONObject5).toString();
                    } else {
                        string = str2;
                    }
                    string.getClass();
                    if (jSONObject != null) {
                        strOptString2 = jSONObject.optString("observation");
                    } else {
                        strOptString2 = null;
                    }
                    boolean zAreEqual4 = Intrinsics.areEqual(strOptString2, "retained_worker_v1");
                    if (jSONObject != null) {
                        strOptString3 = jSONObject.optString("observedPhase");
                    } else {
                        strOptString3 = null;
                    }
                    zAreEqual2 = Intrinsics.areEqual(strOptString3, "root");
                    if (jSONObject != null) {
                        strOptString4 = jSONObject.optString("cause");
                    } else {
                        strOptString4 = null;
                    }
                    if (strOptString4 == null) {
                        strOptString4 = "";
                    }
                    if (TuplesKt.exists(file3, "worker.requested")) {
                        z = false;
                    } else {
                        z = false;
                    }
                    WorkerObservation.Companion.getClass();
                    workerObservation = SimUpgrade.parse(str2);
                    if (zAreEqual2) {
                        workerObservation = WorkerObservation.UNKNOWN;
                    }
                    WorkerObservation workerObservation7 = workerObservation;
                    Regex regex2 = SessionLedger.HEX64;
                    String strCurrentBootStamp2 = SessionLedger.currentBootStamp();
                    String str13 = deviceInfo.slot;
                    engineBootStamp = (String) ref$ObjectRef.element;
                    if (engineBootStamp == null) {
                        engineBootStamp = jobReconciler.getEngineBootStamp();
                    }
                    workerObservation2 = workerObservation7;
                    ledgerVerdictProject = SessionLedger.project(SessionLedger.scanDiskFacts(file3), new LedgerQuery(this.$profile, str13, this.$bootCount, engineBootStamp, strCurrentBootStamp2, workerObservation7, zAreEqual4, null, romProfile.dormantSecondaryTrial, 3456));
                    if (zAreEqual2) {
                        boolean z8 = UnsignedKt.getLastQuery(ledgerVerdictProject).bridgeRetained;
                        String str14 = ledgerVerdictProject.effectiveBootStamp;
                        String str15 = UnsignedKt.getLastQuery(ledgerVerdictProject).currentSlot;
                        int i4 = UnsignedKt.getLastQuery(ledgerVerdictProject).bootCount;
                        str14.getClass();
                        str15.getClass();
                        RawJobDiskFacts facts2 = UnsignedKt.getFacts(ledgerVerdictProject);
                        LedgerQuery lastQuery2 = UnsignedKt.getLastQuery(ledgerVerdictProject);
                        ledgerVerdictProject = SessionLedger.project(facts2, new LedgerQuery(lastQuery2.profile, str15, i4, str14, lastQuery2.localProcBootStamp, workerObservation5, z8, lastQuery2.completedOverride, lastQuery2.explicitRebooted, lastQuery2.dormantSecondaryTrial, lastQuery2.gloArchive, lastQuery2.allowLauncherRecovery));
                        workerObservation2 = workerObservation5;
                    }
                    if (SimUpgrade.parse(string) == WorkerObservation.UNKNOWN) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        objCreateFailure5 = new JSONObject(ledgerVerdictProject.diagnosticMarkersJson);
                        thM691exceptionOrNullimpl2 = Result.m691exceptionOrNullimpl(objCreateFailure5);
                        if (thM691exceptionOrNullimpl2 != null) {
                            objCreateFailure5 = ErrorCode$EnumUnboxingLocalUtility.m724m("state", "UNOBSERVED").put("errorClass", thM691exceptionOrNullimpl2.getClass().getSimpleName());
                        }
                        JSONObject jSONObject7 = (JSONObject) objCreateFailure5;
                        objCreateFailure6 = new JSONObject(string);
                        if (objCreateFailure6 instanceof Result.Failure) {
                            objCreateFailure6 = null;
                        }
                        jSONObjectM724m = (JSONObject) objCreateFailure6;
                        if (jSONObjectM724m == null) {
                            jSONObjectM724m = ErrorCode$EnumUnboxingLocalUtility.m724m("state", "UNKNOWN");
                        }
                        jSONObjectM724m.remove("observedAt");
                        String string5 = jSONObjectM724m.put("localSession", jSONObject7).put("bootCount", i).toString();
                        String string6 = new JSONObject(string5).put("observedAt", System.currentTimeMillis()).toString();
                        string6.getClass();
                        str5 = string6;
                        str6 = string5;
                    } else {
                        str5 = string;
                        str6 = null;
                    }
                    boundedText2 = TuplesKt.readBoundedText(file3, "worker-observation.json", 32768);
                    if (!z2) {
                        if (!Intrinsics.areEqual(boundedText2, str5)) {
                            SimUpgrade simUpgrade5 = JobStore.Companion;
                            SimUpgrade.atomic(file, str5);
                        }
                    } else if (!Intrinsics.areEqual(boundedText2, str5)) {
                        SimUpgrade simUpgrade6 = JobStore.Companion;
                        SimUpgrade.atomic(file, str5);
                    }
                    workerObservation3 = WorkerObservation.UNKNOWN;
                    if (workerObservation2 == workerObservation3) {
                        workerObservation4 = ledgerVerdictProject.worker;
                    } else {
                        workerObservation4 = ledgerVerdictProject.worker;
                    }
                    if (workerObservation4 != workerObservation3) {
                        if (workerObservation4 == workerObservation3) {
                            jobReconciler.lastTerminalProbeKey = "";
                            jobReconciler.lastTerminalProbeAtMs = 0L;
                            jobReconciler.lastTerminalProbeCause = "";
                        } else {
                            jobReconciler.lastTerminalProbeKey = "";
                            jobReconciler.lastTerminalProbeAtMs = 0L;
                            jobReconciler.lastTerminalProbeCause = "";
                        }
                    } else if (workerObservation4 == workerObservation3) {
                        jobReconciler.lastTerminalProbeKey = "";
                        jobReconciler.lastTerminalProbeAtMs = 0L;
                        jobReconciler.lastTerminalProbeCause = "";
                    } else {
                        jobReconciler.lastTerminalProbeKey = "";
                        jobReconciler.lastTerminalProbeAtMs = 0L;
                        jobReconciler.lastTerminalProbeCause = "";
                    }
                    str7 = (String) ref$ObjectRef.element;
                    if (str7 == null) {
                        str7 = ledgerVerdictProject.effectiveBootStamp;
                        if (StringsKt.isBlank(str7)) {
                            str8 = str7;
                        } else {
                            str8 = null;
                        }
                    } else {
                        str8 = str7;
                    }
                    return new Triple(workerObservation4, str8, str4);
                }
            } catch (Throwable th4) {
                th = th4;
                ref$ObjectRef = ref$ObjectRef2;
                str = "";
                objCreateFailure2 = ResultKt.createFailure(th);
                thM691exceptionOrNullimpl = Result.m691exceptionOrNullimpl(objCreateFailure2);
                if (thM691exceptionOrNullimpl != null) {
                    JSONObject jSONObjectPut4 = ErrorCode$EnumUnboxingLocalUtility.m724m("state", "UNKNOWN").put("cause", thM691exceptionOrNullimpl.getClass().getSimpleName());
                    List list3 = ErrorReport.files;
                    message = thM691exceptionOrNullimpl.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    objCreateFailure2 = jSONObjectPut4.put("detail", StringsKt.take(2048, ErrorReport.redact$app(message))).toString();
                    objCreateFailure2.getClass();
                }
                str2 = (String) objCreateFailure2;
                file = new File(file3, "worker-observation.json");
                objCreateFailure3 = new JSONObject(str2);
                if (objCreateFailure3 instanceof Result.Failure) {
                    objCreateFailure3 = null;
                }
                jSONObject = (JSONObject) objCreateFailure3;
                str3 = str;
                file2 = new File(file3, "interrupted-write-check.json");
                if (jSONObject != null) {
                    strOptString = jSONObject.optString("observation");
                } else {
                    strOptString = null;
                }
                zAreEqual = Intrinsics.areEqual(strOptString, "interrupted_write_v1");
                i = this.$bootCount;
                if (zAreEqual) {
                    string2 = jSONObject.put("boot", i).toString();
                    string2.getClass();
                    if (!Intrinsics.areEqual(TuplesKt.readBoundedText(file3, "interrupted-write-check.json", 16384), string2)) {
                        SimUpgrade simUpgrade7 = JobStore.Companion;
                        SimUpgrade.atomic(file2, string2);
                    }
                    String strOptString7 = jSONObject.optString("cause");
                    strOptString7.getClass();
                    str4 = strOptString7;
                } else {
                    str4 = str3;
                }
                boundedText = TuplesKt.readBoundedText(file3, "interrupted-write-check.json", 16384);
                if (boundedText != null) {
                    objCreateFailure4 = new JSONObject(boundedText);
                    if (objCreateFailure4 instanceof Result.Failure) {
                        objCreateFailure4 = null;
                    }
                    JSONObject jSONObject8 = (JSONObject) objCreateFailure4;
                    if (jSONObject == null) {
                        JSONObject jSONObject9 = new JSONObject();
                        WorkerObservation.Companion.getClass();
                        jSONObjectPut = jSONObject9.put("state", SimUpgrade.parse(str2).name());
                    } else {
                        jSONObjectPut = jSONObject;
                    }
                    string = jSONObjectPut.put("lastInterruptedWriteCheck", jSONObject8).toString();
                } else {
                    string = str2;
                }
                string.getClass();
                if (jSONObject != null) {
                    strOptString2 = jSONObject.optString("observation");
                } else {
                    strOptString2 = null;
                }
                boolean zAreEqual5 = Intrinsics.areEqual(strOptString2, "retained_worker_v1");
                if (jSONObject != null) {
                    strOptString3 = jSONObject.optString("observedPhase");
                } else {
                    strOptString3 = null;
                }
                zAreEqual2 = Intrinsics.areEqual(strOptString3, "root");
                if (jSONObject != null) {
                    strOptString4 = jSONObject.optString("cause");
                } else {
                    strOptString4 = null;
                }
                if (strOptString4 == null) {
                    strOptString4 = "";
                }
                if (TuplesKt.exists(file3, "worker.requested")) {
                    z = false;
                } else {
                    z = false;
                }
                WorkerObservation.Companion.getClass();
                workerObservation = SimUpgrade.parse(str2);
                if (zAreEqual2) {
                    workerObservation = WorkerObservation.UNKNOWN;
                }
                WorkerObservation workerObservation8 = workerObservation;
                Regex regex3 = SessionLedger.HEX64;
                String strCurrentBootStamp3 = SessionLedger.currentBootStamp();
                String str16 = deviceInfo.slot;
                engineBootStamp = (String) ref$ObjectRef.element;
                if (engineBootStamp == null) {
                    engineBootStamp = jobReconciler.getEngineBootStamp();
                }
                workerObservation2 = workerObservation8;
                ledgerVerdictProject = SessionLedger.project(SessionLedger.scanDiskFacts(file3), new LedgerQuery(this.$profile, str16, this.$bootCount, engineBootStamp, strCurrentBootStamp3, workerObservation8, zAreEqual5, null, romProfile.dormantSecondaryTrial, 3456));
                if (zAreEqual2) {
                    boolean z9 = UnsignedKt.getLastQuery(ledgerVerdictProject).bridgeRetained;
                    String str17 = ledgerVerdictProject.effectiveBootStamp;
                    String str18 = UnsignedKt.getLastQuery(ledgerVerdictProject).currentSlot;
                    int i5 = UnsignedKt.getLastQuery(ledgerVerdictProject).bootCount;
                    str17.getClass();
                    str18.getClass();
                    RawJobDiskFacts facts3 = UnsignedKt.getFacts(ledgerVerdictProject);
                    LedgerQuery lastQuery3 = UnsignedKt.getLastQuery(ledgerVerdictProject);
                    ledgerVerdictProject = SessionLedger.project(facts3, new LedgerQuery(lastQuery3.profile, str18, i5, str17, lastQuery3.localProcBootStamp, workerObservation5, z9, lastQuery3.completedOverride, lastQuery3.explicitRebooted, lastQuery3.dormantSecondaryTrial, lastQuery3.gloArchive, lastQuery3.allowLauncherRecovery));
                    workerObservation2 = workerObservation5;
                }
                if (SimUpgrade.parse(string) == WorkerObservation.UNKNOWN) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    objCreateFailure5 = new JSONObject(ledgerVerdictProject.diagnosticMarkersJson);
                    thM691exceptionOrNullimpl2 = Result.m691exceptionOrNullimpl(objCreateFailure5);
                    if (thM691exceptionOrNullimpl2 != null) {
                        objCreateFailure5 = ErrorCode$EnumUnboxingLocalUtility.m724m("state", "UNOBSERVED").put("errorClass", thM691exceptionOrNullimpl2.getClass().getSimpleName());
                    }
                    JSONObject jSONObject10 = (JSONObject) objCreateFailure5;
                    objCreateFailure6 = new JSONObject(string);
                    if (objCreateFailure6 instanceof Result.Failure) {
                        objCreateFailure6 = null;
                    }
                    jSONObjectM724m = (JSONObject) objCreateFailure6;
                    if (jSONObjectM724m == null) {
                        jSONObjectM724m = ErrorCode$EnumUnboxingLocalUtility.m724m("state", "UNKNOWN");
                    }
                    jSONObjectM724m.remove("observedAt");
                    String string7 = jSONObjectM724m.put("localSession", jSONObject10).put("bootCount", i).toString();
                    String string8 = new JSONObject(string7).put("observedAt", System.currentTimeMillis()).toString();
                    string8.getClass();
                    str5 = string8;
                    str6 = string7;
                } else {
                    str5 = string;
                    str6 = null;
                }
                boundedText2 = TuplesKt.readBoundedText(file3, "worker-observation.json", 32768);
                if (!z2) {
                    if (!Intrinsics.areEqual(boundedText2, str5)) {
                        SimUpgrade simUpgrade8 = JobStore.Companion;
                        SimUpgrade.atomic(file, str5);
                    }
                } else if (!Intrinsics.areEqual(boundedText2, str5)) {
                    SimUpgrade simUpgrade9 = JobStore.Companion;
                    SimUpgrade.atomic(file, str5);
                }
                workerObservation3 = WorkerObservation.UNKNOWN;
                if (workerObservation2 == workerObservation3) {
                    workerObservation4 = ledgerVerdictProject.worker;
                } else {
                    workerObservation4 = ledgerVerdictProject.worker;
                }
                if (workerObservation4 != workerObservation3) {
                    if (workerObservation4 == workerObservation3) {
                        jobReconciler.lastTerminalProbeKey = "";
                        jobReconciler.lastTerminalProbeAtMs = 0L;
                        jobReconciler.lastTerminalProbeCause = "";
                    } else {
                        jobReconciler.lastTerminalProbeKey = "";
                        jobReconciler.lastTerminalProbeAtMs = 0L;
                        jobReconciler.lastTerminalProbeCause = "";
                    }
                } else if (workerObservation4 == workerObservation3) {
                    jobReconciler.lastTerminalProbeKey = "";
                    jobReconciler.lastTerminalProbeAtMs = 0L;
                    jobReconciler.lastTerminalProbeCause = "";
                } else {
                    jobReconciler.lastTerminalProbeKey = "";
                    jobReconciler.lastTerminalProbeAtMs = 0L;
                    jobReconciler.lastTerminalProbeCause = "";
                }
                str7 = (String) ref$ObjectRef.element;
                if (str7 == null) {
                    str7 = ledgerVerdictProject.effectiveBootStamp;
                    if (StringsKt.isBlank(str7)) {
                        str8 = str7;
                    } else {
                        str8 = null;
                    }
                } else {
                    str8 = str7;
                }
                return new Triple(workerObservation4, str8, str4);
            }
        } else {
            if (!z3) {
                Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Ref$ObjectRef ref$ObjectRef3 = this.L$2;
            str = this.L$1;
            try {
                ResultKt.throwOnFailure(obj);
                objObserveWorker = obj;
                ref$ObjectRef = ref$ObjectRef3;
                try {
                    WorkerProbeReading workerProbeReading2 = (WorkerProbeReading) objObserveWorker;
                    str9 = workerProbeReading2.bootStamp;
                    if (str9 != null) {
                        ref$ObjectRef.element = str9;
                    }
                    objCreateFailure2 = workerProbeReading2.rawStatusJson;
                } catch (Throwable th5) {
                    th = th5;
                    objCreateFailure2 = ResultKt.createFailure(th);
                }
            } catch (Throwable th6) {
                th = th6;
                ref$ObjectRef = ref$ObjectRef3;
                objCreateFailure2 = ResultKt.createFailure(th);
                thM691exceptionOrNullimpl = Result.m691exceptionOrNullimpl(objCreateFailure2);
                if (thM691exceptionOrNullimpl != null) {
                    JSONObject jSONObjectPut5 = ErrorCode$EnumUnboxingLocalUtility.m724m("state", "UNKNOWN").put("cause", thM691exceptionOrNullimpl.getClass().getSimpleName());
                    List list4 = ErrorReport.files;
                    message = thM691exceptionOrNullimpl.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    objCreateFailure2 = jSONObjectPut5.put("detail", StringsKt.take(2048, ErrorReport.redact$app(message))).toString();
                    objCreateFailure2.getClass();
                }
                str2 = (String) objCreateFailure2;
                file = new File(file3, "worker-observation.json");
                objCreateFailure3 = new JSONObject(str2);
                if (objCreateFailure3 instanceof Result.Failure) {
                    objCreateFailure3 = null;
                }
                jSONObject = (JSONObject) objCreateFailure3;
                str3 = str;
                file2 = new File(file3, "interrupted-write-check.json");
                if (jSONObject != null) {
                    strOptString = jSONObject.optString("observation");
                } else {
                    strOptString = null;
                }
                zAreEqual = Intrinsics.areEqual(strOptString, "interrupted_write_v1");
                i = this.$bootCount;
                if (zAreEqual) {
                    string2 = jSONObject.put("boot", i).toString();
                    string2.getClass();
                    try {
                        if (!Intrinsics.areEqual(TuplesKt.readBoundedText(file3, "interrupted-write-check.json", 16384), string2)) {
                            SimUpgrade simUpgrade10 = JobStore.Companion;
                            SimUpgrade.atomic(file2, string2);
                        }
                    } catch (Throwable th7) {
                        ResultKt.createFailure(th7);
                    }
                    String strOptString8 = jSONObject.optString("cause");
                    strOptString8.getClass();
                    str4 = strOptString8;
                } else {
                    str4 = str3;
                }
                boundedText = TuplesKt.readBoundedText(file3, "interrupted-write-check.json", 16384);
                if (boundedText != null) {
                    try {
                        objCreateFailure4 = new JSONObject(boundedText);
                    } catch (Throwable th8) {
                        objCreateFailure4 = ResultKt.createFailure(th8);
                    }
                    if (objCreateFailure4 instanceof Result.Failure) {
                        objCreateFailure4 = null;
                    }
                    JSONObject jSONObject11 = (JSONObject) objCreateFailure4;
                    if (jSONObject == null) {
                        JSONObject jSONObject12 = new JSONObject();
                        WorkerObservation.Companion.getClass();
                        jSONObjectPut = jSONObject12.put("state", SimUpgrade.parse(str2).name());
                    } else {
                        jSONObjectPut = jSONObject;
                    }
                    string = jSONObjectPut.put("lastInterruptedWriteCheck", jSONObject11).toString();
                } else {
                    string = str2;
                }
                string.getClass();
                if (jSONObject != null) {
                    strOptString2 = jSONObject.optString("observation");
                } else {
                    strOptString2 = null;
                }
                boolean zAreEqual6 = Intrinsics.areEqual(strOptString2, "retained_worker_v1");
                if (jSONObject != null) {
                    strOptString3 = jSONObject.optString("observedPhase");
                } else {
                    strOptString3 = null;
                }
                zAreEqual2 = Intrinsics.areEqual(strOptString3, "root");
                if (jSONObject != null) {
                    strOptString4 = jSONObject.optString("cause");
                } else {
                    strOptString4 = null;
                }
                if (strOptString4 == null) {
                    strOptString4 = "";
                }
                if (TuplesKt.exists(file3, "worker.requested")) {
                    z = false;
                } else {
                    z = false;
                }
                WorkerObservation.Companion.getClass();
                workerObservation = SimUpgrade.parse(str2);
                if (zAreEqual2) {
                    workerObservation = WorkerObservation.UNKNOWN;
                }
                WorkerObservation workerObservation9 = workerObservation;
                Regex regex4 = SessionLedger.HEX64;
                String strCurrentBootStamp4 = SessionLedger.currentBootStamp();
                String str19 = deviceInfo.slot;
                engineBootStamp = (String) ref$ObjectRef.element;
                if (engineBootStamp == null) {
                    engineBootStamp = jobReconciler.getEngineBootStamp();
                }
                workerObservation2 = workerObservation9;
                ledgerVerdictProject = SessionLedger.project(SessionLedger.scanDiskFacts(file3), new LedgerQuery(this.$profile, str19, this.$bootCount, engineBootStamp, strCurrentBootStamp4, workerObservation9, zAreEqual6, null, romProfile.dormantSecondaryTrial, 3456));
                if (zAreEqual2) {
                    boolean z10 = UnsignedKt.getLastQuery(ledgerVerdictProject).bridgeRetained;
                    String str110 = ledgerVerdictProject.effectiveBootStamp;
                    String str111 = UnsignedKt.getLastQuery(ledgerVerdictProject).currentSlot;
                    int i6 = UnsignedKt.getLastQuery(ledgerVerdictProject).bootCount;
                    str110.getClass();
                    str111.getClass();
                    RawJobDiskFacts facts4 = UnsignedKt.getFacts(ledgerVerdictProject);
                    LedgerQuery lastQuery4 = UnsignedKt.getLastQuery(ledgerVerdictProject);
                    ledgerVerdictProject = SessionLedger.project(facts4, new LedgerQuery(lastQuery4.profile, str111, i6, str110, lastQuery4.localProcBootStamp, workerObservation5, z10, lastQuery4.completedOverride, lastQuery4.explicitRebooted, lastQuery4.dormantSecondaryTrial, lastQuery4.gloArchive, lastQuery4.allowLauncherRecovery));
                    workerObservation2 = workerObservation5;
                }
                if (SimUpgrade.parse(string) == WorkerObservation.UNKNOWN) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    try {
                        objCreateFailure5 = new JSONObject(ledgerVerdictProject.diagnosticMarkersJson);
                    } catch (Throwable th9) {
                        objCreateFailure5 = ResultKt.createFailure(th9);
                    }
                    thM691exceptionOrNullimpl2 = Result.m691exceptionOrNullimpl(objCreateFailure5);
                    if (thM691exceptionOrNullimpl2 != null) {
                        objCreateFailure5 = ErrorCode$EnumUnboxingLocalUtility.m724m("state", "UNOBSERVED").put("errorClass", thM691exceptionOrNullimpl2.getClass().getSimpleName());
                    }
                    JSONObject jSONObject13 = (JSONObject) objCreateFailure5;
                    try {
                        objCreateFailure6 = new JSONObject(string);
                    } catch (Throwable th10) {
                        objCreateFailure6 = ResultKt.createFailure(th10);
                    }
                    if (objCreateFailure6 instanceof Result.Failure) {
                        objCreateFailure6 = null;
                    }
                    jSONObjectM724m = (JSONObject) objCreateFailure6;
                    if (jSONObjectM724m == null) {
                        jSONObjectM724m = ErrorCode$EnumUnboxingLocalUtility.m724m("state", "UNKNOWN");
                    }
                    jSONObjectM724m.remove("observedAt");
                    String string9 = jSONObjectM724m.put("localSession", jSONObject13).put("bootCount", i).toString();
                    String string10 = new JSONObject(string9).put("observedAt", System.currentTimeMillis()).toString();
                    string10.getClass();
                    str5 = string10;
                    str6 = string9;
                } else {
                    str5 = string;
                    str6 = null;
                }
                boundedText2 = TuplesKt.readBoundedText(file3, "worker-observation.json", 32768);
                if (!z2) {
                    if (!Intrinsics.areEqual(boundedText2, str5)) {
                        SimUpgrade simUpgrade11 = JobStore.Companion;
                        SimUpgrade.atomic(file, str5);
                    }
                } else if (!Intrinsics.areEqual(boundedText2, str5)) {
                    SimUpgrade simUpgrade12 = JobStore.Companion;
                    SimUpgrade.atomic(file, str5);
                }
                workerObservation3 = WorkerObservation.UNKNOWN;
                if (workerObservation2 == workerObservation3) {
                    workerObservation4 = ledgerVerdictProject.worker;
                } else {
                    workerObservation4 = ledgerVerdictProject.worker;
                }
                if (workerObservation4 != workerObservation3) {
                    if (workerObservation4 == workerObservation3) {
                        jobReconciler.lastTerminalProbeKey = "";
                        jobReconciler.lastTerminalProbeAtMs = 0L;
                        jobReconciler.lastTerminalProbeCause = "";
                    } else {
                        jobReconciler.lastTerminalProbeKey = "";
                        jobReconciler.lastTerminalProbeAtMs = 0L;
                        jobReconciler.lastTerminalProbeCause = "";
                    }
                } else if (workerObservation4 == workerObservation3) {
                    jobReconciler.lastTerminalProbeKey = "";
                    jobReconciler.lastTerminalProbeAtMs = 0L;
                    jobReconciler.lastTerminalProbeCause = "";
                } else {
                    jobReconciler.lastTerminalProbeKey = "";
                    jobReconciler.lastTerminalProbeAtMs = 0L;
                    jobReconciler.lastTerminalProbeCause = "";
                }
                str7 = (String) ref$ObjectRef.element;
                if (str7 == null) {
                    str7 = ledgerVerdictProject.effectiveBootStamp;
                    if (StringsKt.isBlank(str7)) {
                        str8 = str7;
                    } else {
                        str8 = null;
                    }
                } else {
                    str8 = str7;
                }
                return new Triple(workerObservation4, str8, str4);
            }
        }
        thM691exceptionOrNullimpl = Result.m691exceptionOrNullimpl(objCreateFailure2);
        if (thM691exceptionOrNullimpl != null) {
            JSONObject jSONObjectPut6 = ErrorCode$EnumUnboxingLocalUtility.m724m("state", "UNKNOWN").put("cause", thM691exceptionOrNullimpl.getClass().getSimpleName());
            List list5 = ErrorReport.files;
            message = thM691exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "";
            }
            objCreateFailure2 = jSONObjectPut6.put("detail", StringsKt.take(2048, ErrorReport.redact$app(message))).toString();
            objCreateFailure2.getClass();
        }
        str2 = (String) objCreateFailure2;
        file = new File(file3, "worker-observation.json");
        try {
            objCreateFailure3 = new JSONObject(str2);
        } catch (Throwable th11) {
            objCreateFailure3 = ResultKt.createFailure(th11);
        }
        if (objCreateFailure3 instanceof Result.Failure) {
            objCreateFailure3 = null;
        }
        jSONObject = (JSONObject) objCreateFailure3;
        str3 = str;
        file2 = new File(file3, "interrupted-write-check.json");
        if (jSONObject != null) {
            strOptString = jSONObject.optString("observation");
        } else {
            strOptString = null;
        }
        zAreEqual = Intrinsics.areEqual(strOptString, "interrupted_write_v1");
        i = this.$bootCount;
        if (zAreEqual) {
            string2 = jSONObject.put("boot", i).toString();
            string2.getClass();
            if (!Intrinsics.areEqual(TuplesKt.readBoundedText(file3, "interrupted-write-check.json", 16384), string2)) {
                SimUpgrade simUpgrade13 = JobStore.Companion;
                SimUpgrade.atomic(file2, string2);
            }
            String strOptString9 = jSONObject.optString("cause");
            strOptString9.getClass();
            str4 = strOptString9;
        } else {
            str4 = str3;
        }
        boundedText = TuplesKt.readBoundedText(file3, "interrupted-write-check.json", 16384);
        if (boundedText != null) {
            objCreateFailure4 = new JSONObject(boundedText);
            if (objCreateFailure4 instanceof Result.Failure) {
                objCreateFailure4 = null;
            }
            JSONObject jSONObject14 = (JSONObject) objCreateFailure4;
            if (jSONObject == null) {
                JSONObject jSONObject15 = new JSONObject();
                WorkerObservation.Companion.getClass();
                jSONObjectPut = jSONObject15.put("state", SimUpgrade.parse(str2).name());
            } else {
                jSONObjectPut = jSONObject;
            }
            string = jSONObjectPut.put("lastInterruptedWriteCheck", jSONObject14).toString();
        } else {
            string = str2;
        }
        string.getClass();
        if (jSONObject != null) {
            strOptString2 = jSONObject.optString("observation");
        } else {
            strOptString2 = null;
        }
        boolean zAreEqual7 = Intrinsics.areEqual(strOptString2, "retained_worker_v1");
        if (jSONObject != null) {
            strOptString3 = jSONObject.optString("observedPhase");
        } else {
            strOptString3 = null;
        }
        zAreEqual2 = Intrinsics.areEqual(strOptString3, "root");
        if (jSONObject != null) {
            strOptString4 = jSONObject.optString("cause");
        } else {
            strOptString4 = null;
        }
        if (strOptString4 == null) {
            strOptString4 = "";
        }
        if (TuplesKt.exists(file3, "worker.requested") || TuplesKt.exists(file3, "run.admission.requested") || TuplesKt.exists(file3, "executor.request") || TuplesKt.exists(file3, "quarantine.requested") || TuplesKt.exists(file3, "write.started") || TuplesKt.exists(file3, "engine.session") || TuplesKt.exists(file3, "engine.step")) {
            z = false;
        } else {
            z = true;
        }
        WorkerObservation.Companion.getClass();
        workerObservation = SimUpgrade.parse(str2);
        if (zAreEqual2 && !z) {
            workerObservation = WorkerObservation.UNKNOWN;
        }
        WorkerObservation workerObservation10 = workerObservation;
        Regex regex5 = SessionLedger.HEX64;
        String strCurrentBootStamp5 = SessionLedger.currentBootStamp();
        String str112 = deviceInfo.slot;
        engineBootStamp = (String) ref$ObjectRef.element;
        if (engineBootStamp == null) {
            engineBootStamp = jobReconciler.getEngineBootStamp();
        }
        workerObservation2 = workerObservation10;
        ledgerVerdictProject = SessionLedger.project(SessionLedger.scanDiskFacts(file3), new LedgerQuery(this.$profile, str112, this.$bootCount, engineBootStamp, strCurrentBootStamp5, workerObservation10, zAreEqual7, null, romProfile.dormantSecondaryTrial, 3456));
        if (zAreEqual2 && ledgerVerdictProject.crossedWriteBoundary && workerObservation2 != (workerObservation5 = WorkerObservation.UNKNOWN)) {
            boolean z11 = UnsignedKt.getLastQuery(ledgerVerdictProject).bridgeRetained;
            String str113 = ledgerVerdictProject.effectiveBootStamp;
            String str114 = UnsignedKt.getLastQuery(ledgerVerdictProject).currentSlot;
            int i7 = UnsignedKt.getLastQuery(ledgerVerdictProject).bootCount;
            str113.getClass();
            str114.getClass();
            RawJobDiskFacts facts5 = UnsignedKt.getFacts(ledgerVerdictProject);
            LedgerQuery lastQuery5 = UnsignedKt.getLastQuery(ledgerVerdictProject);
            ledgerVerdictProject = SessionLedger.project(facts5, new LedgerQuery(lastQuery5.profile, str114, i7, str113, lastQuery5.localProcBootStamp, workerObservation5, z11, lastQuery5.completedOverride, lastQuery5.explicitRebooted, lastQuery5.dormantSecondaryTrial, lastQuery5.gloArchive, lastQuery5.allowLauncherRecovery));
            workerObservation2 = workerObservation5;
        }
        if (SimUpgrade.parse(string) == WorkerObservation.UNKNOWN) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            objCreateFailure5 = new JSONObject(ledgerVerdictProject.diagnosticMarkersJson);
            thM691exceptionOrNullimpl2 = Result.m691exceptionOrNullimpl(objCreateFailure5);
            if (thM691exceptionOrNullimpl2 != null) {
                objCreateFailure5 = ErrorCode$EnumUnboxingLocalUtility.m724m("state", "UNOBSERVED").put("errorClass", thM691exceptionOrNullimpl2.getClass().getSimpleName());
            }
            JSONObject jSONObject16 = (JSONObject) objCreateFailure5;
            objCreateFailure6 = new JSONObject(string);
            if (objCreateFailure6 instanceof Result.Failure) {
                objCreateFailure6 = null;
            }
            jSONObjectM724m = (JSONObject) objCreateFailure6;
            if (jSONObjectM724m == null) {
                jSONObjectM724m = ErrorCode$EnumUnboxingLocalUtility.m724m("state", "UNKNOWN");
            }
            jSONObjectM724m.remove("observedAt");
            String string11 = jSONObjectM724m.put("localSession", jSONObject16).put("bootCount", i).toString();
            String string12 = new JSONObject(string11).put("observedAt", System.currentTimeMillis()).toString();
            string12.getClass();
            str5 = string12;
            str6 = string11;
        } else {
            str5 = string;
            str6 = null;
        }
        try {
            boundedText2 = TuplesKt.readBoundedText(file3, "worker-observation.json", 32768);
            if (!z2 && boundedText2 != null) {
                try {
                    JSONObject jSONObject17 = new JSONObject(boundedText2);
                    jSONObject17.remove("observedAt");
                    objCreateFailure7 = jSONObject17.toString();
                } catch (Throwable th12) {
                    objCreateFailure7 = ResultKt.createFailure(th12);
                }
                if (objCreateFailure7 instanceof Result.Failure) {
                    objCreateFailure7 = null;
                }
                if (!Intrinsics.areEqual((String) objCreateFailure7, str6)) {
                    SimUpgrade simUpgrade14 = JobStore.Companion;
                    SimUpgrade.atomic(file, str5);
                }
            } else if (!Intrinsics.areEqual(boundedText2, str5)) {
                SimUpgrade simUpgrade15 = JobStore.Companion;
                SimUpgrade.atomic(file, str5);
            }
        } catch (Throwable th13) {
            ResultKt.createFailure(th13);
        }
        workerObservation3 = WorkerObservation.UNKNOWN;
        if (workerObservation2 == workerObservation3 || !ledgerVerdictProject.cleanRecovery.isRetryableAbortOrReboot()) {
            workerObservation4 = ledgerVerdictProject.worker;
        } else {
            workerObservation4 = WorkerObservation.NOT_STARTED;
        }
        if (workerObservation4 != workerObservation3 && !ledgerVerdictProject.crossedWriteBoundary && !ledgerVerdictProject.engineOwned && !ledgerVerdictProject.hasWorkerRequested && JobReconciler.TERMINAL_PRE_ADMISSION_OBSERVER_CAUSES.contains(strOptString4)) {
            String name = file3.getName();
            name.getClass();
            jobReconciler.lastTerminalProbeKey = JobReconciler.preAdmissionProbeKey(name, i, ledgerVerdictProject.rawStatusJsonText);
            jobReconciler.lastTerminalProbeAtMs = ((Number) jobReconciler.nowMillis.invoke()).longValue();
            jobReconciler.lastTerminalProbeCause = strOptString4;
        } else if (workerObservation4 == workerObservation3 || !strOptString4.equals(jobReconciler.lastTerminalProbeCause)) {
            jobReconciler.lastTerminalProbeKey = "";
            jobReconciler.lastTerminalProbeAtMs = 0L;
            jobReconciler.lastTerminalProbeCause = "";
        }
        str7 = (String) ref$ObjectRef.element;
        if (str7 == null) {
            str7 = ledgerVerdictProject.effectiveBootStamp;
            if (StringsKt.isBlank(str7)) {
                str8 = str7;
            } else {
                str8 = null;
            }
        } else {
            str8 = str7;
        }
        return new Triple(workerObservation4, str8, str4);
    }
}
