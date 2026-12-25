package com.xuannguyen.cmtoppo.core;

import android.app.Application;
import android.os.SystemClock;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.snapshots.MutableSnapshot;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import androidx.compose.ui.unit.DpKt;
import androidx.core.os.BundleKt;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.viewmodel.internal.CloseableCoroutineScope;
import androidx.tracing.Trace;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.CompletionBoot;
import com.xuannguyen.cmtoppo.DeviceInfo;
import com.xuannguyen.cmtoppo.DeviceKt;
import com.xuannguyen.cmtoppo.MainActivityKt$App$2$1;
import com.xuannguyen.cmtoppo.MainViewModel;
import com.xuannguyen.cmtoppo.MainViewModel$jobReconciler$1;
import com.xuannguyen.cmtoppo.MainViewModel$jobReconciler$2$uploadTimeline$2;
import com.xuannguyen.cmtoppo.MainViewModel$updatePreloadSession$migrated$1;
import com.xuannguyen.cmtoppo.UiText;
import com.xuannguyen.cmtoppo.UiTextKt;
import com.xuannguyen.cmtoppo.lab.RemoteLabProtocol;
import com.xuannguyen.cmtoppo.lab.RemoteLabService;
import com.xuannguyen.cmtoppo.lab.RemoteLabState;
import com.xuannguyen.cmtoppo.lab.RemoteLabUiKt;
import com.xuannguyen.cmtoppo.service.Access;
import com.xuannguyen.cmtoppo.service.ServiceReceipt;
import java.io.File;
import java.io.Serializable;
import java.lang.invoke.VarHandle;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.MediaType;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import org.conscrypt.PSKKeyManager;
import org.conscrypt.ct.CTConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class JobReconciler {
    public static final Set TERMINAL_PRE_ADMISSION_OBSERVER_CAUSES = ArraysKt.toSet(new String[]{"RETAINED_OBSERVER_UNAVAILABLE", "CMT_ROOT_RESTART_REQUIRED", "CMT_WORKER_EXISTING_ACCESS_UNAVAILABLE"});
    public String armedPostbootWatchJobId;
    public ParcelableSnapshotMutableState diskSnapshot$delegate;
    public ParcelableSnapshotMutableState engineBootStamp$delegate;
    public FlashTiming flashTiming;
    public long lastTerminalProbeAtMs;
    public String lastTerminalProbeCause;
    public String lastTerminalProbeKey;
    public ParcelableSnapshotMutableState logs$delegate;
    public ParcelableSnapshotMutableState mappedImages$delegate;
    public ParcelableSnapshotMutableState mappedWorker$delegate;
    public Function0 nowMillis;
    public volatile String pinnedProfileHash;
    public AtomicLong profileEpoch;
    public SessionStateStore sessionStateStore;
    public MainViewModel$jobReconciler$1 timelineGateway;
    public String timingWorker;
    public ParcelableSnapshotMutableState workerObservation$delegate;
    public MainViewModel$jobReconciler$1 workerRuntime;

    /* JADX INFO: renamed from: com.xuannguyen.cmtoppo.core.JobReconciler$computeFlashTelemetry$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class AnonymousClass1 extends ContinuationImpl {
        public int I$1;
        public long J$1;
        public long J$2;
        public SessionDiskSnapshot L$1;
        public ReconcileInput L$2;
        public JSONObject L$4;
        public String L$6;
        public UiText L$8;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JobReconciler.this.computeFlashTelemetry(null, null, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.xuannguyen.cmtoppo.core.JobReconciler$probeWorkerNow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class C00911 extends ContinuationImpl {
        public int I$0;
        public long J$0;
        public RomProfile L$1;
        public DeviceInfo L$2;
        public List L$4;
        public String L$7;
        public boolean Z$0;
        public boolean Z$1;
        public boolean Z$2;
        public int label;
        public /* synthetic */ Object result;

        public C00911(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JobReconciler.this.probeWorkerNow(null, null, null, 0, null, false, 0L, false, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.xuannguyen.cmtoppo.core.JobReconciler$reconcile$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class C00921 extends ContinuationImpl {
        public int I$0;
        public int I$1;
        public int I$2;
        public int I$3;
        public int I$5;
        public int I$6;
        public long J$0;
        public long J$1;
        public ReconcileInput L$0;
        public RomProfile L$1;
        public Ref$ObjectRef L$10;
        public Ref$ObjectRef L$11;
        public Serializable L$12;
        public Object L$13;
        public CleanRecovery L$14;
        public UiText L$15;
        public UiText L$16;
        public Ref$ObjectRef L$2;
        public Ref$ObjectRef L$3;
        public Ref$ObjectRef L$4;
        public File L$5;
        public String L$6;
        public String L$8;
        public Object L$9;
        public boolean Z$0;
        public int label;
        public /* synthetic */ Object result;

        public C00921(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JobReconciler.this.reconcile(null, this);
        }
    }

    /* JADX INFO: renamed from: com.xuannguyen.cmtoppo.core.JobReconciler$reconcile$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class AnonymousClass4 extends SuspendLambda implements Function2 {
        public final /* synthetic */ ReconcileInput $input;
        public final /* synthetic */ Ref$ObjectRef $liveDevice;
        public final /* synthetic */ RomProfile $profile;
        public final /* synthetic */ byte $r8$classId;
        public boolean label;
        public final /* synthetic */ JobReconciler this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass4(JobReconciler jobReconciler, RomProfile romProfile, Ref$ObjectRef ref$ObjectRef, ReconcileInput reconcileInput, Continuation continuation, byte b) {
            super(2, continuation);
            this.$r8$classId = b;
            this.this$0 = jobReconciler;
            this.$profile = romProfile;
            this.$liveDevice = ref$ObjectRef;
            this.$input = reconcileInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            switch (this.$r8$classId) {
                case ShellDaemon.$stable /* 0 */:
                    return new AnonymousClass4(this.this$0, this.$profile, this.$liveDevice, this.$input, continuation, (byte) 0);
                case 1:
                    return new AnonymousClass4(this.this$0, this.$profile, this.$liveDevice, this.$input, continuation, (byte) 1);
                case 2:
                    return new AnonymousClass4(this.this$0, this.$profile, this.$liveDevice, this.$input, continuation, (byte) 2);
                case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                    return new AnonymousClass4(this.this$0, this.$profile, this.$liveDevice, this.$input, continuation, (byte) 3);
                default:
                    return new AnonymousClass4(this.this$0, this.$profile, this.$liveDevice, this.$input, continuation, (byte) 4);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            CoroutineScope coroutineScope = (CoroutineScope) obj;
            Continuation continuation = (Continuation) obj2;
            switch (b) {
                case ShellDaemon.$stable /* 0 */:
                    break;
                case 1:
                    break;
                case 2:
                    break;
                case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                    break;
            }
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(unit);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            byte b = this.$r8$classId;
            Ref$ObjectRef ref$ObjectRef = this.$liveDevice;
            JobReconciler jobReconciler = this.this$0;
            ReconcileInput reconcileInput = this.$input;
            switch (b) {
                case ShellDaemon.$stable /* 0 */:
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z = this.label;
                    if (z) {
                        if (z) {
                            ResultKt.throwOnFailure(obj);
                            return obj;
                        }
                        Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    SessionStateStore sessionStateStore = jobReconciler.sessionStateStore;
                    SessionDiskRequest sessionDiskRequest = new SessionDiskRequest(this.$profile, (DeviceInfo) ref$ObjectRef.element, reconcileInput.bootCount, jobReconciler.getWorkerObservation(), jobReconciler.getEngineBootStamp(), null, reconcileInput.ueChannel, reconcileInput.ueKernelRoots, true);
                    this.label = true;
                    Object diskSnapshot = sessionStateStore.readDiskSnapshot(sessionDiskRequest, this);
                    return diskSnapshot == coroutineSingletons ? coroutineSingletons : diskSnapshot;
                case 1:
                    CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z2 = this.label;
                    if (z2) {
                        if (z2) {
                            ResultKt.throwOnFailure(obj);
                            return obj;
                        }
                        Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    SessionStateStore sessionStateStore2 = jobReconciler.sessionStateStore;
                    SessionDiskRequest sessionDiskRequest2 = new SessionDiskRequest(this.$profile, (DeviceInfo) ref$ObjectRef.element, reconcileInput.bootCount, jobReconciler.getWorkerObservation(), jobReconciler.getEngineBootStamp(), null, reconcileInput.ueChannel, reconcileInput.ueKernelRoots, false);
                    this.label = true;
                    Object diskSnapshot2 = sessionStateStore2.readDiskSnapshot(sessionDiskRequest2, this);
                    return diskSnapshot2 == coroutineSingletons2 ? coroutineSingletons2 : diskSnapshot2;
                case 2:
                    CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z3 = this.label;
                    if (z3) {
                        if (z3) {
                            ResultKt.throwOnFailure(obj);
                            return obj;
                        }
                        Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    SessionStateStore sessionStateStore3 = jobReconciler.sessionStateStore;
                    DeviceInfo deviceInfo = (DeviceInfo) ref$ObjectRef.element;
                    int i = reconcileInput.bootCount;
                    WorkerObservation workerObservation = WorkerObservation.IDLE;
                    String engineBootStamp = jobReconciler.getEngineBootStamp();
                    Regex regex = SessionLedger.HEX64;
                    SessionDiskRequest sessionDiskRequest3 = new SessionDiskRequest(this.$profile, deviceInfo, i, workerObservation, engineBootStamp, SessionLedger.currentBootStamp(), reconcileInput.ueChannel, reconcileInput.ueKernelRoots, true);
                    this.label = true;
                    Object diskSnapshot3 = sessionStateStore3.readDiskSnapshot(sessionDiskRequest3, this);
                    return diskSnapshot3 == coroutineSingletons3 ? coroutineSingletons3 : diskSnapshot3;
                case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                    CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z4 = this.label;
                    if (z4) {
                        if (z4) {
                            ResultKt.throwOnFailure(obj);
                            return obj;
                        }
                        Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    SessionStateStore sessionStateStore4 = jobReconciler.sessionStateStore;
                    SessionDiskRequest sessionDiskRequest4 = new SessionDiskRequest(this.$profile, (DeviceInfo) ref$ObjectRef.element, reconcileInput.bootCount, jobReconciler.getWorkerObservation(), jobReconciler.getEngineBootStamp(), null, reconcileInput.ueChannel, reconcileInput.ueKernelRoots, true);
                    this.label = true;
                    Object diskSnapshot4 = sessionStateStore4.readDiskSnapshot(sessionDiskRequest4, this);
                    return diskSnapshot4 == coroutineSingletons4 ? coroutineSingletons4 : diskSnapshot4;
                default:
                    CoroutineSingletons coroutineSingletons5 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z5 = this.label;
                    if (z5) {
                        if (z5) {
                            ResultKt.throwOnFailure(obj);
                            return obj;
                        }
                        Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    SessionStateStore sessionStateStore5 = jobReconciler.sessionStateStore;
                    DeviceInfo deviceInfo2 = (DeviceInfo) ref$ObjectRef.element;
                    int i2 = reconcileInput.bootCount;
                    WorkerObservation workerObservation2 = jobReconciler.getWorkerObservation();
                    String engineBootStamp2 = jobReconciler.getEngineBootStamp();
                    Regex regex2 = SessionLedger.HEX64;
                    SessionDiskRequest sessionDiskRequest5 = new SessionDiskRequest(this.$profile, deviceInfo2, i2, workerObservation2, engineBootStamp2, SessionLedger.currentBootStamp(), reconcileInput.ueChannel, reconcileInput.ueKernelRoots, true);
                    this.label = true;
                    Object diskSnapshot5 = sessionStateStore5.readDiskSnapshot(sessionDiskRequest5, this);
                    return diskSnapshot5 == coroutineSingletons5 ? coroutineSingletons5 : diskSnapshot5;
            }
        }
    }

    /* JADX INFO: renamed from: com.xuannguyen.cmtoppo.core.JobReconciler$syncDiskSnapshot$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class C00931 extends ContinuationImpl {
        public long J$0;
        public RomProfile L$0;
        public int label;
        public /* synthetic */ Object result;

        public C00931(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JobReconciler.this.syncDiskSnapshot(null, null, 0, false, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.xuannguyen.cmtoppo.core.JobReconciler$syncTimelineInternal$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class C00941 extends ContinuationImpl {
        public int I$0;
        public File L$0;
        public SessionDiskSnapshot L$1;
        public SessionProjection L$2;
        public ReconcileInput L$3;
        public DeviceInfo L$4;
        public RomProfile L$5;
        public List L$7;
        public boolean Z$0;
        public boolean Z$1;
        public int label;
        public /* synthetic */ Object result;

        public C00941(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JobReconciler.this.syncTimelineInternal(null, null, null, null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.xuannguyen.cmtoppo.core.JobReconciler$syncTimelineNow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class C00951 extends ContinuationImpl {
        public long J$0;
        public long J$1;
        public File L$0;
        public ReconcileInput L$1;
        public RomProfile L$2;
        public DeviceInfo L$3;
        public int label;
        public /* synthetic */ Object result;

        public C00951(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JobReconciler.this.syncTimelineNow(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004b A[Catch: all -> 0x00b4, TryCatch #0 {all -> 0x00b4, blocks: (B:6:0x0018, B:10:0x002b, B:11:0x002f, B:13:0x0035, B:26:0x0086, B:28:0x0096, B:31:0x00af, B:18:0x004b, B:22:0x0055, B:23:0x006c, B:25:0x0072), top: B:41:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0072 A[Catch: all -> 0x00b4, LOOP:1: B:23:0x006c->B:25:0x0072, LOOP_END, TryCatch #0 {all -> 0x00b4, blocks: (B:6:0x0018, B:10:0x002b, B:11:0x002f, B:13:0x0035, B:26:0x0086, B:28:0x0096, B:31:0x00af, B:18:0x004b, B:22:0x0055, B:23:0x006c, B:25:0x0072), top: B:41:0x0018 }] */
    public static boolean appendTimelineEvent(File file, RomProfile romProfile, DeviceInfo deviceInfo, boolean z, boolean z2, Integer num, String str, String str2, Integer num2, String str3, Pair pair, boolean z3) {
        Object objCreateFailure;
        Integer num3;
        CmtopusTimeline.Ctx ctxContext;
        romProfile.getClass();
        deviceInfo.getClass();
        String str4 = deviceInfo.slot;
        str2.getClass();
        boolean z4 = false;
        if (!z || file == null) {
            return false;
        }
        try {
            List list = CmtopusTimeline.EVENT_NAMES;
            List list2 = CmtopusTimeline.read(file);
            if (list2.isEmpty()) {
                num3 = null;
                if (num != null) {
                    int iIntValue = num.intValue();
                    if (z2 && iIntValue > 0) {
                        num3 = num;
                    }
                }
                List list3 = CmtopusTimeline.EVENT_NAMES;
                CmtopusTimeline.pin(file, romProfile, deviceInfo.version, num3);
                ctxContext = CmtopusTimeline.context(file, romProfile, str4);
                for (String str5 : UnsignedKt.listOf((Object[]) new String[]{"SESSION_CREATED", "IDENTITY_CAPTURED", "CATALOG_PINNED"})) {
                    List list4 = CmtopusTimeline.EVENT_NAMES;
                    CmtopusTimeline.append$default(file, ctxContext, str5, "PREPARE", null, null, null, true, 368);
                }
            } else {
                Iterator it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        num3 = null;
                        if (num != null) {
                            int iIntValue2 = num.intValue();
                            if (z2) {
                                num3 = num;
                            }
                        }
                        List list5 = CmtopusTimeline.EVENT_NAMES;
                        CmtopusTimeline.pin(file, romProfile, deviceInfo.version, num3);
                        ctxContext = CmtopusTimeline.context(file, romProfile, str4);
                        while (r15.hasNext()) {
                            List list6 = CmtopusTimeline.EVENT_NAMES;
                            CmtopusTimeline.append$default(file, ctxContext, str5, "PREPARE", null, null, null, true, 368);
                        }
                    } else if (Intrinsics.areEqual(((JSONObject) it.next()).getString("name"), "SESSION_CREATED")) {
                    }
                }
            }
            if (!ArraysKt.toSet(new String[]{"SESSION_CREATED", "IDENTITY_CAPTURED", "CATALOG_PINNED"}).contains(str)) {
                List list7 = CmtopusTimeline.EVENT_NAMES;
                if (CmtopusTimeline.append$default(file, CmtopusTimeline.context(file, romProfile, str4), str, str2, num2, str3, pair, z3, PSKKeyManager.MAX_KEY_LENGTH_BYTES)) {
                    z4 = true;
                }
            }
            objCreateFailure = Boolean.valueOf(z4);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        Object obj = Boolean.FALSE;
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = obj;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:136:0x0255  */
    /* JADX WARN: Code duplicated, block: B:137:0x0257 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:170:0x02db A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:171:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:173:0x02e1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:176:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:177:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:180:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:57:0x0110  */
    /* JADX WARN: Code duplicated, block: B:58:0x0112  */
    /* JADX WARN: Code duplicated, block: B:88:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:93:0x01da  */
    public static ArrayList buildCommittedObligations(File file, SessionDiskSnapshot sessionDiskSnapshot, SessionProjection sessionProjection, ReconcileInput reconcileInput, DeviceInfo deviceInfo, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        SessionReceipt sessionReceipt;
        CompletionBoot completionBoot;
        CompletionBoot completionBoot2;
        CompletionBoot completionBoot3;
        boolean z8;
        ArrayList arrayList;
        boolean z9;
        int i;
        int i2;
        ServiceReceipt serviceReceipt;
        Access access;
        boolean z10;
        RomProfile romProfile = reconcileInput.profile;
        boolean z11 = romProfile.copiesDevice;
        boolean z12 = romProfile.optionalWipe;
        boolean z13 = romProfile.wipeData;
        String str = romProfile.targetVersion;
        String str2 = romProfile.targetFingerprint;
        boolean z14 = reconcileInput.keepObservationRequested;
        int i3 = reconcileInput.bootCount;
        boolean z15 = reconcileInput.busy;
        boolean z16 = reconcileInput.connectionReady;
        ArrayList arrayList2 = new ArrayList();
        if ((reconcileInput.cmtopus || romProfile.getCapacityGuard()) && !z && z2) {
            z3 = z14;
            if (sessionProjection.completionBoot == CompletionBoot.AwaitingReboot && z16 && !z15 && !reconcileInput.rootBusy && reconcileInput.prebootFinalizationDue && !sessionDiskSnapshot.awaitingCommitAutoRetire) {
                file.getClass();
                KeepCompletion$PendingPrebootWork keepCompletion$PendingPrebootWorkPendingPrebootWork = SimUpgrade.pendingPrebootWork(file, romProfile, z);
                if (keepCompletion$PendingPrebootWorkPendingPrebootWork.display || keepCompletion$PendingPrebootWorkPendingPrebootWork.ota || !sessionDiskSnapshot.keepCleanupSettled) {
                    JobObligation.RunPrebootFinalization runPrebootFinalization = new JobObligation.RunPrebootFinalization();
                    runPrebootFinalization.jobDir = file;
                    VarHandle.storeStoreFence();
                    arrayList2.add(runPrebootFinalization);
                }
            }
        } else {
            z3 = z14;
        }
        SessionReceipt sessionReceipt2 = sessionDiskSnapshot.receipt;
        boolean z17 = sessionDiskSnapshot.archivedSpaceTrial;
        boolean z18 = sessionDiskSnapshot.installCommitted;
        int i4 = sessionDiskSnapshot.writtenBootCount;
        if (sessionReceipt2 != null && !romProfile.getInstallCommittedCompletion()) {
            z4 = z17;
            boolean z19 = sessionReceipt2.wipeData;
            if (romProfile.getModern() && !z19 && ((!z13 || z12) && !romProfile.getSameSlot() && !z11 && str2.length() > 0)) {
                Pattern patternCompile = Pattern.compile("[A-Z][A-Z0-9]+_\\d+\\.\\d+\\.\\d+\\.\\d+\\([A-Za-z0-9]+\\)");
                patternCompile.getClass();
                str.getClass();
                if (!patternCompile.matcher(str).matches()) {
                }
            }
            z5 = false;
            if (sessionReceipt2 != null) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (i4 >= 0 || i3 <= i4) {
                z7 = false;
            } else {
                z7 = true;
            }
            String str3 = sessionProjection.targetSlot;
            sessionReceipt = sessionReceipt2;
            completionBoot = sessionProjection.completionBoot;
            boolean z20 = z4;
            completionBoot2 = DeviceKt.completionBoot(deviceInfo, true, str3, sessionProjection.targetFingerprint, z7, DeviceKt.allowUnlockedBoot(romProfile), false);
            boolean z21 = deviceInfo.bootCompleted;
            completionBoot3 = CompletionBoot.BootedTarget;
            if (completionBoot2 == completionBoot3) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (sessionReceipt == null && z8 && !DpKt.verified(file, romProfile, deviceInfo)) {
                boolean z22 = sessionReceipt.wipeData;
                if (romProfile.getModern() && !z22 && ((!z13 || z12) && !romProfile.getSameSlot() && !z11 && str2.length() > 0)) {
                    Pattern patternCompile2 = Pattern.compile("[A-Z][A-Z0-9]+_\\d+\\.\\d+\\.\\d+\\.\\d+\\([A-Za-z0-9]+\\)");
                    patternCompile2.getClass();
                    str.getClass();
                    if (patternCompile2.matcher(str).matches() && Intrinsics.areEqual(deviceInfo.fingerprint, str2) && Intrinsics.areEqual(deviceInfo.cachedVersion, str)) {
                        SimUpgrade simUpgrade = JobStore.Companion;
                        File file2 = new File(file, "keep-display.json");
                        String string = new JSONObject().put("schema", 1).put("outcome", "VERIFIED").put("profileSha256", romProfile.hash).put("planSha256", sessionReceipt.hash).put("targetFingerprint", str2).put("targetVersion", str).put("observation", "read_only").toString();
                        string.getClass();
                        SimUpgrade.atomic(file2, string);
                    }
                }
                if (DpKt.verified(file, romProfile, deviceInfo) || !z16 || z15 || !reconcileInput.keepDisplayObservationDue) {
                    arrayList = arrayList2;
                } else {
                    JobObligation.ObserveKeepDisplay observeKeepDisplay = new JobObligation.ObserveKeepDisplay();
                    observeKeepDisplay.jobDir = file;
                    observeKeepDisplay.receipt = sessionReceipt;
                    VarHandle.storeStoreFence();
                    arrayList = arrayList2;
                    arrayList.add(observeKeepDisplay);
                }
            } else {
                arrayList = arrayList2;
            }
            if (z6 || DpKt.verified(file, romProfile, deviceInfo)) {
                z9 = false;
            } else {
                z9 = true;
            }
            if (romProfile.getKeepLab() || z || ((romProfile.getOemEngine() && !z18) || (sessionDiskSnapshot.bootDiagnosticAttempted && !z3))) {
                i = i3;
                i2 = i4;
            } else {
                if (KeepLabAcceptance.requiresObservation(romProfile)) {
                    z10 = z20;
                } else {
                    z10 = z20;
                    if (!z10 && !z3) {
                        i = i3;
                        i2 = i4;
                    }
                }
                if (completionBoot == completionBoot3) {
                    i = i3;
                    i2 = i4;
                } else if (romProfile.recoveryPolicy != null) {
                    i = i3;
                    i2 = i4;
                    if (i > i2 && z21) {
                    }
                } else {
                    i = i3;
                    i2 = i4;
                }
                if (!KeepLabAcceptance.accepted(romProfile, file) && z16 && !z15 && (z3 || reconcileInput.keepLabBootObservationDue)) {
                    JobObligation.ObserveKeepLabBoot observeKeepLabBoot = new JobObligation.ObserveKeepLabBoot();
                    observeKeepLabBoot.jobDir = file;
                    observeKeepLabBoot.archivedSpaceTrial = z10;
                    VarHandle.storeStoreFence();
                    arrayList.add(observeKeepLabBoot);
                }
            }
            if (romProfile.getSimUpgrade() && !romProfile.getSimLockUpgrade()) {
                String x10Policy = romProfile.getX10Policy();
                x10Policy.getClass();
                if (x10Policy.length() > 0) {
                    if (i > i2) {
                        file.getClass();
                        JobObligation.PollSimPostboot pollSimPostboot = new JobObligation.PollSimPostboot();
                        pollSimPostboot.jobDir = file;
                        VarHandle.storeStoreFence();
                        arrayList.add(pollSimPostboot);
                    }
                }
            } else if (i > i2 && z21 && z16 && completionBoot != completionBoot3 && reconcileInput.simPostbootPollDue) {
                file.getClass();
                JobObligation.PollSimPostboot pollSimPostboot2 = new JobObligation.PollSimPostboot();
                pollSimPostboot2.jobDir = file;
                VarHandle.storeStoreFence();
                arrayList.add(pollSimPostboot2);
            }
            if (romProfile.restoresOtaFor(true) && z18 && completionBoot == completionBoot3 && z16 && !z15 && reconcileInput.otaRestoreDue && !ArraysKt.toSet(new String[]{"RESTORED", "NOT_BLOCKED"}).contains(sessionDiskSnapshot.otaRestoreOutcome)) {
                file.getClass();
                JobObligation.RestoreStockOta restoreStockOta = new JobObligation.RestoreStockOta();
                restoreStockOta.jobDir = file;
                VarHandle.storeStoreFence();
                arrayList.add(restoreStockOta);
            }
            if (!z9 && ((!sessionProjection.keepPostbootPending || (romProfile.getOemEngine() && z18)) && (!romProfile.getKeepLab() || InstallCompletion.accepted(romProfile, file)))) {
                if (romProfile.getSimUpgrade() && !romProfile.getSimLockUpgrade()) {
                    String x10Policy2 = romProfile.getX10Policy();
                    x10Policy2.getClass();
                    if (x10Policy2.length() > 0) {
                        if (completionBoot == completionBoot3) {
                            if (!reconcileInput.activationBusy) {
                                serviceReceipt = sessionDiskSnapshot.serviceReceipt;
                                if (serviceReceipt != null) {
                                    access = serviceReceipt.state;
                                } else {
                                    access = null;
                                }
                                if (access == Access.Active) {
                                    file.getClass();
                                    JobObligation.ReportOrderCompletion reportOrderCompletion = new JobObligation.ReportOrderCompletion();
                                    reportOrderCompletion.jobDir = file;
                                    VarHandle.storeStoreFence();
                                    arrayList.add(reportOrderCompletion);
                                }
                            }
                        }
                    } else if (!reconcileInput.activationBusy) {
                        serviceReceipt = sessionDiskSnapshot.serviceReceipt;
                        if (serviceReceipt != null) {
                            access = serviceReceipt.state;
                        } else {
                            access = null;
                        }
                        if (access == Access.Active) {
                            file.getClass();
                            JobObligation.ReportOrderCompletion reportOrderCompletion2 = new JobObligation.ReportOrderCompletion();
                            reportOrderCompletion2.jobDir = file;
                            VarHandle.storeStoreFence();
                            arrayList.add(reportOrderCompletion2);
                        }
                    }
                } else if (completionBoot == completionBoot3) {
                    if (!reconcileInput.activationBusy && !z15) {
                        serviceReceipt = sessionDiskSnapshot.serviceReceipt;
                        if (serviceReceipt != null) {
                            access = serviceReceipt.state;
                        } else {
                            access = null;
                        }
                        if (access == Access.Active && reconcileInput.completionReportDue) {
                            file.getClass();
                            JobObligation.ReportOrderCompletion reportOrderCompletion3 = new JobObligation.ReportOrderCompletion();
                            reportOrderCompletion3.jobDir = file;
                            VarHandle.storeStoreFence();
                            arrayList.add(reportOrderCompletion3);
                        }
                    }
                }
            }
            if (romProfile.getVivoSm31Stage2() && completionBoot == completionBoot3 && z16 && !z15 && reconcileInput.vivoStage2VerifyDue) {
                file.getClass();
                JobObligation.VerifyVivoStage2Postboot verifyVivoStage2Postboot = new JobObligation.VerifyVivoStage2Postboot();
                verifyVivoStage2Postboot.jobDir = file;
                VarHandle.storeStoreFence();
                arrayList.add(verifyVivoStage2Postboot);
            }
            if (romProfile.isVivo() && ((romProfile.getVivoDirection().equals("cn_to_global") || romProfile.getVivoSm31Stage2() || romProfile.getVivoRfUpgrade() || romProfile.getVivoPreloadStage2() || romProfile.getVivoCnCamera() || romProfile.getVivoZaloAudio() || romProfile.getVivoDeviceNotice()) && (StringsKt__StringsJVMKt.equals(deviceInfo.vivoOverseas, "yes") || StringsKt__StringsJVMKt.equals(deviceInfo.region, "GLO")))) {
                z5 = true;
            }
            if (z5 && completionBoot == completionBoot3 && z16 && !z15 && !romProfile.getVivoCnCamera() && !romProfile.getVivoZaloAudio() && !romProfile.getVivoDeviceNotice() && !reconcileInput.isRfStockRestore && reconcileInput.vivoAutoGnssDue) {
                file.getClass();
                JobObligation.RunVivoAutoGnssQuickFix runVivoAutoGnssQuickFix = new JobObligation.RunVivoAutoGnssQuickFix();
                runVivoAutoGnssQuickFix.jobDir = file;
                VarHandle.storeStoreFence();
                arrayList.add(runVivoAutoGnssQuickFix);
            }
            if (z5 && completionBoot == completionBoot3 && z16 && !z15 && !romProfile.getVivoDeviceNotice() && reconcileInput.vivoZaloAudioVerifyDue) {
                file.getClass();
                JobObligation.ProbeVivoZaloAudioPostboot probeVivoZaloAudioPostboot = new JobObligation.ProbeVivoZaloAudioPostboot();
                probeVivoZaloAudioPostboot.jobDir = file;
                VarHandle.storeStoreFence();
                arrayList.add(probeVivoZaloAudioPostboot);
            }
            if (romProfile.getVivoDeviceNotice() && completionBoot == completionBoot3 && z16 && !z15 && reconcileInput.vivoDeviceNoticeVerifyDue) {
                file.getClass();
                JobObligation.VerifyVivoDeviceNoticePostboot verifyVivoDeviceNoticePostboot = new JobObligation.VerifyVivoDeviceNoticePostboot();
                verifyVivoDeviceNoticePostboot.jobDir = file;
                VarHandle.storeStoreFence();
                arrayList.add(verifyVivoDeviceNoticePostboot);
            }
            if (romProfile.getVivoRfUpgrade() && completionBoot == completionBoot3 && z16 && !z15 && reconcileInput.vivoRfVerifyDue) {
                String str4 = romProfile.deviceId;
                file.getClass();
                str4.getClass();
                JobObligation.VerifyVivoRfPostboot verifyVivoRfPostboot = new JobObligation.VerifyVivoRfPostboot();
                verifyVivoRfPostboot.jobDir = file;
                verifyVivoRfPostboot.deviceId = str4;
                VarHandle.storeStoreFence();
                arrayList.add(verifyVivoRfPostboot);
            }
            return arrayList;
        }
        z4 = z17;
        sessionReceipt2 = null;
        z5 = false;
        if (sessionReceipt2 != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (i4 >= 0) {
            z7 = false;
        } else {
            z7 = false;
        }
        String str5 = sessionProjection.targetSlot;
        sessionReceipt = sessionReceipt2;
        completionBoot = sessionProjection.completionBoot;
        boolean z23 = z4;
        completionBoot2 = DeviceKt.completionBoot(deviceInfo, true, str5, sessionProjection.targetFingerprint, z7, DeviceKt.allowUnlockedBoot(romProfile), false);
        boolean z24 = deviceInfo.bootCompleted;
        completionBoot3 = CompletionBoot.BootedTarget;
        if (completionBoot2 == completionBoot3) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (sessionReceipt == null) {
            arrayList = arrayList2;
        } else {
            arrayList = arrayList2;
        }
        if (z6) {
            z9 = false;
        } else {
            z9 = false;
        }
        if (romProfile.getKeepLab()) {
            i = i3;
            i2 = i4;
        } else {
            i = i3;
            i2 = i4;
        }
        if (romProfile.getSimUpgrade()) {
            if (i > i2) {
                file.getClass();
                JobObligation.PollSimPostboot pollSimPostboot3 = new JobObligation.PollSimPostboot();
                pollSimPostboot3.jobDir = file;
                VarHandle.storeStoreFence();
                arrayList.add(pollSimPostboot3);
            }
        } else if (i > i2) {
            file.getClass();
            JobObligation.PollSimPostboot pollSimPostboot4 = new JobObligation.PollSimPostboot();
            pollSimPostboot4.jobDir = file;
            VarHandle.storeStoreFence();
            arrayList.add(pollSimPostboot4);
        }
        if (romProfile.restoresOtaFor(true)) {
            file.getClass();
            JobObligation.RestoreStockOta restoreStockOta2 = new JobObligation.RestoreStockOta();
            restoreStockOta2.jobDir = file;
            VarHandle.storeStoreFence();
            arrayList.add(restoreStockOta2);
        }
        if (!z9) {
            if (romProfile.getSimUpgrade()) {
                if (completionBoot == completionBoot3) {
                    if (!reconcileInput.activationBusy) {
                        serviceReceipt = sessionDiskSnapshot.serviceReceipt;
                        if (serviceReceipt != null) {
                            access = serviceReceipt.state;
                        } else {
                            access = null;
                        }
                        if (access == Access.Active) {
                            file.getClass();
                            JobObligation.ReportOrderCompletion reportOrderCompletion4 = new JobObligation.ReportOrderCompletion();
                            reportOrderCompletion4.jobDir = file;
                            VarHandle.storeStoreFence();
                            arrayList.add(reportOrderCompletion4);
                        }
                    }
                }
            } else if (completionBoot == completionBoot3) {
                if (!reconcileInput.activationBusy) {
                    serviceReceipt = sessionDiskSnapshot.serviceReceipt;
                    if (serviceReceipt != null) {
                        access = serviceReceipt.state;
                    } else {
                        access = null;
                    }
                    if (access == Access.Active) {
                        file.getClass();
                        JobObligation.ReportOrderCompletion reportOrderCompletion5 = new JobObligation.ReportOrderCompletion();
                        reportOrderCompletion5.jobDir = file;
                        VarHandle.storeStoreFence();
                        arrayList.add(reportOrderCompletion5);
                    }
                }
            }
        }
        if (romProfile.getVivoSm31Stage2()) {
            file.getClass();
            JobObligation.VerifyVivoStage2Postboot verifyVivoStage2Postboot2 = new JobObligation.VerifyVivoStage2Postboot();
            verifyVivoStage2Postboot2.jobDir = file;
            VarHandle.storeStoreFence();
            arrayList.add(verifyVivoStage2Postboot2);
        }
        if (romProfile.isVivo()) {
            z5 = true;
        }
        if (z5) {
            file.getClass();
            JobObligation.RunVivoAutoGnssQuickFix runVivoAutoGnssQuickFix2 = new JobObligation.RunVivoAutoGnssQuickFix();
            runVivoAutoGnssQuickFix2.jobDir = file;
            VarHandle.storeStoreFence();
            arrayList.add(runVivoAutoGnssQuickFix2);
        }
        if (z5) {
            file.getClass();
            JobObligation.ProbeVivoZaloAudioPostboot probeVivoZaloAudioPostboot2 = new JobObligation.ProbeVivoZaloAudioPostboot();
            probeVivoZaloAudioPostboot2.jobDir = file;
            VarHandle.storeStoreFence();
            arrayList.add(probeVivoZaloAudioPostboot2);
        }
        if (romProfile.getVivoDeviceNotice()) {
            file.getClass();
            JobObligation.VerifyVivoDeviceNoticePostboot verifyVivoDeviceNoticePostboot2 = new JobObligation.VerifyVivoDeviceNoticePostboot();
            verifyVivoDeviceNoticePostboot2.jobDir = file;
            VarHandle.storeStoreFence();
            arrayList.add(verifyVivoDeviceNoticePostboot2);
        }
        if (romProfile.getVivoRfUpgrade()) {
            String str6 = romProfile.deviceId;
            file.getClass();
            str6.getClass();
            JobObligation.VerifyVivoRfPostboot verifyVivoRfPostboot2 = new JobObligation.VerifyVivoRfPostboot();
            verifyVivoRfPostboot2.jobDir = file;
            verifyVivoRfPostboot2.deviceId = str6;
            VarHandle.storeStoreFence();
            arrayList.add(verifyVivoRfPostboot2);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0191  */
    /* JADX WARN: Code duplicated, block: B:112:0x0199  */
    /* JADX WARN: Code duplicated, block: B:113:0x019b  */
    /* JADX WARN: Code duplicated, block: B:116:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:119:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:126:0x01cc A[DONT_INVERT, EDGE_INSN: B:179:0x01cc->B:126:0x01cc BREAK  A[LOOP:3: B:117:0x01a6->B:183:0x01a6]] */
    /* JADX WARN: Code duplicated, block: B:127:0x01ce A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:141:0x0209 A[EDGE_INSN: B:171:0x0209->B:141:0x0209 BREAK  A[LOOP:2: B:132:0x01db->B:175:0x01db]] */
    /* JADX WARN: Code duplicated, block: B:179:0x01cc A[EDGE_INSN: B:179:0x01cc->B:126:0x01cc BREAK  A[LOOP:3: B:117:0x01a6->B:183:0x01a6], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x01b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:0x01a6 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x0061  */
    public static UiText deriveCommittedStatusText(File file, SessionDiskSnapshot sessionDiskSnapshot, SessionProjection sessionProjection, RomProfile romProfile, DeviceInfo deviceInfo, int i) {
        boolean z;
        int i2;
        Iterator it;
        int i3;
        int i4;
        int i5;
        int i6;
        CompletionBoot completionBoot = sessionProjection.completionBoot;
        boolean z2 = sessionProjection.rebootPending;
        KeepPostbootSummary keepPostbootSummary = sessionDiskSnapshot.keepPostbootSummary;
        int i7 = sessionDiskSnapshot.writtenBootCount;
        List list = keepPostbootSummary.users;
        SessionReceipt sessionReceipt = sessionDiskSnapshot.receipt;
        boolean installCommittedCompletion = romProfile.getInstallCommittedCompletion();
        JSONObject jSONObject = romProfile.cloneUserPolicy;
        boolean z3 = false;
        if (installCommittedCompletion || sessionReceipt == null) {
            z = false;
        } else {
            boolean z4 = sessionReceipt.wipeData;
            if (!romProfile.getModern() || z4 || ((romProfile.wipeData && !romProfile.optionalWipe) || romProfile.getSameSlot() || romProfile.copiesDevice || romProfile.targetFingerprint.length() <= 0)) {
                z = false;
            } else {
                Pattern patternCompile = Pattern.compile("[A-Z][A-Z0-9]+_\\d+\\.\\d+\\.\\d+\\.\\d+\\([A-Za-z0-9]+\\)");
                patternCompile.getClass();
                String str = romProfile.targetVersion;
                str.getClass();
                if (patternCompile.matcher(str).matches()) {
                    z = true;
                } else {
                    z = false;
                }
            }
        }
        if (i7 >= 0 && i > i7) {
            z3 = true;
        }
        CompletionBoot completionBoot2 = DeviceKt.completionBoot(deviceInfo, true, sessionProjection.targetSlot, sessionProjection.targetFingerprint, z3, DeviceKt.allowUnlockedBoot(romProfile), false);
        CompletionBoot completionBoot3 = CompletionBoot.BootedTarget;
        boolean z5 = completionBoot2 == completionBoot3;
        boolean z6 = z && !DpKt.verified(file, romProfile, deviceInfo);
        if (sessionDiskSnapshot.archivedSpaceTrial && completionBoot == completionBoot3 && sessionProjection.keepPostbootPending) {
            if (list != null && list.isEmpty()) {
                i6 = R.string.keep_lab_postboot_pending;
                break;
            }
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    i6 = R.string.keep_lab_postboot_pending;
                    break;
                }
                if (((KeepUserStatus) it2.next()).checks.values().contains("FAILED")) {
                    i6 = R.string.keep_profiles_failed;
                    break;
                }
            }
            return UiTextKt.text(i6, new Object[0]);
        }
        boolean installCommittedCompletion2 = romProfile.getInstallCommittedCompletion();
        int i8 = R.string.boot_needs_support;
        if (installCommittedCompletion2) {
            if (!InstallCompletion.accepted(romProfile, file)) {
                return UiTextKt.text(R.string.keep_install_unconfirmed, new Object[0]);
            }
            int iOrdinal = completionBoot.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    i5 = R.string.boot_target_starting;
                } else if (iOrdinal == 2) {
                    i8 = (romProfile.getOemEngine() && sessionDiskSnapshot.keepDataVerified) ? R.string.engine_data_verified : R.string.keep_install_booted;
                } else if (iOrdinal != 3) {
                    ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                    return null;
                }
                return UiTextKt.text(i5, new Object[0]);
            }
            i8 = z2 ? R.string.keep_install_reboot_requested : R.string.keep_install_committed;
            i5 = i8;
            return UiTextKt.text(i5, new Object[0]);
        }
        if (z6 && z5) {
            return UiTextKt.text(R.string.keep_display_pending, new Object[0]);
        }
        if (!romProfile.getKeepLab() || romProfile.getInstallCommittedCompletion() || ((completionBoot != completionBoot3 && (romProfile.recoveryPolicy == null || i <= i7 || !deviceInfo.bootCompleted)) || KeepLabAcceptance.accepted(romProfile, file))) {
            if (romProfile.getSimUpgrade() && completionBoot == completionBoot3) {
                return UiTextKt.text(R.string.sim_upgrade_done, new Object[0]);
            }
            int iOrdinal2 = completionBoot.ordinal();
            if (iOrdinal2 != 0) {
                if (iOrdinal2 == 1) {
                    i2 = R.string.boot_target_starting;
                } else if (iOrdinal2 == 2) {
                    i8 = R.string.boot_target_done;
                } else if (iOrdinal2 != 3) {
                    ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                    return null;
                }
                return UiTextKt.text(i2, new Object[0]);
            }
            i8 = z2 ? R.string.status_reboot_waiting : R.string.status_written;
            i2 = i8;
            return UiTextKt.text(i2, new Object[0]);
        }
        if (jSONObject != null && (list == null || !list.isEmpty())) {
            Iterator it3 = list.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                if (((KeepUserStatus) it3.next()).checks.values().contains("FAILED")) {
                    i4 = R.string.keep_profiles_failed;
                }
            }
            if (romProfile.systemSpacePolicy == null) {
                OemDormantSecondary oemDormantSecondary = OemDormantSecondary.INSTANCE;
                if (OemDormantSecondary.applies(romProfile)) {
                    if (list != null) {
                        it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                                break;
                            }
                            KeepUserStatus keepUserStatus = (KeepUserStatus) it.next();
                            i3 = keepUserStatus.id;
                            if (10 > i3) {
                            }
                        }
                        if (jSONObject != null) {
                            i4 = R.string.keep_lab_postboot_pending;
                        } else {
                            i4 = R.string.keep_lab_postboot_pending;
                        }
                    } else {
                        it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                                break;
                            }
                            KeepUserStatus keepUserStatus2 = (KeepUserStatus) it.next();
                            i3 = keepUserStatus2.id;
                            if (10 > i3) {
                            }
                        }
                        if (jSONObject != null) {
                            i4 = R.string.keep_lab_postboot_pending;
                        } else {
                            i4 = R.string.keep_lab_postboot_pending;
                        }
                    }
                } else if (jSONObject != null) {
                    i4 = R.string.keep_lab_postboot_pending;
                } else {
                    i4 = R.string.keep_lab_postboot_pending;
                }
            } else if (list != null) {
                it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                        break;
                    }
                    KeepUserStatus keepUserStatus3 = (KeepUserStatus) it.next();
                    i3 = keepUserStatus3.id;
                    if (10 > i3) {
                    }
                }
                if (jSONObject != null) {
                    i4 = R.string.keep_lab_postboot_pending;
                } else {
                    i4 = R.string.keep_lab_postboot_pending;
                }
            } else {
                it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                        break;
                    }
                    KeepUserStatus keepUserStatus4 = (KeepUserStatus) it.next();
                    i3 = keepUserStatus4.id;
                    if (10 > i3) {
                    }
                }
                if (jSONObject != null) {
                    i4 = R.string.keep_lab_postboot_pending;
                } else {
                    i4 = R.string.keep_lab_postboot_pending;
                }
            }
        } else if (romProfile.systemSpacePolicy == null) {
            OemDormantSecondary oemDormantSecondary2 = OemDormantSecondary.INSTANCE;
            if (OemDormantSecondary.applies(romProfile)) {
                if (list != null || !list.isEmpty()) {
                    it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        KeepUserStatus keepUserStatus5 = (KeepUserStatus) it.next();
                        i3 = keepUserStatus5.id;
                        if (10 > i3 && i3 < 995 && Intrinsics.areEqual(keepUserStatus5.checks.get("ce"), "UNOBSERVED")) {
                            i4 = R.string.keep_system_space_preserved;
                        }
                    }
                    if (jSONObject != null || (list != null && list.isEmpty())) {
                        i4 = R.string.keep_lab_postboot_pending;
                    } else {
                        Iterator it4 = list.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                break;
                            }
                            KeepUserStatus keepUserStatus6 = (KeepUserStatus) it4.next();
                            int i9 = keepUserStatus6.id;
                            LinkedHashMap linkedHashMap = keepUserStatus6.checks;
                            if (i9 != 0 && Intrinsics.areEqual(linkedHashMap.get("identity"), "PASSED") && Intrinsics.areEqual(linkedHashMap.get("ce"), "UNOBSERVED")) {
                                i4 = R.string.keep_profiles_pending;
                            }
                        }
                        i4 = R.string.keep_lab_postboot_pending;
                    }
                } else if (jSONObject != null) {
                    i4 = R.string.keep_lab_postboot_pending;
                } else {
                    i4 = R.string.keep_lab_postboot_pending;
                }
            } else if (jSONObject != null) {
                i4 = R.string.keep_lab_postboot_pending;
            } else {
                i4 = R.string.keep_lab_postboot_pending;
            }
        } else if (list != null) {
            it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                    break;
                }
                KeepUserStatus keepUserStatus7 = (KeepUserStatus) it.next();
                i3 = keepUserStatus7.id;
                if (10 > i3) {
                }
            }
            if (jSONObject != null) {
                i4 = R.string.keep_lab_postboot_pending;
            } else {
                i4 = R.string.keep_lab_postboot_pending;
            }
        } else {
            it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                    break;
                }
                KeepUserStatus keepUserStatus8 = (KeepUserStatus) it.next();
                i3 = keepUserStatus8.id;
                if (10 > i3) {
                }
            }
            if (jSONObject != null) {
                i4 = R.string.keep_lab_postboot_pending;
            } else {
                i4 = R.string.keep_lab_postboot_pending;
            }
        }
        return UiTextKt.text(i4, new Object[0]);
    }

    public static String preAdmissionProbeKey(String str, int i, String str2) {
        if (str2 == null) {
            str2 = "";
        }
        return str + ":" + i + ":" + str2.hashCode();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:105:0x0217  */
    /* JADX WARN: Code duplicated, block: B:107:0x021a  */
    /* JADX WARN: Code duplicated, block: B:110:0x0223  */
    /* JADX WARN: Code duplicated, block: B:112:0x0226  */
    /* JADX WARN: Code duplicated, block: B:113:0x0231  */
    /* JADX WARN: Code duplicated, block: B:114:0x0233  */
    /* JADX WARN: Code duplicated, block: B:117:0x024a  */
    /* JADX WARN: Code duplicated, block: B:120:0x0251  */
    /* JADX WARN: Code duplicated, block: B:121:0x0256  */
    /* JADX WARN: Code duplicated, block: B:155:0x0311  */
    /* JADX WARN: Code duplicated, block: B:159:0x031b  */
    /* JADX WARN: Code duplicated, block: B:163:0x0325  */
    /* JADX WARN: Code duplicated, block: B:190:0x0375  */
    /* JADX WARN: Code duplicated, block: B:194:0x0380  */
    /* JADX WARN: Code duplicated, block: B:198:0x038a  */
    /* JADX WARN: Code duplicated, block: B:203:0x0397  */
    /* JADX WARN: Code duplicated, block: B:224:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:234:0x0414  */
    /* JADX WARN: Code duplicated, block: B:253:0x0441  */
    /* JADX WARN: Code duplicated, block: B:257:0x044a  */
    /* JADX WARN: Code duplicated, block: B:288:0x049b  */
    /* JADX WARN: Code duplicated, block: B:298:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:309:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:345:0x0553  */
    /* JADX WARN: Code duplicated, block: B:353:0x0566  */
    /* JADX WARN: Code duplicated, block: B:377:0x059e  */
    /* JADX WARN: Code duplicated, block: B:381:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:388:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:425:0x0638  */
    /* JADX WARN: Code duplicated, block: B:429:0x0642  */
    /* JADX WARN: Code duplicated, block: B:459:0x069d  */
    /* JADX WARN: Code duplicated, block: B:463:0x06a8  */
    /* JADX WARN: Code duplicated, block: B:467:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:468:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:513:0x0744  */
    /* JADX WARN: Code duplicated, block: B:517:0x0752  */
    /* JADX WARN: Code duplicated, block: B:521:0x075d  */
    /* JADX WARN: Code duplicated, block: B:528:0x0770  */
    /* JADX WARN: Code duplicated, block: B:531:0x0779  */
    /* JADX WARN: Code duplicated, block: B:534:0x0781  */
    /* JADX WARN: Code duplicated, block: B:537:0x0789  */
    /* JADX WARN: Code duplicated, block: B:540:0x0791  */
    /* JADX WARN: Code duplicated, block: B:543:0x0799  */
    /* JADX WARN: Code duplicated, block: B:546:0x07a3  */
    /* JADX WARN: Code duplicated, block: B:547:0x07a8  */
    /* JADX WARN: Code duplicated, block: B:550:0x07b0  */
    /* JADX WARN: Code duplicated, block: B:553:0x07b9  */
    /* JADX WARN: Code duplicated, block: B:554:0x07be  */
    /* JADX WARN: Code duplicated, block: B:557:0x07c7  */
    /* JADX WARN: Code duplicated, block: B:560:0x07ce  */
    /* JADX WARN: Code duplicated, block: B:561:0x07d2  */
    /* JADX WARN: Code duplicated, block: B:564:0x07db  */
    /* JADX WARN: Code duplicated, block: B:567:0x07e4  */
    /* JADX WARN: Code duplicated, block: B:570:0x07ed  */
    /* JADX WARN: Code duplicated, block: B:571:0x07f0  */
    /* JADX WARN: Code duplicated, block: B:574:0x07f9  */
    /* JADX WARN: Code duplicated, block: B:575:0x07fc  */
    /* JADX WARN: Code duplicated, block: B:578:0x0803  */
    /* JADX WARN: Code duplicated, block: B:579:0x0807  */
    /* JADX WARN: Code duplicated, block: B:582:0x080e  */
    /* JADX WARN: Code duplicated, block: B:583:0x0812  */
    /* JADX WARN: Code duplicated, block: B:646:0x09b2  */
    /* JADX WARN: Code duplicated, block: B:647:0x09b5  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:830:0x0d67  */
    /* JADX WARN: Code duplicated, block: B:834:0x0d70  */
    /* JADX WARN: Code duplicated, block: B:835:0x0d73  */
    /* JADX WARN: Code duplicated, block: B:837:0x0d79  */
    /* JADX WARN: Code duplicated, block: B:838:0x0d7b  */
    /* JADX WARN: Code duplicated, block: B:96:0x0202  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b1, code lost:
    
        if (kotlin.text.StringsKt__StringsJVMKt.startsWith(r14, "sim_", false) != false) goto L37;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:261:0x0454. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:474:0x06da. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.String, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v50 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v39, types: [java.lang.String, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v40 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object computeFlashTelemetry(java.io.File r48, com.xuannguyen.cmtoppo.core.SessionDiskSnapshot r49, com.xuannguyen.cmtoppo.core.ReconcileInput r50, long r51, kotlin.coroutines.jvm.internal.ContinuationImpl r53) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 3992
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.core.JobReconciler.computeFlashTelemetry(java.io.File, com.xuannguyen.cmtoppo.core.SessionDiskSnapshot, com.xuannguyen.cmtoppo.core.ReconcileInput, long, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final SessionDiskSnapshot getDiskSnapshot() {
        return (SessionDiskSnapshot) this.diskSnapshot$delegate.getValue();
    }

    public final String getEngineBootStamp() {
        return (String) this.engineBootStamp$delegate.getValue();
    }

    public final WorkerObservation getWorkerObservation() {
        return (WorkerObservation) this.workerObservation$delegate.getValue();
    }

    public final boolean isSupersededProfile(long j, String str) {
        return (this.profileEpoch.get() == j || this.pinnedProfileHash.length() <= 0 || Intrinsics.areEqual(this.pinnedProfileHash, str)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [com.xuannguyen.cmtoppo.core.JobReconciler] */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2, types: [androidx.compose.runtime.snapshots.MutableSnapshot] */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5, types: [androidx.compose.runtime.snapshots.MutableSnapshot] */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v8 */
    public final Object probeWorkerNow(File file, RomProfile romProfile, DeviceInfo deviceInfo, int i, Access access, boolean z, long j, boolean z2, List list, boolean z3, ContinuationImpl continuationImpl) throws Throwable {
        C00911 c00911;
        RomProfile romProfile2;
        DeviceInfo deviceInfo2;
        int i2;
        boolean z4;
        long j2;
        boolean z5;
        List list2;
        boolean z6;
        MutableSnapshot mutableSnapshotTakeNestedMutableSnapshot;
        if (continuationImpl instanceof C00911) {
            c00911 = (C00911) continuationImpl;
            int i3 = c00911.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c00911.label = i3 - Integer.MIN_VALUE;
            } else {
                c00911 = new C00911(continuationImpl);
            }
        } else {
            c00911 = new C00911(continuationImpl);
        }
        C00911 c00912 = c00911;
        Object objWithContext = c00912.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = c00912.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            c00912.L$1 = romProfile;
            c00912.L$2 = deviceInfo;
            c00912.L$4 = list;
            c00912.I$0 = i;
            c00912.Z$0 = z;
            c00912.J$0 = j;
            c00912.Z$1 = z2;
            c00912.Z$2 = z3;
            c00912.label = 1;
            DefaultScheduler defaultScheduler = Dispatchers.Default;
            objWithContext = DelayKt.withContext(DefaultIoScheduler.INSTANCE, new JobReconciler$executeWorkerProbe$2(this, romProfile, file, i, deviceInfo, z3, access, z, j, null), c00912);
            if (objWithContext != coroutineSingletons) {
                romProfile2 = romProfile;
                deviceInfo2 = deviceInfo;
                i2 = i;
                z4 = z;
                j2 = j;
                z5 = z2;
                list2 = list;
                z6 = z3;
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str = c00912.L$7;
            ResultKt.throwOnFailure(objWithContext);
            return str;
        }
        z6 = c00912.Z$2;
        z5 = c00912.Z$1;
        j2 = c00912.J$0;
        z4 = c00912.Z$0;
        i2 = c00912.I$0;
        list2 = c00912.L$4;
        deviceInfo2 = c00912.L$2;
        romProfile2 = c00912.L$1;
        ResultKt.throwOnFailure(objWithContext);
        Triple triple = (Triple) objWithContext;
        WorkerObservation workerObservation = (WorkerObservation) triple.first;
        String str2 = (String) triple.second;
        String str3 = (String) triple.third;
        Snapshot snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
        List list3 = list2;
        MutableSnapshot mutableSnapshot = snapshotCurrentSnapshot instanceof MutableSnapshot ? (MutableSnapshot) snapshotCurrentSnapshot : null;
        if (mutableSnapshot == null || (mutableSnapshotTakeNestedMutableSnapshot = mutableSnapshot.takeNestedMutableSnapshot(null, null)) == null) {
            Util$$ExternalSyntheticLambda2.m$1("Cannot create a mutable snapshot of an read-only snapshot");
            return null;
        }
        try {
            Snapshot snapshotMakeCurrent = mutableSnapshotTakeNestedMutableSnapshot.makeCurrent();
            try {
                if (str2 != null) {
                    file = mutableSnapshotTakeNestedMutableSnapshot;
                    try {
                        this.engineBootStamp$delegate.setValue(str2);
                        file = file;
                    } catch (Throwable th) {
                        Snapshot.restoreCurrent(snapshotMakeCurrent);
                        throw th;
                    }
                } else {
                    file = mutableSnapshotTakeNestedMutableSnapshot;
                }
                setWorkerObservation(workerObservation);
                Snapshot.restoreCurrent(snapshotMakeCurrent);
                file.apply().check();
                file.dispose();
                c00912.L$1 = null;
                c00912.L$2 = null;
                c00912.L$4 = null;
                c00912.L$7 = str3;
                c00912.I$0 = i2;
                c00912.Z$0 = z4;
                c00912.J$0 = j2;
                c00912.Z$1 = z5;
                c00912.Z$2 = z6;
                c00912.label = 2;
                return syncDiskSnapshot(romProfile2, deviceInfo2, i2, z5, list3, false, c00912) == coroutineSingletons ? coroutineSingletons : str3;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    file.dispose();
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            file = mutableSnapshotTakeNestedMutableSnapshot;
        }
    }

    public final void publishDisk(SessionDiskSnapshot sessionDiskSnapshot) {
        MutableSnapshot mutableSnapshotTakeNestedMutableSnapshot;
        Snapshot snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
        MutableSnapshot mutableSnapshot = snapshotCurrentSnapshot instanceof MutableSnapshot ? (MutableSnapshot) snapshotCurrentSnapshot : null;
        if (mutableSnapshot == null || (mutableSnapshotTakeNestedMutableSnapshot = mutableSnapshot.takeNestedMutableSnapshot(null, null)) == null) {
            Util$$ExternalSyntheticLambda2.m$1("Cannot create a mutable snapshot of an read-only snapshot");
            return;
        }
        try {
            Snapshot snapshotMakeCurrent = mutableSnapshotTakeNestedMutableSnapshot.makeCurrent();
            try {
                this.diskSnapshot$delegate.setValue(sessionDiskSnapshot);
                Snapshot.restoreCurrent(snapshotMakeCurrent);
                mutableSnapshotTakeNestedMutableSnapshot.apply().check();
                mutableSnapshotTakeNestedMutableSnapshot.dispose();
            } catch (Throwable th) {
                Snapshot.restoreCurrent(snapshotMakeCurrent);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                mutableSnapshotTakeNestedMutableSnapshot.dispose();
                throw th3;
            }
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 48261. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final java.lang.Object reconcile(com.xuannguyen.cmtoppo.core.ReconcileInput r72, kotlin.coroutines.jvm.internal.ContinuationImpl r73) {
        /*
            Method dump skipped, instruction units count: 4826
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.core.JobReconciler.reconcile(com.xuannguyen.cmtoppo.core.ReconcileInput, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void recordObservedBootStamp(String str) {
        MutableSnapshot mutableSnapshotTakeNestedMutableSnapshot;
        str.getClass();
        Set set = KeepDataFinish.temporarySuHashes;
        if (!KeepDataFinish.validBootStamp(str) || Intrinsics.areEqual(getEngineBootStamp(), str)) {
            return;
        }
        Snapshot snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
        MutableSnapshot mutableSnapshot = snapshotCurrentSnapshot instanceof MutableSnapshot ? (MutableSnapshot) snapshotCurrentSnapshot : null;
        if (mutableSnapshot == null || (mutableSnapshotTakeNestedMutableSnapshot = mutableSnapshot.takeNestedMutableSnapshot(null, null)) == null) {
            Util$$ExternalSyntheticLambda2.m$1("Cannot create a mutable snapshot of an read-only snapshot");
            return;
        }
        try {
            Snapshot snapshotMakeCurrent = mutableSnapshotTakeNestedMutableSnapshot.makeCurrent();
            try {
                this.engineBootStamp$delegate.setValue(str);
                Snapshot.restoreCurrent(snapshotMakeCurrent);
                mutableSnapshotTakeNestedMutableSnapshot.apply().check();
                mutableSnapshotTakeNestedMutableSnapshot.dispose();
            } catch (Throwable th) {
                Snapshot.restoreCurrent(snapshotMakeCurrent);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                mutableSnapshotTakeNestedMutableSnapshot.dispose();
                throw th3;
            }
        }
    }

    public final void resetLogCursorSync() {
        MutableSnapshot mutableSnapshotTakeNestedMutableSnapshot;
        SessionStateStore sessionStateStore = this.sessionStateStore;
        synchronized (sessionStateStore.cacheLock) {
            sessionStateStore.logCursor = null;
        }
        this.timingWorker = "";
        this.flashTiming = null;
        Snapshot snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
        MutableSnapshot mutableSnapshot = snapshotCurrentSnapshot instanceof MutableSnapshot ? (MutableSnapshot) snapshotCurrentSnapshot : null;
        if (mutableSnapshot == null || (mutableSnapshotTakeNestedMutableSnapshot = mutableSnapshot.takeNestedMutableSnapshot(null, null)) == null) {
            Util$$ExternalSyntheticLambda2.m$1("Cannot create a mutable snapshot of an read-only snapshot");
            return;
        }
        try {
            Snapshot snapshotMakeCurrent = mutableSnapshotTakeNestedMutableSnapshot.makeCurrent();
            try {
                this.logs$delegate.setValue(EmptyList.INSTANCE);
                this.mappedWorker$delegate.setValue("");
                this.mappedImages$delegate.setValue(EmptySet.INSTANCE);
                Snapshot.restoreCurrent(snapshotMakeCurrent);
                mutableSnapshotTakeNestedMutableSnapshot.apply().check();
                mutableSnapshotTakeNestedMutableSnapshot.dispose();
            } catch (Throwable th) {
                Snapshot.restoreCurrent(snapshotMakeCurrent);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                mutableSnapshotTakeNestedMutableSnapshot.dispose();
                throw th3;
            }
        }
    }

    public final void setWorkerObservation(WorkerObservation workerObservation) {
        this.workerObservation$delegate.setValue(workerObservation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object syncDiskSnapshot(RomProfile romProfile, DeviceInfo deviceInfo, int i, boolean z, List list, boolean z2, Continuation continuation) {
        C00931 c00931;
        RomProfile romProfile2;
        long j;
        if (continuation instanceof C00931) {
            c00931 = (C00931) continuation;
            int i2 = c00931.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00931.label = i2 - Integer.MIN_VALUE;
            } else {
                c00931 = new C00931(continuation);
            }
        } else {
            c00931 = new C00931(continuation);
        }
        Object objWithContext = c00931.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = c00931.label;
        Continuation continuation2 = null;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            long j2 = this.profileEpoch.get();
            WorkerObservation workerObservation = getWorkerObservation();
            String engineBootStamp = getEngineBootStamp();
            Regex regex = SessionLedger.HEX64;
            SessionDiskRequest sessionDiskRequest = new SessionDiskRequest(romProfile, deviceInfo, i, workerObservation, engineBootStamp, SessionLedger.currentBootStamp(), z, list, z2);
            DefaultScheduler defaultScheduler = Dispatchers.Default;
            DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
            ShellBroker$connect$3$2 shellBroker$connect$3$2 = new ShellBroker$connect$3$2((Object) this, (Object) sessionDiskRequest, continuation2, (byte) 2);
            romProfile2 = romProfile;
            c00931.L$0 = romProfile2;
            c00931.J$0 = j2;
            c00931.label = 1;
            objWithContext = DelayKt.withContext(defaultIoScheduler, shellBroker$connect$3$2, c00931);
            if (objWithContext == coroutineSingletons) {
                return coroutineSingletons;
            }
            j = j2;
        } else {
            if (i3 != 1) {
                Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = c00931.J$0;
            RomProfile romProfile3 = c00931.L$0;
            ResultKt.throwOnFailure(objWithContext);
            romProfile2 = romProfile3;
        }
        SessionDiskSnapshot sessionDiskSnapshot = (SessionDiskSnapshot) objWithContext;
        if (!isSupersededProfile(j, romProfile2.hash)) {
            publishDisk(sessionDiskSnapshot);
        }
        return sessionDiskSnapshot;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:106:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:108:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:111:0x023b  */
    /* JADX WARN: Code duplicated, block: B:112:0x023e  */
    /* JADX WARN: Code duplicated, block: B:113:0x0241  */
    /* JADX WARN: Code duplicated, block: B:132:0x026a  */
    /* JADX WARN: Code duplicated, block: B:134:0x0287  */
    /* JADX WARN: Code duplicated, block: B:136:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:138:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:141:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x009a  */
    /* JADX WARN: Code duplicated, block: B:28:0x009c  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:59:0x0105  */
    /* JADX WARN: Code duplicated, block: B:87:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:8:0x0026  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [boolean, int] */
    public final Object syncTimelineInternal(File file, SessionDiskSnapshot sessionDiskSnapshot, SessionProjection sessionProjection, ReconcileInput reconcileInput, DeviceInfo deviceInfo, boolean z, ContinuationImpl continuationImpl) throws Throwable {
        C00941 c00941;
        RomProfile romProfile;
        String str;
        ?? r2;
        boolean zRestoresOtaFor;
        boolean z2;
        CoroutineSingletons coroutineSingletons;
        Object objCreateFailure;
        String strName;
        int i;
        MainViewModel mainViewModel;
        File file2;
        CmtopusTimeline.Trigger trigger;
        SessionReceipt sessionReceipt;
        String str2;
        int i2;
        boolean z3;
        boolean z4;
        Continuation continuation;
        Object obj;
        List list;
        Object objWithContext;
        File file3 = file;
        SessionDiskSnapshot sessionDiskSnapshot2 = sessionDiskSnapshot;
        SessionProjection sessionProjection2 = sessionProjection;
        ReconcileInput reconcileInput2 = reconcileInput;
        DeviceInfo deviceInfo2 = deviceInfo;
        MainViewModel mainViewModel2 = this.timelineGateway.this$0;
        if (continuationImpl instanceof C00941) {
            c00941 = (C00941) continuationImpl;
            int i3 = c00941.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c00941.label = i3 - Integer.MIN_VALUE;
            } else {
                c00941 = new C00941(continuationImpl);
            }
        } else {
            c00941 = new C00941(continuationImpl);
        }
        C00941 c00942 = c00941;
        Object objWithContext2 = c00942.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = c00942.label;
        boolean z5 = false;
        if (i4 != 0) {
            if (i4 == 1) {
                boolean z6 = c00942.Z$1;
                int i5 = c00942.I$0;
                boolean z7 = c00942.Z$0;
                RomProfile romProfile2 = c00942.L$5;
                DeviceInfo deviceInfo3 = c00942.L$4;
                ReconcileInput reconcileInput3 = c00942.L$3;
                SessionProjection sessionProjection3 = c00942.L$2;
                SessionDiskSnapshot sessionDiskSnapshot3 = c00942.L$1;
                File file4 = c00942.L$0;
                ResultKt.throwOnFailure(objWithContext2);
                coroutineSingletons = coroutineSingletons2;
                sessionProjection2 = sessionProjection3;
                sessionDiskSnapshot2 = sessionDiskSnapshot3;
                zRestoresOtaFor = z6;
                file3 = file4;
                z2 = z7;
                romProfile = romProfile2;
                deviceInfo2 = deviceInfo3;
                reconcileInput2 = reconcileInput3;
                i = i5;
            } else {
                if (i4 != 2) {
                    Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                list = c00942.L$7;
                ResultKt.throwOnFailure(objWithContext2);
            }
            return list;
        }
        ResultKt.throwOnFailure(objWithContext2);
        romProfile = reconcileInput2.profile;
        if ((reconcileInput2.launching || reconcileInput2.busy) && sessionDiskSnapshot2.engineResume == EngineResume.STOP) {
            Regex regex = SessionLedger.HEX64;
            if (StringsKt.isBlank(SessionLedger.currentBootStamp()) && StringsKt.isBlank(getEngineBootStamp())) {
                str = null;
            } else {
                if (sessionDiskSnapshot2.engineResume.getSupportOnly()) {
                    strName = sessionDiskSnapshot2.engineResume.name();
                } else if (reconcileInput2.startupHydrated || StringsKt.isBlank(deviceInfo2.slot) || sessionProjection2.completionBoot != CompletionBoot.NeedsSupport) {
                    str = null;
                } else {
                    strName = "NEEDS_SUPPORT";
                }
                str = strName;
            }
        } else {
            if (sessionDiskSnapshot2.engineResume.getSupportOnly()) {
                strName = sessionDiskSnapshot2.engineResume.name();
            } else {
                if (reconcileInput2.startupHydrated) {
                }
                str = null;
            }
            str = strName;
        }
        if (sessionDiskSnapshot2.installCommitted) {
            r2 = 1;
        } else {
            if (romProfile.getSuperSync() && file3 != null) {
                try {
                    objCreateFailure = Boolean.valueOf(Files.isRegularFile(new File(file3, "done").toPath(), LinkOption.NOFOLLOW_LINKS));
                } catch (Throwable th) {
                    objCreateFailure = ResultKt.createFailure(th);
                }
                Object obj2 = Boolean.FALSE;
                if (objCreateFailure instanceof Result.Failure) {
                    objCreateFailure = obj2;
                }
                if (((Boolean) objCreateFailure).booleanValue() && sessionDiskSnapshot2.hasSuperSyncVerified) {
                    r2 = 1;
                }
            }
            r2 = 0;
        }
        zRestoresOtaFor = romProfile.restoresOtaFor(true);
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
        z2 = z;
        MainViewModel$updatePreloadSession$migrated$1 mainViewModel$updatePreloadSession$migrated$1 = new MainViewModel$updatePreloadSession$migrated$1(file3, r2, z2, str, zRestoresOtaFor, this, romProfile, deviceInfo2, reconcileInput2, null);
        c00942.L$0 = file3;
        c00942.L$1 = sessionDiskSnapshot2;
        c00942.L$2 = sessionProjection2;
        c00942.L$3 = reconcileInput2;
        c00942.L$4 = deviceInfo2;
        c00942.L$5 = romProfile;
        c00942.Z$0 = z2;
        c00942.I$0 = r2;
        c00942.Z$1 = zRestoresOtaFor;
        c00942.label = 1;
        objWithContext2 = DelayKt.withContext(defaultIoScheduler, mainViewModel$updatePreloadSession$migrated$1, c00942);
        coroutineSingletons = coroutineSingletons2;
        i = r2;
        if (objWithContext2 != coroutineSingletons) {
        }
        return coroutineSingletons;
        List list2 = (List) objWithContext2;
        if (list2.isEmpty()) {
            return EmptyList.INSTANCE;
        }
        if (list2.contains("TARGET_FINGERPRINT_SEEN")) {
            int i6 = PostbootCompletionReceiver.$r8$clinit;
            mainViewModel = mainViewModel2;
            Application application = mainViewModel.app;
            application.getClass();
            try {
                new File(application.createDeviceProtectedStorageContext().getNoBackupFilesDir(), "postboot-watch-ue.json").delete();
            } catch (Throwable th2) {
                ResultKt.createFailure(th2);
            }
            trigger = CmtopusTimeline.Trigger.FingerprintSeen;
            file2 = file3;
            coroutineSingletons = coroutineSingletons;
        } else if (list2.isEmpty()) {
            mainViewModel = mainViewModel2;
            file2 = file3;
            coroutineSingletons = coroutineSingletons;
            if (list2.contains("COMPLETED")) {
                if (!z2 && !romProfile.getSuperSync() && sessionProjection2.completionBoot != CompletionBoot.BootedTarget) {
                    sessionReceipt = sessionDiskSnapshot2.receipt;
                    if (sessionReceipt != null || (str2 = sessionReceipt.sourceFingerprint) == null) {
                        str2 = sessionDiskSnapshot2.probeSourceFingerprint;
                        if (StringsKt.isBlank(str2)) {
                            str2 = null;
                        }
                        if (str2 == null) {
                            str2 = deviceInfo2.fingerprint;
                        }
                    } else {
                        if (StringsKt.isBlank(str2)) {
                            str2 = null;
                        }
                        if (str2 == null) {
                            str2 = sessionDiskSnapshot2.probeSourceFingerprint;
                            if (StringsKt.isBlank(str2)) {
                                str2 = null;
                            }
                            if (str2 == null) {
                                str2 = deviceInfo2.fingerprint;
                            }
                        }
                    }
                    String str3 = str2;
                    String name = file2.getName();
                    name.getClass();
                    this.armedPostbootWatchJobId = name;
                    String name2 = file2.getName();
                    name2.getClass();
                    String str4 = romProfile.id;
                    String str5 = sessionProjection2.targetFingerprint;
                    String str6 = romProfile.targetVersion;
                    int i7 = sessionDiskSnapshot2.writtenBootCount;
                    String str7 = reconcileInput2.installationHash;
                    str4.getClass();
                    str3.getClass();
                    str6.getClass();
                    str7.getClass();
                    int i8 = PostbootCompletionReceiver.$r8$clinit;
                    BundleKt.armKeepPostbootWatch(mainViewModel.app, name2, str4, str3, str5, str6, i7, str7);
                }
                if (z2) {
                    trigger = CmtopusTimeline.Trigger.Committed;
                } else {
                    trigger = CmtopusTimeline.Trigger.RebootRequested;
                }
            } else {
                trigger = null;
            }
        } else {
            mainViewModel = mainViewModel2;
            Iterator it = list2.iterator();
            while (true) {
                if (it.hasNext()) {
                    Iterator it2 = it;
                    file2 = file3;
                    coroutineSingletons = coroutineSingletons;
                    if (ArraysKt.toSet(new String[]{"ENGINE_FAILED", "ADMIN_SUPPORT_REQUIRED", "ROOT_CLEANUP_FAILED"}).contains((String) it.next())) {
                        trigger = CmtopusTimeline.Trigger.Failure;
                    } else {
                        it = it2;
                        file3 = file2;
                        coroutineSingletons = coroutineSingletons;
                    }
                } else {
                    mainViewModel = mainViewModel2;
                    file2 = file3;
                    coroutineSingletons = coroutineSingletons;
                    if (list2.contains("COMPLETED")) {
                        if (!z2) {
                            sessionReceipt = sessionDiskSnapshot2.receipt;
                            if (sessionReceipt != null) {
                                str2 = sessionDiskSnapshot2.probeSourceFingerprint;
                                if (StringsKt.isBlank(str2)) {
                                    str2 = null;
                                }
                                if (str2 == null) {
                                    str2 = deviceInfo2.fingerprint;
                                }
                            } else {
                                str2 = sessionDiskSnapshot2.probeSourceFingerprint;
                                if (StringsKt.isBlank(str2)) {
                                    str2 = null;
                                }
                                if (str2 == null) {
                                    str2 = deviceInfo2.fingerprint;
                                }
                            }
                            String str8 = str2;
                            String name3 = file2.getName();
                            name3.getClass();
                            this.armedPostbootWatchJobId = name3;
                            String name4 = file2.getName();
                            name4.getClass();
                            String str9 = romProfile.id;
                            String str10 = sessionProjection2.targetFingerprint;
                            String str11 = romProfile.targetVersion;
                            int i9 = sessionDiskSnapshot2.writtenBootCount;
                            String str12 = reconcileInput2.installationHash;
                            str9.getClass();
                            str8.getClass();
                            str11.getClass();
                            str12.getClass();
                            int i10 = PostbootCompletionReceiver.$r8$clinit;
                            BundleKt.armKeepPostbootWatch(mainViewModel.app, name4, str9, str8, str10, str11, i9, str12);
                        }
                        if (z2) {
                            trigger = CmtopusTimeline.Trigger.Committed;
                        } else {
                            trigger = CmtopusTimeline.Trigger.RebootRequested;
                        }
                    } else {
                        trigger = null;
                    }
                }
            }
        }
        if (trigger == null) {
            return list2;
        }
        List list3 = CmtopusTimeline.EVENT_NAMES;
        int iOrdinal = trigger.ordinal();
        if (iOrdinal != 0) {
            z3 = true;
            i2 = 2;
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    z5 = z2;
                } else if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                        return null;
                    }
                } else if (!z2) {
                }
            }
            if (z5) {
                return list2;
            }
            z4 = reconcileInput2.awaitTimelineUpload;
            continuation = null;
            c00942.L$0 = null;
            c00942.L$1 = null;
            c00942.L$2 = null;
            c00942.L$3 = null;
            c00942.L$4 = null;
            c00942.L$5 = null;
            c00942.L$7 = list2;
            c00942.Z$0 = z2;
            c00942.I$0 = i;
            c00942.Z$1 = zRestoresOtaFor;
            c00942.label = i2;
            obj = Unit.INSTANCE;
            if (z4) {
                DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                objWithContext = DelayKt.withContext(DefaultIoScheduler.INSTANCE, new MainViewModel$jobReconciler$2$uploadTimeline$2(mainViewModel, file2, trigger, continuation, (byte) 0), c00942);
                if (objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED) {
                    obj = objWithContext;
                }
                if (obj != coroutineSingletons) {
                    list = list2;
                    return list;
                }
                return coroutineSingletons;
            }
            CloseableCoroutineScope viewModelScope = ViewModelKt.getViewModelScope(mainViewModel);
            DefaultScheduler defaultScheduler3 = Dispatchers.Default;
            DelayKt.launch$default(viewModelScope, DefaultIoScheduler.INSTANCE, new MainViewModel$jobReconciler$2$uploadTimeline$2(mainViewModel, file2, trigger, continuation, (byte) 1), i2);
            if (obj != coroutineSingletons) {
                list = list2;
                return list;
            }
            return coroutineSingletons;
        }
        i2 = 2;
        z3 = true;
        z5 = z3;
        if (z5) {
            return list2;
        }
        z4 = reconcileInput2.awaitTimelineUpload;
        continuation = null;
        c00942.L$0 = null;
        c00942.L$1 = null;
        c00942.L$2 = null;
        c00942.L$3 = null;
        c00942.L$4 = null;
        c00942.L$5 = null;
        c00942.L$7 = list2;
        c00942.Z$0 = z2;
        c00942.I$0 = i;
        c00942.Z$1 = zRestoresOtaFor;
        c00942.label = i2;
        obj = Unit.INSTANCE;
        if (z4) {
            DefaultScheduler defaultScheduler4 = Dispatchers.Default;
            objWithContext = DelayKt.withContext(DefaultIoScheduler.INSTANCE, new MainViewModel$jobReconciler$2$uploadTimeline$2(mainViewModel, file2, trigger, continuation, (byte) 0), c00942);
            if (objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED) {
                obj = objWithContext;
            }
            if (obj != coroutineSingletons) {
                list = list2;
                return list;
            }
            return coroutineSingletons;
        }
        CloseableCoroutineScope viewModelScope2 = ViewModelKt.getViewModelScope(mainViewModel);
        DefaultScheduler defaultScheduler5 = Dispatchers.Default;
        DelayKt.launch$default(viewModelScope2, DefaultIoScheduler.INSTANCE, new MainViewModel$jobReconciler$2$uploadTimeline$2(mainViewModel, file2, trigger, continuation, (byte) 1), i2);
        if (obj != coroutineSingletons) {
            list = list2;
            return list;
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object syncTimelineNow(File file, ReconcileInput reconcileInput, ContinuationImpl continuationImpl) {
        C00951 c00951;
        Object objWithContext;
        RomProfile romProfile;
        DeviceInfo deviceInfo;
        long j;
        File file2;
        ReconcileInput reconcileInput2;
        long j2;
        Boolean boolResolveRefreshedWipePolicy;
        boolean zBooleanValue;
        JobReconciler jobReconciler = this;
        if (continuationImpl instanceof C00951) {
            c00951 = (C00951) continuationImpl;
            int i = c00951.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00951.label = i - Integer.MIN_VALUE;
            } else {
                c00951 = jobReconciler.new C00951(continuationImpl);
            }
        } else {
            c00951 = jobReconciler.new C00951(continuationImpl);
        }
        C00951 c00952 = c00951;
        Object obj = c00952.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = c00952.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            long j3 = jobReconciler.profileEpoch.get();
            RomProfile romProfile2 = reconcileInput.profile;
            DeviceInfo deviceInfo2 = reconcileInput.device;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            DefaultScheduler defaultScheduler = Dispatchers.Default;
            DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
            MainActivityKt$App$2$1 mainActivityKt$App$2$1 = new MainActivityKt$App$2$1((Object) this, (Object) romProfile2, (Object) deviceInfo2, (Object) reconcileInput, (Continuation) null, (byte) 12);
            jobReconciler = this;
            c00952.L$0 = file;
            c00952.L$1 = reconcileInput;
            c00952.L$2 = romProfile2;
            c00952.L$3 = deviceInfo2;
            c00952.J$0 = j3;
            c00952.J$1 = jElapsedRealtime;
            c00952.label = 1;
            objWithContext = DelayKt.withContext(defaultIoScheduler, mainActivityKt$App$2$1, c00952);
            if (objWithContext != coroutineSingletons) {
                romProfile = romProfile2;
                deviceInfo = deviceInfo2;
                j = j3;
                file2 = file;
                reconcileInput2 = reconcileInput;
                j2 = jElapsedRealtime;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        long j4 = c00952.J$1;
        long j5 = c00952.J$0;
        DeviceInfo deviceInfo3 = c00952.L$3;
        RomProfile romProfile3 = c00952.L$2;
        ReconcileInput reconcileInput3 = c00952.L$1;
        file2 = c00952.L$0;
        ResultKt.throwOnFailure(obj);
        deviceInfo = deviceInfo3;
        romProfile = romProfile3;
        j = j5;
        j2 = j4;
        objWithContext = obj;
        reconcileInput2 = reconcileInput3;
        SessionDiskSnapshot sessionDiskSnapshot = (SessionDiskSnapshot) objWithContext;
        if (!jobReconciler.isSupersededProfile(j, romProfile.hash)) {
            jobReconciler.publishDisk(sessionDiskSnapshot);
        }
        if (!reconcileInput2.cmtopus) {
            return EmptyList.INSTANCE;
        }
        SessionLiveState liveState = jobReconciler.toLiveState(reconcileInput2, deviceInfo, j2, sessionDiskSnapshot);
        jobReconciler.sessionStateStore.getClass();
        SessionProjection sessionProjectionProject = SessionStateStore.project(sessionDiskSnapshot, liveState);
        if (romProfile.getModern()) {
            String str = romProfile.hash;
            String name = file2.getName();
            name.getClass();
            boolResolveRefreshedWipePolicy = Trace.resolveRefreshedWipePolicy(str, str, name, file2.getName(), romProfile.wipeData, romProfile.optionalWipe, sessionDiskSnapshot.jobPolicyText);
        } else {
            boolResolveRefreshedWipePolicy = null;
        }
        SessionReceipt sessionReceipt = sessionDiskSnapshot.receipt;
        if (sessionReceipt != null) {
            zBooleanValue = sessionReceipt.wipeData;
        } else {
            boolean z = romProfile.wipeData;
            boolean z2 = romProfile.optionalWipe;
            zBooleanValue = boolResolveRefreshedWipePolicy != null ? boolResolveRefreshedWipePolicy.booleanValue() : reconcileInput2.selectedWipe;
            if (!z2) {
                zBooleanValue = z;
            }
        }
        boolean z3 = zBooleanValue;
        c00952.L$0 = null;
        c00952.L$1 = null;
        c00952.L$2 = null;
        c00952.L$3 = null;
        c00952.J$0 = j;
        c00952.J$1 = j2;
        c00952.label = 2;
        Object objSyncTimelineInternal = syncTimelineInternal(file2, sessionDiskSnapshot, sessionProjectionProject, reconcileInput2, deviceInfo, z3, c00952);
        return objSyncTimelineInternal == coroutineSingletons ? coroutineSingletons : objSyncTimelineInternal;
    }

    public final SessionLiveState toLiveState(ReconcileInput reconcileInput, DeviceInfo deviceInfo, long j, SessionDiskSnapshot sessionDiskSnapshot) {
        RomProfile romProfile = reconcileInput.profile;
        List list = reconcileInput.profiles;
        int i = reconcileInput.bootCount;
        boolean z = reconcileInput.ueChannel;
        List list2 = reconcileInput.ueKernelRoots;
        boolean z2 = reconcileInput.vivoLiveFullRoot;
        String str = reconcileInput.selectedVivoTargetOem;
        JSONObject jSONObject = reconcileInput.simPostboot;
        boolean z3 = reconcileInput.runtimeRecoverySuccess;
        boolean z4 = reconcileInput.sessionSourceChanged;
        boolean z5 = reconcileInput.simLockRomAllowed;
        boolean z6 = reconcileInput.rescueEnabled;
        int i2 = reconcileInput.sessionSchema;
        boolean z7 = reconcileInput.checksBusy;
        boolean z8 = reconcileInput.allChecksOk;
        ServiceReceipt serviceReceipt = sessionDiskSnapshot.serviceReceipt;
        return new SessionLiveState(romProfile, list, deviceInfo, i, j, z, list2, z2, str, jSONObject, z3, z4, z5, z6, i2, z7, z8, serviceReceipt != null ? serviceReceipt.state : Access.None, reconcileInput.busy, reconcileInput.operationBusy, reconcileInput.connectionBusy, reconcileInput.rootBusy, reconcileInput.rootProbed, reconcileInput.activationBusy, reconcileInput.activationPolling, reconcileInput.downloadPending, reconcileInput.downloadServiceRunning, reconcileInput.updateDownloading, reconcileInput.appUpdateRunning, reconcileInput.apkInstallerRunning, getWorkerObservation(), reconcileInput.preservationPrepared, null, null, null, false);
    }

    public final void updateWorkerObservation(WorkerObservation workerObservation) {
        MutableSnapshot mutableSnapshotTakeNestedMutableSnapshot;
        if (getWorkerObservation() != workerObservation) {
            Snapshot snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
            MutableSnapshot mutableSnapshot = snapshotCurrentSnapshot instanceof MutableSnapshot ? (MutableSnapshot) snapshotCurrentSnapshot : null;
            if (mutableSnapshot == null || (mutableSnapshotTakeNestedMutableSnapshot = mutableSnapshot.takeNestedMutableSnapshot(null, null)) == null) {
                Util$$ExternalSyntheticLambda2.m$1("Cannot create a mutable snapshot of an read-only snapshot");
                return;
            }
            try {
                Snapshot snapshotMakeCurrent = mutableSnapshotTakeNestedMutableSnapshot.makeCurrent();
                try {
                    setWorkerObservation(workerObservation);
                    Snapshot.restoreCurrent(snapshotMakeCurrent);
                    mutableSnapshotTakeNestedMutableSnapshot.apply().check();
                    mutableSnapshotTakeNestedMutableSnapshot.dispose();
                } catch (Throwable th) {
                    Snapshot.restoreCurrent(snapshotMakeCurrent);
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    mutableSnapshotTakeNestedMutableSnapshot.dispose();
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.xuannguyen.cmtoppo.core.JobReconciler$reconcile$9, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class AnonymousClass9 extends SuspendLambda implements Function2 {
        public final /* synthetic */ Object $disk;
        public final /* synthetic */ Object $input;
        public final /* synthetic */ Object $j;
        public final /* synthetic */ Object $profile;
        public final /* synthetic */ Object $projection;
        public final /* synthetic */ byte $r8$classId = 0;
        public final /* synthetic */ Object $rereadAfterHygiene;
        public /* synthetic */ Object L$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass9(String str, RemoteLabState remoteLabState, Function0 function0, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, Continuation continuation) {
            super(2, continuation);
            this.L$0 = str;
            this.$profile = remoteLabState;
            this.$j = function0;
            this.$input = mutableState;
            this.$projection = mutableState2;
            this.$disk = mutableState3;
            this.$rereadAfterHygiene = mutableState4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            byte b = this.$r8$classId;
            Object obj2 = this.$rereadAfterHygiene;
            Object obj3 = this.$disk;
            Object obj4 = this.$projection;
            Object obj5 = this.$input;
            Object obj6 = this.$j;
            Object obj7 = this.$profile;
            switch (b) {
                case ShellDaemon.$stable /* 0 */:
                    AnonymousClass9 anonymousClass9 = new AnonymousClass9((RomProfile) obj7, (File) obj6, (ReconcileInput) obj5, (Ref$ObjectRef) obj4, (Ref$ObjectRef) obj3, (Ref$BooleanRef) obj2, continuation);
                    anonymousClass9.L$0 = obj;
                    return anonymousClass9;
                default:
                    return new AnonymousClass9((String) this.L$0, (RemoteLabState) obj7, (Function0) obj6, (MutableState) obj5, (MutableState) obj4, (MutableState) obj3, (MutableState) obj2, continuation);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) throws Throwable {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            CoroutineScope coroutineScope = (CoroutineScope) obj;
            Continuation continuation = (Continuation) obj2;
            switch (b) {
                case ShellDaemon.$stable /* 0 */:
                    ((AnonymousClass9) create(coroutineScope, continuation)).invokeSuspend(unit);
                    break;
                default:
                    ((AnonymousClass9) create(coroutineScope, continuation)).invokeSuspend(unit);
                    break;
            }
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objCreateFailure;
            boolean z;
            String strNormalizeCode;
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            Object obj2 = this.$rereadAfterHygiene;
            Object obj3 = this.$disk;
            Object obj4 = this.$projection;
            Object obj5 = this.$input;
            Object obj6 = this.$profile;
            Object obj7 = this.$j;
            switch (b) {
                case ShellDaemon.$stable /* 0 */:
                    File file = (File) obj7;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    ResultKt.throwOnFailure(obj);
                    RomProfile romProfile = (RomProfile) obj6;
                    if (!romProfile.getKeepLab()) {
                        FilesKt.deleteRecursively(new File(file, "images"));
                    }
                    if (romProfile.isVivo()) {
                        VivoNvBackup vivoNvBackup = VivoNvBackup.INSTANCE;
                        VivoNvBackup.purgeRestoredStaging(file);
                    }
                    if (((ReconcileInput) obj5).ueChannel && romProfile.getUsesUeFlowUi() && ((SessionProjection) ((Ref$ObjectRef) obj4).element).completionBoot == CompletionBoot.BootedTarget && !((SessionDiskSnapshot) ((Ref$ObjectRef) obj3).element).fingerprintSeen) {
                        try {
                            file.getClass();
                            File file2 = new File(file, "target-fingerprint.seen");
                            if (Files.notExists(file2.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                                SimUpgrade simUpgrade = JobStore.Companion;
                                SimUpgrade.atomic(file2, String.valueOf(System.currentTimeMillis()));
                                z = true;
                            } else {
                                z = false;
                            }
                            objCreateFailure = Boolean.valueOf(z);
                        } catch (Throwable th) {
                            objCreateFailure = ResultKt.createFailure(th);
                        }
                        if (!(objCreateFailure instanceof Result.Failure)) {
                            ((Ref$BooleanRef) obj2).element = true;
                        }
                    }
                    break;
                default:
                    Function0 function0 = (Function0) obj7;
                    CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    ResultKt.throwOnFailure(obj);
                    String str = (String) this.L$0;
                    if (str != null) {
                        Regex regex = RemoteLabProtocol.DEEP_LINK_CODE_REGEX;
                        strNormalizeCode = RemoteLabProtocol.normalizeCode(str);
                    } else {
                        strNormalizeCode = null;
                    }
                    if (strNormalizeCode != null && !((RemoteLabState) obj6).getActive()) {
                        MediaType mediaType = RemoteLabService.JSON_MEDIA;
                        RemoteLabUiKt.clearError$app();
                        ((MutableState) obj5).setValue(strNormalizeCode);
                        ((MutableState) obj4).setValue(null);
                        Boolean bool = Boolean.FALSE;
                        ((MutableState) obj3).setValue(bool);
                        ((MutableState) obj2).setValue(bool);
                        function0.invoke();
                    } else if (str != null) {
                        function0.invoke();
                    }
                    break;
            }
            return unit;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass9(RomProfile romProfile, File file, ReconcileInput reconcileInput, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, Ref$BooleanRef ref$BooleanRef, Continuation continuation) {
            super(2, continuation);
            this.$profile = romProfile;
            this.$j = file;
            this.$input = reconcileInput;
            this.$projection = ref$ObjectRef;
            this.$disk = ref$ObjectRef2;
            this.$rereadAfterHygiene = ref$BooleanRef;
        }
    }
}
