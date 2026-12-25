package com.xuannguyen.cmtoppo.core;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.MutatorMutex$mutate$2;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.TargetBasedAnimation;
import androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$5$1;
import androidx.compose.material3.SheetState;
import androidx.compose.material3.SheetState$$ExternalSyntheticLambda0;
import androidx.compose.material3.SheetValue;
import androidx.compose.material3.ThumbNode;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.AppLocalePolicy;
import com.xuannguyen.cmtoppo.MainViewModel$createFlashLaunchCoordinator$2;
import com.xuannguyen.cmtoppo.UiTextKt;
import com.xuannguyen.cmtoppo.service.HttpRequest;
import com.xuannguyen.cmtoppo.service.HttpResponse;
import com.xuannguyen.cmtoppo.service.PayloadDelivery;
import com.xuannguyen.cmtoppo.service.RuntimeCatalogFetch;
import com.xuannguyen.cmtoppo.service.ServiceClient;
import com.xuannguyen.cmtoppo.service.ServiceClient$postOnce$2$bytes$1;
import com.xuannguyen.cmtoppo.service.ServiceFailure;
import com.xuannguyen.cmtoppo.service.TransientHttpException;
import com.xuannguyen.cmtoppo.ui.UiAction;
import com.xuannguyen.cmtoppo.ui.WorkflowState;
import java.io.File;
import java.io.InputStream;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.StandaloneCoroutine;
import okhttp3.Dispatcher;
import org.conscrypt.ct.CTConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class JobStore$$ExternalSyntheticLambda11 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ Object f$3;

    public /* synthetic */ JobStore$$ExternalSyntheticLambda11(UeReleaseGroup ueReleaseGroup, Function1 function1, WorkflowState workflowState, Function1 function2) {
        this.$r8$classId = (byte) 8;
        this.f$0 = ueReleaseGroup;
        this.f$1 = function1;
        this.f$2 = workflowState;
        this.f$3 = function2;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0357  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Throwable {
        String strDeviceBinding;
        RuntimeCatalogFetch runtimeCatalogFetch;
        byte b = this.$r8$classId;
        byte b2 = 2;
        Continuation continuation = null;
        byte b3 = 1;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                DpKt.prepare((InputStream) this.f$0, ((JobStore) this.f$1).profile, (File) this.f$2, (Function0) this.f$3);
                return unit;
            case 1:
                Float f = (Float) this.f$0;
                InfiniteTransition.TransitionAnimationState transitionAnimationState = (InfiniteTransition.TransitionAnimationState) this.f$1;
                Float f2 = (Float) this.f$2;
                InfiniteRepeatableSpec infiniteRepeatableSpec = (InfiniteRepeatableSpec) this.f$3;
                if (!f.equals(transitionAnimationState.initialValue) || !f2.equals(transitionAnimationState.targetValue)) {
                    transitionAnimationState.initialValue = f;
                    transitionAnimationState.targetValue = f2;
                    transitionAnimationState.animation = new TargetBasedAnimation(infiniteRepeatableSpec, transitionAnimationState.typeConverter, f, f2, null);
                    transitionAnimationState.this$0.refreshChildNeeded$delegate.setValue(Boolean.TRUE);
                    transitionAnimationState.isFinished = false;
                    transitionAnimationState.startOnTheNextFrame = true;
                }
                return unit;
            case 2:
                SheetState sheetState = (SheetState) this.f$0;
                SpringSpec springSpec = (SpringSpec) this.f$1;
                SpringSpec springSpec2 = (SpringSpec) this.f$2;
                SpringSpec springSpec3 = (SpringSpec) this.f$3;
                sheetState.showMotionSpec = springSpec;
                sheetState.hideMotionSpec = springSpec2;
                sheetState.anchoredDraggableMotionSpec = springSpec3;
                return unit;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                SheetState sheetState2 = (SheetState) this.f$0;
                CoroutineScope coroutineScope = (CoroutineScope) this.f$1;
                Animatable animatable = (Animatable) this.f$2;
                Function0 function0 = (Function0) this.f$3;
                if (((SheetValue) sheetState2.anchoredDraggableState.currentValue$delegate.getValue()) == SheetValue.Expanded) {
                    if (sheetState2.anchoredDraggableState.getAnchors().anchors.containsKey(SheetValue.PartiallyExpanded)) {
                        DelayKt.launch$default(coroutineScope, null, new ThumbNode.AnonymousClass1(animatable, continuation, (byte) 10), 3);
                        DelayKt.launch$default(coroutineScope, null, new ModalBottomSheetKt$ModalBottomSheet$5$1(sheetState2, continuation, b3), 3);
                    } else {
                        StandaloneCoroutine standaloneCoroutineLaunch$default = DelayKt.launch$default(coroutineScope, null, new ModalBottomSheetKt$ModalBottomSheet$5$1(sheetState2, continuation, b2), 3);
                        SheetState$$ExternalSyntheticLambda0 sheetState$$ExternalSyntheticLambda0 = new SheetState$$ExternalSyntheticLambda0((byte) 3);
                        sheetState$$ExternalSyntheticLambda0.f$0 = function0;
                        VarHandle.storeStoreFence();
                        standaloneCoroutineLaunch$default.invokeOnCompletion(sheetState$$ExternalSyntheticLambda0);
                    }
                } else {
                    StandaloneCoroutine standaloneCoroutineLaunch$default2 = DelayKt.launch$default(coroutineScope, null, new ModalBottomSheetKt$ModalBottomSheet$5$1(sheetState2, continuation, b2), 3);
                    SheetState$$ExternalSyntheticLambda0 sheetState$$ExternalSyntheticLambda1 = new SheetState$$ExternalSyntheticLambda0((byte) 3);
                    sheetState$$ExternalSyntheticLambda1.f$0 = function0;
                    VarHandle.storeStoreFence();
                    standaloneCoroutineLaunch$default2.invokeOnCompletion(sheetState$$ExternalSyntheticLambda1);
                }
                return unit;
            case 4:
                File file = (File) this.f$2;
                FlashLaunchCoordinator flashLaunchCoordinator = (FlashLaunchCoordinator) this.f$0;
                RomProfile romProfile = (RomProfile) this.f$1;
                Dispatcher dispatcher = (Dispatcher) this.f$3;
                VivoNvBackup vivoNvBackup = VivoNvBackup.INSTANCE;
                VivoSessionLicenseProof sessionLicenseProof = VivoNvBackup.readSessionLicenseProof(file);
                MainViewModel$createFlashLaunchCoordinator$2 mainViewModel$createFlashLaunchCoordinator$2 = flashLaunchCoordinator.vault;
                FlashLaunchCoordinator flashLaunchCoordinator2 = (FlashLaunchCoordinator) dispatcher.runningSyncCalls;
                try {
                    IShellBridge iShellBridge = (IShellBridge) dispatcher.readyAsyncCalls;
                    iShellBridge.getClass();
                    strDeviceBinding = iShellBridge.deviceBinding();
                    break;
                } catch (Throwable th) {
                    if (!FlashLaunchCoordinator.isDeadObjectFailure(th)) {
                        throw th;
                    }
                    String str = (String) dispatcher.runningAsyncCalls;
                    flashLaunchCoordinator2.observer.onLog("SHELL_BRIDGE_DEAD_OBJECT_RETRY phase=".concat(str));
                    IShellBridge iShellBridge2 = (IShellBridge) DelayKt.runBlocking(EmptyCoroutineContext.INSTANCE, new MutatorMutex$mutate$2(flashLaunchCoordinator2, str, dispatcher, null, (byte) 2));
                    dispatcher.readyAsyncCalls = iShellBridge2;
                    iShellBridge2.getClass();
                    strDeviceBinding = iShellBridge2.deviceBinding();
                }
                strDeviceBinding.getClass();
                VivoNvBackupLookup vivoNvBackupLookupFetchVivoNvBackup = mainViewModel$createFlashLaunchCoordinator$2.fetchVivoNvBackup(file, romProfile, strDeviceBinding, sessionLicenseProof);
                flashLaunchCoordinator.observer.onLog("VIVO_NV_BACKUP_LOOKUP found=" + (vivoNvBackupLookupFetchVivoNvBackup instanceof VivoNvBackupLookup.Found));
                return vivoNvBackupLookupFetchVivoNvBackup;
            case 5:
                ServiceClient serviceClient = (ServiceClient) this.f$0;
                String str2 = (String) this.f$1;
                Map map = (Map) this.f$2;
                String str3 = (String) this.f$3;
                HttpResponse httpResponseExecute = serviceClient.transportFor(str2).execute(new HttpRequest(str2, "GET", map, null, 15000, 45000, 1176));
                try {
                    int code = httpResponseExecute.getCode();
                    if (code == 304) {
                        httpResponseExecute.drainAndClose();
                        String strHeader = httpResponseExecute.header("ETag");
                        if (strHeader != null) {
                            str3 = strHeader;
                        }
                        runtimeCatalogFetch = new RuntimeCatalogFetch(null, str3, true);
                        httpResponseExecute.close();
                    } else {
                        if (code == 429 || code == 502 || code == 503 || code == 504 || (520 <= code && code < 531)) {
                            Long retryAfterMs$default = PayloadDelivery.parseRetryAfterMs$default(httpResponseExecute.header("Retry-After"));
                            httpResponseExecute.drainAndClose();
                            TransientHttpException transientHttpException = new TransientHttpException("Runtime catalog HTTP " + code);
                            transientHttpException.retryAfterMs = retryAfterMs$default;
                            VarHandle.storeStoreFence();
                            throw transientHttpException;
                        }
                        if (200 > code || code >= 300) {
                            httpResponseExecute.drainAndClose();
                            throw new IllegalStateException(("Runtime catalog HTTP " + code).toString());
                        }
                        byte[] boundedBytes$default = PayloadDelivery.readBoundedBytes$default(httpResponseExecute, 33554432, ServiceClient$postOnce$2$bytes$1.INSTANCE$6, 2);
                        if (boundedBytes$default == null) {
                            throw new IllegalStateException("Empty runtime catalog response");
                        }
                        runtimeCatalogFetch = new RuntimeCatalogFetch(new String(boundedBytes$default, Charsets.UTF_8), httpResponseExecute.header("ETag"), false);
                        httpResponseExecute.close();
                    }
                    return runtimeCatalogFetch;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        ResultKt.closeFinally(httpResponseExecute, th2);
                        throw th3;
                    }
                }
            case 6:
                ServiceClient serviceClient2 = (ServiceClient) this.f$0;
                String str4 = (String) this.f$1;
                Map map2 = (Map) this.f$2;
                RuntimePolicy runtimePolicy = (RuntimePolicy) this.f$3;
                HttpResponse httpResponseExecute2 = serviceClient2.transportFor(str4).execute(new HttpRequest(str4, "GET", map2, null, runtimePolicy != null ? runtimePolicy.apiConnectMs : 15000, runtimePolicy != null ? runtimePolicy.apiReadMs : 30000, 1176));
                try {
                    int code2 = httpResponseExecute2.getCode();
                    boolean zIsSuccessful = httpResponseExecute2.isSuccessful();
                    if (code2 == 429 || code2 == 502 || code2 == 503 || code2 == 504 || (520 <= code2 && code2 < 531)) {
                        Long retryAfterMs$default2 = PayloadDelivery.parseRetryAfterMs$default(httpResponseExecute2.header("Retry-After"));
                        httpResponseExecute2.drainAndClose();
                        TransientHttpException transientHttpException2 = new TransientHttpException("Vivo backup HTTP " + code2);
                        transientHttpException2.retryAfterMs = retryAfterMs$default2;
                        VarHandle.storeStoreFence();
                        throw transientHttpException2;
                    }
                    byte[] boundedBytes = PayloadDelivery.readBoundedBytes(httpResponseExecute2, 6291456, !zIsSuccessful, ServiceClient$postOnce$2$bytes$1.INSTANCE$2);
                    if (boundedBytes == null) {
                        UiTextKt.failText(R.string.error_server_empty, new Object[0]);
                        throw null;
                    }
                    JSONObject jSONObject = new JSONObject(new String(boundedBytes, Charsets.UTF_8));
                    if (code2 == 404 || Intrinsics.areEqual(jSONObject.optString("error"), "VIVO_BACKUP_NOT_FOUND")) {
                        jSONObject = new JSONObject().put("ok", true).put("found", false);
                    } else if (!zIsSuccessful) {
                        String strOptString = jSONObject.optString("error", "VIVO_BACKUP_INVALID");
                        strOptString.getClass();
                        ServiceFailure serviceFailure = new ServiceFailure(strOptString);
                        serviceFailure.code = strOptString;
                        serviceFailure.retryAfterMs = null;
                        VarHandle.storeStoreFence();
                        throw serviceFailure;
                    }
                    httpResponseExecute2.close();
                    return jSONObject;
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        ResultKt.closeFinally(httpResponseExecute2, th4);
                        throw th5;
                    }
                }
            case 7:
                Function2 function2 = (Function2) this.f$0;
                MutableState mutableState = (MutableState) this.f$1;
                MutableState mutableState2 = (MutableState) this.f$2;
                MutableState mutableState3 = (MutableState) this.f$3;
                mutableState.setValue(Boolean.TRUE);
                function2.invoke(StringsKt.trim((String) mutableState2.getValue()).toString(), StringsKt.trim((String) mutableState3.getValue()).toString());
                mutableState3.setValue("");
                return unit;
            case 8:
                UeReleaseGroup ueReleaseGroup = (UeReleaseGroup) this.f$0;
                Function1 function1 = (Function1) this.f$1;
                WorkflowState workflowState = (WorkflowState) this.f$2;
                Function1 function3 = (Function1) this.f$3;
                RomProfile romProfile2 = ueReleaseGroup.wipeProfile;
                if (romProfile2 != null) {
                    function1.invoke(romProfile2);
                    if (romProfile2.optionalWipe && !workflowState.wipe) {
                        function3.invoke(Boolean.TRUE);
                    }
                }
                return unit;
            case 9:
                WorkflowState workflowState2 = (WorkflowState) this.f$0;
                Function0 function4 = (Function0) this.f$3;
                Function1 function5 = (Function1) this.f$1;
                Function1 function6 = (Function1) this.f$2;
                boolean z = workflowState2.connectionReady;
                UiAction.RunVivoGnssQuickFixReset runVivoGnssQuickFixReset = UiAction.RunVivoGnssQuickFixReset.INSTANCE;
                if (z) {
                    function6.invoke(runVivoGnssQuickFixReset);
                } else {
                    function4.invoke();
                    function5.invoke(runVivoGnssQuickFixReset);
                }
                return unit;
            case 10:
                ((Function3) this.f$0).invoke((String) ((MutableState) this.f$1).getValue(), (String) ((MutableState) this.f$2).getValue(), (String) ((MutableState) this.f$3).getValue());
                return unit;
            default:
                WorkflowState workflowState3 = (WorkflowState) this.f$0;
                Function1 function7 = (Function1) this.f$1;
                String str5 = (String) this.f$2;
                MutableState mutableState4 = (MutableState) this.f$3;
                if (!workflowState3.languageChangeAllowed || workflowState3.getRunning()) {
                    mutableState4.setValue(Boolean.TRUE);
                } else {
                    function7.invoke(AppLocalePolicy.primaryLanguageSubtag(str5).equals("vi") ? "en" : "vi");
                }
                return unit;
        }
    }

    public /* synthetic */ JobStore$$ExternalSyntheticLambda11(byte b) {
        this.$r8$classId = b;
    }
}
