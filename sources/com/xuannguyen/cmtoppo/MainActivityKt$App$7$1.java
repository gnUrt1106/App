package com.xuannguyen.cmtoppo;

import android.content.Context;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import androidx.compose.foundation.gestures.PressGestureScopeImpl;
import androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1;
import androidx.compose.foundation.relocation.BringIntoViewRequesterImpl;
import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.foundation.text.BasicTextKt$$ExternalSyntheticLambda3;
import androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$5$1$2;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.TextDelegate;
import androidx.compose.foundation.text.TextFieldDelegateKt;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$request$1;
import androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifierNode;
import androidx.compose.foundation.text.input.internal.LegacyCursorAnchorInfoController;
import androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter_androidKt;
import androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.material3.SheetState$$ExternalSyntheticLambda1;
import androidx.compose.material3.TextKt$$ExternalSyntheticLambda3;
import androidx.compose.material3.TooltipKt$$ExternalSyntheticLambda1;
import androidx.compose.runtime.BroadcastFrameClock;
import androidx.compose.runtime.ComposerKt$$ExternalSyntheticLambda1;
import androidx.compose.runtime.CompositionImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.Recomposer;
import androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.EndOfChain;
import androidx.compose.runtime.snapshots.Snapshot$Companion$$ExternalSyntheticLambda0;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.platform.AndroidPlatformTextInputSession;
import androidx.compose.ui.platform.WeakCache;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TextInputService;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1;
import androidx.startup.StartupException;
import com.xuannguyen.cmtoppo.core.IShellBridge;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.lab.RemoteLabPhase;
import com.xuannguyen.cmtoppo.lab.RemoteLabState;
import com.xuannguyen.cmtoppo.lab.RemoteLabUiKt$RemoteSupportScreen$6$1$1;
import com.xuannguyen.cmtoppo.service.ServiceClient;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.coroutines.sync.MutexImpl;
import okhttp3.ConnectionPool;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainActivityKt$App$7$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Object $autoDismissRemoteLabOnConnected$delegate;
    public Object $deepLinkLabCode$delegate;
    public Object $onConsumeRemoteLabDeepLink;
    public Object $pendingRemoteLabCode;
    public boolean $pendingRemoteLabOpen;
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ Object $showRemoteLab$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainActivityKt$App$7$1(boolean z, String str, Function0 function0, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 0;
        this.$pendingRemoteLabOpen = z;
        this.$pendingRemoteLabCode = str;
        this.$onConsumeRemoteLabDeepLink = function0;
        this.$deepLinkLabCode$delegate = mutableState;
        this.$autoDismissRemoteLabOnConnected$delegate = mutableState2;
        this.$showRemoteLab$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        Object obj2 = this.$showRemoteLab$delegate;
        Object obj3 = this.$autoDismissRemoteLabOnConnected$delegate;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                return new MainActivityKt$App$7$1(this.$pendingRemoteLabOpen, (String) this.$pendingRemoteLabCode, (Function0) this.$onConsumeRemoteLabDeepLink, (MutableState) this.$deepLinkLabCode$delegate, (MutableState) obj3, (MutableState) obj2, continuation);
            case 1:
                MainActivityKt$App$7$1 mainActivityKt$App$7$1 = new MainActivityKt$App$7$1(this.$onConsumeRemoteLabDeepLink, this.$deepLinkLabCode$delegate, obj3, obj2, continuation, (byte) 1);
                mainActivityKt$App$7$1.$pendingRemoteLabCode = obj;
                return mainActivityKt$App$7$1;
            case 2:
                return new MainActivityKt$App$7$1((LegacyTextFieldState) this.$pendingRemoteLabCode, (MutableState) this.$deepLinkLabCode$delegate, (TextInputService) this.$onConsumeRemoteLabDeepLink, (TextFieldSelectionManager) obj3, (ImeOptions) obj2, continuation);
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                return new MainActivityKt$App$7$1((BringIntoViewRequesterImpl) this.$pendingRemoteLabCode, (TextFieldValue) this.$onConsumeRemoteLabDeepLink, (LegacyTextFieldState) this.$deepLinkLabCode$delegate, (TextLayoutResultProxy) obj3, (OffsetMapping) obj2, continuation);
            case 4:
                MainActivityKt$App$7$1 mainActivityKt$App$7$2 = new MainActivityKt$App$7$1(this.$onConsumeRemoteLabDeepLink, this.$deepLinkLabCode$delegate, obj3, obj2, continuation, (byte) 4);
                mainActivityKt$App$7$2.$pendingRemoteLabCode = obj;
                return mainActivityKt$App$7$2;
            case 5:
                MainActivityKt$App$7$1 mainActivityKt$App$7$3 = new MainActivityKt$App$7$1((Recomposer) this.$deepLinkLabCode$delegate, (Recomposer$runRecomposeAndApplyChanges$2) obj3, (BroadcastFrameClock) obj2, continuation);
                mainActivityKt$App$7$3.$onConsumeRemoteLabDeepLink = obj;
                return mainActivityKt$App$7$3;
            case 6:
                Lifecycle lifecycle = (Lifecycle) this.$deepLinkLabCode$delegate;
                Lifecycle.State state = Lifecycle.State.DESTROYED;
                return new MainActivityKt$App$7$1(lifecycle, (CoroutineScope) obj3, (Function2) obj2, continuation);
            case 7:
                MainActivityKt$App$7$1 mainActivityKt$App$7$4 = new MainActivityKt$App$7$1(this.$onConsumeRemoteLabDeepLink, this.$deepLinkLabCode$delegate, obj3, obj2, continuation, (byte) 7);
                mainActivityKt$App$7$4.$pendingRemoteLabCode = obj;
                return mainActivityKt$App$7$4;
            case 8:
                return new MainActivityKt$App$7$1((MainViewModel) this.$onConsumeRemoteLabDeepLink, (File) this.$deepLinkLabCode$delegate, (IShellBridge) obj3, (String) this.$pendingRemoteLabCode, (String) obj2, continuation);
            default:
                return new MainActivityKt$App$7$1((RemoteLabState) this.$pendingRemoteLabCode, (Context) this.$onConsumeRemoteLabDeepLink, (MutableState) obj3, (MutableState) obj2, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                ((MainActivityKt$App$7$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                return unit;
            case 1:
                return ((MainActivityKt$App$7$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 2:
                return ((MainActivityKt$App$7$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                return ((MainActivityKt$App$7$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 4:
                ((MainActivityKt$App$7$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            case 5:
                return ((MainActivityKt$App$7$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 6:
                return ((MainActivityKt$App$7$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 7:
                return ((MainActivityKt$App$7$1) create((String) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 8:
                return ((MainActivityKt$App$7$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            default:
                return ((MainActivityKt$App$7$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
        }
    }

    /* JADX WARN: Code duplicated, block: B:125:0x02df A[Catch: all -> 0x02e2, TryCatch #4 {all -> 0x02e2, blocks: (B:123:0x02db, B:125:0x02df, B:128:0x02e4), top: B:241:0x02db }] */
    /* JADX WARN: Code duplicated, block: B:141:0x0309 A[Catch: all -> 0x030c, TryCatch #9 {all -> 0x030c, blocks: (B:139:0x0305, B:141:0x0309, B:144:0x030e), top: B:249:0x0305 }] */
    /* JADX WARN: Code duplicated, block: B:241:0x02db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:249:0x0305 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0192  */
    /* JADX WARN: Code duplicated, block: B:62:0x019b  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:72:0x01b1  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        StateFlowImpl stateFlowImpl;
        PersistentOrderedSet persistentOrderedSet;
        Object persistentOrderedSet2;
        Job job;
        Snapshot$Companion$$ExternalSyntheticLambda0 snapshot$Companion$$ExternalSyntheticLambda0;
        List listKnownCompositionsLocked;
        Recomposer recomposer;
        Recomposer recomposer2;
        Ref$ObjectRef ref$ObjectRef;
        Ref$ObjectRef ref$ObjectRef2;
        Job job2;
        LifecycleObserver lifecycleObserver;
        Job job3;
        LifecycleObserver lifecycleObserver2;
        Object objWithContext;
        MutableState mutableState;
        byte b = 4;
        byte b2 = 17;
        Object[] objArr = 0;
        byte b3 = 1;
        Continuation continuation = null;
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                String str = (String) this.$pendingRemoteLabCode;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                if (this.$pendingRemoteLabOpen) {
                    if (str != null && !StringsKt.isBlank(str)) {
                        ((MutableState) this.$deepLinkLabCode$delegate).setValue(str);
                    }
                    ((MutableState) this.$autoDismissRemoteLabOnConnected$delegate).setValue(Boolean.valueOf(false));
                    ((MutableState) this.$showRemoteLab$delegate).setValue(Boolean.valueOf(true));
                    ((Function0) this.$onConsumeRemoteLabDeepLink).invoke();
                }
                return Unit.INSTANCE;
            case 1:
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z = this.$pendingRemoteLabOpen;
                if (!z) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope = (CoroutineScope) this.$pendingRemoteLabCode;
                    PointerInputScope pointerInputScope = (PointerInputScope) this.$onConsumeRemoteLabDeepLink;
                    TapGestureDetectorKt$detectTapAndPress$2$1 tapGestureDetectorKt$detectTapAndPress$2$1 = new TapGestureDetectorKt$detectTapAndPress$2$1(coroutineScope, (Function3) this.$deepLinkLabCode$delegate, (Function1) this.$autoDismissRemoteLabOnConnected$delegate, (PressGestureScopeImpl) this.$showRemoteLab$delegate, null);
                    this.$pendingRemoteLabOpen = true;
                    if (SizeKt.awaitEachGesture(pointerInputScope, tapGestureDetectorKt$detectTapAndPress$2$1, this) == coroutineSingletons2) {
                        return coroutineSingletons2;
                    }
                } else {
                    if (!z) {
                        Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            case 2:
                LegacyTextFieldState legacyTextFieldState = (LegacyTextFieldState) this.$pendingRemoteLabCode;
                Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z2 = this.$pendingRemoteLabOpen;
                try {
                    if (!z2) {
                        ResultKt.throwOnFailure(obj);
                        MutableState mutableState2 = (MutableState) this.$deepLinkLabCode$delegate;
                        TooltipKt$$ExternalSyntheticLambda1 tooltipKt$$ExternalSyntheticLambda1 = new TooltipKt$$ExternalSyntheticLambda1(b);
                        tooltipKt$$ExternalSyntheticLambda1.f$0 = mutableState2;
                        VarHandle.storeStoreFence();
                        ConnectionPool connectionPoolSnapshotFlow = Updater.snapshotFlow(tooltipKt$$ExternalSyntheticLambda1);
                        TextInputService textInputService = (TextInputService) this.$onConsumeRemoteLabDeepLink;
                        TextFieldSelectionManager textFieldSelectionManager = (TextFieldSelectionManager) this.$autoDismissRemoteLabOnConnected$delegate;
                        ImeOptions imeOptions = (ImeOptions) this.$showRemoteLab$delegate;
                        CoreTextFieldKt$CoreTextField$5$1$2 coreTextFieldKt$CoreTextField$5$1$2 = new CoreTextFieldKt$CoreTextField$5$1$2((byte) 0);
                        coreTextFieldKt$CoreTextField$5$1$2.$state = legacyTextFieldState;
                        coreTextFieldKt$CoreTextField$5$1$2.$textInputService = textInputService;
                        coreTextFieldKt$CoreTextField$5$1$2.$manager = textFieldSelectionManager;
                        coreTextFieldKt$CoreTextField$5$1$2.$imeOptions = imeOptions;
                        VarHandle.storeStoreFence();
                        this.$pendingRemoteLabOpen = true;
                        if (connectionPoolSnapshotFlow.collect(coreTextFieldKt$CoreTextField$5$1$2, this) == obj2) {
                            return obj2;
                        }
                    } else {
                        if (!z2) {
                            Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    BasicTextKt.endInputSession(legacyTextFieldState);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    BasicTextKt.endInputSession(legacyTextFieldState);
                    throw th;
                }
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                Unit unit = Unit.INSTANCE;
                CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z3 = this.$pendingRemoteLabOpen;
                if (!z3) {
                    ResultKt.throwOnFailure(obj);
                    BringIntoViewRequesterImpl bringIntoViewRequesterImpl = (BringIntoViewRequesterImpl) this.$pendingRemoteLabCode;
                    TextFieldValue textFieldValue = (TextFieldValue) this.$onConsumeRemoteLabDeepLink;
                    TextDelegate textDelegate = ((LegacyTextFieldState) this.$deepLinkLabCode$delegate).textDelegate;
                    TextLayoutResult textLayoutResult = ((TextLayoutResultProxy) this.$autoDismissRemoteLabOnConnected$delegate).value;
                    OffsetMapping offsetMapping = (OffsetMapping) this.$showRemoteLab$delegate;
                    this.$pendingRemoteLabOpen = true;
                    int iOriginalToTransformed = offsetMapping.originalToTransformed(TextRange.m556getMaximpl(textFieldValue.selection));
                    Object objBringIntoView = bringIntoViewRequesterImpl.bringIntoView(iOriginalToTransformed < textLayoutResult.layoutInput.text.text.length() ? textLayoutResult.getBoundingBox(iOriginalToTransformed) : iOriginalToTransformed != 0 ? textLayoutResult.getBoundingBox(iOriginalToTransformed - 1) : new Rect(0.0f, 0.0f, 1.0f, (int) (TextFieldDelegateKt.computeSizeForDefaultText(textDelegate.style, textDelegate.density, textDelegate.fontFamilyResolver, TextFieldDelegateKt.EmptyTextReplacement, 1) & 4294967295L)), this);
                    if (objBringIntoView != coroutineSingletons3) {
                        objBringIntoView = unit;
                    }
                    if (objBringIntoView == coroutineSingletons3) {
                        return coroutineSingletons3;
                    }
                } else {
                    if (!z3) {
                        Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return unit;
            case 4:
                AndroidLegacyPlatformTextInputServiceAdapter androidLegacyPlatformTextInputServiceAdapter = (AndroidLegacyPlatformTextInputServiceAdapter) this.$autoDismissRemoteLabOnConnected$delegate;
                AndroidPlatformTextInputSession androidPlatformTextInputSession = (AndroidPlatformTextInputSession) this.$onConsumeRemoteLabDeepLink;
                CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z4 = this.$pendingRemoteLabOpen;
                try {
                    if (z4) {
                        if (!z4) {
                            Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                        throw new StartupException();
                    }
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope2 = (CoroutineScope) this.$pendingRemoteLabCode;
                    WeakCache weakCache = (WeakCache) LegacyPlatformTextInputServiceAdapter_androidKt.inputMethodManagerFactory.invoke(androidPlatformTextInputSession.view);
                    View view = androidPlatformTextInputSession.view;
                    AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$request$1 androidLegacyPlatformTextInputServiceAdapter$startInput$2$1$request$1 = new AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$request$1((LegacyAdaptingPlatformTextInputModifierNode) this.$showRemoteLab$delegate);
                    LegacyTextInputMethodRequest legacyTextInputMethodRequest = new LegacyTextInputMethodRequest();
                    legacyTextInputMethodRequest.view = view;
                    legacyTextInputMethodRequest.inputMethodManager = weakCache;
                    legacyTextInputMethodRequest.onEditCommand = new BasicTextKt$$ExternalSyntheticLambda3((byte) 29);
                    legacyTextInputMethodRequest.onImeActionPerformed = new TextKt$$ExternalSyntheticLambda3(b3);
                    legacyTextInputMethodRequest.state = new TextFieldValue(TextRange.Zero, "", 4);
                    legacyTextInputMethodRequest.imeOptions = ImeOptions.Default;
                    legacyTextInputMethodRequest.ics = new ArrayList();
                    LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
                    SheetState$$ExternalSyntheticLambda1 sheetState$$ExternalSyntheticLambda1 = new SheetState$$ExternalSyntheticLambda1(b2);
                    sheetState$$ExternalSyntheticLambda1.f$0 = legacyTextInputMethodRequest;
                    VarHandle.storeStoreFence();
                    legacyTextInputMethodRequest.baseInputConnection$delegate = UnsignedKt.lazy(lazyThreadSafetyMode, sheetState$$ExternalSyntheticLambda1);
                    LegacyCursorAnchorInfoController legacyCursorAnchorInfoController = new LegacyCursorAnchorInfoController();
                    legacyCursorAnchorInfoController.localToScreen = androidLegacyPlatformTextInputServiceAdapter$startInput$2$1$request$1;
                    legacyCursorAnchorInfoController.inputMethodManager = weakCache;
                    legacyCursorAnchorInfoController.lock = new Object();
                    legacyCursorAnchorInfoController.builder = new CursorAnchorInfo.Builder();
                    legacyCursorAnchorInfoController.matrix = Matrix.m368constructorimpl$default();
                    legacyCursorAnchorInfoController.androidMatrix = new android.graphics.Matrix();
                    VarHandle.storeStoreFence();
                    legacyTextInputMethodRequest.cursorAnchorInfoController = legacyCursorAnchorInfoController;
                    VarHandle.storeStoreFence();
                    DelayKt.launch$default(coroutineScope2, null, new MainViewModel.C00411(androidLegacyPlatformTextInputServiceAdapter, weakCache, continuation, (byte) 3), 3);
                    Function1 function1 = (Function1) this.$deepLinkLabCode$delegate;
                    if (function1 != null) {
                        function1.invoke(legacyTextInputMethodRequest);
                    }
                    androidLegacyPlatformTextInputServiceAdapter.currentRequest = legacyTextInputMethodRequest;
                    this.$pendingRemoteLabOpen = true;
                    androidPlatformTextInputSession.startInputMethod(legacyTextInputMethodRequest, this);
                    return coroutineSingletons4;
                } catch (Throwable th2) {
                    androidLegacyPlatformTextInputServiceAdapter.currentRequest = null;
                    throw th2;
                }
            case 5:
                CoroutineSingletons coroutineSingletons5 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z5 = this.$pendingRemoteLabOpen;
                if (z5) {
                    if (!z5) {
                        Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    snapshot$Companion$$ExternalSyntheticLambda0 = (Snapshot$Companion$$ExternalSyntheticLambda0) this.$pendingRemoteLabCode;
                    job = (Job) this.$onConsumeRemoteLabDeepLink;
                    try {
                        ResultKt.throwOnFailure(obj);
                        snapshot$Companion$$ExternalSyntheticLambda0.dispose();
                        recomposer2 = (Recomposer) this.$deepLinkLabCode$delegate;
                        synchronized (recomposer2.stateLock) {
                            try {
                                if (recomposer2.runnerJob == job) {
                                    recomposer2.runnerJob = null;
                                }
                                recomposer2.deriveStateLocked();
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                        StateFlowImpl stateFlowImpl2 = Recomposer._runningRecomposers;
                        Updater.removeRunning(((Recomposer) this.$deepLinkLabCode$delegate).recomposerInfo);
                        return Unit.INSTANCE;
                    } catch (Throwable th4) {
                        th = th4;
                        snapshot$Companion$$ExternalSyntheticLambda0.dispose();
                        recomposer = (Recomposer) this.$deepLinkLabCode$delegate;
                        synchronized (recomposer.stateLock) {
                            try {
                                if (recomposer.runnerJob == job) {
                                    recomposer.runnerJob = null;
                                }
                                recomposer.deriveStateLocked();
                                StateFlowImpl stateFlowImpl3 = Recomposer._runningRecomposers;
                                Updater.removeRunning(((Recomposer) this.$deepLinkLabCode$delegate).recomposerInfo);
                                throw th;
                            } catch (Throwable th5) {
                                throw th5;
                            }
                        }
                    }
                }
                ResultKt.throwOnFailure(obj);
                Job job4 = DelayKt.getJob(((CoroutineScope) this.$onConsumeRemoteLabDeepLink).getCoroutineContext());
                Recomposer recomposer3 = (Recomposer) this.$deepLinkLabCode$delegate;
                StateFlowImpl stateFlowImpl4 = Recomposer._runningRecomposers;
                synchronized (recomposer3.stateLock) {
                    Throwable th6 = recomposer3.closeCause;
                    if (th6 != null) {
                        throw th6;
                    }
                    if (((Recomposer.State) recomposer3._state.getValue()).compareTo(Recomposer.State.ShuttingDown) <= 0) {
                        throw new IllegalStateException("Recomposer shut down");
                    }
                    if (recomposer3.runnerJob != null) {
                        throw new IllegalStateException("Recomposer already running");
                    }
                    recomposer3.runnerJob = job4;
                    recomposer3.deriveStateLocked();
                }
                Recomposer recomposer4 = (Recomposer) this.$deepLinkLabCode$delegate;
                ComposerKt$$ExternalSyntheticLambda1 composerKt$$ExternalSyntheticLambda1 = new ComposerKt$$ExternalSyntheticLambda1(b2);
                composerKt$$ExternalSyntheticLambda1.f$0 = recomposer4;
                VarHandle.storeStoreFence();
                SnapshotKt.advanceGlobalSnapshot(SnapshotKt.emptyLambda);
                synchronized (SnapshotKt.lock) {
                    SnapshotKt.applyObservers = CollectionsKt.plus(SnapshotKt.applyObservers, composerKt$$ExternalSyntheticLambda1);
                }
                Snapshot$Companion$$ExternalSyntheticLambda0 snapshot$Companion$$ExternalSyntheticLambda1 = new Snapshot$Companion$$ExternalSyntheticLambda0();
                snapshot$Companion$$ExternalSyntheticLambda1.f$0 = composerKt$$ExternalSyntheticLambda1;
                VarHandle.storeStoreFence();
                NeverEqualPolicy neverEqualPolicy = ((Recomposer) this.$deepLinkLabCode$delegate).recomposerInfo;
                do {
                    stateFlowImpl = Recomposer._runningRecomposers;
                    persistentOrderedSet = (PersistentOrderedSet) stateFlowImpl.getValue();
                    EndOfChain endOfChain = EndOfChain.INSTANCE;
                    PersistentHashMap persistentHashMap = persistentOrderedSet.hashMap;
                    if (persistentHashMap.containsKey(neverEqualPolicy)) {
                        persistentOrderedSet2 = persistentOrderedSet;
                    } else if (persistentOrderedSet.isEmpty()) {
                        persistentOrderedSet2 = new PersistentOrderedSet(neverEqualPolicy, neverEqualPolicy, persistentHashMap.put((Object) neverEqualPolicy, new Links(endOfChain, endOfChain)));
                    } else {
                        Object obj3 = persistentOrderedSet.lastElement;
                        Object obj4 = persistentHashMap.get(obj3);
                        obj4.getClass();
                        persistentOrderedSet2 = new PersistentOrderedSet(persistentOrderedSet.firstElement, neverEqualPolicy, persistentHashMap.put(obj3, new Links(((Links) obj4).previous, neverEqualPolicy)).put((Object) neverEqualPolicy, new Links(obj3, endOfChain)));
                    }
                    if (persistentOrderedSet == persistentOrderedSet2) {
                        break;
                    }
                } while (!stateFlowImpl.compareAndSet(persistentOrderedSet, persistentOrderedSet2));
                try {
                    Recomposer recomposer5 = (Recomposer) this.$deepLinkLabCode$delegate;
                    synchronized (recomposer5.stateLock) {
                        listKnownCompositionsLocked = recomposer5.knownCompositionsLocked();
                    }
                    int size = listKnownCompositionsLocked.size();
                    for (int i = 0; i < size; i++) {
                        ((CompositionImpl) listKnownCompositionsLocked.get(i)).invalidateAll();
                    }
                    MainViewModel$checkWorker$1 mainViewModel$checkWorker$1 = new MainViewModel$checkWorker$1((Recomposer$runRecomposeAndApplyChanges$2) this.$autoDismissRemoteLabOnConnected$delegate, (BroadcastFrameClock) this.$showRemoteLab$delegate, continuation, b2);
                    this.$onConsumeRemoteLabDeepLink = job4;
                    this.$pendingRemoteLabCode = snapshot$Companion$$ExternalSyntheticLambda1;
                    this.$pendingRemoteLabOpen = true;
                    if (DelayKt.coroutineScope(mainViewModel$checkWorker$1, this) == coroutineSingletons5) {
                        return coroutineSingletons5;
                    }
                    job = job4;
                    snapshot$Companion$$ExternalSyntheticLambda0 = snapshot$Companion$$ExternalSyntheticLambda1;
                    snapshot$Companion$$ExternalSyntheticLambda0.dispose();
                    recomposer2 = (Recomposer) this.$deepLinkLabCode$delegate;
                    synchronized (recomposer2.stateLock) {
                        if (recomposer2.runnerJob == job) {
                            recomposer2.runnerJob = null;
                        }
                        recomposer2.deriveStateLocked();
                        StateFlowImpl stateFlowImpl5 = Recomposer._runningRecomposers;
                        Updater.removeRunning(((Recomposer) this.$deepLinkLabCode$delegate).recomposerInfo);
                        return Unit.INSTANCE;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    job = job4;
                    snapshot$Companion$$ExternalSyntheticLambda0 = snapshot$Companion$$ExternalSyntheticLambda1;
                    snapshot$Companion$$ExternalSyntheticLambda0.dispose();
                    recomposer = (Recomposer) this.$deepLinkLabCode$delegate;
                    synchronized (recomposer.stateLock) {
                        if (recomposer.runnerJob == job) {
                            recomposer.runnerJob = null;
                        }
                        recomposer.deriveStateLocked();
                    }
                    StateFlowImpl stateFlowImpl6 = Recomposer._runningRecomposers;
                    Updater.removeRunning(((Recomposer) this.$deepLinkLabCode$delegate).recomposerInfo);
                    throw th;
                }
            case 6:
                Unit unit2 = Unit.INSTANCE;
                Lifecycle lifecycle = (Lifecycle) this.$deepLinkLabCode$delegate;
                CoroutineSingletons coroutineSingletons6 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z6 = this.$pendingRemoteLabOpen;
                if (!z6) {
                    ResultKt.throwOnFailure(obj);
                    if (((LifecycleRegistry) lifecycle).state != Lifecycle.State.DESTROYED) {
                        ref$ObjectRef = new Ref$ObjectRef();
                        Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
                        try {
                            Lifecycle.State state = Lifecycle.State.RESUMED;
                            CoroutineScope coroutineScope3 = (CoroutineScope) this.$autoDismissRemoteLabOnConnected$delegate;
                            Function2 function2 = (Function2) this.$showRemoteLab$delegate;
                            this.$pendingRemoteLabCode = ref$ObjectRef;
                            this.$onConsumeRemoteLabDeepLink = ref$ObjectRef3;
                            this.$pendingRemoteLabOpen = true;
                            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, UnsignedKt.intercepted(this));
                            cancellableContinuationImpl.initCancellability();
                            Lifecycle.Event.Companion.getClass();
                            Lifecycle.Event event = Lifecycle.Event.ON_RESUME;
                            Lifecycle.Event eventDownFrom = Lifecycle.Event.Companion.downFrom(state);
                            MutexImpl mutexImpl = new MutexImpl();
                            RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1 repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1 = new RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1();
                            repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1.$startWorkEvent = event;
                            repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1.$launchedJob = ref$ObjectRef;
                            repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1.$$this$coroutineScope = coroutineScope3;
                            repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1.$cancelWorkEvent = eventDownFrom;
                            repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1.$cont = cancellableContinuationImpl;
                            repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1.$mutex = mutexImpl;
                            repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1.$block = function2;
                            VarHandle.storeStoreFence();
                            ref$ObjectRef3.element = repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1;
                            lifecycle.addObserver(repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1);
                            if (cancellableContinuationImpl.getResult() == coroutineSingletons6) {
                                return coroutineSingletons6;
                            }
                            ref$ObjectRef2 = ref$ObjectRef3;
                            job3 = (Job) ref$ObjectRef.element;
                            if (job3 != null) {
                                job3.cancel(null);
                            }
                            lifecycleObserver2 = (LifecycleEventObserver) ref$ObjectRef2.element;
                            if (lifecycleObserver2 != null) {
                                lifecycle.removeObserver(lifecycleObserver2);
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            ref$ObjectRef2 = ref$ObjectRef3;
                            job2 = (Job) ref$ObjectRef.element;
                            if (job2 != null) {
                                job2.cancel(null);
                            }
                            lifecycleObserver = (LifecycleEventObserver) ref$ObjectRef2.element;
                            if (lifecycleObserver != null) {
                                lifecycle.removeObserver(lifecycleObserver);
                            }
                            throw th;
                        }
                    }
                } else {
                    if (!z6) {
                        Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ref$ObjectRef2 = (Ref$ObjectRef) this.$onConsumeRemoteLabDeepLink;
                    ref$ObjectRef = (Ref$ObjectRef) this.$pendingRemoteLabCode;
                    try {
                        ResultKt.throwOnFailure(obj);
                        job3 = (Job) ref$ObjectRef.element;
                        if (job3 != null) {
                            job3.cancel(null);
                        }
                        lifecycleObserver2 = (LifecycleEventObserver) ref$ObjectRef2.element;
                        if (lifecycleObserver2 != null) {
                            lifecycle.removeObserver(lifecycleObserver2);
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        job2 = (Job) ref$ObjectRef.element;
                        if (job2 != null) {
                            job2.cancel(null);
                        }
                        lifecycleObserver = (LifecycleEventObserver) ref$ObjectRef2.element;
                        if (lifecycleObserver != null) {
                            lifecycle.removeObserver(lifecycleObserver);
                        }
                        throw th;
                    }
                }
                return unit2;
            case 7:
                String str2 = (String) this.$pendingRemoteLabCode;
                CoroutineSingletons coroutineSingletons7 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z7 = this.$pendingRemoteLabOpen;
                if (z7) {
                    if (z7) {
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                ServiceClient serviceClient = ((MainViewModel) this.$onConsumeRemoteLabDeepLink).getServiceClient();
                File file = (File) this.$deepLinkLabCode$delegate;
                RomProfile romProfile = (RomProfile) this.$autoDismissRemoteLabOnConnected$delegate;
                IShellBridge iShellBridge = (IShellBridge) this.$showRemoteLab$delegate;
                this.$pendingRemoteLabCode = null;
                this.$pendingRemoteLabOpen = true;
                Object objDeploy = serviceClient.deploy(file, romProfile, iShellBridge, "check-root", str2, null, this);
                return objDeploy == coroutineSingletons7 ? coroutineSingletons7 : objDeploy;
            case 8:
                MainViewModel mainViewModel = (MainViewModel) this.$onConsumeRemoteLabDeepLink;
                CoroutineSingletons coroutineSingletons8 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z8 = this.$pendingRemoteLabOpen;
                if (z8) {
                    if (z8) {
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                ServiceClient serviceClient2 = mainViewModel.getServiceClient();
                File file2 = (File) this.$deepLinkLabCode$delegate;
                RomProfile profile = mainViewModel.getProfile();
                IShellBridge iShellBridge2 = (IShellBridge) this.$autoDismissRemoteLabOnConnected$delegate;
                String str3 = (String) this.$pendingRemoteLabCode;
                String str4 = (String) this.$showRemoteLab$delegate;
                this.$pendingRemoteLabOpen = true;
                Object objDeploy2 = serviceClient2.deploy(file2, profile, iShellBridge2, str3, str4, null, this);
                return objDeploy2 == coroutineSingletons8 ? coroutineSingletons8 : objDeploy2;
            default:
                MutableState mutableState3 = (MutableState) this.$autoDismissRemoteLabOnConnected$delegate;
                CoroutineSingletons coroutineSingletons9 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z9 = this.$pendingRemoteLabOpen;
                if (!z9) {
                    ResultKt.throwOnFailure(obj);
                    RemoteLabState remoteLabState = (RemoteLabState) this.$pendingRemoteLabCode;
                    if (remoteLabState.phase == RemoteLabPhase.Error && remoteLabState.needsRepairing) {
                        DefaultScheduler defaultScheduler = Dispatchers.Default;
                        DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
                        RemoteLabUiKt$RemoteSupportScreen$6$1$1 remoteLabUiKt$RemoteSupportScreen$6$1$1 = new RemoteLabUiKt$RemoteSupportScreen$6$1$1((Context) this.$onConsumeRemoteLabDeepLink, continuation, objArr == true ? 1 : 0);
                        this.$deepLinkLabCode$delegate = mutableState3;
                        this.$pendingRemoteLabOpen = true;
                        objWithContext = DelayKt.withContext(defaultIoScheduler, remoteLabUiKt$RemoteSupportScreen$6$1$1, this);
                        if (objWithContext == coroutineSingletons9) {
                            return coroutineSingletons9;
                        }
                        mutableState = mutableState3;
                    }
                    return Unit.INSTANCE;
                }
                if (!z9) {
                    Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutableState = (MutableState) this.$deepLinkLabCode$delegate;
                ResultKt.throwOnFailure(obj);
                objWithContext = obj;
                Boolean bool = (Boolean) objWithContext;
                bool.getClass();
                mutableState.setValue(bool);
                if (!((Boolean) mutableState3.getValue()).booleanValue()) {
                    ((MutableState) this.$showRemoteLab$delegate).setValue(Boolean.TRUE);
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainActivityKt$App$7$1(LegacyTextFieldState legacyTextFieldState, MutableState mutableState, TextInputService textInputService, TextFieldSelectionManager textFieldSelectionManager, ImeOptions imeOptions, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 2;
        this.$pendingRemoteLabCode = legacyTextFieldState;
        this.$deepLinkLabCode$delegate = mutableState;
        this.$onConsumeRemoteLabDeepLink = textInputService;
        this.$autoDismissRemoteLabOnConnected$delegate = textFieldSelectionManager;
        this.$showRemoteLab$delegate = imeOptions;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainActivityKt$App$7$1(Recomposer recomposer, Recomposer$runRecomposeAndApplyChanges$2 recomposer$runRecomposeAndApplyChanges$2, BroadcastFrameClock broadcastFrameClock, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 5;
        this.$deepLinkLabCode$delegate = recomposer;
        this.$autoDismissRemoteLabOnConnected$delegate = recomposer$runRecomposeAndApplyChanges$2;
        this.$showRemoteLab$delegate = broadcastFrameClock;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainActivityKt$App$7$1(Lifecycle lifecycle, CoroutineScope coroutineScope, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 6;
        Lifecycle.State state = Lifecycle.State.DESTROYED;
        this.$deepLinkLabCode$delegate = lifecycle;
        this.$autoDismissRemoteLabOnConnected$delegate = coroutineScope;
        this.$showRemoteLab$delegate = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainActivityKt$App$7$1(MainViewModel mainViewModel, File file, IShellBridge iShellBridge, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 8;
        this.$onConsumeRemoteLabDeepLink = mainViewModel;
        this.$deepLinkLabCode$delegate = file;
        this.$autoDismissRemoteLabOnConnected$delegate = iShellBridge;
        this.$pendingRemoteLabCode = str;
        this.$showRemoteLab$delegate = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainActivityKt$App$7$1(RemoteLabState remoteLabState, Context context, MutableState mutableState, MutableState mutableState2, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 9;
        this.$pendingRemoteLabCode = remoteLabState;
        this.$onConsumeRemoteLabDeepLink = context;
        this.$autoDismissRemoteLabOnConnected$delegate = mutableState;
        this.$showRemoteLab$delegate = mutableState2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainActivityKt$App$7$1(Object obj, Object obj2, Object obj3, Object obj4, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$onConsumeRemoteLabDeepLink = obj;
        this.$deepLinkLabCode$delegate = obj2;
        this.$autoDismissRemoteLabOnConnected$delegate = obj3;
        this.$showRemoteLab$delegate = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainActivityKt$App$7$1(BringIntoViewRequesterImpl bringIntoViewRequesterImpl, TextFieldValue textFieldValue, LegacyTextFieldState legacyTextFieldState, TextLayoutResultProxy textLayoutResultProxy, OffsetMapping offsetMapping, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 3;
        this.$pendingRemoteLabCode = bringIntoViewRequesterImpl;
        this.$onConsumeRemoteLabDeepLink = textFieldValue;
        this.$deepLinkLabCode$delegate = legacyTextFieldState;
        this.$autoDismissRemoteLabOnConnected$delegate = textLayoutResultProxy;
        this.$showRemoteLab$delegate = offsetMapping;
    }
}
