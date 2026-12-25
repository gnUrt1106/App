package com.xuannguyen.cmtoppo;

import android.app.Application;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.PackageInstaller;
import android.net.Uri;
import android.provider.Settings;
import androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1$1;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.snapshots.MutableSnapshot;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import androidx.compose.ui.text.TextStyle;
import androidx.core.os.BundleKt;
import androidx.tracing.Trace;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.ErrorReport;
import com.xuannguyen.cmtoppo.core.FlashLaunchInput;
import com.xuannguyen.cmtoppo.core.HistoricalSessionPolicy;
import com.xuannguyen.cmtoppo.core.JobObligation;
import com.xuannguyen.cmtoppo.core.JobStore;
import com.xuannguyen.cmtoppo.core.OplusExSystemServiceRestore;
import com.xuannguyen.cmtoppo.core.ReversibleFlowSession;
import com.xuannguyen.cmtoppo.core.ReversibleFlowUi;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.RuntimeStore;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.SimUpgrade;
import com.xuannguyen.cmtoppo.core.UeCatalog;
import com.xuannguyen.cmtoppo.core.VivoDeviceNoticeFix;
import com.xuannguyen.cmtoppo.core.VivoDeviceNoticePersistedState;
import com.xuannguyen.cmtoppo.core.VivoFlashOrchestrator$DeviceNoticeLaunchOutcome$Completed;
import com.xuannguyen.cmtoppo.core.VivoOfficialDynAssetSpec;
import com.xuannguyen.cmtoppo.core.VivoRfLaunchSpec;
import com.xuannguyen.cmtoppo.core.VivoSessionLicenseProof;
import com.xuannguyen.cmtoppo.core.VivoZaloAudioFix;
import com.xuannguyen.cmtoppo.core.VivoZaloAudioFixResult;
import com.xuannguyen.cmtoppo.core.ZaloAudioMode;
import com.xuannguyen.cmtoppo.download.DownloadState;
import com.xuannguyen.cmtoppo.service.ApkInstaller;
import com.xuannguyen.cmtoppo.service.AppUpdate;
import com.xuannguyen.cmtoppo.service.CmtHttpTransport;
import com.xuannguyen.cmtoppo.service.DebugSessionHandle;
import com.xuannguyen.cmtoppo.service.DebugSessionView;
import com.xuannguyen.cmtoppo.service.HttpRequest;
import com.xuannguyen.cmtoppo.service.HttpResponse;
import com.xuannguyen.cmtoppo.service.OkHttpTransportAdapter;
import com.xuannguyen.cmtoppo.service.PayloadDelivery;
import com.xuannguyen.cmtoppo.service.ServiceClient;
import com.xuannguyen.cmtoppo.service.ServiceClient$postOnce$2$bytes$1;
import com.xuannguyen.cmtoppo.service.ServiceFailure;
import com.xuannguyen.cmtoppo.service.ServiceReceipt;
import com.xuannguyen.cmtoppo.service.SupportTicket;
import com.xuannguyen.cmtoppo.service.TicketCardState;
import com.xuannguyen.cmtoppo.service.TicketStatus;
import com.xuannguyen.cmtoppo.service.UpdateInstallReceiver;
import com.xuannguyen.cmtoppo.ui.Journey;
import com.xuannguyen.cmtoppo.ui.WorkflowState;
import com.xuannguyen.cmtoppo.ui.WorkflowUiKt;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.lang.invoke.VarHandle;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.conscrypt.FileClientSessionCache;
import org.conscrypt.PSKKeyManager;
import org.conscrypt.ct.CTConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$bridge$16$1 extends SuspendLambda implements Function2 {
    public /* synthetic */ Object $it;
    public final /* synthetic */ Object $nextReady;
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$bridge$16$1(List list, String str, MainViewModel mainViewModel, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 11;
        this.$it = list;
        this.$nextReady = str;
        this.this$0 = mainViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        Object obj2 = this.$nextReady;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                return new MainViewModel$bridge$16$1(this.this$0, this.$it, obj2, continuation, (byte) 0);
            case 1:
                MainViewModel$bridge$16$1 mainViewModel$bridge$16$1 = new MainViewModel$bridge$16$1(this.$it, obj2, continuation, (byte) 1);
                mainViewModel$bridge$16$1.this$0 = obj;
                return mainViewModel$bridge$16$1;
            case 2:
                return new MainViewModel$bridge$16$1(this.this$0, this.$it, obj2, continuation, (byte) 2);
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                MainViewModel$bridge$16$1 mainViewModel$bridge$16$2 = new MainViewModel$bridge$16$1((MainViewModel) this.this$0, obj2, continuation, (byte) 3);
                mainViewModel$bridge$16$2.$it = obj;
                return mainViewModel$bridge$16$2;
            case 4:
                return new MainViewModel$bridge$16$1(this.$it, (MainViewModel) this.this$0, obj2, continuation, (byte) 4);
            case 5:
                return new MainViewModel$bridge$16$1(this.this$0, this.$it, obj2, continuation, (byte) 5);
            case 6:
                return new MainViewModel$bridge$16$1(this.$it, (MainViewModel) this.this$0, obj2, continuation, (byte) 6);
            case 7:
                return new MainViewModel$bridge$16$1(this.this$0, this.$it, obj2, continuation, (byte) 7);
            case 8:
                return new MainViewModel$bridge$16$1(this.$it, (MainViewModel) this.this$0, obj2, continuation, (byte) 8);
            case 9:
                return new MainViewModel$bridge$16$1(this.$it, (MainViewModel) this.this$0, obj2, continuation, (byte) 9);
            case 10:
                return new MainViewModel$bridge$16$1(this.this$0, this.$it, obj2, continuation, (byte) 10);
            case 11:
                return new MainViewModel$bridge$16$1((List) this.$it, (String) obj2, (MainViewModel) this.this$0, continuation);
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                return new MainViewModel$bridge$16$1(this.this$0, this.$it, obj2, continuation, (byte) 12);
            case 13:
                return new MainViewModel$bridge$16$1(this.$it, (MainViewModel) this.this$0, obj2, continuation, (byte) 13);
            case 14:
                MainViewModel$bridge$16$1 mainViewModel$bridge$16$3 = new MainViewModel$bridge$16$1((MainViewModel) this.this$0, obj2, continuation, (byte) 14);
                mainViewModel$bridge$16$3.$it = obj;
                return mainViewModel$bridge$16$3;
            case 15:
                return new MainViewModel$bridge$16$1(this.this$0, this.$it, obj2, continuation, (byte) 15);
            case 16:
                return new MainViewModel$bridge$16$1(this.this$0, this.$it, obj2, continuation, (byte) 16);
            case 17:
                return new MainViewModel$bridge$16$1(this.$it, (MainViewModel) this.this$0, obj2, continuation, (byte) 17);
            case 18:
                return new MainViewModel$bridge$16$1(this.this$0, this.$it, obj2, continuation, (byte) 18);
            case 19:
                MainViewModel$bridge$16$1 mainViewModel$bridge$16$4 = new MainViewModel$bridge$16$1(this.$it, obj2, continuation, (byte) 19);
                mainViewModel$bridge$16$4.this$0 = obj;
                return mainViewModel$bridge$16$4;
            case 20:
                return new MainViewModel$bridge$16$1(this.this$0, this.$it, obj2, continuation, (byte) 20);
            case 21:
                return new MainViewModel$bridge$16$1(this.this$0, this.$it, obj2, continuation, (byte) 21);
            default:
                return new MainViewModel$bridge$16$1(this.this$0, this.$it, obj2, continuation, (byte) 22);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Exception {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                ((MainViewModel$bridge$16$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                return unit;
            case 1:
                return ((MainViewModel$bridge$16$1) create(coroutineScope, continuation)).invokeSuspend(unit);
            case 2:
                ((MainViewModel$bridge$16$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                return unit;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                ((MainViewModel$bridge$16$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                return unit;
            case 4:
                return ((MainViewModel$bridge$16$1) create(coroutineScope, continuation)).invokeSuspend(unit);
            case 5:
                ((MainViewModel$bridge$16$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                return unit;
            case 6:
                return ((MainViewModel$bridge$16$1) create(coroutineScope, continuation)).invokeSuspend(unit);
            case 7:
                ((MainViewModel$bridge$16$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                return unit;
            case 8:
                ((MainViewModel$bridge$16$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                return unit;
            case 9:
                ((MainViewModel$bridge$16$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                return unit;
            case 10:
                return ((MainViewModel$bridge$16$1) create(coroutineScope, continuation)).invokeSuspend(unit);
            case 11:
                ((MainViewModel$bridge$16$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                return unit;
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                return ((MainViewModel$bridge$16$1) create(coroutineScope, continuation)).invokeSuspend(unit);
            case 13:
                ((MainViewModel$bridge$16$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                return unit;
            case 14:
                return ((MainViewModel$bridge$16$1) create(coroutineScope, continuation)).invokeSuspend(unit);
            case 15:
                return ((MainViewModel$bridge$16$1) create(coroutineScope, continuation)).invokeSuspend(unit);
            case 16:
                return ((MainViewModel$bridge$16$1) create(coroutineScope, continuation)).invokeSuspend(unit);
            case 17:
                return ((MainViewModel$bridge$16$1) create(coroutineScope, continuation)).invokeSuspend(unit);
            case 18:
                ((MainViewModel$bridge$16$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                return unit;
            case 19:
                return ((MainViewModel$bridge$16$1) create(coroutineScope, continuation)).invokeSuspend(unit);
            case 20:
                ((MainViewModel$bridge$16$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                return unit;
            case 21:
                ((MainViewModel$bridge$16$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                return unit;
            default:
                ((MainViewModel$bridge$16$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                return unit;
        }
    }

    /* JADX WARN: Code duplicated, block: B:358:0x095a  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        Object objCreateFailure;
        JSONObject jSONObject;
        Object objCreateFailure2;
        Boolean boolValueOf;
        ReversibleFlowSession reversibleFlowSession;
        MutableSnapshot mutableSnapshotTakeNestedMutableSnapshot;
        Object obj2;
        Object obj3;
        Object obj4;
        Object objCreateFailure3;
        DebugSessionView debugSessionViewM672parse;
        Object objCreateFailure4;
        TicketCardState ticketCardState;
        byte b = this.$r8$classId;
        byte b2 = 2;
        boolean zOptBoolean = false;
        byte b3 = 1;
        Unit unit = Unit.INSTANCE;
        Object obj5 = this.$nextReady;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                MainViewModel mainViewModel = (MainViewModel) this.this$0;
                mainViewModel.setProfile((RomProfile) this.$it);
                Boolean bool = (Boolean) obj5;
                if (bool != null) {
                    mainViewModel.packageReady$delegate.setValue(bool);
                }
                return unit;
            case 1:
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.this$0;
                CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
                PointerInputScope pointerInputScope = (PointerInputScope) this.$it;
                TextDragObserver textDragObserver = (TextDragObserver) obj5;
                Continuation continuation = null;
                DelayKt.launch$default(coroutineScope, null, new CoreTextFieldKt$TextFieldCursorHandle$2$1$1$1(pointerInputScope, textDragObserver, continuation, b3), 1);
                return DelayKt.launch$default(coroutineScope, null, new CoreTextFieldKt$TextFieldCursorHandle$2$1$1$1(pointerInputScope, textDragObserver, continuation, b2), 1);
            case 2:
                CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                VivoOfficialDynAssetSpec vivoOfficialDynAssetSpec = VivoDeviceNoticeFix.PD2547_17176_DYN_SPEC;
                File noBackupFilesDir = ((MainViewModel) this.this$0).app.getNoBackupFilesDir();
                noBackupFilesDir.getClass();
                VivoFlashOrchestrator$DeviceNoticeLaunchOutcome$Completed vivoFlashOrchestrator$DeviceNoticeLaunchOutcome$Completed = (VivoFlashOrchestrator$DeviceNoticeLaunchOutcome$Completed) this.$it;
                VivoDeviceNoticeFix.writePersistedState(noBackupFilesDir, new VivoDeviceNoticePersistedState(true, vivoFlashOrchestrator$DeviceNoticeLaunchOutcome$Completed.result.initMode, (String) obj5, System.currentTimeMillis(), vivoFlashOrchestrator$DeviceNoticeLaunchOutcome$Completed.result));
                return unit;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                MainViewModel mainViewModel2 = (MainViewModel) this.this$0;
                String fileTextSafely = MainViewModel.readFileTextSafely(mainViewModel2.temporaryRootReceipt, 24576);
                if (fileTextSafely != null) {
                    try {
                        objCreateFailure = new JSONObject(fileTextSafely);
                    } catch (Throwable th) {
                        objCreateFailure = ResultKt.createFailure(th);
                    }
                    if (objCreateFailure instanceof Result.Failure) {
                        objCreateFailure = null;
                    }
                    jSONObject = (JSONObject) objCreateFailure;
                    if (jSONObject == null) {
                        jSONObject = new JSONObject();
                    }
                    break;
                } else {
                    jSONObject = new JSONObject();
                }
                SimUpgrade simUpgrade = JobStore.Companion;
                File file = mainViewModel2.temporaryRootReceipt;
                String string = jSONObject.put("failure", StringsKt.take(4096, ((Exception) obj5).toString())).toString();
                string.getClass();
                SimUpgrade.atomic(file, string);
                return unit;
            case 4:
                MainViewModel mainViewModel3 = (MainViewModel) this.this$0;
                CoroutineSingletons coroutineSingletons5 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                String str = (String) this.$it;
                if (str != null && !StringsKt.isBlank(str)) {
                    mainViewModel3.jobReconciler.recordObservedBootStamp(str);
                }
                FlashLaunchInput flashLaunchInput = (FlashLaunchInput) obj5;
                FlashLaunchInput flashLaunchInputBuildFlashLaunchInput = mainViewModel3.buildFlashLaunchInput(flashLaunchInput.job, flashLaunchInput.preparedProfileHash);
                if (str == null || StringsKt.isBlank(str) || !StringsKt.isBlank(flashLaunchInputBuildFlashLaunchInput.knownBootStamp)) {
                    return flashLaunchInputBuildFlashLaunchInput;
                }
                File file2 = flashLaunchInputBuildFlashLaunchInput.job;
                RomProfile romProfile = flashLaunchInputBuildFlashLaunchInput.profile;
                String str2 = flashLaunchInputBuildFlashLaunchInput.preparedProfileHash;
                Function0 function0 = flashLaunchInputBuildFlashLaunchInput.resolveHelperRunSha256;
                DeviceInfo deviceInfo = flashLaunchInputBuildFlashLaunchInput.deviceInfo;
                int i = flashLaunchInputBuildFlashLaunchInput.bootCount;
                boolean z = flashLaunchInputBuildFlashLaunchInput.writesEnabled;
                boolean z2 = flashLaunchInputBuildFlashLaunchInput.wipeData;
                boolean z3 = flashLaunchInputBuildFlashLaunchInput.pendingWorker;
                boolean z4 = flashLaunchInputBuildFlashLaunchInput.resumable;
                boolean z5 = flashLaunchInputBuildFlashLaunchInput.engineOwned;
                boolean z6 = flashLaunchInputBuildFlashLaunchInput.cmtopus;
                boolean z7 = flashLaunchInputBuildFlashLaunchInput.ue;
                boolean z8 = flashLaunchInputBuildFlashLaunchInput.vivoPreKSuccessReboot;
                String str3 = flashLaunchInputBuildFlashLaunchInput.vivoTargetOem;
                String str4 = flashLaunchInputBuildFlashLaunchInput.vivoCnCameraMode;
                String str5 = flashLaunchInputBuildFlashLaunchInput.vivoCnCameraFallbackOem;
                boolean z9 = flashLaunchInputBuildFlashLaunchInput.vivoCnCameraRollbackOnly;
                String str6 = flashLaunchInputBuildFlashLaunchInput.vivoZaloAudioMode;
                Function2 function2 = flashLaunchInputBuildFlashLaunchInput.resolveVivoTargetOem;
                Function1 function1 = flashLaunchInputBuildFlashLaunchInput.resolveVivoCnCameraFallbackOem;
                Function2 function3 = flashLaunchInputBuildFlashLaunchInput.resolveVivoZaloAudioMode;
                VivoRfLaunchSpec vivoRfLaunchSpec = flashLaunchInputBuildFlashLaunchInput.vivoRfSpec;
                str2.getClass();
                str4.getClass();
                str6.getClass();
                return new FlashLaunchInput(file2, romProfile, str2, function0, deviceInfo, i, str, z, z2, z3, z4, z5, z6, z7, z8, null, str3, str4, str5, z9, str6, function2, function1, function3, vivoRfLaunchSpec);
            case 5:
                CoroutineSingletons coroutineSingletons6 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                ServiceClient serviceClient = ((MainViewModel) this.this$0).getServiceClient();
                String str7 = (String) this.$it;
                VivoSessionLicenseProof vivoSessionLicenseProof = (VivoSessionLicenseProof) obj5;
                serviceClient.getClass();
                try {
                    String string2 = StringsKt.trim(str7).toString();
                    if (string2.length() != 0) {
                        byte[] bytes = string2.getBytes(Charsets.UTF_8);
                        bytes.getClass();
                        if (bytes.length < 8192) {
                            JSONObject jSONObjectPut = new JSONObject().put("report", new JSONObject(string2)).put("licenseWire", vivoSessionLicenseProof.wire).put("licenseSigB64", vivoSessionLicenseProof.signatureB64);
                            jSONObjectPut.getClass();
                            zOptBoolean = serviceClient.post$app("vivo/rf-autotune-report", jSONObjectPut, null).optBoolean("ok", false);
                        }
                    }
                    objCreateFailure2 = Boolean.valueOf(zOptBoolean);
                    break;
                } catch (Throwable th2) {
                    objCreateFailure2 = ResultKt.createFailure(th2);
                }
                Object obj6 = Boolean.FALSE;
                if (objCreateFailure2 instanceof Result.Failure) {
                    objCreateFailure2 = obj6;
                }
                return unit;
            case 6:
                CoroutineSingletons coroutineSingletons7 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                return TuplesKt.readKeepPostbootSummary((File) this.$it, ((MainViewModel) this.this$0).getProfile(), ((JobObligation.ObserveKeepLabBoot) ((JobObligation) obj5)).archivedSpaceTrial);
            case 7:
                CoroutineSingletons coroutineSingletons8 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = ApkInstaller.running$delegate;
                MainViewModel mainViewModel4 = (MainViewModel) this.this$0;
                Application application = mainViewModel4.app;
                File fileApk = mainViewModel4.updateStore.apk((AppUpdate) this.$it);
                CoroutineContext coroutineContext = (CoroutineContext) obj5;
                application.getClass();
                MainViewModel.C00261.invokeSuspend$checkUpdate(coroutineContext, mainViewModel4);
                PackageInstaller packageInstaller = application.getPackageManager().getPackageInstaller();
                packageInstaller.getClass();
                if (!packageInstaller.getMySessions().isEmpty()) {
                    Util$$ExternalSyntheticLambda2.m$1("Check failed.");
                    return null;
                }
                PackageInstaller.SessionParams sessionParams = new PackageInstaller.SessionParams(1);
                sessionParams.setAppPackageName(application.getPackageName());
                sessionParams.setSize(fileApk.length());
                sessionParams.setRequireUserAction(1);
                int iCreateSession = packageInstaller.createSession(sessionParams);
                ApkInstaller.attached = true;
                ApkInstaller.running$delegate.setValue(Boolean.TRUE);
                ApkInstaller.failure$delegate.setValue("");
                try {
                    PackageInstaller.Session sessionOpenSession = packageInstaller.openSession(iCreateSession);
                    try {
                        OutputStream outputStreamOpenWrite = sessionOpenSession.openWrite("base.apk", 0L, fileApk.length());
                        try {
                            FileInputStream fileInputStream = new FileInputStream(fileApk);
                            try {
                                outputStreamOpenWrite.getClass();
                                UnsignedKt.copyTo(fileInputStream, outputStreamOpenWrite, 8192);
                                fileInputStream.close();
                                sessionOpenSession.fsync(outputStreamOpenWrite);
                                outputStreamOpenWrite.close();
                                PendingIntent broadcast = PendingIntent.getBroadcast(application, iCreateSession, new Intent(application, (Class<?>) UpdateInstallReceiver.class), 167772160);
                                MainViewModel.C00261.invokeSuspend$checkUpdate(coroutineContext, mainViewModel4);
                                sessionOpenSession.commit(broadcast.getIntentSender());
                                sessionOpenSession.close();
                                return unit;
                            } catch (Throwable th3) {
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    ResultKt.closeFinally(fileInputStream, th3);
                                    throw th4;
                                }
                            }
                        } catch (Throwable th5) {
                            try {
                                throw th5;
                            } catch (Throwable th6) {
                                ResultKt.closeFinally(outputStreamOpenWrite, th5);
                                throw th6;
                            }
                        }
                    } catch (Throwable th7) {
                        try {
                            throw th7;
                        } catch (Throwable th8) {
                            ResultKt.closeFinally(sessionOpenSession, th7);
                            throw th8;
                        }
                    }
                } catch (Exception e) {
                    packageInstaller.abandonSession(iCreateSession);
                    ApkInstaller.refresh(application);
                    throw e;
                }
            case 8:
                CoroutineSingletons coroutineSingletons9 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                File file3 = (File) this.$it;
                MainViewModel mainViewModel5 = (MainViewModel) this.this$0;
                ServiceReceipt serviceReceipt = mainViewModel5.getServiceReceipt();
                Application application2 = mainViewModel5.app;
                String str8 = serviceReceipt != null ? serviceReceipt.orderId : null;
                if (str8 == null) {
                    str8 = "";
                }
                String str9 = BundleKt.read(file3, str8);
                if (str9 != null) {
                    ServiceReceipt serviceReceipt2 = mainViewModel5.getServiceReceipt();
                    String str10 = serviceReceipt2 != null ? serviceReceipt2.orderId : null;
                    String strM$1 = ErrorCode$EnumUnboxingLocalUtility.m$1(application2.getString(R.string.recovery_clipboard, str10 != null ? str10 : "", str9), "\nZalo: 0899813596\nTelegram: @mitomtreem\n");
                    OutputStream outputStreamOpenOutputStream = application2.getContentResolver().openOutputStream((Uri) obj5, "wt");
                    if (outputStreamOpenOutputStream != null) {
                        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStreamOpenOutputStream, Charsets.UTF_8), 8192);
                        try {
                            bufferedWriter.write(strM$1);
                            bufferedWriter.close();
                            return unit;
                        } catch (Throwable th9) {
                            try {
                                throw th9;
                            } catch (Throwable th10) {
                                ResultKt.closeFinally(bufferedWriter, th9);
                                throw th10;
                            }
                        }
                    }
                    Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
                } else {
                    Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
                }
                return null;
            case 9:
                CoroutineSingletons coroutineSingletons10 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                HistoricalSessionPolicy historicalSessionPolicy = HistoricalSessionPolicy.INSTANCE;
                File file4 = (File) this.$it;
                int i2 = Settings.Global.getInt(((MainViewModel) this.this$0).app.getContentResolver(), "boot_count", -1);
                String boundedTailText = TuplesKt.readBoundedTailText(file4, "boot-check-root.log", 4000);
                SimUpgrade simUpgrade2 = JobStore.Companion;
                File file5 = new File(file4, "boot-diagnostic.json");
                JSONObject jSONObjectPut2 = ErrorCode$EnumUnboxingLocalUtility.m(1, "schema").put("session", file4.getName()).put("state", "UNOBSERVED").put("boot", i2);
                List list = ErrorReport.files;
                String message = ((Exception) obj5).getMessage();
                String string3 = jSONObjectPut2.put("detail", StringsKt.take(2048, ErrorReport.redact$app(message != null ? message : ""))).put("rootLog", boundedTailText).toString();
                string3.getClass();
                SimUpgrade.atomic(file5, string3);
                return unit;
            case 10:
                CoroutineSingletons coroutineSingletons11 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                MainViewModel mainViewModel6 = (MainViewModel) this.this$0;
                ReversibleFlowSession reversibleFlowSession2 = mainViewModel6.reversibleFlowSession;
                String str11 = (String) this.$it;
                int i3 = mainViewModel6.bootCount;
                VivoZaloAudioFixResult vivoZaloAudioFixResult = (VivoZaloAudioFixResult) obj5;
                reversibleFlowSession2.getClass();
                str11.getClass();
                String string4 = StringsKt.trim(str11).toString();
                Set set = VivoZaloAudioFix.TIER_A_DEVICE_IDS;
                Boolean bool2 = vivoZaloAudioFixResult.whitelistContainsZalo;
                Boolean bool3 = Boolean.TRUE;
                if (Intrinsics.areEqual(bool2, bool3)) {
                    boolValueOf = Boolean.valueOf(vivoZaloAudioFixResult.isOptimized());
                } else {
                    Boolean bool4 = Boolean.FALSE;
                    if (!Intrinsics.areEqual(bool2, bool4)) {
                        if (bool2 == null) {
                            boolValueOf = (vivoZaloAudioFixResult.pommodeZaloMs != 3000 || vivoZaloAudioFixResult.collateralPermitInCallCount == 0) ? null : bool3;
                        } else {
                            ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                        }
                        return null;
                    }
                    boolValueOf = bool4;
                }
                if (boolValueOf != null) {
                    reversibleFlowSession2.persistZaloAudioStatusToDisk(boolValueOf.booleanValue(), "probe", string4, Integer.valueOf(i3), vivoZaloAudioFixResult);
                    reversibleFlowSession = reversibleFlowSession2;
                } else {
                    reversibleFlowSession = reversibleFlowSession2;
                }
                Boolean boolResolveEffectiveOptimized = VivoZaloAudioFix.resolveEffectiveOptimized(boolValueOf, reversibleFlowSession.loadPersistedZaloAudioState(), "", false);
                if (!Intrinsics.areEqual(boolResolveEffectiveOptimized, bool3) && reversibleFlowSession.getUi().zaloAudioMode == ZaloAudioMode.Revert) {
                    Snapshot snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
                    MutableSnapshot mutableSnapshot = snapshotCurrentSnapshot instanceof MutableSnapshot ? (MutableSnapshot) snapshotCurrentSnapshot : null;
                    if (mutableSnapshot == null || (mutableSnapshotTakeNestedMutableSnapshot = mutableSnapshot.takeNestedMutableSnapshot(null, null)) == null) {
                        Util$$ExternalSyntheticLambda2.m$1("Cannot create a mutable snapshot of an read-only snapshot");
                        return null;
                    }
                    try {
                        Snapshot snapshotMakeCurrent = mutableSnapshotTakeNestedMutableSnapshot.makeCurrent();
                        try {
                            reversibleFlowSession.explicitZaloChoice = false;
                            ReversibleFlowUi ui = reversibleFlowSession.getUi();
                            reversibleFlowSession.setUi(ui.withZaloAudio(ZaloAudioMode.Apply, ui.committedZaloAudioMode));
                            Snapshot.restoreCurrent(snapshotMakeCurrent);
                            mutableSnapshotTakeNestedMutableSnapshot.apply().check();
                            mutableSnapshotTakeNestedMutableSnapshot.dispose();
                        } catch (Throwable th11) {
                            Snapshot.restoreCurrent(snapshotMakeCurrent);
                            throw th11;
                        }
                    } catch (Throwable th12) {
                        try {
                            throw th12;
                        } catch (Throwable th13) {
                            mutableSnapshotTakeNestedMutableSnapshot.dispose();
                            throw th13;
                        }
                    }
                }
                return boolResolveEffectiveOptimized;
            case 11:
                CoroutineSingletons coroutineSingletons12 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                Regex regex = OplusExSystemServiceRestore.UUID_DIR_REGEX;
                List list2 = (List) this.$it;
                String str12 = (String) obj5;
                str12.getClass();
                int i4 = ((MainViewModel) this.this$0).bootCount;
                list2.getClass();
                String str13 = new JSONObject().put("schema", 1).put("outcome", str12).put("bootCount", i4) + "\n";
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    try {
                        File file6 = new File((File) it.next(), "exsystemservice.postboot.ok");
                        if (!Files.isSymbolicLink(file6.toPath())) {
                            SimUpgrade simUpgrade3 = JobStore.Companion;
                            SimUpgrade.atomic(file6, str13);
                        }
                    } catch (Throwable th14) {
                        ResultKt.createFailure(th14);
                    }
                }
                return unit;
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                CoroutineSingletons coroutineSingletons13 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                MainViewModel mainViewModel7 = (MainViewModel) this.this$0;
                return mainViewModel7.clearSupersededOemDownloadState((File) this.$it, mainViewModel7.getProfile(), (DownloadState) obj5);
            case 13:
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) obj5;
                CoroutineSingletons coroutineSingletons14 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                Triple triple = (Triple) this.$it;
                UeCatalog.Accepted accepted = (UeCatalog.Accepted) triple.first;
                List list3 = (List) triple.second;
                List list4 = (List) triple.third;
                MainViewModel mainViewModel8 = (MainViewModel) this.this$0;
                ReversibleFlowSession reversibleFlowSession3 = mainViewModel8.reversibleFlowSession;
                mainViewModel8.ueRuntime$delegate.setValue(accepted);
                mainViewModel8.ueLiteRuntimes = list3;
                if (mainViewModel8.ueEnvelope && !mainViewModel8.getUeCatalogLive() && (obj4 = ref$ObjectRef.element) != null) {
                    UiText uiTextText = UiTextKt.text(MainViewModelKt.runtimeCatalogErrorRes((Throwable) obj4), new Object[0]);
                    Object obj7 = ref$ObjectRef.element;
                    obj7.getClass();
                    String simpleName = obj7.getClass().getSimpleName();
                    List list5 = ErrorReport.files;
                    Object obj8 = ref$ObjectRef.element;
                    obj8.getClass();
                    String message2 = ((Throwable) obj8).getMessage();
                    mainViewModel8.catalogError$delegate.setValue(UiText.copy$default(uiTextText, 0, null, ErrorCode$EnumUnboxingLocalUtility.m("Runtime lite update: ", simpleName, " ", StringsKt.take(PSKKeyManager.MAX_KEY_LENGTH_BYTES, ErrorReport.redact$app(message2 != null ? message2 : ""))), null, 11));
                }
                mainViewModel8.profiles$delegate.setValue(list4);
                mainViewModel8.preloadUpgradeChecked = false;
                if (mainViewModel8.getJob() == null) {
                    if (!mainViewModel8.ue || mainViewModel8.explicitProfileChoice) {
                        Iterator it2 = list4.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                obj2 = null;
                                break;
                            }
                            Object next = it2.next();
                            if (Intrinsics.areEqual(((RomProfile) next).id, mainViewModel8.getProfile().id)) {
                                obj2 = next;
                                break;
                            }
                        }
                        RomProfile romProfile2 = (RomProfile) obj2;
                        if (romProfile2 != null) {
                            String str14 = romProfile2.hash;
                            if (!Intrinsics.areEqual(str14, mainViewModel8.getProfile().hash) && mainViewModel8.getScreen() == Screen.Home) {
                                mainViewModel8.selectProfile(romProfile2, false);
                            } else if (Intrinsics.areEqual(str14, mainViewModel8.getProfile().hash)) {
                                mainViewModel8.setProfile(romProfile2);
                            }
                        }
                    } else {
                        List availableProfiles = mainViewModel8.getAvailableProfiles();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj9 : availableProfiles) {
                            if (ResultKt.matchesUe((RomProfile) obj9, mainViewModel8.getInfo(), mainViewModel8.getUeKernelRoots(), mainViewModel8.getVivoLiveFullRoot(), true)) {
                                arrayList.add(obj9);
                            }
                        }
                        RomProfile romProfileUeDefaultProfile = Trace.ueDefaultProfile(arrayList, mainViewModel8.getInfo(), mainViewModel8.getKeepRefusal(), reversibleFlowSession3.getRfAppliedRev(), reversibleFlowSession3.getHasRfOriginRecord());
                        if (romProfileUeDefaultProfile == null) {
                            Iterator it3 = list4.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    obj3 = null;
                                    break;
                                }
                                Object next2 = it3.next();
                                if (Intrinsics.areEqual(((RomProfile) next2).id, mainViewModel8.getProfile().id)) {
                                    obj3 = next2;
                                    break;
                                }
                            }
                            romProfileUeDefaultProfile = (RomProfile) obj3;
                        }
                        if (romProfileUeDefaultProfile != null) {
                            String str15 = romProfileUeDefaultProfile.id;
                            if (!(Intrinsics.areEqual(str15, mainViewModel8.getProfile().id) && Intrinsics.areEqual(romProfileUeDefaultProfile.hash, mainViewModel8.getProfile().hash)) && mainViewModel8.getScreen() == Screen.Home) {
                                mainViewModel8.selectProfile(romProfileUeDefaultProfile, false);
                            } else if (Intrinsics.areEqual(str15, mainViewModel8.getProfile().id)) {
                                mainViewModel8.setProfile(romProfileUeDefaultProfile);
                            }
                        }
                    }
                } else if (!mainViewModel8.currentSessionView$app().workerBlocked && !mainViewModel8.getRootBusy() && !mainViewModel8.getPendingWorker()) {
                    File job = mainViewModel8.getJob();
                    if (job == null) {
                        Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
                        return null;
                    }
                    mainViewModel8.refreshPinnedUeRoot(mainViewModel8.getProfile(), job);
                }
                mainViewModel8.enforceCnCameraRollbackOnlyMode();
                return unit;
            case 14:
                CoroutineSingletons coroutineSingletons15 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                try {
                    objCreateFailure3 = ((MainViewModel) this.this$0).getServiceClient().ticketStatus((SupportTicket) obj5);
                    break;
                } catch (Throwable th15) {
                    objCreateFailure3 = ResultKt.createFailure(th15);
                }
                return Result.m690boximpl(objCreateFailure3);
            case 15:
                CoroutineSingletons coroutineSingletons16 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                MainViewModel mainViewModel9 = (MainViewModel) this.this$0;
                RuntimeStore runtimeStore = mainViewModel9.getRuntimeStore();
                File file7 = (File) this.$it;
                RomProfile romProfile3 = (RomProfile) ((Ref$ObjectRef) obj5).element;
                MainViewModel$$ExternalSyntheticLambda8 mainViewModel$$ExternalSyntheticLambda8 = new MainViewModel$$ExternalSyntheticLambda8((byte) 18);
                mainViewModel$$ExternalSyntheticLambda8.f$0 = mainViewModel9;
                VarHandle.storeStoreFence();
                return RuntimeStore.refreshSessionHelper$default(runtimeStore, file7, romProfile3, mainViewModel$$ExternalSyntheticLambda8, null, false, 16);
            case 16:
                CoroutineSingletons coroutineSingletons17 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                ServiceClient serviceClient2 = ((MainViewModel) this.this$0).getServiceClient();
                SupportTicket supportTicket = (SupportTicket) this.$it;
                String str16 = (String) obj5;
                serviceClient2.getClass();
                str16.getClass();
                if (!StringsKt__StringsJVMKt.startsWith(BuildConfig.SERVICE_URL, "https://", false)) {
                    UiTextKt.failText(R.string.error_server_config, new Object[0]);
                    throw null;
                }
                String str17 = StringsKt.trimEnd(BuildConfig.SERVICE_URL, '/') + "/api/cmt/reports/" + supportTicket.id + "/reply";
                String string5 = new JSONObject().put("message", StringsKt.take(1000, StringsKt.trim(str16).toString())).toString();
                string5.getClass();
                Charset charset = Charsets.UTF_8;
                byte[] bytes2 = string5.getBytes(charset);
                bytes2.getClass();
                HttpResponse httpResponseExecute = serviceClient2.transportFor(str17).execute(new HttpRequest(str17, "POST", MapsKt__MapsKt.mapOf(new Pair("Content-Type", "application/json"), new Pair("X-CMT-Ticket", supportTicket.token)), bytes2, 15000, 15000, 1152));
                try {
                    boolean zIsSuccessful = httpResponseExecute.isSuccessful();
                    Long retryAfterMs$default = !zIsSuccessful ? PayloadDelivery.parseRetryAfterMs$default(httpResponseExecute.header("Retry-After")) : null;
                    byte[] boundedBytes = PayloadDelivery.readBoundedBytes(httpResponseExecute, 131072, !zIsSuccessful, ServiceClient$postOnce$2$bytes$1.INSTANCE$5);
                    if (boundedBytes == null) {
                        UiTextKt.failText(R.string.error_server_empty, new Object[0]);
                        throw null;
                    }
                    JSONObject jSONObject2 = new JSONObject(new String(boundedBytes, charset));
                    if (zIsSuccessful) {
                        List list6 = TicketStatus.STATES;
                        TicketStatus ticketStatusM674parse = PayloadDelivery.m674parse(jSONObject2);
                        httpResponseExecute.close();
                        return ticketStatusM674parse;
                    }
                    String strOptString = jSONObject2.optString("error", "REPORT_INVALID");
                    strOptString.getClass();
                    ServiceFailure serviceFailure = new ServiceFailure(strOptString);
                    serviceFailure.code = strOptString;
                    serviceFailure.retryAfterMs = retryAfterMs$default;
                    VarHandle.storeStoreFence();
                    throw serviceFailure;
                } catch (Throwable th16) {
                    try {
                        throw th16;
                    } catch (Throwable th17) {
                        ResultKt.closeFinally(httpResponseExecute, th16);
                        throw th17;
                    }
                }
            case 17:
                CoroutineSingletons coroutineSingletons18 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                DebugSessionHandle debugSessionHandle = (DebugSessionHandle) this.$it;
                String str18 = ((MainViewModel) this.this$0).getRuntimeStore().installationHash;
                String str19 = (String) obj5;
                debugSessionHandle.getClass();
                str18.getClass();
                str19.getClass();
                String strTake = StringsKt.take(1000, StringsKt.trim(str19).toString());
                if (strTake.length() != 0) {
                    String strTrimEnd = StringsKt.trimEnd(BuildConfig.SERVICE_URL, '/');
                    if (StringsKt__StringsJVMKt.startsWith(strTrimEnd, "https://", false)) {
                        String strM = ErrorCode$EnumUnboxingLocalUtility.m(strTrimEnd, "/api/cmt/debug-sessions/", debugSessionHandle.id, "/reply");
                        String string6 = new JSONObject().put("installationHash", str18).put("message", strTake).toString();
                        string6.getClass();
                        Charset charset2 = Charsets.UTF_8;
                        byte[] bytes3 = string6.getBytes(charset2);
                        bytes3.getClass();
                        try {
                            OkHttpTransportAdapter okHttpTransportAdapter = CmtHttpTransport.sharedOkHttp;
                            HttpResponse httpResponseExecute2 = CmtHttpTransport.resolveForUrl$app(strM).execute(new HttpRequest(strM, "POST", MapsKt__MapsKt.mapOf(new Pair("Content-Type", "application/json"), new Pair("X-CMT-Debug-Token", debugSessionHandle.resumeToken)), bytes3, 15000, 20000, 1152));
                            try {
                                if (httpResponseExecute2.isSuccessful()) {
                                    byte[] boundedBytes$default = PayloadDelivery.readBoundedBytes$default(httpResponseExecute2, 131072, null, 6);
                                    if (boundedBytes$default == null) {
                                        httpResponseExecute2.close();
                                    } else {
                                        debugSessionViewM672parse = PayloadDelivery.m672parse(new JSONObject(new String(boundedBytes$default, charset2)));
                                    }
                                } else {
                                    httpResponseExecute2.drainAndClose();
                                    debugSessionViewM672parse = null;
                                }
                                httpResponseExecute2.close();
                                return debugSessionViewM672parse;
                            } catch (Throwable th18) {
                                try {
                                    throw th18;
                                } catch (Throwable th19) {
                                    ResultKt.closeFinally(httpResponseExecute2, th18);
                                    throw th19;
                                }
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
                return null;
            case 18:
                SupportTicket supportTicket2 = (SupportTicket) this.$it;
                CoroutineSingletons coroutineSingletons19 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                MainViewModel mainViewModel10 = (MainViewModel) this.this$0;
                if (mainViewModel10.getDebugSession() == null) {
                    mainViewModel10.setTicket(supportTicket2);
                    TicketStatus ticketStatusReceived = (TicketStatus) obj5;
                    if (ticketStatusReceived == null) {
                        List list7 = TicketStatus.STATES;
                        ticketStatusReceived = PayloadDelivery.received(System.currentTimeMillis());
                    }
                    mainViewModel10.setTicketStatus(ticketStatusReceived);
                    mainViewModel10.uiPrefs.edit().putString("ticket", supportTicket2.toJson()).apply();
                }
                return unit;
            case 19:
                CoroutineSingletons coroutineSingletons20 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                try {
                    objCreateFailure4 = Boolean.valueOf(SimUpgrade.releasePayload((File) this.$it, false));
                    break;
                } catch (Throwable th20) {
                    objCreateFailure4 = ResultKt.createFailure(th20);
                }
                Ref$ObjectRef ref$ObjectRef2 = (Ref$ObjectRef) obj5;
                Throwable thM691exceptionOrNullimpl = Result.m691exceptionOrNullimpl(objCreateFailure4);
                if (thM691exceptionOrNullimpl != null) {
                    ref$ObjectRef2.element = "ENGINE_PAYLOAD_CLEANUP_PENDING: ".concat(thM691exceptionOrNullimpl.getClass().getSimpleName());
                }
                return Result.m690boximpl(objCreateFailure4);
            case 20:
                CoroutineSingletons coroutineSingletons21 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                WorkflowState workflowState = (WorkflowState) this.this$0;
                if (!workflowState.getNeedsPairing() || workflowState.connectionReady) {
                    ((MutableState) this.$it).setValue(Boolean.TRUE);
                }
                if (workflowState.getConnectPort() != null) {
                    ((MutableState) obj5).setValue(workflowState.getConnectPort());
                }
                return unit;
            case 21:
                CoroutineSingletons coroutineSingletons22 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                MutableState mutableState = (MutableState) obj5;
                if (((Boolean) mutableState.getValue()).booleanValue() && ((ticketCardState = (TicketCardState) this.this$0) == null || !ticketCardState.replying)) {
                    String str20 = ticketCardState != null ? ticketCardState.replyError : null;
                    if (str20 == null || StringsKt.isBlank(str20)) {
                        ((Function1) this.$it).invoke("");
                    }
                    mutableState.setValue(Boolean.FALSE);
                }
                return unit;
            default:
                CoroutineSingletons coroutineSingletons23 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                Journey journey = (Journey) this.this$0;
                int iOrdinal = journey.ordinal();
                MutableState mutableState2 = (MutableState) obj5;
                TextStyle textStyle = WorkflowUiKt.Tabular;
                if (iOrdinal > ((Journey) mutableState2.getValue()).ordinal()) {
                    ((HapticFeedback) this.$it).mo417performHapticFeedbackCdsT49E(26);
                }
                mutableState2.setValue(journey);
                return unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainViewModel$bridge$16$1(Object obj, MainViewModel mainViewModel, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$it = obj;
        this.this$0 = mainViewModel;
        this.$nextReady = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainViewModel$bridge$16$1(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.this$0 = obj;
        this.$it = obj2;
        this.$nextReady = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainViewModel$bridge$16$1(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$it = obj;
        this.$nextReady = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainViewModel$bridge$16$1(MainViewModel mainViewModel, Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.this$0 = mainViewModel;
        this.$nextReady = obj;
    }
}
