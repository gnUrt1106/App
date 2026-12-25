package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import androidx.tracing.Trace;
import com.xuannguyen.cmtoppo.Check;
import com.xuannguyen.cmtoppo.CheckKind;
import com.xuannguyen.cmtoppo.CompletionBoot;
import com.xuannguyen.cmtoppo.DeviceInfo;
import com.xuannguyen.cmtoppo.DeviceKt;
import com.xuannguyen.cmtoppo.ErrorKind;
import com.xuannguyen.cmtoppo.Screen;
import com.xuannguyen.cmtoppo.core.DeviceIdentityResolver;
import com.xuannguyen.cmtoppo.core.EngineResume;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.RomProfileKt;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.UeKernelMismatch;
import com.xuannguyen.cmtoppo.core.UeKernelMismatchKind;
import com.xuannguyen.cmtoppo.core.WorkerObservation;
import com.xuannguyen.cmtoppo.download.DownloadState;
import com.xuannguyen.cmtoppo.service.AppUpdate;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda149 implements Function1 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Journey f$1;
    public /* synthetic */ Function1 f$10;
    public /* synthetic */ Function3 f$11;
    public /* synthetic */ MutableState f$12;
    public /* synthetic */ ParcelableSnapshotMutableLongState f$13;
    public /* synthetic */ Function1 f$14;
    public /* synthetic */ Function1 f$15;
    public /* synthetic */ RepairStepSlice f$16;
    public /* synthetic */ boolean f$17;
    public /* synthetic */ Function1 f$18;
    public /* synthetic */ Function1 f$19;
    public /* synthetic */ WorkflowState f$2;
    public /* synthetic */ Function1 f$20;
    public /* synthetic */ ComposableLambdaImpl f$21;
    public /* synthetic */ Cta f$22;
    public /* synthetic */ DownloadStepSlice f$23;
    public /* synthetic */ int f$24;
    public /* synthetic */ Function1 f$26;
    public /* synthetic */ ParcelableSnapshotMutableIntState f$27;
    public /* synthetic */ MutableState f$28;
    public /* synthetic */ ChooseStepSlice f$29;
    public /* synthetic */ Function1 f$30;
    public /* synthetic */ boolean f$31;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ ElapsedTimerSlice f$6;
    public /* synthetic */ FlashStepSlice f$7;
    public /* synthetic */ boolean f$8;
    public /* synthetic */ boolean f$9;

    /* JADX WARN: Code duplicated, block: B:112:0x032c  */
    /* JADX WARN: Code duplicated, block: B:117:0x035c A[PHI: r1 r41 r47 r48 r49
      0x035c: PHI (r1v12 kotlin.jvm.functions.Function1) = (r1v5 kotlin.jvm.functions.Function1), (r1v5 kotlin.jvm.functions.Function1), (r1v14 kotlin.jvm.functions.Function1) binds: [B:119:0x036f, B:121:0x0375, B:116:0x0335] A[DONT_GENERATE, DONT_INLINE]
      0x035c: PHI (r41v3 java.lang.String) = (r41v1 java.lang.String), (r41v1 java.lang.String), (r41v4 java.lang.String) binds: [B:119:0x036f, B:121:0x0375, B:116:0x0335] A[DONT_GENERATE, DONT_INLINE]
      0x035c: PHI (r47v2 boolean) = (r47v0 boolean), (r47v0 boolean), (r47v3 boolean) binds: [B:119:0x036f, B:121:0x0375, B:116:0x0335] A[DONT_GENERATE, DONT_INLINE]
      0x035c: PHI (r48v4 kotlin.jvm.functions.Function1) = (r48v2 kotlin.jvm.functions.Function1), (r48v2 kotlin.jvm.functions.Function1), (r48v5 kotlin.jvm.functions.Function1) binds: [B:119:0x036f, B:121:0x0375, B:116:0x0335] A[DONT_GENERATE, DONT_INLINE]
      0x035c: PHI (r49v2 java.lang.String) = (r49v0 java.lang.String), (r49v0 java.lang.String), (r49v3 java.lang.String) binds: [B:119:0x036f, B:121:0x0375, B:116:0x0335] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:118:0x0365  */
    /* JADX WARN: Code duplicated, block: B:120:0x0371  */
    /* JADX WARN: Code duplicated, block: B:125:0x03a6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:129:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:131:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:140:0x0419 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:144:0x0444 A[PHI: r4 r5 r33
      0x0444: PHI (r4v58 kotlin.jvm.functions.Function3) = 
      (r4v14 kotlin.jvm.functions.Function3)
      (r4v14 kotlin.jvm.functions.Function3)
      (r4v14 kotlin.jvm.functions.Function3)
      (r4v14 kotlin.jvm.functions.Function3)
      (r4v14 kotlin.jvm.functions.Function3)
      (r4v14 kotlin.jvm.functions.Function3)
      (r4v14 kotlin.jvm.functions.Function3)
      (r4v14 kotlin.jvm.functions.Function3)
      (r4v59 kotlin.jvm.functions.Function3)
     binds: [B:147:0x044f, B:149:0x0453, B:151:0x045f, B:161:0x0477, B:163:0x047d, B:165:0x0483, B:159:0x0473, B:155:0x0469, B:143:0x0421] A[DONT_GENERATE, DONT_INLINE]
      0x0444: PHI (r5v42 kotlin.jvm.functions.Function1) = 
      (r5v6 kotlin.jvm.functions.Function1)
      (r5v6 kotlin.jvm.functions.Function1)
      (r5v6 kotlin.jvm.functions.Function1)
      (r5v6 kotlin.jvm.functions.Function1)
      (r5v6 kotlin.jvm.functions.Function1)
      (r5v6 kotlin.jvm.functions.Function1)
      (r5v6 kotlin.jvm.functions.Function1)
      (r5v6 kotlin.jvm.functions.Function1)
      (r5v44 kotlin.jvm.functions.Function1)
     binds: [B:147:0x044f, B:149:0x0453, B:151:0x045f, B:161:0x0477, B:163:0x047d, B:165:0x0483, B:159:0x0473, B:155:0x0469, B:143:0x0421] A[DONT_GENERATE, DONT_INLINE]
      0x0444: PHI (r33v4 boolean) = 
      (r33v1 boolean)
      (r33v1 boolean)
      (r33v1 boolean)
      (r33v1 boolean)
      (r33v1 boolean)
      (r33v1 boolean)
      (r33v1 boolean)
      (r33v1 boolean)
      (r33v5 boolean)
     binds: [B:147:0x044f, B:149:0x0453, B:151:0x045f, B:161:0x0477, B:163:0x047d, B:165:0x0483, B:159:0x0473, B:155:0x0469, B:143:0x0421] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:146:0x0449  */
    /* JADX WARN: Code duplicated, block: B:148:0x0451  */
    /* JADX WARN: Code duplicated, block: B:173:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:175:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:177:0x04de  */
    /* JADX WARN: Code duplicated, block: B:183:0x050a  */
    /* JADX WARN: Code duplicated, block: B:186:0x052a  */
    /* JADX WARN: Code duplicated, block: B:189:0x054c  */
    /* JADX WARN: Code duplicated, block: B:191:0x0569  */
    /* JADX WARN: Code duplicated, block: B:196:0x0592  */
    /* JADX WARN: Code duplicated, block: B:199:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:202:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:204:0x05db  */
    /* JADX WARN: Code duplicated, block: B:206:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:207:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:209:0x0603  */
    /* JADX WARN: Code duplicated, block: B:212:0x0626  */
    /* JADX WARN: Code duplicated, block: B:214:0x062a  */
    /* JADX WARN: Code duplicated, block: B:222:0x066d  */
    /* JADX WARN: Code duplicated, block: B:225:0x0679  */
    /* JADX WARN: Code duplicated, block: B:227:0x067c  */
    /* JADX WARN: Code duplicated, block: B:229:0x0680  */
    /* JADX WARN: Code duplicated, block: B:231:0x0683  */
    /* JADX WARN: Code duplicated, block: B:233:0x0686 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:234:0x0688  */
    /* JADX WARN: Code duplicated, block: B:235:0x0691  */
    /* JADX WARN: Code duplicated, block: B:237:0x0695  */
    /* JADX WARN: Code duplicated, block: B:238:0x0697  */
    /* JADX WARN: Code duplicated, block: B:240:0x06a1  */
    /* JADX WARN: Code duplicated, block: B:241:0x06a3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:244:0x06c4  */
    /* JADX WARN: Code duplicated, block: B:246:0x06de A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:250:0x071d  */
    /* JADX WARN: Code duplicated, block: B:252:0x0725  */
    /* JADX WARN: Code duplicated, block: B:253:0x0746  */
    /* JADX WARN: Code duplicated, block: B:255:0x074e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:260:0x078c  */
    /* JADX WARN: Code duplicated, block: B:261:0x07a9  */
    /* JADX WARN: Code duplicated, block: B:263:0x07b3  */
    /* JADX WARN: Code duplicated, block: B:266:0x07e1  */
    /* JADX WARN: Code duplicated, block: B:271:0x0809  */
    /* JADX WARN: Code duplicated, block: B:274:0x082a  */
    /* JADX WARN: Code duplicated, block: B:275:0x0859  */
    /* JADX WARN: Code duplicated, block: B:277:0x085e  */
    /* JADX WARN: Code duplicated, block: B:281:0x0868  */
    /* JADX WARN: Code duplicated, block: B:284:0x08ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:285:0x08ae  */
    /* JADX WARN: Code duplicated, block: B:287:0x08cc  */
    /* JADX WARN: Code duplicated, block: B:290:0x08f7  */
    /* JADX WARN: Code duplicated, block: B:291:0x0918  */
    /* JADX WARN: Code duplicated, block: B:293:0x0949  */
    /* JADX WARN: Code duplicated, block: B:296:0x096d  */
    /* JADX WARN: Code duplicated, block: B:299:0x097c  */
    /* JADX WARN: Code duplicated, block: B:300:0x097e  */
    /* JADX WARN: Code duplicated, block: B:302:0x0985  */
    /* JADX WARN: Code duplicated, block: B:311:0x09b6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:319:0x097c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:320:0x0991 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:324:0x0983 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0260  */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v17, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v30 */
    /* JADX WARN: Type inference failed for: r15v31, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r15v32 */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z;
        ElapsedTimerSlice elapsedTimerSlice;
        byte b;
        byte b2;
        byte b3;
        Function1 function1;
        AppUpdate appUpdate;
        byte b4;
        byte b5;
        Journey journey;
        Function1 function2;
        ElapsedTimerSlice elapsedTimerSlice2;
        boolean zShouldShowUnifiedUeRepairCenter;
        boolean z2;
        boolean z3;
        Function1 function3;
        String str;
        Function1 function4;
        String str2;
        RepairStepSlice repairStepSlice;
        boolean z4;
        boolean z5;
        Function3 function5;
        Function1 function6;
        Screen screen;
        byte b6;
        boolean z6;
        DownloadState downloadState;
        ErrorKind errorKind;
        int iOrdinal;
        ?? r15;
        int i;
        ArrayList arrayListPlus;
        int size;
        int i2;
        Check check;
        int i3;
        ?? r16;
        ArrayList arrayList;
        boolean z7 = this.f$0;
        Journey journey2 = this.f$1;
        WorkflowState workflowState = this.f$2;
        boolean z8 = this.f$5;
        ElapsedTimerSlice elapsedTimerSlice3 = this.f$6;
        FlashStepSlice flashStepSlice = this.f$7;
        boolean z9 = this.f$8;
        boolean z10 = this.f$9;
        Function1 function7 = this.f$10;
        Function3 function8 = this.f$11;
        MutableState mutableState = this.f$12;
        ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState = this.f$13;
        Function1 function9 = this.f$14;
        Function1 function10 = this.f$15;
        RepairStepSlice repairStepSlice2 = this.f$16;
        boolean z11 = this.f$17;
        Function1 function11 = this.f$18;
        Function1 function12 = this.f$19;
        Function1 function13 = this.f$20;
        Cta cta = this.f$22;
        DownloadStepSlice downloadStepSlice = this.f$23;
        int i4 = this.f$24;
        Function1 function14 = this.f$26;
        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = this.f$27;
        MutableState mutableState2 = this.f$28;
        ChooseStepSlice chooseStepSlice = this.f$29;
        Function1 function15 = this.f$30;
        boolean z12 = this.f$31;
        LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) obj;
        lazyListIntervalContent.getClass();
        if (!z7 || journey2 != Journey.Connection) {
            WorkflowUiKt$$ExternalSyntheticLambda68 workflowUiKt$$ExternalSyntheticLambda68 = new WorkflowUiKt$$ExternalSyntheticLambda68((byte) 4);
            workflowUiKt$$ExternalSyntheticLambda68.f$3 = journey2;
            workflowUiKt$$ExternalSyntheticLambda68.f$1 = z9;
            workflowUiKt$$ExternalSyntheticLambda68.f$2 = z10;
            workflowUiKt$$ExternalSyntheticLambda68.f$0 = workflowState;
            VarHandle.storeStoreFence();
            WorkflowUiKt.card(lazyListIntervalContent, "intro", new ComposableLambdaImpl(1905754158, workflowUiKt$$ExternalSyntheticLambda68, true));
        }
        EngineResume engineResume = workflowState.engineResume;
        boolean z13 = workflowState.wipeAccepted;
        ErrorKind errorKind2 = workflowState.errorKind;
        Screen screen2 = workflowState.screen;
        WorkerObservation workerObservation = workflowState.workerObservation;
        boolean z14 = workflowState.supported;
        boolean z15 = workflowState.updateInstalling;
        boolean z16 = workflowState.updateDownloading;
        AppUpdate appUpdate2 = workflowState.appUpdate;
        boolean z17 = workflowState.wipe;
        boolean z18 = workflowState.rootBusy;
        String str3 = workflowState.connectionError;
        DeviceInfo deviceInfo = workflowState.device;
        RomProfile romProfile = workflowState.profile;
        String str4 = workflowState.error;
        if (engineResume == EngineResume.CANCELLED) {
            WorkflowUiKt.card(lazyListIntervalContent, "engine_cancelled", KitKt.lambda$120491159);
        }
        if (z8) {
            WorkflowUiKt$$ExternalSyntheticLambda177 workflowUiKt$$ExternalSyntheticLambda177 = new WorkflowUiKt$$ExternalSyntheticLambda177((byte) 6);
            workflowUiKt$$ExternalSyntheticLambda177.f$1 = workflowState;
            workflowUiKt$$ExternalSyntheticLambda177.f$3 = function7;
            workflowUiKt$$ExternalSyntheticLambda177.f$2 = function8;
            VarHandle.storeStoreFence();
            WorkflowUiKt.card(lazyListIntervalContent, "reboot_guide", new ComposableLambdaImpl(-542928043, workflowUiKt$$ExternalSyntheticLambda177, true));
        }
        UeKernelMismatch ueKernelMismatch = workflowState.ueKernelMismatch;
        boolean z19 = (ueKernelMismatch != null ? ueKernelMismatch.kind : null) == UeKernelMismatchKind.OLDER_NEEDS_OTA;
        if (z19) {
            z = z19;
            elapsedTimerSlice = elapsedTimerSlice3;
            b = 16;
            b2 = 10;
            b3 = 0;
        } else {
            Regex regex = DeviceKt.PARTITION_DATE_REGEX;
            deviceInfo.getClass();
            Regex regex2 = DeviceIdentityResolver.GETPROP_LINE_REGEX;
            b = 16;
            b2 = 10;
            b3 = 0;
            z = z19;
            if (DeviceIdentityResolver.needsCnBaselineUpdate("oppo_pad_mini", deviceInfo.projectId, deviceInfo.fingerprint, deviceInfo.region, deviceInfo.version, deviceInfo.kernel)) {
                String str5 = deviceInfo.version;
                str5.getClass();
                MatcherMatchResult matcherMatchResultFind$default = Regex.find$default(RomProfileKt.FIRMWARE_VERSION_REGEX, str5);
                if (matcherMatchResultFind$default != null) {
                    List listSplit$default = StringsKt.split$default(matcherMatchResultFind$default.getValue(), new char[]{'.'});
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default));
                    Iterator it = listSplit$default.iterator();
                    while (it.hasNext()) {
                        ErrorCode$EnumUnboxingLocalUtility.m((String) it.next(), arrayList);
                    }
                } else {
                    arrayList = null;
                }
                elapsedTimerSlice = elapsedTimerSlice3;
                if (!Intrinsics.areEqual(arrayList, UnsignedKt.listOf((Object[]) new Integer[]{16, 0, 10, 500})) || !Intrinsics.areEqual(deviceInfo.kernel, "6.12.58-android16-6-g7704a1ae279b-ab15213644-4k")) {
                    WorkflowUiKt.card(lazyListIntervalContent, "padmini_update", KitKt.lambda$1272846004);
                }
            } else {
                elapsedTimerSlice = elapsedTimerSlice3;
            }
        }
        if (!z) {
            Regex regex3 = DeviceKt.PARTITION_DATE_REGEX;
            deviceInfo.getClass();
            Regex regex4 = DeviceIdentityResolver.GETPROP_LINE_REGEX;
            if (DeviceIdentityResolver.needsCnBaselineUpdate("realme_gt8_pro", deviceInfo.projectId, deviceInfo.fingerprint, deviceInfo.region, deviceInfo.version, deviceInfo.kernel)) {
                WorkflowUiKt.card(lazyListIntervalContent, "gt8pro_update", KitKt.f34lambda$1206347245);
            }
        }
        if (!z) {
            Regex regex5 = DeviceKt.PARTITION_DATE_REGEX;
            deviceInfo.getClass();
            Regex regex6 = DeviceIdentityResolver.GETPROP_LINE_REGEX;
            if (DeviceIdentityResolver.needsCnBaselineUpdate("find_n3", deviceInfo.projectId, deviceInfo.fingerprint, deviceInfo.region, deviceInfo.version, deviceInfo.kernel) && (!Trace.inRange(deviceInfo.version, "17.0.0.0", "17.0.0.999") || !Intrinsics.areEqual(deviceInfo.kernel, "5.15.197-android13-8-o-01222-g2edadc49749d"))) {
                WorkflowUiKt.card(lazyListIntervalContent, "findn3_update", KitKt.lambda$609426802);
            }
        }
        if (appUpdate2 != null && journey2 == Journey.Choose && workflowState.canUpdateApp && !workflowState.startedSession && !workflowState.getRunning() && !z16 && !z15 && StringsKt.isBlank(str4) && !Intrinsics.areEqual((String) mutableState.getValue(), "update")) {
            function1 = function7;
            if (parcelableSnapshotMutableLongState.getLongValue() != appUpdate2.versionCode) {
                appUpdate = appUpdate2;
            }
            if (appUpdate != null) {
                WorkflowUiKt$$ExternalSyntheticLambda148 workflowUiKt$$ExternalSyntheticLambda148 = new WorkflowUiKt$$ExternalSyntheticLambda148((byte) 19);
                workflowUiKt$$ExternalSyntheticLambda148.f$0 = appUpdate;
                workflowUiKt$$ExternalSyntheticLambda148.f$2 = mutableState;
                workflowUiKt$$ExternalSyntheticLambda148.f$1 = parcelableSnapshotMutableLongState;
                VarHandle.storeStoreFence();
                WorkflowUiKt.card(lazyListIntervalContent, "home_update_banner", new ComposableLambdaImpl(-1869766447, workflowUiKt$$ExternalSyntheticLambda148, true));
            }
            b4 = 14;
            if ((z16 || z15 || (appUpdate2 != null && !StringsKt.isBlank(str4))) && !Intrinsics.areEqual((String) mutableState.getValue(), "update")) {
                WorkflowUiKt$$ExternalSyntheticLambda174 workflowUiKt$$ExternalSyntheticLambda174 = new WorkflowUiKt$$ExternalSyntheticLambda174(b4);
                workflowUiKt$$ExternalSyntheticLambda174.f$0 = workflowState;
                workflowUiKt$$ExternalSyntheticLambda174.f$1 = function9;
                VarHandle.storeStoreFence();
                WorkflowUiKt.card(lazyListIntervalContent, "app_update", new ComposableLambdaImpl(-53992400, workflowUiKt$$ExternalSyntheticLambda174, true));
            }
            if (!z14 && workflowState.getCanPrepareRom()) {
                WorkflowUiKt.card(lazyListIntervalContent, "archive_available", KitKt.f53lambda$1883894651);
            }
            b5 = 15;
            if (!z8 && journey2 != Journey.Connection && !StringsKt.isBlank(str3) && !Intrinsics.areEqual(str4, str3)) {
                WorkflowUiKt$$ExternalSyntheticLambda174 workflowUiKt$$ExternalSyntheticLambda175 = new WorkflowUiKt$$ExternalSyntheticLambda174(b5);
                workflowUiKt$$ExternalSyntheticLambda175.f$0 = workflowState;
                workflowUiKt$$ExternalSyntheticLambda175.f$1 = function1;
                VarHandle.storeStoreFence();
                WorkflowUiKt.card(lazyListIntervalContent, "connection_error", new ComposableLambdaImpl(-68120604, workflowUiKt$$ExternalSyntheticLambda175, true));
            }
            journey = Journey.Install;
            function2 = function1;
            elapsedTimerSlice2 = elapsedTimerSlice;
            if (journey2 == journey && elapsedTimerSlice2.bootWaitSeconds > 0 && !elapsedTimerSlice2.running) {
                WorkflowUiKt$$ExternalSyntheticLambda214 workflowUiKt$$ExternalSyntheticLambda214 = new WorkflowUiKt$$ExternalSyntheticLambda214(b3);
                workflowUiKt$$ExternalSyntheticLambda214.f$0 = elapsedTimerSlice2;
                VarHandle.storeStoreFence();
                WorkflowUiKt.card(lazyListIntervalContent, "boot_wait", new ComposableLambdaImpl(1747653443, workflowUiKt$$ExternalSyntheticLambda214, true));
            }
            zShouldShowUnifiedUeRepairCenter = KitKt.shouldShowUnifiedUeRepairCenter(journey2, workflowState, z7);
            if (zShouldShowUnifiedUeRepairCenter || KitKt.resolveRepairCardDisplayMode(journey2, workflowState) != RepairCardDisplayMode.COLLAPSED_BELOW) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (zShouldShowUnifiedUeRepairCenter || z2) {
                z3 = zShouldShowUnifiedUeRepairCenter;
                function3 = function2;
                str = str4;
                function4 = function10;
                str2 = str3;
                if (z3 && WorkflowUiKt.shouldShowTopErrorSummary(journey2, workflowState, z7)) {
                    WorkflowUiKt$$ExternalSyntheticLambda216 workflowUiKt$$ExternalSyntheticLambda216 = new WorkflowUiKt$$ExternalSyntheticLambda216((byte) 0);
                    repairStepSlice = repairStepSlice2;
                    workflowUiKt$$ExternalSyntheticLambda216.f$0 = repairStepSlice;
                    workflowUiKt$$ExternalSyntheticLambda216.f$1 = workflowState;
                    workflowUiKt$$ExternalSyntheticLambda216.f$2 = function9;
                    z4 = z11;
                    workflowUiKt$$ExternalSyntheticLambda216.f$3 = z4;
                    workflowUiKt$$ExternalSyntheticLambda216.f$4 = journey2;
                    VarHandle.storeStoreFence();
                    WorkflowUiKt.card(lazyListIntervalContent, "error", new ComposableLambdaImpl(1640434214, workflowUiKt$$ExternalSyntheticLambda216, true));
                }
                if (!StringsKt.isBlank(workflowState.reportStatus) && !z3) {
                    WorkflowUiKt$$ExternalSyntheticLambda174 workflowUiKt$$ExternalSyntheticLambda176 = new WorkflowUiKt$$ExternalSyntheticLambda174((byte) 0);
                    workflowUiKt$$ExternalSyntheticLambda176.f$0 = workflowState;
                    workflowUiKt$$ExternalSyntheticLambda176.f$1 = function9;
                    VarHandle.storeStoreFence();
                    WorkflowUiKt.card(lazyListIntervalContent, "report_status", new ComposableLambdaImpl(1084234241, workflowUiKt$$ExternalSyntheticLambda176, true));
                }
                if (!StringsKt.isBlank(workflowState.exportStatus)) {
                    WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda52 = new WorkflowUiKt$$ExternalSyntheticLambda52((byte) 14);
                    workflowUiKt$$ExternalSyntheticLambda52.f$0 = workflowState;
                    VarHandle.storeStoreFence();
                    WorkflowUiKt.card(lazyListIntervalContent, "export_status", new ComposableLambdaImpl(-1394959008, workflowUiKt$$ExternalSyntheticLambda52, true));
                }
                if (journey2 == journey && !workflowState.getRunning() && !z18 && !workerObservation.getNeedsCheck() && !StringsKt.isBlank(workflowState.workerCheckFeedback)) {
                    WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda53 = new WorkflowUiKt$$ExternalSyntheticLambda52((byte) 15);
                    workflowUiKt$$ExternalSyntheticLambda53.f$0 = workflowState;
                    VarHandle.storeStoreFence();
                    WorkflowUiKt.card(lazyListIntervalContent, "worker_result", new ComposableLambdaImpl(420815039, workflowUiKt$$ExternalSyntheticLambda53, true));
                }
                if (!z8 || journey2 != journey || !WorkflowUiKt.showSessionConnection(journey2, workflowState)) {
                    z5 = z2;
                    function5 = function8;
                    function6 = function3;
                    if (z8 && journey2 != Journey.Restart && journey2.ordinal() > Journey.Connection.ordinal() && ((!engineResume.getSupportOnly() || workflowState.engineCancelVisible) && ((workflowState.getEffectiveLocalPreparation() || workflowState.packageReady) && !workflowState.connectionReady && StringsKt.isBlank(str2) && !workflowState.getRunning()))) {
                        screen = screen2;
                        if (screen != Screen.Done && screen != Screen.Prepare) {
                            WorkflowUiKt$$ExternalSyntheticLambda174 workflowUiKt$$ExternalSyntheticLambda178 = new WorkflowUiKt$$ExternalSyntheticLambda174((byte) 9);
                            workflowUiKt$$ExternalSyntheticLambda178.f$0 = workflowState;
                            workflowUiKt$$ExternalSyntheticLambda178.f$1 = function6;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "connection_required", new ComposableLambdaImpl(-21185337, workflowUiKt$$ExternalSyntheticLambda178, true));
                        }
                        b6 = 18;
                        switch (journey2.ordinal()) {
                            case ShellDaemon.$stable /* 0 */:
                                WorkflowUiKt$$ExternalSyntheticLambda179 workflowUiKt$$ExternalSyntheticLambda179 = new WorkflowUiKt$$ExternalSyntheticLambda179((byte) 0);
                                workflowUiKt$$ExternalSyntheticLambda179.f$1 = workflowState;
                                workflowUiKt$$ExternalSyntheticLambda179.f$2 = function9;
                                workflowUiKt$$ExternalSyntheticLambda179.f$3 = function11;
                                workflowUiKt$$ExternalSyntheticLambda179.f$4 = function12;
                                workflowUiKt$$ExternalSyntheticLambda179.f$5 = function13;
                                workflowUiKt$$ExternalSyntheticLambda179.f$6 = function5;
                                z6 = z5;
                                workflowUiKt$$ExternalSyntheticLambda179.f$7 = z6;
                                workflowUiKt$$ExternalSyntheticLambda179.f$8 = function4;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "profiles", new ComposableLambdaImpl(1719493297, workflowUiKt$$ExternalSyntheticLambda179, true));
                                if (z6 || journey2 == Journey.Choose) {
                                    i = 0;
                                } else {
                                    i = 0;
                                    WorkflowUiKt$$ExternalSyntheticLambda210 workflowUiKt$$ExternalSyntheticLambda210 = new WorkflowUiKt$$ExternalSyntheticLambda210((byte) 0);
                                    workflowUiKt$$ExternalSyntheticLambda210.f$0 = workflowState;
                                    workflowUiKt$$ExternalSyntheticLambda210.f$1 = function9;
                                    workflowUiKt$$ExternalSyntheticLambda210.f$2 = function4;
                                    workflowUiKt$$ExternalSyntheticLambda210.f$3 = journey2;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "repair_center", new ComposableLambdaImpl(-242604163, workflowUiKt$$ExternalSyntheticLambda210, true));
                                }
                                arrayListPlus = CollectionsKt.plus((Collection) workflowState.basicChecks, (Iterable) workflowState.checks);
                                if (arrayListPlus.isEmpty()) {
                                    i3 = i;
                                } else {
                                    size = arrayListPlus.size();
                                    i2 = i;
                                    while (true) {
                                        if (i2 < size) {
                                            Object obj2 = arrayListPlus.get(i2);
                                            i2++;
                                            check = (Check) obj2;
                                            if (check.ok && !check.pending && ArraysKt.toSet(new CheckKind[]{CheckKind.Device, CheckKind.Kernel, CheckKind.Boot, CheckKind.Slot, CheckKind.Root, CheckKind.Snapshot}).contains(check.kind)) {
                                                i3 = 1;
                                                break;
                                            }
                                        } else {
                                            i3 = i;
                                        }
                                    }
                                }
                                if (journey2 != Journey.Choose && ((!z14 || i3 != 0) && StringsKt.isBlank(str))) {
                                    WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda186 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 1);
                                    workflowUiKt$$ExternalSyntheticLambda186.f$0 = repairStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda186.f$1 = function9;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "unsupported_support", new ComposableLambdaImpl(1573169884, workflowUiKt$$ExternalSyntheticLambda186, true));
                                }
                                return Unit.INSTANCE;
                            case 1:
                                WorkflowUiKt$$ExternalSyntheticLambda184 workflowUiKt$$ExternalSyntheticLambda184 = new WorkflowUiKt$$ExternalSyntheticLambda184((byte) 0);
                                workflowUiKt$$ExternalSyntheticLambda184.f$0 = workflowState;
                                workflowUiKt$$ExternalSyntheticLambda184.f$1 = function6;
                                workflowUiKt$$ExternalSyntheticLambda184.f$2 = downloadStepSlice;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "checks", new ComposableLambdaImpl(203264234, workflowUiKt$$ExternalSyntheticLambda184, true));
                                z6 = z5;
                                if (z6) {
                                    i = 0;
                                } else {
                                    i = 0;
                                }
                                arrayListPlus = CollectionsKt.plus((Collection) workflowState.basicChecks, (Iterable) workflowState.checks);
                                if (arrayListPlus.isEmpty()) {
                                    i3 = i;
                                } else {
                                    size = arrayListPlus.size();
                                    i2 = i;
                                    while (true) {
                                        if (i2 < size) {
                                            Object obj3 = arrayListPlus.get(i2);
                                            i2++;
                                            check = (Check) obj3;
                                            if (check.ok) {
                                            }
                                        } else {
                                            i3 = i;
                                        }
                                    }
                                }
                                if (journey2 != Journey.Choose) {
                                    WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda187 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 1);
                                    workflowUiKt$$ExternalSyntheticLambda187.f$0 = repairStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda187.f$1 = function9;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "unsupported_support", new ComposableLambdaImpl(1573169884, workflowUiKt$$ExternalSyntheticLambda187, true));
                                }
                                return Unit.INSTANCE;
                            case 2:
                                if (!z8) {
                                    WorkflowUiKt$$ExternalSyntheticLambda177 workflowUiKt$$ExternalSyntheticLambda1710 = new WorkflowUiKt$$ExternalSyntheticLambda177((byte) 5);
                                    workflowUiKt$$ExternalSyntheticLambda1710.f$1 = workflowState;
                                    workflowUiKt$$ExternalSyntheticLambda1710.f$2 = function5;
                                    workflowUiKt$$ExternalSyntheticLambda1710.f$3 = function6;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "connection_guide", new ComposableLambdaImpl(-910902738, workflowUiKt$$ExternalSyntheticLambda1710, true));
                                }
                                if (z7 && !StringsKt.isBlank(str)) {
                                    WorkflowUiKt$$ExternalSyntheticLambda183 workflowUiKt$$ExternalSyntheticLambda183 = new WorkflowUiKt$$ExternalSyntheticLambda183((byte) 0);
                                    workflowUiKt$$ExternalSyntheticLambda183.f$1 = journey2;
                                    workflowUiKt$$ExternalSyntheticLambda183.f$2 = workflowState;
                                    workflowUiKt$$ExternalSyntheticLambda183.f$3 = function9;
                                    workflowUiKt$$ExternalSyntheticLambda183.f$4 = function4;
                                    workflowUiKt$$ExternalSyntheticLambda183.f$5 = repairStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda183.f$6 = z4;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "error", new ComposableLambdaImpl(1862621911, workflowUiKt$$ExternalSyntheticLambda183, true));
                                }
                                z6 = z5;
                                if (z6) {
                                    i = 0;
                                } else {
                                    i = 0;
                                }
                                arrayListPlus = CollectionsKt.plus((Collection) workflowState.basicChecks, (Iterable) workflowState.checks);
                                if (arrayListPlus.isEmpty()) {
                                    i3 = i;
                                } else {
                                    size = arrayListPlus.size();
                                    i2 = i;
                                    while (true) {
                                        if (i2 < size) {
                                            Object obj4 = arrayListPlus.get(i2);
                                            i2++;
                                            check = (Check) obj4;
                                            if (check.ok) {
                                            }
                                        } else {
                                            i3 = i;
                                        }
                                    }
                                }
                                if (journey2 != Journey.Choose) {
                                    WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda188 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 1);
                                    workflowUiKt$$ExternalSyntheticLambda188.f$0 = repairStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda188.f$1 = function9;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "unsupported_support", new ComposableLambdaImpl(1573169884, workflowUiKt$$ExternalSyntheticLambda188, true));
                                }
                                return Unit.INSTANCE;
                            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                                if (screen != Screen.Prepare || ((downloadState = workflowState.downloadState) != null && downloadState.getPending())) {
                                    WorkflowUiKt$$ExternalSyntheticLambda46 workflowUiKt$$ExternalSyntheticLambda46 = new WorkflowUiKt$$ExternalSyntheticLambda46((byte) 2);
                                    workflowUiKt$$ExternalSyntheticLambda46.f$0 = workflowState;
                                    workflowUiKt$$ExternalSyntheticLambda46.f$4 = cta;
                                    workflowUiKt$$ExternalSyntheticLambda46.f$2 = function6;
                                    workflowUiKt$$ExternalSyntheticLambda46.f$3 = downloadStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda46.f$1 = elapsedTimerSlice2;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "prepare", new ComposableLambdaImpl(1958279725, workflowUiKt$$ExternalSyntheticLambda46, true));
                                } else {
                                    WorkflowUiKt$$ExternalSyntheticLambda40 workflowUiKt$$ExternalSyntheticLambda40 = new WorkflowUiKt$$ExternalSyntheticLambda40((byte) 1);
                                    workflowUiKt$$ExternalSyntheticLambda40.f$0 = workflowState;
                                    workflowUiKt$$ExternalSyntheticLambda40.f$1 = downloadStepSlice;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "download_intro", new ComposableLambdaImpl(996937668, workflowUiKt$$ExternalSyntheticLambda40, true));
                                }
                                z6 = z5;
                                if (z6) {
                                    i = 0;
                                } else {
                                    i = 0;
                                }
                                arrayListPlus = CollectionsKt.plus((Collection) workflowState.basicChecks, (Iterable) workflowState.checks);
                                if (arrayListPlus.isEmpty()) {
                                    i3 = i;
                                } else {
                                    size = arrayListPlus.size();
                                    i2 = i;
                                    while (true) {
                                        if (i2 < size) {
                                            Object obj5 = arrayListPlus.get(i2);
                                            i2++;
                                            check = (Check) obj5;
                                            if (check.ok) {
                                            }
                                        } else {
                                            i3 = i;
                                        }
                                    }
                                }
                                if (journey2 != Journey.Choose) {
                                    WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda189 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 1);
                                    workflowUiKt$$ExternalSyntheticLambda189.f$0 = repairStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda189.f$1 = function9;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "unsupported_support", new ComposableLambdaImpl(1573169884, workflowUiKt$$ExternalSyntheticLambda189, true));
                                }
                                return Unit.INSTANCE;
                            case 4:
                                WorkflowUiKt$$ExternalSyntheticLambda185 workflowUiKt$$ExternalSyntheticLambda185 = new WorkflowUiKt$$ExternalSyntheticLambda185((byte) 0);
                                workflowUiKt$$ExternalSyntheticLambda185.f$1 = workflowState;
                                workflowUiKt$$ExternalSyntheticLambda185.f$2 = i4;
                                workflowUiKt$$ExternalSyntheticLambda185.f$4 = function14;
                                workflowUiKt$$ExternalSyntheticLambda185.f$5 = function9;
                                workflowUiKt$$ExternalSyntheticLambda185.f$6 = mutableState;
                                workflowUiKt$$ExternalSyntheticLambda185.f$8 = parcelableSnapshotMutableIntState;
                                workflowUiKt$$ExternalSyntheticLambda185.f$9 = mutableState2;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "activation", new ComposableLambdaImpl(1629049067, workflowUiKt$$ExternalSyntheticLambda185, true));
                                z6 = z5;
                                if (z6) {
                                    i = 0;
                                } else {
                                    i = 0;
                                }
                                arrayListPlus = CollectionsKt.plus((Collection) workflowState.basicChecks, (Iterable) workflowState.checks);
                                if (arrayListPlus.isEmpty()) {
                                    i3 = i;
                                } else {
                                    size = arrayListPlus.size();
                                    i2 = i;
                                    while (true) {
                                        if (i2 < size) {
                                            Object obj6 = arrayListPlus.get(i2);
                                            i2++;
                                            check = (Check) obj6;
                                            if (check.ok) {
                                            }
                                        } else {
                                            i3 = i;
                                        }
                                    }
                                }
                                if (journey2 != Journey.Choose) {
                                    WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda1810 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 1);
                                    workflowUiKt$$ExternalSyntheticLambda1810.f$0 = repairStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda1810.f$1 = function9;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "unsupported_support", new ComposableLambdaImpl(1573169884, workflowUiKt$$ExternalSyntheticLambda1810, true));
                                }
                                return Unit.INSTANCE;
                            case 5:
                                if (engineResume.getSupportOnly()) {
                                    WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda1811 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 0);
                                    workflowUiKt$$ExternalSyntheticLambda1811.f$0 = repairStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda1811.f$1 = function9;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "engine_support", new ComposableLambdaImpl(-928515535, workflowUiKt$$ExternalSyntheticLambda1811, true));
                                } else if (workflowState.vivoPostFixRetryable || workflowState.getRunning()) {
                                    if (!workflowState.preservationReviewPending || !workerObservation.getNeedsCheck() || workflowState.getRunning() || z18) {
                                        errorKind = errorKind2;
                                    } else {
                                        errorKind = errorKind2;
                                        if (!ArraysKt.toSet(new ErrorKind[]{ErrorKind.RootRestart, ErrorKind.ManualRestart}).contains(errorKind)) {
                                            WorkflowUiKt$$ExternalSyntheticLambda188 workflowUiKt$$ExternalSyntheticLambda1812 = new WorkflowUiKt$$ExternalSyntheticLambda188((byte) 0);
                                            workflowUiKt$$ExternalSyntheticLambda1812.f$0 = workflowState;
                                            workflowUiKt$$ExternalSyntheticLambda1812.f$1 = flashStepSlice;
                                            workflowUiKt$$ExternalSyntheticLambda1812.f$2 = elapsedTimerSlice2;
                                            workflowUiKt$$ExternalSyntheticLambda1812.f$3 = function9;
                                            VarHandle.storeStoreFence();
                                            WorkflowUiKt.card(lazyListIntervalContent, "worker_check", new ComposableLambdaImpl(-1128213399, workflowUiKt$$ExternalSyntheticLambda1812, true));
                                        }
                                    }
                                    iOrdinal = flashStepSlice.installStage.ordinal();
                                    if (iOrdinal == 0) {
                                        if (romProfile.getSimLockUpgrade()) {
                                            WorkflowUiKt$$ExternalSyntheticLambda174 workflowUiKt$$ExternalSyntheticLambda1711 = new WorkflowUiKt$$ExternalSyntheticLambda174((byte) 11);
                                            workflowUiKt$$ExternalSyntheticLambda1711.f$0 = workflowState;
                                            workflowUiKt$$ExternalSyntheticLambda1711.f$1 = function6;
                                            VarHandle.storeStoreFence();
                                            WorkflowUiKt.card(lazyListIntervalContent, "sim_prerequisite", new ComposableLambdaImpl(211764428, workflowUiKt$$ExternalSyntheticLambda1711, true));
                                        }
                                        if (!ArraysKt.toSet(new ErrorKind[]{ErrorKind.RootRestart, ErrorKind.ManualRestart}).contains(errorKind) && !workflowState.getRetryRepeatsFailure()) {
                                            WorkflowUiKt$$ExternalSyntheticLambda148 workflowUiKt$$ExternalSyntheticLambda149 = new WorkflowUiKt$$ExternalSyntheticLambda148((byte) 18);
                                            workflowUiKt$$ExternalSyntheticLambda149.f$0 = workflowState;
                                            workflowUiKt$$ExternalSyntheticLambda149.f$2 = flashStepSlice;
                                            workflowUiKt$$ExternalSyntheticLambda149.f$1 = elapsedTimerSlice2;
                                            VarHandle.storeStoreFence();
                                            WorkflowUiKt.card(lazyListIntervalContent, "root_wait", new ComposableLambdaImpl(-797568843, workflowUiKt$$ExternalSyntheticLambda149, true));
                                        }
                                        if (!workflowState.busy && workflowState.getShowsRescueChoice()) {
                                            WorkflowUiKt$$ExternalSyntheticLambda191 workflowUiKt$$ExternalSyntheticLambda191 = new WorkflowUiKt$$ExternalSyntheticLambda191((byte) 0);
                                            workflowUiKt$$ExternalSyntheticLambda191.f$0 = chooseStepSlice;
                                            workflowUiKt$$ExternalSyntheticLambda191.f$1 = function15;
                                            VarHandle.storeStoreFence();
                                            WorkflowUiKt.card(lazyListIntervalContent, "rescue", new ComposableLambdaImpl(1412599956, workflowUiKt$$ExternalSyntheticLambda191, true));
                                        }
                                    } else if (iOrdinal == 1) {
                                        if (romProfile.getUsesUeFlowUi()) {
                                            WorkflowUiKt$$ExternalSyntheticLambda192 workflowUiKt$$ExternalSyntheticLambda192 = new WorkflowUiKt$$ExternalSyntheticLambda192((byte) 0);
                                            workflowUiKt$$ExternalSyntheticLambda192.f$0 = workflowState;
                                            workflowUiKt$$ExternalSyntheticLambda192.f$1 = z12;
                                            workflowUiKt$$ExternalSyntheticLambda192.f$2 = function11;
                                            VarHandle.storeStoreFence();
                                            WorkflowUiKt.card(lazyListIntervalContent, "review", new ComposableLambdaImpl(545037837, workflowUiKt$$ExternalSyntheticLambda192, true));
                                            r15 = 1;
                                        } else {
                                            if (workflowState.writesEnabled && !z17) {
                                                WorkflowUiKt$$ExternalSyntheticLambda194 workflowUiKt$$ExternalSyntheticLambda194 = new WorkflowUiKt$$ExternalSyntheticLambda194((byte) 0);
                                                workflowUiKt$$ExternalSyntheticLambda194.f$0 = flashStepSlice;
                                                workflowUiKt$$ExternalSyntheticLambda194.f$1 = z12;
                                                workflowUiKt$$ExternalSyntheticLambda194.f$2 = function11;
                                                VarHandle.storeStoreFence();
                                                WorkflowUiKt.card(lazyListIntervalContent, "backup", new ComposableLambdaImpl(-1412007191, workflowUiKt$$ExternalSyntheticLambda194, true));
                                            }
                                            WorkflowUiKt$$ExternalSyntheticLambda195 workflowUiKt$$ExternalSyntheticLambda195 = new WorkflowUiKt$$ExternalSyntheticLambda195((byte) 0);
                                            workflowUiKt$$ExternalSyntheticLambda195.f$0 = flashStepSlice;
                                            workflowUiKt$$ExternalSyntheticLambda195.f$1 = workflowState;
                                            VarHandle.storeStoreFence();
                                            r15 = 1;
                                            WorkflowUiKt.card(lazyListIntervalContent, "review", new ComposableLambdaImpl(1673746532, workflowUiKt$$ExternalSyntheticLambda195, true));
                                        }
                                        if (workflowState.getShowsRescueChoice()) {
                                            WorkflowUiKt$$ExternalSyntheticLambda191 workflowUiKt$$ExternalSyntheticLambda193 = new WorkflowUiKt$$ExternalSyntheticLambda191(r15);
                                            workflowUiKt$$ExternalSyntheticLambda193.f$0 = chooseStepSlice;
                                            workflowUiKt$$ExternalSyntheticLambda193.f$1 = function15;
                                            VarHandle.storeStoreFence();
                                            WorkflowUiKt.card(lazyListIntervalContent, "rescue", new ComposableLambdaImpl(-464295434, workflowUiKt$$ExternalSyntheticLambda193, r15));
                                        }
                                    } else if (iOrdinal == 2) {
                                        WorkflowUiKt$$ExternalSyntheticLambda188 workflowUiKt$$ExternalSyntheticLambda1813 = new WorkflowUiKt$$ExternalSyntheticLambda188((byte) 1);
                                        workflowUiKt$$ExternalSyntheticLambda1813.f$1 = flashStepSlice;
                                        workflowUiKt$$ExternalSyntheticLambda1813.f$2 = elapsedTimerSlice2;
                                        workflowUiKt$$ExternalSyntheticLambda1813.f$0 = workflowState;
                                        workflowUiKt$$ExternalSyntheticLambda1813.f$3 = function9;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(393052105, workflowUiKt$$ExternalSyntheticLambda1813, true));
                                    } else if (iOrdinal != 3) {
                                        if (iOrdinal == 4) {
                                            WorkflowUiKt$$ExternalSyntheticLambda188 workflowUiKt$$ExternalSyntheticLambda1814 = new WorkflowUiKt$$ExternalSyntheticLambda188((byte) 1);
                                            workflowUiKt$$ExternalSyntheticLambda1814.f$1 = flashStepSlice;
                                            workflowUiKt$$ExternalSyntheticLambda1814.f$2 = elapsedTimerSlice2;
                                            workflowUiKt$$ExternalSyntheticLambda1814.f$0 = workflowState;
                                            workflowUiKt$$ExternalSyntheticLambda1814.f$3 = function9;
                                            VarHandle.storeStoreFence();
                                            WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(393052105, workflowUiKt$$ExternalSyntheticLambda1814, true));
                                        } else {
                                            if (iOrdinal != 5) {
                                                ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                                                return null;
                                            }
                                            WorkflowUiKt.card(lazyListIntervalContent, "preservation_ready", KitKt.f75lambda$80170416);
                                        }
                                    } else if (romProfile.getUsesUeFlowUi()) {
                                        if (z17 && !z13) {
                                            WorkflowUiKt.card(lazyListIntervalContent, "consent_block", KitKt.f69lambda$670308908);
                                        }
                                        WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda54 = new WorkflowUiKt$$ExternalSyntheticLambda52(b);
                                        workflowUiKt$$ExternalSyntheticLambda54.f$0 = workflowState;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "resume", new ComposableLambdaImpl(1211584655, workflowUiKt$$ExternalSyntheticLambda54, true));
                                    } else {
                                        WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda55 = new WorkflowUiKt$$ExternalSyntheticLambda52((byte) 17);
                                        workflowUiKt$$ExternalSyntheticLambda55.f$0 = workflowState;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "resume", new ComposableLambdaImpl(-1954673946, workflowUiKt$$ExternalSyntheticLambda55, true));
                                        if (z17 && !z13) {
                                            WorkflowUiKt.card(lazyListIntervalContent, "consent_block", KitKt.f71lambda$745460373);
                                        }
                                        WorkflowUiKt$$ExternalSyntheticLambda200 workflowUiKt$$ExternalSyntheticLambda200 = new WorkflowUiKt$$ExternalSyntheticLambda200((byte) 0);
                                        workflowUiKt$$ExternalSyntheticLambda200.f$0 = flashStepSlice;
                                        workflowUiKt$$ExternalSyntheticLambda200.f$1 = elapsedTimerSlice2;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(132213519, workflowUiKt$$ExternalSyntheticLambda200, true));
                                    }
                                } else {
                                    WorkflowUiKt$$ExternalSyntheticLambda174 workflowUiKt$$ExternalSyntheticLambda1712 = new WorkflowUiKt$$ExternalSyntheticLambda174(b2);
                                    workflowUiKt$$ExternalSyntheticLambda1712.f$0 = workflowState;
                                    workflowUiKt$$ExternalSyntheticLambda1712.f$1 = function9;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "vivo_postfix_retry", new ComposableLambdaImpl(-723382808, workflowUiKt$$ExternalSyntheticLambda1712, true));
                                }
                                z6 = z5;
                                if (z6) {
                                    i = 0;
                                } else {
                                    i = 0;
                                }
                                arrayListPlus = CollectionsKt.plus((Collection) workflowState.basicChecks, (Iterable) workflowState.checks);
                                if (arrayListPlus.isEmpty()) {
                                    i3 = i;
                                } else {
                                    size = arrayListPlus.size();
                                    i2 = i;
                                    while (true) {
                                        if (i2 < size) {
                                            Object obj7 = arrayListPlus.get(i2);
                                            i2++;
                                            check = (Check) obj7;
                                            if (check.ok) {
                                            }
                                        } else {
                                            i3 = i;
                                        }
                                    }
                                }
                                if (journey2 != Journey.Choose) {
                                    WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda1815 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 1);
                                    workflowUiKt$$ExternalSyntheticLambda1815.f$0 = repairStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda1815.f$1 = function9;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "unsupported_support", new ComposableLambdaImpl(1573169884, workflowUiKt$$ExternalSyntheticLambda1815, true));
                                }
                                return Unit.INSTANCE;
                            case 6:
                                WorkflowUiKt$$ExternalSyntheticLambda174 workflowUiKt$$ExternalSyntheticLambda1713 = new WorkflowUiKt$$ExternalSyntheticLambda174((byte) 12);
                                workflowUiKt$$ExternalSyntheticLambda1713.f$0 = workflowState;
                                workflowUiKt$$ExternalSyntheticLambda1713.f$1 = function9;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "result", new ComposableLambdaImpl(185651437, workflowUiKt$$ExternalSyntheticLambda1713, true));
                                if (workflowState.completionBoot == CompletionBoot.NeedsSupport && (!StringsKt.isBlank(workflowState.bootDiagnosticStatus) || z18)) {
                                    WorkflowUiKt$$ExternalSyntheticLambda40 workflowUiKt$$ExternalSyntheticLambda41 = new WorkflowUiKt$$ExternalSyntheticLambda40((byte) 2);
                                    workflowUiKt$$ExternalSyntheticLambda41.f$0 = workflowState;
                                    workflowUiKt$$ExternalSyntheticLambda41.f$1 = elapsedTimerSlice2;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "boot_diagnostic", new ComposableLambdaImpl(497269298, workflowUiKt$$ExternalSyntheticLambda41, true));
                                }
                                if (workflowState.keepRecovery.length() > 0) {
                                    WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda56 = new WorkflowUiKt$$ExternalSyntheticLambda52(b6);
                                    workflowUiKt$$ExternalSyntheticLambda56.f$0 = workflowState;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "keep_recovery", new ComposableLambdaImpl(-1024173349, workflowUiKt$$ExternalSyntheticLambda56, true));
                                }
                                if (workflowState.keepArt.length() > 0) {
                                    WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda57 = new WorkflowUiKt$$ExternalSyntheticLambda52((byte) 19);
                                    workflowUiKt$$ExternalSyntheticLambda57.f$0 = workflowState;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "keep_art", new ComposableLambdaImpl(-512095238, workflowUiKt$$ExternalSyntheticLambda57, true));
                                }
                                if (!workflowState.keepUsers.isEmpty()) {
                                    WorkflowUiKt$$ExternalSyntheticLambda174 workflowUiKt$$ExternalSyntheticLambda1714 = new WorkflowUiKt$$ExternalSyntheticLambda174((byte) 13);
                                    workflowUiKt$$ExternalSyntheticLambda1714.f$0 = workflowState;
                                    workflowUiKt$$ExternalSyntheticLambda1714.f$1 = function6;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "keep_users", new ComposableLambdaImpl(-17127, workflowUiKt$$ExternalSyntheticLambda1714, true));
                                }
                                if (!z8 && WorkflowUiKt.showSessionConnection(journey2, workflowState)) {
                                    WorkflowUiKt$$ExternalSyntheticLambda177 workflowUiKt$$ExternalSyntheticLambda1715 = new WorkflowUiKt$$ExternalSyntheticLambda177((byte) 7);
                                    workflowUiKt$$ExternalSyntheticLambda1715.f$1 = workflowState;
                                    workflowUiKt$$ExternalSyntheticLambda1715.f$2 = function5;
                                    workflowUiKt$$ExternalSyntheticLambda1715.f$3 = function6;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "sim_connection", new ComposableLambdaImpl(512060984, workflowUiKt$$ExternalSyntheticLambda1715, true));
                                }
                                if (!romProfile.getUsesUeFlowUi() || StringsKt.isBlank(workflowState.rebootStatus)) {
                                    r16 = 1;
                                } else {
                                    WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda58 = new WorkflowUiKt$$ExternalSyntheticLambda52((byte) 20);
                                    workflowUiKt$$ExternalSyntheticLambda58.f$0 = workflowState;
                                    VarHandle.storeStoreFence();
                                    r16 = 1;
                                    WorkflowUiKt.card(lazyListIntervalContent, "reboot_status", new ComposableLambdaImpl(1024139095, workflowUiKt$$ExternalSyntheticLambda58, true));
                                }
                                if (!romProfile.getUsesUeFlowUi()) {
                                    WorkflowUiKt$$ExternalSyntheticLambda195 workflowUiKt$$ExternalSyntheticLambda196 = new WorkflowUiKt$$ExternalSyntheticLambda195(r16);
                                    workflowUiKt$$ExternalSyntheticLambda196.f$0 = flashStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda196.f$1 = workflowState;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "summary", new ComposableLambdaImpl(1536217206, workflowUiKt$$ExternalSyntheticLambda196, r16));
                                }
                                z6 = z5;
                                if (z6) {
                                    i = 0;
                                } else {
                                    i = 0;
                                }
                                arrayListPlus = CollectionsKt.plus((Collection) workflowState.basicChecks, (Iterable) workflowState.checks);
                                if (arrayListPlus.isEmpty()) {
                                    i3 = i;
                                } else {
                                    size = arrayListPlus.size();
                                    i2 = i;
                                    while (true) {
                                        if (i2 < size) {
                                            Object obj8 = arrayListPlus.get(i2);
                                            i2++;
                                            check = (Check) obj8;
                                            if (check.ok) {
                                            }
                                        } else {
                                            i3 = i;
                                        }
                                    }
                                }
                                if (journey2 != Journey.Choose) {
                                    WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda1816 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 1);
                                    workflowUiKt$$ExternalSyntheticLambda1816.f$0 = repairStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda1816.f$1 = function9;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "unsupported_support", new ComposableLambdaImpl(1573169884, workflowUiKt$$ExternalSyntheticLambda1816, true));
                                }
                                return Unit.INSTANCE;
                            default:
                                ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                                return null;
                        }
                    }
                    b6 = 18;
                    switch (journey2.ordinal()) {
                        case ShellDaemon.$stable /* 0 */:
                            WorkflowUiKt$$ExternalSyntheticLambda179 workflowUiKt$$ExternalSyntheticLambda1716 = new WorkflowUiKt$$ExternalSyntheticLambda179((byte) 0);
                            workflowUiKt$$ExternalSyntheticLambda1716.f$1 = workflowState;
                            workflowUiKt$$ExternalSyntheticLambda1716.f$2 = function9;
                            workflowUiKt$$ExternalSyntheticLambda1716.f$3 = function11;
                            workflowUiKt$$ExternalSyntheticLambda1716.f$4 = function12;
                            workflowUiKt$$ExternalSyntheticLambda1716.f$5 = function13;
                            workflowUiKt$$ExternalSyntheticLambda1716.f$6 = function5;
                            z6 = z5;
                            workflowUiKt$$ExternalSyntheticLambda1716.f$7 = z6;
                            workflowUiKt$$ExternalSyntheticLambda1716.f$8 = function4;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "profiles", new ComposableLambdaImpl(1719493297, workflowUiKt$$ExternalSyntheticLambda1716, true));
                            if (z6) {
                                i = 0;
                            } else {
                                i = 0;
                            }
                            arrayListPlus = CollectionsKt.plus((Collection) workflowState.basicChecks, (Iterable) workflowState.checks);
                            if (arrayListPlus.isEmpty()) {
                                i3 = i;
                            } else {
                                size = arrayListPlus.size();
                                i2 = i;
                                while (true) {
                                    if (i2 < size) {
                                        Object obj9 = arrayListPlus.get(i2);
                                        i2++;
                                        check = (Check) obj9;
                                        if (check.ok) {
                                        }
                                    } else {
                                        i3 = i;
                                    }
                                }
                            }
                            if (journey2 != Journey.Choose) {
                                WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda1817 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 1);
                                workflowUiKt$$ExternalSyntheticLambda1817.f$0 = repairStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda1817.f$1 = function9;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "unsupported_support", new ComposableLambdaImpl(1573169884, workflowUiKt$$ExternalSyntheticLambda1817, true));
                            }
                            return Unit.INSTANCE;
                        case 1:
                            WorkflowUiKt$$ExternalSyntheticLambda184 workflowUiKt$$ExternalSyntheticLambda1818 = new WorkflowUiKt$$ExternalSyntheticLambda184((byte) 0);
                            workflowUiKt$$ExternalSyntheticLambda1818.f$0 = workflowState;
                            workflowUiKt$$ExternalSyntheticLambda1818.f$1 = function6;
                            workflowUiKt$$ExternalSyntheticLambda1818.f$2 = downloadStepSlice;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "checks", new ComposableLambdaImpl(203264234, workflowUiKt$$ExternalSyntheticLambda1818, true));
                            z6 = z5;
                            if (z6) {
                                i = 0;
                            } else {
                                i = 0;
                            }
                            arrayListPlus = CollectionsKt.plus((Collection) workflowState.basicChecks, (Iterable) workflowState.checks);
                            if (arrayListPlus.isEmpty()) {
                                i3 = i;
                            } else {
                                size = arrayListPlus.size();
                                i2 = i;
                                while (true) {
                                    if (i2 < size) {
                                        Object obj10 = arrayListPlus.get(i2);
                                        i2++;
                                        check = (Check) obj10;
                                        if (check.ok) {
                                        }
                                    } else {
                                        i3 = i;
                                    }
                                }
                            }
                            if (journey2 != Journey.Choose) {
                                WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda1819 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 1);
                                workflowUiKt$$ExternalSyntheticLambda1819.f$0 = repairStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda1819.f$1 = function9;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "unsupported_support", new ComposableLambdaImpl(1573169884, workflowUiKt$$ExternalSyntheticLambda1819, true));
                            }
                            return Unit.INSTANCE;
                        case 2:
                            if (!z8) {
                                WorkflowUiKt$$ExternalSyntheticLambda177 workflowUiKt$$ExternalSyntheticLambda1717 = new WorkflowUiKt$$ExternalSyntheticLambda177((byte) 5);
                                workflowUiKt$$ExternalSyntheticLambda1717.f$1 = workflowState;
                                workflowUiKt$$ExternalSyntheticLambda1717.f$2 = function5;
                                workflowUiKt$$ExternalSyntheticLambda1717.f$3 = function6;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "connection_guide", new ComposableLambdaImpl(-910902738, workflowUiKt$$ExternalSyntheticLambda1717, true));
                            }
                            if (z7) {
                                WorkflowUiKt$$ExternalSyntheticLambda183 workflowUiKt$$ExternalSyntheticLambda1820 = new WorkflowUiKt$$ExternalSyntheticLambda183((byte) 0);
                                workflowUiKt$$ExternalSyntheticLambda1820.f$1 = journey2;
                                workflowUiKt$$ExternalSyntheticLambda1820.f$2 = workflowState;
                                workflowUiKt$$ExternalSyntheticLambda1820.f$3 = function9;
                                workflowUiKt$$ExternalSyntheticLambda1820.f$4 = function4;
                                workflowUiKt$$ExternalSyntheticLambda1820.f$5 = repairStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda1820.f$6 = z4;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "error", new ComposableLambdaImpl(1862621911, workflowUiKt$$ExternalSyntheticLambda1820, true));
                            }
                            z6 = z5;
                            if (z6) {
                                i = 0;
                            } else {
                                i = 0;
                            }
                            arrayListPlus = CollectionsKt.plus((Collection) workflowState.basicChecks, (Iterable) workflowState.checks);
                            if (arrayListPlus.isEmpty()) {
                                i3 = i;
                            } else {
                                size = arrayListPlus.size();
                                i2 = i;
                                while (true) {
                                    if (i2 < size) {
                                        Object obj11 = arrayListPlus.get(i2);
                                        i2++;
                                        check = (Check) obj11;
                                        if (check.ok) {
                                        }
                                    } else {
                                        i3 = i;
                                    }
                                }
                            }
                            if (journey2 != Journey.Choose) {
                                WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda18110 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 1);
                                workflowUiKt$$ExternalSyntheticLambda18110.f$0 = repairStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda18110.f$1 = function9;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "unsupported_support", new ComposableLambdaImpl(1573169884, workflowUiKt$$ExternalSyntheticLambda18110, true));
                            }
                            return Unit.INSTANCE;
                        case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                            if (screen != Screen.Prepare) {
                                WorkflowUiKt$$ExternalSyntheticLambda46 workflowUiKt$$ExternalSyntheticLambda47 = new WorkflowUiKt$$ExternalSyntheticLambda46((byte) 2);
                                workflowUiKt$$ExternalSyntheticLambda47.f$0 = workflowState;
                                workflowUiKt$$ExternalSyntheticLambda47.f$4 = cta;
                                workflowUiKt$$ExternalSyntheticLambda47.f$2 = function6;
                                workflowUiKt$$ExternalSyntheticLambda47.f$3 = downloadStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda47.f$1 = elapsedTimerSlice2;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "prepare", new ComposableLambdaImpl(1958279725, workflowUiKt$$ExternalSyntheticLambda47, true));
                            } else {
                                WorkflowUiKt$$ExternalSyntheticLambda46 workflowUiKt$$ExternalSyntheticLambda48 = new WorkflowUiKt$$ExternalSyntheticLambda46((byte) 2);
                                workflowUiKt$$ExternalSyntheticLambda48.f$0 = workflowState;
                                workflowUiKt$$ExternalSyntheticLambda48.f$4 = cta;
                                workflowUiKt$$ExternalSyntheticLambda48.f$2 = function6;
                                workflowUiKt$$ExternalSyntheticLambda48.f$3 = downloadStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda48.f$1 = elapsedTimerSlice2;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "prepare", new ComposableLambdaImpl(1958279725, workflowUiKt$$ExternalSyntheticLambda48, true));
                            }
                            z6 = z5;
                            if (z6) {
                                i = 0;
                            } else {
                                i = 0;
                            }
                            arrayListPlus = CollectionsKt.plus((Collection) workflowState.basicChecks, (Iterable) workflowState.checks);
                            if (arrayListPlus.isEmpty()) {
                                i3 = i;
                            } else {
                                size = arrayListPlus.size();
                                i2 = i;
                                while (true) {
                                    if (i2 < size) {
                                        Object obj12 = arrayListPlus.get(i2);
                                        i2++;
                                        check = (Check) obj12;
                                        if (check.ok) {
                                        }
                                    } else {
                                        i3 = i;
                                    }
                                }
                            }
                            if (journey2 != Journey.Choose) {
                                WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda18111 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 1);
                                workflowUiKt$$ExternalSyntheticLambda18111.f$0 = repairStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda18111.f$1 = function9;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "unsupported_support", new ComposableLambdaImpl(1573169884, workflowUiKt$$ExternalSyntheticLambda18111, true));
                            }
                            return Unit.INSTANCE;
                        case 4:
                            WorkflowUiKt$$ExternalSyntheticLambda185 workflowUiKt$$ExternalSyntheticLambda1821 = new WorkflowUiKt$$ExternalSyntheticLambda185((byte) 0);
                            workflowUiKt$$ExternalSyntheticLambda1821.f$1 = workflowState;
                            workflowUiKt$$ExternalSyntheticLambda1821.f$2 = i4;
                            workflowUiKt$$ExternalSyntheticLambda1821.f$4 = function14;
                            workflowUiKt$$ExternalSyntheticLambda1821.f$5 = function9;
                            workflowUiKt$$ExternalSyntheticLambda1821.f$6 = mutableState;
                            workflowUiKt$$ExternalSyntheticLambda1821.f$8 = parcelableSnapshotMutableIntState;
                            workflowUiKt$$ExternalSyntheticLambda1821.f$9 = mutableState2;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "activation", new ComposableLambdaImpl(1629049067, workflowUiKt$$ExternalSyntheticLambda1821, true));
                            z6 = z5;
                            if (z6) {
                                i = 0;
                            } else {
                                i = 0;
                            }
                            arrayListPlus = CollectionsKt.plus((Collection) workflowState.basicChecks, (Iterable) workflowState.checks);
                            if (arrayListPlus.isEmpty()) {
                                i3 = i;
                            } else {
                                size = arrayListPlus.size();
                                i2 = i;
                                while (true) {
                                    if (i2 < size) {
                                        Object obj13 = arrayListPlus.get(i2);
                                        i2++;
                                        check = (Check) obj13;
                                        if (check.ok) {
                                        }
                                    } else {
                                        i3 = i;
                                    }
                                }
                            }
                            if (journey2 != Journey.Choose) {
                                WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda18112 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 1);
                                workflowUiKt$$ExternalSyntheticLambda18112.f$0 = repairStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda18112.f$1 = function9;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "unsupported_support", new ComposableLambdaImpl(1573169884, workflowUiKt$$ExternalSyntheticLambda18112, true));
                            }
                            return Unit.INSTANCE;
                        case 5:
                            if (engineResume.getSupportOnly()) {
                                WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda18113 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 0);
                                workflowUiKt$$ExternalSyntheticLambda18113.f$0 = repairStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda18113.f$1 = function9;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "engine_support", new ComposableLambdaImpl(-928515535, workflowUiKt$$ExternalSyntheticLambda18113, true));
                            } else if (workflowState.vivoPostFixRetryable) {
                                if (workflowState.preservationReviewPending) {
                                    errorKind = errorKind2;
                                    iOrdinal = flashStepSlice.installStage.ordinal();
                                    if (iOrdinal == 0) {
                                        if (romProfile.getSimLockUpgrade()) {
                                            WorkflowUiKt$$ExternalSyntheticLambda174 workflowUiKt$$ExternalSyntheticLambda1718 = new WorkflowUiKt$$ExternalSyntheticLambda174((byte) 11);
                                            workflowUiKt$$ExternalSyntheticLambda1718.f$0 = workflowState;
                                            workflowUiKt$$ExternalSyntheticLambda1718.f$1 = function6;
                                            VarHandle.storeStoreFence();
                                            WorkflowUiKt.card(lazyListIntervalContent, "sim_prerequisite", new ComposableLambdaImpl(211764428, workflowUiKt$$ExternalSyntheticLambda1718, true));
                                        }
                                        if (!ArraysKt.toSet(new ErrorKind[]{ErrorKind.RootRestart, ErrorKind.ManualRestart}).contains(errorKind)) {
                                            WorkflowUiKt$$ExternalSyntheticLambda148 workflowUiKt$$ExternalSyntheticLambda1410 = new WorkflowUiKt$$ExternalSyntheticLambda148((byte) 18);
                                            workflowUiKt$$ExternalSyntheticLambda1410.f$0 = workflowState;
                                            workflowUiKt$$ExternalSyntheticLambda1410.f$2 = flashStepSlice;
                                            workflowUiKt$$ExternalSyntheticLambda1410.f$1 = elapsedTimerSlice2;
                                            VarHandle.storeStoreFence();
                                            WorkflowUiKt.card(lazyListIntervalContent, "root_wait", new ComposableLambdaImpl(-797568843, workflowUiKt$$ExternalSyntheticLambda1410, true));
                                        }
                                        if (!workflowState.busy) {
                                            WorkflowUiKt$$ExternalSyntheticLambda191 workflowUiKt$$ExternalSyntheticLambda197 = new WorkflowUiKt$$ExternalSyntheticLambda191((byte) 0);
                                            workflowUiKt$$ExternalSyntheticLambda197.f$0 = chooseStepSlice;
                                            workflowUiKt$$ExternalSyntheticLambda197.f$1 = function15;
                                            VarHandle.storeStoreFence();
                                            WorkflowUiKt.card(lazyListIntervalContent, "rescue", new ComposableLambdaImpl(1412599956, workflowUiKt$$ExternalSyntheticLambda197, true));
                                        }
                                    } else if (iOrdinal == 1) {
                                        if (romProfile.getUsesUeFlowUi()) {
                                            WorkflowUiKt$$ExternalSyntheticLambda192 workflowUiKt$$ExternalSyntheticLambda198 = new WorkflowUiKt$$ExternalSyntheticLambda192((byte) 0);
                                            workflowUiKt$$ExternalSyntheticLambda198.f$0 = workflowState;
                                            workflowUiKt$$ExternalSyntheticLambda198.f$1 = z12;
                                            workflowUiKt$$ExternalSyntheticLambda198.f$2 = function11;
                                            VarHandle.storeStoreFence();
                                            WorkflowUiKt.card(lazyListIntervalContent, "review", new ComposableLambdaImpl(545037837, workflowUiKt$$ExternalSyntheticLambda198, true));
                                            r15 = 1;
                                        } else {
                                            if (workflowState.writesEnabled) {
                                                WorkflowUiKt$$ExternalSyntheticLambda194 workflowUiKt$$ExternalSyntheticLambda199 = new WorkflowUiKt$$ExternalSyntheticLambda194((byte) 0);
                                                workflowUiKt$$ExternalSyntheticLambda199.f$0 = flashStepSlice;
                                                workflowUiKt$$ExternalSyntheticLambda199.f$1 = z12;
                                                workflowUiKt$$ExternalSyntheticLambda199.f$2 = function11;
                                                VarHandle.storeStoreFence();
                                                WorkflowUiKt.card(lazyListIntervalContent, "backup", new ComposableLambdaImpl(-1412007191, workflowUiKt$$ExternalSyntheticLambda199, true));
                                            }
                                            WorkflowUiKt$$ExternalSyntheticLambda195 workflowUiKt$$ExternalSyntheticLambda1910 = new WorkflowUiKt$$ExternalSyntheticLambda195((byte) 0);
                                            workflowUiKt$$ExternalSyntheticLambda1910.f$0 = flashStepSlice;
                                            workflowUiKt$$ExternalSyntheticLambda1910.f$1 = workflowState;
                                            VarHandle.storeStoreFence();
                                            r15 = 1;
                                            WorkflowUiKt.card(lazyListIntervalContent, "review", new ComposableLambdaImpl(1673746532, workflowUiKt$$ExternalSyntheticLambda1910, true));
                                        }
                                        if (workflowState.getShowsRescueChoice()) {
                                            WorkflowUiKt$$ExternalSyntheticLambda191 workflowUiKt$$ExternalSyntheticLambda1911 = new WorkflowUiKt$$ExternalSyntheticLambda191(r15);
                                            workflowUiKt$$ExternalSyntheticLambda1911.f$0 = chooseStepSlice;
                                            workflowUiKt$$ExternalSyntheticLambda1911.f$1 = function15;
                                            VarHandle.storeStoreFence();
                                            WorkflowUiKt.card(lazyListIntervalContent, "rescue", new ComposableLambdaImpl(-464295434, workflowUiKt$$ExternalSyntheticLambda1911, r15));
                                        }
                                    } else if (iOrdinal == 2) {
                                        WorkflowUiKt$$ExternalSyntheticLambda188 workflowUiKt$$ExternalSyntheticLambda18114 = new WorkflowUiKt$$ExternalSyntheticLambda188((byte) 1);
                                        workflowUiKt$$ExternalSyntheticLambda18114.f$1 = flashStepSlice;
                                        workflowUiKt$$ExternalSyntheticLambda18114.f$2 = elapsedTimerSlice2;
                                        workflowUiKt$$ExternalSyntheticLambda18114.f$0 = workflowState;
                                        workflowUiKt$$ExternalSyntheticLambda18114.f$3 = function9;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(393052105, workflowUiKt$$ExternalSyntheticLambda18114, true));
                                    } else if (iOrdinal != 3) {
                                        if (iOrdinal == 4) {
                                            WorkflowUiKt$$ExternalSyntheticLambda188 workflowUiKt$$ExternalSyntheticLambda18115 = new WorkflowUiKt$$ExternalSyntheticLambda188((byte) 1);
                                            workflowUiKt$$ExternalSyntheticLambda18115.f$1 = flashStepSlice;
                                            workflowUiKt$$ExternalSyntheticLambda18115.f$2 = elapsedTimerSlice2;
                                            workflowUiKt$$ExternalSyntheticLambda18115.f$0 = workflowState;
                                            workflowUiKt$$ExternalSyntheticLambda18115.f$3 = function9;
                                            VarHandle.storeStoreFence();
                                            WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(393052105, workflowUiKt$$ExternalSyntheticLambda18115, true));
                                        } else {
                                            if (iOrdinal != 5) {
                                                ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                                                return null;
                                            }
                                            WorkflowUiKt.card(lazyListIntervalContent, "preservation_ready", KitKt.f75lambda$80170416);
                                        }
                                    } else if (romProfile.getUsesUeFlowUi()) {
                                        if (z17) {
                                            WorkflowUiKt.card(lazyListIntervalContent, "consent_block", KitKt.f69lambda$670308908);
                                        }
                                        WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda59 = new WorkflowUiKt$$ExternalSyntheticLambda52(b);
                                        workflowUiKt$$ExternalSyntheticLambda59.f$0 = workflowState;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "resume", new ComposableLambdaImpl(1211584655, workflowUiKt$$ExternalSyntheticLambda59, true));
                                    } else {
                                        WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda510 = new WorkflowUiKt$$ExternalSyntheticLambda52((byte) 17);
                                        workflowUiKt$$ExternalSyntheticLambda510.f$0 = workflowState;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "resume", new ComposableLambdaImpl(-1954673946, workflowUiKt$$ExternalSyntheticLambda510, true));
                                        if (z17) {
                                            WorkflowUiKt.card(lazyListIntervalContent, "consent_block", KitKt.f71lambda$745460373);
                                        }
                                        WorkflowUiKt$$ExternalSyntheticLambda200 workflowUiKt$$ExternalSyntheticLambda201 = new WorkflowUiKt$$ExternalSyntheticLambda200((byte) 0);
                                        workflowUiKt$$ExternalSyntheticLambda201.f$0 = flashStepSlice;
                                        workflowUiKt$$ExternalSyntheticLambda201.f$1 = elapsedTimerSlice2;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(132213519, workflowUiKt$$ExternalSyntheticLambda201, true));
                                    }
                                } else {
                                    errorKind = errorKind2;
                                    iOrdinal = flashStepSlice.installStage.ordinal();
                                    if (iOrdinal == 0) {
                                        if (romProfile.getSimLockUpgrade()) {
                                            WorkflowUiKt$$ExternalSyntheticLambda174 workflowUiKt$$ExternalSyntheticLambda1719 = new WorkflowUiKt$$ExternalSyntheticLambda174((byte) 11);
                                            workflowUiKt$$ExternalSyntheticLambda1719.f$0 = workflowState;
                                            workflowUiKt$$ExternalSyntheticLambda1719.f$1 = function6;
                                            VarHandle.storeStoreFence();
                                            WorkflowUiKt.card(lazyListIntervalContent, "sim_prerequisite", new ComposableLambdaImpl(211764428, workflowUiKt$$ExternalSyntheticLambda1719, true));
                                        }
                                        if (!ArraysKt.toSet(new ErrorKind[]{ErrorKind.RootRestart, ErrorKind.ManualRestart}).contains(errorKind)) {
                                            WorkflowUiKt$$ExternalSyntheticLambda148 workflowUiKt$$ExternalSyntheticLambda1411 = new WorkflowUiKt$$ExternalSyntheticLambda148((byte) 18);
                                            workflowUiKt$$ExternalSyntheticLambda1411.f$0 = workflowState;
                                            workflowUiKt$$ExternalSyntheticLambda1411.f$2 = flashStepSlice;
                                            workflowUiKt$$ExternalSyntheticLambda1411.f$1 = elapsedTimerSlice2;
                                            VarHandle.storeStoreFence();
                                            WorkflowUiKt.card(lazyListIntervalContent, "root_wait", new ComposableLambdaImpl(-797568843, workflowUiKt$$ExternalSyntheticLambda1411, true));
                                        }
                                        if (!workflowState.busy) {
                                            WorkflowUiKt$$ExternalSyntheticLambda191 workflowUiKt$$ExternalSyntheticLambda1912 = new WorkflowUiKt$$ExternalSyntheticLambda191((byte) 0);
                                            workflowUiKt$$ExternalSyntheticLambda1912.f$0 = chooseStepSlice;
                                            workflowUiKt$$ExternalSyntheticLambda1912.f$1 = function15;
                                            VarHandle.storeStoreFence();
                                            WorkflowUiKt.card(lazyListIntervalContent, "rescue", new ComposableLambdaImpl(1412599956, workflowUiKt$$ExternalSyntheticLambda1912, true));
                                        }
                                    } else if (iOrdinal == 1) {
                                        if (romProfile.getUsesUeFlowUi()) {
                                            WorkflowUiKt$$ExternalSyntheticLambda192 workflowUiKt$$ExternalSyntheticLambda1913 = new WorkflowUiKt$$ExternalSyntheticLambda192((byte) 0);
                                            workflowUiKt$$ExternalSyntheticLambda1913.f$0 = workflowState;
                                            workflowUiKt$$ExternalSyntheticLambda1913.f$1 = z12;
                                            workflowUiKt$$ExternalSyntheticLambda1913.f$2 = function11;
                                            VarHandle.storeStoreFence();
                                            WorkflowUiKt.card(lazyListIntervalContent, "review", new ComposableLambdaImpl(545037837, workflowUiKt$$ExternalSyntheticLambda1913, true));
                                            r15 = 1;
                                        } else {
                                            if (workflowState.writesEnabled) {
                                                WorkflowUiKt$$ExternalSyntheticLambda194 workflowUiKt$$ExternalSyntheticLambda1914 = new WorkflowUiKt$$ExternalSyntheticLambda194((byte) 0);
                                                workflowUiKt$$ExternalSyntheticLambda1914.f$0 = flashStepSlice;
                                                workflowUiKt$$ExternalSyntheticLambda1914.f$1 = z12;
                                                workflowUiKt$$ExternalSyntheticLambda1914.f$2 = function11;
                                                VarHandle.storeStoreFence();
                                                WorkflowUiKt.card(lazyListIntervalContent, "backup", new ComposableLambdaImpl(-1412007191, workflowUiKt$$ExternalSyntheticLambda1914, true));
                                            }
                                            WorkflowUiKt$$ExternalSyntheticLambda195 workflowUiKt$$ExternalSyntheticLambda1915 = new WorkflowUiKt$$ExternalSyntheticLambda195((byte) 0);
                                            workflowUiKt$$ExternalSyntheticLambda1915.f$0 = flashStepSlice;
                                            workflowUiKt$$ExternalSyntheticLambda1915.f$1 = workflowState;
                                            VarHandle.storeStoreFence();
                                            r15 = 1;
                                            WorkflowUiKt.card(lazyListIntervalContent, "review", new ComposableLambdaImpl(1673746532, workflowUiKt$$ExternalSyntheticLambda1915, true));
                                        }
                                        if (workflowState.getShowsRescueChoice()) {
                                            WorkflowUiKt$$ExternalSyntheticLambda191 workflowUiKt$$ExternalSyntheticLambda1916 = new WorkflowUiKt$$ExternalSyntheticLambda191(r15);
                                            workflowUiKt$$ExternalSyntheticLambda1916.f$0 = chooseStepSlice;
                                            workflowUiKt$$ExternalSyntheticLambda1916.f$1 = function15;
                                            VarHandle.storeStoreFence();
                                            WorkflowUiKt.card(lazyListIntervalContent, "rescue", new ComposableLambdaImpl(-464295434, workflowUiKt$$ExternalSyntheticLambda1916, r15));
                                        }
                                    } else if (iOrdinal == 2) {
                                        WorkflowUiKt$$ExternalSyntheticLambda188 workflowUiKt$$ExternalSyntheticLambda18116 = new WorkflowUiKt$$ExternalSyntheticLambda188((byte) 1);
                                        workflowUiKt$$ExternalSyntheticLambda18116.f$1 = flashStepSlice;
                                        workflowUiKt$$ExternalSyntheticLambda18116.f$2 = elapsedTimerSlice2;
                                        workflowUiKt$$ExternalSyntheticLambda18116.f$0 = workflowState;
                                        workflowUiKt$$ExternalSyntheticLambda18116.f$3 = function9;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(393052105, workflowUiKt$$ExternalSyntheticLambda18116, true));
                                    } else if (iOrdinal != 3) {
                                        if (iOrdinal == 4) {
                                            WorkflowUiKt$$ExternalSyntheticLambda188 workflowUiKt$$ExternalSyntheticLambda18117 = new WorkflowUiKt$$ExternalSyntheticLambda188((byte) 1);
                                            workflowUiKt$$ExternalSyntheticLambda18117.f$1 = flashStepSlice;
                                            workflowUiKt$$ExternalSyntheticLambda18117.f$2 = elapsedTimerSlice2;
                                            workflowUiKt$$ExternalSyntheticLambda18117.f$0 = workflowState;
                                            workflowUiKt$$ExternalSyntheticLambda18117.f$3 = function9;
                                            VarHandle.storeStoreFence();
                                            WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(393052105, workflowUiKt$$ExternalSyntheticLambda18117, true));
                                        } else {
                                            if (iOrdinal != 5) {
                                                ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                                                return null;
                                            }
                                            WorkflowUiKt.card(lazyListIntervalContent, "preservation_ready", KitKt.f75lambda$80170416);
                                        }
                                    } else if (romProfile.getUsesUeFlowUi()) {
                                        if (z17) {
                                            WorkflowUiKt.card(lazyListIntervalContent, "consent_block", KitKt.f69lambda$670308908);
                                        }
                                        WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda511 = new WorkflowUiKt$$ExternalSyntheticLambda52(b);
                                        workflowUiKt$$ExternalSyntheticLambda511.f$0 = workflowState;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "resume", new ComposableLambdaImpl(1211584655, workflowUiKt$$ExternalSyntheticLambda511, true));
                                    } else {
                                        WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda512 = new WorkflowUiKt$$ExternalSyntheticLambda52((byte) 17);
                                        workflowUiKt$$ExternalSyntheticLambda512.f$0 = workflowState;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "resume", new ComposableLambdaImpl(-1954673946, workflowUiKt$$ExternalSyntheticLambda512, true));
                                        if (z17) {
                                            WorkflowUiKt.card(lazyListIntervalContent, "consent_block", KitKt.f71lambda$745460373);
                                        }
                                        WorkflowUiKt$$ExternalSyntheticLambda200 workflowUiKt$$ExternalSyntheticLambda202 = new WorkflowUiKt$$ExternalSyntheticLambda200((byte) 0);
                                        workflowUiKt$$ExternalSyntheticLambda202.f$0 = flashStepSlice;
                                        workflowUiKt$$ExternalSyntheticLambda202.f$1 = elapsedTimerSlice2;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(132213519, workflowUiKt$$ExternalSyntheticLambda202, true));
                                    }
                                }
                            } else if (workflowState.preservationReviewPending) {
                                errorKind = errorKind2;
                                iOrdinal = flashStepSlice.installStage.ordinal();
                                if (iOrdinal == 0) {
                                    if (romProfile.getSimLockUpgrade()) {
                                        WorkflowUiKt$$ExternalSyntheticLambda174 workflowUiKt$$ExternalSyntheticLambda17110 = new WorkflowUiKt$$ExternalSyntheticLambda174((byte) 11);
                                        workflowUiKt$$ExternalSyntheticLambda17110.f$0 = workflowState;
                                        workflowUiKt$$ExternalSyntheticLambda17110.f$1 = function6;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "sim_prerequisite", new ComposableLambdaImpl(211764428, workflowUiKt$$ExternalSyntheticLambda17110, true));
                                    }
                                    if (!ArraysKt.toSet(new ErrorKind[]{ErrorKind.RootRestart, ErrorKind.ManualRestart}).contains(errorKind)) {
                                        WorkflowUiKt$$ExternalSyntheticLambda148 workflowUiKt$$ExternalSyntheticLambda1412 = new WorkflowUiKt$$ExternalSyntheticLambda148((byte) 18);
                                        workflowUiKt$$ExternalSyntheticLambda1412.f$0 = workflowState;
                                        workflowUiKt$$ExternalSyntheticLambda1412.f$2 = flashStepSlice;
                                        workflowUiKt$$ExternalSyntheticLambda1412.f$1 = elapsedTimerSlice2;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "root_wait", new ComposableLambdaImpl(-797568843, workflowUiKt$$ExternalSyntheticLambda1412, true));
                                    }
                                    if (!workflowState.busy) {
                                        WorkflowUiKt$$ExternalSyntheticLambda191 workflowUiKt$$ExternalSyntheticLambda1917 = new WorkflowUiKt$$ExternalSyntheticLambda191((byte) 0);
                                        workflowUiKt$$ExternalSyntheticLambda1917.f$0 = chooseStepSlice;
                                        workflowUiKt$$ExternalSyntheticLambda1917.f$1 = function15;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "rescue", new ComposableLambdaImpl(1412599956, workflowUiKt$$ExternalSyntheticLambda1917, true));
                                    }
                                } else if (iOrdinal == 1) {
                                    if (romProfile.getUsesUeFlowUi()) {
                                        WorkflowUiKt$$ExternalSyntheticLambda192 workflowUiKt$$ExternalSyntheticLambda1918 = new WorkflowUiKt$$ExternalSyntheticLambda192((byte) 0);
                                        workflowUiKt$$ExternalSyntheticLambda1918.f$0 = workflowState;
                                        workflowUiKt$$ExternalSyntheticLambda1918.f$1 = z12;
                                        workflowUiKt$$ExternalSyntheticLambda1918.f$2 = function11;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "review", new ComposableLambdaImpl(545037837, workflowUiKt$$ExternalSyntheticLambda1918, true));
                                        r15 = 1;
                                    } else {
                                        if (workflowState.writesEnabled) {
                                            WorkflowUiKt$$ExternalSyntheticLambda194 workflowUiKt$$ExternalSyntheticLambda1919 = new WorkflowUiKt$$ExternalSyntheticLambda194((byte) 0);
                                            workflowUiKt$$ExternalSyntheticLambda1919.f$0 = flashStepSlice;
                                            workflowUiKt$$ExternalSyntheticLambda1919.f$1 = z12;
                                            workflowUiKt$$ExternalSyntheticLambda1919.f$2 = function11;
                                            VarHandle.storeStoreFence();
                                            WorkflowUiKt.card(lazyListIntervalContent, "backup", new ComposableLambdaImpl(-1412007191, workflowUiKt$$ExternalSyntheticLambda1919, true));
                                        }
                                        WorkflowUiKt$$ExternalSyntheticLambda195 workflowUiKt$$ExternalSyntheticLambda19110 = new WorkflowUiKt$$ExternalSyntheticLambda195((byte) 0);
                                        workflowUiKt$$ExternalSyntheticLambda19110.f$0 = flashStepSlice;
                                        workflowUiKt$$ExternalSyntheticLambda19110.f$1 = workflowState;
                                        VarHandle.storeStoreFence();
                                        r15 = 1;
                                        WorkflowUiKt.card(lazyListIntervalContent, "review", new ComposableLambdaImpl(1673746532, workflowUiKt$$ExternalSyntheticLambda19110, true));
                                    }
                                    if (workflowState.getShowsRescueChoice()) {
                                        WorkflowUiKt$$ExternalSyntheticLambda191 workflowUiKt$$ExternalSyntheticLambda19111 = new WorkflowUiKt$$ExternalSyntheticLambda191(r15);
                                        workflowUiKt$$ExternalSyntheticLambda19111.f$0 = chooseStepSlice;
                                        workflowUiKt$$ExternalSyntheticLambda19111.f$1 = function15;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "rescue", new ComposableLambdaImpl(-464295434, workflowUiKt$$ExternalSyntheticLambda19111, r15));
                                    }
                                } else if (iOrdinal == 2) {
                                    WorkflowUiKt$$ExternalSyntheticLambda188 workflowUiKt$$ExternalSyntheticLambda18118 = new WorkflowUiKt$$ExternalSyntheticLambda188((byte) 1);
                                    workflowUiKt$$ExternalSyntheticLambda18118.f$1 = flashStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda18118.f$2 = elapsedTimerSlice2;
                                    workflowUiKt$$ExternalSyntheticLambda18118.f$0 = workflowState;
                                    workflowUiKt$$ExternalSyntheticLambda18118.f$3 = function9;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(393052105, workflowUiKt$$ExternalSyntheticLambda18118, true));
                                } else if (iOrdinal != 3) {
                                    if (iOrdinal == 4) {
                                        WorkflowUiKt$$ExternalSyntheticLambda188 workflowUiKt$$ExternalSyntheticLambda18119 = new WorkflowUiKt$$ExternalSyntheticLambda188((byte) 1);
                                        workflowUiKt$$ExternalSyntheticLambda18119.f$1 = flashStepSlice;
                                        workflowUiKt$$ExternalSyntheticLambda18119.f$2 = elapsedTimerSlice2;
                                        workflowUiKt$$ExternalSyntheticLambda18119.f$0 = workflowState;
                                        workflowUiKt$$ExternalSyntheticLambda18119.f$3 = function9;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(393052105, workflowUiKt$$ExternalSyntheticLambda18119, true));
                                    } else {
                                        if (iOrdinal != 5) {
                                            ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                                            return null;
                                        }
                                        WorkflowUiKt.card(lazyListIntervalContent, "preservation_ready", KitKt.f75lambda$80170416);
                                    }
                                } else if (romProfile.getUsesUeFlowUi()) {
                                    if (z17) {
                                        WorkflowUiKt.card(lazyListIntervalContent, "consent_block", KitKt.f69lambda$670308908);
                                    }
                                    WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda513 = new WorkflowUiKt$$ExternalSyntheticLambda52(b);
                                    workflowUiKt$$ExternalSyntheticLambda513.f$0 = workflowState;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "resume", new ComposableLambdaImpl(1211584655, workflowUiKt$$ExternalSyntheticLambda513, true));
                                } else {
                                    WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda514 = new WorkflowUiKt$$ExternalSyntheticLambda52((byte) 17);
                                    workflowUiKt$$ExternalSyntheticLambda514.f$0 = workflowState;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "resume", new ComposableLambdaImpl(-1954673946, workflowUiKt$$ExternalSyntheticLambda514, true));
                                    if (z17) {
                                        WorkflowUiKt.card(lazyListIntervalContent, "consent_block", KitKt.f71lambda$745460373);
                                    }
                                    WorkflowUiKt$$ExternalSyntheticLambda200 workflowUiKt$$ExternalSyntheticLambda203 = new WorkflowUiKt$$ExternalSyntheticLambda200((byte) 0);
                                    workflowUiKt$$ExternalSyntheticLambda203.f$0 = flashStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda203.f$1 = elapsedTimerSlice2;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(132213519, workflowUiKt$$ExternalSyntheticLambda203, true));
                                }
                            } else {
                                errorKind = errorKind2;
                                iOrdinal = flashStepSlice.installStage.ordinal();
                                if (iOrdinal == 0) {
                                    if (romProfile.getSimLockUpgrade()) {
                                        WorkflowUiKt$$ExternalSyntheticLambda174 workflowUiKt$$ExternalSyntheticLambda17111 = new WorkflowUiKt$$ExternalSyntheticLambda174((byte) 11);
                                        workflowUiKt$$ExternalSyntheticLambda17111.f$0 = workflowState;
                                        workflowUiKt$$ExternalSyntheticLambda17111.f$1 = function6;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "sim_prerequisite", new ComposableLambdaImpl(211764428, workflowUiKt$$ExternalSyntheticLambda17111, true));
                                    }
                                    if (!ArraysKt.toSet(new ErrorKind[]{ErrorKind.RootRestart, ErrorKind.ManualRestart}).contains(errorKind)) {
                                        WorkflowUiKt$$ExternalSyntheticLambda148 workflowUiKt$$ExternalSyntheticLambda1413 = new WorkflowUiKt$$ExternalSyntheticLambda148((byte) 18);
                                        workflowUiKt$$ExternalSyntheticLambda1413.f$0 = workflowState;
                                        workflowUiKt$$ExternalSyntheticLambda1413.f$2 = flashStepSlice;
                                        workflowUiKt$$ExternalSyntheticLambda1413.f$1 = elapsedTimerSlice2;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "root_wait", new ComposableLambdaImpl(-797568843, workflowUiKt$$ExternalSyntheticLambda1413, true));
                                    }
                                    if (!workflowState.busy) {
                                        WorkflowUiKt$$ExternalSyntheticLambda191 workflowUiKt$$ExternalSyntheticLambda19112 = new WorkflowUiKt$$ExternalSyntheticLambda191((byte) 0);
                                        workflowUiKt$$ExternalSyntheticLambda19112.f$0 = chooseStepSlice;
                                        workflowUiKt$$ExternalSyntheticLambda19112.f$1 = function15;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "rescue", new ComposableLambdaImpl(1412599956, workflowUiKt$$ExternalSyntheticLambda19112, true));
                                    }
                                } else if (iOrdinal == 1) {
                                    if (romProfile.getUsesUeFlowUi()) {
                                        WorkflowUiKt$$ExternalSyntheticLambda192 workflowUiKt$$ExternalSyntheticLambda19113 = new WorkflowUiKt$$ExternalSyntheticLambda192((byte) 0);
                                        workflowUiKt$$ExternalSyntheticLambda19113.f$0 = workflowState;
                                        workflowUiKt$$ExternalSyntheticLambda19113.f$1 = z12;
                                        workflowUiKt$$ExternalSyntheticLambda19113.f$2 = function11;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "review", new ComposableLambdaImpl(545037837, workflowUiKt$$ExternalSyntheticLambda19113, true));
                                        r15 = 1;
                                    } else {
                                        if (workflowState.writesEnabled) {
                                            WorkflowUiKt$$ExternalSyntheticLambda194 workflowUiKt$$ExternalSyntheticLambda19114 = new WorkflowUiKt$$ExternalSyntheticLambda194((byte) 0);
                                            workflowUiKt$$ExternalSyntheticLambda19114.f$0 = flashStepSlice;
                                            workflowUiKt$$ExternalSyntheticLambda19114.f$1 = z12;
                                            workflowUiKt$$ExternalSyntheticLambda19114.f$2 = function11;
                                            VarHandle.storeStoreFence();
                                            WorkflowUiKt.card(lazyListIntervalContent, "backup", new ComposableLambdaImpl(-1412007191, workflowUiKt$$ExternalSyntheticLambda19114, true));
                                        }
                                        WorkflowUiKt$$ExternalSyntheticLambda195 workflowUiKt$$ExternalSyntheticLambda19115 = new WorkflowUiKt$$ExternalSyntheticLambda195((byte) 0);
                                        workflowUiKt$$ExternalSyntheticLambda19115.f$0 = flashStepSlice;
                                        workflowUiKt$$ExternalSyntheticLambda19115.f$1 = workflowState;
                                        VarHandle.storeStoreFence();
                                        r15 = 1;
                                        WorkflowUiKt.card(lazyListIntervalContent, "review", new ComposableLambdaImpl(1673746532, workflowUiKt$$ExternalSyntheticLambda19115, true));
                                    }
                                    if (workflowState.getShowsRescueChoice()) {
                                        WorkflowUiKt$$ExternalSyntheticLambda191 workflowUiKt$$ExternalSyntheticLambda19116 = new WorkflowUiKt$$ExternalSyntheticLambda191(r15);
                                        workflowUiKt$$ExternalSyntheticLambda19116.f$0 = chooseStepSlice;
                                        workflowUiKt$$ExternalSyntheticLambda19116.f$1 = function15;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "rescue", new ComposableLambdaImpl(-464295434, workflowUiKt$$ExternalSyntheticLambda19116, r15));
                                    }
                                } else if (iOrdinal == 2) {
                                    WorkflowUiKt$$ExternalSyntheticLambda188 workflowUiKt$$ExternalSyntheticLambda181110 = new WorkflowUiKt$$ExternalSyntheticLambda188((byte) 1);
                                    workflowUiKt$$ExternalSyntheticLambda181110.f$1 = flashStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda181110.f$2 = elapsedTimerSlice2;
                                    workflowUiKt$$ExternalSyntheticLambda181110.f$0 = workflowState;
                                    workflowUiKt$$ExternalSyntheticLambda181110.f$3 = function9;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(393052105, workflowUiKt$$ExternalSyntheticLambda181110, true));
                                } else if (iOrdinal != 3) {
                                    if (iOrdinal == 4) {
                                        WorkflowUiKt$$ExternalSyntheticLambda188 workflowUiKt$$ExternalSyntheticLambda181111 = new WorkflowUiKt$$ExternalSyntheticLambda188((byte) 1);
                                        workflowUiKt$$ExternalSyntheticLambda181111.f$1 = flashStepSlice;
                                        workflowUiKt$$ExternalSyntheticLambda181111.f$2 = elapsedTimerSlice2;
                                        workflowUiKt$$ExternalSyntheticLambda181111.f$0 = workflowState;
                                        workflowUiKt$$ExternalSyntheticLambda181111.f$3 = function9;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(393052105, workflowUiKt$$ExternalSyntheticLambda181111, true));
                                    } else {
                                        if (iOrdinal != 5) {
                                            ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                                            return null;
                                        }
                                        WorkflowUiKt.card(lazyListIntervalContent, "preservation_ready", KitKt.f75lambda$80170416);
                                    }
                                } else if (romProfile.getUsesUeFlowUi()) {
                                    if (z17) {
                                        WorkflowUiKt.card(lazyListIntervalContent, "consent_block", KitKt.f69lambda$670308908);
                                    }
                                    WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda515 = new WorkflowUiKt$$ExternalSyntheticLambda52(b);
                                    workflowUiKt$$ExternalSyntheticLambda515.f$0 = workflowState;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "resume", new ComposableLambdaImpl(1211584655, workflowUiKt$$ExternalSyntheticLambda515, true));
                                } else {
                                    WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda516 = new WorkflowUiKt$$ExternalSyntheticLambda52((byte) 17);
                                    workflowUiKt$$ExternalSyntheticLambda516.f$0 = workflowState;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "resume", new ComposableLambdaImpl(-1954673946, workflowUiKt$$ExternalSyntheticLambda516, true));
                                    if (z17) {
                                        WorkflowUiKt.card(lazyListIntervalContent, "consent_block", KitKt.f71lambda$745460373);
                                    }
                                    WorkflowUiKt$$ExternalSyntheticLambda200 workflowUiKt$$ExternalSyntheticLambda204 = new WorkflowUiKt$$ExternalSyntheticLambda200((byte) 0);
                                    workflowUiKt$$ExternalSyntheticLambda204.f$0 = flashStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda204.f$1 = elapsedTimerSlice2;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(132213519, workflowUiKt$$ExternalSyntheticLambda204, true));
                                }
                            }
                            z6 = z5;
                            if (z6) {
                                i = 0;
                            } else {
                                i = 0;
                            }
                            arrayListPlus = CollectionsKt.plus((Collection) workflowState.basicChecks, (Iterable) workflowState.checks);
                            if (arrayListPlus.isEmpty()) {
                                i3 = i;
                            } else {
                                size = arrayListPlus.size();
                                i2 = i;
                                while (true) {
                                    if (i2 < size) {
                                        Object obj14 = arrayListPlus.get(i2);
                                        i2++;
                                        check = (Check) obj14;
                                        if (check.ok) {
                                        }
                                    } else {
                                        i3 = i;
                                    }
                                }
                            }
                            if (journey2 != Journey.Choose) {
                                WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda181112 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 1);
                                workflowUiKt$$ExternalSyntheticLambda181112.f$0 = repairStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda181112.f$1 = function9;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "unsupported_support", new ComposableLambdaImpl(1573169884, workflowUiKt$$ExternalSyntheticLambda181112, true));
                            }
                            return Unit.INSTANCE;
                        case 6:
                            WorkflowUiKt$$ExternalSyntheticLambda174 workflowUiKt$$ExternalSyntheticLambda17112 = new WorkflowUiKt$$ExternalSyntheticLambda174((byte) 12);
                            workflowUiKt$$ExternalSyntheticLambda17112.f$0 = workflowState;
                            workflowUiKt$$ExternalSyntheticLambda17112.f$1 = function9;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "result", new ComposableLambdaImpl(185651437, workflowUiKt$$ExternalSyntheticLambda17112, true));
                            if (workflowState.completionBoot == CompletionBoot.NeedsSupport) {
                                WorkflowUiKt$$ExternalSyntheticLambda40 workflowUiKt$$ExternalSyntheticLambda42 = new WorkflowUiKt$$ExternalSyntheticLambda40((byte) 2);
                                workflowUiKt$$ExternalSyntheticLambda42.f$0 = workflowState;
                                workflowUiKt$$ExternalSyntheticLambda42.f$1 = elapsedTimerSlice2;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "boot_diagnostic", new ComposableLambdaImpl(497269298, workflowUiKt$$ExternalSyntheticLambda42, true));
                            }
                            if (workflowState.keepRecovery.length() > 0) {
                                WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda517 = new WorkflowUiKt$$ExternalSyntheticLambda52(b6);
                                workflowUiKt$$ExternalSyntheticLambda517.f$0 = workflowState;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "keep_recovery", new ComposableLambdaImpl(-1024173349, workflowUiKt$$ExternalSyntheticLambda517, true));
                            }
                            if (workflowState.keepArt.length() > 0) {
                                WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda518 = new WorkflowUiKt$$ExternalSyntheticLambda52((byte) 19);
                                workflowUiKt$$ExternalSyntheticLambda518.f$0 = workflowState;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "keep_art", new ComposableLambdaImpl(-512095238, workflowUiKt$$ExternalSyntheticLambda518, true));
                            }
                            if (!workflowState.keepUsers.isEmpty()) {
                                WorkflowUiKt$$ExternalSyntheticLambda174 workflowUiKt$$ExternalSyntheticLambda17113 = new WorkflowUiKt$$ExternalSyntheticLambda174((byte) 13);
                                workflowUiKt$$ExternalSyntheticLambda17113.f$0 = workflowState;
                                workflowUiKt$$ExternalSyntheticLambda17113.f$1 = function6;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "keep_users", new ComposableLambdaImpl(-17127, workflowUiKt$$ExternalSyntheticLambda17113, true));
                            }
                            if (!z8) {
                                WorkflowUiKt$$ExternalSyntheticLambda177 workflowUiKt$$ExternalSyntheticLambda17114 = new WorkflowUiKt$$ExternalSyntheticLambda177((byte) 7);
                                workflowUiKt$$ExternalSyntheticLambda17114.f$1 = workflowState;
                                workflowUiKt$$ExternalSyntheticLambda17114.f$2 = function5;
                                workflowUiKt$$ExternalSyntheticLambda17114.f$3 = function6;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "sim_connection", new ComposableLambdaImpl(512060984, workflowUiKt$$ExternalSyntheticLambda17114, true));
                            }
                            if (romProfile.getUsesUeFlowUi()) {
                                r16 = 1;
                            } else {
                                r16 = 1;
                            }
                            if (!romProfile.getUsesUeFlowUi()) {
                                WorkflowUiKt$$ExternalSyntheticLambda195 workflowUiKt$$ExternalSyntheticLambda1920 = new WorkflowUiKt$$ExternalSyntheticLambda195(r16);
                                workflowUiKt$$ExternalSyntheticLambda1920.f$0 = flashStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda1920.f$1 = workflowState;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "summary", new ComposableLambdaImpl(1536217206, workflowUiKt$$ExternalSyntheticLambda1920, r16));
                            }
                            z6 = z5;
                            if (z6) {
                                i = 0;
                            } else {
                                i = 0;
                            }
                            arrayListPlus = CollectionsKt.plus((Collection) workflowState.basicChecks, (Iterable) workflowState.checks);
                            if (arrayListPlus.isEmpty()) {
                                i3 = i;
                            } else {
                                size = arrayListPlus.size();
                                i2 = i;
                                while (true) {
                                    if (i2 < size) {
                                        Object obj15 = arrayListPlus.get(i2);
                                        i2++;
                                        check = (Check) obj15;
                                        if (check.ok) {
                                        }
                                    } else {
                                        i3 = i;
                                    }
                                }
                            }
                            if (journey2 != Journey.Choose) {
                                WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda181113 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 1);
                                workflowUiKt$$ExternalSyntheticLambda181113.f$0 = repairStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda181113.f$1 = function9;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "unsupported_support", new ComposableLambdaImpl(1573169884, workflowUiKt$$ExternalSyntheticLambda181113, true));
                            }
                            return Unit.INSTANCE;
                        default:
                            ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                            return null;
                    }
                }
                WorkflowUiKt$$ExternalSyntheticLambda177 workflowUiKt$$ExternalSyntheticLambda1720 = new WorkflowUiKt$$ExternalSyntheticLambda177((byte) 0);
                workflowUiKt$$ExternalSyntheticLambda1720.f$1 = workflowState;
                function5 = function8;
                workflowUiKt$$ExternalSyntheticLambda1720.f$2 = function5;
                function6 = function3;
                workflowUiKt$$ExternalSyntheticLambda1720.f$3 = function6;
                VarHandle.storeStoreFence();
                z5 = z2;
                WorkflowUiKt.card(lazyListIntervalContent, "session_connection", new ComposableLambdaImpl(-2058378210, workflowUiKt$$ExternalSyntheticLambda1720, true));
                screen = screen2;
                b6 = 18;
                switch (journey2.ordinal()) {
                    case ShellDaemon.$stable /* 0 */:
                        WorkflowUiKt$$ExternalSyntheticLambda179 workflowUiKt$$ExternalSyntheticLambda17115 = new WorkflowUiKt$$ExternalSyntheticLambda179((byte) 0);
                        workflowUiKt$$ExternalSyntheticLambda17115.f$1 = workflowState;
                        workflowUiKt$$ExternalSyntheticLambda17115.f$2 = function9;
                        workflowUiKt$$ExternalSyntheticLambda17115.f$3 = function11;
                        workflowUiKt$$ExternalSyntheticLambda17115.f$4 = function12;
                        workflowUiKt$$ExternalSyntheticLambda17115.f$5 = function13;
                        workflowUiKt$$ExternalSyntheticLambda17115.f$6 = function5;
                        z6 = z5;
                        workflowUiKt$$ExternalSyntheticLambda17115.f$7 = z6;
                        workflowUiKt$$ExternalSyntheticLambda17115.f$8 = function4;
                        VarHandle.storeStoreFence();
                        WorkflowUiKt.card(lazyListIntervalContent, "profiles", new ComposableLambdaImpl(1719493297, workflowUiKt$$ExternalSyntheticLambda17115, true));
                        if (z6) {
                            i = 0;
                        } else {
                            i = 0;
                        }
                        arrayListPlus = CollectionsKt.plus((Collection) workflowState.basicChecks, (Iterable) workflowState.checks);
                        if (arrayListPlus.isEmpty()) {
                            i3 = i;
                        } else {
                            size = arrayListPlus.size();
                            i2 = i;
                            while (true) {
                                if (i2 < size) {
                                    Object obj16 = arrayListPlus.get(i2);
                                    i2++;
                                    check = (Check) obj16;
                                    if (check.ok) {
                                    }
                                } else {
                                    i3 = i;
                                }
                            }
                        }
                        if (journey2 != Journey.Choose) {
                            WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda181114 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 1);
                            workflowUiKt$$ExternalSyntheticLambda181114.f$0 = repairStepSlice;
                            workflowUiKt$$ExternalSyntheticLambda181114.f$1 = function9;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "unsupported_support", new ComposableLambdaImpl(1573169884, workflowUiKt$$ExternalSyntheticLambda181114, true));
                        }
                        return Unit.INSTANCE;
                    case 1:
                        WorkflowUiKt$$ExternalSyntheticLambda184 workflowUiKt$$ExternalSyntheticLambda18120 = new WorkflowUiKt$$ExternalSyntheticLambda184((byte) 0);
                        workflowUiKt$$ExternalSyntheticLambda18120.f$0 = workflowState;
                        workflowUiKt$$ExternalSyntheticLambda18120.f$1 = function6;
                        workflowUiKt$$ExternalSyntheticLambda18120.f$2 = downloadStepSlice;
                        VarHandle.storeStoreFence();
                        WorkflowUiKt.card(lazyListIntervalContent, "checks", new ComposableLambdaImpl(203264234, workflowUiKt$$ExternalSyntheticLambda18120, true));
                        z6 = z5;
                        if (z6) {
                            i = 0;
                        } else {
                            i = 0;
                        }
                        arrayListPlus = CollectionsKt.plus((Collection) workflowState.basicChecks, (Iterable) workflowState.checks);
                        if (arrayListPlus.isEmpty()) {
                            i3 = i;
                        } else {
                            size = arrayListPlus.size();
                            i2 = i;
                            while (true) {
                                if (i2 < size) {
                                    Object obj17 = arrayListPlus.get(i2);
                                    i2++;
                                    check = (Check) obj17;
                                    if (check.ok) {
                                    }
                                } else {
                                    i3 = i;
                                }
                            }
                        }
                        if (journey2 != Journey.Choose) {
                            WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda181115 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 1);
                            workflowUiKt$$ExternalSyntheticLambda181115.f$0 = repairStepSlice;
                            workflowUiKt$$ExternalSyntheticLambda181115.f$1 = function9;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "unsupported_support", new ComposableLambdaImpl(1573169884, workflowUiKt$$ExternalSyntheticLambda181115, true));
                        }
                        return Unit.INSTANCE;
                    case 2:
                        if (!z8) {
                            WorkflowUiKt$$ExternalSyntheticLambda177 workflowUiKt$$ExternalSyntheticLambda17116 = new WorkflowUiKt$$ExternalSyntheticLambda177((byte) 5);
                            workflowUiKt$$ExternalSyntheticLambda17116.f$1 = workflowState;
                            workflowUiKt$$ExternalSyntheticLambda17116.f$2 = function5;
                            workflowUiKt$$ExternalSyntheticLambda17116.f$3 = function6;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "connection_guide", new ComposableLambdaImpl(-910902738, workflowUiKt$$ExternalSyntheticLambda17116, true));
                        }
                        if (z7) {
                            WorkflowUiKt$$ExternalSyntheticLambda183 workflowUiKt$$ExternalSyntheticLambda1822 = new WorkflowUiKt$$ExternalSyntheticLambda183((byte) 0);
                            workflowUiKt$$ExternalSyntheticLambda1822.f$1 = journey2;
                            workflowUiKt$$ExternalSyntheticLambda1822.f$2 = workflowState;
                            workflowUiKt$$ExternalSyntheticLambda1822.f$3 = function9;
                            workflowUiKt$$ExternalSyntheticLambda1822.f$4 = function4;
                            workflowUiKt$$ExternalSyntheticLambda1822.f$5 = repairStepSlice;
                            workflowUiKt$$ExternalSyntheticLambda1822.f$6 = z4;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "error", new ComposableLambdaImpl(1862621911, workflowUiKt$$ExternalSyntheticLambda1822, true));
                        }
                        z6 = z5;
                        if (z6) {
                            i = 0;
                        } else {
                            i = 0;
                        }
                        arrayListPlus = CollectionsKt.plus((Collection) workflowState.basicChecks, (Iterable) workflowState.checks);
                        if (arrayListPlus.isEmpty()) {
                            i3 = i;
                        } else {
                            size = arrayListPlus.size();
                            i2 = i;
                            while (true) {
                                if (i2 < size) {
                                    Object obj18 = arrayListPlus.get(i2);
                                    i2++;
                                    check = (Check) obj18;
                                    if (check.ok) {
                                    }
                                } else {
                                    i3 = i;
                                }
                            }
                        }
                        if (journey2 != Journey.Choose) {
                            WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda181116 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 1);
                            workflowUiKt$$ExternalSyntheticLambda181116.f$0 = repairStepSlice;
                            workflowUiKt$$ExternalSyntheticLambda181116.f$1 = function9;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "unsupported_support", new ComposableLambdaImpl(1573169884, workflowUiKt$$ExternalSyntheticLambda181116, true));
                        }
                        return Unit.INSTANCE;
                    case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                        if (screen != Screen.Prepare) {
                            WorkflowUiKt$$ExternalSyntheticLambda46 workflowUiKt$$ExternalSyntheticLambda49 = new WorkflowUiKt$$ExternalSyntheticLambda46((byte) 2);
                            workflowUiKt$$ExternalSyntheticLambda49.f$0 = workflowState;
                            workflowUiKt$$ExternalSyntheticLambda49.f$4 = cta;
                            workflowUiKt$$ExternalSyntheticLambda49.f$2 = function6;
                            workflowUiKt$$ExternalSyntheticLambda49.f$3 = downloadStepSlice;
                            workflowUiKt$$ExternalSyntheticLambda49.f$1 = elapsedTimerSlice2;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "prepare", new ComposableLambdaImpl(1958279725, workflowUiKt$$ExternalSyntheticLambda49, true));
                        } else {
                            WorkflowUiKt$$ExternalSyntheticLambda46 workflowUiKt$$ExternalSyntheticLambda410 = new WorkflowUiKt$$ExternalSyntheticLambda46((byte) 2);
                            workflowUiKt$$ExternalSyntheticLambda410.f$0 = workflowState;
                            workflowUiKt$$ExternalSyntheticLambda410.f$4 = cta;
                            workflowUiKt$$ExternalSyntheticLambda410.f$2 = function6;
                            workflowUiKt$$ExternalSyntheticLambda410.f$3 = downloadStepSlice;
                            workflowUiKt$$ExternalSyntheticLambda410.f$1 = elapsedTimerSlice2;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "prepare", new ComposableLambdaImpl(1958279725, workflowUiKt$$ExternalSyntheticLambda410, true));
                        }
                        z6 = z5;
                        if (z6) {
                            i = 0;
                        } else {
                            i = 0;
                        }
                        arrayListPlus = CollectionsKt.plus((Collection) workflowState.basicChecks, (Iterable) workflowState.checks);
                        if (arrayListPlus.isEmpty()) {
                            i3 = i;
                        } else {
                            size = arrayListPlus.size();
                            i2 = i;
                            while (true) {
                                if (i2 < size) {
                                    Object obj19 = arrayListPlus.get(i2);
                                    i2++;
                                    check = (Check) obj19;
                                    if (check.ok) {
                                    }
                                } else {
                                    i3 = i;
                                }
                            }
                        }
                        if (journey2 != Journey.Choose) {
                            WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda181117 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 1);
                            workflowUiKt$$ExternalSyntheticLambda181117.f$0 = repairStepSlice;
                            workflowUiKt$$ExternalSyntheticLambda181117.f$1 = function9;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "unsupported_support", new ComposableLambdaImpl(1573169884, workflowUiKt$$ExternalSyntheticLambda181117, true));
                        }
                        return Unit.INSTANCE;
                    case 4:
                        WorkflowUiKt$$ExternalSyntheticLambda185 workflowUiKt$$ExternalSyntheticLambda1823 = new WorkflowUiKt$$ExternalSyntheticLambda185((byte) 0);
                        workflowUiKt$$ExternalSyntheticLambda1823.f$1 = workflowState;
                        workflowUiKt$$ExternalSyntheticLambda1823.f$2 = i4;
                        workflowUiKt$$ExternalSyntheticLambda1823.f$4 = function14;
                        workflowUiKt$$ExternalSyntheticLambda1823.f$5 = function9;
                        workflowUiKt$$ExternalSyntheticLambda1823.f$6 = mutableState;
                        workflowUiKt$$ExternalSyntheticLambda1823.f$8 = parcelableSnapshotMutableIntState;
                        workflowUiKt$$ExternalSyntheticLambda1823.f$9 = mutableState2;
                        VarHandle.storeStoreFence();
                        WorkflowUiKt.card(lazyListIntervalContent, "activation", new ComposableLambdaImpl(1629049067, workflowUiKt$$ExternalSyntheticLambda1823, true));
                        z6 = z5;
                        if (z6) {
                            i = 0;
                        } else {
                            i = 0;
                        }
                        arrayListPlus = CollectionsKt.plus((Collection) workflowState.basicChecks, (Iterable) workflowState.checks);
                        if (arrayListPlus.isEmpty()) {
                            i3 = i;
                        } else {
                            size = arrayListPlus.size();
                            i2 = i;
                            while (true) {
                                if (i2 < size) {
                                    Object obj110 = arrayListPlus.get(i2);
                                    i2++;
                                    check = (Check) obj110;
                                    if (check.ok) {
                                    }
                                } else {
                                    i3 = i;
                                }
                            }
                        }
                        if (journey2 != Journey.Choose) {
                            WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda181118 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 1);
                            workflowUiKt$$ExternalSyntheticLambda181118.f$0 = repairStepSlice;
                            workflowUiKt$$ExternalSyntheticLambda181118.f$1 = function9;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "unsupported_support", new ComposableLambdaImpl(1573169884, workflowUiKt$$ExternalSyntheticLambda181118, true));
                        }
                        return Unit.INSTANCE;
                    case 5:
                        if (engineResume.getSupportOnly()) {
                            WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda181119 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 0);
                            workflowUiKt$$ExternalSyntheticLambda181119.f$0 = repairStepSlice;
                            workflowUiKt$$ExternalSyntheticLambda181119.f$1 = function9;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "engine_support", new ComposableLambdaImpl(-928515535, workflowUiKt$$ExternalSyntheticLambda181119, true));
                        } else if (workflowState.vivoPostFixRetryable) {
                            if (workflowState.preservationReviewPending) {
                                errorKind = errorKind2;
                                iOrdinal = flashStepSlice.installStage.ordinal();
                                if (iOrdinal == 0) {
                                    if (romProfile.getSimLockUpgrade()) {
                                        WorkflowUiKt$$ExternalSyntheticLambda174 workflowUiKt$$ExternalSyntheticLambda17117 = new WorkflowUiKt$$ExternalSyntheticLambda174((byte) 11);
                                        workflowUiKt$$ExternalSyntheticLambda17117.f$0 = workflowState;
                                        workflowUiKt$$ExternalSyntheticLambda17117.f$1 = function6;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "sim_prerequisite", new ComposableLambdaImpl(211764428, workflowUiKt$$ExternalSyntheticLambda17117, true));
                                    }
                                    if (!ArraysKt.toSet(new ErrorKind[]{ErrorKind.RootRestart, ErrorKind.ManualRestart}).contains(errorKind)) {
                                        WorkflowUiKt$$ExternalSyntheticLambda148 workflowUiKt$$ExternalSyntheticLambda1414 = new WorkflowUiKt$$ExternalSyntheticLambda148((byte) 18);
                                        workflowUiKt$$ExternalSyntheticLambda1414.f$0 = workflowState;
                                        workflowUiKt$$ExternalSyntheticLambda1414.f$2 = flashStepSlice;
                                        workflowUiKt$$ExternalSyntheticLambda1414.f$1 = elapsedTimerSlice2;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "root_wait", new ComposableLambdaImpl(-797568843, workflowUiKt$$ExternalSyntheticLambda1414, true));
                                    }
                                    if (!workflowState.busy) {
                                        WorkflowUiKt$$ExternalSyntheticLambda191 workflowUiKt$$ExternalSyntheticLambda19117 = new WorkflowUiKt$$ExternalSyntheticLambda191((byte) 0);
                                        workflowUiKt$$ExternalSyntheticLambda19117.f$0 = chooseStepSlice;
                                        workflowUiKt$$ExternalSyntheticLambda19117.f$1 = function15;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "rescue", new ComposableLambdaImpl(1412599956, workflowUiKt$$ExternalSyntheticLambda19117, true));
                                    }
                                } else if (iOrdinal == 1) {
                                    if (romProfile.getUsesUeFlowUi()) {
                                        WorkflowUiKt$$ExternalSyntheticLambda192 workflowUiKt$$ExternalSyntheticLambda19118 = new WorkflowUiKt$$ExternalSyntheticLambda192((byte) 0);
                                        workflowUiKt$$ExternalSyntheticLambda19118.f$0 = workflowState;
                                        workflowUiKt$$ExternalSyntheticLambda19118.f$1 = z12;
                                        workflowUiKt$$ExternalSyntheticLambda19118.f$2 = function11;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "review", new ComposableLambdaImpl(545037837, workflowUiKt$$ExternalSyntheticLambda19118, true));
                                        r15 = 1;
                                    } else {
                                        if (workflowState.writesEnabled) {
                                            WorkflowUiKt$$ExternalSyntheticLambda194 workflowUiKt$$ExternalSyntheticLambda19119 = new WorkflowUiKt$$ExternalSyntheticLambda194((byte) 0);
                                            workflowUiKt$$ExternalSyntheticLambda19119.f$0 = flashStepSlice;
                                            workflowUiKt$$ExternalSyntheticLambda19119.f$1 = z12;
                                            workflowUiKt$$ExternalSyntheticLambda19119.f$2 = function11;
                                            VarHandle.storeStoreFence();
                                            WorkflowUiKt.card(lazyListIntervalContent, "backup", new ComposableLambdaImpl(-1412007191, workflowUiKt$$ExternalSyntheticLambda19119, true));
                                        }
                                        WorkflowUiKt$$ExternalSyntheticLambda195 workflowUiKt$$ExternalSyntheticLambda191110 = new WorkflowUiKt$$ExternalSyntheticLambda195((byte) 0);
                                        workflowUiKt$$ExternalSyntheticLambda191110.f$0 = flashStepSlice;
                                        workflowUiKt$$ExternalSyntheticLambda191110.f$1 = workflowState;
                                        VarHandle.storeStoreFence();
                                        r15 = 1;
                                        WorkflowUiKt.card(lazyListIntervalContent, "review", new ComposableLambdaImpl(1673746532, workflowUiKt$$ExternalSyntheticLambda191110, true));
                                    }
                                    if (workflowState.getShowsRescueChoice()) {
                                        WorkflowUiKt$$ExternalSyntheticLambda191 workflowUiKt$$ExternalSyntheticLambda191111 = new WorkflowUiKt$$ExternalSyntheticLambda191(r15);
                                        workflowUiKt$$ExternalSyntheticLambda191111.f$0 = chooseStepSlice;
                                        workflowUiKt$$ExternalSyntheticLambda191111.f$1 = function15;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "rescue", new ComposableLambdaImpl(-464295434, workflowUiKt$$ExternalSyntheticLambda191111, r15));
                                    }
                                } else if (iOrdinal == 2) {
                                    WorkflowUiKt$$ExternalSyntheticLambda188 workflowUiKt$$ExternalSyntheticLambda1811110 = new WorkflowUiKt$$ExternalSyntheticLambda188((byte) 1);
                                    workflowUiKt$$ExternalSyntheticLambda1811110.f$1 = flashStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda1811110.f$2 = elapsedTimerSlice2;
                                    workflowUiKt$$ExternalSyntheticLambda1811110.f$0 = workflowState;
                                    workflowUiKt$$ExternalSyntheticLambda1811110.f$3 = function9;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(393052105, workflowUiKt$$ExternalSyntheticLambda1811110, true));
                                } else if (iOrdinal != 3) {
                                    if (iOrdinal == 4) {
                                        WorkflowUiKt$$ExternalSyntheticLambda188 workflowUiKt$$ExternalSyntheticLambda1811111 = new WorkflowUiKt$$ExternalSyntheticLambda188((byte) 1);
                                        workflowUiKt$$ExternalSyntheticLambda1811111.f$1 = flashStepSlice;
                                        workflowUiKt$$ExternalSyntheticLambda1811111.f$2 = elapsedTimerSlice2;
                                        workflowUiKt$$ExternalSyntheticLambda1811111.f$0 = workflowState;
                                        workflowUiKt$$ExternalSyntheticLambda1811111.f$3 = function9;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(393052105, workflowUiKt$$ExternalSyntheticLambda1811111, true));
                                    } else {
                                        if (iOrdinal != 5) {
                                            ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                                            return null;
                                        }
                                        WorkflowUiKt.card(lazyListIntervalContent, "preservation_ready", KitKt.f75lambda$80170416);
                                    }
                                } else if (romProfile.getUsesUeFlowUi()) {
                                    if (z17) {
                                        WorkflowUiKt.card(lazyListIntervalContent, "consent_block", KitKt.f69lambda$670308908);
                                    }
                                    WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda519 = new WorkflowUiKt$$ExternalSyntheticLambda52(b);
                                    workflowUiKt$$ExternalSyntheticLambda519.f$0 = workflowState;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "resume", new ComposableLambdaImpl(1211584655, workflowUiKt$$ExternalSyntheticLambda519, true));
                                } else {
                                    WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda5110 = new WorkflowUiKt$$ExternalSyntheticLambda52((byte) 17);
                                    workflowUiKt$$ExternalSyntheticLambda5110.f$0 = workflowState;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "resume", new ComposableLambdaImpl(-1954673946, workflowUiKt$$ExternalSyntheticLambda5110, true));
                                    if (z17) {
                                        WorkflowUiKt.card(lazyListIntervalContent, "consent_block", KitKt.f71lambda$745460373);
                                    }
                                    WorkflowUiKt$$ExternalSyntheticLambda200 workflowUiKt$$ExternalSyntheticLambda205 = new WorkflowUiKt$$ExternalSyntheticLambda200((byte) 0);
                                    workflowUiKt$$ExternalSyntheticLambda205.f$0 = flashStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda205.f$1 = elapsedTimerSlice2;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(132213519, workflowUiKt$$ExternalSyntheticLambda205, true));
                                }
                            } else {
                                errorKind = errorKind2;
                                iOrdinal = flashStepSlice.installStage.ordinal();
                                if (iOrdinal == 0) {
                                    if (romProfile.getSimLockUpgrade()) {
                                        WorkflowUiKt$$ExternalSyntheticLambda174 workflowUiKt$$ExternalSyntheticLambda17118 = new WorkflowUiKt$$ExternalSyntheticLambda174((byte) 11);
                                        workflowUiKt$$ExternalSyntheticLambda17118.f$0 = workflowState;
                                        workflowUiKt$$ExternalSyntheticLambda17118.f$1 = function6;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "sim_prerequisite", new ComposableLambdaImpl(211764428, workflowUiKt$$ExternalSyntheticLambda17118, true));
                                    }
                                    if (!ArraysKt.toSet(new ErrorKind[]{ErrorKind.RootRestart, ErrorKind.ManualRestart}).contains(errorKind)) {
                                        WorkflowUiKt$$ExternalSyntheticLambda148 workflowUiKt$$ExternalSyntheticLambda1415 = new WorkflowUiKt$$ExternalSyntheticLambda148((byte) 18);
                                        workflowUiKt$$ExternalSyntheticLambda1415.f$0 = workflowState;
                                        workflowUiKt$$ExternalSyntheticLambda1415.f$2 = flashStepSlice;
                                        workflowUiKt$$ExternalSyntheticLambda1415.f$1 = elapsedTimerSlice2;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "root_wait", new ComposableLambdaImpl(-797568843, workflowUiKt$$ExternalSyntheticLambda1415, true));
                                    }
                                    if (!workflowState.busy) {
                                        WorkflowUiKt$$ExternalSyntheticLambda191 workflowUiKt$$ExternalSyntheticLambda191112 = new WorkflowUiKt$$ExternalSyntheticLambda191((byte) 0);
                                        workflowUiKt$$ExternalSyntheticLambda191112.f$0 = chooseStepSlice;
                                        workflowUiKt$$ExternalSyntheticLambda191112.f$1 = function15;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "rescue", new ComposableLambdaImpl(1412599956, workflowUiKt$$ExternalSyntheticLambda191112, true));
                                    }
                                } else if (iOrdinal == 1) {
                                    if (romProfile.getUsesUeFlowUi()) {
                                        WorkflowUiKt$$ExternalSyntheticLambda192 workflowUiKt$$ExternalSyntheticLambda191113 = new WorkflowUiKt$$ExternalSyntheticLambda192((byte) 0);
                                        workflowUiKt$$ExternalSyntheticLambda191113.f$0 = workflowState;
                                        workflowUiKt$$ExternalSyntheticLambda191113.f$1 = z12;
                                        workflowUiKt$$ExternalSyntheticLambda191113.f$2 = function11;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "review", new ComposableLambdaImpl(545037837, workflowUiKt$$ExternalSyntheticLambda191113, true));
                                        r15 = 1;
                                    } else {
                                        if (workflowState.writesEnabled) {
                                            WorkflowUiKt$$ExternalSyntheticLambda194 workflowUiKt$$ExternalSyntheticLambda191114 = new WorkflowUiKt$$ExternalSyntheticLambda194((byte) 0);
                                            workflowUiKt$$ExternalSyntheticLambda191114.f$0 = flashStepSlice;
                                            workflowUiKt$$ExternalSyntheticLambda191114.f$1 = z12;
                                            workflowUiKt$$ExternalSyntheticLambda191114.f$2 = function11;
                                            VarHandle.storeStoreFence();
                                            WorkflowUiKt.card(lazyListIntervalContent, "backup", new ComposableLambdaImpl(-1412007191, workflowUiKt$$ExternalSyntheticLambda191114, true));
                                        }
                                        WorkflowUiKt$$ExternalSyntheticLambda195 workflowUiKt$$ExternalSyntheticLambda191115 = new WorkflowUiKt$$ExternalSyntheticLambda195((byte) 0);
                                        workflowUiKt$$ExternalSyntheticLambda191115.f$0 = flashStepSlice;
                                        workflowUiKt$$ExternalSyntheticLambda191115.f$1 = workflowState;
                                        VarHandle.storeStoreFence();
                                        r15 = 1;
                                        WorkflowUiKt.card(lazyListIntervalContent, "review", new ComposableLambdaImpl(1673746532, workflowUiKt$$ExternalSyntheticLambda191115, true));
                                    }
                                    if (workflowState.getShowsRescueChoice()) {
                                        WorkflowUiKt$$ExternalSyntheticLambda191 workflowUiKt$$ExternalSyntheticLambda191116 = new WorkflowUiKt$$ExternalSyntheticLambda191(r15);
                                        workflowUiKt$$ExternalSyntheticLambda191116.f$0 = chooseStepSlice;
                                        workflowUiKt$$ExternalSyntheticLambda191116.f$1 = function15;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "rescue", new ComposableLambdaImpl(-464295434, workflowUiKt$$ExternalSyntheticLambda191116, r15));
                                    }
                                } else if (iOrdinal == 2) {
                                    WorkflowUiKt$$ExternalSyntheticLambda188 workflowUiKt$$ExternalSyntheticLambda1811112 = new WorkflowUiKt$$ExternalSyntheticLambda188((byte) 1);
                                    workflowUiKt$$ExternalSyntheticLambda1811112.f$1 = flashStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda1811112.f$2 = elapsedTimerSlice2;
                                    workflowUiKt$$ExternalSyntheticLambda1811112.f$0 = workflowState;
                                    workflowUiKt$$ExternalSyntheticLambda1811112.f$3 = function9;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(393052105, workflowUiKt$$ExternalSyntheticLambda1811112, true));
                                } else if (iOrdinal != 3) {
                                    if (iOrdinal == 4) {
                                        WorkflowUiKt$$ExternalSyntheticLambda188 workflowUiKt$$ExternalSyntheticLambda1811113 = new WorkflowUiKt$$ExternalSyntheticLambda188((byte) 1);
                                        workflowUiKt$$ExternalSyntheticLambda1811113.f$1 = flashStepSlice;
                                        workflowUiKt$$ExternalSyntheticLambda1811113.f$2 = elapsedTimerSlice2;
                                        workflowUiKt$$ExternalSyntheticLambda1811113.f$0 = workflowState;
                                        workflowUiKt$$ExternalSyntheticLambda1811113.f$3 = function9;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(393052105, workflowUiKt$$ExternalSyntheticLambda1811113, true));
                                    } else {
                                        if (iOrdinal != 5) {
                                            ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                                            return null;
                                        }
                                        WorkflowUiKt.card(lazyListIntervalContent, "preservation_ready", KitKt.f75lambda$80170416);
                                    }
                                } else if (romProfile.getUsesUeFlowUi()) {
                                    if (z17) {
                                        WorkflowUiKt.card(lazyListIntervalContent, "consent_block", KitKt.f69lambda$670308908);
                                    }
                                    WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda5111 = new WorkflowUiKt$$ExternalSyntheticLambda52(b);
                                    workflowUiKt$$ExternalSyntheticLambda5111.f$0 = workflowState;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "resume", new ComposableLambdaImpl(1211584655, workflowUiKt$$ExternalSyntheticLambda5111, true));
                                } else {
                                    WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda5112 = new WorkflowUiKt$$ExternalSyntheticLambda52((byte) 17);
                                    workflowUiKt$$ExternalSyntheticLambda5112.f$0 = workflowState;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "resume", new ComposableLambdaImpl(-1954673946, workflowUiKt$$ExternalSyntheticLambda5112, true));
                                    if (z17) {
                                        WorkflowUiKt.card(lazyListIntervalContent, "consent_block", KitKt.f71lambda$745460373);
                                    }
                                    WorkflowUiKt$$ExternalSyntheticLambda200 workflowUiKt$$ExternalSyntheticLambda206 = new WorkflowUiKt$$ExternalSyntheticLambda200((byte) 0);
                                    workflowUiKt$$ExternalSyntheticLambda206.f$0 = flashStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda206.f$1 = elapsedTimerSlice2;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(132213519, workflowUiKt$$ExternalSyntheticLambda206, true));
                                }
                            }
                        } else if (workflowState.preservationReviewPending) {
                            errorKind = errorKind2;
                            iOrdinal = flashStepSlice.installStage.ordinal();
                            if (iOrdinal == 0) {
                                if (romProfile.getSimLockUpgrade()) {
                                    WorkflowUiKt$$ExternalSyntheticLambda174 workflowUiKt$$ExternalSyntheticLambda17119 = new WorkflowUiKt$$ExternalSyntheticLambda174((byte) 11);
                                    workflowUiKt$$ExternalSyntheticLambda17119.f$0 = workflowState;
                                    workflowUiKt$$ExternalSyntheticLambda17119.f$1 = function6;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "sim_prerequisite", new ComposableLambdaImpl(211764428, workflowUiKt$$ExternalSyntheticLambda17119, true));
                                }
                                if (!ArraysKt.toSet(new ErrorKind[]{ErrorKind.RootRestart, ErrorKind.ManualRestart}).contains(errorKind)) {
                                    WorkflowUiKt$$ExternalSyntheticLambda148 workflowUiKt$$ExternalSyntheticLambda1416 = new WorkflowUiKt$$ExternalSyntheticLambda148((byte) 18);
                                    workflowUiKt$$ExternalSyntheticLambda1416.f$0 = workflowState;
                                    workflowUiKt$$ExternalSyntheticLambda1416.f$2 = flashStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda1416.f$1 = elapsedTimerSlice2;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "root_wait", new ComposableLambdaImpl(-797568843, workflowUiKt$$ExternalSyntheticLambda1416, true));
                                }
                                if (!workflowState.busy) {
                                    WorkflowUiKt$$ExternalSyntheticLambda191 workflowUiKt$$ExternalSyntheticLambda191117 = new WorkflowUiKt$$ExternalSyntheticLambda191((byte) 0);
                                    workflowUiKt$$ExternalSyntheticLambda191117.f$0 = chooseStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda191117.f$1 = function15;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "rescue", new ComposableLambdaImpl(1412599956, workflowUiKt$$ExternalSyntheticLambda191117, true));
                                }
                            } else if (iOrdinal == 1) {
                                if (romProfile.getUsesUeFlowUi()) {
                                    WorkflowUiKt$$ExternalSyntheticLambda192 workflowUiKt$$ExternalSyntheticLambda191118 = new WorkflowUiKt$$ExternalSyntheticLambda192((byte) 0);
                                    workflowUiKt$$ExternalSyntheticLambda191118.f$0 = workflowState;
                                    workflowUiKt$$ExternalSyntheticLambda191118.f$1 = z12;
                                    workflowUiKt$$ExternalSyntheticLambda191118.f$2 = function11;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "review", new ComposableLambdaImpl(545037837, workflowUiKt$$ExternalSyntheticLambda191118, true));
                                    r15 = 1;
                                } else {
                                    if (workflowState.writesEnabled) {
                                        WorkflowUiKt$$ExternalSyntheticLambda194 workflowUiKt$$ExternalSyntheticLambda191119 = new WorkflowUiKt$$ExternalSyntheticLambda194((byte) 0);
                                        workflowUiKt$$ExternalSyntheticLambda191119.f$0 = flashStepSlice;
                                        workflowUiKt$$ExternalSyntheticLambda191119.f$1 = z12;
                                        workflowUiKt$$ExternalSyntheticLambda191119.f$2 = function11;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "backup", new ComposableLambdaImpl(-1412007191, workflowUiKt$$ExternalSyntheticLambda191119, true));
                                    }
                                    WorkflowUiKt$$ExternalSyntheticLambda195 workflowUiKt$$ExternalSyntheticLambda1911110 = new WorkflowUiKt$$ExternalSyntheticLambda195((byte) 0);
                                    workflowUiKt$$ExternalSyntheticLambda1911110.f$0 = flashStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda1911110.f$1 = workflowState;
                                    VarHandle.storeStoreFence();
                                    r15 = 1;
                                    WorkflowUiKt.card(lazyListIntervalContent, "review", new ComposableLambdaImpl(1673746532, workflowUiKt$$ExternalSyntheticLambda1911110, true));
                                }
                                if (workflowState.getShowsRescueChoice()) {
                                    WorkflowUiKt$$ExternalSyntheticLambda191 workflowUiKt$$ExternalSyntheticLambda1911111 = new WorkflowUiKt$$ExternalSyntheticLambda191(r15);
                                    workflowUiKt$$ExternalSyntheticLambda1911111.f$0 = chooseStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda1911111.f$1 = function15;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "rescue", new ComposableLambdaImpl(-464295434, workflowUiKt$$ExternalSyntheticLambda1911111, r15));
                                }
                            } else if (iOrdinal == 2) {
                                WorkflowUiKt$$ExternalSyntheticLambda188 workflowUiKt$$ExternalSyntheticLambda1811114 = new WorkflowUiKt$$ExternalSyntheticLambda188((byte) 1);
                                workflowUiKt$$ExternalSyntheticLambda1811114.f$1 = flashStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda1811114.f$2 = elapsedTimerSlice2;
                                workflowUiKt$$ExternalSyntheticLambda1811114.f$0 = workflowState;
                                workflowUiKt$$ExternalSyntheticLambda1811114.f$3 = function9;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(393052105, workflowUiKt$$ExternalSyntheticLambda1811114, true));
                            } else if (iOrdinal != 3) {
                                if (iOrdinal == 4) {
                                    WorkflowUiKt$$ExternalSyntheticLambda188 workflowUiKt$$ExternalSyntheticLambda1811115 = new WorkflowUiKt$$ExternalSyntheticLambda188((byte) 1);
                                    workflowUiKt$$ExternalSyntheticLambda1811115.f$1 = flashStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda1811115.f$2 = elapsedTimerSlice2;
                                    workflowUiKt$$ExternalSyntheticLambda1811115.f$0 = workflowState;
                                    workflowUiKt$$ExternalSyntheticLambda1811115.f$3 = function9;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(393052105, workflowUiKt$$ExternalSyntheticLambda1811115, true));
                                } else {
                                    if (iOrdinal != 5) {
                                        ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                                        return null;
                                    }
                                    WorkflowUiKt.card(lazyListIntervalContent, "preservation_ready", KitKt.f75lambda$80170416);
                                }
                            } else if (romProfile.getUsesUeFlowUi()) {
                                if (z17) {
                                    WorkflowUiKt.card(lazyListIntervalContent, "consent_block", KitKt.f69lambda$670308908);
                                }
                                WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda5113 = new WorkflowUiKt$$ExternalSyntheticLambda52(b);
                                workflowUiKt$$ExternalSyntheticLambda5113.f$0 = workflowState;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "resume", new ComposableLambdaImpl(1211584655, workflowUiKt$$ExternalSyntheticLambda5113, true));
                            } else {
                                WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda5114 = new WorkflowUiKt$$ExternalSyntheticLambda52((byte) 17);
                                workflowUiKt$$ExternalSyntheticLambda5114.f$0 = workflowState;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "resume", new ComposableLambdaImpl(-1954673946, workflowUiKt$$ExternalSyntheticLambda5114, true));
                                if (z17) {
                                    WorkflowUiKt.card(lazyListIntervalContent, "consent_block", KitKt.f71lambda$745460373);
                                }
                                WorkflowUiKt$$ExternalSyntheticLambda200 workflowUiKt$$ExternalSyntheticLambda207 = new WorkflowUiKt$$ExternalSyntheticLambda200((byte) 0);
                                workflowUiKt$$ExternalSyntheticLambda207.f$0 = flashStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda207.f$1 = elapsedTimerSlice2;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(132213519, workflowUiKt$$ExternalSyntheticLambda207, true));
                            }
                        } else {
                            errorKind = errorKind2;
                            iOrdinal = flashStepSlice.installStage.ordinal();
                            if (iOrdinal == 0) {
                                if (romProfile.getSimLockUpgrade()) {
                                    WorkflowUiKt$$ExternalSyntheticLambda174 workflowUiKt$$ExternalSyntheticLambda171110 = new WorkflowUiKt$$ExternalSyntheticLambda174((byte) 11);
                                    workflowUiKt$$ExternalSyntheticLambda171110.f$0 = workflowState;
                                    workflowUiKt$$ExternalSyntheticLambda171110.f$1 = function6;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "sim_prerequisite", new ComposableLambdaImpl(211764428, workflowUiKt$$ExternalSyntheticLambda171110, true));
                                }
                                if (!ArraysKt.toSet(new ErrorKind[]{ErrorKind.RootRestart, ErrorKind.ManualRestart}).contains(errorKind)) {
                                    WorkflowUiKt$$ExternalSyntheticLambda148 workflowUiKt$$ExternalSyntheticLambda1417 = new WorkflowUiKt$$ExternalSyntheticLambda148((byte) 18);
                                    workflowUiKt$$ExternalSyntheticLambda1417.f$0 = workflowState;
                                    workflowUiKt$$ExternalSyntheticLambda1417.f$2 = flashStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda1417.f$1 = elapsedTimerSlice2;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "root_wait", new ComposableLambdaImpl(-797568843, workflowUiKt$$ExternalSyntheticLambda1417, true));
                                }
                                if (!workflowState.busy) {
                                    WorkflowUiKt$$ExternalSyntheticLambda191 workflowUiKt$$ExternalSyntheticLambda1911112 = new WorkflowUiKt$$ExternalSyntheticLambda191((byte) 0);
                                    workflowUiKt$$ExternalSyntheticLambda1911112.f$0 = chooseStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda1911112.f$1 = function15;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "rescue", new ComposableLambdaImpl(1412599956, workflowUiKt$$ExternalSyntheticLambda1911112, true));
                                }
                            } else if (iOrdinal == 1) {
                                if (romProfile.getUsesUeFlowUi()) {
                                    WorkflowUiKt$$ExternalSyntheticLambda192 workflowUiKt$$ExternalSyntheticLambda1911113 = new WorkflowUiKt$$ExternalSyntheticLambda192((byte) 0);
                                    workflowUiKt$$ExternalSyntheticLambda1911113.f$0 = workflowState;
                                    workflowUiKt$$ExternalSyntheticLambda1911113.f$1 = z12;
                                    workflowUiKt$$ExternalSyntheticLambda1911113.f$2 = function11;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "review", new ComposableLambdaImpl(545037837, workflowUiKt$$ExternalSyntheticLambda1911113, true));
                                    r15 = 1;
                                } else {
                                    if (workflowState.writesEnabled) {
                                        WorkflowUiKt$$ExternalSyntheticLambda194 workflowUiKt$$ExternalSyntheticLambda1911114 = new WorkflowUiKt$$ExternalSyntheticLambda194((byte) 0);
                                        workflowUiKt$$ExternalSyntheticLambda1911114.f$0 = flashStepSlice;
                                        workflowUiKt$$ExternalSyntheticLambda1911114.f$1 = z12;
                                        workflowUiKt$$ExternalSyntheticLambda1911114.f$2 = function11;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "backup", new ComposableLambdaImpl(-1412007191, workflowUiKt$$ExternalSyntheticLambda1911114, true));
                                    }
                                    WorkflowUiKt$$ExternalSyntheticLambda195 workflowUiKt$$ExternalSyntheticLambda1911115 = new WorkflowUiKt$$ExternalSyntheticLambda195((byte) 0);
                                    workflowUiKt$$ExternalSyntheticLambda1911115.f$0 = flashStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda1911115.f$1 = workflowState;
                                    VarHandle.storeStoreFence();
                                    r15 = 1;
                                    WorkflowUiKt.card(lazyListIntervalContent, "review", new ComposableLambdaImpl(1673746532, workflowUiKt$$ExternalSyntheticLambda1911115, true));
                                }
                                if (workflowState.getShowsRescueChoice()) {
                                    WorkflowUiKt$$ExternalSyntheticLambda191 workflowUiKt$$ExternalSyntheticLambda1911116 = new WorkflowUiKt$$ExternalSyntheticLambda191(r15);
                                    workflowUiKt$$ExternalSyntheticLambda1911116.f$0 = chooseStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda1911116.f$1 = function15;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "rescue", new ComposableLambdaImpl(-464295434, workflowUiKt$$ExternalSyntheticLambda1911116, r15));
                                }
                            } else if (iOrdinal == 2) {
                                WorkflowUiKt$$ExternalSyntheticLambda188 workflowUiKt$$ExternalSyntheticLambda1811116 = new WorkflowUiKt$$ExternalSyntheticLambda188((byte) 1);
                                workflowUiKt$$ExternalSyntheticLambda1811116.f$1 = flashStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda1811116.f$2 = elapsedTimerSlice2;
                                workflowUiKt$$ExternalSyntheticLambda1811116.f$0 = workflowState;
                                workflowUiKt$$ExternalSyntheticLambda1811116.f$3 = function9;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(393052105, workflowUiKt$$ExternalSyntheticLambda1811116, true));
                            } else if (iOrdinal != 3) {
                                if (iOrdinal == 4) {
                                    WorkflowUiKt$$ExternalSyntheticLambda188 workflowUiKt$$ExternalSyntheticLambda1811117 = new WorkflowUiKt$$ExternalSyntheticLambda188((byte) 1);
                                    workflowUiKt$$ExternalSyntheticLambda1811117.f$1 = flashStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda1811117.f$2 = elapsedTimerSlice2;
                                    workflowUiKt$$ExternalSyntheticLambda1811117.f$0 = workflowState;
                                    workflowUiKt$$ExternalSyntheticLambda1811117.f$3 = function9;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(393052105, workflowUiKt$$ExternalSyntheticLambda1811117, true));
                                } else {
                                    if (iOrdinal != 5) {
                                        ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                                        return null;
                                    }
                                    WorkflowUiKt.card(lazyListIntervalContent, "preservation_ready", KitKt.f75lambda$80170416);
                                }
                            } else if (romProfile.getUsesUeFlowUi()) {
                                if (z17) {
                                    WorkflowUiKt.card(lazyListIntervalContent, "consent_block", KitKt.f69lambda$670308908);
                                }
                                WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda5115 = new WorkflowUiKt$$ExternalSyntheticLambda52(b);
                                workflowUiKt$$ExternalSyntheticLambda5115.f$0 = workflowState;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "resume", new ComposableLambdaImpl(1211584655, workflowUiKt$$ExternalSyntheticLambda5115, true));
                            } else {
                                WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda5116 = new WorkflowUiKt$$ExternalSyntheticLambda52((byte) 17);
                                workflowUiKt$$ExternalSyntheticLambda5116.f$0 = workflowState;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "resume", new ComposableLambdaImpl(-1954673946, workflowUiKt$$ExternalSyntheticLambda5116, true));
                                if (z17) {
                                    WorkflowUiKt.card(lazyListIntervalContent, "consent_block", KitKt.f71lambda$745460373);
                                }
                                WorkflowUiKt$$ExternalSyntheticLambda200 workflowUiKt$$ExternalSyntheticLambda208 = new WorkflowUiKt$$ExternalSyntheticLambda200((byte) 0);
                                workflowUiKt$$ExternalSyntheticLambda208.f$0 = flashStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda208.f$1 = elapsedTimerSlice2;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(132213519, workflowUiKt$$ExternalSyntheticLambda208, true));
                            }
                        }
                        z6 = z5;
                        if (z6) {
                            i = 0;
                        } else {
                            i = 0;
                        }
                        arrayListPlus = CollectionsKt.plus((Collection) workflowState.basicChecks, (Iterable) workflowState.checks);
                        if (arrayListPlus.isEmpty()) {
                            i3 = i;
                        } else {
                            size = arrayListPlus.size();
                            i2 = i;
                            while (true) {
                                if (i2 < size) {
                                    Object obj111 = arrayListPlus.get(i2);
                                    i2++;
                                    check = (Check) obj111;
                                    if (check.ok) {
                                    }
                                } else {
                                    i3 = i;
                                }
                            }
                        }
                        if (journey2 != Journey.Choose) {
                            WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda1811118 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 1);
                            workflowUiKt$$ExternalSyntheticLambda1811118.f$0 = repairStepSlice;
                            workflowUiKt$$ExternalSyntheticLambda1811118.f$1 = function9;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "unsupported_support", new ComposableLambdaImpl(1573169884, workflowUiKt$$ExternalSyntheticLambda1811118, true));
                        }
                        return Unit.INSTANCE;
                    case 6:
                        WorkflowUiKt$$ExternalSyntheticLambda174 workflowUiKt$$ExternalSyntheticLambda171111 = new WorkflowUiKt$$ExternalSyntheticLambda174((byte) 12);
                        workflowUiKt$$ExternalSyntheticLambda171111.f$0 = workflowState;
                        workflowUiKt$$ExternalSyntheticLambda171111.f$1 = function9;
                        VarHandle.storeStoreFence();
                        WorkflowUiKt.card(lazyListIntervalContent, "result", new ComposableLambdaImpl(185651437, workflowUiKt$$ExternalSyntheticLambda171111, true));
                        if (workflowState.completionBoot == CompletionBoot.NeedsSupport) {
                            WorkflowUiKt$$ExternalSyntheticLambda40 workflowUiKt$$ExternalSyntheticLambda43 = new WorkflowUiKt$$ExternalSyntheticLambda40((byte) 2);
                            workflowUiKt$$ExternalSyntheticLambda43.f$0 = workflowState;
                            workflowUiKt$$ExternalSyntheticLambda43.f$1 = elapsedTimerSlice2;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "boot_diagnostic", new ComposableLambdaImpl(497269298, workflowUiKt$$ExternalSyntheticLambda43, true));
                        }
                        if (workflowState.keepRecovery.length() > 0) {
                            WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda5117 = new WorkflowUiKt$$ExternalSyntheticLambda52(b6);
                            workflowUiKt$$ExternalSyntheticLambda5117.f$0 = workflowState;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "keep_recovery", new ComposableLambdaImpl(-1024173349, workflowUiKt$$ExternalSyntheticLambda5117, true));
                        }
                        if (workflowState.keepArt.length() > 0) {
                            WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda5118 = new WorkflowUiKt$$ExternalSyntheticLambda52((byte) 19);
                            workflowUiKt$$ExternalSyntheticLambda5118.f$0 = workflowState;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "keep_art", new ComposableLambdaImpl(-512095238, workflowUiKt$$ExternalSyntheticLambda5118, true));
                        }
                        if (!workflowState.keepUsers.isEmpty()) {
                            WorkflowUiKt$$ExternalSyntheticLambda174 workflowUiKt$$ExternalSyntheticLambda171112 = new WorkflowUiKt$$ExternalSyntheticLambda174((byte) 13);
                            workflowUiKt$$ExternalSyntheticLambda171112.f$0 = workflowState;
                            workflowUiKt$$ExternalSyntheticLambda171112.f$1 = function6;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "keep_users", new ComposableLambdaImpl(-17127, workflowUiKt$$ExternalSyntheticLambda171112, true));
                        }
                        if (!z8) {
                            WorkflowUiKt$$ExternalSyntheticLambda177 workflowUiKt$$ExternalSyntheticLambda171113 = new WorkflowUiKt$$ExternalSyntheticLambda177((byte) 7);
                            workflowUiKt$$ExternalSyntheticLambda171113.f$1 = workflowState;
                            workflowUiKt$$ExternalSyntheticLambda171113.f$2 = function5;
                            workflowUiKt$$ExternalSyntheticLambda171113.f$3 = function6;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "sim_connection", new ComposableLambdaImpl(512060984, workflowUiKt$$ExternalSyntheticLambda171113, true));
                        }
                        if (romProfile.getUsesUeFlowUi()) {
                            r16 = 1;
                        } else {
                            r16 = 1;
                        }
                        if (!romProfile.getUsesUeFlowUi()) {
                            WorkflowUiKt$$ExternalSyntheticLambda195 workflowUiKt$$ExternalSyntheticLambda1921 = new WorkflowUiKt$$ExternalSyntheticLambda195(r16);
                            workflowUiKt$$ExternalSyntheticLambda1921.f$0 = flashStepSlice;
                            workflowUiKt$$ExternalSyntheticLambda1921.f$1 = workflowState;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "summary", new ComposableLambdaImpl(1536217206, workflowUiKt$$ExternalSyntheticLambda1921, r16));
                        }
                        z6 = z5;
                        if (z6) {
                            i = 0;
                        } else {
                            i = 0;
                        }
                        arrayListPlus = CollectionsKt.plus((Collection) workflowState.basicChecks, (Iterable) workflowState.checks);
                        if (arrayListPlus.isEmpty()) {
                            i3 = i;
                        } else {
                            size = arrayListPlus.size();
                            i2 = i;
                            while (true) {
                                if (i2 < size) {
                                    Object obj112 = arrayListPlus.get(i2);
                                    i2++;
                                    check = (Check) obj112;
                                    if (check.ok) {
                                    }
                                } else {
                                    i3 = i;
                                }
                            }
                        }
                        if (journey2 != Journey.Choose) {
                            WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda1811119 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 1);
                            workflowUiKt$$ExternalSyntheticLambda1811119.f$0 = repairStepSlice;
                            workflowUiKt$$ExternalSyntheticLambda1811119.f$1 = function9;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "unsupported_support", new ComposableLambdaImpl(1573169884, workflowUiKt$$ExternalSyntheticLambda1811119, true));
                        }
                        return Unit.INSTANCE;
                    default:
                        ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                        return null;
                }
            }
            z3 = zShouldShowUnifiedUeRepairCenter;
            WorkflowUiKt$$ExternalSyntheticLambda210 workflowUiKt$$ExternalSyntheticLambda211 = new WorkflowUiKt$$ExternalSyntheticLambda210((byte) 1);
            workflowUiKt$$ExternalSyntheticLambda211.f$0 = workflowState;
            workflowUiKt$$ExternalSyntheticLambda211.f$1 = function9;
            function4 = function10;
            workflowUiKt$$ExternalSyntheticLambda211.f$2 = function4;
            workflowUiKt$$ExternalSyntheticLambda211.f$3 = journey2;
            VarHandle.storeStoreFence();
            str2 = str3;
            function3 = function2;
            str = str4;
            WorkflowUiKt.card(lazyListIntervalContent, "repair_center", new ComposableLambdaImpl(1356722365, workflowUiKt$$ExternalSyntheticLambda211, true));
            z4 = z11;
            repairStepSlice = repairStepSlice2;
            if (!StringsKt.isBlank(workflowState.reportStatus)) {
                WorkflowUiKt$$ExternalSyntheticLambda174 workflowUiKt$$ExternalSyntheticLambda1721 = new WorkflowUiKt$$ExternalSyntheticLambda174((byte) 0);
                workflowUiKt$$ExternalSyntheticLambda1721.f$0 = workflowState;
                workflowUiKt$$ExternalSyntheticLambda1721.f$1 = function9;
                VarHandle.storeStoreFence();
                WorkflowUiKt.card(lazyListIntervalContent, "report_status", new ComposableLambdaImpl(1084234241, workflowUiKt$$ExternalSyntheticLambda1721, true));
            }
            if (!StringsKt.isBlank(workflowState.exportStatus)) {
                WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda520 = new WorkflowUiKt$$ExternalSyntheticLambda52((byte) 14);
                workflowUiKt$$ExternalSyntheticLambda520.f$0 = workflowState;
                VarHandle.storeStoreFence();
                WorkflowUiKt.card(lazyListIntervalContent, "export_status", new ComposableLambdaImpl(-1394959008, workflowUiKt$$ExternalSyntheticLambda520, true));
            }
            if (journey2 == journey) {
                WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda521 = new WorkflowUiKt$$ExternalSyntheticLambda52((byte) 15);
                workflowUiKt$$ExternalSyntheticLambda521.f$0 = workflowState;
                VarHandle.storeStoreFence();
                WorkflowUiKt.card(lazyListIntervalContent, "worker_result", new ComposableLambdaImpl(420815039, workflowUiKt$$ExternalSyntheticLambda521, true));
            }
            if (!z8) {
                z5 = z2;
                function5 = function8;
                function6 = function3;
                if (z8) {
                    screen = screen2;
                } else {
                    screen = screen2;
                }
            } else {
                z5 = z2;
                function5 = function8;
                function6 = function3;
                if (z8) {
                    screen = screen2;
                } else {
                    screen = screen2;
                }
            }
            b6 = 18;
            switch (journey2.ordinal()) {
                case ShellDaemon.$stable /* 0 */:
                    WorkflowUiKt$$ExternalSyntheticLambda179 workflowUiKt$$ExternalSyntheticLambda171114 = new WorkflowUiKt$$ExternalSyntheticLambda179((byte) 0);
                    workflowUiKt$$ExternalSyntheticLambda171114.f$1 = workflowState;
                    workflowUiKt$$ExternalSyntheticLambda171114.f$2 = function9;
                    workflowUiKt$$ExternalSyntheticLambda171114.f$3 = function11;
                    workflowUiKt$$ExternalSyntheticLambda171114.f$4 = function12;
                    workflowUiKt$$ExternalSyntheticLambda171114.f$5 = function13;
                    workflowUiKt$$ExternalSyntheticLambda171114.f$6 = function5;
                    z6 = z5;
                    workflowUiKt$$ExternalSyntheticLambda171114.f$7 = z6;
                    workflowUiKt$$ExternalSyntheticLambda171114.f$8 = function4;
                    VarHandle.storeStoreFence();
                    WorkflowUiKt.card(lazyListIntervalContent, "profiles", new ComposableLambdaImpl(1719493297, workflowUiKt$$ExternalSyntheticLambda171114, true));
                    if (z6) {
                        i = 0;
                    } else {
                        i = 0;
                    }
                    arrayListPlus = CollectionsKt.plus((Collection) workflowState.basicChecks, (Iterable) workflowState.checks);
                    if (arrayListPlus.isEmpty()) {
                        i3 = i;
                    } else {
                        size = arrayListPlus.size();
                        i2 = i;
                        while (true) {
                            if (i2 < size) {
                                Object obj113 = arrayListPlus.get(i2);
                                i2++;
                                check = (Check) obj113;
                                if (check.ok) {
                                }
                            } else {
                                i3 = i;
                            }
                        }
                    }
                    if (journey2 != Journey.Choose) {
                        WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda18111110 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 1);
                        workflowUiKt$$ExternalSyntheticLambda18111110.f$0 = repairStepSlice;
                        workflowUiKt$$ExternalSyntheticLambda18111110.f$1 = function9;
                        VarHandle.storeStoreFence();
                        WorkflowUiKt.card(lazyListIntervalContent, "unsupported_support", new ComposableLambdaImpl(1573169884, workflowUiKt$$ExternalSyntheticLambda18111110, true));
                    }
                    return Unit.INSTANCE;
                case 1:
                    WorkflowUiKt$$ExternalSyntheticLambda184 workflowUiKt$$ExternalSyntheticLambda18121 = new WorkflowUiKt$$ExternalSyntheticLambda184((byte) 0);
                    workflowUiKt$$ExternalSyntheticLambda18121.f$0 = workflowState;
                    workflowUiKt$$ExternalSyntheticLambda18121.f$1 = function6;
                    workflowUiKt$$ExternalSyntheticLambda18121.f$2 = downloadStepSlice;
                    VarHandle.storeStoreFence();
                    WorkflowUiKt.card(lazyListIntervalContent, "checks", new ComposableLambdaImpl(203264234, workflowUiKt$$ExternalSyntheticLambda18121, true));
                    z6 = z5;
                    if (z6) {
                        i = 0;
                    } else {
                        i = 0;
                    }
                    arrayListPlus = CollectionsKt.plus((Collection) workflowState.basicChecks, (Iterable) workflowState.checks);
                    if (arrayListPlus.isEmpty()) {
                        i3 = i;
                    } else {
                        size = arrayListPlus.size();
                        i2 = i;
                        while (true) {
                            if (i2 < size) {
                                Object obj114 = arrayListPlus.get(i2);
                                i2++;
                                check = (Check) obj114;
                                if (check.ok) {
                                }
                            } else {
                                i3 = i;
                            }
                        }
                    }
                    if (journey2 != Journey.Choose) {
                        WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda18111111 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 1);
                        workflowUiKt$$ExternalSyntheticLambda18111111.f$0 = repairStepSlice;
                        workflowUiKt$$ExternalSyntheticLambda18111111.f$1 = function9;
                        VarHandle.storeStoreFence();
                        WorkflowUiKt.card(lazyListIntervalContent, "unsupported_support", new ComposableLambdaImpl(1573169884, workflowUiKt$$ExternalSyntheticLambda18111111, true));
                    }
                    return Unit.INSTANCE;
                case 2:
                    if (!z8) {
                        WorkflowUiKt$$ExternalSyntheticLambda177 workflowUiKt$$ExternalSyntheticLambda171115 = new WorkflowUiKt$$ExternalSyntheticLambda177((byte) 5);
                        workflowUiKt$$ExternalSyntheticLambda171115.f$1 = workflowState;
                        workflowUiKt$$ExternalSyntheticLambda171115.f$2 = function5;
                        workflowUiKt$$ExternalSyntheticLambda171115.f$3 = function6;
                        VarHandle.storeStoreFence();
                        WorkflowUiKt.card(lazyListIntervalContent, "connection_guide", new ComposableLambdaImpl(-910902738, workflowUiKt$$ExternalSyntheticLambda171115, true));
                    }
                    if (z7) {
                        WorkflowUiKt$$ExternalSyntheticLambda183 workflowUiKt$$ExternalSyntheticLambda1824 = new WorkflowUiKt$$ExternalSyntheticLambda183((byte) 0);
                        workflowUiKt$$ExternalSyntheticLambda1824.f$1 = journey2;
                        workflowUiKt$$ExternalSyntheticLambda1824.f$2 = workflowState;
                        workflowUiKt$$ExternalSyntheticLambda1824.f$3 = function9;
                        workflowUiKt$$ExternalSyntheticLambda1824.f$4 = function4;
                        workflowUiKt$$ExternalSyntheticLambda1824.f$5 = repairStepSlice;
                        workflowUiKt$$ExternalSyntheticLambda1824.f$6 = z4;
                        VarHandle.storeStoreFence();
                        WorkflowUiKt.card(lazyListIntervalContent, "error", new ComposableLambdaImpl(1862621911, workflowUiKt$$ExternalSyntheticLambda1824, true));
                    }
                    z6 = z5;
                    if (z6) {
                        i = 0;
                    } else {
                        i = 0;
                    }
                    arrayListPlus = CollectionsKt.plus((Collection) workflowState.basicChecks, (Iterable) workflowState.checks);
                    if (arrayListPlus.isEmpty()) {
                        i3 = i;
                    } else {
                        size = arrayListPlus.size();
                        i2 = i;
                        while (true) {
                            if (i2 < size) {
                                Object obj115 = arrayListPlus.get(i2);
                                i2++;
                                check = (Check) obj115;
                                if (check.ok) {
                                }
                            } else {
                                i3 = i;
                            }
                        }
                    }
                    if (journey2 != Journey.Choose) {
                        WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda18111112 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 1);
                        workflowUiKt$$ExternalSyntheticLambda18111112.f$0 = repairStepSlice;
                        workflowUiKt$$ExternalSyntheticLambda18111112.f$1 = function9;
                        VarHandle.storeStoreFence();
                        WorkflowUiKt.card(lazyListIntervalContent, "unsupported_support", new ComposableLambdaImpl(1573169884, workflowUiKt$$ExternalSyntheticLambda18111112, true));
                    }
                    return Unit.INSTANCE;
                case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                    if (screen != Screen.Prepare) {
                        WorkflowUiKt$$ExternalSyntheticLambda46 workflowUiKt$$ExternalSyntheticLambda411 = new WorkflowUiKt$$ExternalSyntheticLambda46((byte) 2);
                        workflowUiKt$$ExternalSyntheticLambda411.f$0 = workflowState;
                        workflowUiKt$$ExternalSyntheticLambda411.f$4 = cta;
                        workflowUiKt$$ExternalSyntheticLambda411.f$2 = function6;
                        workflowUiKt$$ExternalSyntheticLambda411.f$3 = downloadStepSlice;
                        workflowUiKt$$ExternalSyntheticLambda411.f$1 = elapsedTimerSlice2;
                        VarHandle.storeStoreFence();
                        WorkflowUiKt.card(lazyListIntervalContent, "prepare", new ComposableLambdaImpl(1958279725, workflowUiKt$$ExternalSyntheticLambda411, true));
                    } else {
                        WorkflowUiKt$$ExternalSyntheticLambda46 workflowUiKt$$ExternalSyntheticLambda412 = new WorkflowUiKt$$ExternalSyntheticLambda46((byte) 2);
                        workflowUiKt$$ExternalSyntheticLambda412.f$0 = workflowState;
                        workflowUiKt$$ExternalSyntheticLambda412.f$4 = cta;
                        workflowUiKt$$ExternalSyntheticLambda412.f$2 = function6;
                        workflowUiKt$$ExternalSyntheticLambda412.f$3 = downloadStepSlice;
                        workflowUiKt$$ExternalSyntheticLambda412.f$1 = elapsedTimerSlice2;
                        VarHandle.storeStoreFence();
                        WorkflowUiKt.card(lazyListIntervalContent, "prepare", new ComposableLambdaImpl(1958279725, workflowUiKt$$ExternalSyntheticLambda412, true));
                    }
                    z6 = z5;
                    if (z6) {
                        i = 0;
                    } else {
                        i = 0;
                    }
                    arrayListPlus = CollectionsKt.plus((Collection) workflowState.basicChecks, (Iterable) workflowState.checks);
                    if (arrayListPlus.isEmpty()) {
                        i3 = i;
                    } else {
                        size = arrayListPlus.size();
                        i2 = i;
                        while (true) {
                            if (i2 < size) {
                                Object obj116 = arrayListPlus.get(i2);
                                i2++;
                                check = (Check) obj116;
                                if (check.ok) {
                                }
                            } else {
                                i3 = i;
                            }
                        }
                    }
                    if (journey2 != Journey.Choose) {
                        WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda18111113 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 1);
                        workflowUiKt$$ExternalSyntheticLambda18111113.f$0 = repairStepSlice;
                        workflowUiKt$$ExternalSyntheticLambda18111113.f$1 = function9;
                        VarHandle.storeStoreFence();
                        WorkflowUiKt.card(lazyListIntervalContent, "unsupported_support", new ComposableLambdaImpl(1573169884, workflowUiKt$$ExternalSyntheticLambda18111113, true));
                    }
                    return Unit.INSTANCE;
                case 4:
                    WorkflowUiKt$$ExternalSyntheticLambda185 workflowUiKt$$ExternalSyntheticLambda1825 = new WorkflowUiKt$$ExternalSyntheticLambda185((byte) 0);
                    workflowUiKt$$ExternalSyntheticLambda1825.f$1 = workflowState;
                    workflowUiKt$$ExternalSyntheticLambda1825.f$2 = i4;
                    workflowUiKt$$ExternalSyntheticLambda1825.f$4 = function14;
                    workflowUiKt$$ExternalSyntheticLambda1825.f$5 = function9;
                    workflowUiKt$$ExternalSyntheticLambda1825.f$6 = mutableState;
                    workflowUiKt$$ExternalSyntheticLambda1825.f$8 = parcelableSnapshotMutableIntState;
                    workflowUiKt$$ExternalSyntheticLambda1825.f$9 = mutableState2;
                    VarHandle.storeStoreFence();
                    WorkflowUiKt.card(lazyListIntervalContent, "activation", new ComposableLambdaImpl(1629049067, workflowUiKt$$ExternalSyntheticLambda1825, true));
                    z6 = z5;
                    if (z6) {
                        i = 0;
                    } else {
                        i = 0;
                    }
                    arrayListPlus = CollectionsKt.plus((Collection) workflowState.basicChecks, (Iterable) workflowState.checks);
                    if (arrayListPlus.isEmpty()) {
                        i3 = i;
                    } else {
                        size = arrayListPlus.size();
                        i2 = i;
                        while (true) {
                            if (i2 < size) {
                                Object obj117 = arrayListPlus.get(i2);
                                i2++;
                                check = (Check) obj117;
                                if (check.ok) {
                                }
                            } else {
                                i3 = i;
                            }
                        }
                    }
                    if (journey2 != Journey.Choose) {
                        WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda18111114 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 1);
                        workflowUiKt$$ExternalSyntheticLambda18111114.f$0 = repairStepSlice;
                        workflowUiKt$$ExternalSyntheticLambda18111114.f$1 = function9;
                        VarHandle.storeStoreFence();
                        WorkflowUiKt.card(lazyListIntervalContent, "unsupported_support", new ComposableLambdaImpl(1573169884, workflowUiKt$$ExternalSyntheticLambda18111114, true));
                    }
                    return Unit.INSTANCE;
                case 5:
                    if (engineResume.getSupportOnly()) {
                        WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda1811120 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 0);
                        workflowUiKt$$ExternalSyntheticLambda1811120.f$0 = repairStepSlice;
                        workflowUiKt$$ExternalSyntheticLambda1811120.f$1 = function9;
                        VarHandle.storeStoreFence();
                        WorkflowUiKt.card(lazyListIntervalContent, "engine_support", new ComposableLambdaImpl(-928515535, workflowUiKt$$ExternalSyntheticLambda1811120, true));
                    } else if (workflowState.vivoPostFixRetryable) {
                        if (workflowState.preservationReviewPending) {
                            errorKind = errorKind2;
                            iOrdinal = flashStepSlice.installStage.ordinal();
                            if (iOrdinal == 0) {
                                if (romProfile.getSimLockUpgrade()) {
                                    WorkflowUiKt$$ExternalSyntheticLambda174 workflowUiKt$$ExternalSyntheticLambda171116 = new WorkflowUiKt$$ExternalSyntheticLambda174((byte) 11);
                                    workflowUiKt$$ExternalSyntheticLambda171116.f$0 = workflowState;
                                    workflowUiKt$$ExternalSyntheticLambda171116.f$1 = function6;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "sim_prerequisite", new ComposableLambdaImpl(211764428, workflowUiKt$$ExternalSyntheticLambda171116, true));
                                }
                                if (!ArraysKt.toSet(new ErrorKind[]{ErrorKind.RootRestart, ErrorKind.ManualRestart}).contains(errorKind)) {
                                    WorkflowUiKt$$ExternalSyntheticLambda148 workflowUiKt$$ExternalSyntheticLambda1418 = new WorkflowUiKt$$ExternalSyntheticLambda148((byte) 18);
                                    workflowUiKt$$ExternalSyntheticLambda1418.f$0 = workflowState;
                                    workflowUiKt$$ExternalSyntheticLambda1418.f$2 = flashStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda1418.f$1 = elapsedTimerSlice2;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "root_wait", new ComposableLambdaImpl(-797568843, workflowUiKt$$ExternalSyntheticLambda1418, true));
                                }
                                if (!workflowState.busy) {
                                    WorkflowUiKt$$ExternalSyntheticLambda191 workflowUiKt$$ExternalSyntheticLambda1911117 = new WorkflowUiKt$$ExternalSyntheticLambda191((byte) 0);
                                    workflowUiKt$$ExternalSyntheticLambda1911117.f$0 = chooseStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda1911117.f$1 = function15;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "rescue", new ComposableLambdaImpl(1412599956, workflowUiKt$$ExternalSyntheticLambda1911117, true));
                                }
                            } else if (iOrdinal == 1) {
                                if (romProfile.getUsesUeFlowUi()) {
                                    WorkflowUiKt$$ExternalSyntheticLambda192 workflowUiKt$$ExternalSyntheticLambda1911118 = new WorkflowUiKt$$ExternalSyntheticLambda192((byte) 0);
                                    workflowUiKt$$ExternalSyntheticLambda1911118.f$0 = workflowState;
                                    workflowUiKt$$ExternalSyntheticLambda1911118.f$1 = z12;
                                    workflowUiKt$$ExternalSyntheticLambda1911118.f$2 = function11;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "review", new ComposableLambdaImpl(545037837, workflowUiKt$$ExternalSyntheticLambda1911118, true));
                                    r15 = 1;
                                } else {
                                    if (workflowState.writesEnabled) {
                                        WorkflowUiKt$$ExternalSyntheticLambda194 workflowUiKt$$ExternalSyntheticLambda1911119 = new WorkflowUiKt$$ExternalSyntheticLambda194((byte) 0);
                                        workflowUiKt$$ExternalSyntheticLambda1911119.f$0 = flashStepSlice;
                                        workflowUiKt$$ExternalSyntheticLambda1911119.f$1 = z12;
                                        workflowUiKt$$ExternalSyntheticLambda1911119.f$2 = function11;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "backup", new ComposableLambdaImpl(-1412007191, workflowUiKt$$ExternalSyntheticLambda1911119, true));
                                    }
                                    WorkflowUiKt$$ExternalSyntheticLambda195 workflowUiKt$$ExternalSyntheticLambda19111110 = new WorkflowUiKt$$ExternalSyntheticLambda195((byte) 0);
                                    workflowUiKt$$ExternalSyntheticLambda19111110.f$0 = flashStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda19111110.f$1 = workflowState;
                                    VarHandle.storeStoreFence();
                                    r15 = 1;
                                    WorkflowUiKt.card(lazyListIntervalContent, "review", new ComposableLambdaImpl(1673746532, workflowUiKt$$ExternalSyntheticLambda19111110, true));
                                }
                                if (workflowState.getShowsRescueChoice()) {
                                    WorkflowUiKt$$ExternalSyntheticLambda191 workflowUiKt$$ExternalSyntheticLambda19111111 = new WorkflowUiKt$$ExternalSyntheticLambda191(r15);
                                    workflowUiKt$$ExternalSyntheticLambda19111111.f$0 = chooseStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda19111111.f$1 = function15;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "rescue", new ComposableLambdaImpl(-464295434, workflowUiKt$$ExternalSyntheticLambda19111111, r15));
                                }
                            } else if (iOrdinal == 2) {
                                WorkflowUiKt$$ExternalSyntheticLambda188 workflowUiKt$$ExternalSyntheticLambda18111115 = new WorkflowUiKt$$ExternalSyntheticLambda188((byte) 1);
                                workflowUiKt$$ExternalSyntheticLambda18111115.f$1 = flashStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda18111115.f$2 = elapsedTimerSlice2;
                                workflowUiKt$$ExternalSyntheticLambda18111115.f$0 = workflowState;
                                workflowUiKt$$ExternalSyntheticLambda18111115.f$3 = function9;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(393052105, workflowUiKt$$ExternalSyntheticLambda18111115, true));
                            } else if (iOrdinal != 3) {
                                if (iOrdinal == 4) {
                                    WorkflowUiKt$$ExternalSyntheticLambda188 workflowUiKt$$ExternalSyntheticLambda18111116 = new WorkflowUiKt$$ExternalSyntheticLambda188((byte) 1);
                                    workflowUiKt$$ExternalSyntheticLambda18111116.f$1 = flashStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda18111116.f$2 = elapsedTimerSlice2;
                                    workflowUiKt$$ExternalSyntheticLambda18111116.f$0 = workflowState;
                                    workflowUiKt$$ExternalSyntheticLambda18111116.f$3 = function9;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(393052105, workflowUiKt$$ExternalSyntheticLambda18111116, true));
                                } else {
                                    if (iOrdinal != 5) {
                                        ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                                        return null;
                                    }
                                    WorkflowUiKt.card(lazyListIntervalContent, "preservation_ready", KitKt.f75lambda$80170416);
                                }
                            } else if (romProfile.getUsesUeFlowUi()) {
                                if (z17) {
                                    WorkflowUiKt.card(lazyListIntervalContent, "consent_block", KitKt.f69lambda$670308908);
                                }
                                WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda5119 = new WorkflowUiKt$$ExternalSyntheticLambda52(b);
                                workflowUiKt$$ExternalSyntheticLambda5119.f$0 = workflowState;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "resume", new ComposableLambdaImpl(1211584655, workflowUiKt$$ExternalSyntheticLambda5119, true));
                            } else {
                                WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda51110 = new WorkflowUiKt$$ExternalSyntheticLambda52((byte) 17);
                                workflowUiKt$$ExternalSyntheticLambda51110.f$0 = workflowState;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "resume", new ComposableLambdaImpl(-1954673946, workflowUiKt$$ExternalSyntheticLambda51110, true));
                                if (z17) {
                                    WorkflowUiKt.card(lazyListIntervalContent, "consent_block", KitKt.f71lambda$745460373);
                                }
                                WorkflowUiKt$$ExternalSyntheticLambda200 workflowUiKt$$ExternalSyntheticLambda209 = new WorkflowUiKt$$ExternalSyntheticLambda200((byte) 0);
                                workflowUiKt$$ExternalSyntheticLambda209.f$0 = flashStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda209.f$1 = elapsedTimerSlice2;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(132213519, workflowUiKt$$ExternalSyntheticLambda209, true));
                            }
                        } else {
                            errorKind = errorKind2;
                            iOrdinal = flashStepSlice.installStage.ordinal();
                            if (iOrdinal == 0) {
                                if (romProfile.getSimLockUpgrade()) {
                                    WorkflowUiKt$$ExternalSyntheticLambda174 workflowUiKt$$ExternalSyntheticLambda171117 = new WorkflowUiKt$$ExternalSyntheticLambda174((byte) 11);
                                    workflowUiKt$$ExternalSyntheticLambda171117.f$0 = workflowState;
                                    workflowUiKt$$ExternalSyntheticLambda171117.f$1 = function6;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "sim_prerequisite", new ComposableLambdaImpl(211764428, workflowUiKt$$ExternalSyntheticLambda171117, true));
                                }
                                if (!ArraysKt.toSet(new ErrorKind[]{ErrorKind.RootRestart, ErrorKind.ManualRestart}).contains(errorKind)) {
                                    WorkflowUiKt$$ExternalSyntheticLambda148 workflowUiKt$$ExternalSyntheticLambda1419 = new WorkflowUiKt$$ExternalSyntheticLambda148((byte) 18);
                                    workflowUiKt$$ExternalSyntheticLambda1419.f$0 = workflowState;
                                    workflowUiKt$$ExternalSyntheticLambda1419.f$2 = flashStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda1419.f$1 = elapsedTimerSlice2;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "root_wait", new ComposableLambdaImpl(-797568843, workflowUiKt$$ExternalSyntheticLambda1419, true));
                                }
                                if (!workflowState.busy) {
                                    WorkflowUiKt$$ExternalSyntheticLambda191 workflowUiKt$$ExternalSyntheticLambda19111112 = new WorkflowUiKt$$ExternalSyntheticLambda191((byte) 0);
                                    workflowUiKt$$ExternalSyntheticLambda19111112.f$0 = chooseStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda19111112.f$1 = function15;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "rescue", new ComposableLambdaImpl(1412599956, workflowUiKt$$ExternalSyntheticLambda19111112, true));
                                }
                            } else if (iOrdinal == 1) {
                                if (romProfile.getUsesUeFlowUi()) {
                                    WorkflowUiKt$$ExternalSyntheticLambda192 workflowUiKt$$ExternalSyntheticLambda19111113 = new WorkflowUiKt$$ExternalSyntheticLambda192((byte) 0);
                                    workflowUiKt$$ExternalSyntheticLambda19111113.f$0 = workflowState;
                                    workflowUiKt$$ExternalSyntheticLambda19111113.f$1 = z12;
                                    workflowUiKt$$ExternalSyntheticLambda19111113.f$2 = function11;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "review", new ComposableLambdaImpl(545037837, workflowUiKt$$ExternalSyntheticLambda19111113, true));
                                    r15 = 1;
                                } else {
                                    if (workflowState.writesEnabled) {
                                        WorkflowUiKt$$ExternalSyntheticLambda194 workflowUiKt$$ExternalSyntheticLambda19111114 = new WorkflowUiKt$$ExternalSyntheticLambda194((byte) 0);
                                        workflowUiKt$$ExternalSyntheticLambda19111114.f$0 = flashStepSlice;
                                        workflowUiKt$$ExternalSyntheticLambda19111114.f$1 = z12;
                                        workflowUiKt$$ExternalSyntheticLambda19111114.f$2 = function11;
                                        VarHandle.storeStoreFence();
                                        WorkflowUiKt.card(lazyListIntervalContent, "backup", new ComposableLambdaImpl(-1412007191, workflowUiKt$$ExternalSyntheticLambda19111114, true));
                                    }
                                    WorkflowUiKt$$ExternalSyntheticLambda195 workflowUiKt$$ExternalSyntheticLambda19111115 = new WorkflowUiKt$$ExternalSyntheticLambda195((byte) 0);
                                    workflowUiKt$$ExternalSyntheticLambda19111115.f$0 = flashStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda19111115.f$1 = workflowState;
                                    VarHandle.storeStoreFence();
                                    r15 = 1;
                                    WorkflowUiKt.card(lazyListIntervalContent, "review", new ComposableLambdaImpl(1673746532, workflowUiKt$$ExternalSyntheticLambda19111115, true));
                                }
                                if (workflowState.getShowsRescueChoice()) {
                                    WorkflowUiKt$$ExternalSyntheticLambda191 workflowUiKt$$ExternalSyntheticLambda19111116 = new WorkflowUiKt$$ExternalSyntheticLambda191(r15);
                                    workflowUiKt$$ExternalSyntheticLambda19111116.f$0 = chooseStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda19111116.f$1 = function15;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "rescue", new ComposableLambdaImpl(-464295434, workflowUiKt$$ExternalSyntheticLambda19111116, r15));
                                }
                            } else if (iOrdinal == 2) {
                                WorkflowUiKt$$ExternalSyntheticLambda188 workflowUiKt$$ExternalSyntheticLambda18111117 = new WorkflowUiKt$$ExternalSyntheticLambda188((byte) 1);
                                workflowUiKt$$ExternalSyntheticLambda18111117.f$1 = flashStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda18111117.f$2 = elapsedTimerSlice2;
                                workflowUiKt$$ExternalSyntheticLambda18111117.f$0 = workflowState;
                                workflowUiKt$$ExternalSyntheticLambda18111117.f$3 = function9;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(393052105, workflowUiKt$$ExternalSyntheticLambda18111117, true));
                            } else if (iOrdinal != 3) {
                                if (iOrdinal == 4) {
                                    WorkflowUiKt$$ExternalSyntheticLambda188 workflowUiKt$$ExternalSyntheticLambda18111118 = new WorkflowUiKt$$ExternalSyntheticLambda188((byte) 1);
                                    workflowUiKt$$ExternalSyntheticLambda18111118.f$1 = flashStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda18111118.f$2 = elapsedTimerSlice2;
                                    workflowUiKt$$ExternalSyntheticLambda18111118.f$0 = workflowState;
                                    workflowUiKt$$ExternalSyntheticLambda18111118.f$3 = function9;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(393052105, workflowUiKt$$ExternalSyntheticLambda18111118, true));
                                } else {
                                    if (iOrdinal != 5) {
                                        ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                                        return null;
                                    }
                                    WorkflowUiKt.card(lazyListIntervalContent, "preservation_ready", KitKt.f75lambda$80170416);
                                }
                            } else if (romProfile.getUsesUeFlowUi()) {
                                if (z17) {
                                    WorkflowUiKt.card(lazyListIntervalContent, "consent_block", KitKt.f69lambda$670308908);
                                }
                                WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda51111 = new WorkflowUiKt$$ExternalSyntheticLambda52(b);
                                workflowUiKt$$ExternalSyntheticLambda51111.f$0 = workflowState;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "resume", new ComposableLambdaImpl(1211584655, workflowUiKt$$ExternalSyntheticLambda51111, true));
                            } else {
                                WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda51112 = new WorkflowUiKt$$ExternalSyntheticLambda52((byte) 17);
                                workflowUiKt$$ExternalSyntheticLambda51112.f$0 = workflowState;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "resume", new ComposableLambdaImpl(-1954673946, workflowUiKt$$ExternalSyntheticLambda51112, true));
                                if (z17) {
                                    WorkflowUiKt.card(lazyListIntervalContent, "consent_block", KitKt.f71lambda$745460373);
                                }
                                WorkflowUiKt$$ExternalSyntheticLambda200 workflowUiKt$$ExternalSyntheticLambda2010 = new WorkflowUiKt$$ExternalSyntheticLambda200((byte) 0);
                                workflowUiKt$$ExternalSyntheticLambda2010.f$0 = flashStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda2010.f$1 = elapsedTimerSlice2;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(132213519, workflowUiKt$$ExternalSyntheticLambda2010, true));
                            }
                        }
                    } else if (workflowState.preservationReviewPending) {
                        errorKind = errorKind2;
                        iOrdinal = flashStepSlice.installStage.ordinal();
                        if (iOrdinal == 0) {
                            if (romProfile.getSimLockUpgrade()) {
                                WorkflowUiKt$$ExternalSyntheticLambda174 workflowUiKt$$ExternalSyntheticLambda171118 = new WorkflowUiKt$$ExternalSyntheticLambda174((byte) 11);
                                workflowUiKt$$ExternalSyntheticLambda171118.f$0 = workflowState;
                                workflowUiKt$$ExternalSyntheticLambda171118.f$1 = function6;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "sim_prerequisite", new ComposableLambdaImpl(211764428, workflowUiKt$$ExternalSyntheticLambda171118, true));
                            }
                            if (!ArraysKt.toSet(new ErrorKind[]{ErrorKind.RootRestart, ErrorKind.ManualRestart}).contains(errorKind)) {
                                WorkflowUiKt$$ExternalSyntheticLambda148 workflowUiKt$$ExternalSyntheticLambda14110 = new WorkflowUiKt$$ExternalSyntheticLambda148((byte) 18);
                                workflowUiKt$$ExternalSyntheticLambda14110.f$0 = workflowState;
                                workflowUiKt$$ExternalSyntheticLambda14110.f$2 = flashStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda14110.f$1 = elapsedTimerSlice2;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "root_wait", new ComposableLambdaImpl(-797568843, workflowUiKt$$ExternalSyntheticLambda14110, true));
                            }
                            if (!workflowState.busy) {
                                WorkflowUiKt$$ExternalSyntheticLambda191 workflowUiKt$$ExternalSyntheticLambda19111117 = new WorkflowUiKt$$ExternalSyntheticLambda191((byte) 0);
                                workflowUiKt$$ExternalSyntheticLambda19111117.f$0 = chooseStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda19111117.f$1 = function15;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "rescue", new ComposableLambdaImpl(1412599956, workflowUiKt$$ExternalSyntheticLambda19111117, true));
                            }
                        } else if (iOrdinal == 1) {
                            if (romProfile.getUsesUeFlowUi()) {
                                WorkflowUiKt$$ExternalSyntheticLambda192 workflowUiKt$$ExternalSyntheticLambda19111118 = new WorkflowUiKt$$ExternalSyntheticLambda192((byte) 0);
                                workflowUiKt$$ExternalSyntheticLambda19111118.f$0 = workflowState;
                                workflowUiKt$$ExternalSyntheticLambda19111118.f$1 = z12;
                                workflowUiKt$$ExternalSyntheticLambda19111118.f$2 = function11;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "review", new ComposableLambdaImpl(545037837, workflowUiKt$$ExternalSyntheticLambda19111118, true));
                                r15 = 1;
                            } else {
                                if (workflowState.writesEnabled) {
                                    WorkflowUiKt$$ExternalSyntheticLambda194 workflowUiKt$$ExternalSyntheticLambda19111119 = new WorkflowUiKt$$ExternalSyntheticLambda194((byte) 0);
                                    workflowUiKt$$ExternalSyntheticLambda19111119.f$0 = flashStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda19111119.f$1 = z12;
                                    workflowUiKt$$ExternalSyntheticLambda19111119.f$2 = function11;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "backup", new ComposableLambdaImpl(-1412007191, workflowUiKt$$ExternalSyntheticLambda19111119, true));
                                }
                                WorkflowUiKt$$ExternalSyntheticLambda195 workflowUiKt$$ExternalSyntheticLambda191111110 = new WorkflowUiKt$$ExternalSyntheticLambda195((byte) 0);
                                workflowUiKt$$ExternalSyntheticLambda191111110.f$0 = flashStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda191111110.f$1 = workflowState;
                                VarHandle.storeStoreFence();
                                r15 = 1;
                                WorkflowUiKt.card(lazyListIntervalContent, "review", new ComposableLambdaImpl(1673746532, workflowUiKt$$ExternalSyntheticLambda191111110, true));
                            }
                            if (workflowState.getShowsRescueChoice()) {
                                WorkflowUiKt$$ExternalSyntheticLambda191 workflowUiKt$$ExternalSyntheticLambda191111111 = new WorkflowUiKt$$ExternalSyntheticLambda191(r15);
                                workflowUiKt$$ExternalSyntheticLambda191111111.f$0 = chooseStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda191111111.f$1 = function15;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "rescue", new ComposableLambdaImpl(-464295434, workflowUiKt$$ExternalSyntheticLambda191111111, r15));
                            }
                        } else if (iOrdinal == 2) {
                            WorkflowUiKt$$ExternalSyntheticLambda188 workflowUiKt$$ExternalSyntheticLambda18111119 = new WorkflowUiKt$$ExternalSyntheticLambda188((byte) 1);
                            workflowUiKt$$ExternalSyntheticLambda18111119.f$1 = flashStepSlice;
                            workflowUiKt$$ExternalSyntheticLambda18111119.f$2 = elapsedTimerSlice2;
                            workflowUiKt$$ExternalSyntheticLambda18111119.f$0 = workflowState;
                            workflowUiKt$$ExternalSyntheticLambda18111119.f$3 = function9;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(393052105, workflowUiKt$$ExternalSyntheticLambda18111119, true));
                        } else if (iOrdinal != 3) {
                            if (iOrdinal == 4) {
                                WorkflowUiKt$$ExternalSyntheticLambda188 workflowUiKt$$ExternalSyntheticLambda181111110 = new WorkflowUiKt$$ExternalSyntheticLambda188((byte) 1);
                                workflowUiKt$$ExternalSyntheticLambda181111110.f$1 = flashStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda181111110.f$2 = elapsedTimerSlice2;
                                workflowUiKt$$ExternalSyntheticLambda181111110.f$0 = workflowState;
                                workflowUiKt$$ExternalSyntheticLambda181111110.f$3 = function9;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(393052105, workflowUiKt$$ExternalSyntheticLambda181111110, true));
                            } else {
                                if (iOrdinal != 5) {
                                    ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                                    return null;
                                }
                                WorkflowUiKt.card(lazyListIntervalContent, "preservation_ready", KitKt.f75lambda$80170416);
                            }
                        } else if (romProfile.getUsesUeFlowUi()) {
                            if (z17) {
                                WorkflowUiKt.card(lazyListIntervalContent, "consent_block", KitKt.f69lambda$670308908);
                            }
                            WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda51113 = new WorkflowUiKt$$ExternalSyntheticLambda52(b);
                            workflowUiKt$$ExternalSyntheticLambda51113.f$0 = workflowState;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "resume", new ComposableLambdaImpl(1211584655, workflowUiKt$$ExternalSyntheticLambda51113, true));
                        } else {
                            WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda51114 = new WorkflowUiKt$$ExternalSyntheticLambda52((byte) 17);
                            workflowUiKt$$ExternalSyntheticLambda51114.f$0 = workflowState;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "resume", new ComposableLambdaImpl(-1954673946, workflowUiKt$$ExternalSyntheticLambda51114, true));
                            if (z17) {
                                WorkflowUiKt.card(lazyListIntervalContent, "consent_block", KitKt.f71lambda$745460373);
                            }
                            WorkflowUiKt$$ExternalSyntheticLambda200 workflowUiKt$$ExternalSyntheticLambda2011 = new WorkflowUiKt$$ExternalSyntheticLambda200((byte) 0);
                            workflowUiKt$$ExternalSyntheticLambda2011.f$0 = flashStepSlice;
                            workflowUiKt$$ExternalSyntheticLambda2011.f$1 = elapsedTimerSlice2;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(132213519, workflowUiKt$$ExternalSyntheticLambda2011, true));
                        }
                    } else {
                        errorKind = errorKind2;
                        iOrdinal = flashStepSlice.installStage.ordinal();
                        if (iOrdinal == 0) {
                            if (romProfile.getSimLockUpgrade()) {
                                WorkflowUiKt$$ExternalSyntheticLambda174 workflowUiKt$$ExternalSyntheticLambda171119 = new WorkflowUiKt$$ExternalSyntheticLambda174((byte) 11);
                                workflowUiKt$$ExternalSyntheticLambda171119.f$0 = workflowState;
                                workflowUiKt$$ExternalSyntheticLambda171119.f$1 = function6;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "sim_prerequisite", new ComposableLambdaImpl(211764428, workflowUiKt$$ExternalSyntheticLambda171119, true));
                            }
                            if (!ArraysKt.toSet(new ErrorKind[]{ErrorKind.RootRestart, ErrorKind.ManualRestart}).contains(errorKind)) {
                                WorkflowUiKt$$ExternalSyntheticLambda148 workflowUiKt$$ExternalSyntheticLambda14111 = new WorkflowUiKt$$ExternalSyntheticLambda148((byte) 18);
                                workflowUiKt$$ExternalSyntheticLambda14111.f$0 = workflowState;
                                workflowUiKt$$ExternalSyntheticLambda14111.f$2 = flashStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda14111.f$1 = elapsedTimerSlice2;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "root_wait", new ComposableLambdaImpl(-797568843, workflowUiKt$$ExternalSyntheticLambda14111, true));
                            }
                            if (!workflowState.busy) {
                                WorkflowUiKt$$ExternalSyntheticLambda191 workflowUiKt$$ExternalSyntheticLambda191111112 = new WorkflowUiKt$$ExternalSyntheticLambda191((byte) 0);
                                workflowUiKt$$ExternalSyntheticLambda191111112.f$0 = chooseStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda191111112.f$1 = function15;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "rescue", new ComposableLambdaImpl(1412599956, workflowUiKt$$ExternalSyntheticLambda191111112, true));
                            }
                        } else if (iOrdinal == 1) {
                            if (romProfile.getUsesUeFlowUi()) {
                                WorkflowUiKt$$ExternalSyntheticLambda192 workflowUiKt$$ExternalSyntheticLambda191111113 = new WorkflowUiKt$$ExternalSyntheticLambda192((byte) 0);
                                workflowUiKt$$ExternalSyntheticLambda191111113.f$0 = workflowState;
                                workflowUiKt$$ExternalSyntheticLambda191111113.f$1 = z12;
                                workflowUiKt$$ExternalSyntheticLambda191111113.f$2 = function11;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "review", new ComposableLambdaImpl(545037837, workflowUiKt$$ExternalSyntheticLambda191111113, true));
                                r15 = 1;
                            } else {
                                if (workflowState.writesEnabled) {
                                    WorkflowUiKt$$ExternalSyntheticLambda194 workflowUiKt$$ExternalSyntheticLambda191111114 = new WorkflowUiKt$$ExternalSyntheticLambda194((byte) 0);
                                    workflowUiKt$$ExternalSyntheticLambda191111114.f$0 = flashStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda191111114.f$1 = z12;
                                    workflowUiKt$$ExternalSyntheticLambda191111114.f$2 = function11;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "backup", new ComposableLambdaImpl(-1412007191, workflowUiKt$$ExternalSyntheticLambda191111114, true));
                                }
                                WorkflowUiKt$$ExternalSyntheticLambda195 workflowUiKt$$ExternalSyntheticLambda191111115 = new WorkflowUiKt$$ExternalSyntheticLambda195((byte) 0);
                                workflowUiKt$$ExternalSyntheticLambda191111115.f$0 = flashStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda191111115.f$1 = workflowState;
                                VarHandle.storeStoreFence();
                                r15 = 1;
                                WorkflowUiKt.card(lazyListIntervalContent, "review", new ComposableLambdaImpl(1673746532, workflowUiKt$$ExternalSyntheticLambda191111115, true));
                            }
                            if (workflowState.getShowsRescueChoice()) {
                                WorkflowUiKt$$ExternalSyntheticLambda191 workflowUiKt$$ExternalSyntheticLambda191111116 = new WorkflowUiKt$$ExternalSyntheticLambda191(r15);
                                workflowUiKt$$ExternalSyntheticLambda191111116.f$0 = chooseStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda191111116.f$1 = function15;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "rescue", new ComposableLambdaImpl(-464295434, workflowUiKt$$ExternalSyntheticLambda191111116, r15));
                            }
                        } else if (iOrdinal == 2) {
                            WorkflowUiKt$$ExternalSyntheticLambda188 workflowUiKt$$ExternalSyntheticLambda181111111 = new WorkflowUiKt$$ExternalSyntheticLambda188((byte) 1);
                            workflowUiKt$$ExternalSyntheticLambda181111111.f$1 = flashStepSlice;
                            workflowUiKt$$ExternalSyntheticLambda181111111.f$2 = elapsedTimerSlice2;
                            workflowUiKt$$ExternalSyntheticLambda181111111.f$0 = workflowState;
                            workflowUiKt$$ExternalSyntheticLambda181111111.f$3 = function9;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(393052105, workflowUiKt$$ExternalSyntheticLambda181111111, true));
                        } else if (iOrdinal != 3) {
                            if (iOrdinal == 4) {
                                WorkflowUiKt$$ExternalSyntheticLambda188 workflowUiKt$$ExternalSyntheticLambda181111112 = new WorkflowUiKt$$ExternalSyntheticLambda188((byte) 1);
                                workflowUiKt$$ExternalSyntheticLambda181111112.f$1 = flashStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda181111112.f$2 = elapsedTimerSlice2;
                                workflowUiKt$$ExternalSyntheticLambda181111112.f$0 = workflowState;
                                workflowUiKt$$ExternalSyntheticLambda181111112.f$3 = function9;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(393052105, workflowUiKt$$ExternalSyntheticLambda181111112, true));
                            } else {
                                if (iOrdinal != 5) {
                                    ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                                    return null;
                                }
                                WorkflowUiKt.card(lazyListIntervalContent, "preservation_ready", KitKt.f75lambda$80170416);
                            }
                        } else if (romProfile.getUsesUeFlowUi()) {
                            if (z17) {
                                WorkflowUiKt.card(lazyListIntervalContent, "consent_block", KitKt.f69lambda$670308908);
                            }
                            WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda51115 = new WorkflowUiKt$$ExternalSyntheticLambda52(b);
                            workflowUiKt$$ExternalSyntheticLambda51115.f$0 = workflowState;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "resume", new ComposableLambdaImpl(1211584655, workflowUiKt$$ExternalSyntheticLambda51115, true));
                        } else {
                            WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda51116 = new WorkflowUiKt$$ExternalSyntheticLambda52((byte) 17);
                            workflowUiKt$$ExternalSyntheticLambda51116.f$0 = workflowState;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "resume", new ComposableLambdaImpl(-1954673946, workflowUiKt$$ExternalSyntheticLambda51116, true));
                            if (z17) {
                                WorkflowUiKt.card(lazyListIntervalContent, "consent_block", KitKt.f71lambda$745460373);
                            }
                            WorkflowUiKt$$ExternalSyntheticLambda200 workflowUiKt$$ExternalSyntheticLambda2012 = new WorkflowUiKt$$ExternalSyntheticLambda200((byte) 0);
                            workflowUiKt$$ExternalSyntheticLambda2012.f$0 = flashStepSlice;
                            workflowUiKt$$ExternalSyntheticLambda2012.f$1 = elapsedTimerSlice2;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(132213519, workflowUiKt$$ExternalSyntheticLambda2012, true));
                        }
                    }
                    z6 = z5;
                    if (z6) {
                        i = 0;
                    } else {
                        i = 0;
                    }
                    arrayListPlus = CollectionsKt.plus((Collection) workflowState.basicChecks, (Iterable) workflowState.checks);
                    if (arrayListPlus.isEmpty()) {
                        i3 = i;
                    } else {
                        size = arrayListPlus.size();
                        i2 = i;
                        while (true) {
                            if (i2 < size) {
                                Object obj118 = arrayListPlus.get(i2);
                                i2++;
                                check = (Check) obj118;
                                if (check.ok) {
                                }
                            } else {
                                i3 = i;
                            }
                        }
                    }
                    if (journey2 != Journey.Choose) {
                        WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda181111113 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 1);
                        workflowUiKt$$ExternalSyntheticLambda181111113.f$0 = repairStepSlice;
                        workflowUiKt$$ExternalSyntheticLambda181111113.f$1 = function9;
                        VarHandle.storeStoreFence();
                        WorkflowUiKt.card(lazyListIntervalContent, "unsupported_support", new ComposableLambdaImpl(1573169884, workflowUiKt$$ExternalSyntheticLambda181111113, true));
                    }
                    return Unit.INSTANCE;
                case 6:
                    WorkflowUiKt$$ExternalSyntheticLambda174 workflowUiKt$$ExternalSyntheticLambda1711110 = new WorkflowUiKt$$ExternalSyntheticLambda174((byte) 12);
                    workflowUiKt$$ExternalSyntheticLambda1711110.f$0 = workflowState;
                    workflowUiKt$$ExternalSyntheticLambda1711110.f$1 = function9;
                    VarHandle.storeStoreFence();
                    WorkflowUiKt.card(lazyListIntervalContent, "result", new ComposableLambdaImpl(185651437, workflowUiKt$$ExternalSyntheticLambda1711110, true));
                    if (workflowState.completionBoot == CompletionBoot.NeedsSupport) {
                        WorkflowUiKt$$ExternalSyntheticLambda40 workflowUiKt$$ExternalSyntheticLambda44 = new WorkflowUiKt$$ExternalSyntheticLambda40((byte) 2);
                        workflowUiKt$$ExternalSyntheticLambda44.f$0 = workflowState;
                        workflowUiKt$$ExternalSyntheticLambda44.f$1 = elapsedTimerSlice2;
                        VarHandle.storeStoreFence();
                        WorkflowUiKt.card(lazyListIntervalContent, "boot_diagnostic", new ComposableLambdaImpl(497269298, workflowUiKt$$ExternalSyntheticLambda44, true));
                    }
                    if (workflowState.keepRecovery.length() > 0) {
                        WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda51117 = new WorkflowUiKt$$ExternalSyntheticLambda52(b6);
                        workflowUiKt$$ExternalSyntheticLambda51117.f$0 = workflowState;
                        VarHandle.storeStoreFence();
                        WorkflowUiKt.card(lazyListIntervalContent, "keep_recovery", new ComposableLambdaImpl(-1024173349, workflowUiKt$$ExternalSyntheticLambda51117, true));
                    }
                    if (workflowState.keepArt.length() > 0) {
                        WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda51118 = new WorkflowUiKt$$ExternalSyntheticLambda52((byte) 19);
                        workflowUiKt$$ExternalSyntheticLambda51118.f$0 = workflowState;
                        VarHandle.storeStoreFence();
                        WorkflowUiKt.card(lazyListIntervalContent, "keep_art", new ComposableLambdaImpl(-512095238, workflowUiKt$$ExternalSyntheticLambda51118, true));
                    }
                    if (!workflowState.keepUsers.isEmpty()) {
                        WorkflowUiKt$$ExternalSyntheticLambda174 workflowUiKt$$ExternalSyntheticLambda1711111 = new WorkflowUiKt$$ExternalSyntheticLambda174((byte) 13);
                        workflowUiKt$$ExternalSyntheticLambda1711111.f$0 = workflowState;
                        workflowUiKt$$ExternalSyntheticLambda1711111.f$1 = function6;
                        VarHandle.storeStoreFence();
                        WorkflowUiKt.card(lazyListIntervalContent, "keep_users", new ComposableLambdaImpl(-17127, workflowUiKt$$ExternalSyntheticLambda1711111, true));
                    }
                    if (!z8) {
                        WorkflowUiKt$$ExternalSyntheticLambda177 workflowUiKt$$ExternalSyntheticLambda1711112 = new WorkflowUiKt$$ExternalSyntheticLambda177((byte) 7);
                        workflowUiKt$$ExternalSyntheticLambda1711112.f$1 = workflowState;
                        workflowUiKt$$ExternalSyntheticLambda1711112.f$2 = function5;
                        workflowUiKt$$ExternalSyntheticLambda1711112.f$3 = function6;
                        VarHandle.storeStoreFence();
                        WorkflowUiKt.card(lazyListIntervalContent, "sim_connection", new ComposableLambdaImpl(512060984, workflowUiKt$$ExternalSyntheticLambda1711112, true));
                    }
                    if (romProfile.getUsesUeFlowUi()) {
                        r16 = 1;
                    } else {
                        r16 = 1;
                    }
                    if (!romProfile.getUsesUeFlowUi()) {
                        WorkflowUiKt$$ExternalSyntheticLambda195 workflowUiKt$$ExternalSyntheticLambda1922 = new WorkflowUiKt$$ExternalSyntheticLambda195(r16);
                        workflowUiKt$$ExternalSyntheticLambda1922.f$0 = flashStepSlice;
                        workflowUiKt$$ExternalSyntheticLambda1922.f$1 = workflowState;
                        VarHandle.storeStoreFence();
                        WorkflowUiKt.card(lazyListIntervalContent, "summary", new ComposableLambdaImpl(1536217206, workflowUiKt$$ExternalSyntheticLambda1922, r16));
                    }
                    z6 = z5;
                    if (z6) {
                        i = 0;
                    } else {
                        i = 0;
                    }
                    arrayListPlus = CollectionsKt.plus((Collection) workflowState.basicChecks, (Iterable) workflowState.checks);
                    if (arrayListPlus.isEmpty()) {
                        i3 = i;
                    } else {
                        size = arrayListPlus.size();
                        i2 = i;
                        while (true) {
                            if (i2 < size) {
                                Object obj119 = arrayListPlus.get(i2);
                                i2++;
                                check = (Check) obj119;
                                if (check.ok) {
                                }
                            } else {
                                i3 = i;
                            }
                        }
                    }
                    if (journey2 != Journey.Choose) {
                        WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda181111114 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 1);
                        workflowUiKt$$ExternalSyntheticLambda181111114.f$0 = repairStepSlice;
                        workflowUiKt$$ExternalSyntheticLambda181111114.f$1 = function9;
                        VarHandle.storeStoreFence();
                        WorkflowUiKt.card(lazyListIntervalContent, "unsupported_support", new ComposableLambdaImpl(1573169884, workflowUiKt$$ExternalSyntheticLambda181111114, true));
                    }
                    return Unit.INSTANCE;
                default:
                    ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                    return null;
            }
        }
        function1 = function7;
        appUpdate = null;
        if (appUpdate != null) {
            WorkflowUiKt$$ExternalSyntheticLambda148 workflowUiKt$$ExternalSyntheticLambda1420 = new WorkflowUiKt$$ExternalSyntheticLambda148((byte) 19);
            workflowUiKt$$ExternalSyntheticLambda1420.f$0 = appUpdate;
            workflowUiKt$$ExternalSyntheticLambda1420.f$2 = mutableState;
            workflowUiKt$$ExternalSyntheticLambda1420.f$1 = parcelableSnapshotMutableLongState;
            VarHandle.storeStoreFence();
            WorkflowUiKt.card(lazyListIntervalContent, "home_update_banner", new ComposableLambdaImpl(-1869766447, workflowUiKt$$ExternalSyntheticLambda1420, true));
        }
        b4 = 14;
        if (z16) {
            WorkflowUiKt$$ExternalSyntheticLambda174 workflowUiKt$$ExternalSyntheticLambda1722 = new WorkflowUiKt$$ExternalSyntheticLambda174(b4);
            workflowUiKt$$ExternalSyntheticLambda1722.f$0 = workflowState;
            workflowUiKt$$ExternalSyntheticLambda1722.f$1 = function9;
            VarHandle.storeStoreFence();
            WorkflowUiKt.card(lazyListIntervalContent, "app_update", new ComposableLambdaImpl(-53992400, workflowUiKt$$ExternalSyntheticLambda1722, true));
        } else {
            WorkflowUiKt$$ExternalSyntheticLambda174 workflowUiKt$$ExternalSyntheticLambda1723 = new WorkflowUiKt$$ExternalSyntheticLambda174(b4);
            workflowUiKt$$ExternalSyntheticLambda1723.f$0 = workflowState;
            workflowUiKt$$ExternalSyntheticLambda1723.f$1 = function9;
            VarHandle.storeStoreFence();
            WorkflowUiKt.card(lazyListIntervalContent, "app_update", new ComposableLambdaImpl(-53992400, workflowUiKt$$ExternalSyntheticLambda1723, true));
        }
        if (!z14) {
            WorkflowUiKt.card(lazyListIntervalContent, "archive_available", KitKt.f53lambda$1883894651);
        }
        b5 = 15;
        if (!z8) {
            WorkflowUiKt$$ExternalSyntheticLambda174 workflowUiKt$$ExternalSyntheticLambda1724 = new WorkflowUiKt$$ExternalSyntheticLambda174(b5);
            workflowUiKt$$ExternalSyntheticLambda1724.f$0 = workflowState;
            workflowUiKt$$ExternalSyntheticLambda1724.f$1 = function1;
            VarHandle.storeStoreFence();
            WorkflowUiKt.card(lazyListIntervalContent, "connection_error", new ComposableLambdaImpl(-68120604, workflowUiKt$$ExternalSyntheticLambda1724, true));
        }
        journey = Journey.Install;
        function2 = function1;
        elapsedTimerSlice2 = elapsedTimerSlice;
        if (journey2 == journey) {
            WorkflowUiKt$$ExternalSyntheticLambda214 workflowUiKt$$ExternalSyntheticLambda215 = new WorkflowUiKt$$ExternalSyntheticLambda214(b3);
            workflowUiKt$$ExternalSyntheticLambda215.f$0 = elapsedTimerSlice2;
            VarHandle.storeStoreFence();
            WorkflowUiKt.card(lazyListIntervalContent, "boot_wait", new ComposableLambdaImpl(1747653443, workflowUiKt$$ExternalSyntheticLambda215, true));
        }
        zShouldShowUnifiedUeRepairCenter = KitKt.shouldShowUnifiedUeRepairCenter(journey2, workflowState, z7);
        if (zShouldShowUnifiedUeRepairCenter) {
            z2 = false;
        } else {
            z2 = false;
        }
        if (zShouldShowUnifiedUeRepairCenter) {
            z3 = zShouldShowUnifiedUeRepairCenter;
            function3 = function2;
            str = str4;
            function4 = function10;
            str2 = str3;
            if (z3) {
                z4 = z11;
                repairStepSlice = repairStepSlice2;
            } else {
                z4 = z11;
                repairStepSlice = repairStepSlice2;
            }
        } else {
            z3 = zShouldShowUnifiedUeRepairCenter;
            function3 = function2;
            str = str4;
            function4 = function10;
            str2 = str3;
            if (z3) {
                z4 = z11;
                repairStepSlice = repairStepSlice2;
            } else {
                z4 = z11;
                repairStepSlice = repairStepSlice2;
            }
        }
        if (!StringsKt.isBlank(workflowState.reportStatus)) {
            WorkflowUiKt$$ExternalSyntheticLambda174 workflowUiKt$$ExternalSyntheticLambda1725 = new WorkflowUiKt$$ExternalSyntheticLambda174((byte) 0);
            workflowUiKt$$ExternalSyntheticLambda1725.f$0 = workflowState;
            workflowUiKt$$ExternalSyntheticLambda1725.f$1 = function9;
            VarHandle.storeStoreFence();
            WorkflowUiKt.card(lazyListIntervalContent, "report_status", new ComposableLambdaImpl(1084234241, workflowUiKt$$ExternalSyntheticLambda1725, true));
        }
        if (!StringsKt.isBlank(workflowState.exportStatus)) {
            WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda522 = new WorkflowUiKt$$ExternalSyntheticLambda52((byte) 14);
            workflowUiKt$$ExternalSyntheticLambda522.f$0 = workflowState;
            VarHandle.storeStoreFence();
            WorkflowUiKt.card(lazyListIntervalContent, "export_status", new ComposableLambdaImpl(-1394959008, workflowUiKt$$ExternalSyntheticLambda522, true));
        }
        if (journey2 == journey) {
            WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda523 = new WorkflowUiKt$$ExternalSyntheticLambda52((byte) 15);
            workflowUiKt$$ExternalSyntheticLambda523.f$0 = workflowState;
            VarHandle.storeStoreFence();
            WorkflowUiKt.card(lazyListIntervalContent, "worker_result", new ComposableLambdaImpl(420815039, workflowUiKt$$ExternalSyntheticLambda523, true));
        }
        if (!z8) {
            z5 = z2;
            function5 = function8;
            function6 = function3;
            if (z8) {
                screen = screen2;
            } else {
                screen = screen2;
            }
        } else {
            z5 = z2;
            function5 = function8;
            function6 = function3;
            if (z8) {
                screen = screen2;
            } else {
                screen = screen2;
            }
        }
        b6 = 18;
        switch (journey2.ordinal()) {
            case ShellDaemon.$stable /* 0 */:
                WorkflowUiKt$$ExternalSyntheticLambda179 workflowUiKt$$ExternalSyntheticLambda1711113 = new WorkflowUiKt$$ExternalSyntheticLambda179((byte) 0);
                workflowUiKt$$ExternalSyntheticLambda1711113.f$1 = workflowState;
                workflowUiKt$$ExternalSyntheticLambda1711113.f$2 = function9;
                workflowUiKt$$ExternalSyntheticLambda1711113.f$3 = function11;
                workflowUiKt$$ExternalSyntheticLambda1711113.f$4 = function12;
                workflowUiKt$$ExternalSyntheticLambda1711113.f$5 = function13;
                workflowUiKt$$ExternalSyntheticLambda1711113.f$6 = function5;
                z6 = z5;
                workflowUiKt$$ExternalSyntheticLambda1711113.f$7 = z6;
                workflowUiKt$$ExternalSyntheticLambda1711113.f$8 = function4;
                VarHandle.storeStoreFence();
                WorkflowUiKt.card(lazyListIntervalContent, "profiles", new ComposableLambdaImpl(1719493297, workflowUiKt$$ExternalSyntheticLambda1711113, true));
                if (z6) {
                    i = 0;
                } else {
                    i = 0;
                }
                arrayListPlus = CollectionsKt.plus((Collection) workflowState.basicChecks, (Iterable) workflowState.checks);
                if (arrayListPlus.isEmpty()) {
                    i3 = i;
                } else {
                    size = arrayListPlus.size();
                    i2 = i;
                    while (true) {
                        if (i2 < size) {
                            Object obj1110 = arrayListPlus.get(i2);
                            i2++;
                            check = (Check) obj1110;
                            if (check.ok) {
                            }
                        } else {
                            i3 = i;
                        }
                    }
                }
                if (journey2 != Journey.Choose) {
                    WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda181111115 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 1);
                    workflowUiKt$$ExternalSyntheticLambda181111115.f$0 = repairStepSlice;
                    workflowUiKt$$ExternalSyntheticLambda181111115.f$1 = function9;
                    VarHandle.storeStoreFence();
                    WorkflowUiKt.card(lazyListIntervalContent, "unsupported_support", new ComposableLambdaImpl(1573169884, workflowUiKt$$ExternalSyntheticLambda181111115, true));
                }
                return Unit.INSTANCE;
            case 1:
                WorkflowUiKt$$ExternalSyntheticLambda184 workflowUiKt$$ExternalSyntheticLambda18122 = new WorkflowUiKt$$ExternalSyntheticLambda184((byte) 0);
                workflowUiKt$$ExternalSyntheticLambda18122.f$0 = workflowState;
                workflowUiKt$$ExternalSyntheticLambda18122.f$1 = function6;
                workflowUiKt$$ExternalSyntheticLambda18122.f$2 = downloadStepSlice;
                VarHandle.storeStoreFence();
                WorkflowUiKt.card(lazyListIntervalContent, "checks", new ComposableLambdaImpl(203264234, workflowUiKt$$ExternalSyntheticLambda18122, true));
                z6 = z5;
                if (z6) {
                    i = 0;
                } else {
                    i = 0;
                }
                arrayListPlus = CollectionsKt.plus((Collection) workflowState.basicChecks, (Iterable) workflowState.checks);
                if (arrayListPlus.isEmpty()) {
                    i3 = i;
                } else {
                    size = arrayListPlus.size();
                    i2 = i;
                    while (true) {
                        if (i2 < size) {
                            Object obj1111 = arrayListPlus.get(i2);
                            i2++;
                            check = (Check) obj1111;
                            if (check.ok) {
                            }
                        } else {
                            i3 = i;
                        }
                    }
                }
                if (journey2 != Journey.Choose) {
                    WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda181111116 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 1);
                    workflowUiKt$$ExternalSyntheticLambda181111116.f$0 = repairStepSlice;
                    workflowUiKt$$ExternalSyntheticLambda181111116.f$1 = function9;
                    VarHandle.storeStoreFence();
                    WorkflowUiKt.card(lazyListIntervalContent, "unsupported_support", new ComposableLambdaImpl(1573169884, workflowUiKt$$ExternalSyntheticLambda181111116, true));
                }
                return Unit.INSTANCE;
            case 2:
                if (!z8) {
                    WorkflowUiKt$$ExternalSyntheticLambda177 workflowUiKt$$ExternalSyntheticLambda1711114 = new WorkflowUiKt$$ExternalSyntheticLambda177((byte) 5);
                    workflowUiKt$$ExternalSyntheticLambda1711114.f$1 = workflowState;
                    workflowUiKt$$ExternalSyntheticLambda1711114.f$2 = function5;
                    workflowUiKt$$ExternalSyntheticLambda1711114.f$3 = function6;
                    VarHandle.storeStoreFence();
                    WorkflowUiKt.card(lazyListIntervalContent, "connection_guide", new ComposableLambdaImpl(-910902738, workflowUiKt$$ExternalSyntheticLambda1711114, true));
                }
                if (z7) {
                    WorkflowUiKt$$ExternalSyntheticLambda183 workflowUiKt$$ExternalSyntheticLambda1826 = new WorkflowUiKt$$ExternalSyntheticLambda183((byte) 0);
                    workflowUiKt$$ExternalSyntheticLambda1826.f$1 = journey2;
                    workflowUiKt$$ExternalSyntheticLambda1826.f$2 = workflowState;
                    workflowUiKt$$ExternalSyntheticLambda1826.f$3 = function9;
                    workflowUiKt$$ExternalSyntheticLambda1826.f$4 = function4;
                    workflowUiKt$$ExternalSyntheticLambda1826.f$5 = repairStepSlice;
                    workflowUiKt$$ExternalSyntheticLambda1826.f$6 = z4;
                    VarHandle.storeStoreFence();
                    WorkflowUiKt.card(lazyListIntervalContent, "error", new ComposableLambdaImpl(1862621911, workflowUiKt$$ExternalSyntheticLambda1826, true));
                }
                z6 = z5;
                if (z6) {
                    i = 0;
                } else {
                    i = 0;
                }
                arrayListPlus = CollectionsKt.plus((Collection) workflowState.basicChecks, (Iterable) workflowState.checks);
                if (arrayListPlus.isEmpty()) {
                    i3 = i;
                } else {
                    size = arrayListPlus.size();
                    i2 = i;
                    while (true) {
                        if (i2 < size) {
                            Object obj1112 = arrayListPlus.get(i2);
                            i2++;
                            check = (Check) obj1112;
                            if (check.ok) {
                            }
                        } else {
                            i3 = i;
                        }
                    }
                }
                if (journey2 != Journey.Choose) {
                    WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda181111117 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 1);
                    workflowUiKt$$ExternalSyntheticLambda181111117.f$0 = repairStepSlice;
                    workflowUiKt$$ExternalSyntheticLambda181111117.f$1 = function9;
                    VarHandle.storeStoreFence();
                    WorkflowUiKt.card(lazyListIntervalContent, "unsupported_support", new ComposableLambdaImpl(1573169884, workflowUiKt$$ExternalSyntheticLambda181111117, true));
                }
                return Unit.INSTANCE;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                if (screen != Screen.Prepare) {
                    WorkflowUiKt$$ExternalSyntheticLambda46 workflowUiKt$$ExternalSyntheticLambda413 = new WorkflowUiKt$$ExternalSyntheticLambda46((byte) 2);
                    workflowUiKt$$ExternalSyntheticLambda413.f$0 = workflowState;
                    workflowUiKt$$ExternalSyntheticLambda413.f$4 = cta;
                    workflowUiKt$$ExternalSyntheticLambda413.f$2 = function6;
                    workflowUiKt$$ExternalSyntheticLambda413.f$3 = downloadStepSlice;
                    workflowUiKt$$ExternalSyntheticLambda413.f$1 = elapsedTimerSlice2;
                    VarHandle.storeStoreFence();
                    WorkflowUiKt.card(lazyListIntervalContent, "prepare", new ComposableLambdaImpl(1958279725, workflowUiKt$$ExternalSyntheticLambda413, true));
                } else {
                    WorkflowUiKt$$ExternalSyntheticLambda46 workflowUiKt$$ExternalSyntheticLambda414 = new WorkflowUiKt$$ExternalSyntheticLambda46((byte) 2);
                    workflowUiKt$$ExternalSyntheticLambda414.f$0 = workflowState;
                    workflowUiKt$$ExternalSyntheticLambda414.f$4 = cta;
                    workflowUiKt$$ExternalSyntheticLambda414.f$2 = function6;
                    workflowUiKt$$ExternalSyntheticLambda414.f$3 = downloadStepSlice;
                    workflowUiKt$$ExternalSyntheticLambda414.f$1 = elapsedTimerSlice2;
                    VarHandle.storeStoreFence();
                    WorkflowUiKt.card(lazyListIntervalContent, "prepare", new ComposableLambdaImpl(1958279725, workflowUiKt$$ExternalSyntheticLambda414, true));
                }
                z6 = z5;
                if (z6) {
                    i = 0;
                } else {
                    i = 0;
                }
                arrayListPlus = CollectionsKt.plus((Collection) workflowState.basicChecks, (Iterable) workflowState.checks);
                if (arrayListPlus.isEmpty()) {
                    i3 = i;
                } else {
                    size = arrayListPlus.size();
                    i2 = i;
                    while (true) {
                        if (i2 < size) {
                            Object obj1113 = arrayListPlus.get(i2);
                            i2++;
                            check = (Check) obj1113;
                            if (check.ok) {
                            }
                        } else {
                            i3 = i;
                        }
                    }
                }
                if (journey2 != Journey.Choose) {
                    WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda181111118 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 1);
                    workflowUiKt$$ExternalSyntheticLambda181111118.f$0 = repairStepSlice;
                    workflowUiKt$$ExternalSyntheticLambda181111118.f$1 = function9;
                    VarHandle.storeStoreFence();
                    WorkflowUiKt.card(lazyListIntervalContent, "unsupported_support", new ComposableLambdaImpl(1573169884, workflowUiKt$$ExternalSyntheticLambda181111118, true));
                }
                return Unit.INSTANCE;
            case 4:
                WorkflowUiKt$$ExternalSyntheticLambda185 workflowUiKt$$ExternalSyntheticLambda1827 = new WorkflowUiKt$$ExternalSyntheticLambda185((byte) 0);
                workflowUiKt$$ExternalSyntheticLambda1827.f$1 = workflowState;
                workflowUiKt$$ExternalSyntheticLambda1827.f$2 = i4;
                workflowUiKt$$ExternalSyntheticLambda1827.f$4 = function14;
                workflowUiKt$$ExternalSyntheticLambda1827.f$5 = function9;
                workflowUiKt$$ExternalSyntheticLambda1827.f$6 = mutableState;
                workflowUiKt$$ExternalSyntheticLambda1827.f$8 = parcelableSnapshotMutableIntState;
                workflowUiKt$$ExternalSyntheticLambda1827.f$9 = mutableState2;
                VarHandle.storeStoreFence();
                WorkflowUiKt.card(lazyListIntervalContent, "activation", new ComposableLambdaImpl(1629049067, workflowUiKt$$ExternalSyntheticLambda1827, true));
                z6 = z5;
                if (z6) {
                    i = 0;
                } else {
                    i = 0;
                }
                arrayListPlus = CollectionsKt.plus((Collection) workflowState.basicChecks, (Iterable) workflowState.checks);
                if (arrayListPlus.isEmpty()) {
                    i3 = i;
                } else {
                    size = arrayListPlus.size();
                    i2 = i;
                    while (true) {
                        if (i2 < size) {
                            Object obj1114 = arrayListPlus.get(i2);
                            i2++;
                            check = (Check) obj1114;
                            if (check.ok) {
                            }
                        } else {
                            i3 = i;
                        }
                    }
                }
                if (journey2 != Journey.Choose) {
                    WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda181111119 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 1);
                    workflowUiKt$$ExternalSyntheticLambda181111119.f$0 = repairStepSlice;
                    workflowUiKt$$ExternalSyntheticLambda181111119.f$1 = function9;
                    VarHandle.storeStoreFence();
                    WorkflowUiKt.card(lazyListIntervalContent, "unsupported_support", new ComposableLambdaImpl(1573169884, workflowUiKt$$ExternalSyntheticLambda181111119, true));
                }
                return Unit.INSTANCE;
            case 5:
                if (engineResume.getSupportOnly()) {
                    WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda1811121 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 0);
                    workflowUiKt$$ExternalSyntheticLambda1811121.f$0 = repairStepSlice;
                    workflowUiKt$$ExternalSyntheticLambda1811121.f$1 = function9;
                    VarHandle.storeStoreFence();
                    WorkflowUiKt.card(lazyListIntervalContent, "engine_support", new ComposableLambdaImpl(-928515535, workflowUiKt$$ExternalSyntheticLambda1811121, true));
                } else if (workflowState.vivoPostFixRetryable) {
                    if (workflowState.preservationReviewPending) {
                        errorKind = errorKind2;
                        iOrdinal = flashStepSlice.installStage.ordinal();
                        if (iOrdinal == 0) {
                            if (romProfile.getSimLockUpgrade()) {
                                WorkflowUiKt$$ExternalSyntheticLambda174 workflowUiKt$$ExternalSyntheticLambda1711115 = new WorkflowUiKt$$ExternalSyntheticLambda174((byte) 11);
                                workflowUiKt$$ExternalSyntheticLambda1711115.f$0 = workflowState;
                                workflowUiKt$$ExternalSyntheticLambda1711115.f$1 = function6;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "sim_prerequisite", new ComposableLambdaImpl(211764428, workflowUiKt$$ExternalSyntheticLambda1711115, true));
                            }
                            if (!ArraysKt.toSet(new ErrorKind[]{ErrorKind.RootRestart, ErrorKind.ManualRestart}).contains(errorKind)) {
                                WorkflowUiKt$$ExternalSyntheticLambda148 workflowUiKt$$ExternalSyntheticLambda14112 = new WorkflowUiKt$$ExternalSyntheticLambda148((byte) 18);
                                workflowUiKt$$ExternalSyntheticLambda14112.f$0 = workflowState;
                                workflowUiKt$$ExternalSyntheticLambda14112.f$2 = flashStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda14112.f$1 = elapsedTimerSlice2;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "root_wait", new ComposableLambdaImpl(-797568843, workflowUiKt$$ExternalSyntheticLambda14112, true));
                            }
                            if (!workflowState.busy) {
                                WorkflowUiKt$$ExternalSyntheticLambda191 workflowUiKt$$ExternalSyntheticLambda191111117 = new WorkflowUiKt$$ExternalSyntheticLambda191((byte) 0);
                                workflowUiKt$$ExternalSyntheticLambda191111117.f$0 = chooseStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda191111117.f$1 = function15;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "rescue", new ComposableLambdaImpl(1412599956, workflowUiKt$$ExternalSyntheticLambda191111117, true));
                            }
                        } else if (iOrdinal == 1) {
                            if (romProfile.getUsesUeFlowUi()) {
                                WorkflowUiKt$$ExternalSyntheticLambda192 workflowUiKt$$ExternalSyntheticLambda191111118 = new WorkflowUiKt$$ExternalSyntheticLambda192((byte) 0);
                                workflowUiKt$$ExternalSyntheticLambda191111118.f$0 = workflowState;
                                workflowUiKt$$ExternalSyntheticLambda191111118.f$1 = z12;
                                workflowUiKt$$ExternalSyntheticLambda191111118.f$2 = function11;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "review", new ComposableLambdaImpl(545037837, workflowUiKt$$ExternalSyntheticLambda191111118, true));
                                r15 = 1;
                            } else {
                                if (workflowState.writesEnabled) {
                                    WorkflowUiKt$$ExternalSyntheticLambda194 workflowUiKt$$ExternalSyntheticLambda191111119 = new WorkflowUiKt$$ExternalSyntheticLambda194((byte) 0);
                                    workflowUiKt$$ExternalSyntheticLambda191111119.f$0 = flashStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda191111119.f$1 = z12;
                                    workflowUiKt$$ExternalSyntheticLambda191111119.f$2 = function11;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "backup", new ComposableLambdaImpl(-1412007191, workflowUiKt$$ExternalSyntheticLambda191111119, true));
                                }
                                WorkflowUiKt$$ExternalSyntheticLambda195 workflowUiKt$$ExternalSyntheticLambda1911111110 = new WorkflowUiKt$$ExternalSyntheticLambda195((byte) 0);
                                workflowUiKt$$ExternalSyntheticLambda1911111110.f$0 = flashStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda1911111110.f$1 = workflowState;
                                VarHandle.storeStoreFence();
                                r15 = 1;
                                WorkflowUiKt.card(lazyListIntervalContent, "review", new ComposableLambdaImpl(1673746532, workflowUiKt$$ExternalSyntheticLambda1911111110, true));
                            }
                            if (workflowState.getShowsRescueChoice()) {
                                WorkflowUiKt$$ExternalSyntheticLambda191 workflowUiKt$$ExternalSyntheticLambda1911111111 = new WorkflowUiKt$$ExternalSyntheticLambda191(r15);
                                workflowUiKt$$ExternalSyntheticLambda1911111111.f$0 = chooseStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda1911111111.f$1 = function15;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "rescue", new ComposableLambdaImpl(-464295434, workflowUiKt$$ExternalSyntheticLambda1911111111, r15));
                            }
                        } else if (iOrdinal == 2) {
                            WorkflowUiKt$$ExternalSyntheticLambda188 workflowUiKt$$ExternalSyntheticLambda1811111110 = new WorkflowUiKt$$ExternalSyntheticLambda188((byte) 1);
                            workflowUiKt$$ExternalSyntheticLambda1811111110.f$1 = flashStepSlice;
                            workflowUiKt$$ExternalSyntheticLambda1811111110.f$2 = elapsedTimerSlice2;
                            workflowUiKt$$ExternalSyntheticLambda1811111110.f$0 = workflowState;
                            workflowUiKt$$ExternalSyntheticLambda1811111110.f$3 = function9;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(393052105, workflowUiKt$$ExternalSyntheticLambda1811111110, true));
                        } else if (iOrdinal != 3) {
                            if (iOrdinal == 4) {
                                WorkflowUiKt$$ExternalSyntheticLambda188 workflowUiKt$$ExternalSyntheticLambda1811111111 = new WorkflowUiKt$$ExternalSyntheticLambda188((byte) 1);
                                workflowUiKt$$ExternalSyntheticLambda1811111111.f$1 = flashStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda1811111111.f$2 = elapsedTimerSlice2;
                                workflowUiKt$$ExternalSyntheticLambda1811111111.f$0 = workflowState;
                                workflowUiKt$$ExternalSyntheticLambda1811111111.f$3 = function9;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(393052105, workflowUiKt$$ExternalSyntheticLambda1811111111, true));
                            } else {
                                if (iOrdinal != 5) {
                                    ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                                    return null;
                                }
                                WorkflowUiKt.card(lazyListIntervalContent, "preservation_ready", KitKt.f75lambda$80170416);
                            }
                        } else if (romProfile.getUsesUeFlowUi()) {
                            if (z17) {
                                WorkflowUiKt.card(lazyListIntervalContent, "consent_block", KitKt.f69lambda$670308908);
                            }
                            WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda51119 = new WorkflowUiKt$$ExternalSyntheticLambda52(b);
                            workflowUiKt$$ExternalSyntheticLambda51119.f$0 = workflowState;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "resume", new ComposableLambdaImpl(1211584655, workflowUiKt$$ExternalSyntheticLambda51119, true));
                        } else {
                            WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda511110 = new WorkflowUiKt$$ExternalSyntheticLambda52((byte) 17);
                            workflowUiKt$$ExternalSyntheticLambda511110.f$0 = workflowState;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "resume", new ComposableLambdaImpl(-1954673946, workflowUiKt$$ExternalSyntheticLambda511110, true));
                            if (z17) {
                                WorkflowUiKt.card(lazyListIntervalContent, "consent_block", KitKt.f71lambda$745460373);
                            }
                            WorkflowUiKt$$ExternalSyntheticLambda200 workflowUiKt$$ExternalSyntheticLambda2013 = new WorkflowUiKt$$ExternalSyntheticLambda200((byte) 0);
                            workflowUiKt$$ExternalSyntheticLambda2013.f$0 = flashStepSlice;
                            workflowUiKt$$ExternalSyntheticLambda2013.f$1 = elapsedTimerSlice2;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(132213519, workflowUiKt$$ExternalSyntheticLambda2013, true));
                        }
                    } else {
                        errorKind = errorKind2;
                        iOrdinal = flashStepSlice.installStage.ordinal();
                        if (iOrdinal == 0) {
                            if (romProfile.getSimLockUpgrade()) {
                                WorkflowUiKt$$ExternalSyntheticLambda174 workflowUiKt$$ExternalSyntheticLambda1711116 = new WorkflowUiKt$$ExternalSyntheticLambda174((byte) 11);
                                workflowUiKt$$ExternalSyntheticLambda1711116.f$0 = workflowState;
                                workflowUiKt$$ExternalSyntheticLambda1711116.f$1 = function6;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "sim_prerequisite", new ComposableLambdaImpl(211764428, workflowUiKt$$ExternalSyntheticLambda1711116, true));
                            }
                            if (!ArraysKt.toSet(new ErrorKind[]{ErrorKind.RootRestart, ErrorKind.ManualRestart}).contains(errorKind)) {
                                WorkflowUiKt$$ExternalSyntheticLambda148 workflowUiKt$$ExternalSyntheticLambda14113 = new WorkflowUiKt$$ExternalSyntheticLambda148((byte) 18);
                                workflowUiKt$$ExternalSyntheticLambda14113.f$0 = workflowState;
                                workflowUiKt$$ExternalSyntheticLambda14113.f$2 = flashStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda14113.f$1 = elapsedTimerSlice2;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "root_wait", new ComposableLambdaImpl(-797568843, workflowUiKt$$ExternalSyntheticLambda14113, true));
                            }
                            if (!workflowState.busy) {
                                WorkflowUiKt$$ExternalSyntheticLambda191 workflowUiKt$$ExternalSyntheticLambda1911111112 = new WorkflowUiKt$$ExternalSyntheticLambda191((byte) 0);
                                workflowUiKt$$ExternalSyntheticLambda1911111112.f$0 = chooseStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda1911111112.f$1 = function15;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "rescue", new ComposableLambdaImpl(1412599956, workflowUiKt$$ExternalSyntheticLambda1911111112, true));
                            }
                        } else if (iOrdinal == 1) {
                            if (romProfile.getUsesUeFlowUi()) {
                                WorkflowUiKt$$ExternalSyntheticLambda192 workflowUiKt$$ExternalSyntheticLambda1911111113 = new WorkflowUiKt$$ExternalSyntheticLambda192((byte) 0);
                                workflowUiKt$$ExternalSyntheticLambda1911111113.f$0 = workflowState;
                                workflowUiKt$$ExternalSyntheticLambda1911111113.f$1 = z12;
                                workflowUiKt$$ExternalSyntheticLambda1911111113.f$2 = function11;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "review", new ComposableLambdaImpl(545037837, workflowUiKt$$ExternalSyntheticLambda1911111113, true));
                                r15 = 1;
                            } else {
                                if (workflowState.writesEnabled) {
                                    WorkflowUiKt$$ExternalSyntheticLambda194 workflowUiKt$$ExternalSyntheticLambda1911111114 = new WorkflowUiKt$$ExternalSyntheticLambda194((byte) 0);
                                    workflowUiKt$$ExternalSyntheticLambda1911111114.f$0 = flashStepSlice;
                                    workflowUiKt$$ExternalSyntheticLambda1911111114.f$1 = z12;
                                    workflowUiKt$$ExternalSyntheticLambda1911111114.f$2 = function11;
                                    VarHandle.storeStoreFence();
                                    WorkflowUiKt.card(lazyListIntervalContent, "backup", new ComposableLambdaImpl(-1412007191, workflowUiKt$$ExternalSyntheticLambda1911111114, true));
                                }
                                WorkflowUiKt$$ExternalSyntheticLambda195 workflowUiKt$$ExternalSyntheticLambda1911111115 = new WorkflowUiKt$$ExternalSyntheticLambda195((byte) 0);
                                workflowUiKt$$ExternalSyntheticLambda1911111115.f$0 = flashStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda1911111115.f$1 = workflowState;
                                VarHandle.storeStoreFence();
                                r15 = 1;
                                WorkflowUiKt.card(lazyListIntervalContent, "review", new ComposableLambdaImpl(1673746532, workflowUiKt$$ExternalSyntheticLambda1911111115, true));
                            }
                            if (workflowState.getShowsRescueChoice()) {
                                WorkflowUiKt$$ExternalSyntheticLambda191 workflowUiKt$$ExternalSyntheticLambda1911111116 = new WorkflowUiKt$$ExternalSyntheticLambda191(r15);
                                workflowUiKt$$ExternalSyntheticLambda1911111116.f$0 = chooseStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda1911111116.f$1 = function15;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "rescue", new ComposableLambdaImpl(-464295434, workflowUiKt$$ExternalSyntheticLambda1911111116, r15));
                            }
                        } else if (iOrdinal == 2) {
                            WorkflowUiKt$$ExternalSyntheticLambda188 workflowUiKt$$ExternalSyntheticLambda1811111112 = new WorkflowUiKt$$ExternalSyntheticLambda188((byte) 1);
                            workflowUiKt$$ExternalSyntheticLambda1811111112.f$1 = flashStepSlice;
                            workflowUiKt$$ExternalSyntheticLambda1811111112.f$2 = elapsedTimerSlice2;
                            workflowUiKt$$ExternalSyntheticLambda1811111112.f$0 = workflowState;
                            workflowUiKt$$ExternalSyntheticLambda1811111112.f$3 = function9;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(393052105, workflowUiKt$$ExternalSyntheticLambda1811111112, true));
                        } else if (iOrdinal != 3) {
                            if (iOrdinal == 4) {
                                WorkflowUiKt$$ExternalSyntheticLambda188 workflowUiKt$$ExternalSyntheticLambda1811111113 = new WorkflowUiKt$$ExternalSyntheticLambda188((byte) 1);
                                workflowUiKt$$ExternalSyntheticLambda1811111113.f$1 = flashStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda1811111113.f$2 = elapsedTimerSlice2;
                                workflowUiKt$$ExternalSyntheticLambda1811111113.f$0 = workflowState;
                                workflowUiKt$$ExternalSyntheticLambda1811111113.f$3 = function9;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(393052105, workflowUiKt$$ExternalSyntheticLambda1811111113, true));
                            } else {
                                if (iOrdinal != 5) {
                                    ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                                    return null;
                                }
                                WorkflowUiKt.card(lazyListIntervalContent, "preservation_ready", KitKt.f75lambda$80170416);
                            }
                        } else if (romProfile.getUsesUeFlowUi()) {
                            if (z17) {
                                WorkflowUiKt.card(lazyListIntervalContent, "consent_block", KitKt.f69lambda$670308908);
                            }
                            WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda511111 = new WorkflowUiKt$$ExternalSyntheticLambda52(b);
                            workflowUiKt$$ExternalSyntheticLambda511111.f$0 = workflowState;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "resume", new ComposableLambdaImpl(1211584655, workflowUiKt$$ExternalSyntheticLambda511111, true));
                        } else {
                            WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda511112 = new WorkflowUiKt$$ExternalSyntheticLambda52((byte) 17);
                            workflowUiKt$$ExternalSyntheticLambda511112.f$0 = workflowState;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "resume", new ComposableLambdaImpl(-1954673946, workflowUiKt$$ExternalSyntheticLambda511112, true));
                            if (z17) {
                                WorkflowUiKt.card(lazyListIntervalContent, "consent_block", KitKt.f71lambda$745460373);
                            }
                            WorkflowUiKt$$ExternalSyntheticLambda200 workflowUiKt$$ExternalSyntheticLambda2014 = new WorkflowUiKt$$ExternalSyntheticLambda200((byte) 0);
                            workflowUiKt$$ExternalSyntheticLambda2014.f$0 = flashStepSlice;
                            workflowUiKt$$ExternalSyntheticLambda2014.f$1 = elapsedTimerSlice2;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(132213519, workflowUiKt$$ExternalSyntheticLambda2014, true));
                        }
                    }
                } else if (workflowState.preservationReviewPending) {
                    errorKind = errorKind2;
                    iOrdinal = flashStepSlice.installStage.ordinal();
                    if (iOrdinal == 0) {
                        if (romProfile.getSimLockUpgrade()) {
                            WorkflowUiKt$$ExternalSyntheticLambda174 workflowUiKt$$ExternalSyntheticLambda1711117 = new WorkflowUiKt$$ExternalSyntheticLambda174((byte) 11);
                            workflowUiKt$$ExternalSyntheticLambda1711117.f$0 = workflowState;
                            workflowUiKt$$ExternalSyntheticLambda1711117.f$1 = function6;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "sim_prerequisite", new ComposableLambdaImpl(211764428, workflowUiKt$$ExternalSyntheticLambda1711117, true));
                        }
                        if (!ArraysKt.toSet(new ErrorKind[]{ErrorKind.RootRestart, ErrorKind.ManualRestart}).contains(errorKind)) {
                            WorkflowUiKt$$ExternalSyntheticLambda148 workflowUiKt$$ExternalSyntheticLambda14114 = new WorkflowUiKt$$ExternalSyntheticLambda148((byte) 18);
                            workflowUiKt$$ExternalSyntheticLambda14114.f$0 = workflowState;
                            workflowUiKt$$ExternalSyntheticLambda14114.f$2 = flashStepSlice;
                            workflowUiKt$$ExternalSyntheticLambda14114.f$1 = elapsedTimerSlice2;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "root_wait", new ComposableLambdaImpl(-797568843, workflowUiKt$$ExternalSyntheticLambda14114, true));
                        }
                        if (!workflowState.busy) {
                            WorkflowUiKt$$ExternalSyntheticLambda191 workflowUiKt$$ExternalSyntheticLambda1911111117 = new WorkflowUiKt$$ExternalSyntheticLambda191((byte) 0);
                            workflowUiKt$$ExternalSyntheticLambda1911111117.f$0 = chooseStepSlice;
                            workflowUiKt$$ExternalSyntheticLambda1911111117.f$1 = function15;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "rescue", new ComposableLambdaImpl(1412599956, workflowUiKt$$ExternalSyntheticLambda1911111117, true));
                        }
                    } else if (iOrdinal == 1) {
                        if (romProfile.getUsesUeFlowUi()) {
                            WorkflowUiKt$$ExternalSyntheticLambda192 workflowUiKt$$ExternalSyntheticLambda1911111118 = new WorkflowUiKt$$ExternalSyntheticLambda192((byte) 0);
                            workflowUiKt$$ExternalSyntheticLambda1911111118.f$0 = workflowState;
                            workflowUiKt$$ExternalSyntheticLambda1911111118.f$1 = z12;
                            workflowUiKt$$ExternalSyntheticLambda1911111118.f$2 = function11;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "review", new ComposableLambdaImpl(545037837, workflowUiKt$$ExternalSyntheticLambda1911111118, true));
                            r15 = 1;
                        } else {
                            if (workflowState.writesEnabled) {
                                WorkflowUiKt$$ExternalSyntheticLambda194 workflowUiKt$$ExternalSyntheticLambda1911111119 = new WorkflowUiKt$$ExternalSyntheticLambda194((byte) 0);
                                workflowUiKt$$ExternalSyntheticLambda1911111119.f$0 = flashStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda1911111119.f$1 = z12;
                                workflowUiKt$$ExternalSyntheticLambda1911111119.f$2 = function11;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "backup", new ComposableLambdaImpl(-1412007191, workflowUiKt$$ExternalSyntheticLambda1911111119, true));
                            }
                            WorkflowUiKt$$ExternalSyntheticLambda195 workflowUiKt$$ExternalSyntheticLambda19111111110 = new WorkflowUiKt$$ExternalSyntheticLambda195((byte) 0);
                            workflowUiKt$$ExternalSyntheticLambda19111111110.f$0 = flashStepSlice;
                            workflowUiKt$$ExternalSyntheticLambda19111111110.f$1 = workflowState;
                            VarHandle.storeStoreFence();
                            r15 = 1;
                            WorkflowUiKt.card(lazyListIntervalContent, "review", new ComposableLambdaImpl(1673746532, workflowUiKt$$ExternalSyntheticLambda19111111110, true));
                        }
                        if (workflowState.getShowsRescueChoice()) {
                            WorkflowUiKt$$ExternalSyntheticLambda191 workflowUiKt$$ExternalSyntheticLambda19111111111 = new WorkflowUiKt$$ExternalSyntheticLambda191(r15);
                            workflowUiKt$$ExternalSyntheticLambda19111111111.f$0 = chooseStepSlice;
                            workflowUiKt$$ExternalSyntheticLambda19111111111.f$1 = function15;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "rescue", new ComposableLambdaImpl(-464295434, workflowUiKt$$ExternalSyntheticLambda19111111111, r15));
                        }
                    } else if (iOrdinal == 2) {
                        WorkflowUiKt$$ExternalSyntheticLambda188 workflowUiKt$$ExternalSyntheticLambda1811111114 = new WorkflowUiKt$$ExternalSyntheticLambda188((byte) 1);
                        workflowUiKt$$ExternalSyntheticLambda1811111114.f$1 = flashStepSlice;
                        workflowUiKt$$ExternalSyntheticLambda1811111114.f$2 = elapsedTimerSlice2;
                        workflowUiKt$$ExternalSyntheticLambda1811111114.f$0 = workflowState;
                        workflowUiKt$$ExternalSyntheticLambda1811111114.f$3 = function9;
                        VarHandle.storeStoreFence();
                        WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(393052105, workflowUiKt$$ExternalSyntheticLambda1811111114, true));
                    } else if (iOrdinal != 3) {
                        if (iOrdinal == 4) {
                            WorkflowUiKt$$ExternalSyntheticLambda188 workflowUiKt$$ExternalSyntheticLambda1811111115 = new WorkflowUiKt$$ExternalSyntheticLambda188((byte) 1);
                            workflowUiKt$$ExternalSyntheticLambda1811111115.f$1 = flashStepSlice;
                            workflowUiKt$$ExternalSyntheticLambda1811111115.f$2 = elapsedTimerSlice2;
                            workflowUiKt$$ExternalSyntheticLambda1811111115.f$0 = workflowState;
                            workflowUiKt$$ExternalSyntheticLambda1811111115.f$3 = function9;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(393052105, workflowUiKt$$ExternalSyntheticLambda1811111115, true));
                        } else {
                            if (iOrdinal != 5) {
                                ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                                return null;
                            }
                            WorkflowUiKt.card(lazyListIntervalContent, "preservation_ready", KitKt.f75lambda$80170416);
                        }
                    } else if (romProfile.getUsesUeFlowUi()) {
                        if (z17) {
                            WorkflowUiKt.card(lazyListIntervalContent, "consent_block", KitKt.f69lambda$670308908);
                        }
                        WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda511113 = new WorkflowUiKt$$ExternalSyntheticLambda52(b);
                        workflowUiKt$$ExternalSyntheticLambda511113.f$0 = workflowState;
                        VarHandle.storeStoreFence();
                        WorkflowUiKt.card(lazyListIntervalContent, "resume", new ComposableLambdaImpl(1211584655, workflowUiKt$$ExternalSyntheticLambda511113, true));
                    } else {
                        WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda511114 = new WorkflowUiKt$$ExternalSyntheticLambda52((byte) 17);
                        workflowUiKt$$ExternalSyntheticLambda511114.f$0 = workflowState;
                        VarHandle.storeStoreFence();
                        WorkflowUiKt.card(lazyListIntervalContent, "resume", new ComposableLambdaImpl(-1954673946, workflowUiKt$$ExternalSyntheticLambda511114, true));
                        if (z17) {
                            WorkflowUiKt.card(lazyListIntervalContent, "consent_block", KitKt.f71lambda$745460373);
                        }
                        WorkflowUiKt$$ExternalSyntheticLambda200 workflowUiKt$$ExternalSyntheticLambda2015 = new WorkflowUiKt$$ExternalSyntheticLambda200((byte) 0);
                        workflowUiKt$$ExternalSyntheticLambda2015.f$0 = flashStepSlice;
                        workflowUiKt$$ExternalSyntheticLambda2015.f$1 = elapsedTimerSlice2;
                        VarHandle.storeStoreFence();
                        WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(132213519, workflowUiKt$$ExternalSyntheticLambda2015, true));
                    }
                } else {
                    errorKind = errorKind2;
                    iOrdinal = flashStepSlice.installStage.ordinal();
                    if (iOrdinal == 0) {
                        if (romProfile.getSimLockUpgrade()) {
                            WorkflowUiKt$$ExternalSyntheticLambda174 workflowUiKt$$ExternalSyntheticLambda1711118 = new WorkflowUiKt$$ExternalSyntheticLambda174((byte) 11);
                            workflowUiKt$$ExternalSyntheticLambda1711118.f$0 = workflowState;
                            workflowUiKt$$ExternalSyntheticLambda1711118.f$1 = function6;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "sim_prerequisite", new ComposableLambdaImpl(211764428, workflowUiKt$$ExternalSyntheticLambda1711118, true));
                        }
                        if (!ArraysKt.toSet(new ErrorKind[]{ErrorKind.RootRestart, ErrorKind.ManualRestart}).contains(errorKind)) {
                            WorkflowUiKt$$ExternalSyntheticLambda148 workflowUiKt$$ExternalSyntheticLambda14115 = new WorkflowUiKt$$ExternalSyntheticLambda148((byte) 18);
                            workflowUiKt$$ExternalSyntheticLambda14115.f$0 = workflowState;
                            workflowUiKt$$ExternalSyntheticLambda14115.f$2 = flashStepSlice;
                            workflowUiKt$$ExternalSyntheticLambda14115.f$1 = elapsedTimerSlice2;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "root_wait", new ComposableLambdaImpl(-797568843, workflowUiKt$$ExternalSyntheticLambda14115, true));
                        }
                        if (!workflowState.busy) {
                            WorkflowUiKt$$ExternalSyntheticLambda191 workflowUiKt$$ExternalSyntheticLambda19111111112 = new WorkflowUiKt$$ExternalSyntheticLambda191((byte) 0);
                            workflowUiKt$$ExternalSyntheticLambda19111111112.f$0 = chooseStepSlice;
                            workflowUiKt$$ExternalSyntheticLambda19111111112.f$1 = function15;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "rescue", new ComposableLambdaImpl(1412599956, workflowUiKt$$ExternalSyntheticLambda19111111112, true));
                        }
                    } else if (iOrdinal == 1) {
                        if (romProfile.getUsesUeFlowUi()) {
                            WorkflowUiKt$$ExternalSyntheticLambda192 workflowUiKt$$ExternalSyntheticLambda19111111113 = new WorkflowUiKt$$ExternalSyntheticLambda192((byte) 0);
                            workflowUiKt$$ExternalSyntheticLambda19111111113.f$0 = workflowState;
                            workflowUiKt$$ExternalSyntheticLambda19111111113.f$1 = z12;
                            workflowUiKt$$ExternalSyntheticLambda19111111113.f$2 = function11;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "review", new ComposableLambdaImpl(545037837, workflowUiKt$$ExternalSyntheticLambda19111111113, true));
                            r15 = 1;
                        } else {
                            if (workflowState.writesEnabled) {
                                WorkflowUiKt$$ExternalSyntheticLambda194 workflowUiKt$$ExternalSyntheticLambda19111111114 = new WorkflowUiKt$$ExternalSyntheticLambda194((byte) 0);
                                workflowUiKt$$ExternalSyntheticLambda19111111114.f$0 = flashStepSlice;
                                workflowUiKt$$ExternalSyntheticLambda19111111114.f$1 = z12;
                                workflowUiKt$$ExternalSyntheticLambda19111111114.f$2 = function11;
                                VarHandle.storeStoreFence();
                                WorkflowUiKt.card(lazyListIntervalContent, "backup", new ComposableLambdaImpl(-1412007191, workflowUiKt$$ExternalSyntheticLambda19111111114, true));
                            }
                            WorkflowUiKt$$ExternalSyntheticLambda195 workflowUiKt$$ExternalSyntheticLambda19111111115 = new WorkflowUiKt$$ExternalSyntheticLambda195((byte) 0);
                            workflowUiKt$$ExternalSyntheticLambda19111111115.f$0 = flashStepSlice;
                            workflowUiKt$$ExternalSyntheticLambda19111111115.f$1 = workflowState;
                            VarHandle.storeStoreFence();
                            r15 = 1;
                            WorkflowUiKt.card(lazyListIntervalContent, "review", new ComposableLambdaImpl(1673746532, workflowUiKt$$ExternalSyntheticLambda19111111115, true));
                        }
                        if (workflowState.getShowsRescueChoice()) {
                            WorkflowUiKt$$ExternalSyntheticLambda191 workflowUiKt$$ExternalSyntheticLambda19111111116 = new WorkflowUiKt$$ExternalSyntheticLambda191(r15);
                            workflowUiKt$$ExternalSyntheticLambda19111111116.f$0 = chooseStepSlice;
                            workflowUiKt$$ExternalSyntheticLambda19111111116.f$1 = function15;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "rescue", new ComposableLambdaImpl(-464295434, workflowUiKt$$ExternalSyntheticLambda19111111116, r15));
                        }
                    } else if (iOrdinal == 2) {
                        WorkflowUiKt$$ExternalSyntheticLambda188 workflowUiKt$$ExternalSyntheticLambda1811111116 = new WorkflowUiKt$$ExternalSyntheticLambda188((byte) 1);
                        workflowUiKt$$ExternalSyntheticLambda1811111116.f$1 = flashStepSlice;
                        workflowUiKt$$ExternalSyntheticLambda1811111116.f$2 = elapsedTimerSlice2;
                        workflowUiKt$$ExternalSyntheticLambda1811111116.f$0 = workflowState;
                        workflowUiKt$$ExternalSyntheticLambda1811111116.f$3 = function9;
                        VarHandle.storeStoreFence();
                        WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(393052105, workflowUiKt$$ExternalSyntheticLambda1811111116, true));
                    } else if (iOrdinal != 3) {
                        if (iOrdinal == 4) {
                            WorkflowUiKt$$ExternalSyntheticLambda188 workflowUiKt$$ExternalSyntheticLambda1811111117 = new WorkflowUiKt$$ExternalSyntheticLambda188((byte) 1);
                            workflowUiKt$$ExternalSyntheticLambda1811111117.f$1 = flashStepSlice;
                            workflowUiKt$$ExternalSyntheticLambda1811111117.f$2 = elapsedTimerSlice2;
                            workflowUiKt$$ExternalSyntheticLambda1811111117.f$0 = workflowState;
                            workflowUiKt$$ExternalSyntheticLambda1811111117.f$3 = function9;
                            VarHandle.storeStoreFence();
                            WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(393052105, workflowUiKt$$ExternalSyntheticLambda1811111117, true));
                        } else {
                            if (iOrdinal != 5) {
                                ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                                return null;
                            }
                            WorkflowUiKt.card(lazyListIntervalContent, "preservation_ready", KitKt.f75lambda$80170416);
                        }
                    } else if (romProfile.getUsesUeFlowUi()) {
                        if (z17) {
                            WorkflowUiKt.card(lazyListIntervalContent, "consent_block", KitKt.f69lambda$670308908);
                        }
                        WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda511115 = new WorkflowUiKt$$ExternalSyntheticLambda52(b);
                        workflowUiKt$$ExternalSyntheticLambda511115.f$0 = workflowState;
                        VarHandle.storeStoreFence();
                        WorkflowUiKt.card(lazyListIntervalContent, "resume", new ComposableLambdaImpl(1211584655, workflowUiKt$$ExternalSyntheticLambda511115, true));
                    } else {
                        WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda511116 = new WorkflowUiKt$$ExternalSyntheticLambda52((byte) 17);
                        workflowUiKt$$ExternalSyntheticLambda511116.f$0 = workflowState;
                        VarHandle.storeStoreFence();
                        WorkflowUiKt.card(lazyListIntervalContent, "resume", new ComposableLambdaImpl(-1954673946, workflowUiKt$$ExternalSyntheticLambda511116, true));
                        if (z17) {
                            WorkflowUiKt.card(lazyListIntervalContent, "consent_block", KitKt.f71lambda$745460373);
                        }
                        WorkflowUiKt$$ExternalSyntheticLambda200 workflowUiKt$$ExternalSyntheticLambda2016 = new WorkflowUiKt$$ExternalSyntheticLambda200((byte) 0);
                        workflowUiKt$$ExternalSyntheticLambda2016.f$0 = flashStepSlice;
                        workflowUiKt$$ExternalSyntheticLambda2016.f$1 = elapsedTimerSlice2;
                        VarHandle.storeStoreFence();
                        WorkflowUiKt.card(lazyListIntervalContent, "progress", new ComposableLambdaImpl(132213519, workflowUiKt$$ExternalSyntheticLambda2016, true));
                    }
                }
                z6 = z5;
                if (z6) {
                    i = 0;
                } else {
                    i = 0;
                }
                arrayListPlus = CollectionsKt.plus((Collection) workflowState.basicChecks, (Iterable) workflowState.checks);
                if (arrayListPlus.isEmpty()) {
                    i3 = i;
                } else {
                    size = arrayListPlus.size();
                    i2 = i;
                    while (true) {
                        if (i2 < size) {
                            Object obj1115 = arrayListPlus.get(i2);
                            i2++;
                            check = (Check) obj1115;
                            if (check.ok) {
                            }
                        } else {
                            i3 = i;
                        }
                    }
                }
                if (journey2 != Journey.Choose) {
                    WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda1811111118 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 1);
                    workflowUiKt$$ExternalSyntheticLambda1811111118.f$0 = repairStepSlice;
                    workflowUiKt$$ExternalSyntheticLambda1811111118.f$1 = function9;
                    VarHandle.storeStoreFence();
                    WorkflowUiKt.card(lazyListIntervalContent, "unsupported_support", new ComposableLambdaImpl(1573169884, workflowUiKt$$ExternalSyntheticLambda1811111118, true));
                }
                return Unit.INSTANCE;
            case 6:
                WorkflowUiKt$$ExternalSyntheticLambda174 workflowUiKt$$ExternalSyntheticLambda1711119 = new WorkflowUiKt$$ExternalSyntheticLambda174((byte) 12);
                workflowUiKt$$ExternalSyntheticLambda1711119.f$0 = workflowState;
                workflowUiKt$$ExternalSyntheticLambda1711119.f$1 = function9;
                VarHandle.storeStoreFence();
                WorkflowUiKt.card(lazyListIntervalContent, "result", new ComposableLambdaImpl(185651437, workflowUiKt$$ExternalSyntheticLambda1711119, true));
                if (workflowState.completionBoot == CompletionBoot.NeedsSupport) {
                    WorkflowUiKt$$ExternalSyntheticLambda40 workflowUiKt$$ExternalSyntheticLambda45 = new WorkflowUiKt$$ExternalSyntheticLambda40((byte) 2);
                    workflowUiKt$$ExternalSyntheticLambda45.f$0 = workflowState;
                    workflowUiKt$$ExternalSyntheticLambda45.f$1 = elapsedTimerSlice2;
                    VarHandle.storeStoreFence();
                    WorkflowUiKt.card(lazyListIntervalContent, "boot_diagnostic", new ComposableLambdaImpl(497269298, workflowUiKt$$ExternalSyntheticLambda45, true));
                }
                if (workflowState.keepRecovery.length() > 0) {
                    WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda511117 = new WorkflowUiKt$$ExternalSyntheticLambda52(b6);
                    workflowUiKt$$ExternalSyntheticLambda511117.f$0 = workflowState;
                    VarHandle.storeStoreFence();
                    WorkflowUiKt.card(lazyListIntervalContent, "keep_recovery", new ComposableLambdaImpl(-1024173349, workflowUiKt$$ExternalSyntheticLambda511117, true));
                }
                if (workflowState.keepArt.length() > 0) {
                    WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda511118 = new WorkflowUiKt$$ExternalSyntheticLambda52((byte) 19);
                    workflowUiKt$$ExternalSyntheticLambda511118.f$0 = workflowState;
                    VarHandle.storeStoreFence();
                    WorkflowUiKt.card(lazyListIntervalContent, "keep_art", new ComposableLambdaImpl(-512095238, workflowUiKt$$ExternalSyntheticLambda511118, true));
                }
                if (!workflowState.keepUsers.isEmpty()) {
                    WorkflowUiKt$$ExternalSyntheticLambda174 workflowUiKt$$ExternalSyntheticLambda17111110 = new WorkflowUiKt$$ExternalSyntheticLambda174((byte) 13);
                    workflowUiKt$$ExternalSyntheticLambda17111110.f$0 = workflowState;
                    workflowUiKt$$ExternalSyntheticLambda17111110.f$1 = function6;
                    VarHandle.storeStoreFence();
                    WorkflowUiKt.card(lazyListIntervalContent, "keep_users", new ComposableLambdaImpl(-17127, workflowUiKt$$ExternalSyntheticLambda17111110, true));
                }
                if (!z8) {
                    WorkflowUiKt$$ExternalSyntheticLambda177 workflowUiKt$$ExternalSyntheticLambda17111111 = new WorkflowUiKt$$ExternalSyntheticLambda177((byte) 7);
                    workflowUiKt$$ExternalSyntheticLambda17111111.f$1 = workflowState;
                    workflowUiKt$$ExternalSyntheticLambda17111111.f$2 = function5;
                    workflowUiKt$$ExternalSyntheticLambda17111111.f$3 = function6;
                    VarHandle.storeStoreFence();
                    WorkflowUiKt.card(lazyListIntervalContent, "sim_connection", new ComposableLambdaImpl(512060984, workflowUiKt$$ExternalSyntheticLambda17111111, true));
                }
                if (romProfile.getUsesUeFlowUi()) {
                    r16 = 1;
                } else {
                    r16 = 1;
                }
                if (!romProfile.getUsesUeFlowUi()) {
                    WorkflowUiKt$$ExternalSyntheticLambda195 workflowUiKt$$ExternalSyntheticLambda1923 = new WorkflowUiKt$$ExternalSyntheticLambda195(r16);
                    workflowUiKt$$ExternalSyntheticLambda1923.f$0 = flashStepSlice;
                    workflowUiKt$$ExternalSyntheticLambda1923.f$1 = workflowState;
                    VarHandle.storeStoreFence();
                    WorkflowUiKt.card(lazyListIntervalContent, "summary", new ComposableLambdaImpl(1536217206, workflowUiKt$$ExternalSyntheticLambda1923, r16));
                }
                z6 = z5;
                if (z6) {
                    i = 0;
                } else {
                    i = 0;
                }
                arrayListPlus = CollectionsKt.plus((Collection) workflowState.basicChecks, (Iterable) workflowState.checks);
                if (arrayListPlus.isEmpty()) {
                    i3 = i;
                } else {
                    size = arrayListPlus.size();
                    i2 = i;
                    while (true) {
                        if (i2 < size) {
                            Object obj1116 = arrayListPlus.get(i2);
                            i2++;
                            check = (Check) obj1116;
                            if (check.ok) {
                            }
                        } else {
                            i3 = i;
                        }
                    }
                }
                if (journey2 != Journey.Choose) {
                    WorkflowUiKt$$ExternalSyntheticLambda186 workflowUiKt$$ExternalSyntheticLambda1811111119 = new WorkflowUiKt$$ExternalSyntheticLambda186((byte) 1);
                    workflowUiKt$$ExternalSyntheticLambda1811111119.f$0 = repairStepSlice;
                    workflowUiKt$$ExternalSyntheticLambda1811111119.f$1 = function9;
                    VarHandle.storeStoreFence();
                    WorkflowUiKt.card(lazyListIntervalContent, "unsupported_support", new ComposableLambdaImpl(1573169884, workflowUiKt$$ExternalSyntheticLambda1811111119, true));
                }
                return Unit.INSTANCE;
            default:
                ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                return null;
        }
    }
}
