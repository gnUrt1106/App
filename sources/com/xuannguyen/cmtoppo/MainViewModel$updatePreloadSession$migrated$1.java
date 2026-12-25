package com.xuannguyen.cmtoppo;

import com.xuannguyen.cmtoppo.core.CmtopusTimeline;
import com.xuannguyen.cmtoppo.core.IShellBridge;
import com.xuannguyen.cmtoppo.core.JobReconciler;
import com.xuannguyen.cmtoppo.core.JobStore;
import com.xuannguyen.cmtoppo.core.JobStore$$ExternalSyntheticLambda13;
import com.xuannguyen.cmtoppo.core.ReconcileInput;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.SimUpgrade;
import com.xuannguyen.cmtoppo.service.ServiceClient;
import com.xuannguyen.cmtoppo.service.ServiceFailure;
import java.io.File;
import java.io.Serializable;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$updatePreloadSession$migrated$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ boolean $admissionChange;
    public final /* synthetic */ Object $before;
    public final /* synthetic */ boolean $beforeOrder;
    public final /* synthetic */ Object $candidates;
    public final /* synthetic */ File $j;
    public final /* synthetic */ byte $r8$classId = 0;
    public final /* synthetic */ Serializable $response;
    public final /* synthetic */ boolean $serverRejectedDraft;
    public /* synthetic */ Object $service;
    public final /* synthetic */ RomProfile $target;
    public final /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$updatePreloadSession$migrated$1(IShellBridge iShellBridge, File file, Ref$ObjectRef ref$ObjectRef, MainViewModel mainViewModel, RomProfile romProfile, boolean z, boolean z2, boolean z3, RomProfile romProfile2, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.$service = iShellBridge;
        this.$j = file;
        this.$response = ref$ObjectRef;
        this.this$0 = mainViewModel;
        this.$target = romProfile;
        this.$admissionChange = z;
        this.$beforeOrder = z2;
        this.$serverRejectedDraft = z3;
        this.$before = romProfile2;
        this.$candidates = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        Object obj2 = this.$candidates;
        Object obj3 = this.$before;
        Object obj4 = this.this$0;
        Serializable serializable = this.$response;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                return new MainViewModel$updatePreloadSession$migrated$1((IShellBridge) this.$service, this.$j, (Ref$ObjectRef) serializable, (MainViewModel) obj4, this.$target, this.$admissionChange, this.$beforeOrder, this.$serverRejectedDraft, (RomProfile) obj3, (ArrayList) obj2, continuation);
            default:
                MainViewModel$updatePreloadSession$migrated$1 mainViewModel$updatePreloadSession$migrated$1 = new MainViewModel$updatePreloadSession$migrated$1(this.$j, this.$admissionChange, this.$beforeOrder, (String) serializable, this.$serverRejectedDraft, (JobReconciler) obj4, this.$target, (DeviceInfo) obj3, (ReconcileInput) obj2, continuation);
                mainViewModel$updatePreloadSession$migrated$1.$service = obj;
                return mainViewModel$updatePreloadSession$migrated$1;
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
        }
        return ((MainViewModel$updatePreloadSession$migrated$1) create(coroutineScope, continuation)).invokeSuspend(unit);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [kotlin.Result$Failure] */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.util.ArrayList] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        ?? CreateFailure;
        byte b = this.$r8$classId;
        Object obj2 = this.$candidates;
        Object obj3 = this.$before;
        boolean z = this.$serverRejectedDraft;
        Serializable serializable = this.$response;
        boolean z2 = this.$beforeOrder;
        boolean z3 = this.$admissionChange;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                MainViewModel mainViewModel = (MainViewModel) this.this$0;
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) serializable;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                IShellBridge iShellBridge = (IShellBridge) this.$service;
                if (new JSONObject(iShellBridge.identity()).optBoolean("rootPending", true)) {
                    Util$$ExternalSyntheticLambda2.m$1("CMT_ROOT_RESTART_REQUIRED");
                    return null;
                }
                File file = this.$j;
                boolean zM725m = ErrorCode$EnumUnboxingLocalUtility.m725m(file, "service.json");
                RomProfile romProfile = this.$target;
                if (zM725m) {
                    try {
                        ServiceClient serviceClient = mainViewModel.getServiceClient();
                        String strDeviceBinding = iShellBridge.deviceBinding();
                        strDeviceBinding.getClass();
                        ref$ObjectRef.element = ServiceClient.request$default(serviceClient, file, romProfile, strDeviceBinding, "status", null, false, null, 112);
                    } catch (ServiceFailure e) {
                        if (Intrinsics.areEqual(e.code, "SESSION_PROFILE_CHANGED")) {
                            return Boolean.FALSE;
                        }
                        throw e;
                    }
                } else if (!z3 && !z2 && !z) {
                    Util$$ExternalSyntheticLambda2.m$1("Check failed.");
                    return null;
                }
                JobStore jobStore = mainViewModel.sessionStateStore.jobStore((RomProfile) obj3);
                JSONObject jSONObject = (JSONObject) ref$ObjectRef.element;
                JobStore$$ExternalSyntheticLambda13 jobStore$$ExternalSyntheticLambda13 = new JobStore$$ExternalSyntheticLambda13((byte) 0);
                jobStore$$ExternalSyntheticLambda13.f$0 = jobStore;
                jobStore$$ExternalSyntheticLambda13.f$1 = romProfile;
                jobStore$$ExternalSyntheticLambda13.f$2 = file;
                jobStore$$ExternalSyntheticLambda13.f$3 = jSONObject;
                jobStore$$ExternalSyntheticLambda13.f$4 = z;
                VarHandle.storeStoreFence();
                JobStore.withLock(file, jobStore$$ExternalSyntheticLambda13);
                SimUpgrade simUpgrade = JobStore.Companion;
                return Boolean.valueOf(SimUpgrade.resumePreloadUpgrade(file, (ArrayList) obj2));
            default:
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                File file2 = this.$j;
                String str = (String) serializable;
                RomProfile romProfile2 = this.$target;
                DeviceInfo deviceInfo = (DeviceInfo) obj3;
                ReconcileInput reconcileInput = (ReconcileInput) obj2;
                try {
                    List list = CmtopusTimeline.EVENT_NAMES;
                    ArrayList arrayListPlan = CmtopusTimeline.plan(CmtopusTimeline.observe(file2, z3, z2, str, z), CmtopusTimeline.read(file2));
                    ArrayList arrayList = new ArrayList();
                    int size = arrayListPlan.size();
                    int i = 0;
                    while (i < size) {
                        Object obj4 = arrayListPlan.get(i);
                        i++;
                        CmtopusTimeline.Planned planned = (CmtopusTimeline.Planned) obj4;
                        ArrayList arrayList2 = arrayListPlan;
                        if (JobReconciler.appendTimelineEvent(file2, romProfile2, deviceInfo, reconcileInput.cmtopus, reconcileInput.ueEnvelope, reconcileInput.highestCatalogVersion, planned.name, planned.stage, planned.progress, planned.reason, planned.error, false)) {
                            arrayList.add(obj4);
                        }
                        arrayListPlan = arrayList2;
                    }
                    CreateFailure = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList));
                    int size2 = arrayList.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj5 = arrayList.get(i2);
                        i2++;
                        CreateFailure.add(((CmtopusTimeline.Planned) obj5).name);
                    }
                } catch (Throwable th) {
                    CreateFailure = ResultKt.createFailure(th);
                }
                return CreateFailure instanceof Result.Failure ? EmptyList.INSTANCE : CreateFailure;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$updatePreloadSession$migrated$1(File file, boolean z, boolean z2, String str, boolean z3, JobReconciler jobReconciler, RomProfile romProfile, DeviceInfo deviceInfo, ReconcileInput reconcileInput, Continuation continuation) {
        super(2, continuation);
        this.$j = file;
        this.$admissionChange = z;
        this.$beforeOrder = z2;
        this.$response = str;
        this.$serverRejectedDraft = z3;
        this.this$0 = jobReconciler;
        this.$target = romProfile;
        this.$before = deviceInfo;
        this.$candidates = reconcileInput;
    }
}
