package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationScope;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.ArcSplineKt;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.foundation.gestures.DefaultFlingBehavior;
import androidx.compose.foundation.gestures.MouseWheelScrollingLogic;
import androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2$reverseScope$1;
import androidx.compose.foundation.gestures.ScrollingLogic$nestedScrollScope$1;
import androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticLambda9;
import androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$lambda$22$0$$inlined$onDispose$1;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.platform.DelegatingSoftwareKeyboardController;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.platform.WeakCache;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.PlatformTextInputService;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TextInputService;
import androidx.compose.ui.text.input.TextInputSession;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.viewmodel.internal.CloseableCoroutineScope;
import com.xuannguyen.cmtoppo.MainViewModel;
import com.xuannguyen.cmtoppo.MainViewModel$jobReconciler$1;
import com.xuannguyen.cmtoppo.MainViewModel$sendVivoRfFollowUp$1$submitResp$1;
import com.xuannguyen.cmtoppo.core.FlashLaunchCoordinator;
import com.xuannguyen.cmtoppo.core.JobStore;
import com.xuannguyen.cmtoppo.core.ShellBridge$$ExternalSyntheticLambda18;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.SimUpgrade;
import com.xuannguyen.cmtoppo.core.VivoNvBackup;
import com.xuannguyen.cmtoppo.core.VivoRfAiUiUpdate;
import com.xuannguyen.cmtoppo.core.VivoRfLaunchSpec;
import com.xuannguyen.cmtoppo.core.VivoSessionLicenseProof;
import com.xuannguyen.cmtoppo.service.NetworkRetryBudget;
import com.xuannguyen.cmtoppo.service.NetworkWaitOutcome;
import com.xuannguyen.cmtoppo.service.ServiceClient;
import com.xuannguyen.cmtoppo.service.ServiceClient$post$1;
import com.xuannguyen.cmtoppo.service.ServiceOffer;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.ConnectionPool;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.conscrypt.ct.CTConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda28 implements Function1 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ Object f$4;
    public /* synthetic */ Object f$5;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda28(VivoRfLaunchSpec vivoRfLaunchSpec, FlashLaunchCoordinator flashLaunchCoordinator, String str, File file) {
        this.$r8$classId = (byte) 6;
        this.f$1 = vivoRfLaunchSpec;
        this.f$2 = flashLaunchCoordinator;
        this.f$5 = str;
        this.f$4 = file;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x025e  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Throwable {
        ServiceOffer serviceOffer;
        Object objCreateFailure;
        Object objCreateFailure2;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                PaymentStepSlice paymentStepSlice = (PaymentStepSlice) this.f$1;
                Function1 function1 = (Function1) this.f$2;
                WorkflowState workflowState = (WorkflowState) this.f$4;
                Function1 function2 = (Function1) this.f$5;
                int iIntValue = ((Integer) obj).intValue();
                function1.invoke(new JourneyEvent.SelectActivationTab(false, iIntValue));
                if (iIntValue == 1 && StringsKt.isBlank(paymentStepSlice.requestId) && paymentStepSlice.canRequest && !paymentStepSlice.renewable && !workflowState.getActivationForegroundBusy() && !workflowState.getRunning() && workflowState.connectionReady && workflowState.packageReady && workflowState.supported && ((!workflowState.profile.getSimUpgrade() || workflowState.getSimLockAllowsUpgrade()) && ((serviceOffer = workflowState.offer) == null || serviceOffer.requestAvailable))) {
                    function2.invoke(UiAction.SendRequest.INSTANCE);
                }
                return unit;
            case 1:
                Animatable animatable = (Animatable) this.f$1;
                AnimationState animationState = (AnimationState) this.f$5;
                Function1 function3 = (Function1) this.f$2;
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) this.f$4;
                AnimationScope animationScope = (AnimationScope) obj;
                ArcSplineKt.updateState(animationScope, animatable.internalState);
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = animationScope.value$delegate;
                Object objClampToBounds = animatable.clampToBounds(parcelableSnapshotMutableState.getValue());
                if (!Intrinsics.areEqual(objClampToBounds, parcelableSnapshotMutableState.getValue())) {
                    animatable.internalState.value$delegate.setValue(objClampToBounds);
                    animationState.value$delegate.setValue(objClampToBounds);
                    if (function3 != null) {
                        function3.invoke(animatable);
                    }
                    animationScope.isRunning$delegate.setValue(Boolean.FALSE);
                    animationScope.onCancel.invoke();
                    ref$BooleanRef.element = true;
                } else if (function3 != null) {
                    function3.invoke(animatable);
                }
                return unit;
            case 2:
                MutableState mutableState = (MutableState) this.f$1;
                InfiniteTransition infiniteTransition = (InfiniteTransition) this.f$2;
                Ref$FloatRef ref$FloatRef = (Ref$FloatRef) this.f$5;
                CoroutineScope coroutineScope = (CoroutineScope) this.f$4;
                long jLongValue = ((Long) obj).longValue();
                State state = (State) mutableState.getValue();
                long jLongValue2 = state != null ? ((Number) state.getValue()).longValue() : jLongValue;
                long j = infiniteTransition.startTimeNanos;
                MutableVector mutableVector = infiniteTransition._animations;
                if (j == Long.MIN_VALUE || ref$FloatRef.element != ArcSplineKt.getDurationScale(coroutineScope.getCoroutineContext())) {
                    infiniteTransition.startTimeNanos = jLongValue;
                    Object[] objArr = mutableVector.content;
                    int i = mutableVector.size;
                    for (int i2 = 0; i2 < i; i2++) {
                        ((InfiniteTransition.TransitionAnimationState) objArr[i2]).startOnTheNextFrame = true;
                    }
                    ref$FloatRef.element = ArcSplineKt.getDurationScale(coroutineScope.getCoroutineContext());
                }
                float f = ref$FloatRef.element;
                if (f == 0.0f) {
                    Object[] objArr2 = mutableVector.content;
                    int i3 = mutableVector.size;
                    for (int i4 = 0; i4 < i3; i4++) {
                        InfiniteTransition.TransitionAnimationState transitionAnimationState = (InfiniteTransition.TransitionAnimationState) objArr2[i4];
                        transitionAnimationState.value$delegate.setValue(transitionAnimationState.animation.mutableTargetValue);
                        transitionAnimationState.startOnTheNextFrame = true;
                    }
                } else {
                    long j2 = (long) ((jLongValue2 - infiniteTransition.startTimeNanos) / f);
                    Object[] objArr3 = mutableVector.content;
                    int i5 = mutableVector.size;
                    boolean z = true;
                    for (int i6 = 0; i6 < i5; i6++) {
                        InfiniteTransition.TransitionAnimationState transitionAnimationState2 = (InfiniteTransition.TransitionAnimationState) objArr3[i6];
                        boolean zIsFinishedFromNanos = transitionAnimationState2.isFinished;
                        if (!zIsFinishedFromNanos) {
                            transitionAnimationState2.this$0.refreshChildNeeded$delegate.setValue(Boolean.FALSE);
                            if (transitionAnimationState2.startOnTheNextFrame) {
                                transitionAnimationState2.startOnTheNextFrame = false;
                                transitionAnimationState2.playTimeNanosOffset = j2;
                            }
                            long j3 = j2 - transitionAnimationState2.playTimeNanosOffset;
                            transitionAnimationState2.value$delegate.setValue(transitionAnimationState2.animation.getValueFromNanos(j3));
                            zIsFinishedFromNanos = transitionAnimationState2.animation.isFinishedFromNanos(j3);
                            transitionAnimationState2.isFinished = zIsFinishedFromNanos;
                        }
                        if (!zIsFinishedFromNanos) {
                            z = false;
                        }
                    }
                    infiniteTransition.isRunning$delegate.setValue(Boolean.valueOf(!z));
                }
                return unit;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                Ref$FloatRef ref$FloatRef2 = (Ref$FloatRef) this.f$1;
                ScrollingLogic$doFlingAnimation$2$reverseScope$1 scrollingLogic$doFlingAnimation$2$reverseScope$1 = (ScrollingLogic$doFlingAnimation$2$reverseScope$1) this.f$2;
                Ref$FloatRef ref$FloatRef3 = (Ref$FloatRef) this.f$5;
                DefaultFlingBehavior defaultFlingBehavior = (DefaultFlingBehavior) this.f$4;
                AnimationScope animationScope2 = (AnimationScope) obj;
                float fFloatValue = ((Number) animationScope2.value$delegate.getValue()).floatValue() - ref$FloatRef2.element;
                float fScrollBy = scrollingLogic$doFlingAnimation$2$reverseScope$1.scrollBy(fFloatValue);
                ref$FloatRef2.element = ((Number) animationScope2.value$delegate.getValue()).floatValue();
                ref$FloatRef3.element = ((Number) animationScope2.typeConverter.convertFromVector.invoke(animationScope2.velocityVector)).floatValue();
                if (Math.abs(fFloatValue - fScrollBy) > 0.5f) {
                    animationScope2.isRunning$delegate.setValue(Boolean.FALSE);
                    animationScope2.onCancel.invoke();
                }
                defaultFlingBehavior.getClass();
                return unit;
            case 4:
                Ref$FloatRef ref$FloatRef4 = (Ref$FloatRef) this.f$1;
                MouseWheelScrollingLogic mouseWheelScrollingLogic = (MouseWheelScrollingLogic) this.f$2;
                ScrollingLogic$nestedScrollScope$1 scrollingLogic$nestedScrollScope$1 = (ScrollingLogic$nestedScrollScope$1) this.f$5;
                WorkflowUiKt$$ExternalSyntheticLambda98 workflowUiKt$$ExternalSyntheticLambda98 = (WorkflowUiKt$$ExternalSyntheticLambda98) this.f$4;
                AnimationScope animationScope3 = (AnimationScope) obj;
                ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = animationScope3.value$delegate;
                Function0 function0 = animationScope3.onCancel;
                ParcelableSnapshotMutableState parcelableSnapshotMutableState3 = animationScope3.isRunning$delegate;
                float fFloatValue2 = ((Number) parcelableSnapshotMutableState2.getValue()).floatValue() - ref$FloatRef4.element;
                if (SizeKt.isLowScrollingDelta(fFloatValue2)) {
                    if (((Boolean) workflowUiKt$$ExternalSyntheticLambda98.invoke(Float.valueOf(ref$FloatRef4.element))).booleanValue()) {
                        parcelableSnapshotMutableState3.setValue(Boolean.FALSE);
                        function0.invoke();
                    }
                } else if (SizeKt.isLowScrollingDelta(fFloatValue2 - mouseWheelScrollingLogic.dispatchMouseWheelScroll(scrollingLogic$nestedScrollScope$1, fFloatValue2))) {
                    ref$FloatRef4.element += fFloatValue2;
                    if (((Boolean) workflowUiKt$$ExternalSyntheticLambda98.invoke(Float.valueOf(ref$FloatRef4.element))).booleanValue()) {
                        parcelableSnapshotMutableState3.setValue(Boolean.FALSE);
                        function0.invoke();
                    }
                } else {
                    parcelableSnapshotMutableState3.setValue(Boolean.FALSE);
                    function0.invoke();
                }
                return unit;
            case 5:
                LegacyTextFieldState legacyTextFieldState = (LegacyTextFieldState) this.f$1;
                TextInputService textInputService = (TextInputService) this.f$2;
                TextFieldValue textFieldValue = (TextFieldValue) this.f$5;
                ImeOptions imeOptions = (ImeOptions) this.f$4;
                if (legacyTextFieldState.getHasFocus()) {
                    WeakCache weakCache = legacyTextFieldState.processor;
                    CoreTextFieldKt$$ExternalSyntheticLambda9 coreTextFieldKt$$ExternalSyntheticLambda9 = legacyTextFieldState.onValueChange;
                    CoreTextFieldKt$$ExternalSyntheticLambda9 coreTextFieldKt$$ExternalSyntheticLambda10 = legacyTextFieldState.onImeActionPerformed;
                    Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                    ShellBridge$$ExternalSyntheticLambda18 shellBridge$$ExternalSyntheticLambda18 = new ShellBridge$$ExternalSyntheticLambda18((byte) 5);
                    shellBridge$$ExternalSyntheticLambda18.f$0 = weakCache;
                    shellBridge$$ExternalSyntheticLambda18.f$1 = coreTextFieldKt$$ExternalSyntheticLambda9;
                    shellBridge$$ExternalSyntheticLambda18.f$2 = ref$ObjectRef;
                    VarHandle.storeStoreFence();
                    PlatformTextInputService platformTextInputService = textInputService.platformTextInputService;
                    platformTextInputService.startInput(textFieldValue, imeOptions, shellBridge$$ExternalSyntheticLambda18, coreTextFieldKt$$ExternalSyntheticLambda10);
                    TextInputSession textInputSession = new TextInputSession(textInputService, platformTextInputService);
                    textInputService._currentInputSession.set(textInputSession);
                    ref$ObjectRef.element = textInputSession;
                    legacyTextFieldState.inputSession = textInputSession;
                }
                return new CoreTextFieldKt$CoreTextField$lambda$22$0$$inlined$onDispose$1();
            case 6:
                VivoRfLaunchSpec vivoRfLaunchSpec = (VivoRfLaunchSpec) this.f$1;
                FlashLaunchCoordinator flashLaunchCoordinator = (FlashLaunchCoordinator) this.f$2;
                MainViewModel$jobReconciler$1 mainViewModel$jobReconciler$1 = flashLaunchCoordinator.observer;
                String str = (String) this.f$5;
                File file = (File) this.f$4;
                String str2 = (String) obj;
                str2.getClass();
                String lowerCase = StringsKt.trim(vivoRfLaunchSpec.currentAiDiagId.f$0.getVivoRfAiDiagId()).toString().toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                try {
                    objCreateFailure = new JSONObject(str2);
                    break;
                } catch (Throwable th) {
                    objCreateFailure = ResultKt.createFailure(th);
                }
                if (objCreateFailure instanceof Result.Failure) {
                    objCreateFailure = null;
                }
                JSONObject jSONObject = (JSONObject) objCreateFailure;
                boolean z2 = jSONObject != null && jSONObject.optBoolean("rolled_back", false);
                if (jSONObject != null && jSONObject.optBoolean("all_6_gates_pass", false) && !z2) {
                    mainViewModel$jobReconciler$1.onVivoRfAiStateChanged(new VivoRfAiUiUpdate(null, null, "VERIFIED_PASS", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194295));
                } else if (z2) {
                    mainViewModel$jobReconciler$1.onVivoRfAiStateChanged(new VivoRfAiUiUpdate(null, null, "ROLLED_BACK", null, null, null, null, null, null, null, null, null, Boolean.TRUE, null, null, null, null, null, 4079607));
                }
                if (ErrorCode$EnumUnboxingLocalUtility.m726m("^[0-9a-f]{12}$", lowerCase)) {
                    try {
                        VivoNvBackup vivoNvBackup = VivoNvBackup.INSTANCE;
                        objCreateFailure2 = VivoNvBackup.readSessionLicenseProof(file);
                    } catch (Throwable th2) {
                        objCreateFailure2 = ResultKt.createFailure(th2);
                    }
                    if (objCreateFailure2 instanceof Result.Failure) {
                        objCreateFailure2 = null;
                    }
                    VivoSessionLicenseProof vivoSessionLicenseProof = (VivoSessionLicenseProof) objCreateFailure2;
                    MainViewModel mainViewModel = flashLaunchCoordinator.vault.this$0;
                    CloseableCoroutineScope viewModelScope = ViewModelKt.getViewModelScope(mainViewModel);
                    DefaultScheduler defaultScheduler = Dispatchers.Default;
                    DelayKt.launch$default(viewModelScope, DefaultIoScheduler.INSTANCE, new MainViewModel$sendVivoRfFollowUp$1$submitResp$1(mainViewModel, lowerCase, str, str2, vivoSessionLicenseProof, null, (byte) 1), 2);
                    break;
                }
                return unit;
            case 7:
                NetworkRetryBudget networkRetryBudget = (NetworkRetryBudget) this.f$1;
                ServiceClient serviceClient = (ServiceClient) this.f$2;
                File file2 = (File) this.f$5;
                String str3 = (String) this.f$4;
                Exception exc = (Exception) obj;
                exc.getClass();
                if (!networkRetryBudget.canWait()) {
                    return NetworkWaitOutcome.ONLINE_NO_WAIT;
                }
                ConnectionPool connectionPool = serviceClient.networkWaiter;
                long jRemainingMs = networkRetryBudget.remainingMs();
                if (jRemainingMs > 45000) {
                    jRemainingMs = 45000;
                }
                NetworkWaitOutcome networkWaitOutcomeAwaitValidatedNetwork = connectionPool.awaitValidatedNetwork(exc, jRemainingMs, new ServiceClient$post$1(1, serviceClient, ServiceClient.class, "notifyNetworkWait", "notifyNetworkWait(Z)V", 0, (byte) 28));
                if (networkWaitOutcomeAwaitValidatedNetwork != NetworkWaitOutcome.ONLINE_NO_WAIT) {
                    SimUpgrade simUpgrade = JobStore.Companion;
                    String strName = networkWaitOutcomeAwaitValidatedNetwork.name();
                    String simpleName = exc.getClass().getSimpleName();
                    StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("PAYLOAD_NETWORK_WAIT phase=", str3, " outcome=", strName, " cause=");
                    sbM3m.append(simpleName);
                    SimUpgrade.log(file2, sbM3m.toString(), true, null);
                }
                if (networkWaitOutcomeAwaitValidatedNetwork == NetworkWaitOutcome.RECOVERED) {
                    networkRetryBudget.waitsUsed++;
                }
                return networkWaitOutcomeAwaitValidatedNetwork;
            default:
                WorkflowState workflowState2 = (WorkflowState) this.f$4;
                SoftwareKeyboardController softwareKeyboardController = (SoftwareKeyboardController) this.f$1;
                Function1 function4 = (Function1) this.f$2;
                MutableState mutableState2 = (MutableState) this.f$5;
                String str4 = (String) obj;
                String strM = ErrorCode$EnumUnboxingLocalUtility.m(str4, str4);
                if (strM.length() > 0 && !workflowState2.vivoRfFollowUpBusy) {
                    if (softwareKeyboardController != null) {
                        ((DelegatingSoftwareKeyboardController) softwareKeyboardController).hide();
                    }
                    mutableState2.setValue("");
                    UiAction.SendVivoRfFollowUp sendVivoRfFollowUp = new UiAction.SendVivoRfFollowUp();
                    sendVivoRfFollowUp.text = strM;
                    VarHandle.storeStoreFence();
                    function4.invoke(sendVivoRfFollowUp);
                }
                return unit;
        }
    }

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda28(byte b) {
        this.$r8$classId = b;
    }

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda28(PaymentStepSlice paymentStepSlice, Function1 function1, WorkflowState workflowState, Function1 function2) {
        this.$r8$classId = (byte) 0;
        this.f$1 = paymentStepSlice;
        this.f$2 = function1;
        this.f$4 = workflowState;
        this.f$5 = function2;
    }
}
