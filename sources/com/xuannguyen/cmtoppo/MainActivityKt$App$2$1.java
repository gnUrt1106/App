package com.xuannguyen.cmtoppo;

import android.content.Context;
import android.graphics.Rect;
import android.view.ScrollCaptureSession;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.collection.LongObjectMapKt;
import androidx.collection.MutableLongObjectMap;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.foundation.gestures.DragEvent;
import androidx.compose.foundation.gestures.DragGestureNode;
import androidx.compose.foundation.text.selection.MultiWidgetSelectionDelegate;
import androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl;
import androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$suggestSelectionForLongPressOrDoubleClick$2;
import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.foundation.text.selection.SelectionManager;
import androidx.compose.foundation.text.selection.SelectionRegistrarImpl;
import androidx.compose.foundation.text.selection.SimpleLayoutKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.platform.AndroidPlatformTextInputSession;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.unit.IntRect;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelKt;
import com.xuannguyen.cmtoppo.core.EnginePackage;
import com.xuannguyen.cmtoppo.core.FlashLaunchCoordinator;
import com.xuannguyen.cmtoppo.core.IShellBridge;
import com.xuannguyen.cmtoppo.core.JobReconciler;
import com.xuannguyen.cmtoppo.core.JobStore;
import com.xuannguyen.cmtoppo.core.JobStore$$ExternalSyntheticLambda2;
import com.xuannguyen.cmtoppo.core.PaymentOrderMonitor;
import com.xuannguyen.cmtoppo.core.ReconcileInput;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.SessionDiskRequest;
import com.xuannguyen.cmtoppo.core.SessionLedger;
import com.xuannguyen.cmtoppo.core.SessionStateStore;
import com.xuannguyen.cmtoppo.core.ShellBroker;
import com.xuannguyen.cmtoppo.core.ShellBroker$connect$3$2;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.SimUpgrade;
import com.xuannguyen.cmtoppo.core.WorkerObservation;
import com.xuannguyen.cmtoppo.lab.RemoteLabState;
import com.xuannguyen.cmtoppo.service.ServiceClient;
import com.xuannguyen.cmtoppo.service.ServiceReceipt;
import com.xuannguyen.cmtoppo.ui.Journey;
import com.xuannguyen.cmtoppo.ui.JourneyEvent;
import com.xuannguyen.cmtoppo.ui.UiAction;
import com.xuannguyen.cmtoppo.ui.WorkflowState;
import com.xuannguyen.cmtoppo.ui.WorkflowUiKt;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.time.Instant;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.SharingCommand;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import okhttp3.ConnectionPool;
import okhttp3.Dispatcher;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import org.conscrypt.FileClientSessionCache;
import org.conscrypt.ct.CTConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainActivityKt$App$2$1 extends SuspendLambda implements Function2 {
    public /* synthetic */ Object $context;
    public Object $installConfirmation;
    public Object $lifecycle;
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ Object $vm;
    public boolean label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainActivityKt$App$2$1(File file, RomProfile romProfile, MainViewModel mainViewModel, boolean z, EnginePackage enginePackage, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 7;
        this.$lifecycle = file;
        this.$installConfirmation = romProfile;
        this.$vm = mainViewModel;
        this.label = z;
        this.$context = enginePackage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        Object obj2 = this.$vm;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                return new MainActivityKt$App$2$1(this.$lifecycle, this.$installConfirmation, this.$context, obj2, continuation, (byte) 0);
            case 1:
                return new MainActivityKt$App$2$1(this.$lifecycle, this.$installConfirmation, this.$context, obj2, continuation, (byte) 1);
            case 2:
                MainActivityKt$App$2$1 mainActivityKt$App$2$1 = new MainActivityKt$App$2$1((Ref$ObjectRef) this.$context, (DragGestureNode) obj2, continuation);
                mainActivityKt$App$2$1.$installConfirmation = obj;
                return mainActivityKt$App$2$1;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                MainActivityKt$App$2$1 mainActivityKt$App$2$2 = new MainActivityKt$App$2$1(this.$installConfirmation, this.$context, obj2, continuation, (byte) 3);
                mainActivityKt$App$2$2.$lifecycle = obj;
                return mainActivityKt$App$2$2;
            case 4:
                return new MainActivityKt$App$2$1(this.$lifecycle, this.$installConfirmation, this.$context, obj2, continuation, (byte) 4);
            case 5:
                return new MainActivityKt$App$2$1(this.$lifecycle, this.$installConfirmation, this.$context, obj2, continuation, (byte) 5);
            case 6:
                MainActivityKt$App$2$1 mainActivityKt$App$2$3 = new MainActivityKt$App$2$1(this.$installConfirmation, this.$context, obj2, continuation, (byte) 6);
                mainActivityKt$App$2$3.$lifecycle = obj;
                return mainActivityKt$App$2$3;
            case 7:
                return new MainActivityKt$App$2$1((File) this.$lifecycle, (RomProfile) this.$installConfirmation, (MainViewModel) obj2, this.label, (EnginePackage) this.$context, continuation);
            case 8:
                MainActivityKt$App$2$1 mainActivityKt$App$2$4 = new MainActivityKt$App$2$1((File) this.$installConfirmation, (MainViewModel) obj2, (Ref$ObjectRef) this.$context, this.label, continuation);
                mainActivityKt$App$2$4.$lifecycle = obj;
                return mainActivityKt$App$2$4;
            case 9:
                MainActivityKt$App$2$1 mainActivityKt$App$2$5 = new MainActivityKt$App$2$1((MainViewModel) obj2, (IShellBridge) this.$context, continuation, (byte) 9);
                mainActivityKt$App$2$5.$installConfirmation = obj;
                return mainActivityKt$App$2$5;
            case 10:
                MainActivityKt$App$2$1 mainActivityKt$App$2$6 = new MainActivityKt$App$2$1((MainViewModel) obj2, (List) this.$context, continuation, (byte) 10);
                mainActivityKt$App$2$6.$installConfirmation = obj;
                return mainActivityKt$App$2$6;
            case 11:
                return new MainActivityKt$App$2$1(this.$lifecycle, this.$installConfirmation, this.$context, obj2, continuation, (byte) 11);
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                return new MainActivityKt$App$2$1(this.$lifecycle, this.$installConfirmation, this.$context, obj2, continuation, (byte) 12);
            case 13:
                return new MainActivityKt$App$2$1(this.$lifecycle, this.$installConfirmation, this.$context, obj2, continuation, (byte) 13);
            case 14:
                MainActivityKt$App$2$1 mainActivityKt$App$2$7 = new MainActivityKt$App$2$1((ShellBroker) obj2, continuation);
                mainActivityKt$App$2$7.$context = obj;
                return mainActivityKt$App$2$7;
            case 15:
                return new MainActivityKt$App$2$1(this.label, (RemoteLabState) this.$lifecycle, (HapticFeedback) this.$installConfirmation, (MutableState) this.$context, (MutableState) obj2, continuation, (byte) 15);
            case 16:
                return new MainActivityKt$App$2$1(this.label, (Function1) this.$lifecycle, (Function1) this.$installConfirmation, (WorkflowState) this.$context, (MutableState) obj2, continuation, (byte) 16);
            case 17:
                MainActivityKt$App$2$1 mainActivityKt$App$2$8 = new MainActivityKt$App$2$1(this.$installConfirmation, this.$context, obj2, continuation, (byte) 17);
                mainActivityKt$App$2$8.$lifecycle = obj;
                return mainActivityKt$App$2$8;
            default:
                MainActivityKt$App$2$1 mainActivityKt$App$2$9 = new MainActivityKt$App$2$1(this.$installConfirmation, this.$context, obj2, continuation, (byte) 18);
                mainActivityKt$App$2$9.$lifecycle = obj;
                return mainActivityKt$App$2$9;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                return ((MainActivityKt$App$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 1:
                return ((MainActivityKt$App$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 2:
                return ((MainActivityKt$App$2$1) create((Function1) obj, (Continuation) obj2)).invokeSuspend(unit);
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                ((MainActivityKt$App$2$1) create((AndroidPlatformTextInputSession) obj, (Continuation) obj2)).invokeSuspend(unit);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            case 4:
                return ((MainActivityKt$App$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 5:
                return ((MainActivityKt$App$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 6:
                return ((MainActivityKt$App$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 7:
                return ((MainActivityKt$App$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 8:
                return ((MainActivityKt$App$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 9:
                return ((MainActivityKt$App$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 10:
                return ((MainActivityKt$App$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 11:
                return ((MainActivityKt$App$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                return ((MainActivityKt$App$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 13:
                return ((MainActivityKt$App$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 14:
                return ((MainActivityKt$App$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 15:
                ((MainActivityKt$App$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                return unit;
            case 16:
                ((MainActivityKt$App$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                return unit;
            case 17:
                return ((MainActivityKt$App$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            default:
                return ((MainActivityKt$App$2$1) create((SharingCommand) obj, (Continuation) obj2)).invokeSuspend(unit);
        }
    }

    /* JADX WARN: Code duplicated, block: B:213:0x0453  */
    /* JADX WARN: Code duplicated, block: B:256:0x0576  */
    /* JADX WARN: Code duplicated, block: B:285:0x0646  */
    /* JADX WARN: Code duplicated, block: B:377:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:384:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:298:0x066c -> B:299:0x066e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:300:0x0671 -> B:301:0x0674). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Function1 function1;
        Object obj2;
        Function1 function2;
        DragEvent dragEvent;
        Ref$ObjectRef ref$ObjectRef;
        Object objReceive;
        TextRange textRange;
        Object objWithContext;
        long j;
        MultiWidgetSelectionDelegate multiWidgetSelectionDelegate;
        TextLayoutResult textLayoutResult;
        Object objOnScrollCaptureImageRequest;
        File job;
        Object objCreateFailure;
        File file;
        Object objWithTimeoutOrNull;
        Object objCreateFailure2;
        Object objConnect;
        List list;
        Object objCall;
        StandaloneCoroutine standaloneCoroutine;
        StandaloneCoroutine standaloneCoroutine2;
        Object objAwaitInternal;
        Object objCreateFailure3;
        byte b = this.$r8$classId;
        byte b2 = 3;
        Object objCreateFailure4 = Unit.INSTANCE;
        Object obj3 = this.$vm;
        Continuation continuation = null;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z = this.label;
                if (z) {
                    if (z) {
                        ResultKt.throwOnFailure(obj);
                        return objCreateFailure4;
                    }
                    Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                Lifecycle lifecycle = (Lifecycle) this.$lifecycle;
                Lifecycle.State state = Lifecycle.State.DESTROYED;
                MainActivityKt$App$2$1 mainActivityKt$App$2$1 = new MainActivityKt$App$2$1(this.$installConfirmation, this.$context, obj3, (Continuation) null, (byte) 6);
                this.label = true;
                return ViewModelKt.repeatOnLifecycle(lifecycle, mainActivityKt$App$2$1, this) == coroutineSingletons ? coroutineSingletons : objCreateFailure4;
            case 1:
                Animatable animatable = (Animatable) this.$installConfirmation;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z2 = this.label;
                if (!z2) {
                    ResultKt.throwOnFailure(obj);
                    if (Intrinsics.areEqual(this.$lifecycle, animatable.targetValue$delegate.getValue())) {
                        return objCreateFailure4;
                    }
                    Animatable animatable2 = (Animatable) this.$installConfirmation;
                    Object obj4 = this.$lifecycle;
                    MutableState mutableState = (MutableState) this.$context;
                    SpringSpec springSpec = AnimateAsStateKt.defaultAnimation;
                    AnimationSpec animationSpec = (AnimationSpec) mutableState.getValue();
                    this.label = true;
                    if (Animatable.animateTo$default(animatable2, obj4, animationSpec, null, this, 12) == coroutineSingletons2) {
                        return coroutineSingletons2;
                    }
                } else {
                    if (!z2) {
                        Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                SpringSpec springSpec2 = AnimateAsStateKt.defaultAnimation;
                Function1 function3 = (Function1) ((MutableState) obj3).getValue();
                if (function3 == null) {
                    return objCreateFailure4;
                }
                function3.invoke(animatable.getValue());
                return objCreateFailure4;
            case 2:
                Ref$ObjectRef ref$ObjectRef2 = (Ref$ObjectRef) this.$context;
                CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z3 = this.label;
                if (!z3) {
                    ResultKt.throwOnFailure(obj);
                    function1 = (Function1) this.$installConfirmation;
                    obj2 = ref$ObjectRef2.element;
                    if (!(obj2 instanceof DragEvent.DragStopped) || (obj2 instanceof DragEvent.DragCancelled)) {
                        return objCreateFailure4;
                    }
                    DragEvent.DragDelta dragDelta = obj2 instanceof DragEvent.DragDelta ? (DragEvent.DragDelta) obj2 : null;
                    if (dragDelta != null) {
                        function1.invoke(dragDelta);
                    }
                    BufferedChannel bufferedChannel = ((DragGestureNode) obj3).channel;
                    if (bufferedChannel != null) {
                        this.$installConfirmation = function1;
                        this.$lifecycle = ref$ObjectRef2;
                        this.label = true;
                        objReceive = bufferedChannel.receive(this);
                        if (objReceive == coroutineSingletons3) {
                            return coroutineSingletons3;
                        }
                        function2 = function1;
                        ref$ObjectRef = ref$ObjectRef2;
                    } else {
                        function2 = function1;
                        dragEvent = null;
                        ref$ObjectRef = ref$ObjectRef2;
                    }
                    ref$ObjectRef.element = dragEvent;
                    function1 = function2;
                    obj2 = ref$ObjectRef2.element;
                    if (obj2 instanceof DragEvent.DragStopped) {
                        return objCreateFailure4;
                    }
                    return objCreateFailure4;
                }
                if (!z3) {
                    Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Ref$ObjectRef ref$ObjectRef3 = (Ref$ObjectRef) this.$lifecycle;
                Function1 function4 = (Function1) this.$installConfirmation;
                ResultKt.throwOnFailure(obj);
                function2 = function4;
                ref$ObjectRef = ref$ObjectRef3;
                objReceive = obj;
                dragEvent = (DragEvent) objReceive;
                ref$ObjectRef.element = dragEvent;
                function1 = function2;
                obj2 = ref$ObjectRef2.element;
                if (obj2 instanceof DragEvent.DragStopped) {
                    return objCreateFailure4;
                }
                return objCreateFailure4;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z4 = this.label;
                if (!z4) {
                    ResultKt.throwOnFailure(obj);
                    MainActivityKt$App$7$1 mainActivityKt$App$7$1 = new MainActivityKt$App$7$1(this.$lifecycle, this.$installConfirmation, this.$context, obj3, (Continuation) null, (byte) 4);
                    this.label = true;
                    if (DelayKt.coroutineScope(mainActivityKt$App$7$1, this) == coroutineSingletons4) {
                        return coroutineSingletons4;
                    }
                } else {
                    if (!z4) {
                        Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$3();
                return null;
            case 4:
                Ref$ObjectRef ref$ObjectRef4 = (Ref$ObjectRef) this.$context;
                Ref$ObjectRef ref$ObjectRef5 = (Ref$ObjectRef) this.$installConfirmation;
                Ref$LongRef ref$LongRef = (Ref$LongRef) obj3;
                SelectionManager selectionManager = (SelectionManager) this.$lifecycle;
                SelectionRegistrarImpl selectionRegistrarImpl = selectionManager.selectionRegistrar;
                CoroutineSingletons coroutineSingletons5 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z5 = this.label;
                if (!z5) {
                    ResultKt.throwOnFailure(obj);
                    PlatformSelectionBehaviorsImpl platformSelectionBehaviorsImpl = selectionManager.platformSelectionBehaviors;
                    if (platformSelectionBehaviorsImpl != null) {
                        CharSequence charSequence = (CharSequence) ref$ObjectRef5.element;
                        long j2 = ((TextRange) ref$ObjectRef4.element).packedValue;
                        this.label = true;
                        objWithContext = (charSequence.length() == 0 || TextRange.m554getCollapsedimpl(j2)) ? null : DelayKt.withContext(platformSelectionBehaviorsImpl.coroutineContext, new MainViewModel$sendTicketReply$1(platformSelectionBehaviorsImpl, new PlatformSelectionBehaviorsImpl$suggestSelectionForLongPressOrDoubleClick$2(j2, platformSelectionBehaviorsImpl, charSequence, null), continuation, b2), this);
                        if (objWithContext == coroutineSingletons5) {
                            return coroutineSingletons5;
                        }
                    } else {
                        textRange = null;
                    }
                    if (textRange != null) {
                        return objCreateFailure4;
                    }
                    j = textRange.packedValue;
                    if (!TextRange.m552equalsimpl(j, ref$ObjectRef4.element) || (multiWidgetSelectionDelegate = (MultiWidgetSelectionDelegate) selectionRegistrarImpl._selectableMap.get(ref$LongRef.element)) == null || multiWidgetSelectionDelegate.getText() != ref$ObjectRef5.element || (textLayoutResult = (TextLayoutResult) multiWidgetSelectionDelegate.layoutResultCallback.invoke()) == null) {
                        return objCreateFailure4;
                    }
                    int i = (int) (j >> 32);
                    Selection.AnchorInfo anchorInfo = new Selection.AnchorInfo(SimpleLayoutKt.getTextDirectionForOffset(textLayoutResult, i), i, ref$LongRef.element);
                    int i2 = (int) (j & 4294967295L);
                    ResolvedTextDirection textDirectionForOffset = SimpleLayoutKt.getTextDirectionForOffset(textLayoutResult, i2);
                    long j3 = ref$LongRef.element;
                    Selection selection = new Selection(anchorInfo, new Selection.AnchorInfo(textDirectionForOffset, i2, j3), false);
                    MutableLongObjectMap mutableLongObjectMap = LongObjectMapKt.EmptyLongObjectMap;
                    MutableLongObjectMap mutableLongObjectMap2 = new MutableLongObjectMap();
                    mutableLongObjectMap2.set(j3, selection);
                    selectionRegistrarImpl.subselections$delegate.setValue(mutableLongObjectMap2);
                    selectionManager.onSelectionChange.invoke(selection);
                    selectionManager.previousSelectionLayout = null;
                    return objCreateFailure4;
                }
                if (!z5) {
                    Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                objWithContext = obj;
                textRange = (TextRange) objWithContext;
                if (textRange != null) {
                    return objCreateFailure4;
                }
                j = textRange.packedValue;
                return TextRange.m552equalsimpl(j, ref$ObjectRef4.element) ? objCreateFailure4 : objCreateFailure4;
            case 5:
                CoroutineSingletons coroutineSingletons6 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z6 = this.label;
                if (!z6) {
                    ResultKt.throwOnFailure(obj);
                    ComposeScrollCaptureCallback composeScrollCaptureCallback = (ComposeScrollCaptureCallback) this.$lifecycle;
                    ScrollCaptureSession scrollCaptureSession = (ScrollCaptureSession) this.$installConfirmation;
                    Rect rect = (Rect) this.$context;
                    IntRect intRect = new IntRect(rect.left, rect.top, rect.right, rect.bottom);
                    this.label = true;
                    objOnScrollCaptureImageRequest = composeScrollCaptureCallback.onScrollCaptureImageRequest(scrollCaptureSession, intRect, this);
                    if (objOnScrollCaptureImageRequest == coroutineSingletons6) {
                        return coroutineSingletons6;
                    }
                } else {
                    if (!z6) {
                        Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    objOnScrollCaptureImageRequest = obj;
                }
                ((Consumer) obj3).accept(ColorKt.toAndroidRect((IntRect) objOnScrollCaptureImageRequest));
                return objCreateFailure4;
            case 6:
                CoroutineSingletons coroutineSingletons7 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z7 = this.label;
                if (z7) {
                    if (z7) {
                        ResultKt.throwOnFailure(obj);
                        return objCreateFailure4;
                    }
                    Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                ConnectionPool connectionPoolSnapshotFlow = Updater.snapshotFlow(new MainViewModel$$ExternalSyntheticLambda3((byte) 12));
                ManagedActivityResultLauncher managedActivityResultLauncher = (ManagedActivityResultLauncher) this.$installConfirmation;
                Context context = (Context) this.$context;
                MainActivityKt$App$2$1$1$2 mainActivityKt$App$2$1$1$2 = new MainActivityKt$App$2$1$1$2((byte) 0);
                mainActivityKt$App$2$1$1$2.$installConfirmation = managedActivityResultLauncher;
                mainActivityKt$App$2$1$1$2.$context = context;
                mainActivityKt$App$2$1$1$2.$vm = (MainViewModel) obj3;
                VarHandle.storeStoreFence();
                this.$lifecycle = null;
                this.label = true;
                return connectionPoolSnapshotFlow.collect(mainActivityKt$App$2$1$1$2, this) == coroutineSingletons7 ? coroutineSingletons7 : objCreateFailure4;
            case 7:
                MainViewModel mainViewModel = (MainViewModel) obj3;
                RomProfile romProfile = (RomProfile) this.$installConfirmation;
                CoroutineSingletons coroutineSingletons8 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                File fileCreatePinnedJob = (File) this.$lifecycle;
                if (fileCreatePinnedJob != null) {
                    SimUpgrade simUpgrade = JobStore.Companion;
                    if (SimUpgrade.canRestagePaidPreWritePackage(romProfile, fileCreatePinnedJob)) {
                        mainViewModel.refreshPinnedUeRoot(romProfile, fileCreatePinnedJob);
                    } else {
                        fileCreatePinnedJob = mainViewModel.createPinnedJob(mainViewModel.getInfo().slot, this.label, mainViewModel.getRescueEnabled(), romProfile);
                    }
                } else {
                    fileCreatePinnedJob = mainViewModel.createPinnedJob(mainViewModel.getInfo().slot, this.label, mainViewModel.getRescueEnabled(), romProfile);
                }
                EnginePackage enginePackage = (EnginePackage) this.$context;
                if (enginePackage != null) {
                    JobStore jobStore = mainViewModel.sessionStateStore.jobStore(romProfile);
                    JobStore$$ExternalSyntheticLambda2 jobStore$$ExternalSyntheticLambda2 = new JobStore$$ExternalSyntheticLambda2((byte) 17);
                    jobStore$$ExternalSyntheticLambda2.f$0 = jobStore;
                    jobStore$$ExternalSyntheticLambda2.f$1 = fileCreatePinnedJob;
                    jobStore$$ExternalSyntheticLambda2.f$2 = enginePackage;
                    VarHandle.storeStoreFence();
                    JobStore.withLock(fileCreatePinnedJob, jobStore$$ExternalSyntheticLambda2);
                }
                return fileCreatePinnedJob;
            case 8:
                CoroutineSingletons coroutineSingletons9 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                File file2 = (File) this.$installConfirmation;
                MainViewModel mainViewModel2 = (MainViewModel) obj3;
                Ref$ObjectRef ref$ObjectRef6 = (Ref$ObjectRef) this.$context;
                boolean z8 = this.label;
                try {
                    File file3 = new File(file2, "boot-check.token");
                    mainViewModel2.getClass();
                    String fileTextSafely = MainViewModel.readFileTextSafely(file3, 4096);
                    IShellBridge iShellBridge = (IShellBridge) ref$ObjectRef6.element;
                    if (!z8 && fileTextSafely != null && !StringsKt.isBlank(fileTextSafely) && iShellBridge != null && iShellBridge.rootAvailable()) {
                        ServiceClient serviceClient = mainViewModel2.getServiceClient();
                        RomProfile profile = mainViewModel2.getProfile();
                        String strDeviceBinding = iShellBridge.deviceBinding();
                        strDeviceBinding.getClass();
                        JSONObject jSONObjectPut = new JSONObject().put("phase", "boot-check-finished").put("tokenId", fileTextSafely);
                        jSONObjectPut.getClass();
                        ServiceClient.request$default(serviceClient, file2, profile, strDeviceBinding, "status", jSONObjectPut, false, null, 96);
                    }
                    break;
                } catch (Throwable th) {
                    objCreateFailure4 = ResultKt.createFailure(th);
                }
                return Result.m690boximpl(objCreateFailure4);
            case 9:
                MainViewModel mainViewModel3 = (MainViewModel) obj3;
                CoroutineSingletons coroutineSingletons10 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z9 = this.label;
                if (!z9) {
                    ResultKt.throwOnFailure(obj);
                    job = mainViewModel3.getJob();
                    int i3 = mainViewModel3.bootCount;
                    if (job == null) {
                        Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
                        return null;
                    }
                    try {
                        objCreateFailure = Boolean.valueOf(!Files.notExists(new File(job, "written.boot-count").toPath(), LinkOption.NOFOLLOW_LINKS));
                        break;
                    } catch (Throwable th2) {
                        objCreateFailure = ResultKt.createFailure(th2);
                    }
                    Object obj5 = Boolean.FALSE;
                    if (objCreateFailure instanceof Result.Failure) {
                        objCreateFailure = obj5;
                    }
                    if (!((Boolean) objCreateFailure).booleanValue()) {
                        SimUpgrade simUpgrade2 = JobStore.Companion;
                        SimUpgrade.atomic(new File(job, "written.boot-count"), String.valueOf(i3));
                    }
                    if (!mainViewModel3.getStore().beginReboot(job, i3)) {
                        Util$$ExternalSyntheticLambda2.m$1("Restart request is already pending");
                        return null;
                    }
                    MainViewModel$$ExternalSyntheticLambda4 mainViewModel$$ExternalSyntheticLambda4 = new MainViewModel$$ExternalSyntheticLambda4((byte) 24);
                    mainViewModel$$ExternalSyntheticLambda4.f$0 = mainViewModel3;
                    VarHandle.storeStoreFence();
                    mainViewModel3.postMain(mainViewModel$$ExternalSyntheticLambda4);
                    if (mainViewModel3.getCmtopus()) {
                        try {
                            MainViewModel$selectRescue$1.AnonymousClass1 anonymousClass1 = new MainViewModel$selectRescue$1.AnonymousClass1(mainViewModel3, job, continuation, b2);
                            this.$installConfirmation = null;
                            this.$lifecycle = job;
                            this.label = true;
                            objWithTimeoutOrNull = DelayKt.withTimeoutOrNull(4000L, anonymousClass1, this);
                            if (objWithTimeoutOrNull == coroutineSingletons10) {
                                return coroutineSingletons10;
                            }
                            file = job;
                        } catch (Throwable th3) {
                            th = th3;
                            file = job;
                            ResultKt.createFailure(th);
                        }
                    }
                    return ((IShellBridge) this.$context).dispatchCommittedWipeReboot(job.getAbsolutePath(), mainViewModel3.getProfile().hash);
                }
                if (!z9) {
                    Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                file = (File) this.$lifecycle;
                try {
                    ResultKt.throwOnFailure(obj);
                    objWithTimeoutOrNull = obj;
                } catch (Throwable th4) {
                    th = th4;
                    ResultKt.createFailure(th);
                }
                job = file;
                return ((IShellBridge) this.$context).dispatchCommittedWipeReboot(job.getAbsolutePath(), mainViewModel3.getProfile().hash);
            case 10:
                CoroutineSingletons coroutineSingletons11 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z10 = this.label;
                try {
                    if (!z10) {
                        ResultKt.throwOnFailure(obj);
                        MainViewModel mainViewModel4 = (MainViewModel) obj3;
                        List list2 = (List) this.$context;
                        ShellBroker shellBroker = mainViewModel4.broker;
                        this.$installConfirmation = null;
                        this.$lifecycle = list2;
                        this.label = true;
                        AtomicInteger atomicInteger = ShellBroker.workerSeq;
                        objConnect = shellBroker.connect(null, this);
                        if (objConnect == coroutineSingletons11) {
                            return coroutineSingletons11;
                        }
                        list = list2;
                    } else {
                        if (!z10) {
                            Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        list = (List) this.$lifecycle;
                        ResultKt.throwOnFailure(obj);
                        objConnect = obj;
                    }
                    objCreateFailure2 = new JSONObject(((IShellBridge) objConnect).restoreOplusExSystemServicePostboot(!list.isEmpty()));
                    break;
                } catch (Throwable th5) {
                    objCreateFailure2 = ResultKt.createFailure(th5);
                }
                if (objCreateFailure2 instanceof Result.Failure) {
                    return null;
                }
                return objCreateFailure2;
            case 11:
                Dispatcher dispatcher = (Dispatcher) this.$context;
                FlashLaunchCoordinator flashLaunchCoordinator = (FlashLaunchCoordinator) this.$installConfirmation;
                MainViewModel$jobReconciler$1 mainViewModel$jobReconciler$1 = flashLaunchCoordinator.observer;
                CoroutineSingletons coroutineSingletons12 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z11 = this.label;
                if (!z11) {
                    ResultKt.throwOnFailure(obj);
                    if (Intrinsics.areEqual((String) this.$lifecycle, "revert")) {
                        mainViewModel$jobReconciler$1.onVivoRfLiveLog("Đang dọn sạch tệp tạm cho Play Integrity...");
                    } else {
                        flashLaunchCoordinator.device.maybeRunBundledVivoZaloAudioFix((IShellBridge) dispatcher.readyAsyncCalls, "rf_upgrade");
                        mainViewModel$jobReconciler$1.onVivoRfLiveLog("Đang chuẩn hóa định vị GPS & dọn sạch tệp tạm cho Play Integrity...");
                    }
                    MainViewModel$$ExternalSyntheticLambda26 mainViewModel$$ExternalSyntheticLambda26 = new MainViewModel$$ExternalSyntheticLambda26((byte) 25);
                    mainViewModel$$ExternalSyntheticLambda26.f$0 = (File) obj3;
                    VarHandle.storeStoreFence();
                    this.label = true;
                    objCall = dispatcher.call(mainViewModel$$ExternalSyntheticLambda26, this);
                    if (objCall == coroutineSingletons12) {
                        return coroutineSingletons12;
                    }
                } else {
                    if (!z11) {
                        Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    objCall = obj;
                }
                String str = (String) objCall;
                mainViewModel$jobReconciler$1.onLog("VIVO_RF_UPGRADE_ROOT_PURGED " + str);
                return str;
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                ReconcileInput reconcileInput = (ReconcileInput) obj3;
                JobReconciler jobReconciler = (JobReconciler) this.$lifecycle;
                CoroutineSingletons coroutineSingletons13 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z12 = this.label;
                if (z12) {
                    if (z12) {
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                SessionStateStore sessionStateStore = jobReconciler.sessionStateStore;
                RomProfile romProfile2 = (RomProfile) this.$installConfirmation;
                DeviceInfo deviceInfo = (DeviceInfo) this.$context;
                int i4 = reconcileInput.bootCount;
                WorkerObservation workerObservation = jobReconciler.getWorkerObservation();
                String engineBootStamp = jobReconciler.getEngineBootStamp();
                Regex regex = SessionLedger.HEX64;
                SessionDiskRequest sessionDiskRequest = new SessionDiskRequest(romProfile2, deviceInfo, i4, workerObservation, engineBootStamp, SessionLedger.currentBootStamp(), reconcileInput.ueChannel, reconcileInput.ueKernelRoots, false);
                this.label = true;
                Object diskSnapshot = sessionStateStore.readDiskSnapshot(sessionDiskRequest, this);
                return diskSnapshot == coroutineSingletons13 ? coroutineSingletons13 : diskSnapshot;
            case 13:
                CoroutineSingletons coroutineSingletons14 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z13 = this.label;
                if (!z13) {
                    ResultKt.throwOnFailure(obj);
                    this.label = true;
                    return ((PaymentOrderMonitor) this.$lifecycle).runWakeupLoop((String) this.$installConfirmation, (MainViewModel$$ExternalSyntheticLambda4) this.$context, (MainViewModel$$ExternalSyntheticLambda4) obj3, this) == coroutineSingletons14 ? coroutineSingletons14 : objCreateFailure4;
                }
                if (z13) {
                    ResultKt.throwOnFailure(obj);
                    return objCreateFailure4;
                }
                Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 14:
                ShellBroker shellBroker2 = (ShellBroker) obj3;
                CoroutineScope coroutineScope = (CoroutineScope) this.$context;
                CoroutineSingletons coroutineSingletons15 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z14 = this.label;
                if (!z14) {
                    ResultKt.throwOnFailure(obj);
                    CompletableDeferredImpl completableDeferredImplCompletableDeferred$default = DelayKt.CompletableDeferred$default();
                    byte b3 = 5;
                    StandaloneCoroutine standaloneCoroutineLaunch$default = DelayKt.launch$default(coroutineScope, null, new ShellBroker$connect$3$2(shellBroker2, (Object) completableDeferredImplCompletableDeferred$default, continuation, b3), 3);
                    StandaloneCoroutine standaloneCoroutineLaunch$default2 = DelayKt.launch$default(coroutineScope, null, new MainViewModel$activate$4$recoveryService$1(completableDeferredImplCompletableDeferred$default, shellBroker2, continuation, b3), 3);
                    try {
                        this.$context = null;
                        this.$lifecycle = standaloneCoroutineLaunch$default;
                        this.$installConfirmation = standaloneCoroutineLaunch$default2;
                        this.label = true;
                        objAwaitInternal = completableDeferredImplCompletableDeferred$default.awaitInternal(this);
                        if (objAwaitInternal == coroutineSingletons15) {
                            return coroutineSingletons15;
                        }
                        standaloneCoroutine = standaloneCoroutineLaunch$default2;
                        standaloneCoroutine2 = standaloneCoroutineLaunch$default;
                    } catch (Throwable th6) {
                        th = th6;
                        standaloneCoroutine = standaloneCoroutineLaunch$default2;
                        standaloneCoroutine2 = standaloneCoroutineLaunch$default;
                        standaloneCoroutine2.cancel(null);
                        standaloneCoroutine.cancel(null);
                        throw th;
                    }
                } else {
                    if (!z14) {
                        Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    standaloneCoroutine = (StandaloneCoroutine) this.$installConfirmation;
                    standaloneCoroutine2 = (StandaloneCoroutine) this.$lifecycle;
                    try {
                        ResultKt.throwOnFailure(obj);
                        objAwaitInternal = obj;
                    } catch (Throwable th7) {
                        th = th7;
                        standaloneCoroutine2.cancel(null);
                        standaloneCoroutine.cancel(null);
                        throw th;
                    }
                }
                Integer num = (Integer) objAwaitInternal;
                standaloneCoroutine2.cancel(null);
                standaloneCoroutine.cancel(null);
                return num;
            case 15:
                MutableState mutableState2 = (MutableState) this.$context;
                CoroutineSingletons coroutineSingletons16 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                boolean z15 = this.label;
                if (z15 && !((Boolean) mutableState2.getValue()).booleanValue() && !((RemoteLabState) this.$lifecycle).getActive()) {
                    ((MutableState) obj3).setValue(Boolean.FALSE);
                    ((HapticFeedback) this.$installConfirmation).mo417performHapticFeedbackCdsT49E(6);
                }
                mutableState2.setValue(Boolean.valueOf(z15));
                return objCreateFailure4;
            case 16:
                CoroutineSingletons coroutineSingletons17 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                if (this.label) {
                    TextStyle textStyle = WorkflowUiKt.Tabular;
                    if (((Lifecycle.State) ((MutableState) obj3).getValue()) == Lifecycle.State.RESUMED) {
                        ((Function1) this.$lifecycle).invoke(JourneyEvent.MarkOrderInitAttempted.INSTANCE);
                        ((Function1) this.$installConfirmation).invoke(((WorkflowState) this.$context).isIntl() ? UiAction.CreateUsdtOrder.INSTANCE : UiAction.CreateOrder.INSTANCE);
                    }
                }
                return objCreateFailure4;
            case 17:
                WorkflowState workflowState = (WorkflowState) this.$context;
                CoroutineSingletons coroutineSingletons18 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z16 = this.label;
                if (!z16) {
                    ResultKt.throwOnFailure(obj);
                    if (((Journey) this.$installConfirmation) != Journey.Activate || workflowState.isIntl()) {
                        return objCreateFailure4;
                    }
                    ServiceReceipt serviceReceipt = workflowState.serviceReceipt;
                    String str2 = serviceReceipt != null ? serviceReceipt.qrExpiresAt : null;
                    if (str2 == null) {
                        str2 = "";
                    }
                    if (StringsKt.isBlank(str2)) {
                        return objCreateFailure4;
                    }
                    try {
                        objCreateFailure3 = new Long(Instant.parse(str2).toEpochMilli());
                    } catch (Throwable th8) {
                        objCreateFailure3 = ResultKt.createFailure(th8);
                    }
                    if (objCreateFailure3 instanceof Result.Failure) {
                        objCreateFailure3 = null;
                    }
                    Long l = (Long) objCreateFailure3;
                    if (l == null) {
                        return objCreateFailure4;
                    }
                    long jLongValue = l.longValue() - System.currentTimeMillis();
                    if (jLongValue > 0) {
                        this.$lifecycle = null;
                        this.label = true;
                        if (DelayKt.delay(jLongValue + 50, this) == coroutineSingletons18) {
                            return coroutineSingletons18;
                        }
                    }
                    break;
                } else {
                    if (!z16) {
                        Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                TextStyle textStyle2 = WorkflowUiKt.Tabular;
                ((MutableState) obj3).setValue(Long.valueOf(jCurrentTimeMillis));
                return objCreateFailure4;
            default:
                StateFlowImpl stateFlowImpl = (StateFlowImpl) this.$context;
                CoroutineSingletons coroutineSingletons19 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z17 = this.label;
                if (!z17) {
                    ResultKt.throwOnFailure(obj);
                    int iOrdinal = ((SharingCommand) this.$lifecycle).ordinal();
                    if (iOrdinal == 0) {
                        Flow flow = (Flow) this.$installConfirmation;
                        this.label = true;
                        return flow.collect(stateFlowImpl, this) == coroutineSingletons19 ? coroutineSingletons19 : objCreateFailure4;
                    }
                    if (iOrdinal == 1) {
                        return objCreateFailure4;
                    }
                    if (iOrdinal == 2) {
                        Float f = (Float) obj3;
                        if (f == StateFlowKt.NO_VALUE) {
                            throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
                        }
                        stateFlowImpl.updateState(null, f);
                        return objCreateFailure4;
                    }
                    ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                } else {
                    if (z17) {
                        ResultKt.throwOnFailure(obj);
                        return objCreateFailure4;
                    }
                    Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainActivityKt$App$2$1(ShellBroker shellBroker, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 14;
        this.$vm = shellBroker;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainActivityKt$App$2$1(File file, MainViewModel mainViewModel, Ref$ObjectRef ref$ObjectRef, boolean z, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 8;
        this.$installConfirmation = file;
        this.$vm = mainViewModel;
        this.$context = ref$ObjectRef;
        this.label = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainActivityKt$App$2$1(MainViewModel mainViewModel, Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$vm = mainViewModel;
        this.$context = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainActivityKt$App$2$1(Object obj, Object obj2, Object obj3, Object obj4, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$lifecycle = obj;
        this.$installConfirmation = obj2;
        this.$context = obj3;
        this.$vm = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainActivityKt$App$2$1(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$installConfirmation = obj;
        this.$context = obj2;
        this.$vm = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainActivityKt$App$2$1(Ref$ObjectRef ref$ObjectRef, DragGestureNode dragGestureNode, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 2;
        this.$context = ref$ObjectRef;
        this.$vm = dragGestureNode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainActivityKt$App$2$1(boolean z, Object obj, Object obj2, Object obj3, MutableState mutableState, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.label = z;
        this.$lifecycle = obj;
        this.$installConfirmation = obj2;
        this.$context = obj3;
        this.$vm = mutableState;
    }
}
