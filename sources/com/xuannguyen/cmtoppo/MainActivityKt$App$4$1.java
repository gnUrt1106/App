package com.xuannguyen.cmtoppo;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1$1;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.tracing.Trace;
import com.xuannguyen.cmtoppo.core.DeviceIdentityResolver;
import com.xuannguyen.cmtoppo.core.ErrorReport;
import com.xuannguyen.cmtoppo.core.IShellBridge;
import com.xuannguyen.cmtoppo.core.JobStore;
import com.xuannguyen.cmtoppo.core.JobStore$$ExternalSyntheticLambda2;
import com.xuannguyen.cmtoppo.core.JobStore$$ExternalSyntheticLambda4;
import com.xuannguyen.cmtoppo.core.KeepGate;
import com.xuannguyen.cmtoppo.core.ReversibleFlowSession;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.RomProfileKt;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.SimUpgrade;
import com.xuannguyen.cmtoppo.core.UeCatalog;
import com.xuannguyen.cmtoppo.core.VivoDeviceNoticeFix;
import com.xuannguyen.cmtoppo.core.VivoDeviceNoticeFixResult;
import com.xuannguyen.cmtoppo.core.VivoDeviceNoticePersistedState;
import com.xuannguyen.cmtoppo.core.VivoOfficialDynAssetSpec;
import com.xuannguyen.cmtoppo.download.RomDownload;
import com.xuannguyen.cmtoppo.download.RomStagingPipeline;
import com.xuannguyen.cmtoppo.service.AppUpdate;
import com.xuannguyen.cmtoppo.service.AppUpdateStore;
import com.xuannguyen.cmtoppo.service.PayloadDelivery;
import com.xuannguyen.cmtoppo.service.PendingAppUpdate;
import com.xuannguyen.cmtoppo.service.UpdateStage;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.conscrypt.PSKKeyManager;
import org.conscrypt.ct.CTConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainActivityKt$App$4$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Object $context;
    public final /* synthetic */ Object $lifecycle;
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ Object $vm;
    public /* synthetic */ Object L$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainActivityKt$App$4$1(AppUpdate appUpdate, MainViewModel mainViewModel, Ref$BooleanRef ref$BooleanRef, CoroutineContext coroutineContext, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 3;
        this.L$0 = appUpdate;
        this.$vm = mainViewModel;
        this.$lifecycle = ref$BooleanRef;
        this.$context = coroutineContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        Object obj2 = this.$context;
        Object obj3 = this.$lifecycle;
        Object obj4 = this.$vm;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                MainActivityKt$App$4$1 mainActivityKt$App$4$1 = new MainActivityKt$App$4$1(obj4, obj3, obj2, continuation, (byte) 0);
                mainActivityKt$App$4$1.L$0 = obj;
                return mainActivityKt$App$4$1;
            case 1:
                MainActivityKt$App$4$1 mainActivityKt$App$4$2 = new MainActivityKt$App$4$1(obj4, obj3, obj2, continuation, (byte) 1);
                mainActivityKt$App$4$2.L$0 = obj;
                return mainActivityKt$App$4$2;
            case 2:
                return new MainActivityKt$App$4$1((MainViewModel) obj4, (AppUpdate) this.L$0, (RomDownload) obj3, (CoroutineContext) obj2, continuation, (byte) 2);
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                return new MainActivityKt$App$4$1((AppUpdate) this.L$0, (MainViewModel) obj4, (Ref$BooleanRef) obj3, (CoroutineContext) obj2, continuation);
            case 4:
                MainActivityKt$App$4$1 mainActivityKt$App$4$3 = new MainActivityKt$App$4$1(obj3, (File) obj2, (MainViewModel) obj4, continuation, (byte) 4);
                mainActivityKt$App$4$3.L$0 = obj;
                return mainActivityKt$App$4$3;
            case 5:
                MainActivityKt$App$4$1 mainActivityKt$App$4$4 = new MainActivityKt$App$4$1(obj3, (File) obj2, (MainViewModel) obj4, continuation, (byte) 5);
                mainActivityKt$App$4$4.L$0 = obj;
                return mainActivityKt$App$4$4;
            case 6:
                return new MainActivityKt$App$4$1((MainViewModel) obj4, (UeCatalog.Accepted) this.L$0, (Ref$ObjectRef) obj3, (List) obj2, continuation, (byte) 6);
            case 7:
                return new MainActivityKt$App$4$1((MainViewModel) obj4, (String) this.L$0, (File) obj3, (KeepGate.Result.Hidden) obj2, continuation, (byte) 7);
            default:
                return new MainActivityKt$App$4$1((MainViewModel) obj4, (String) this.L$0, (String) obj3, (VivoDeviceNoticeFixResult) obj2, continuation, (byte) 8);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Exception {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                ((MainActivityKt$App$4$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                return unit;
            case 1:
                ((MainActivityKt$App$4$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                return unit;
            case 2:
                ((MainActivityKt$App$4$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                return unit;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                ((MainActivityKt$App$4$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                return unit;
            case 4:
                return ((MainActivityKt$App$4$1) create((IShellBridge) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 5:
                return ((MainActivityKt$App$4$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 6:
                ((MainActivityKt$App$4$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                return unit;
            case 7:
                ((MainActivityKt$App$4$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                return unit;
            default:
                ((MainActivityKt$App$4$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                return unit;
        }
    }

    /* JADX WARN: Code duplicated, block: B:134:0x039e  */
    /* JADX WARN: Code duplicated, block: B:220:0x025f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:? A[LOOP:2: B:62:0x0244->B:222:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0240  */
    /* JADX WARN: Code duplicated, block: B:64:0x024a  */
    /* JADX WARN: Code duplicated, block: B:69:0x0264  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.xuannguyen.cmtoppo.download.RomStagingPipeline, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v13 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        boolean z;
        Object objCreateFailure;
        Object objCreateFailure2;
        Object objCreateFailure3;
        RomProfile romProfile;
        Object obj2;
        String str = 0;
        Object obj3 = null;
        Object obj4 = null;
        boolean z2 = false;
        z2 = false;
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                Context context = (Context) this.$context;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                MainViewModel mainViewModel = (MainViewModel) this.$vm;
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = mainViewModel.pendingTier3UninstallUrl$delegate;
                ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = mainViewModel.pendingTier3UninstallUrl$delegate;
                if (!StringsKt.isBlank((String) parcelableSnapshotMutableState.getValue()) && ((LifecycleRegistry) ((Lifecycle) this.$lifecycle)).state.compareTo(Lifecycle.State.RESUMED) >= 0) {
                    String str2 = (String) parcelableSnapshotMutableState2.getValue();
                    parcelableSnapshotMutableState2.setValue("");
                    try {
                        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str2)).addFlags(268435456));
                    } catch (Throwable th) {
                        ResultKt.createFailure(th);
                    }
                    try {
                        context.startActivity(new Intent("android.intent.action.DELETE", Uri.parse("package:" + context.getPackageName())).addFlags(268435456));
                    } catch (Throwable th2) {
                        ResultKt.createFailure(th2);
                    }
                    break;
                }
                return Unit.INSTANCE;
            case 1:
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
                PointerInputScope pointerInputScope = (PointerInputScope) this.$vm;
                DelayKt.launch$default(coroutineScope, null, new CoreTextFieldKt$TextFieldCursorHandle$2$1$1$1(pointerInputScope, (TextDragObserver) this.$lifecycle, str, z2 ? (byte) 1 : (byte) 0), 1);
                DelayKt.launch$default(coroutineScope, null, new MainActivityKt$App$3$1((Object) pointerInputScope, this.$context, (Continuation) str, (byte) 7), 1);
                return Unit.INSTANCE;
            case 2:
                CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                PendingAppUpdate pendingAppUpdate = ((MainViewModel) this.$vm).updateStore.read();
                if (pendingAppUpdate != null) {
                    AppUpdate appUpdate = (AppUpdate) this.L$0;
                    if (pendingAppUpdate.release.sameArtifact(appUpdate) && pendingAppUpdate.stage == UpdateStage.Ready && pendingAppUpdate.downloaded == appUpdate.bytes) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                AppUpdateStore appUpdateStore = ((MainViewModel) this.$vm).updateStore;
                AppUpdate appUpdate2 = (AppUpdate) this.L$0;
                synchronized (appUpdateStore) {
                    try {
                        Regex regex = AppUpdate.APK_HOST_RE;
                        PayloadDelivery.parse(appUpdate2.toJson());
                        try {
                            objCreateFailure = appUpdateStore.read();
                        } catch (Throwable th3) {
                            objCreateFailure = ResultKt.createFailure(th3);
                        }
                        boolean z3 = objCreateFailure instanceof Result.Failure;
                        Object obj5 = objCreateFailure;
                        if (z3) {
                            obj5 = null;
                        }
                        PendingAppUpdate pendingAppUpdate2 = (PendingAppUpdate) obj5;
                        if (pendingAppUpdate2 == null || !pendingAppUpdate2.release.sameArtifact(appUpdate2)) {
                            appUpdateStore.clear();
                        }
                        appUpdateStore.save(appUpdate2, UpdateStage.Downloading);
                    } catch (Throwable th4) {
                        throw th4;
                    }
                    break;
                }
                File parentFile = ((MainViewModel) this.$vm).updateStore.apk((AppUpdate) this.L$0).getParentFile();
                parentFile.getClass();
                long usableSpace = parentFile.getUsableSpace();
                long j = ((AppUpdate) this.L$0).bytes;
                if (!z) {
                    long j2 = 2 * j;
                    PendingAppUpdate pendingAppUpdate3 = ((MainViewModel) this.$vm).updateStore.read();
                    j = j2 - (pendingAppUpdate3 != null ? pendingAppUpdate3.downloaded : 0L);
                }
                if (usableSpace < j + 8388608) {
                    Util$$ExternalSyntheticLambda2.m$1("APK_STORAGE_LOW");
                    return null;
                }
                if (!z) {
                    RomDownload romDownload = (RomDownload) this.$lifecycle;
                    URL url = new URL(((AppUpdate) this.L$0).url);
                    File fileApk = ((MainViewModel) this.$vm).updateStore.apk((AppUpdate) this.L$0);
                    AppUpdate appUpdate3 = (AppUpdate) this.L$0;
                    long j3 = appUpdate3.bytes;
                    File fileRanges = ((MainViewModel) this.$vm).updateStore.ranges(appUpdate3);
                    CoroutineContext coroutineContext = (CoroutineContext) this.$context;
                    MainViewModel mainViewModel2 = (MainViewModel) this.$vm;
                    MainViewModel$downloadAppUpdate$1$1$2 mainViewModel$downloadAppUpdate$1$1$2 = new MainViewModel$downloadAppUpdate$1$1$2(coroutineContext, mainViewModel2, (byte) 0);
                    MainViewModel$$ExternalSyntheticLambda8 mainViewModel$$ExternalSyntheticLambda8 = new MainViewModel$$ExternalSyntheticLambda8((byte) 14);
                    mainViewModel$$ExternalSyntheticLambda8.f$0 = mainViewModel2;
                    VarHandle.storeStoreFence();
                    UiTextKt$$ExternalSyntheticLambda0 uiTextKt$$ExternalSyntheticLambda0 = new UiTextKt$$ExternalSyntheticLambda0((byte) 9);
                    RomStagingPipeline romStagingPipeline = new RomStagingPipeline(1, 30000, 60000, 910);
                    romDownload.activePipeline = romStagingPipeline;
                    try {
                        RomStagingPipeline.download$default(romStagingPipeline, UnsignedKt.listOf(url), fileApk, j3, fileRanges, mainViewModel$downloadAppUpdate$1$1$2, mainViewModel$$ExternalSyntheticLambda8, uiTextKt$$ExternalSyntheticLambda0, null, null, 384);
                    } finally {
                        romDownload.activePipeline = null;
                    }
                }
                return Unit.INSTANCE;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                MainViewModel mainViewModel3 = (MainViewModel) this.$vm;
                CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                try {
                    AppUpdate appUpdate4 = (AppUpdate) this.L$0;
                    appUpdate4.verify(mainViewModel3.app, mainViewModel3.updateStore.apk(appUpdate4), new MainViewModel$downloadAppUpdate$1$1$2((CoroutineContext) this.$context, mainViewModel3, (byte) 1));
                    return Unit.INSTANCE;
                } catch (Exception e) {
                    Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) this.$lifecycle;
                    if (!(e instanceof CancellationException) && !Intrinsics.areEqual(e.getMessage(), "ROM_SESSION_ACTIVE")) {
                        z2 = true;
                    }
                    ref$BooleanRef.element = z2;
                    throw e;
                }
            case 4:
                IShellBridge iShellBridge = (IShellBridge) this.L$0;
                CoroutineSingletons coroutineSingletons5 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                try {
                    objCreateFailure2 = new JSONObject(iShellBridge.rootLog()).getString("output");
                    break;
                } catch (Throwable th5) {
                    objCreateFailure2 = ResultKt.createFailure(th5);
                }
                boolean z4 = objCreateFailure2 instanceof Result.Failure;
                Object obj6 = objCreateFailure2;
                if (z4) {
                    obj6 = null;
                }
                String str3 = (String) obj6;
                if (str3 != null) {
                    str = StringsKt.isBlank(str3) ? 0 : str3;
                    if (str != 0) {
                        File file = (File) this.$context;
                        MainViewModel mainViewModel4 = (MainViewModel) this.$vm;
                        synchronized (file) {
                            SimUpgrade simUpgrade = JobStore.Companion;
                            SimUpgrade.atomic(new File(file, "root-live.log"), str);
                        }
                        mainViewModel4.log("ROOT_CONNECTION_RECOVERED_LOG\n".concat(str));
                    }
                }
                boolean zRootAvailable = iShellBridge.rootAvailable();
                Boolean boolValueOf = Boolean.valueOf(zRootAvailable);
                ((MainViewModel) this.$vm).log("ROOT_CONNECTION_CHECK existingRoot=" + zRootAvailable);
                return boolValueOf;
            case 5:
                CoroutineSingletons coroutineSingletons6 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                try {
                    objCreateFailure3 = ((IShellBridge) this.$lifecycle).retireKeepRootBeforeReboot(((File) this.$context).getAbsolutePath(), ((MainViewModel) this.$vm).getProfile().hash);
                    break;
                } catch (Throwable th6) {
                    objCreateFailure3 = ResultKt.createFailure(th6);
                }
                return Result.m690boximpl(objCreateFailure3);
            case 6:
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.$lifecycle;
                List list = (List) this.$context;
                CoroutineSingletons coroutineSingletons7 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                MainViewModel mainViewModel5 = (MainViewModel) this.$vm;
                ReversibleFlowSession reversibleFlowSession = mainViewModel5.reversibleFlowSession;
                boolean z5 = mainViewModel5.ueEnvelope;
                if (z5) {
                    mainViewModel5.ueRuntime$delegate.setValue((UeCatalog.Accepted) this.L$0);
                }
                if (z5 && !mainViewModel5.getUeCatalogLive() && (obj2 = ref$ObjectRef.element) != null) {
                    UiText uiTextText = UiTextKt.text(MainViewModelKt.runtimeCatalogErrorRes((Throwable) obj2), new Object[0]);
                    Object obj7 = ref$ObjectRef.element;
                    obj7.getClass();
                    String simpleName = obj7.getClass().getSimpleName();
                    List list2 = ErrorReport.files;
                    Object obj8 = ref$ObjectRef.element;
                    obj8.getClass();
                    String message = ((Throwable) obj8).getMessage();
                    if (message == null) {
                        message = "";
                    }
                    mainViewModel5.catalogError$delegate.setValue(UiText.copy$default(uiTextText, 0, null, ErrorCode$EnumUnboxingLocalUtility.m("Runtime update: ", simpleName, " ", StringsKt.take(PSKKeyManager.MAX_KEY_LENGTH_BYTES, ErrorReport.redact$app(message))), null, 11));
                }
                mainViewModel5.profiles$delegate.setValue(list);
                mainViewModel5.preloadUpgradeChecked = false;
                File filePreWriteSyncCandidateJob = mainViewModel5.preWriteSyncCandidateJob();
                if (filePreWriteSyncCandidateJob != null) {
                    mainViewModel5.applyPreWriteSessionRefresh(filePreWriteSyncCandidateJob, list);
                }
                if (mainViewModel5.getJob() == null) {
                    if (mainViewModel5.ue && !mainViewModel5.explicitProfileChoice) {
                        List availableProfiles = mainViewModel5.getAvailableProfiles();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj9 : availableProfiles) {
                            if (ResultKt.matchesUe((RomProfile) obj9, mainViewModel5.getInfo(), mainViewModel5.getUeKernelRoots(), mainViewModel5.getVivoLiveFullRoot(), true)) {
                                arrayList.add(obj9);
                            }
                        }
                        RomProfile romProfileUeDefaultProfile = Trace.ueDefaultProfile(arrayList, mainViewModel5.getInfo(), mainViewModel5.getKeepRefusal(), reversibleFlowSession.getRfAppliedRev(), reversibleFlowSession.getHasRfOriginRecord());
                        if (romProfileUeDefaultProfile != null) {
                            mainViewModel5.selectProfile(romProfileUeDefaultProfile, false);
                        } else {
                            for (Object obj10 : list) {
                                if (Intrinsics.areEqual(((RomProfile) obj10).id, mainViewModel5.getProfile().id)) {
                                    obj3 = obj10;
                                    break;
                                }
                            }
                            RomProfile romProfile2 = (RomProfile) obj3;
                            if (romProfile2 != null) {
                                mainViewModel5.selectProfile(romProfile2, false);
                            }
                        }
                    } else if (list.isEmpty()) {
                        for (Object obj11 : list) {
                            if (Intrinsics.areEqual(((RomProfile) obj11).id, mainViewModel5.getProfile().id)) {
                                obj4 = obj11;
                                break;
                            }
                        }
                        romProfile = (RomProfile) obj4;
                        if (romProfile != null) {
                            mainViewModel5.selectProfile(romProfile, false);
                        }
                    } else {
                        String str4 = mainViewModel5.getInfo().fingerprint;
                        String str5 = mainViewModel5.getInfo().projectId;
                        str4.getClass();
                        str5.getClass();
                        if (!DeviceIdentityResolver.hasManifestMismatch(str4, str5) || mainViewModel5.getProfile().matches(mainViewModel5.getInfo().fingerprint, mainViewModel5.getInfo().kernel, mainViewModel5.getInfo().version, mainViewModel5.getInfo().projectId)) {
                            while (r0.hasNext()) {
                                if (Intrinsics.areEqual(((RomProfile) obj11).id, mainViewModel5.getProfile().id)) {
                                    obj4 = obj11;
                                    break;
                                }
                            }
                            romProfile = (RomProfile) obj4;
                            if (romProfile != null) {
                                mainViewModel5.selectProfile(romProfile, false);
                            }
                        } else {
                            mainViewModel5.selectProfile(RomProfileKt.defaultProfile(list, mainViewModel5.getInfo()), false);
                        }
                    }
                } else if (!mainViewModel5.currentSessionView$app().workerBlocked && !mainViewModel5.getRootBusy() && !mainViewModel5.getPendingWorker()) {
                    File job = mainViewModel5.getJob();
                    if (job == null) {
                        Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
                        return null;
                    }
                    mainViewModel5.refreshPinnedUeRoot(mainViewModel5.getProfile(), job);
                }
                return Unit.INSTANCE;
            case 7:
                File file2 = (File) this.$lifecycle;
                MainViewModel mainViewModel6 = (MainViewModel) this.$vm;
                CoroutineSingletons coroutineSingletons8 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                String str6 = (String) this.L$0;
                File file3 = (File) this.$lifecycle;
                KeepGate.Result.Hidden hidden = (KeepGate.Result.Hidden) this.$context;
                KeepGate.Reason reason = hidden.reason;
                String str7 = hidden.detail;
                MainViewModel.emit$default(mainViewModel6, "KEEP_GATE_HIDDEN", str6, file3, reason + " " + str7, null, false, 104);
                MainViewModel.emit$default(mainViewModel6, "PRECHECK_REFUSED", (String) this.L$0, (File) this.$lifecycle, null, new Pair(hidden.cause == KeepGate.Cause.DeviceState ? "PRECHECK_REFUSED" : "IDENTITY_REFUSED", str7), false, 88);
                JobStore store = mainViewModel6.getStore();
                String str8 = hidden.reason + " " + str7;
                file2.getClass();
                JobStore$$ExternalSyntheticLambda2 jobStore$$ExternalSyntheticLambda2 = new JobStore$$ExternalSyntheticLambda2((byte) 16);
                jobStore$$ExternalSyntheticLambda2.f$1 = file2;
                jobStore$$ExternalSyntheticLambda2.f$0 = store;
                jobStore$$ExternalSyntheticLambda2.f$2 = str8;
                VarHandle.storeStoreFence();
                JobStore.withLock(file2, jobStore$$ExternalSyntheticLambda2);
                if (mainViewModel6.getProfile().optionalWipe) {
                    JobStore store2 = mainViewModel6.getStore();
                    JobStore$$ExternalSyntheticLambda4 jobStore$$ExternalSyntheticLambda4 = new JobStore$$ExternalSyntheticLambda4(z2 ? (byte) 1 : (byte) 0);
                    jobStore$$ExternalSyntheticLambda4.f$0 = store2;
                    jobStore$$ExternalSyntheticLambda4.f$1 = file2;
                    jobStore$$ExternalSyntheticLambda4.f$2 = true;
                    VarHandle.storeStoreFence();
                }
                return Unit.INSTANCE;
            default:
                CoroutineSingletons coroutineSingletons9 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                VivoOfficialDynAssetSpec vivoOfficialDynAssetSpec = VivoDeviceNoticeFix.PD2547_17176_DYN_SPEC;
                File noBackupFilesDir = ((MainViewModel) this.$vm).app.getNoBackupFilesDir();
                noBackupFilesDir.getClass();
                VivoDeviceNoticeFix.writePersistedState(noBackupFilesDir, new VivoDeviceNoticePersistedState(true, (String) this.L$0, (String) this.$lifecycle, System.currentTimeMillis(), (VivoDeviceNoticeFixResult) this.$context));
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainActivityKt$App$4$1(MainViewModel mainViewModel, Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$vm = mainViewModel;
        this.L$0 = obj;
        this.$lifecycle = obj2;
        this.$context = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainActivityKt$App$4$1(Object obj, File file, MainViewModel mainViewModel, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$lifecycle = obj;
        this.$context = file;
        this.$vm = mainViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainActivityKt$App$4$1(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$vm = obj;
        this.$lifecycle = obj2;
        this.$context = obj3;
    }
}
