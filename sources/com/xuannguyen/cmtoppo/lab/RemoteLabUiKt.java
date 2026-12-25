package com.xuannguyen.cmtoppo.lab;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts$OpenDocument;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.ArcSplineKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt$$ExternalSyntheticLambda1;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.layout.Arrangement$Top$1;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeElement;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.material3.internal.AccessibilityUtilKt$$ExternalSyntheticLambda0;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Recomposer$$ExternalSyntheticLambda4;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusTraversalKt;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.DelegatingSoftwareKeyboardController;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import androidx.compose.ui.text.MultiParagraph$$ExternalSyntheticLambda0;
import androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda3;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.DpKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import androidx.tracing.Trace;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.MainActivity;
import com.xuannguyen.cmtoppo.MainActivityKt$App$2$1;
import com.xuannguyen.cmtoppo.MainActivityKt$App$7$1;
import com.xuannguyen.cmtoppo.MainViewModel$activate$4$response$1;
import com.xuannguyen.cmtoppo.MainViewModel$bridge$16$1;
import com.xuannguyen.cmtoppo.MainViewModel$checkWorker$1;
import com.xuannguyen.cmtoppo.core.ConnectionSetup;
import com.xuannguyen.cmtoppo.core.JobReconciler;
import com.xuannguyen.cmtoppo.core.JobStore$$ExternalSyntheticLambda2;
import com.xuannguyen.cmtoppo.core.RootLog$$ExternalSyntheticLambda0;
import com.xuannguyen.cmtoppo.core.ShellBridge$$ExternalSyntheticLambda18;
import com.xuannguyen.cmtoppo.core.ShellConnection;
import com.xuannguyen.cmtoppo.ui.Cta$$ExternalSyntheticLambda0;
import com.xuannguyen.cmtoppo.ui.KitKt;
import com.xuannguyen.cmtoppo.ui.KitKt$$ExternalSyntheticLambda14;
import com.xuannguyen.cmtoppo.ui.KitKt$$ExternalSyntheticLambda15;
import com.xuannguyen.cmtoppo.ui.UeWorkflowUiKt;
import com.xuannguyen.cmtoppo.ui.UiAction;
import com.xuannguyen.cmtoppo.ui.WorkflowState;
import com.xuannguyen.cmtoppo.ui.WorkflowUiKt$$ExternalSyntheticLambda148;
import com.xuannguyen.cmtoppo.ui.WorkflowUiKt$$ExternalSyntheticLambda158;
import com.xuannguyen.cmtoppo.ui.WorkflowUiKt$$ExternalSyntheticLambda183;
import com.xuannguyen.cmtoppo.ui.WorkflowUiKt$$ExternalSyntheticLambda218;
import com.xuannguyen.cmtoppo.ui.WorkflowUiKt$$ExternalSyntheticLambda26;
import com.xuannguyen.cmtoppo.ui.WorkflowUiKt$$ExternalSyntheticLambda68;
import com.xuannguyen.cmtoppo.ui.WorkflowUiKt$$ExternalSyntheticLambda72;
import com.xuannguyen.cmtoppo.ui.WorkflowUiKt$$ExternalSyntheticLambda94;
import com.xuannguyen.cmtoppo.ui.WorkflowUiKt$$ExternalSyntheticLambda98;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import io.github.muntashirakon.adb.AdbAuthenticationFailedException;
import io.github.muntashirakon.adb.AdbConnection;
import io.github.muntashirakon.adb.AdbPairingRequiredException;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Locale;
import javax.net.ssl.SSLException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.ReversedListReadOnly;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.math.MathKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlowImpl;
import okhttp3.MediaType;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.conscrypt.PSKKeyManager;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class RemoteLabUiKt {
    public static final ComposableLambdaImpl lambda$2083947386 = new ComposableLambdaImpl(2083947386, new AccessibilityUtilKt$$ExternalSyntheticLambda0(7), false);
    public static final ComposableLambdaImpl lambda$1796585965 = new ComposableLambdaImpl(1796585965, new AccessibilityUtilKt$$ExternalSyntheticLambda0(11), false);
    public static final ComposableLambdaImpl lambda$750774577 = new ComposableLambdaImpl(750774577, new SaversKt$$ExternalSyntheticLambda3(27), false);
    public static final ComposableLambdaImpl lambda$228633863 = new ComposableLambdaImpl(228633863, new SaversKt$$ExternalSyntheticLambda3(28), false);
    public static final ComposableLambdaImpl lambda$1768946193 = new ComposableLambdaImpl(1768946193, new AccessibilityUtilKt$$ExternalSyntheticLambda0(12), false);
    public static final ComposableLambdaImpl lambda$811204243 = new ComposableLambdaImpl(811204243, new AccessibilityUtilKt$$ExternalSyntheticLambda0(13), false);

    /* JADX INFO: renamed from: lambda$-2033563056, reason: not valid java name */
    public static final ComposableLambdaImpl f29lambda$2033563056 = new ComposableLambdaImpl(-2033563056, new AccessibilityUtilKt$$ExternalSyntheticLambda0(14), false);

    /* JADX INFO: renamed from: lambda$-607767606, reason: not valid java name */
    public static final ComposableLambdaImpl f30lambda$607767606 = new ComposableLambdaImpl(-607767606, new AccessibilityUtilKt$$ExternalSyntheticLambda0(15), false);
    public static final ComposableLambdaImpl lambda$1496632597 = new ComposableLambdaImpl(1496632597, new SaversKt$$ExternalSyntheticLambda3(26), false);

    /* JADX INFO: renamed from: lambda$-1750868324, reason: not valid java name */
    public static final ComposableLambdaImpl f27lambda$1750868324 = new ComposableLambdaImpl(-1750868324, new AccessibilityUtilKt$$ExternalSyntheticLambda0(8), false);

    /* JADX INFO: renamed from: lambda$-127634046, reason: not valid java name */
    public static final ComposableLambdaImpl f26lambda$127634046 = new ComposableLambdaImpl(-127634046, new AccessibilityUtilKt$$ExternalSyntheticLambda0(9), false);

    /* JADX INFO: renamed from: lambda$-1887723564, reason: not valid java name */
    public static final ComposableLambdaImpl f28lambda$1887723564 = new ComposableLambdaImpl(-1887723564, new AccessibilityUtilKt$$ExternalSyntheticLambda0(10), false);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ActiveStatusRow-XO-JAsU, reason: not valid java name */
    public static final void m671ActiveStatusRowXOJAsU(String str, String str2, long j, Composer composer, int i) {
        String str3;
        ComposerImpl composerImpl;
        long j2 = j;
        ComposerImpl composerImpl2 = (ComposerImpl) composer;
        composerImpl2.startRestartGroup(301252808);
        int i2 = (composerImpl2.changed(str) ? 4 : 2) | i | (composerImpl2.changed(str2) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= composerImpl2.changed(j2) ? PSKKeyManager.MAX_KEY_LENGTH_BYTES : 128;
        }
        if (composerImpl2.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierM120paddingVpY3zN4$default = OffsetKt.m120paddingVpY3zN4$default(SizeKt.fillMaxWidth(companion, 1.0f), 0.0f, 2.0f, 1);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.SpaceBetween, Alignment.Companion.CenterVertically, composerImpl2, 54);
            int iHashCode = Long.hashCode(composerImpl2.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl2.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl2, modifierM120paddingVpY3zN4$default);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            composerImpl2.startReusableNode();
            if (composerImpl2.inserting) {
                composerImpl2.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl2.useNode();
            }
            Updater.m259setimpl(composerImpl2, rowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            Updater.m257initimpl(composerImpl2, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
            Updater.m258reconcileimpl(composerImpl2, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
            Updater.m259setimpl(composerImpl2, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
            int i3 = i2;
            TextKt.m246TextNvy7gAk(str, OffsetKt.m122paddingqDBjuR0$default(companion, 0.0f, 0.0f, 12.0f, 0.0f, 11), ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((Typography) composerImpl2.consume(staticProvidableCompositionLocal)).bodyMedium, composerImpl2, (i2 & 14) | 432, 24576, 114680);
            j2 = j;
            str3 = str2;
            TextKt.m246TextNvy7gAk(str3, new LayoutWeightElement(1.0f, false), j2, 0L, FontWeight.SemiBold, null, 0L, TextAlign.m582boximpl(6), 0L, 0, false, 0, 0, TextStyle.m560copyp1EtxEg$default(((Typography) composerImpl2.consume(staticProvidableCompositionLocal)).bodyMedium, 0L, 0L, null, null, 0L, 0L, null, 16777151), composerImpl2, ((i3 >> 3) & 14) | 1572864 | (i3 & 896), 0, 129976);
            composerImpl = composerImpl2;
            composerImpl.end(true);
        } else {
            str3 = str2;
            composerImpl = composerImpl2;
            composerImpl.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            RemoteLabUiKt$$ExternalSyntheticLambda65 remoteLabUiKt$$ExternalSyntheticLambda65 = new RemoteLabUiKt$$ExternalSyntheticLambda65((byte) 0);
            remoteLabUiKt$$ExternalSyntheticLambda65.f$0 = str;
            remoteLabUiKt$$ExternalSyntheticLambda65.f$1 = str3;
            remoteLabUiKt$$ExternalSyntheticLambda65.f$2 = j2;
            remoteLabUiKt$$ExternalSyntheticLambda65.f$3 = i;
            VarHandle.storeStoreFence();
            recomposeScopeImplEndRestartGroup.block = remoteLabUiKt$$ExternalSyntheticLambda65;
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x016e  */
    /* JADX WARN: Code duplicated, block: B:46:0x01a9  */
    public static final void ActiveSupportBody(RemoteLabState remoteLabState, boolean z, Function0 function0, Function0 function1, Composer composer, int i) {
        byte b;
        boolean z2;
        Pair pair;
        Pair pair2;
        boolean z3;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-720362654);
        int i2 = i | (composerImpl.changedInstance(remoteLabState) ? 4 : 2) | (composerImpl.changed(z) ? 32 : 16) | (composerImpl.changedInstance(function0) ? PSKKeyManager.MAX_KEY_LENGTH_BYTES : 128) | (composerImpl.changedInstance(function1) ? 2048 : 1024);
        if (composerImpl.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            boolean z4 = remoteLabState.phase == RemoteLabPhase.Connected;
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
            RoundedCornerShape roundedCornerShape = ShapeKt.CardShape;
            long j = ColorKt.CanvasSurface;
            WorkflowUiKt$$ExternalSyntheticLambda218 workflowUiKt$$ExternalSyntheticLambda218 = new WorkflowUiKt$$ExternalSyntheticLambda218((byte) 3);
            workflowUiKt$$ExternalSyntheticLambda218.f$0 = z4;
            workflowUiKt$$ExternalSyntheticLambda218.f$1 = remoteLabState;
            VarHandle.storeStoreFence();
            boolean z5 = z4;
            b = 1;
            SurfaceKt.m242SurfaceT9BRK9s(modifierFillMaxWidth, roundedCornerShape, j, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(-1235880217, workflowUiKt$$ExternalSyntheticLambda218, composerImpl), composerImpl, 12583302, 120);
            int iOrdinal = remoteLabState.postbootReadiness.ordinal();
            if (iOrdinal == 0) {
                z2 = false;
                composerImpl.startReplaceGroup(-778678272);
                pair = new Pair(DpKt.stringResource(R.string.remote_lab_postboot_disabled, composerImpl), Color.m345boximpl(ColorKt.Muted));
                composerImpl.end(false);
            } else if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    z2 = false;
                    composerImpl.startReplaceGroup(-778685664);
                    pair = new Pair(DpKt.stringResource(R.string.remote_lab_postboot_unlock, composerImpl), Color.m345boximpl(ColorKt.Success));
                    composerImpl.end(false);
                } else if (iOrdinal != 3) {
                    composerImpl.startReplaceGroup(-778691286);
                    composerImpl.end(false);
                    ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                    return;
                } else {
                    composerImpl.startReplaceGroup(-778681783);
                    pair2 = new Pair(DpKt.stringResource(R.string.remote_lab_postboot_perm_monitoring, composerImpl), Color.m345boximpl(ColorKt.Warning));
                    z2 = false;
                    composerImpl.end(false);
                }
                String str = (String) pair2.first;
                long j2 = ((Color) pair2.second).value;
                RemoteLabUiKt$$ExternalSyntheticLambda52 remoteLabUiKt$$ExternalSyntheticLambda52 = new RemoteLabUiKt$$ExternalSyntheticLambda52();
                remoteLabUiKt$$ExternalSyntheticLambda52.f$0 = z5;
                remoteLabUiKt$$ExternalSyntheticLambda52.f$1 = remoteLabState;
                remoteLabUiKt$$ExternalSyntheticLambda52.f$2 = str;
                remoteLabUiKt$$ExternalSyntheticLambda52.f$3 = j2;
                VarHandle.storeStoreFence();
                z3 = z2;
                KitKt.m680Section8V94_ZQ("", 0L, null, null, Thread_jvmKt.rememberComposableLambda(72967548, remoteLabUiKt$$ExternalSyntheticLambda52, composerImpl), composerImpl, 24582, 14);
                if (remoteLabState.logs.isEmpty()) {
                    composerImpl.startReplaceGroup(1569773376);
                } else {
                    composerImpl.startReplaceGroup(1631929430);
                    Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
                    RemoteLabUiKt$$ExternalSyntheticLambda53 remoteLabUiKt$$ExternalSyntheticLambda53 = new RemoteLabUiKt$$ExternalSyntheticLambda53(z3 ? (byte) 1 : (byte) 0);
                    remoteLabUiKt$$ExternalSyntheticLambda53.f$0 = function0;
                    remoteLabUiKt$$ExternalSyntheticLambda53.f$1 = z;
                    remoteLabUiKt$$ExternalSyntheticLambda53.f$2 = function1;
                    remoteLabUiKt$$ExternalSyntheticLambda53.f$3 = remoteLabState;
                    VarHandle.storeStoreFence();
                    SurfaceKt.m242SurfaceT9BRK9s(modifierFillMaxWidth2, roundedCornerShape, j, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(2057556588, remoteLabUiKt$$ExternalSyntheticLambda53, composerImpl), composerImpl, 12583302, 120);
                }
                composerImpl.end(z3);
            } else {
                z2 = false;
                composerImpl.startReplaceGroup(-778689245);
                pair = new Pair(DpKt.stringResource(R.string.remote_lab_postboot_handsfree, composerImpl), Color.m345boximpl(ColorKt.Success));
                composerImpl.end(false);
            }
            pair2 = pair;
            String str2 = (String) pair2.first;
            long j3 = ((Color) pair2.second).value;
            RemoteLabUiKt$$ExternalSyntheticLambda52 remoteLabUiKt$$ExternalSyntheticLambda54 = new RemoteLabUiKt$$ExternalSyntheticLambda52();
            remoteLabUiKt$$ExternalSyntheticLambda54.f$0 = z5;
            remoteLabUiKt$$ExternalSyntheticLambda54.f$1 = remoteLabState;
            remoteLabUiKt$$ExternalSyntheticLambda54.f$2 = str2;
            remoteLabUiKt$$ExternalSyntheticLambda54.f$3 = j3;
            VarHandle.storeStoreFence();
            z3 = z2;
            KitKt.m680Section8V94_ZQ("", 0L, null, null, Thread_jvmKt.rememberComposableLambda(72967548, remoteLabUiKt$$ExternalSyntheticLambda54, composerImpl), composerImpl, 24582, 14);
            if (remoteLabState.logs.isEmpty()) {
                composerImpl.startReplaceGroup(1631929430);
                Modifier modifierFillMaxWidth3 = SizeKt.fillMaxWidth(companion, 1.0f);
                RemoteLabUiKt$$ExternalSyntheticLambda53 remoteLabUiKt$$ExternalSyntheticLambda55 = new RemoteLabUiKt$$ExternalSyntheticLambda53(z3 ? (byte) 1 : (byte) 0);
                remoteLabUiKt$$ExternalSyntheticLambda55.f$0 = function0;
                remoteLabUiKt$$ExternalSyntheticLambda55.f$1 = z;
                remoteLabUiKt$$ExternalSyntheticLambda55.f$2 = function1;
                remoteLabUiKt$$ExternalSyntheticLambda55.f$3 = remoteLabState;
                VarHandle.storeStoreFence();
                SurfaceKt.m242SurfaceT9BRK9s(modifierFillMaxWidth3, roundedCornerShape, j, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(2057556588, remoteLabUiKt$$ExternalSyntheticLambda55, composerImpl), composerImpl, 12583302, 120);
            } else {
                composerImpl.startReplaceGroup(1569773376);
            }
            composerImpl.end(z3);
        } else {
            b = 1;
            composerImpl.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            RemoteLabUiKt$$ExternalSyntheticLambda53 remoteLabUiKt$$ExternalSyntheticLambda56 = new RemoteLabUiKt$$ExternalSyntheticLambda53(b);
            remoteLabUiKt$$ExternalSyntheticLambda56.f$3 = remoteLabState;
            remoteLabUiKt$$ExternalSyntheticLambda56.f$1 = z;
            remoteLabUiKt$$ExternalSyntheticLambda56.f$0 = function0;
            remoteLabUiKt$$ExternalSyntheticLambda56.f$2 = function1;
            VarHandle.storeStoreFence();
            recomposeScopeImplEndRestartGroup.block = remoteLabUiKt$$ExternalSyntheticLambda56;
        }
    }

    public static final void CodeSlotBox(Character ch, boolean z, boolean z2, Modifier modifier, Composer composer, int i) {
        byte b;
        long j;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(1449992568);
        int i2 = i | (composerImpl.changed(ch) ? 4 : 2) | (composerImpl.changed(z) ? 32 : 16) | (composerImpl.changed(z2) ? PSKKeyManager.MAX_KEY_LENGTH_BYTES : 128) | (composerImpl.changed(modifier) ? 2048 : 1024);
        if (composerImpl.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (z) {
                j = ColorKt.Brand;
            } else {
                j = ch != null ? ColorKt.Outline : ColorKt.Separator;
            }
            long j2 = (z || ch != null) ? ColorKt.CanvasSurface : ColorKt.Canvas;
            Modifier modifierM126height3ABfNKs = SizeKt.m126height3ABfNKs(modifier, 48.0f);
            RoundedCornerShape roundedCornerShape = ShapeKt.ControlShape;
            Modifier modifierM38backgroundbw27NRU = ImageKt.m38backgroundbw27NRU(modifierM126height3ABfNKs, j2, roundedCornerShape);
            BorderStroke borderStrokeM36BorderStrokecXLIe8U = ImageKt.m36BorderStrokecXLIe8U(z ? 1.5f : 1.0f, j);
            Modifier modifierM40borderziNgDLE = ImageKt.m40borderziNgDLE(modifierM38backgroundbw27NRU, borderStrokeM36BorderStrokecXLIe8U.width, borderStrokeM36BorderStrokecXLIe8U.brush, roundedCornerShape);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
            int iHashCode = Long.hashCode(composerImpl.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl, modifierM40borderziNgDLE);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            Updater.m259setimpl(composerImpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            Updater.m257initimpl(composerImpl, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
            Updater.m258reconcileimpl(composerImpl, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
            Updater.m259setimpl(composerImpl, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
            if (ch != null) {
                composerImpl.startReplaceGroup(1850585705);
                TextKt.m246TextNvy7gAk(ch.toString(), null, ColorKt.Ink, Trace.getSp(18), FontWeight.Bold, FontFamily.Monospace, 0L, null, 0L, 0, false, 1, 0, null, composerImpl, 1597824, 27648, 237354);
                composerImpl = composerImpl;
                composerImpl.end(false);
            } else {
                if (z2) {
                    composerImpl.startReplaceGroup(59706093);
                    BoxKt.Box(ImageKt.m38backgroundbw27NRU(SizeKt.m126height3ABfNKs(SizeKt.m136width3ABfNKs(Modifier.Companion.$$INSTANCE, 2.0f), 20.0f), ColorKt.Brand, RoundedCornerShapeKt.CircleShape), composerImpl, 0);
                } else {
                    composerImpl.startReplaceGroup(1793176836);
                }
                composerImpl.end(false);
            }
            b = 1;
            composerImpl.end(true);
        } else {
            b = 1;
            composerImpl.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            WorkflowUiKt$$ExternalSyntheticLambda68 workflowUiKt$$ExternalSyntheticLambda68 = new WorkflowUiKt$$ExternalSyntheticLambda68(b);
            workflowUiKt$$ExternalSyntheticLambda68.f$0 = ch;
            workflowUiKt$$ExternalSyntheticLambda68.f$1 = z;
            workflowUiKt$$ExternalSyntheticLambda68.f$2 = z2;
            workflowUiKt$$ExternalSyntheticLambda68.f$3 = modifier;
            VarHandle.storeStoreFence();
            recomposeScopeImplEndRestartGroup.block = workflowUiKt$$ExternalSyntheticLambda68;
        }
    }

    public static final void RemoteCodeEightSlotField(String str, Function2 function2, Function0 function0, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-2115917666);
        int i2 = i | (composerImpl.changed(str) ? 4 : 2) | (composerImpl.changedInstance(function2) ? 32 : 16) | (composerImpl.changedInstance(function0) ? 256 : 128);
        if (composerImpl.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            SoftwareKeyboardController softwareKeyboardController = (SoftwareKeyboardController) composerImpl.consume(CompositionLocalsKt.LocalSoftwareKeyboardController);
            Object objRememberedValue = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            if (objRememberedValue == neverEqualPolicy) {
                objRememberedValue = Updater.mutableStateOf$default(Boolean.FALSE);
                composerImpl.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            SolidColor solidColor = new SolidColor(Color.Transparent);
            KeyboardOptions keyboardOptions = new KeyboardOptions(3, 7, 113);
            boolean zChanged = ((i2 & 896) == 256) | composerImpl.changed(softwareKeyboardController);
            Object objRememberedValue2 = composerImpl.rememberedValue();
            Object obj = objRememberedValue2;
            if (zChanged || objRememberedValue2 == neverEqualPolicy) {
                Recomposer$$ExternalSyntheticLambda4 recomposer$$ExternalSyntheticLambda4 = new Recomposer$$ExternalSyntheticLambda4((byte) 20);
                recomposer$$ExternalSyntheticLambda4.f$0 = softwareKeyboardController;
                recomposer$$ExternalSyntheticLambda4.f$1 = function0;
                VarHandle.storeStoreFence();
                composerImpl.updateRememberedValue(recomposer$$ExternalSyntheticLambda4);
                obj = recomposer$$ExternalSyntheticLambda4;
            }
            KeyboardActions keyboardActions = new KeyboardActions((Function1) obj, null, 62);
            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(Modifier.Companion.$$INSTANCE, 1.0f);
            Object objRememberedValue3 = composerImpl.rememberedValue();
            Object obj2 = objRememberedValue3;
            if (objRememberedValue3 == neverEqualPolicy) {
                WorkflowUiKt$$ExternalSyntheticLambda94 workflowUiKt$$ExternalSyntheticLambda94 = new WorkflowUiKt$$ExternalSyntheticLambda94((byte) 12);
                workflowUiKt$$ExternalSyntheticLambda94.f$0 = mutableState;
                VarHandle.storeStoreFence();
                composerImpl.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda94);
                obj2 = workflowUiKt$$ExternalSyntheticLambda94;
            }
            Modifier modifierTestTag = TestTagKt.testTag(FocusTraversalKt.onFocusChanged(modifierFillMaxWidth, (Function1) obj2), "remote_support_code_input");
            int i3 = i2 & 14;
            boolean zChanged2 = ((i2 & 112) == 32) | (i3 == 4) | composerImpl.changed(softwareKeyboardController);
            Object objRememberedValue4 = composerImpl.rememberedValue();
            Object obj3 = objRememberedValue4;
            if (zChanged2 || objRememberedValue4 == neverEqualPolicy) {
                ShellBridge$$ExternalSyntheticLambda18 shellBridge$$ExternalSyntheticLambda18 = new ShellBridge$$ExternalSyntheticLambda18((byte) 17);
                shellBridge$$ExternalSyntheticLambda18.f$1 = str;
                shellBridge$$ExternalSyntheticLambda18.f$0 = softwareKeyboardController;
                shellBridge$$ExternalSyntheticLambda18.f$2 = function2;
                VarHandle.storeStoreFence();
                composerImpl.updateRememberedValue(shellBridge$$ExternalSyntheticLambda18);
                obj3 = shellBridge$$ExternalSyntheticLambda18;
            }
            WorkflowUiKt$$ExternalSyntheticLambda158 workflowUiKt$$ExternalSyntheticLambda158 = new WorkflowUiKt$$ExternalSyntheticLambda158((byte) 5);
            workflowUiKt$$ExternalSyntheticLambda158.f$0 = str;
            workflowUiKt$$ExternalSyntheticLambda158.f$1 = mutableState;
            VarHandle.storeStoreFence();
            BasicTextFieldKt.BasicTextField(str, (Function1) obj3, modifierTestTag, false, null, keyboardOptions, keyboardActions, true, 0, 0, null, null, null, solidColor, Thread_jvmKt.rememberComposableLambda(348270171, workflowUiKt$$ExternalSyntheticLambda158, composerImpl), composerImpl, i3 | 102236160, 221184, 15928);
        } else {
            composerImpl.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            WorkflowUiKt$$ExternalSyntheticLambda148 workflowUiKt$$ExternalSyntheticLambda148 = new WorkflowUiKt$$ExternalSyntheticLambda148((byte) 8);
            workflowUiKt$$ExternalSyntheticLambda148.f$0 = str;
            workflowUiKt$$ExternalSyntheticLambda148.f$2 = function2;
            workflowUiKt$$ExternalSyntheticLambda148.f$1 = function0;
            VarHandle.storeStoreFence();
            recomposeScopeImplEndRestartGroup.block = workflowUiKt$$ExternalSyntheticLambda148;
        }
    }

    public static final void RemoteLabOverlay(boolean z, WorkflowState workflowState, String str, boolean z2, Function0 function0, Function0 function1, Function3 function3, Function1 function2, Composer composer, int i) {
        Function3 function4;
        Function1 function5;
        Function0 function6;
        ComposerImpl composerImpl;
        Context context;
        boolean z3;
        MutableState mutableState;
        Object[] objArr;
        NeverEqualPolicy neverEqualPolicy;
        boolean z4;
        ComposerImpl composerImpl2;
        WorkflowState workflowState2 = workflowState;
        String str2 = str;
        boolean z5 = z2;
        Function0 function7 = function0;
        function1.getClass();
        function3.getClass();
        ComposerImpl composerImpl3 = (ComposerImpl) composer;
        composerImpl3.startRestartGroup(87321769);
        int i2 = i | (composerImpl3.changed(z) ? 4 : 2) | (composerImpl3.changedInstance(workflowState2) ? 32 : 16) | (composerImpl3.changed(str2) ? PSKKeyManager.MAX_KEY_LENGTH_BYTES : 128) | (composerImpl3.changed(z5) ? 2048 : 1024) | (composerImpl3.changedInstance(function7) ? 16384 : 8192) | (composerImpl3.changedInstance(function1) ? 131072 : 65536) | (composerImpl3.changedInstance(function3) ? 1048576 : 524288) | (composerImpl3.changedInstance(function2) ? 8388608 : 4194304);
        if (composerImpl3.shouldExecute((4793491 & i2) != 4793490, i2 & 1)) {
            Context context2 = (Context) composerImpl3.consume(AndroidCompositionLocals_androidKt.LocalContext);
            MutableState mutableStateCollectAsState = Updater.collectAsState(RemoteLabService.controller.state, composerImpl3);
            int i3 = i2 & 14;
            int i4 = i2 & 7168;
            boolean z6 = (i3 == 4) | (i4 == 2048);
            Object objRememberedValue = composerImpl3.rememberedValue();
            NeverEqualPolicy neverEqualPolicy2 = Composer.Companion.Empty;
            if (z6 || objRememberedValue == neverEqualPolicy2) {
                if (((RemoteLabState) mutableStateCollectAsState.getValue()).getActive()) {
                    context = context2;
                    if (((RemoteLabState) mutableStateCollectAsState.getValue()).phase == RemoteLabPhase.Connected) {
                        z3 = false;
                    }
                    objRememberedValue = Updater.mutableStateOf$default(Boolean.valueOf(z3));
                    composerImpl3.updateRememberedValue(objRememberedValue);
                } else {
                    context = context2;
                }
                z3 = true;
                objRememberedValue = Updater.mutableStateOf$default(Boolean.valueOf(z3));
                composerImpl3.updateRememberedValue(objRememberedValue);
            } else {
                context = context2;
            }
            MutableState mutableState2 = (MutableState) objRememberedValue;
            Object[] objArr2 = {Boolean.valueOf(z), Boolean.valueOf(z5), Boolean.valueOf(((RemoteLabState) mutableStateCollectAsState.getValue()).getActive()), ((RemoteLabState) mutableStateCollectAsState.getValue()).phase};
            boolean zChanged = (i3 == 4) | (i4 == 2048) | composerImpl3.changed(mutableStateCollectAsState) | composerImpl3.changed(mutableState2);
            int i5 = i2 & 458752;
            boolean z7 = zChanged | (i5 == 131072);
            Object objRememberedValue2 = composerImpl3.rememberedValue();
            if (z7 || objRememberedValue2 == neverEqualPolicy2) {
                mutableState = mutableStateCollectAsState;
                objArr = objArr2;
                neverEqualPolicy = neverEqualPolicy2;
                RemoteLabUiKt$RemoteLabOverlay$2$1 remoteLabUiKt$RemoteLabOverlay$2$1 = new RemoteLabUiKt$RemoteLabOverlay$2$1(z, z2, function1, mutableState, mutableState2, null);
                function6 = function1;
                composerImpl3.updateRememberedValue(remoteLabUiKt$RemoteLabOverlay$2$1);
                objRememberedValue2 = remoteLabUiKt$RemoteLabOverlay$2$1;
            } else {
                function6 = function1;
                objArr = objArr2;
                neverEqualPolicy = neverEqualPolicy2;
                mutableState = mutableStateCollectAsState;
            }
            Updater.LaunchedEffect(objArr, (Function2) objRememberedValue2, composerImpl3);
            boolean zChanged2 = composerImpl3.changed(mutableState) | composerImpl3.changedInstance(context);
            Object objRememberedValue3 = composerImpl3.rememberedValue();
            if (zChanged2 || objRememberedValue3 == neverEqualPolicy) {
                objRememberedValue3 = new MainViewModel$checkWorker$1((Object) mutableState, (Object) context, (Continuation) null, (byte) 26);
                composerImpl3.updateRememberedValue(objRememberedValue3);
            }
            Updater.LaunchedEffect(composerImpl3, Unit.INSTANCE, (Function2) objRememberedValue3);
            if (z) {
                composerImpl3.startReplaceGroup(-1346023166);
                RemoteLabState remoteLabState = (RemoteLabState) mutableState.getValue();
                boolean zChanged3 = composerImpl3.changed(mutableState) | composerImpl3.changedInstance(context) | (i5 == 131072);
                Object objRememberedValue4 = composerImpl3.rememberedValue();
                Object obj = objRememberedValue4;
                if (zChanged3 || objRememberedValue4 == neverEqualPolicy) {
                    JobStore$$ExternalSyntheticLambda2 jobStore$$ExternalSyntheticLambda2 = new JobStore$$ExternalSyntheticLambda2((byte) 20);
                    jobStore$$ExternalSyntheticLambda2.f$0 = context;
                    jobStore$$ExternalSyntheticLambda2.f$1 = function6;
                    jobStore$$ExternalSyntheticLambda2.f$2 = mutableState;
                    VarHandle.storeStoreFence();
                    composerImpl3.updateRememberedValue(jobStore$$ExternalSyntheticLambda2);
                    obj = jobStore$$ExternalSyntheticLambda2;
                }
                function4 = function3;
                RemoteSupportScreen(remoteLabState, workflowState, str, z2, function0, (Function0) obj, function4, function2, composerImpl3, (i2 & 112) | 8 | (i2 & 896) | i4 | (57344 & i2) | (3670016 & i2) | (29360128 & i2));
                function7 = function0;
                function5 = function2;
                workflowState2 = workflowState;
                composerImpl2 = composerImpl3;
                str2 = str;
                z5 = z2;
                z4 = false;
            } else {
                workflowState2 = workflowState;
                str2 = str;
                z5 = z2;
                function7 = function0;
                function4 = function3;
                function5 = function2;
                z4 = false;
                ComposerImpl composerImpl4 = composerImpl3;
                composerImpl4.startReplaceGroup(-1357020199);
                composerImpl2 = composerImpl4;
            }
            composerImpl2.end(z4);
            composerImpl = composerImpl2;
        } else {
            function4 = function3;
            function5 = function2;
            z = z;
            function6 = function1;
            ComposerImpl composerImpl5 = composerImpl3;
            composerImpl5.skipToGroupEnd();
            composerImpl = composerImpl5;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            RemoteLabUiKt$$ExternalSyntheticLambda5 remoteLabUiKt$$ExternalSyntheticLambda5 = new RemoteLabUiKt$$ExternalSyntheticLambda5();
            remoteLabUiKt$$ExternalSyntheticLambda5.f$0 = z;
            remoteLabUiKt$$ExternalSyntheticLambda5.f$1 = workflowState2;
            remoteLabUiKt$$ExternalSyntheticLambda5.f$2 = str2;
            remoteLabUiKt$$ExternalSyntheticLambda5.f$3 = z5;
            remoteLabUiKt$$ExternalSyntheticLambda5.f$4 = function7;
            remoteLabUiKt$$ExternalSyntheticLambda5.f$5 = function6;
            remoteLabUiKt$$ExternalSyntheticLambda5.f$6 = function4;
            remoteLabUiKt$$ExternalSyntheticLambda5.f$7 = function5;
            VarHandle.storeStoreFence();
            recomposeScopeImplEndRestartGroup.block = remoteLabUiKt$$ExternalSyntheticLambda5;
        }
    }

    public static final void RemoteLabTopBanner(boolean z, RemoteLabState remoteLabState, Function0 function0, Composer composer, int i) {
        Function0 function1;
        byte b;
        ComposerImpl composerImpl;
        String strStringResource;
        Object obj;
        remoteLabState.getClass();
        function0.getClass();
        ComposerImpl composerImpl2 = (ComposerImpl) composer;
        composerImpl2.startRestartGroup(-1116331245);
        int i2 = i | (composerImpl2.changed(z) ? 4 : 2) | (composerImpl2.changedInstance(remoteLabState) ? 32 : 16) | (composerImpl2.changedInstance(function0) ? PSKKeyManager.MAX_KEY_LENGTH_BYTES : 128);
        byte b2 = 0;
        if (!composerImpl2.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            function1 = function0;
            b = 1;
            composerImpl2.skipToGroupEnd();
            composerImpl = composerImpl2;
        } else {
            if (!z) {
                RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl2.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    RemoteLabUiKt$$ExternalSyntheticLambda1 remoteLabUiKt$$ExternalSyntheticLambda1 = new RemoteLabUiKt$$ExternalSyntheticLambda1(b2);
                    remoteLabUiKt$$ExternalSyntheticLambda1.f$0 = z;
                    remoteLabUiKt$$ExternalSyntheticLambda1.f$1 = remoteLabState;
                    remoteLabUiKt$$ExternalSyntheticLambda1.f$2 = function0;
                    VarHandle.storeStoreFence();
                    recomposeScopeImplEndRestartGroup.block = remoteLabUiKt$$ExternalSyntheticLambda1;
                    return;
                }
                return;
            }
            Context context = (Context) composerImpl2.consume(AndroidCompositionLocals_androidKt.LocalContext);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
            long j = ColorKt.Danger;
            Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(OffsetKt.statusBarsPadding(ImageKt.m38backgroundbw27NRU(modifierFillMaxWidth, j, androidx.compose.ui.graphics.ColorKt.RectangleShape)), 12.0f, 8.0f);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int iHashCode = Long.hashCode(composerImpl2.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl2.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl2, modifierM119paddingVpY3zN4);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            composerImpl2.startReusableNode();
            if (composerImpl2.inserting) {
                composerImpl2.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl2.useNode();
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
            Updater.m259setimpl(composerImpl2, measurePolicyMaybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$2 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope, composeUiNode$Companion$SetModifier$2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$3 = ComposeUiNode.Companion.SetCompositeKeyHash;
            Updater.m257initimpl(composerImpl2, numValueOf, composeUiNode$Companion$SetModifier$3);
            OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$1 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
            Updater.m258reconcileimpl(composerImpl2, ownerSnapshotObserver$onCommitAffectingLayout$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$4 = ComposeUiNode.Companion.SetModifier;
            Updater.m259setimpl(composerImpl2, modifierMaterializeModifier, composeUiNode$Companion$SetModifier$4);
            Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(8.0f), Alignment.Companion.CenterVertically, composerImpl2, 54);
            int iHashCode2 = Long.hashCode(composerImpl2.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl2.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl2, modifierFillMaxWidth2);
            composerImpl2.startReusableNode();
            if (composerImpl2.inserting) {
                composerImpl2.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl2.useNode();
            }
            Updater.m259setimpl(composerImpl2, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$2);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode2, composerImpl2, composeUiNode$Companion$SetModifier$3, composerImpl2, ownerSnapshotObserver$onCommitAffectingLayout$1);
            LayoutWeightElement layoutWeightElementM = ErrorCode$EnumUnboxingLocalUtility.m(composerImpl2, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$4, 1.0f, true);
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, Alignment.Companion.Start, composerImpl2, 0);
            int iHashCode3 = Long.hashCode(composerImpl2.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composerImpl2.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(composerImpl2, layoutWeightElementM);
            composerImpl2.startReusableNode();
            if (composerImpl2.inserting) {
                composerImpl2.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl2.useNode();
            }
            Updater.m259setimpl(composerImpl2, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, composeUiNode$Companion$SetModifier$2);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode3, composerImpl2, composeUiNode$Companion$SetModifier$3, composerImpl2, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(composerImpl2, modifierMaterializeModifier3, composeUiNode$Companion$SetModifier$4);
            String strStringResource2 = DpKt.stringResource(R.string.remote_lab_banner_title, new Object[]{remoteLabState.code}, composerImpl2);
            long j2 = ColorKt.OnBrand;
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
            byte b3 = 0;
            TextKt.m246TextNvy7gAk(strStringResource2, null, j2, 0L, FontWeight.Bold, null, 0L, null, 0L, 2, false, 1, 0, ((Typography) composerImpl2.consume(staticProvidableCompositionLocal)).labelLarge, composerImpl2, 1573248, 24960, 110522);
            if (remoteLabState.phase == RemoteLabPhase.Connected) {
                composerImpl2.startReplaceGroup(57257236);
                strStringResource = DpKt.stringResource(R.string.remote_lab_banner_metrics, new Object[]{Integer.valueOf(remoteLabState.activeStreams), formatTransferBytes(remoteLabState.bytesFromPhone), formatTransferBytes(remoteLabState.bytesFromOperator)}, composerImpl2);
                composerImpl2.end(false);
            } else {
                composerImpl2.startReplaceGroup(57600840);
                strStringResource = remoteLabState.statusMessage;
                if (StringsKt.isBlank(strStringResource)) {
                    strStringResource = DpKt.stringResource(R.string.remote_lab_banner_reconnecting, composerImpl2);
                }
                composerImpl2.end(false);
            }
            TextKt.m246TextNvy7gAk(strStringResource, null, j2, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, ((Typography) composerImpl2.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl2, 384, 24960, 110586);
            composerImpl2.end(true);
            ButtonColors bannerTextBtnColors = ButtonDefaults.m215buttonColorsro_MJ88(androidx.compose.ui.graphics.Color.Transparent, j, 0L, 0L, composerImpl2, 12);
            ButtonKt.TextButton(function0, null, false, null, bannerTextBtnColors, new PaddingValuesImpl(8.0f, 4.0f, 8.0f, 4.0f), lambda$2083947386, composerImpl2, ((i2 >> 6) & 14) | 817889280, 382);
            function1 = function0;
            RoundedCornerShape roundedCornerShape = ShapeKt.ControlShape;
            PaddingValuesImpl paddingValuesImpl = new PaddingValuesImpl(12.0f, 6.0f, 12.0f, 6.0f);
            ButtonColors buttonColorsM215buttonColorsro_MJ88 = ButtonDefaults.m215buttonColorsro_MJ88(j2, j, 0L, 0L, composerImpl2, 12);
            boolean zChangedInstance = composerImpl2.changedInstance(context);
            Object objRememberedValue = composerImpl2.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.Companion.Empty) {
                obj = objRememberedValue;
                RemoteLabUiKt$$ExternalSyntheticLambda2 remoteLabUiKt$$ExternalSyntheticLambda2 = new RemoteLabUiKt$$ExternalSyntheticLambda2(b3);
                remoteLabUiKt$$ExternalSyntheticLambda2.f$0 = context;
                VarHandle.storeStoreFence();
                composerImpl2.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda2);
                obj = remoteLabUiKt$$ExternalSyntheticLambda2;
            }
            obj = objRememberedValue;
            ComposerImpl composerImpl3 = composerImpl2;
            ButtonKt.Button((Function0) obj, null, false, roundedCornerShape, buttonColorsM215buttonColorsro_MJ88, null, null, paddingValuesImpl, null, lambda$1796585965, composerImpl3, 817889280, 358);
            b = 1;
            composerImpl3.end(true);
            composerImpl3.end(true);
            composerImpl = composerImpl3;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup2 = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup2 != null) {
            RemoteLabUiKt$$ExternalSyntheticLambda1 remoteLabUiKt$$ExternalSyntheticLambda3 = new RemoteLabUiKt$$ExternalSyntheticLambda1(b);
            remoteLabUiKt$$ExternalSyntheticLambda3.f$0 = z;
            remoteLabUiKt$$ExternalSyntheticLambda3.f$1 = remoteLabState;
            remoteLabUiKt$$ExternalSyntheticLambda3.f$2 = function1;
            VarHandle.storeStoreFence();
            recomposeScopeImplEndRestartGroup2.block = remoteLabUiKt$$ExternalSyntheticLambda3;
        }
    }

    public static final void RemoteSupportBottomBar(RemoteLabState remoteLabState, WorkflowState workflowState, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function0 function6, Composer composer, int i) {
        Function0 function7;
        Function0 function8;
        Function0 function9;
        boolean z7;
        ComposerImpl composerImpl;
        boolean z8;
        ComposerImpl composerImpl2;
        boolean z9;
        Object obj;
        int i2;
        Object obj2;
        boolean z10;
        Function0 function10;
        Object obj3;
        ComposerImpl composerImpl3 = (ComposerImpl) composer;
        composerImpl3.startRestartGroup(1371397760);
        int i3 = i | (composerImpl3.changedInstance(remoteLabState) ? 4 : 2) | (composerImpl3.changedInstance(workflowState) ? 32 : 16) | (composerImpl3.changed(z) ? 256 : 128) | (composerImpl3.changed(z2) ? 2048 : 1024) | (composerImpl3.changed(z3) ? 16384 : 8192) | (composerImpl3.changed(z4) ? 131072 : 65536) | (composerImpl3.changed(z5) ? 1048576 : 524288) | (composerImpl3.changed(z6) ? 8388608 : 4194304) | (composerImpl3.changedInstance(function0) ? 67108864 : 33554432) | (composerImpl3.changedInstance(function1) ? 536870912 : 268435456);
        int i4 = (composerImpl3.changedInstance(function2) ? 4 : 2) | (composerImpl3.changedInstance(function3) ? 32 : 16) | (composerImpl3.changedInstance(function4) ? 256 : 128) | (composerImpl3.changedInstance(function5) ? 2048 : 1024) | (composerImpl3.changedInstance(function6) ? 16384 : 8192);
        if (composerImpl3.shouldExecute(((i3 & 306783379) == 306783378 && (i4 & 9363) == 9362) ? false : true, i3 & 1)) {
            HapticFeedback hapticFeedback = (HapticFeedback) composerImpl3.consume(CompositionLocalsKt.LocalHapticFeedback);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierNavigationBarsPadding = OffsetKt.navigationBarsPadding(ImageKt.m38backgroundbw27NRU(SizeKt.fillMaxWidth(companion, 1.0f), ColorKt.Canvas, androidx.compose.ui.graphics.ColorKt.RectangleShape));
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, Alignment.Companion.CenterHorizontally, composerImpl3, 48);
            int iHashCode = Long.hashCode(composerImpl3.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl3.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl3, modifierNavigationBarsPadding);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            composerImpl3.startReusableNode();
            if (composerImpl3.inserting) {
                composerImpl3.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl3.useNode();
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
            Updater.m259setimpl(composerImpl3, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$2 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope, composeUiNode$Companion$SetModifier$2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$3 = ComposeUiNode.Companion.SetCompositeKeyHash;
            Updater.m257initimpl(composerImpl3, numValueOf, composeUiNode$Companion$SetModifier$3);
            OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$1 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
            Updater.m258reconcileimpl(composerImpl3, ownerSnapshotObserver$onCommitAffectingLayout$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$4 = ComposeUiNode.Companion.SetModifier;
            Updater.m259setimpl(composerImpl3, modifierMaterializeModifier, composeUiNode$Companion$SetModifier$4);
            KitKt.Hairline(null, composerImpl3, 0);
            Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(SizeKt.fillMaxWidth(companion.then(new SizeElement((1 & 1) != 0 ? Float.NaN : 48.0f, 0.0f, (1 & 2) != 0 ? Float.NaN : 640.0f, 0.0f, 10)), 1.0f), 20.0f, 12.0f);
            ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(10.0f), Alignment.Companion.Start, composerImpl3, 6);
            int iHashCode2 = Long.hashCode(composerImpl3.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl3.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl3, modifierM119paddingVpY3zN4);
            composerImpl3.startReusableNode();
            if (composerImpl3.inserting) {
                composerImpl3.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl3.useNode();
            }
            Updater.m259setimpl(composerImpl3, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
            Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$2);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode2, composerImpl3, composeUiNode$Companion$SetModifier$3, composerImpl3, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(composerImpl3, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$4);
            if (StringsKt.isBlank(remoteLabState.errorMessage)) {
                ComposerImpl composerImpl4 = composerImpl3;
                z8 = false;
                composerImpl4.startReplaceGroup(-1050227818);
                composerImpl2 = composerImpl4;
            } else {
                composerImpl3.startReplaceGroup(-982839088);
                long j = ColorKt.DangerContainer;
                RoundedCornerShape roundedCornerShape = ShapeKt.ControlShape;
                Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                z8 = false;
                RemoteLabUiKt$$ExternalSyntheticLambda60 remoteLabUiKt$$ExternalSyntheticLambda60 = new RemoteLabUiKt$$ExternalSyntheticLambda60(false ? 1 : 0);
                remoteLabUiKt$$ExternalSyntheticLambda60.f$0 = remoteLabState;
                VarHandle.storeStoreFence();
                SurfaceKt.m242SurfaceT9BRK9s(modifierFillMaxWidth, roundedCornerShape, j, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(1495395234, remoteLabUiKt$$ExternalSyntheticLambda60, composerImpl3), composerImpl3, 12583302, 120);
                composerImpl2 = composerImpl3;
            }
            composerImpl2.end(z8);
            if (remoteLabState.getActive()) {
                composerImpl2.startReplaceGroup(-982332889);
                Object objRememberedValue = composerImpl2.rememberedValue();
                NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                if (objRememberedValue == neverEqualPolicy) {
                    obj = objRememberedValue;
                    MutableInteractionSourceImpl mutableInteractionSourceImplMutableInteractionSource = RectKt.MutableInteractionSource();
                    composerImpl2.updateRememberedValue(mutableInteractionSourceImplMutableInteractionSource);
                    obj = mutableInteractionSourceImplMutableInteractionSource;
                }
                obj = objRememberedValue;
                MutableInteractionSourceImpl mutableInteractionSourceImpl = (MutableInteractionSourceImpl) obj;
                State stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(((Boolean) MathKt.collectIsPressedAsState(mutableInteractionSourceImpl, composerImpl2).getValue()).booleanValue() ? 0.97f : 1.0f, ArcSplineKt.spring$default(0.6f, 1500.0f, null, 4), "kill_press", composerImpl2, 3120, 20);
                RoundedCornerShape roundedCornerShape2 = ShapeKt.ControlShape;
                PaddingValuesImpl paddingValuesImpl = ButtonDefaults.ContentPadding;
                ButtonColors buttonColorsM215buttonColorsro_MJ88 = ButtonDefaults.m215buttonColorsro_MJ88(ColorKt.Danger, ColorKt.OnBrand, 0L, 0L, composerImpl2, 12);
                boolean zChanged = composerImpl2.changed(stateAnimateFloatAsState);
                Object objRememberedValue2 = composerImpl2.rememberedValue();
                if (zChanged || objRememberedValue2 == neverEqualPolicy) {
                    i2 = 2;
                    KitKt$$ExternalSyntheticLambda14 kitKt$$ExternalSyntheticLambda14 = new KitKt$$ExternalSyntheticLambda14((byte) 2);
                    kitKt$$ExternalSyntheticLambda14.f$0 = stateAnimateFloatAsState;
                    VarHandle.storeStoreFence();
                    composerImpl2.updateRememberedValue(kitKt$$ExternalSyntheticLambda14);
                    obj2 = kitKt$$ExternalSyntheticLambda14;
                } else {
                    i2 = 2;
                    obj2 = objRememberedValue2;
                }
                Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m128heightInVpY3zN4$default(SizeKt.fillMaxWidth(androidx.compose.ui.graphics.ColorKt.graphicsLayer(companion, (Function1) obj2), 1.0f), 54.0f, 0.0f, i2), "remote_support_stop");
                boolean zChangedInstance = ((i4 & 57344) == 16384) | composerImpl2.changedInstance(hapticFeedback);
                Object objRememberedValue3 = composerImpl2.rememberedValue();
                if (zChangedInstance || objRememberedValue3 == neverEqualPolicy) {
                    z10 = true;
                    KitKt$$ExternalSyntheticLambda15 kitKt$$ExternalSyntheticLambda15 = new KitKt$$ExternalSyntheticLambda15((byte) 1);
                    kitKt$$ExternalSyntheticLambda15.f$0 = hapticFeedback;
                    function10 = function6;
                    kitKt$$ExternalSyntheticLambda15.f$1 = function10;
                    VarHandle.storeStoreFence();
                    composerImpl2.updateRememberedValue(kitKt$$ExternalSyntheticLambda15);
                    obj3 = kitKt$$ExternalSyntheticLambda15;
                } else {
                    function10 = function6;
                    z10 = true;
                    obj3 = objRememberedValue3;
                }
                ButtonKt.Button((Function0) obj3, modifierTestTag, false, roundedCornerShape2, buttonColorsM215buttonColorsro_MJ88, null, null, null, mutableInteractionSourceImpl, f28lambda$1887723564, composerImpl2, 906166272, 196);
                composerImpl2.end(false);
                z7 = z6;
                function7 = function2;
                function8 = function3;
                z9 = z10;
                function9 = function10;
            } else {
                if (z) {
                    composerImpl2.startReplaceGroup(-980803535);
                    z9 = true;
                    function9 = function6;
                    function7 = function2;
                    KitKt.PrimaryButton(DpKt.stringResource(R.string.remote_lab_start_cta, composerImpl2), z6, TestTagKt.testTag(companion, "remote_support_start"), false, function5, composerImpl2, (57344 & (i4 << 3)) | ((i3 >> 18) & 112) | 384, 8);
                    z7 = z6;
                    composerImpl2.end(false);
                } else {
                    z7 = z6;
                    function7 = function2;
                    z9 = true;
                    function9 = function6;
                    boolean z11 = workflowState.developerOptions;
                    boolean z12 = workflowState.connectionBusy;
                    if (!z11) {
                        composerImpl2.startReplaceGroup(-980430729);
                        KitKt.PrimaryButton(DpKt.stringResource(R.string.remote_lab_open_dev_settings, composerImpl2), true, null, false, function0, composerImpl2, (57344 & (i3 >> 12)) | 48, 12);
                        composerImpl2.end(false);
                    } else if (!z2) {
                        composerImpl2.startReplaceGroup(-980135826);
                        KitKt.PrimaryButton(DpKt.stringResource(R.string.remote_lab_grant_local_network_cta, composerImpl2), true, null, false, function1, composerImpl2, (57344 & (i3 >> 15)) | 48, 12);
                        composerImpl2.end(false);
                    } else if (z3 || !z5) {
                        int i5 = R.string.remote_lab_open_wireless_debugging;
                        if (z3) {
                            composerImpl2.startReplaceGroup(-979037806);
                            KitKt.PrimaryButton(DpKt.stringResource(R.string.remote_lab_open_wireless_debugging, composerImpl2), !z12, null, false, function3, composerImpl2, (i4 << 9) & 57344, 12);
                            function8 = function3;
                            composerImpl2.end(false);
                        } else {
                            composerImpl2.startReplaceGroup(-979430142);
                            if (!z4) {
                                i5 = R.string.remote_lab_quick_pair_cta;
                            }
                            KitKt.PrimaryButton(DpKt.stringResource(i5, composerImpl2), true, null, false, z4 ? function3 : function7, composerImpl2, 48, 12);
                            composerImpl2.end(false);
                        }
                    } else {
                        composerImpl2.startReplaceGroup(-979829856);
                        KitKt.PrimaryButton(DpKt.stringResource(z12 ? R.string.remote_lab_pairing_busy : R.string.remote_lab_pair_phone_cta, composerImpl2), workflowState.getCanPair() && !z12, null, false, function4, composerImpl2, (i4 << 6) & 57344, 12);
                        composerImpl2.end(false);
                    }
                }
                function8 = function3;
            }
            composerImpl2.end(z9);
            composerImpl2.end(z9);
            composerImpl = composerImpl2;
        } else {
            function7 = function2;
            function8 = function3;
            function9 = function6;
            ComposerImpl composerImpl5 = composerImpl3;
            function0 = function0;
            z7 = z6;
            composerImpl5.skipToGroupEnd();
            composerImpl = composerImpl5;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            RemoteLabUiKt$$ExternalSyntheticLambda63 remoteLabUiKt$$ExternalSyntheticLambda63 = new RemoteLabUiKt$$ExternalSyntheticLambda63();
            remoteLabUiKt$$ExternalSyntheticLambda63.f$0 = remoteLabState;
            remoteLabUiKt$$ExternalSyntheticLambda63.f$1 = workflowState;
            remoteLabUiKt$$ExternalSyntheticLambda63.f$2 = z;
            remoteLabUiKt$$ExternalSyntheticLambda63.f$3 = z2;
            remoteLabUiKt$$ExternalSyntheticLambda63.f$4 = z3;
            remoteLabUiKt$$ExternalSyntheticLambda63.f$5 = z4;
            remoteLabUiKt$$ExternalSyntheticLambda63.f$6 = z5;
            remoteLabUiKt$$ExternalSyntheticLambda63.f$7 = z7;
            remoteLabUiKt$$ExternalSyntheticLambda63.f$8 = function0;
            remoteLabUiKt$$ExternalSyntheticLambda63.f$9 = function1;
            remoteLabUiKt$$ExternalSyntheticLambda63.f$10 = function7;
            remoteLabUiKt$$ExternalSyntheticLambda63.f$11 = function8;
            remoteLabUiKt$$ExternalSyntheticLambda63.f$12 = function4;
            remoteLabUiKt$$ExternalSyntheticLambda63.f$13 = function5;
            remoteLabUiKt$$ExternalSyntheticLambda63.f$14 = function9;
            VarHandle.storeStoreFence();
            recomposeScopeImplEndRestartGroup.block = remoteLabUiKt$$ExternalSyntheticLambda63;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void RemoteSupportHeader(boolean z, boolean z2, Function0 function0, Composer composer, int i) {
        byte b;
        ComposerImpl composerImpl;
        boolean z3;
        ComposerImpl composerImpl2;
        boolean z4;
        ComposerImpl composerImpl3;
        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1;
        ComposerImpl composerImpl4 = (ComposerImpl) composer;
        composerImpl4.startRestartGroup(-638919287);
        int i2 = i | (composerImpl4.changed(z) ? 4 : 2) | (composerImpl4.changed(z2) ? 32 : 16) | (composerImpl4.changedInstance(function0) ? PSKKeyManager.MAX_KEY_LENGTH_BYTES : 128);
        if (composerImpl4.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierStatusBarsPadding = OffsetKt.statusBarsPadding(ImageKt.m38backgroundbw27NRU(SizeKt.fillMaxWidth(companion, 1.0f), ColorKt.Canvas, androidx.compose.ui.graphics.ColorKt.RectangleShape));
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
            int iHashCode = Long.hashCode(composerImpl4.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl4.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl4, modifierStatusBarsPadding);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$2 = ComposeUiNode.Companion.Constructor;
            composerImpl4.startReusableNode();
            if (composerImpl4.inserting) {
                composerImpl4.createNode(layoutNode$Companion$Constructor$2);
            } else {
                composerImpl4.useNode();
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
            Updater.m259setimpl(composerImpl4, measurePolicyMaybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$2 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            Updater.m259setimpl(composerImpl4, persistentCompositionLocalHashMapCurrentCompositionLocalScope, composeUiNode$Companion$SetModifier$2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$3 = ComposeUiNode.Companion.SetCompositeKeyHash;
            Updater.m257initimpl(composerImpl4, numValueOf, composeUiNode$Companion$SetModifier$3);
            OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$1 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
            Updater.m258reconcileimpl(composerImpl4, ownerSnapshotObserver$onCommitAffectingLayout$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$4 = ComposeUiNode.Companion.SetModifier;
            Updater.m259setimpl(composerImpl4, modifierMaterializeModifier, composeUiNode$Companion$SetModifier$4);
            Modifier modifierM120paddingVpY3zN4$default = OffsetKt.m120paddingVpY3zN4$default(SizeKt.fillMaxWidth(companion.then(new SizeElement((1 & 1) != 0 ? Float.NaN : 48.0f, 0.0f, (1 & 2) != 0 ? Float.NaN : 640.0f, 0.0f, 10)), 1.0f), 12.0f, 0.0f, 2);
            Arrangement$Top$1 arrangement$Top$1 = OffsetKt.Top;
            BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement$Top$1, horizontal, composerImpl4, 0);
            int iHashCode2 = Long.hashCode(composerImpl4.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl4.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl4, modifierM120paddingVpY3zN4$default);
            composerImpl4.startReusableNode();
            if (composerImpl4.inserting) {
                composerImpl4.createNode(layoutNode$Companion$Constructor$2);
            } else {
                composerImpl4.useNode();
            }
            Updater.m259setimpl(composerImpl4, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            Updater.m259setimpl(composerImpl4, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$2);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode2, composerImpl4, composeUiNode$Companion$SetModifier$3, composerImpl4, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(composerImpl4, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$4);
            Modifier modifierM128heightInVpY3zN4$default = SizeKt.m128heightInVpY3zN4$default(SizeKt.fillMaxWidth(companion, 1.0f), 52.0f, 0.0f, 2);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.f10Start, Alignment.Companion.CenterVertically, composerImpl4, 48);
            int iHashCode3 = Long.hashCode(composerImpl4.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composerImpl4.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(composerImpl4, modifierM128heightInVpY3zN4$default);
            composerImpl4.startReusableNode();
            if (composerImpl4.inserting) {
                composerImpl4.createNode(layoutNode$Companion$Constructor$2);
            } else {
                composerImpl4.useNode();
            }
            Updater.m259setimpl(composerImpl4, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            Updater.m259setimpl(composerImpl4, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, composeUiNode$Companion$SetModifier$2);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode3, composerImpl4, composeUiNode$Companion$SetModifier$3, composerImpl4, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(composerImpl4, modifierMaterializeModifier3, composeUiNode$Companion$SetModifier$4);
            ButtonKt.IconButton(function0, SizeKt.m132size3ABfNKs(companion, 48.0f), false, null, null, lambda$228633863, composerImpl4, ((i2 >> 6) & 14) | 1572912, 60);
            String strStringResource = DpKt.stringResource(R.string.remote_lab_title, composerImpl4);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
            byte b2 = 1;
            TextKt.m246TextNvy7gAk(strStringResource, RowScope.weight$default(), ColorKt.Ink, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, ((Typography) composerImpl4.consume(staticProvidableCompositionLocal)).titleMedium, composerImpl4, 384, 24960, 110584);
            ComposerImpl composerImpl5 = composerImpl4;
            if (z) {
                z3 = false;
                composerImpl5.startReplaceGroup(-1149000327);
                composerImpl2 = composerImpl5;
            } else {
                composerImpl5.startReplaceGroup(-1115828746);
                long j = ColorKt.BrandContainer;
                RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.CircleShape;
                WorkflowUiKt$$ExternalSyntheticLambda72 workflowUiKt$$ExternalSyntheticLambda72 = new WorkflowUiKt$$ExternalSyntheticLambda72(b2);
                workflowUiKt$$ExternalSyntheticLambda72.f$0 = z2;
                VarHandle.storeStoreFence();
                SurfaceKt.m242SurfaceT9BRK9s(null, roundedCornerShape, j, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(1308665631, workflowUiKt$$ExternalSyntheticLambda72, composerImpl5), composerImpl5, 12583296, 121);
                composerImpl2 = composerImpl5;
                z3 = false;
            }
            composerImpl2.end(z3);
            composerImpl2.end(true);
            if (z) {
                z4 = false;
                composerImpl2.startReplaceGroup(1097683133);
                composerImpl3 = composerImpl2;
            } else {
                composerImpl2.startReplaceGroup(1131595180);
                Modifier modifierM122paddingqDBjuR0$default = OffsetKt.m122paddingqDBjuR0$default(SizeKt.fillMaxWidth(companion, 1.0f), 8.0f, 0.0f, 8.0f, 10.0f, 2);
                ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(6.0f), horizontal, composerImpl2, 6);
                int iHashCode4 = Long.hashCode(composerImpl2.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = composerImpl2.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier4 = AbsoluteAlignment.materializeModifier(composerImpl2, modifierM122paddingqDBjuR0$default);
                composerImpl2.startReusableNode();
                if (composerImpl2.inserting) {
                    layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$2;
                    composerImpl2.createNode(layoutNode$Companion$Constructor$1);
                } else {
                    layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$2;
                    composerImpl2.useNode();
                }
                Updater.m259setimpl(composerImpl2, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
                Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, composeUiNode$Companion$SetModifier$2);
                ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode4, composerImpl2, composeUiNode$Companion$SetModifier$3, composerImpl2, ownerSnapshotObserver$onCommitAffectingLayout$1);
                Updater.m259setimpl(composerImpl2, modifierMaterializeModifier4, composeUiNode$Companion$SetModifier$4);
                Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(6.0f), Alignment.Companion.Top, composerImpl2, 6);
                int iHashCode5 = Long.hashCode(composerImpl2.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope5 = composerImpl2.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier5 = AbsoluteAlignment.materializeModifier(composerImpl2, modifierFillMaxWidth);
                composerImpl2.startReusableNode();
                if (composerImpl2.inserting) {
                    composerImpl2.createNode(layoutNode$Companion$Constructor$1);
                } else {
                    composerImpl2.useNode();
                }
                Updater.m259setimpl(composerImpl2, rowMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
                Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope5, composeUiNode$Companion$SetModifier$2);
                ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode5, composerImpl2, composeUiNode$Companion$SetModifier$3, composerImpl2, ownerSnapshotObserver$onCommitAffectingLayout$1);
                Updater.m259setimpl(composerImpl2, modifierMaterializeModifier5, composeUiNode$Companion$SetModifier$4);
                Modifier modifierM126height3ABfNKs = SizeKt.m126height3ABfNKs(RowScope.weight$default(), 4.0f);
                long j2 = z2 ? ColorKt.BrandSoft : ColorKt.Brand;
                RoundedCornerShape roundedCornerShape2 = RoundedCornerShapeKt.CircleShape;
                BoxKt.Box(ImageKt.m38backgroundbw27NRU(modifierM126height3ABfNKs, j2, roundedCornerShape2), composerImpl2, 0);
                BoxKt.Box(ImageKt.m38backgroundbw27NRU(SizeKt.m126height3ABfNKs(RowScope.weight$default(), 4.0f), z2 ? ColorKt.Brand : ColorKt.Track, roundedCornerShape2), composerImpl2, 0);
                composerImpl2.end(true);
                ComposerImpl composerImpl6 = composerImpl2;
                TextKt.m246TextNvy7gAk(DpKt.stringResource(z2 ? R.string.remote_lab_step_2_subtitle : R.string.remote_lab_step_1_subtitle, composerImpl2), null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, ((Typography) composerImpl2.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl6, 384, 24960, 110586);
                ComposerImpl composerImpl7 = composerImpl6;
                composerImpl7.end(true);
                z4 = false;
                composerImpl3 = composerImpl7;
            }
            composerImpl3.end(z4);
            composerImpl3.end(true);
            composerImpl3.end(true);
            composerImpl = composerImpl3;
            b = z4;
        } else {
            ComposerImpl composerImpl8 = composerImpl4;
            b = 0;
            composerImpl8.skipToGroupEnd();
            composerImpl = composerImpl8;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            RemoteLabUiKt$$ExternalSyntheticLambda45 remoteLabUiKt$$ExternalSyntheticLambda45 = new RemoteLabUiKt$$ExternalSyntheticLambda45(b);
            remoteLabUiKt$$ExternalSyntheticLambda45.f$0 = z;
            remoteLabUiKt$$ExternalSyntheticLambda45.f$1 = z2;
            remoteLabUiKt$$ExternalSyntheticLambda45.f$2 = function0;
            VarHandle.storeStoreFence();
            recomposeScopeImplEndRestartGroup.block = remoteLabUiKt$$ExternalSyntheticLambda45;
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01fc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:105:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:108:0x021c  */
    /* JADX WARN: Code duplicated, block: B:111:0x0236  */
    /* JADX WARN: Code duplicated, block: B:114:0x024a  */
    /* JADX WARN: Code duplicated, block: B:117:0x0261  */
    /* JADX WARN: Code duplicated, block: B:123:0x026e  */
    /* JADX WARN: Code duplicated, block: B:126:0x0275 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x0277  */
    /* JADX WARN: Code duplicated, block: B:130:0x0298  */
    /* JADX WARN: Code duplicated, block: B:133:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:136:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:139:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:142:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:145:0x0304  */
    /* JADX WARN: Code duplicated, block: B:148:0x031d  */
    /* JADX WARN: Code duplicated, block: B:151:0x0336  */
    /* JADX WARN: Code duplicated, block: B:153:0x033c  */
    /* JADX WARN: Code duplicated, block: B:157:0x0345  */
    /* JADX WARN: Code duplicated, block: B:161:0x035b  */
    /* JADX WARN: Code duplicated, block: B:164:0x0374  */
    /* JADX WARN: Code duplicated, block: B:167:0x038d  */
    /* JADX WARN: Code duplicated, block: B:170:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:171:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:174:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:175:0x03be  */
    /* JADX WARN: Code duplicated, block: B:178:0x03c5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:181:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:184:0x0409 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:187:0x043d  */
    /* JADX WARN: Code duplicated, block: B:190:0x049d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:191:0x049f  */
    /* JADX WARN: Code duplicated, block: B:194:0x04ed A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:197:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:200:0x053a  */
    /* JADX WARN: Code duplicated, block: B:201:0x053d  */
    /* JADX WARN: Code duplicated, block: B:204:0x0547 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:205:0x0549  */
    /* JADX WARN: Code duplicated, block: B:210:0x059b  */
    /* JADX WARN: Code duplicated, block: B:216:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:219:0x05bd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:222:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:225:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:226:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:229:0x05ff A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:232:0x0605  */
    /* JADX WARN: Code duplicated, block: B:235:0x0630  */
    /* JADX WARN: Code duplicated, block: B:236:0x0633  */
    /* JADX WARN: Code duplicated, block: B:239:0x063c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:242:0x0654  */
    /* JADX WARN: Code duplicated, block: B:245:0x068b  */
    /* JADX WARN: Code duplicated, block: B:248:0x0693  */
    /* JADX WARN: Code duplicated, block: B:257:0x06be  */
    /* JADX WARN: Code duplicated, block: B:260:0x06c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:264:0x06d7  */
    /* JADX WARN: Code duplicated, block: B:267:0x06df  */
    /* JADX WARN: Code duplicated, block: B:270:0x06f7  */
    /* JADX WARN: Code duplicated, block: B:276:0x0705  */
    /* JADX WARN: Code duplicated, block: B:279:0x071d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:280:0x071f  */
    /* JADX WARN: Code duplicated, block: B:285:0x0756  */
    /* JADX WARN: Code duplicated, block: B:287:0x075a  */
    /* JADX WARN: Code duplicated, block: B:289:0x075f  */
    /* JADX WARN: Code duplicated, block: B:295:0x076d  */
    /* JADX WARN: Code duplicated, block: B:298:0x078b  */
    /* JADX WARN: Code duplicated, block: B:299:0x078e  */
    /* JADX WARN: Code duplicated, block: B:302:0x0797 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:303:0x0799  */
    /* JADX WARN: Code duplicated, block: B:308:0x080d  */
    /* JADX WARN: Code duplicated, block: B:316:0x0856  */
    /* JADX WARN: Code duplicated, block: B:320:0x0875  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v105 */
    /* JADX WARN: Type inference failed for: r0v3 */
    public static final void RemoteSupportScreen(RemoteLabState remoteLabState, WorkflowState workflowState, String str, boolean z, Function0 function0, Function0 function1, Function3 function3, Function1 function2, Composer composer, int i) {
        int i2;
        boolean z2;
        WorkflowState workflowState2;
        Function1 function4;
        ComposerImpl composerImpl;
        String str2;
        boolean z3;
        NeverEqualPolicy neverEqualPolicy;
        CoroutineScope coroutineScope;
        Handler handler;
        HapticFeedback hapticFeedback;
        LifecycleOwner lifecycleOwner;
        SoftwareKeyboardController softwareKeyboardController;
        int i3;
        RemoteLabState remoteLabState2;
        RemoteLabState remoteLabStateCopy$default;
        ComposerImpl composerImpl2;
        int i4;
        ComposerImpl composerImpl3;
        NeverEqualPolicy neverEqualPolicy2;
        Object obj;
        MutableState mutableState;
        Object objRememberedValue;
        Object objRememberedValue2;
        MutableState mutableState2;
        Object objRememberedValue3;
        MutableState mutableState3;
        int i5;
        Object obj2;
        MutableState mutableState4;
        Object objRememberedValue4;
        MutableState mutableState5;
        Object objRememberedValue5;
        Object objRememberedValue6;
        Object objRememberedValue7;
        MutableState mutableState6;
        Object objRememberedValue8;
        MutableState mutableState7;
        Object objRememberedValue9;
        MutableState mutableState8;
        Object objRememberedValue10;
        MutableState mutableState9;
        Object objRememberedValue11;
        MutableState mutableState10;
        Object objRememberedValue12;
        MutableState mutableState11;
        Object objRememberedValue13;
        MutableState mutableState12;
        Object objRememberedValue14;
        MutableState mutableState13;
        Object objRememberedValue15;
        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState;
        boolean z4;
        Object obj3;
        Boolean boolValueOf;
        boolean zChangedInstance;
        Object mainViewModel$bridge$16$1;
        MutableState mutableState14;
        MutableState mutableState15;
        MutableState mutableState16;
        boolean z5;
        boolean z6;
        MutableState mutableState17;
        MutableState mutableState18;
        Boolean bool;
        WorkflowState workflowState3;
        ComposerImpl composerImpl4;
        CoroutineScope coroutineScope2;
        LifecycleOwner lifecycleOwner2;
        boolean zChangedInstance2;
        Object obj4;
        Handler handler2;
        boolean zChangedInstance3;
        MutableState mutableState19;
        Object obj5;
        MutableState mutableState20;
        int i6;
        boolean z7;
        boolean z8;
        Object remoteLabUiKt$RemoteSupportScreen$5$1;
        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState2;
        int i7;
        int i8;
        Function1 function5;
        Context context;
        MutableState mutableState21;
        boolean z9;
        boolean zChangedInstance4;
        Object mainActivityKt$App$7$1;
        int i9;
        boolean z10;
        boolean z11;
        MutableState mutableState22;
        Object obj6;
        ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult;
        boolean z12;
        boolean z13;
        Object objRememberedValue16;
        MutableState mutableState23;
        MutableState mutableState24;
        ComposerImpl composerImpl5;
        Integer connectPort;
        boolean z14;
        boolean z15;
        Object objRememberedValue17;
        MutableState mutableState25;
        boolean z16;
        MutableState mutableState26;
        HapticFeedback hapticFeedback2;
        boolean zChangedInstance5;
        Object mainActivityKt$App$2$1;
        HapticFeedback hapticFeedback3;
        MutableState mutableState27;
        boolean z17;
        int i10;
        boolean z18;
        boolean z19;
        MutableState mutableState28;
        boolean z20;
        boolean z21;
        Object anonymousClass9;
        MutableState mutableState29;
        String str3;
        String code;
        String strNormalizeCode;
        SoftwareKeyboardController softwareKeyboardController2;
        boolean zChanged;
        Object objRememberedValue18;
        MutableState mutableState30;
        MutableState mutableState31;
        String str4;
        String str5;
        MutableState mutableState32;
        MutableState mutableState33;
        ComposerImpl composerImpl6;
        boolean z22;
        ComposerImpl composerImpl7;
        ComposerImpl composerImpl8;
        RemoteLabState remoteLabState3 = remoteLabState;
        Function3 function6 = function3;
        boolean z23 = workflowState.connectionReady;
        ComposerImpl composerImpl9 = (ComposerImpl) composer;
        composerImpl9.startRestartGroup(1380207317);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerImpl9.changed(remoteLabState3) : composerImpl9.changedInstance(remoteLabState3) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl9.changedInstance(workflowState) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl9.changed(str) ? PSKKeyManager.MAX_KEY_LENGTH_BYTES : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl9.changed(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImpl9.changedInstance(function0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerImpl9.changedInstance(function1) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerImpl9.changedInstance(function6) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerImpl9.changedInstance(function2) ? 8388608 : 4194304;
        }
        if (composerImpl9.shouldExecute((4793491 & i2) != 4793490, i2 & 1)) {
            Context context2 = (Context) composerImpl9.consume(AndroidCompositionLocals_androidKt.LocalContext);
            HapticFeedback hapticFeedback4 = (HapticFeedback) composerImpl9.consume(CompositionLocalsKt.LocalHapticFeedback);
            SoftwareKeyboardController softwareKeyboardController3 = (SoftwareKeyboardController) composerImpl9.consume(CompositionLocalsKt.LocalSoftwareKeyboardController);
            Object objRememberedValue19 = composerImpl9.rememberedValue();
            NeverEqualPolicy neverEqualPolicy3 = Composer.Companion.Empty;
            if (objRememberedValue19 == neverEqualPolicy3) {
                objRememberedValue19 = Updater.createCompositionCoroutineScope(composerImpl9);
                composerImpl9.updateRememberedValue(objRememberedValue19);
            }
            CoroutineScope coroutineScope3 = (CoroutineScope) objRememberedValue19;
            Object objRememberedValue20 = composerImpl9.rememberedValue();
            if (objRememberedValue20 == neverEqualPolicy3) {
                objRememberedValue20 = new Handler(Looper.getMainLooper());
                composerImpl9.updateRememberedValue(objRememberedValue20);
            }
            Handler handler3 = (Handler) objRememberedValue20;
            LifecycleOwner lifecycleOwner3 = (LifecycleOwner) composerImpl9.consume(LocalLifecycleOwnerKt.LocalLifecycleOwner);
            Continuation continuation = null;
            Activity activity = context2 instanceof Activity ? (Activity) context2 : null;
            boolean z24 = activity != null && activity.isInMultiWindowMode();
            MutableState mutableStateCollectAsState = Updater.collectAsState(RemoteLabService.pairWatchActive, composerImpl9);
            MutableState mutableStateCollectAsState2 = Updater.collectAsState(RemoteLabService.pairSuccessCount, composerImpl9);
            MutableState mutableStateCollectAsState3 = Updater.collectAsState(RemoteLabService.pairFeedback, composerImpl9);
            MutableState mutableStateCollectAsState4 = Updater.collectAsState(RemoteLabService.pairFeedbackOk, composerImpl9);
            MutableState mutableStateCollectAsState5 = Updater.collectAsState(RemoteLabService.startError, composerImpl9);
            boolean active = remoteLabState3.getActive();
            String str6 = remoteLabState3.errorMessage;
            if (active || !StringsKt.isBlank(str6) || StringsKt.isBlank((String) mutableStateCollectAsState5.getValue())) {
                str2 = str6;
                z3 = z24;
                neverEqualPolicy = neverEqualPolicy3;
                coroutineScope = coroutineScope3;
                handler = handler3;
                hapticFeedback = hapticFeedback4;
                lifecycleOwner = lifecycleOwner3;
                softwareKeyboardController = softwareKeyboardController3;
                i3 = 0;
                remoteLabState2 = remoteLabState3;
                remoteLabStateCopy$default = remoteLabState2;
            } else {
                softwareKeyboardController = softwareKeyboardController3;
                str2 = str6;
                z3 = z24;
                neverEqualPolicy = neverEqualPolicy3;
                coroutineScope = coroutineScope3;
                handler = handler3;
                hapticFeedback = hapticFeedback4;
                lifecycleOwner = lifecycleOwner3;
                i3 = 0;
                remoteLabState2 = remoteLabState3;
                remoteLabStateCopy$default = RemoteLabState.copy$default(remoteLabState3, RemoteLabPhase.Error, null, null, null, 0L, 0, 0L, 0L, false, null, false, false, null, (String) mutableStateCollectAsState5.getValue(), null, 24574);
            }
            Object[] objArr = new Object[i3];
            int i11 = i2 & 14;
            if (i11 != 4) {
                if ((i2 & 8) != 0) {
                    composerImpl8 = composerImpl9;
                    if (composerImpl8.changedInstance(remoteLabState2)) {
                    }
                    Object objRememberedValue21 = composerImpl3.rememberedValue();
                    neverEqualPolicy2 = neverEqualPolicy;
                    obj = objRememberedValue21;
                    if (i4 == 0 || objRememberedValue21 == neverEqualPolicy2) {
                        RemoteLabUiKt$$ExternalSyntheticLambda6 remoteLabUiKt$$ExternalSyntheticLambda6 = new RemoteLabUiKt$$ExternalSyntheticLambda6(i3);
                        remoteLabUiKt$$ExternalSyntheticLambda6.f$0 = remoteLabState2;
                        VarHandle.storeStoreFence();
                        composerImpl3.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda6);
                        obj = remoteLabUiKt$$ExternalSyntheticLambda6;
                    }
                    mutableState = (MutableState) androidx.compose.ui.geometry.SizeKt.rememberSaveable(objArr, (Function0) obj, composerImpl3, i3);
                    Object[] objArr2 = new Object[i3];
                    objRememberedValue = composerImpl3.rememberedValue();
                    if (objRememberedValue == neverEqualPolicy2) {
                        objRememberedValue = new Cta$$ExternalSyntheticLambda0((byte) 6);
                        composerImpl3.updateRememberedValue(objRememberedValue);
                    }
                    MutableState mutableState34 = (MutableState) androidx.compose.ui.geometry.SizeKt.rememberSaveable(objArr2, (Function0) objRememberedValue, composerImpl3, 48);
                    objRememberedValue2 = composerImpl3.rememberedValue();
                    if (objRememberedValue2 == neverEqualPolicy2) {
                        objRememberedValue2 = Updater.mutableStateOf$default(Boolean.FALSE);
                        composerImpl3.updateRememberedValue(objRememberedValue2);
                    }
                    mutableState2 = (MutableState) objRememberedValue2;
                    Object[] objArr3 = new Object[i3];
                    objRememberedValue3 = composerImpl3.rememberedValue();
                    if (objRememberedValue3 == neverEqualPolicy2) {
                        objRememberedValue3 = new Cta$$ExternalSyntheticLambda0((byte) 7);
                        composerImpl3.updateRememberedValue(objRememberedValue3);
                    }
                    mutableState3 = (MutableState) androidx.compose.ui.geometry.SizeKt.rememberSaveable(objArr3, (Function0) objRememberedValue3, composerImpl3, 48);
                    Object[] objArr4 = new Object[i3];
                    if (i11 != 4 || ((i2 & 8) != 0 && composerImpl3.changedInstance(remoteLabState2))) {
                        i5 = 1;
                    } else {
                        i5 = i3;
                    }
                    Object objRememberedValue22 = composerImpl3.rememberedValue();
                    obj2 = objRememberedValue22;
                    if (i5 == 0 || objRememberedValue22 == neverEqualPolicy2) {
                        RemoteLabUiKt$$ExternalSyntheticLambda6 remoteLabUiKt$$ExternalSyntheticLambda7 = new RemoteLabUiKt$$ExternalSyntheticLambda6((byte) 1);
                        remoteLabUiKt$$ExternalSyntheticLambda7.f$0 = remoteLabState2;
                        VarHandle.storeStoreFence();
                        composerImpl3.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda7);
                        obj2 = remoteLabUiKt$$ExternalSyntheticLambda7;
                    }
                    mutableState4 = (MutableState) androidx.compose.ui.geometry.SizeKt.rememberSaveable(objArr4, (Function0) obj2, composerImpl3, i3);
                    Object[] objArr5 = new Object[i3];
                    objRememberedValue4 = composerImpl3.rememberedValue();
                    if (objRememberedValue4 == neverEqualPolicy2) {
                        objRememberedValue4 = new Cta$$ExternalSyntheticLambda0((byte) 8);
                        composerImpl3.updateRememberedValue(objRememberedValue4);
                    }
                    mutableState5 = (MutableState) androidx.compose.ui.geometry.SizeKt.rememberSaveable(objArr5, (Function0) objRememberedValue4, composerImpl3, 48);
                    Object[] objArr6 = new Object[i3];
                    objRememberedValue5 = composerImpl3.rememberedValue();
                    if (objRememberedValue5 == neverEqualPolicy2) {
                        objRememberedValue5 = new Cta$$ExternalSyntheticLambda0((byte) 9);
                        composerImpl3.updateRememberedValue(objRememberedValue5);
                    }
                    MutableState mutableState35 = (MutableState) androidx.compose.ui.geometry.SizeKt.rememberSaveable(objArr6, (Function0) objRememberedValue5, composerImpl3, 48);
                    Object[] objArr7 = new Object[i3];
                    objRememberedValue6 = composerImpl3.rememberedValue();
                    if (objRememberedValue6 == neverEqualPolicy2) {
                        objRememberedValue6 = new Cta$$ExternalSyntheticLambda0((byte) 10);
                        composerImpl3.updateRememberedValue(objRememberedValue6);
                    }
                    MutableState mutableState36 = (MutableState) androidx.compose.ui.geometry.SizeKt.rememberSaveable(objArr7, (Function0) objRememberedValue6, composerImpl3, 48);
                    objRememberedValue7 = composerImpl3.rememberedValue();
                    if (objRememberedValue7 == neverEqualPolicy2) {
                        objRememberedValue7 = Updater.mutableStateOf$default(Boolean.FALSE);
                        composerImpl3.updateRememberedValue(objRememberedValue7);
                    }
                    mutableState6 = (MutableState) objRememberedValue7;
                    objRememberedValue8 = composerImpl3.rememberedValue();
                    if (objRememberedValue8 == neverEqualPolicy2) {
                        objRememberedValue8 = Updater.mutableStateOf$default(null);
                        composerImpl3.updateRememberedValue(objRememberedValue8);
                    }
                    mutableState7 = (MutableState) objRememberedValue8;
                    objRememberedValue9 = composerImpl3.rememberedValue();
                    if (objRememberedValue9 == neverEqualPolicy2) {
                        objRememberedValue9 = Updater.mutableStateOf$default(Boolean.valueOf(RemoteLabAdbHelper.hasLocalNetworkPermission(context2)));
                        composerImpl3.updateRememberedValue(objRememberedValue9);
                    }
                    mutableState8 = (MutableState) objRememberedValue9;
                    objRememberedValue10 = composerImpl3.rememberedValue();
                    if (objRememberedValue10 == neverEqualPolicy2) {
                        objRememberedValue10 = Updater.mutableStateOf$default(Boolean.valueOf(RemoteLabAdbHelper.hasNotificationPermission(context2)));
                        composerImpl3.updateRememberedValue(objRememberedValue10);
                    }
                    mutableState9 = (MutableState) objRememberedValue10;
                    objRememberedValue11 = composerImpl3.rememberedValue();
                    if (objRememberedValue11 == neverEqualPolicy2) {
                        if (RemoteLabAdbHelper.isPaired(context2) && workflowState.getNeedsPairing()) {
                            z22 = false;
                        } else {
                            z22 = true;
                        }
                        objRememberedValue11 = Updater.mutableStateOf$default(Boolean.valueOf(z22));
                        composerImpl3.updateRememberedValue(objRememberedValue11);
                    }
                    mutableState10 = (MutableState) objRememberedValue11;
                    objRememberedValue12 = composerImpl3.rememberedValue();
                    if (objRememberedValue12 == neverEqualPolicy2) {
                        objRememberedValue12 = Updater.mutableStateOf$default(Boolean.valueOf(RemoteLabAdbHelper.isDeviceSecure(context2)));
                        composerImpl3.updateRememberedValue(objRememberedValue12);
                    }
                    mutableState11 = (MutableState) objRememberedValue12;
                    objRememberedValue13 = composerImpl3.rememberedValue();
                    if (objRememberedValue13 == neverEqualPolicy2) {
                        objRememberedValue13 = Updater.mutableStateOf$default(Boolean.valueOf(RemoteLabAdbHelper.hasWriteSecureSettings(context2)));
                        composerImpl3.updateRememberedValue(objRememberedValue13);
                    }
                    mutableState12 = (MutableState) objRememberedValue13;
                    objRememberedValue14 = composerImpl3.rememberedValue();
                    if (objRememberedValue14 == neverEqualPolicy2) {
                        objRememberedValue14 = Updater.mutableStateOf$default(workflowState.getConnectPort());
                        composerImpl3.updateRememberedValue(objRememberedValue14);
                    }
                    mutableState13 = (MutableState) objRememberedValue14;
                    objRememberedValue15 = composerImpl3.rememberedValue();
                    if (objRememberedValue15 == neverEqualPolicy2) {
                        objRememberedValue15 = new ParcelableSnapshotMutableIntState(0);
                        composerImpl3.updateRememberedValue(objRememberedValue15);
                    }
                    parcelableSnapshotMutableIntState = (ParcelableSnapshotMutableIntState) objRememberedValue15;
                    if ((i2 & 458752) == 131072) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    Object objRememberedValue23 = composerImpl3.rememberedValue();
                    if (!z4 || objRememberedValue23 == neverEqualPolicy2) {
                        WorkflowUiKt$$ExternalSyntheticLambda26 workflowUiKt$$ExternalSyntheticLambda26 = new WorkflowUiKt$$ExternalSyntheticLambda26((byte) 4);
                        workflowUiKt$$ExternalSyntheticLambda26.f$0 = function1;
                        VarHandle.storeStoreFence();
                        composerImpl3.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda26);
                        obj3 = workflowUiKt$$ExternalSyntheticLambda26;
                    } else {
                        obj3 = objRememberedValue23;
                    }
                    androidx.compose.ui.geometry.SizeKt.BackHandler(false, (Function0) obj3, composerImpl3, 0, 1);
                    boolValueOf = Boolean.valueOf(z23);
                    Boolean boolValueOf2 = Boolean.valueOf(workflowState.getNeedsPairing());
                    Integer connectPort2 = workflowState.getConnectPort();
                    zChangedInstance = composerImpl3.changedInstance(workflowState);
                    Object objRememberedValue24 = composerImpl3.rememberedValue();
                    if (!zChangedInstance || objRememberedValue24 == neverEqualPolicy2) {
                        mutableState14 = mutableState12;
                        mutableState15 = mutableState11;
                        ComposerImpl composerImpl10 = composerImpl3;
                        mutableState16 = mutableState10;
                        z5 = true;
                        z6 = false;
                        mutableState17 = mutableState5;
                        mutableState18 = mutableState13;
                        bool = boolValueOf;
                        workflowState3 = workflowState;
                        mainViewModel$bridge$16$1 = new MainViewModel$bridge$16$1((Object) workflowState3, (Object) mutableState16, (Object) mutableState18, continuation, (byte) 20);
                        composerImpl10.updateRememberedValue(mainViewModel$bridge$16$1);
                        composerImpl4 = composerImpl10;
                    } else {
                        workflowState3 = workflowState;
                        mainViewModel$bridge$16$1 = objRememberedValue24;
                        mutableState18 = mutableState13;
                        bool = boolValueOf;
                        mutableState14 = mutableState12;
                        mutableState15 = mutableState11;
                        composerImpl4 = composerImpl3;
                        mutableState16 = mutableState10;
                        z5 = true;
                        z6 = false;
                        mutableState17 = mutableState5;
                    }
                    Updater.LaunchedEffect(bool, boolValueOf2, connectPort2, (Function2) mainViewModel$bridge$16$1, composerImpl4);
                    coroutineScope2 = coroutineScope;
                    lifecycleOwner2 = lifecycleOwner;
                    zChangedInstance2 = composerImpl4.changedInstance(context2) | composerImpl4.changedInstance(coroutineScope2) | composerImpl4.changedInstance(workflowState3) | composerImpl4.changedInstance(lifecycleOwner2);
                    Object objRememberedValue25 = composerImpl4.rememberedValue();
                    obj4 = objRememberedValue25;
                    if (zChangedInstance2 || objRememberedValue25 == neverEqualPolicy2) {
                        RemoteLabUiKt$$ExternalSyntheticLambda19 remoteLabUiKt$$ExternalSyntheticLambda19 = new RemoteLabUiKt$$ExternalSyntheticLambda19();
                        remoteLabUiKt$$ExternalSyntheticLambda19.f$0 = lifecycleOwner2;
                        remoteLabUiKt$$ExternalSyntheticLambda19.f$1 = context2;
                        remoteLabUiKt$$ExternalSyntheticLambda19.f$2 = coroutineScope2;
                        remoteLabUiKt$$ExternalSyntheticLambda19.f$3 = mutableState8;
                        remoteLabUiKt$$ExternalSyntheticLambda19.f$4 = mutableState9;
                        remoteLabUiKt$$ExternalSyntheticLambda19.f$5 = mutableState14;
                        remoteLabUiKt$$ExternalSyntheticLambda19.f$6 = mutableState15;
                        remoteLabUiKt$$ExternalSyntheticLambda19.f$7 = mutableState7;
                        remoteLabUiKt$$ExternalSyntheticLambda19.f$8 = workflowState3;
                        remoteLabUiKt$$ExternalSyntheticLambda19.f$9 = mutableState16;
                        VarHandle.storeStoreFence();
                        composerImpl4.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda19);
                        obj4 = remoteLabUiKt$$ExternalSyntheticLambda19;
                    }
                    Updater.DisposableEffect(lifecycleOwner2, (Function1) obj4, composerImpl4);
                    Boolean bool2 = (Boolean) mutableState8.getValue();
                    bool2.booleanValue();
                    Integer numValueOf = Integer.valueOf(parcelableSnapshotMutableIntState.getIntValue());
                    handler2 = handler;
                    zChangedInstance3 = composerImpl4.changedInstance(workflowState3) | composerImpl4.changedInstance(context2) | composerImpl4.changedInstance(handler2);
                    mutableState19 = mutableState16;
                    Object objRememberedValue26 = composerImpl4.rememberedValue();
                    if (!zChangedInstance3 || objRememberedValue26 == neverEqualPolicy2) {
                        WorkflowUiKt$$ExternalSyntheticLambda98 workflowUiKt$$ExternalSyntheticLambda98 = new WorkflowUiKt$$ExternalSyntheticLambda98((byte) 4);
                        workflowUiKt$$ExternalSyntheticLambda98.f$1 = workflowState3;
                        workflowUiKt$$ExternalSyntheticLambda98.f$0 = context2;
                        workflowUiKt$$ExternalSyntheticLambda98.f$2 = mutableState8;
                        workflowUiKt$$ExternalSyntheticLambda98.f$3 = mutableState18;
                        workflowUiKt$$ExternalSyntheticLambda98.f$4 = handler2;
                        VarHandle.storeStoreFence();
                        composerImpl4.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda98);
                        obj5 = workflowUiKt$$ExternalSyntheticLambda98;
                    } else {
                        obj5 = objRememberedValue26;
                    }
                    Updater.DisposableEffect(bool2, numValueOf, (Function1) obj5, composerImpl4);
                    Integer numValueOf2 = Integer.valueOf(((Number) mutableStateCollectAsState2.getValue()).intValue());
                    mutableState20 = mutableState17;
                    boolean zChanged2 = composerImpl4.changed(mutableStateCollectAsState2) | composerImpl4.changedInstance(context2) | composerImpl4.changed(mutableState20);
                    i6 = i2 & 29360128;
                    MutableState mutableState37 = mutableState14;
                    if (i6 == 8388608) {
                        z7 = z5;
                    } else {
                        z7 = z6;
                    }
                    z8 = zChanged2 | z7;
                    Object objRememberedValue27 = composerImpl4.rememberedValue();
                    if (!z8 || objRememberedValue27 == neverEqualPolicy2) {
                        parcelableSnapshotMutableIntState2 = parcelableSnapshotMutableIntState;
                        i7 = 4;
                        i8 = i6;
                        remoteLabUiKt$RemoteSupportScreen$5$1 = new RemoteLabUiKt$RemoteSupportScreen$5$1(function2, mutableStateCollectAsState2, context2, mutableState19, mutableState20, parcelableSnapshotMutableIntState2, null);
                        function5 = function2;
                        context = context2;
                        mutableState21 = mutableState19;
                        composerImpl4.updateRememberedValue(remoteLabUiKt$RemoteSupportScreen$5$1);
                    } else {
                        mutableState21 = mutableState19;
                        i7 = 4;
                        i8 = i6;
                        function5 = function2;
                        context = context2;
                        remoteLabUiKt$RemoteSupportScreen$5$1 = objRememberedValue27;
                        parcelableSnapshotMutableIntState2 = parcelableSnapshotMutableIntState;
                    }
                    Updater.LaunchedEffect(composerImpl4, numValueOf2, (Function2) remoteLabUiKt$RemoteSupportScreen$5$1);
                    RemoteLabPhase remoteLabPhase = remoteLabState.phase;
                    Boolean boolValueOf3 = Boolean.valueOf(remoteLabState.needsRepairing);
                    if (i11 != i7 || ((i2 & 8) != 0 && composerImpl4.changedInstance(remoteLabState))) {
                        z9 = z5;
                    } else {
                        z9 = z6;
                    }
                    zChangedInstance4 = z9 | composerImpl4.changedInstance(context) | composerImpl4.changed(mutableState20);
                    Object objRememberedValue28 = composerImpl4.rememberedValue();
                    if (!zChangedInstance4 || objRememberedValue28 == neverEqualPolicy2) {
                        i9 = i11;
                        MutableState mutableState38 = mutableState21;
                        Context context3 = context;
                        mainActivityKt$App$7$1 = new MainActivityKt$App$7$1(remoteLabState, context3, mutableState38, mutableState20, null);
                        context = context3;
                        mutableState21 = mutableState38;
                        mutableState20 = mutableState20;
                        composerImpl4.updateRememberedValue(mainActivityKt$App$7$1);
                    } else {
                        mainActivityKt$App$7$1 = objRememberedValue28;
                        i9 = i11;
                    }
                    Updater.LaunchedEffect(remoteLabPhase, boolValueOf3, str2, (Function2) mainActivityKt$App$7$1, composerImpl4);
                    ActivityResultContracts$OpenDocument activityResultContracts$OpenDocument = new ActivityResultContracts$OpenDocument((byte) 2);
                    boolean zChangedInstance6 = composerImpl4.changedInstance(context);
                    if (i8 == 8388608) {
                        z10 = z5;
                    } else {
                        z10 = z6;
                    }
                    z11 = zChangedInstance6 | z10;
                    Object objRememberedValue29 = composerImpl4.rememberedValue();
                    if (!z11 || objRememberedValue29 == neverEqualPolicy2) {
                        WorkflowUiKt$$ExternalSyntheticLambda98 workflowUiKt$$ExternalSyntheticLambda99 = new WorkflowUiKt$$ExternalSyntheticLambda98((byte) 5);
                        workflowUiKt$$ExternalSyntheticLambda99.f$0 = context;
                        workflowUiKt$$ExternalSyntheticLambda99.f$2 = function5;
                        workflowUiKt$$ExternalSyntheticLambda99.f$1 = mutableState8;
                        workflowUiKt$$ExternalSyntheticLambda99.f$3 = mutableState9;
                        mutableState22 = mutableState6;
                        workflowUiKt$$ExternalSyntheticLambda99.f$4 = mutableState22;
                        VarHandle.storeStoreFence();
                        composerImpl4.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda99);
                        obj6 = workflowUiKt$$ExternalSyntheticLambda99;
                    } else {
                        mutableState22 = mutableState6;
                        obj6 = objRememberedValue29;
                    }
                    managedActivityResultLauncherRememberLauncherForActivityResult = MathKt.rememberLauncherForActivityResult(activityResultContracts$OpenDocument, (Function1) obj6, composerImpl4);
                    boolean zChangedInstance7 = composerImpl4.changedInstance(context) | composerImpl4.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult);
                    if (i8 == 8388608) {
                        z12 = z5;
                    } else {
                        z12 = z6;
                    }
                    z13 = zChangedInstance7 | z12;
                    objRememberedValue16 = composerImpl4.rememberedValue();
                    if (!z13 || objRememberedValue16 == neverEqualPolicy2) {
                        ComposerImpl composerImpl11 = composerImpl4;
                        MainViewModel$activate$4$response$1 mainViewModel$activate$4$response$1 = new MainViewModel$activate$4$response$1(context, function2, mutableState7, managedActivityResultLauncherRememberLauncherForActivityResult, mutableState8, mutableState9, null, (byte) 2);
                        mutableState23 = mutableState8;
                        mutableState24 = mutableState9;
                        composerImpl11.updateRememberedValue(mainViewModel$activate$4$response$1);
                        objRememberedValue16 = mainViewModel$activate$4$response$1;
                        composerImpl5 = composerImpl11;
                    } else {
                        mutableState23 = mutableState8;
                        mutableState24 = mutableState9;
                        composerImpl5 = composerImpl4;
                    }
                    Updater.LaunchedEffect(composerImpl5, Unit.INSTANCE, (Function2) objRememberedValue16);
                    connectPort = (Integer) mutableState18.getValue();
                    if (connectPort == null) {
                        connectPort = workflowState3.getConnectPort();
                    }
                    if (!workflowState3.developerOptions && ((Boolean) mutableState23.getValue()).booleanValue() && ((Boolean) mutableState21.getValue()).booleanValue() && (z23 || connectPort != null || ((Boolean) mutableState37.getValue()).booleanValue())) {
                        z14 = z5;
                    } else {
                        z14 = z6;
                    }
                    if (remoteLabState.getActive() && z14 && !((Boolean) mutableState20.getValue()).booleanValue()) {
                        z15 = z5;
                    } else {
                        z15 = z6;
                    }
                    objRememberedValue17 = composerImpl5.rememberedValue();
                    if (objRememberedValue17 == neverEqualPolicy2) {
                        objRememberedValue17 = Updater.mutableStateOf$default(Boolean.valueOf(z14));
                        composerImpl5.updateRememberedValue(objRememberedValue17);
                    }
                    mutableState25 = (MutableState) objRememberedValue17;
                    Boolean boolValueOf4 = Boolean.valueOf(z14);
                    boolean zChanged3 = composerImpl5.changed(z14);
                    if (i9 != 4 || ((i2 & 8) != 0 && composerImpl5.changedInstance(remoteLabState))) {
                        z16 = z5;
                    } else {
                        z16 = z6;
                    }
                    mutableState26 = mutableState20;
                    boolean zChanged4 = zChanged3 | z16 | composerImpl5.changed(mutableState26);
                    hapticFeedback2 = hapticFeedback;
                    zChangedInstance5 = zChanged4 | composerImpl5.changedInstance(hapticFeedback2);
                    Object objRememberedValue30 = composerImpl5.rememberedValue();
                    if (!zChangedInstance5 || objRememberedValue30 == neverEqualPolicy2) {
                        hapticFeedback3 = hapticFeedback2;
                        mutableState27 = mutableState26;
                        z17 = z15;
                        mainActivityKt$App$2$1 = new MainActivityKt$App$2$1(z14, remoteLabState, hapticFeedback3, mutableState25, mutableState27, null, (byte) 15);
                        remoteLabState3 = remoteLabState;
                        composerImpl5.updateRememberedValue(mainActivityKt$App$2$1);
                    } else {
                        mainActivityKt$App$2$1 = objRememberedValue30;
                        hapticFeedback3 = hapticFeedback2;
                        mutableState27 = mutableState26;
                        remoteLabState3 = remoteLabState;
                        z17 = z15;
                    }
                    Updater.LaunchedEffect(composerImpl5, boolValueOf4, (Function2) mainActivityKt$App$2$1);
                    i10 = i2;
                    if ((i10 & 896) == 256) {
                        z18 = z5;
                    } else {
                        z18 = z6;
                    }
                    if (i9 != 4 || ((i10 & 8) != 0 && composerImpl5.changedInstance(remoteLabState3))) {
                        z19 = z5;
                    } else {
                        z19 = z6;
                    }
                    mutableState28 = mutableState34;
                    boolean zChanged5 = z19 | z18 | composerImpl5.changed(mutableState) | composerImpl5.changed(mutableState28) | composerImpl5.changed(mutableState27);
                    if ((57344 & i10) == 16384) {
                        z20 = z5;
                    } else {
                        z20 = z6;
                    }
                    z21 = zChanged5 | z20;
                    Object objRememberedValue31 = composerImpl5.rememberedValue();
                    if (!z21 || objRememberedValue31 == neverEqualPolicy2) {
                        RemoteLabState remoteLabState4 = remoteLabState3;
                        MutableState mutableState39 = mutableState27;
                        mutableState29 = mutableState2;
                        anonymousClass9 = new JobReconciler.AnonymousClass9(str, remoteLabState4, function0, mutableState, mutableState28, mutableState29, mutableState39, null);
                        str3 = str;
                        remoteLabState3 = remoteLabState4;
                        mutableState28 = mutableState28;
                        mutableState27 = mutableState39;
                        composerImpl5.updateRememberedValue(anonymousClass9);
                    } else {
                        str3 = str;
                        anonymousClass9 = objRememberedValue31;
                        mutableState29 = mutableState2;
                    }
                    Updater.LaunchedEffect(composerImpl5, str3, (Function2) anonymousClass9);
                    Regex regex = RemoteLabProtocol.DEEP_LINK_CODE_REGEX;
                    code = RemoteLabProtocol.formatCode((String) mutableState.getValue());
                    strNormalizeCode = RemoteLabProtocol.normalizeCode((String) mutableState.getValue());
                    Object[] objArr8 = {lifecycleOwner2, Boolean.valueOf(z17), strNormalizeCode, Boolean.valueOf(remoteLabState3.getActive())};
                    boolean zChangedInstance8 = composerImpl5.changedInstance(lifecycleOwner2) | composerImpl5.changed(z17);
                    if (i9 != 4 && ((i10 & 8) == 0 || !composerImpl5.changedInstance(remoteLabState3))) {
                        z5 = z6;
                    }
                    boolean zChanged6 = zChangedInstance8 | z5 | composerImpl5.changed(strNormalizeCode) | composerImpl5.changed(mutableState28) | composerImpl5.changedInstance(context) | composerImpl5.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult);
                    softwareKeyboardController2 = softwareKeyboardController;
                    zChanged = zChanged6 | composerImpl5.changed(softwareKeyboardController2) | composerImpl5.changed(mutableState3) | composerImpl5.changed(connectPort) | composerImpl5.changed(code) | composerImpl5.changed(mutableState4);
                    objRememberedValue18 = composerImpl5.rememberedValue();
                    if (!zChanged || objRememberedValue18 == neverEqualPolicy2) {
                        Context context4 = context;
                        ComposerImpl composerImpl12 = composerImpl5;
                        mutableState30 = mutableState3;
                        MutableState mutableState40 = mutableState24;
                        boolean z25 = z17;
                        mutableState31 = mutableState4;
                        str4 = code;
                        MutableState mutableState41 = mutableState23;
                        RemoteLabState remoteLabState5 = remoteLabState3;
                        objRememberedValue18 = new RemoteLabUiKt$RemoteSupportScreen$10$1(context4, managedActivityResultLauncherRememberLauncherForActivityResult, mutableState28, mutableState41, mutableState40, mutableState30, mutableState31, softwareKeyboardController2, lifecycleOwner2, remoteLabState5, connectPort, strNormalizeCode, str4, null, z25);
                        managedActivityResultLauncherRememberLauncherForActivityResult = managedActivityResultLauncherRememberLauncherForActivityResult;
                        str5 = strNormalizeCode;
                        context = context4;
                        mutableState32 = mutableState41;
                        remoteLabState3 = remoteLabState5;
                        z17 = z25;
                        mutableState33 = mutableState40;
                        ComposerImpl composerImpl13 = composerImpl12;
                        composerImpl13.updateRememberedValue(objRememberedValue18);
                        composerImpl6 = composerImpl13;
                    } else {
                        str5 = strNormalizeCode;
                        composerImpl6 = composerImpl5;
                        mutableState31 = mutableState4;
                        mutableState30 = mutableState3;
                        str4 = code;
                        mutableState33 = mutableState24;
                        mutableState32 = mutableState23;
                    }
                    Updater.LaunchedEffect(objArr8, (Function2) objRememberedValue18, composerImpl6);
                    Modifier modifierTestTag = TestTagKt.testTag(OffsetKt.imePadding(SizeKt.FillWholeMaxSize), "remote_support_screen");
                    MutableState mutableState42 = mutableState21;
                    long j = ColorKt.Canvas;
                    RemoteLabUiKt$$ExternalSyntheticLambda1 remoteLabUiKt$$ExternalSyntheticLambda1 = new RemoteLabUiKt$$ExternalSyntheticLambda1((byte) 2);
                    remoteLabUiKt$$ExternalSyntheticLambda1.f$1 = remoteLabState3;
                    remoteLabUiKt$$ExternalSyntheticLambda1.f$0 = z17;
                    remoteLabUiKt$$ExternalSyntheticLambda1.f$2 = function1;
                    VarHandle.storeStoreFence();
                    ComposableLambdaImpl composableLambdaImplRememberComposableLambda = Thread_jvmKt.rememberComposableLambda(-473141607, remoteLabUiKt$$ExternalSyntheticLambda1, composerImpl6);
                    RemoteLabUiKt$$ExternalSyntheticLambda9 remoteLabUiKt$$ExternalSyntheticLambda9 = new RemoteLabUiKt$$ExternalSyntheticLambda9();
                    remoteLabUiKt$$ExternalSyntheticLambda9.f$0 = remoteLabStateCopy$default;
                    remoteLabUiKt$$ExternalSyntheticLambda9.f$1 = workflowState;
                    remoteLabUiKt$$ExternalSyntheticLambda9.f$2 = z17;
                    boolean z26 = z3;
                    remoteLabUiKt$$ExternalSyntheticLambda9.f$3 = z26;
                    remoteLabUiKt$$ExternalSyntheticLambda9.f$4 = str5;
                    function4 = function2;
                    remoteLabUiKt$$ExternalSyntheticLambda9.f$5 = function4;
                    remoteLabUiKt$$ExternalSyntheticLambda9.f$6 = context;
                    remoteLabUiKt$$ExternalSyntheticLambda9.f$7 = managedActivityResultLauncherRememberLauncherForActivityResult;
                    remoteLabUiKt$$ExternalSyntheticLambda9.f$8 = softwareKeyboardController2;
                    remoteLabUiKt$$ExternalSyntheticLambda9.f$9 = mutableState28;
                    remoteLabUiKt$$ExternalSyntheticLambda9.f$10 = mutableState30;
                    remoteLabUiKt$$ExternalSyntheticLambda9.f$11 = connectPort;
                    remoteLabUiKt$$ExternalSyntheticLambda9.f$12 = str4;
                    remoteLabUiKt$$ExternalSyntheticLambda9.f$13 = mutableState31;
                    remoteLabUiKt$$ExternalSyntheticLambda9.f$14 = mutableState32;
                    remoteLabUiKt$$ExternalSyntheticLambda9.f$15 = mutableState42;
                    remoteLabUiKt$$ExternalSyntheticLambda9.f$16 = mutableStateCollectAsState;
                    remoteLabUiKt$$ExternalSyntheticLambda9.f$17 = mutableState33;
                    MutableState mutableState43 = mutableState33;
                    MutableState mutableState44 = mutableState22;
                    remoteLabUiKt$$ExternalSyntheticLambda9.f$18 = mutableState44;
                    VarHandle.storeStoreFence();
                    ComposableLambdaImpl composableLambdaImplRememberComposableLambda2 = Thread_jvmKt.rememberComposableLambda(-881165222, remoteLabUiKt$$ExternalSyntheticLambda9, composerImpl6);
                    RemoteLabUiKt$$ExternalSyntheticLambda10 remoteLabUiKt$$ExternalSyntheticLambda10 = new RemoteLabUiKt$$ExternalSyntheticLambda10();
                    remoteLabUiKt$$ExternalSyntheticLambda10.f$0 = remoteLabState3;
                    remoteLabUiKt$$ExternalSyntheticLambda10.f$1 = mutableState36;
                    remoteLabUiKt$$ExternalSyntheticLambda10.f$2 = context;
                    remoteLabUiKt$$ExternalSyntheticLambda10.f$3 = z17;
                    z2 = z;
                    remoteLabUiKt$$ExternalSyntheticLambda10.f$4 = z2;
                    remoteLabUiKt$$ExternalSyntheticLambda10.f$5 = str5;
                    workflowState2 = workflowState;
                    remoteLabUiKt$$ExternalSyntheticLambda10.f$6 = workflowState2;
                    remoteLabUiKt$$ExternalSyntheticLambda10.f$7 = z26;
                    remoteLabUiKt$$ExternalSyntheticLambda10.f$8 = managedActivityResultLauncherRememberLauncherForActivityResult;
                    remoteLabUiKt$$ExternalSyntheticLambda10.f$9 = function4;
                    remoteLabUiKt$$ExternalSyntheticLambda10.f$10 = function3;
                    remoteLabUiKt$$ExternalSyntheticLambda10.f$11 = connectPort;
                    remoteLabUiKt$$ExternalSyntheticLambda10.f$12 = mutableState;
                    remoteLabUiKt$$ExternalSyntheticLambda10.f$13 = mutableState28;
                    remoteLabUiKt$$ExternalSyntheticLambda10.f$14 = hapticFeedback3;
                    remoteLabUiKt$$ExternalSyntheticLambda10.f$15 = softwareKeyboardController2;
                    remoteLabUiKt$$ExternalSyntheticLambda10.f$16 = mutableState30;
                    remoteLabUiKt$$ExternalSyntheticLambda10.f$17 = str4;
                    remoteLabUiKt$$ExternalSyntheticLambda10.f$18 = mutableState31;
                    remoteLabUiKt$$ExternalSyntheticLambda10.f$19 = mutableState27;
                    remoteLabUiKt$$ExternalSyntheticLambda10.f$20 = mutableState35;
                    remoteLabUiKt$$ExternalSyntheticLambda10.f$21 = mutableState32;
                    remoteLabUiKt$$ExternalSyntheticLambda10.f$22 = mutableState42;
                    remoteLabUiKt$$ExternalSyntheticLambda10.f$23 = mutableStateCollectAsState;
                    remoteLabUiKt$$ExternalSyntheticLambda10.f$24 = mutableStateCollectAsState3;
                    remoteLabUiKt$$ExternalSyntheticLambda10.f$25 = mutableStateCollectAsState4;
                    remoteLabUiKt$$ExternalSyntheticLambda10.f$26 = mutableState43;
                    remoteLabUiKt$$ExternalSyntheticLambda10.f$27 = mutableState44;
                    remoteLabUiKt$$ExternalSyntheticLambda10.f$28 = mutableState29;
                    remoteLabUiKt$$ExternalSyntheticLambda10.f$29 = mutableState7;
                    remoteLabUiKt$$ExternalSyntheticLambda10.f$30 = mutableState37;
                    remoteLabUiKt$$ExternalSyntheticLambda10.f$31 = mutableState15;
                    remoteLabUiKt$$ExternalSyntheticLambda10.f$32 = parcelableSnapshotMutableIntState2;
                    VarHandle.storeStoreFence();
                    ComposerImpl composerImpl14 = composerImpl6;
                    function6 = function3;
                    ButtonKt.m219ScaffoldTvnljyQ(modifierTestTag, composableLambdaImplRememberComposableLambda, composableLambdaImplRememberComposableLambda2, null, null, 0, j, 0L, null, Thread_jvmKt.rememberComposableLambda(-905979228, remoteLabUiKt$$ExternalSyntheticLambda10, composerImpl6), composerImpl14, 806879664);
                    composerImpl = composerImpl14;
                } else {
                    composerImpl7 = composerImpl9;
                }
                composerImpl7 = composerImpl8;
                composerImpl2 = composerImpl8;
                i4 = i3;
                composerImpl3 = composerImpl7;
                Object objRememberedValue210 = composerImpl3.rememberedValue();
                neverEqualPolicy2 = neverEqualPolicy;
                obj = objRememberedValue210;
                if (i4 == 0) {
                    RemoteLabUiKt$$ExternalSyntheticLambda6 remoteLabUiKt$$ExternalSyntheticLambda8 = new RemoteLabUiKt$$ExternalSyntheticLambda6(i3);
                    remoteLabUiKt$$ExternalSyntheticLambda8.f$0 = remoteLabState2;
                    VarHandle.storeStoreFence();
                    composerImpl3.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda8);
                    obj = remoteLabUiKt$$ExternalSyntheticLambda8;
                } else {
                    RemoteLabUiKt$$ExternalSyntheticLambda6 remoteLabUiKt$$ExternalSyntheticLambda11 = new RemoteLabUiKt$$ExternalSyntheticLambda6(i3);
                    remoteLabUiKt$$ExternalSyntheticLambda11.f$0 = remoteLabState2;
                    VarHandle.storeStoreFence();
                    composerImpl3.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda11);
                    obj = remoteLabUiKt$$ExternalSyntheticLambda11;
                }
                mutableState = (MutableState) androidx.compose.ui.geometry.SizeKt.rememberSaveable(objArr, (Function0) obj, composerImpl3, i3);
                Object[] objArr9 = new Object[i3];
                objRememberedValue = composerImpl3.rememberedValue();
                if (objRememberedValue == neverEqualPolicy2) {
                    objRememberedValue = new Cta$$ExternalSyntheticLambda0((byte) 6);
                    composerImpl3.updateRememberedValue(objRememberedValue);
                }
                MutableState mutableState310 = (MutableState) androidx.compose.ui.geometry.SizeKt.rememberSaveable(objArr9, (Function0) objRememberedValue, composerImpl3, 48);
                objRememberedValue2 = composerImpl3.rememberedValue();
                if (objRememberedValue2 == neverEqualPolicy2) {
                    objRememberedValue2 = Updater.mutableStateOf$default(Boolean.FALSE);
                    composerImpl3.updateRememberedValue(objRememberedValue2);
                }
                mutableState2 = (MutableState) objRememberedValue2;
                Object[] objArr10 = new Object[i3];
                objRememberedValue3 = composerImpl3.rememberedValue();
                if (objRememberedValue3 == neverEqualPolicy2) {
                    objRememberedValue3 = new Cta$$ExternalSyntheticLambda0((byte) 7);
                    composerImpl3.updateRememberedValue(objRememberedValue3);
                }
                mutableState3 = (MutableState) androidx.compose.ui.geometry.SizeKt.rememberSaveable(objArr10, (Function0) objRememberedValue3, composerImpl3, 48);
                Object[] objArr11 = new Object[i3];
                if (i11 != 4) {
                    i5 = 1;
                } else {
                    i5 = 1;
                }
                Object objRememberedValue211 = composerImpl3.rememberedValue();
                obj2 = objRememberedValue211;
                if (i5 == 0) {
                    RemoteLabUiKt$$ExternalSyntheticLambda6 remoteLabUiKt$$ExternalSyntheticLambda12 = new RemoteLabUiKt$$ExternalSyntheticLambda6((byte) 1);
                    remoteLabUiKt$$ExternalSyntheticLambda12.f$0 = remoteLabState2;
                    VarHandle.storeStoreFence();
                    composerImpl3.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda12);
                    obj2 = remoteLabUiKt$$ExternalSyntheticLambda12;
                } else {
                    RemoteLabUiKt$$ExternalSyntheticLambda6 remoteLabUiKt$$ExternalSyntheticLambda13 = new RemoteLabUiKt$$ExternalSyntheticLambda6((byte) 1);
                    remoteLabUiKt$$ExternalSyntheticLambda13.f$0 = remoteLabState2;
                    VarHandle.storeStoreFence();
                    composerImpl3.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda13);
                    obj2 = remoteLabUiKt$$ExternalSyntheticLambda13;
                }
                mutableState4 = (MutableState) androidx.compose.ui.geometry.SizeKt.rememberSaveable(objArr11, (Function0) obj2, composerImpl3, i3);
                Object[] objArr12 = new Object[i3];
                objRememberedValue4 = composerImpl3.rememberedValue();
                if (objRememberedValue4 == neverEqualPolicy2) {
                    objRememberedValue4 = new Cta$$ExternalSyntheticLambda0((byte) 8);
                    composerImpl3.updateRememberedValue(objRememberedValue4);
                }
                mutableState5 = (MutableState) androidx.compose.ui.geometry.SizeKt.rememberSaveable(objArr12, (Function0) objRememberedValue4, composerImpl3, 48);
                Object[] objArr13 = new Object[i3];
                objRememberedValue5 = composerImpl3.rememberedValue();
                if (objRememberedValue5 == neverEqualPolicy2) {
                    objRememberedValue5 = new Cta$$ExternalSyntheticLambda0((byte) 9);
                    composerImpl3.updateRememberedValue(objRememberedValue5);
                }
                MutableState mutableState311 = (MutableState) androidx.compose.ui.geometry.SizeKt.rememberSaveable(objArr13, (Function0) objRememberedValue5, composerImpl3, 48);
                Object[] objArr14 = new Object[i3];
                objRememberedValue6 = composerImpl3.rememberedValue();
                if (objRememberedValue6 == neverEqualPolicy2) {
                    objRememberedValue6 = new Cta$$ExternalSyntheticLambda0((byte) 10);
                    composerImpl3.updateRememberedValue(objRememberedValue6);
                }
                MutableState mutableState312 = (MutableState) androidx.compose.ui.geometry.SizeKt.rememberSaveable(objArr14, (Function0) objRememberedValue6, composerImpl3, 48);
                objRememberedValue7 = composerImpl3.rememberedValue();
                if (objRememberedValue7 == neverEqualPolicy2) {
                    objRememberedValue7 = Updater.mutableStateOf$default(Boolean.FALSE);
                    composerImpl3.updateRememberedValue(objRememberedValue7);
                }
                mutableState6 = (MutableState) objRememberedValue7;
                objRememberedValue8 = composerImpl3.rememberedValue();
                if (objRememberedValue8 == neverEqualPolicy2) {
                    objRememberedValue8 = Updater.mutableStateOf$default(null);
                    composerImpl3.updateRememberedValue(objRememberedValue8);
                }
                mutableState7 = (MutableState) objRememberedValue8;
                objRememberedValue9 = composerImpl3.rememberedValue();
                if (objRememberedValue9 == neverEqualPolicy2) {
                    objRememberedValue9 = Updater.mutableStateOf$default(Boolean.valueOf(RemoteLabAdbHelper.hasLocalNetworkPermission(context2)));
                    composerImpl3.updateRememberedValue(objRememberedValue9);
                }
                mutableState8 = (MutableState) objRememberedValue9;
                objRememberedValue10 = composerImpl3.rememberedValue();
                if (objRememberedValue10 == neverEqualPolicy2) {
                    objRememberedValue10 = Updater.mutableStateOf$default(Boolean.valueOf(RemoteLabAdbHelper.hasNotificationPermission(context2)));
                    composerImpl3.updateRememberedValue(objRememberedValue10);
                }
                mutableState9 = (MutableState) objRememberedValue10;
                objRememberedValue11 = composerImpl3.rememberedValue();
                if (objRememberedValue11 == neverEqualPolicy2) {
                    if (RemoteLabAdbHelper.isPaired(context2)) {
                        z22 = true;
                    } else {
                        z22 = true;
                    }
                    objRememberedValue11 = Updater.mutableStateOf$default(Boolean.valueOf(z22));
                    composerImpl3.updateRememberedValue(objRememberedValue11);
                }
                mutableState10 = (MutableState) objRememberedValue11;
                objRememberedValue12 = composerImpl3.rememberedValue();
                if (objRememberedValue12 == neverEqualPolicy2) {
                    objRememberedValue12 = Updater.mutableStateOf$default(Boolean.valueOf(RemoteLabAdbHelper.isDeviceSecure(context2)));
                    composerImpl3.updateRememberedValue(objRememberedValue12);
                }
                mutableState11 = (MutableState) objRememberedValue12;
                objRememberedValue13 = composerImpl3.rememberedValue();
                if (objRememberedValue13 == neverEqualPolicy2) {
                    objRememberedValue13 = Updater.mutableStateOf$default(Boolean.valueOf(RemoteLabAdbHelper.hasWriteSecureSettings(context2)));
                    composerImpl3.updateRememberedValue(objRememberedValue13);
                }
                mutableState12 = (MutableState) objRememberedValue13;
                objRememberedValue14 = composerImpl3.rememberedValue();
                if (objRememberedValue14 == neverEqualPolicy2) {
                    objRememberedValue14 = Updater.mutableStateOf$default(workflowState.getConnectPort());
                    composerImpl3.updateRememberedValue(objRememberedValue14);
                }
                mutableState13 = (MutableState) objRememberedValue14;
                objRememberedValue15 = composerImpl3.rememberedValue();
                if (objRememberedValue15 == neverEqualPolicy2) {
                    objRememberedValue15 = new ParcelableSnapshotMutableIntState(0);
                    composerImpl3.updateRememberedValue(objRememberedValue15);
                }
                parcelableSnapshotMutableIntState = (ParcelableSnapshotMutableIntState) objRememberedValue15;
                if ((i2 & 458752) == 131072) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                Object objRememberedValue212 = composerImpl3.rememberedValue();
                if (z4) {
                    WorkflowUiKt$$ExternalSyntheticLambda26 workflowUiKt$$ExternalSyntheticLambda27 = new WorkflowUiKt$$ExternalSyntheticLambda26((byte) 4);
                    workflowUiKt$$ExternalSyntheticLambda27.f$0 = function1;
                    VarHandle.storeStoreFence();
                    composerImpl3.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda27);
                    obj3 = workflowUiKt$$ExternalSyntheticLambda27;
                } else {
                    WorkflowUiKt$$ExternalSyntheticLambda26 workflowUiKt$$ExternalSyntheticLambda28 = new WorkflowUiKt$$ExternalSyntheticLambda26((byte) 4);
                    workflowUiKt$$ExternalSyntheticLambda28.f$0 = function1;
                    VarHandle.storeStoreFence();
                    composerImpl3.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda28);
                    obj3 = workflowUiKt$$ExternalSyntheticLambda28;
                }
                androidx.compose.ui.geometry.SizeKt.BackHandler(false, (Function0) obj3, composerImpl3, 0, 1);
                boolValueOf = Boolean.valueOf(z23);
                Boolean boolValueOf5 = Boolean.valueOf(workflowState.getNeedsPairing());
                Integer connectPort3 = workflowState.getConnectPort();
                zChangedInstance = composerImpl3.changedInstance(workflowState);
                Object objRememberedValue213 = composerImpl3.rememberedValue();
                if (zChangedInstance) {
                    mutableState14 = mutableState12;
                    mutableState15 = mutableState11;
                    ComposerImpl composerImpl15 = composerImpl3;
                    mutableState16 = mutableState10;
                    z5 = true;
                    z6 = false;
                    mutableState17 = mutableState5;
                    mutableState18 = mutableState13;
                    bool = boolValueOf;
                    workflowState3 = workflowState;
                    mainViewModel$bridge$16$1 = new MainViewModel$bridge$16$1((Object) workflowState3, (Object) mutableState16, (Object) mutableState18, continuation, (byte) 20);
                    composerImpl15.updateRememberedValue(mainViewModel$bridge$16$1);
                    composerImpl4 = composerImpl15;
                } else {
                    mutableState14 = mutableState12;
                    mutableState15 = mutableState11;
                    ComposerImpl composerImpl16 = composerImpl3;
                    mutableState16 = mutableState10;
                    z5 = true;
                    z6 = false;
                    mutableState17 = mutableState5;
                    mutableState18 = mutableState13;
                    bool = boolValueOf;
                    workflowState3 = workflowState;
                    mainViewModel$bridge$16$1 = new MainViewModel$bridge$16$1((Object) workflowState3, (Object) mutableState16, (Object) mutableState18, continuation, (byte) 20);
                    composerImpl16.updateRememberedValue(mainViewModel$bridge$16$1);
                    composerImpl4 = composerImpl16;
                }
                Updater.LaunchedEffect(bool, boolValueOf5, connectPort3, (Function2) mainViewModel$bridge$16$1, composerImpl4);
                coroutineScope2 = coroutineScope;
                lifecycleOwner2 = lifecycleOwner;
                zChangedInstance2 = composerImpl4.changedInstance(context2) | composerImpl4.changedInstance(coroutineScope2) | composerImpl4.changedInstance(workflowState3) | composerImpl4.changedInstance(lifecycleOwner2);
                Object objRememberedValue214 = composerImpl4.rememberedValue();
                obj4 = objRememberedValue214;
                if (zChangedInstance2) {
                    RemoteLabUiKt$$ExternalSyntheticLambda19 remoteLabUiKt$$ExternalSyntheticLambda110 = new RemoteLabUiKt$$ExternalSyntheticLambda19();
                    remoteLabUiKt$$ExternalSyntheticLambda110.f$0 = lifecycleOwner2;
                    remoteLabUiKt$$ExternalSyntheticLambda110.f$1 = context2;
                    remoteLabUiKt$$ExternalSyntheticLambda110.f$2 = coroutineScope2;
                    remoteLabUiKt$$ExternalSyntheticLambda110.f$3 = mutableState8;
                    remoteLabUiKt$$ExternalSyntheticLambda110.f$4 = mutableState9;
                    remoteLabUiKt$$ExternalSyntheticLambda110.f$5 = mutableState14;
                    remoteLabUiKt$$ExternalSyntheticLambda110.f$6 = mutableState15;
                    remoteLabUiKt$$ExternalSyntheticLambda110.f$7 = mutableState7;
                    remoteLabUiKt$$ExternalSyntheticLambda110.f$8 = workflowState3;
                    remoteLabUiKt$$ExternalSyntheticLambda110.f$9 = mutableState16;
                    VarHandle.storeStoreFence();
                    composerImpl4.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda110);
                    obj4 = remoteLabUiKt$$ExternalSyntheticLambda110;
                } else {
                    RemoteLabUiKt$$ExternalSyntheticLambda19 remoteLabUiKt$$ExternalSyntheticLambda111 = new RemoteLabUiKt$$ExternalSyntheticLambda19();
                    remoteLabUiKt$$ExternalSyntheticLambda111.f$0 = lifecycleOwner2;
                    remoteLabUiKt$$ExternalSyntheticLambda111.f$1 = context2;
                    remoteLabUiKt$$ExternalSyntheticLambda111.f$2 = coroutineScope2;
                    remoteLabUiKt$$ExternalSyntheticLambda111.f$3 = mutableState8;
                    remoteLabUiKt$$ExternalSyntheticLambda111.f$4 = mutableState9;
                    remoteLabUiKt$$ExternalSyntheticLambda111.f$5 = mutableState14;
                    remoteLabUiKt$$ExternalSyntheticLambda111.f$6 = mutableState15;
                    remoteLabUiKt$$ExternalSyntheticLambda111.f$7 = mutableState7;
                    remoteLabUiKt$$ExternalSyntheticLambda111.f$8 = workflowState3;
                    remoteLabUiKt$$ExternalSyntheticLambda111.f$9 = mutableState16;
                    VarHandle.storeStoreFence();
                    composerImpl4.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda111);
                    obj4 = remoteLabUiKt$$ExternalSyntheticLambda111;
                }
                Updater.DisposableEffect(lifecycleOwner2, (Function1) obj4, composerImpl4);
                Boolean bool3 = (Boolean) mutableState8.getValue();
                bool3.booleanValue();
                Integer numValueOf3 = Integer.valueOf(parcelableSnapshotMutableIntState.getIntValue());
                handler2 = handler;
                zChangedInstance3 = composerImpl4.changedInstance(workflowState3) | composerImpl4.changedInstance(context2) | composerImpl4.changedInstance(handler2);
                mutableState19 = mutableState16;
                Object objRememberedValue215 = composerImpl4.rememberedValue();
                if (zChangedInstance3) {
                    WorkflowUiKt$$ExternalSyntheticLambda98 workflowUiKt$$ExternalSyntheticLambda910 = new WorkflowUiKt$$ExternalSyntheticLambda98((byte) 4);
                    workflowUiKt$$ExternalSyntheticLambda910.f$1 = workflowState3;
                    workflowUiKt$$ExternalSyntheticLambda910.f$0 = context2;
                    workflowUiKt$$ExternalSyntheticLambda910.f$2 = mutableState8;
                    workflowUiKt$$ExternalSyntheticLambda910.f$3 = mutableState18;
                    workflowUiKt$$ExternalSyntheticLambda910.f$4 = handler2;
                    VarHandle.storeStoreFence();
                    composerImpl4.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda910);
                    obj5 = workflowUiKt$$ExternalSyntheticLambda910;
                } else {
                    WorkflowUiKt$$ExternalSyntheticLambda98 workflowUiKt$$ExternalSyntheticLambda911 = new WorkflowUiKt$$ExternalSyntheticLambda98((byte) 4);
                    workflowUiKt$$ExternalSyntheticLambda911.f$1 = workflowState3;
                    workflowUiKt$$ExternalSyntheticLambda911.f$0 = context2;
                    workflowUiKt$$ExternalSyntheticLambda911.f$2 = mutableState8;
                    workflowUiKt$$ExternalSyntheticLambda911.f$3 = mutableState18;
                    workflowUiKt$$ExternalSyntheticLambda911.f$4 = handler2;
                    VarHandle.storeStoreFence();
                    composerImpl4.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda911);
                    obj5 = workflowUiKt$$ExternalSyntheticLambda911;
                }
                Updater.DisposableEffect(bool3, numValueOf3, (Function1) obj5, composerImpl4);
                Integer numValueOf4 = Integer.valueOf(((Number) mutableStateCollectAsState2.getValue()).intValue());
                mutableState20 = mutableState17;
                boolean zChanged7 = composerImpl4.changed(mutableStateCollectAsState2) | composerImpl4.changedInstance(context2) | composerImpl4.changed(mutableState20);
                i6 = i2 & 29360128;
                MutableState mutableState313 = mutableState14;
                if (i6 == 8388608) {
                    z7 = z5;
                } else {
                    z7 = z6;
                }
                z8 = zChanged7 | z7;
                Object objRememberedValue216 = composerImpl4.rememberedValue();
                if (z8) {
                    parcelableSnapshotMutableIntState2 = parcelableSnapshotMutableIntState;
                    i7 = 4;
                    i8 = i6;
                    remoteLabUiKt$RemoteSupportScreen$5$1 = new RemoteLabUiKt$RemoteSupportScreen$5$1(function2, mutableStateCollectAsState2, context2, mutableState19, mutableState20, parcelableSnapshotMutableIntState2, null);
                    function5 = function2;
                    context = context2;
                    mutableState21 = mutableState19;
                    composerImpl4.updateRememberedValue(remoteLabUiKt$RemoteSupportScreen$5$1);
                } else {
                    parcelableSnapshotMutableIntState2 = parcelableSnapshotMutableIntState;
                    i7 = 4;
                    i8 = i6;
                    remoteLabUiKt$RemoteSupportScreen$5$1 = new RemoteLabUiKt$RemoteSupportScreen$5$1(function2, mutableStateCollectAsState2, context2, mutableState19, mutableState20, parcelableSnapshotMutableIntState2, null);
                    function5 = function2;
                    context = context2;
                    mutableState21 = mutableState19;
                    composerImpl4.updateRememberedValue(remoteLabUiKt$RemoteSupportScreen$5$1);
                }
                Updater.LaunchedEffect(composerImpl4, numValueOf4, (Function2) remoteLabUiKt$RemoteSupportScreen$5$1);
                RemoteLabPhase remoteLabPhase2 = remoteLabState.phase;
                Boolean boolValueOf6 = Boolean.valueOf(remoteLabState.needsRepairing);
                if (i11 != i7) {
                    z9 = z5;
                } else {
                    z9 = z5;
                }
                zChangedInstance4 = z9 | composerImpl4.changedInstance(context) | composerImpl4.changed(mutableState20);
                Object objRememberedValue217 = composerImpl4.rememberedValue();
                if (zChangedInstance4) {
                    i9 = i11;
                    MutableState mutableState314 = mutableState21;
                    Context context5 = context;
                    mainActivityKt$App$7$1 = new MainActivityKt$App$7$1(remoteLabState, context5, mutableState314, mutableState20, null);
                    context = context5;
                    mutableState21 = mutableState314;
                    mutableState20 = mutableState20;
                    composerImpl4.updateRememberedValue(mainActivityKt$App$7$1);
                } else {
                    i9 = i11;
                    MutableState mutableState315 = mutableState21;
                    Context context6 = context;
                    mainActivityKt$App$7$1 = new MainActivityKt$App$7$1(remoteLabState, context6, mutableState315, mutableState20, null);
                    context = context6;
                    mutableState21 = mutableState315;
                    mutableState20 = mutableState20;
                    composerImpl4.updateRememberedValue(mainActivityKt$App$7$1);
                }
                Updater.LaunchedEffect(remoteLabPhase2, boolValueOf6, str2, (Function2) mainActivityKt$App$7$1, composerImpl4);
                ActivityResultContracts$OpenDocument activityResultContracts$OpenDocument2 = new ActivityResultContracts$OpenDocument((byte) 2);
                boolean zChangedInstance9 = composerImpl4.changedInstance(context);
                if (i8 == 8388608) {
                    z10 = z5;
                } else {
                    z10 = z6;
                }
                z11 = zChangedInstance9 | z10;
                Object objRememberedValue218 = composerImpl4.rememberedValue();
                if (z11) {
                    WorkflowUiKt$$ExternalSyntheticLambda98 workflowUiKt$$ExternalSyntheticLambda912 = new WorkflowUiKt$$ExternalSyntheticLambda98((byte) 5);
                    workflowUiKt$$ExternalSyntheticLambda912.f$0 = context;
                    workflowUiKt$$ExternalSyntheticLambda912.f$2 = function5;
                    workflowUiKt$$ExternalSyntheticLambda912.f$1 = mutableState8;
                    workflowUiKt$$ExternalSyntheticLambda912.f$3 = mutableState9;
                    mutableState22 = mutableState6;
                    workflowUiKt$$ExternalSyntheticLambda912.f$4 = mutableState22;
                    VarHandle.storeStoreFence();
                    composerImpl4.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda912);
                    obj6 = workflowUiKt$$ExternalSyntheticLambda912;
                } else {
                    WorkflowUiKt$$ExternalSyntheticLambda98 workflowUiKt$$ExternalSyntheticLambda913 = new WorkflowUiKt$$ExternalSyntheticLambda98((byte) 5);
                    workflowUiKt$$ExternalSyntheticLambda913.f$0 = context;
                    workflowUiKt$$ExternalSyntheticLambda913.f$2 = function5;
                    workflowUiKt$$ExternalSyntheticLambda913.f$1 = mutableState8;
                    workflowUiKt$$ExternalSyntheticLambda913.f$3 = mutableState9;
                    mutableState22 = mutableState6;
                    workflowUiKt$$ExternalSyntheticLambda913.f$4 = mutableState22;
                    VarHandle.storeStoreFence();
                    composerImpl4.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda913);
                    obj6 = workflowUiKt$$ExternalSyntheticLambda913;
                }
                managedActivityResultLauncherRememberLauncherForActivityResult = MathKt.rememberLauncherForActivityResult(activityResultContracts$OpenDocument2, (Function1) obj6, composerImpl4);
                boolean zChangedInstance10 = composerImpl4.changedInstance(context) | composerImpl4.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult);
                if (i8 == 8388608) {
                    z12 = z5;
                } else {
                    z12 = z6;
                }
                z13 = zChangedInstance10 | z12;
                objRememberedValue16 = composerImpl4.rememberedValue();
                if (z13) {
                    ComposerImpl composerImpl17 = composerImpl4;
                    MainViewModel$activate$4$response$1 mainViewModel$activate$4$response$2 = new MainViewModel$activate$4$response$1(context, function2, mutableState7, managedActivityResultLauncherRememberLauncherForActivityResult, mutableState8, mutableState9, null, (byte) 2);
                    mutableState23 = mutableState8;
                    mutableState24 = mutableState9;
                    composerImpl17.updateRememberedValue(mainViewModel$activate$4$response$2);
                    objRememberedValue16 = mainViewModel$activate$4$response$2;
                    composerImpl5 = composerImpl17;
                } else {
                    ComposerImpl composerImpl18 = composerImpl4;
                    MainViewModel$activate$4$response$1 mainViewModel$activate$4$response$3 = new MainViewModel$activate$4$response$1(context, function2, mutableState7, managedActivityResultLauncherRememberLauncherForActivityResult, mutableState8, mutableState9, null, (byte) 2);
                    mutableState23 = mutableState8;
                    mutableState24 = mutableState9;
                    composerImpl18.updateRememberedValue(mainViewModel$activate$4$response$3);
                    objRememberedValue16 = mainViewModel$activate$4$response$3;
                    composerImpl5 = composerImpl18;
                }
                Updater.LaunchedEffect(composerImpl5, Unit.INSTANCE, (Function2) objRememberedValue16);
                connectPort = (Integer) mutableState18.getValue();
                if (connectPort == null) {
                    connectPort = workflowState3.getConnectPort();
                }
                if (!workflowState3.developerOptions) {
                    z14 = z6;
                } else {
                    z14 = z6;
                }
                if (remoteLabState.getActive()) {
                    z15 = z6;
                } else {
                    z15 = z6;
                }
                objRememberedValue17 = composerImpl5.rememberedValue();
                if (objRememberedValue17 == neverEqualPolicy2) {
                    objRememberedValue17 = Updater.mutableStateOf$default(Boolean.valueOf(z14));
                    composerImpl5.updateRememberedValue(objRememberedValue17);
                }
                mutableState25 = (MutableState) objRememberedValue17;
                Boolean boolValueOf7 = Boolean.valueOf(z14);
                boolean zChanged8 = composerImpl5.changed(z14);
                if (i9 != 4) {
                    z16 = z5;
                } else {
                    z16 = z5;
                }
                mutableState26 = mutableState20;
                boolean zChanged9 = zChanged8 | z16 | composerImpl5.changed(mutableState26);
                hapticFeedback2 = hapticFeedback;
                zChangedInstance5 = zChanged9 | composerImpl5.changedInstance(hapticFeedback2);
                Object objRememberedValue32 = composerImpl5.rememberedValue();
                if (zChangedInstance5) {
                    hapticFeedback3 = hapticFeedback2;
                    mutableState27 = mutableState26;
                    z17 = z15;
                    mainActivityKt$App$2$1 = new MainActivityKt$App$2$1(z14, remoteLabState, hapticFeedback3, mutableState25, mutableState27, null, (byte) 15);
                    remoteLabState3 = remoteLabState;
                    composerImpl5.updateRememberedValue(mainActivityKt$App$2$1);
                } else {
                    hapticFeedback3 = hapticFeedback2;
                    mutableState27 = mutableState26;
                    z17 = z15;
                    mainActivityKt$App$2$1 = new MainActivityKt$App$2$1(z14, remoteLabState, hapticFeedback3, mutableState25, mutableState27, null, (byte) 15);
                    remoteLabState3 = remoteLabState;
                    composerImpl5.updateRememberedValue(mainActivityKt$App$2$1);
                }
                Updater.LaunchedEffect(composerImpl5, boolValueOf7, (Function2) mainActivityKt$App$2$1);
                i10 = i2;
                if ((i10 & 896) == 256) {
                    z18 = z5;
                } else {
                    z18 = z6;
                }
                if (i9 != 4) {
                    z19 = z5;
                } else {
                    z19 = z5;
                }
                mutableState28 = mutableState310;
                boolean zChanged10 = z19 | z18 | composerImpl5.changed(mutableState) | composerImpl5.changed(mutableState28) | composerImpl5.changed(mutableState27);
                if ((57344 & i10) == 16384) {
                    z20 = z5;
                } else {
                    z20 = z6;
                }
                z21 = zChanged10 | z20;
                Object objRememberedValue33 = composerImpl5.rememberedValue();
                if (z21) {
                    RemoteLabState remoteLabState6 = remoteLabState3;
                    MutableState mutableState316 = mutableState27;
                    mutableState29 = mutableState2;
                    anonymousClass9 = new JobReconciler.AnonymousClass9(str, remoteLabState6, function0, mutableState, mutableState28, mutableState29, mutableState316, null);
                    str3 = str;
                    remoteLabState3 = remoteLabState6;
                    mutableState28 = mutableState28;
                    mutableState27 = mutableState316;
                    composerImpl5.updateRememberedValue(anonymousClass9);
                } else {
                    RemoteLabState remoteLabState7 = remoteLabState3;
                    MutableState mutableState317 = mutableState27;
                    mutableState29 = mutableState2;
                    anonymousClass9 = new JobReconciler.AnonymousClass9(str, remoteLabState7, function0, mutableState, mutableState28, mutableState29, mutableState317, null);
                    str3 = str;
                    remoteLabState3 = remoteLabState7;
                    mutableState28 = mutableState28;
                    mutableState27 = mutableState317;
                    composerImpl5.updateRememberedValue(anonymousClass9);
                }
                Updater.LaunchedEffect(composerImpl5, str3, (Function2) anonymousClass9);
                Regex regex2 = RemoteLabProtocol.DEEP_LINK_CODE_REGEX;
                code = RemoteLabProtocol.formatCode((String) mutableState.getValue());
                strNormalizeCode = RemoteLabProtocol.normalizeCode((String) mutableState.getValue());
                Object[] objArr15 = {lifecycleOwner2, Boolean.valueOf(z17), strNormalizeCode, Boolean.valueOf(remoteLabState3.getActive())};
                boolean zChangedInstance11 = composerImpl5.changedInstance(lifecycleOwner2) | composerImpl5.changed(z17);
                if (i9 != 4) {
                    z5 = z6;
                }
                boolean zChanged11 = zChangedInstance11 | z5 | composerImpl5.changed(strNormalizeCode) | composerImpl5.changed(mutableState28) | composerImpl5.changedInstance(context) | composerImpl5.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult);
                softwareKeyboardController2 = softwareKeyboardController;
                zChanged = zChanged11 | composerImpl5.changed(softwareKeyboardController2) | composerImpl5.changed(mutableState3) | composerImpl5.changed(connectPort) | composerImpl5.changed(code) | composerImpl5.changed(mutableState4);
                objRememberedValue18 = composerImpl5.rememberedValue();
                if (zChanged) {
                    Context context7 = context;
                    ComposerImpl composerImpl19 = composerImpl5;
                    mutableState30 = mutableState3;
                    MutableState mutableState45 = mutableState24;
                    boolean z27 = z17;
                    mutableState31 = mutableState4;
                    str4 = code;
                    MutableState mutableState46 = mutableState23;
                    RemoteLabState remoteLabState8 = remoteLabState3;
                    objRememberedValue18 = new RemoteLabUiKt$RemoteSupportScreen$10$1(context7, managedActivityResultLauncherRememberLauncherForActivityResult, mutableState28, mutableState46, mutableState45, mutableState30, mutableState31, softwareKeyboardController2, lifecycleOwner2, remoteLabState8, connectPort, strNormalizeCode, str4, null, z27);
                    managedActivityResultLauncherRememberLauncherForActivityResult = managedActivityResultLauncherRememberLauncherForActivityResult;
                    str5 = strNormalizeCode;
                    context = context7;
                    mutableState32 = mutableState46;
                    remoteLabState3 = remoteLabState8;
                    z17 = z27;
                    mutableState33 = mutableState45;
                    ComposerImpl composerImpl110 = composerImpl19;
                    composerImpl110.updateRememberedValue(objRememberedValue18);
                    composerImpl6 = composerImpl110;
                } else {
                    Context context8 = context;
                    ComposerImpl composerImpl111 = composerImpl5;
                    mutableState30 = mutableState3;
                    MutableState mutableState47 = mutableState24;
                    boolean z28 = z17;
                    mutableState31 = mutableState4;
                    str4 = code;
                    MutableState mutableState48 = mutableState23;
                    RemoteLabState remoteLabState9 = remoteLabState3;
                    objRememberedValue18 = new RemoteLabUiKt$RemoteSupportScreen$10$1(context8, managedActivityResultLauncherRememberLauncherForActivityResult, mutableState28, mutableState48, mutableState47, mutableState30, mutableState31, softwareKeyboardController2, lifecycleOwner2, remoteLabState9, connectPort, strNormalizeCode, str4, null, z28);
                    managedActivityResultLauncherRememberLauncherForActivityResult = managedActivityResultLauncherRememberLauncherForActivityResult;
                    str5 = strNormalizeCode;
                    context = context8;
                    mutableState32 = mutableState48;
                    remoteLabState3 = remoteLabState9;
                    z17 = z28;
                    mutableState33 = mutableState47;
                    ComposerImpl composerImpl112 = composerImpl111;
                    composerImpl112.updateRememberedValue(objRememberedValue18);
                    composerImpl6 = composerImpl112;
                }
                Updater.LaunchedEffect(objArr15, (Function2) objRememberedValue18, composerImpl6);
                Modifier modifierTestTag2 = TestTagKt.testTag(OffsetKt.imePadding(SizeKt.FillWholeMaxSize), "remote_support_screen");
                MutableState mutableState49 = mutableState21;
                long j2 = ColorKt.Canvas;
                RemoteLabUiKt$$ExternalSyntheticLambda1 remoteLabUiKt$$ExternalSyntheticLambda2 = new RemoteLabUiKt$$ExternalSyntheticLambda1((byte) 2);
                remoteLabUiKt$$ExternalSyntheticLambda2.f$1 = remoteLabState3;
                remoteLabUiKt$$ExternalSyntheticLambda2.f$0 = z17;
                remoteLabUiKt$$ExternalSyntheticLambda2.f$2 = function1;
                VarHandle.storeStoreFence();
                ComposableLambdaImpl composableLambdaImplRememberComposableLambda3 = Thread_jvmKt.rememberComposableLambda(-473141607, remoteLabUiKt$$ExternalSyntheticLambda2, composerImpl6);
                RemoteLabUiKt$$ExternalSyntheticLambda9 remoteLabUiKt$$ExternalSyntheticLambda14 = new RemoteLabUiKt$$ExternalSyntheticLambda9();
                remoteLabUiKt$$ExternalSyntheticLambda14.f$0 = remoteLabStateCopy$default;
                remoteLabUiKt$$ExternalSyntheticLambda14.f$1 = workflowState;
                remoteLabUiKt$$ExternalSyntheticLambda14.f$2 = z17;
                boolean z29 = z3;
                remoteLabUiKt$$ExternalSyntheticLambda14.f$3 = z29;
                remoteLabUiKt$$ExternalSyntheticLambda14.f$4 = str5;
                function4 = function2;
                remoteLabUiKt$$ExternalSyntheticLambda14.f$5 = function4;
                remoteLabUiKt$$ExternalSyntheticLambda14.f$6 = context;
                remoteLabUiKt$$ExternalSyntheticLambda14.f$7 = managedActivityResultLauncherRememberLauncherForActivityResult;
                remoteLabUiKt$$ExternalSyntheticLambda14.f$8 = softwareKeyboardController2;
                remoteLabUiKt$$ExternalSyntheticLambda14.f$9 = mutableState28;
                remoteLabUiKt$$ExternalSyntheticLambda14.f$10 = mutableState30;
                remoteLabUiKt$$ExternalSyntheticLambda14.f$11 = connectPort;
                remoteLabUiKt$$ExternalSyntheticLambda14.f$12 = str4;
                remoteLabUiKt$$ExternalSyntheticLambda14.f$13 = mutableState31;
                remoteLabUiKt$$ExternalSyntheticLambda14.f$14 = mutableState32;
                remoteLabUiKt$$ExternalSyntheticLambda14.f$15 = mutableState49;
                remoteLabUiKt$$ExternalSyntheticLambda14.f$16 = mutableStateCollectAsState;
                remoteLabUiKt$$ExternalSyntheticLambda14.f$17 = mutableState33;
                MutableState mutableState410 = mutableState33;
                MutableState mutableState411 = mutableState22;
                remoteLabUiKt$$ExternalSyntheticLambda14.f$18 = mutableState411;
                VarHandle.storeStoreFence();
                ComposableLambdaImpl composableLambdaImplRememberComposableLambda4 = Thread_jvmKt.rememberComposableLambda(-881165222, remoteLabUiKt$$ExternalSyntheticLambda14, composerImpl6);
                RemoteLabUiKt$$ExternalSyntheticLambda10 remoteLabUiKt$$ExternalSyntheticLambda15 = new RemoteLabUiKt$$ExternalSyntheticLambda10();
                remoteLabUiKt$$ExternalSyntheticLambda15.f$0 = remoteLabState3;
                remoteLabUiKt$$ExternalSyntheticLambda15.f$1 = mutableState312;
                remoteLabUiKt$$ExternalSyntheticLambda15.f$2 = context;
                remoteLabUiKt$$ExternalSyntheticLambda15.f$3 = z17;
                z2 = z;
                remoteLabUiKt$$ExternalSyntheticLambda15.f$4 = z2;
                remoteLabUiKt$$ExternalSyntheticLambda15.f$5 = str5;
                workflowState2 = workflowState;
                remoteLabUiKt$$ExternalSyntheticLambda15.f$6 = workflowState2;
                remoteLabUiKt$$ExternalSyntheticLambda15.f$7 = z29;
                remoteLabUiKt$$ExternalSyntheticLambda15.f$8 = managedActivityResultLauncherRememberLauncherForActivityResult;
                remoteLabUiKt$$ExternalSyntheticLambda15.f$9 = function4;
                remoteLabUiKt$$ExternalSyntheticLambda15.f$10 = function3;
                remoteLabUiKt$$ExternalSyntheticLambda15.f$11 = connectPort;
                remoteLabUiKt$$ExternalSyntheticLambda15.f$12 = mutableState;
                remoteLabUiKt$$ExternalSyntheticLambda15.f$13 = mutableState28;
                remoteLabUiKt$$ExternalSyntheticLambda15.f$14 = hapticFeedback3;
                remoteLabUiKt$$ExternalSyntheticLambda15.f$15 = softwareKeyboardController2;
                remoteLabUiKt$$ExternalSyntheticLambda15.f$16 = mutableState30;
                remoteLabUiKt$$ExternalSyntheticLambda15.f$17 = str4;
                remoteLabUiKt$$ExternalSyntheticLambda15.f$18 = mutableState31;
                remoteLabUiKt$$ExternalSyntheticLambda15.f$19 = mutableState27;
                remoteLabUiKt$$ExternalSyntheticLambda15.f$20 = mutableState311;
                remoteLabUiKt$$ExternalSyntheticLambda15.f$21 = mutableState32;
                remoteLabUiKt$$ExternalSyntheticLambda15.f$22 = mutableState49;
                remoteLabUiKt$$ExternalSyntheticLambda15.f$23 = mutableStateCollectAsState;
                remoteLabUiKt$$ExternalSyntheticLambda15.f$24 = mutableStateCollectAsState3;
                remoteLabUiKt$$ExternalSyntheticLambda15.f$25 = mutableStateCollectAsState4;
                remoteLabUiKt$$ExternalSyntheticLambda15.f$26 = mutableState410;
                remoteLabUiKt$$ExternalSyntheticLambda15.f$27 = mutableState411;
                remoteLabUiKt$$ExternalSyntheticLambda15.f$28 = mutableState29;
                remoteLabUiKt$$ExternalSyntheticLambda15.f$29 = mutableState7;
                remoteLabUiKt$$ExternalSyntheticLambda15.f$30 = mutableState313;
                remoteLabUiKt$$ExternalSyntheticLambda15.f$31 = mutableState15;
                remoteLabUiKt$$ExternalSyntheticLambda15.f$32 = parcelableSnapshotMutableIntState2;
                VarHandle.storeStoreFence();
                ComposerImpl composerImpl113 = composerImpl6;
                function6 = function3;
                ButtonKt.m219ScaffoldTvnljyQ(modifierTestTag2, composableLambdaImplRememberComposableLambda3, composableLambdaImplRememberComposableLambda4, null, null, 0, j2, 0L, null, Thread_jvmKt.rememberComposableLambda(-905979228, remoteLabUiKt$$ExternalSyntheticLambda15, composerImpl6), composerImpl113, 806879664);
                composerImpl = composerImpl113;
            } else {
                composerImpl2 = composerImpl9;
            }
            composerImpl7 = composerImpl8;
            composerImpl2 = composerImpl8;
            i4 = 1;
            composerImpl3 = composerImpl2;
            Object objRememberedValue219 = composerImpl3.rememberedValue();
            neverEqualPolicy2 = neverEqualPolicy;
            obj = objRememberedValue219;
            if (i4 == 0) {
                RemoteLabUiKt$$ExternalSyntheticLambda6 remoteLabUiKt$$ExternalSyntheticLambda16 = new RemoteLabUiKt$$ExternalSyntheticLambda6(i3);
                remoteLabUiKt$$ExternalSyntheticLambda16.f$0 = remoteLabState2;
                VarHandle.storeStoreFence();
                composerImpl3.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda16);
                obj = remoteLabUiKt$$ExternalSyntheticLambda16;
            } else {
                RemoteLabUiKt$$ExternalSyntheticLambda6 remoteLabUiKt$$ExternalSyntheticLambda17 = new RemoteLabUiKt$$ExternalSyntheticLambda6(i3);
                remoteLabUiKt$$ExternalSyntheticLambda17.f$0 = remoteLabState2;
                VarHandle.storeStoreFence();
                composerImpl3.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda17);
                obj = remoteLabUiKt$$ExternalSyntheticLambda17;
            }
            mutableState = (MutableState) androidx.compose.ui.geometry.SizeKt.rememberSaveable(objArr, (Function0) obj, composerImpl3, i3);
            Object[] objArr16 = new Object[i3];
            objRememberedValue = composerImpl3.rememberedValue();
            if (objRememberedValue == neverEqualPolicy2) {
                objRememberedValue = new Cta$$ExternalSyntheticLambda0((byte) 6);
                composerImpl3.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState318 = (MutableState) androidx.compose.ui.geometry.SizeKt.rememberSaveable(objArr16, (Function0) objRememberedValue, composerImpl3, 48);
            objRememberedValue2 = composerImpl3.rememberedValue();
            if (objRememberedValue2 == neverEqualPolicy2) {
                objRememberedValue2 = Updater.mutableStateOf$default(Boolean.FALSE);
                composerImpl3.updateRememberedValue(objRememberedValue2);
            }
            mutableState2 = (MutableState) objRememberedValue2;
            Object[] objArr17 = new Object[i3];
            objRememberedValue3 = composerImpl3.rememberedValue();
            if (objRememberedValue3 == neverEqualPolicy2) {
                objRememberedValue3 = new Cta$$ExternalSyntheticLambda0((byte) 7);
                composerImpl3.updateRememberedValue(objRememberedValue3);
            }
            mutableState3 = (MutableState) androidx.compose.ui.geometry.SizeKt.rememberSaveable(objArr17, (Function0) objRememberedValue3, composerImpl3, 48);
            Object[] objArr18 = new Object[i3];
            if (i11 != 4) {
                i5 = 1;
            } else {
                i5 = 1;
            }
            Object objRememberedValue2110 = composerImpl3.rememberedValue();
            obj2 = objRememberedValue2110;
            if (i5 == 0) {
                RemoteLabUiKt$$ExternalSyntheticLambda6 remoteLabUiKt$$ExternalSyntheticLambda18 = new RemoteLabUiKt$$ExternalSyntheticLambda6((byte) 1);
                remoteLabUiKt$$ExternalSyntheticLambda18.f$0 = remoteLabState2;
                VarHandle.storeStoreFence();
                composerImpl3.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda18);
                obj2 = remoteLabUiKt$$ExternalSyntheticLambda18;
            } else {
                RemoteLabUiKt$$ExternalSyntheticLambda6 remoteLabUiKt$$ExternalSyntheticLambda112 = new RemoteLabUiKt$$ExternalSyntheticLambda6((byte) 1);
                remoteLabUiKt$$ExternalSyntheticLambda112.f$0 = remoteLabState2;
                VarHandle.storeStoreFence();
                composerImpl3.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda112);
                obj2 = remoteLabUiKt$$ExternalSyntheticLambda112;
            }
            mutableState4 = (MutableState) androidx.compose.ui.geometry.SizeKt.rememberSaveable(objArr18, (Function0) obj2, composerImpl3, i3);
            Object[] objArr19 = new Object[i3];
            objRememberedValue4 = composerImpl3.rememberedValue();
            if (objRememberedValue4 == neverEqualPolicy2) {
                objRememberedValue4 = new Cta$$ExternalSyntheticLambda0((byte) 8);
                composerImpl3.updateRememberedValue(objRememberedValue4);
            }
            mutableState5 = (MutableState) androidx.compose.ui.geometry.SizeKt.rememberSaveable(objArr19, (Function0) objRememberedValue4, composerImpl3, 48);
            Object[] objArr110 = new Object[i3];
            objRememberedValue5 = composerImpl3.rememberedValue();
            if (objRememberedValue5 == neverEqualPolicy2) {
                objRememberedValue5 = new Cta$$ExternalSyntheticLambda0((byte) 9);
                composerImpl3.updateRememberedValue(objRememberedValue5);
            }
            MutableState mutableState319 = (MutableState) androidx.compose.ui.geometry.SizeKt.rememberSaveable(objArr110, (Function0) objRememberedValue5, composerImpl3, 48);
            Object[] objArr111 = new Object[i3];
            objRememberedValue6 = composerImpl3.rememberedValue();
            if (objRememberedValue6 == neverEqualPolicy2) {
                objRememberedValue6 = new Cta$$ExternalSyntheticLambda0((byte) 10);
                composerImpl3.updateRememberedValue(objRememberedValue6);
            }
            MutableState mutableState3110 = (MutableState) androidx.compose.ui.geometry.SizeKt.rememberSaveable(objArr111, (Function0) objRememberedValue6, composerImpl3, 48);
            objRememberedValue7 = composerImpl3.rememberedValue();
            if (objRememberedValue7 == neverEqualPolicy2) {
                objRememberedValue7 = Updater.mutableStateOf$default(Boolean.FALSE);
                composerImpl3.updateRememberedValue(objRememberedValue7);
            }
            mutableState6 = (MutableState) objRememberedValue7;
            objRememberedValue8 = composerImpl3.rememberedValue();
            if (objRememberedValue8 == neverEqualPolicy2) {
                objRememberedValue8 = Updater.mutableStateOf$default(null);
                composerImpl3.updateRememberedValue(objRememberedValue8);
            }
            mutableState7 = (MutableState) objRememberedValue8;
            objRememberedValue9 = composerImpl3.rememberedValue();
            if (objRememberedValue9 == neverEqualPolicy2) {
                objRememberedValue9 = Updater.mutableStateOf$default(Boolean.valueOf(RemoteLabAdbHelper.hasLocalNetworkPermission(context2)));
                composerImpl3.updateRememberedValue(objRememberedValue9);
            }
            mutableState8 = (MutableState) objRememberedValue9;
            objRememberedValue10 = composerImpl3.rememberedValue();
            if (objRememberedValue10 == neverEqualPolicy2) {
                objRememberedValue10 = Updater.mutableStateOf$default(Boolean.valueOf(RemoteLabAdbHelper.hasNotificationPermission(context2)));
                composerImpl3.updateRememberedValue(objRememberedValue10);
            }
            mutableState9 = (MutableState) objRememberedValue10;
            objRememberedValue11 = composerImpl3.rememberedValue();
            if (objRememberedValue11 == neverEqualPolicy2) {
                if (RemoteLabAdbHelper.isPaired(context2)) {
                    z22 = true;
                } else {
                    z22 = true;
                }
                objRememberedValue11 = Updater.mutableStateOf$default(Boolean.valueOf(z22));
                composerImpl3.updateRememberedValue(objRememberedValue11);
            }
            mutableState10 = (MutableState) objRememberedValue11;
            objRememberedValue12 = composerImpl3.rememberedValue();
            if (objRememberedValue12 == neverEqualPolicy2) {
                objRememberedValue12 = Updater.mutableStateOf$default(Boolean.valueOf(RemoteLabAdbHelper.isDeviceSecure(context2)));
                composerImpl3.updateRememberedValue(objRememberedValue12);
            }
            mutableState11 = (MutableState) objRememberedValue12;
            objRememberedValue13 = composerImpl3.rememberedValue();
            if (objRememberedValue13 == neverEqualPolicy2) {
                objRememberedValue13 = Updater.mutableStateOf$default(Boolean.valueOf(RemoteLabAdbHelper.hasWriteSecureSettings(context2)));
                composerImpl3.updateRememberedValue(objRememberedValue13);
            }
            mutableState12 = (MutableState) objRememberedValue13;
            objRememberedValue14 = composerImpl3.rememberedValue();
            if (objRememberedValue14 == neverEqualPolicy2) {
                objRememberedValue14 = Updater.mutableStateOf$default(workflowState.getConnectPort());
                composerImpl3.updateRememberedValue(objRememberedValue14);
            }
            mutableState13 = (MutableState) objRememberedValue14;
            objRememberedValue15 = composerImpl3.rememberedValue();
            if (objRememberedValue15 == neverEqualPolicy2) {
                objRememberedValue15 = new ParcelableSnapshotMutableIntState(0);
                composerImpl3.updateRememberedValue(objRememberedValue15);
            }
            parcelableSnapshotMutableIntState = (ParcelableSnapshotMutableIntState) objRememberedValue15;
            if ((i2 & 458752) == 131072) {
                z4 = true;
            } else {
                z4 = false;
            }
            Object objRememberedValue2111 = composerImpl3.rememberedValue();
            if (z4) {
                WorkflowUiKt$$ExternalSyntheticLambda26 workflowUiKt$$ExternalSyntheticLambda29 = new WorkflowUiKt$$ExternalSyntheticLambda26((byte) 4);
                workflowUiKt$$ExternalSyntheticLambda29.f$0 = function1;
                VarHandle.storeStoreFence();
                composerImpl3.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda29);
                obj3 = workflowUiKt$$ExternalSyntheticLambda29;
            } else {
                WorkflowUiKt$$ExternalSyntheticLambda26 workflowUiKt$$ExternalSyntheticLambda210 = new WorkflowUiKt$$ExternalSyntheticLambda26((byte) 4);
                workflowUiKt$$ExternalSyntheticLambda210.f$0 = function1;
                VarHandle.storeStoreFence();
                composerImpl3.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda210);
                obj3 = workflowUiKt$$ExternalSyntheticLambda210;
            }
            androidx.compose.ui.geometry.SizeKt.BackHandler(false, (Function0) obj3, composerImpl3, 0, 1);
            boolValueOf = Boolean.valueOf(z23);
            Boolean boolValueOf8 = Boolean.valueOf(workflowState.getNeedsPairing());
            Integer connectPort4 = workflowState.getConnectPort();
            zChangedInstance = composerImpl3.changedInstance(workflowState);
            Object objRememberedValue2112 = composerImpl3.rememberedValue();
            if (zChangedInstance) {
                mutableState14 = mutableState12;
                mutableState15 = mutableState11;
                ComposerImpl composerImpl114 = composerImpl3;
                mutableState16 = mutableState10;
                z5 = true;
                z6 = false;
                mutableState17 = mutableState5;
                mutableState18 = mutableState13;
                bool = boolValueOf;
                workflowState3 = workflowState;
                mainViewModel$bridge$16$1 = new MainViewModel$bridge$16$1((Object) workflowState3, (Object) mutableState16, (Object) mutableState18, continuation, (byte) 20);
                composerImpl114.updateRememberedValue(mainViewModel$bridge$16$1);
                composerImpl4 = composerImpl114;
            } else {
                mutableState14 = mutableState12;
                mutableState15 = mutableState11;
                ComposerImpl composerImpl115 = composerImpl3;
                mutableState16 = mutableState10;
                z5 = true;
                z6 = false;
                mutableState17 = mutableState5;
                mutableState18 = mutableState13;
                bool = boolValueOf;
                workflowState3 = workflowState;
                mainViewModel$bridge$16$1 = new MainViewModel$bridge$16$1((Object) workflowState3, (Object) mutableState16, (Object) mutableState18, continuation, (byte) 20);
                composerImpl115.updateRememberedValue(mainViewModel$bridge$16$1);
                composerImpl4 = composerImpl115;
            }
            Updater.LaunchedEffect(bool, boolValueOf8, connectPort4, (Function2) mainViewModel$bridge$16$1, composerImpl4);
            coroutineScope2 = coroutineScope;
            lifecycleOwner2 = lifecycleOwner;
            zChangedInstance2 = composerImpl4.changedInstance(context2) | composerImpl4.changedInstance(coroutineScope2) | composerImpl4.changedInstance(workflowState3) | composerImpl4.changedInstance(lifecycleOwner2);
            Object objRememberedValue2113 = composerImpl4.rememberedValue();
            obj4 = objRememberedValue2113;
            if (zChangedInstance2) {
                RemoteLabUiKt$$ExternalSyntheticLambda19 remoteLabUiKt$$ExternalSyntheticLambda113 = new RemoteLabUiKt$$ExternalSyntheticLambda19();
                remoteLabUiKt$$ExternalSyntheticLambda113.f$0 = lifecycleOwner2;
                remoteLabUiKt$$ExternalSyntheticLambda113.f$1 = context2;
                remoteLabUiKt$$ExternalSyntheticLambda113.f$2 = coroutineScope2;
                remoteLabUiKt$$ExternalSyntheticLambda113.f$3 = mutableState8;
                remoteLabUiKt$$ExternalSyntheticLambda113.f$4 = mutableState9;
                remoteLabUiKt$$ExternalSyntheticLambda113.f$5 = mutableState14;
                remoteLabUiKt$$ExternalSyntheticLambda113.f$6 = mutableState15;
                remoteLabUiKt$$ExternalSyntheticLambda113.f$7 = mutableState7;
                remoteLabUiKt$$ExternalSyntheticLambda113.f$8 = workflowState3;
                remoteLabUiKt$$ExternalSyntheticLambda113.f$9 = mutableState16;
                VarHandle.storeStoreFence();
                composerImpl4.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda113);
                obj4 = remoteLabUiKt$$ExternalSyntheticLambda113;
            } else {
                RemoteLabUiKt$$ExternalSyntheticLambda19 remoteLabUiKt$$ExternalSyntheticLambda114 = new RemoteLabUiKt$$ExternalSyntheticLambda19();
                remoteLabUiKt$$ExternalSyntheticLambda114.f$0 = lifecycleOwner2;
                remoteLabUiKt$$ExternalSyntheticLambda114.f$1 = context2;
                remoteLabUiKt$$ExternalSyntheticLambda114.f$2 = coroutineScope2;
                remoteLabUiKt$$ExternalSyntheticLambda114.f$3 = mutableState8;
                remoteLabUiKt$$ExternalSyntheticLambda114.f$4 = mutableState9;
                remoteLabUiKt$$ExternalSyntheticLambda114.f$5 = mutableState14;
                remoteLabUiKt$$ExternalSyntheticLambda114.f$6 = mutableState15;
                remoteLabUiKt$$ExternalSyntheticLambda114.f$7 = mutableState7;
                remoteLabUiKt$$ExternalSyntheticLambda114.f$8 = workflowState3;
                remoteLabUiKt$$ExternalSyntheticLambda114.f$9 = mutableState16;
                VarHandle.storeStoreFence();
                composerImpl4.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda114);
                obj4 = remoteLabUiKt$$ExternalSyntheticLambda114;
            }
            Updater.DisposableEffect(lifecycleOwner2, (Function1) obj4, composerImpl4);
            Boolean bool4 = (Boolean) mutableState8.getValue();
            bool4.booleanValue();
            Integer numValueOf5 = Integer.valueOf(parcelableSnapshotMutableIntState.getIntValue());
            handler2 = handler;
            zChangedInstance3 = composerImpl4.changedInstance(workflowState3) | composerImpl4.changedInstance(context2) | composerImpl4.changedInstance(handler2);
            mutableState19 = mutableState16;
            Object objRememberedValue2114 = composerImpl4.rememberedValue();
            if (zChangedInstance3) {
                WorkflowUiKt$$ExternalSyntheticLambda98 workflowUiKt$$ExternalSyntheticLambda914 = new WorkflowUiKt$$ExternalSyntheticLambda98((byte) 4);
                workflowUiKt$$ExternalSyntheticLambda914.f$1 = workflowState3;
                workflowUiKt$$ExternalSyntheticLambda914.f$0 = context2;
                workflowUiKt$$ExternalSyntheticLambda914.f$2 = mutableState8;
                workflowUiKt$$ExternalSyntheticLambda914.f$3 = mutableState18;
                workflowUiKt$$ExternalSyntheticLambda914.f$4 = handler2;
                VarHandle.storeStoreFence();
                composerImpl4.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda914);
                obj5 = workflowUiKt$$ExternalSyntheticLambda914;
            } else {
                WorkflowUiKt$$ExternalSyntheticLambda98 workflowUiKt$$ExternalSyntheticLambda915 = new WorkflowUiKt$$ExternalSyntheticLambda98((byte) 4);
                workflowUiKt$$ExternalSyntheticLambda915.f$1 = workflowState3;
                workflowUiKt$$ExternalSyntheticLambda915.f$0 = context2;
                workflowUiKt$$ExternalSyntheticLambda915.f$2 = mutableState8;
                workflowUiKt$$ExternalSyntheticLambda915.f$3 = mutableState18;
                workflowUiKt$$ExternalSyntheticLambda915.f$4 = handler2;
                VarHandle.storeStoreFence();
                composerImpl4.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda915);
                obj5 = workflowUiKt$$ExternalSyntheticLambda915;
            }
            Updater.DisposableEffect(bool4, numValueOf5, (Function1) obj5, composerImpl4);
            Integer numValueOf6 = Integer.valueOf(((Number) mutableStateCollectAsState2.getValue()).intValue());
            mutableState20 = mutableState17;
            boolean zChanged12 = composerImpl4.changed(mutableStateCollectAsState2) | composerImpl4.changedInstance(context2) | composerImpl4.changed(mutableState20);
            i6 = i2 & 29360128;
            MutableState mutableState3111 = mutableState14;
            if (i6 == 8388608) {
                z7 = z5;
            } else {
                z7 = z6;
            }
            z8 = zChanged12 | z7;
            Object objRememberedValue2115 = composerImpl4.rememberedValue();
            if (z8) {
                parcelableSnapshotMutableIntState2 = parcelableSnapshotMutableIntState;
                i7 = 4;
                i8 = i6;
                remoteLabUiKt$RemoteSupportScreen$5$1 = new RemoteLabUiKt$RemoteSupportScreen$5$1(function2, mutableStateCollectAsState2, context2, mutableState19, mutableState20, parcelableSnapshotMutableIntState2, null);
                function5 = function2;
                context = context2;
                mutableState21 = mutableState19;
                composerImpl4.updateRememberedValue(remoteLabUiKt$RemoteSupportScreen$5$1);
            } else {
                parcelableSnapshotMutableIntState2 = parcelableSnapshotMutableIntState;
                i7 = 4;
                i8 = i6;
                remoteLabUiKt$RemoteSupportScreen$5$1 = new RemoteLabUiKt$RemoteSupportScreen$5$1(function2, mutableStateCollectAsState2, context2, mutableState19, mutableState20, parcelableSnapshotMutableIntState2, null);
                function5 = function2;
                context = context2;
                mutableState21 = mutableState19;
                composerImpl4.updateRememberedValue(remoteLabUiKt$RemoteSupportScreen$5$1);
            }
            Updater.LaunchedEffect(composerImpl4, numValueOf6, (Function2) remoteLabUiKt$RemoteSupportScreen$5$1);
            RemoteLabPhase remoteLabPhase3 = remoteLabState.phase;
            Boolean boolValueOf9 = Boolean.valueOf(remoteLabState.needsRepairing);
            if (i11 != i7) {
                z9 = z5;
            } else {
                z9 = z5;
            }
            zChangedInstance4 = z9 | composerImpl4.changedInstance(context) | composerImpl4.changed(mutableState20);
            Object objRememberedValue2116 = composerImpl4.rememberedValue();
            if (zChangedInstance4) {
                i9 = i11;
                MutableState mutableState3112 = mutableState21;
                Context context9 = context;
                mainActivityKt$App$7$1 = new MainActivityKt$App$7$1(remoteLabState, context9, mutableState3112, mutableState20, null);
                context = context9;
                mutableState21 = mutableState3112;
                mutableState20 = mutableState20;
                composerImpl4.updateRememberedValue(mainActivityKt$App$7$1);
            } else {
                i9 = i11;
                MutableState mutableState3113 = mutableState21;
                Context context10 = context;
                mainActivityKt$App$7$1 = new MainActivityKt$App$7$1(remoteLabState, context10, mutableState3113, mutableState20, null);
                context = context10;
                mutableState21 = mutableState3113;
                mutableState20 = mutableState20;
                composerImpl4.updateRememberedValue(mainActivityKt$App$7$1);
            }
            Updater.LaunchedEffect(remoteLabPhase3, boolValueOf9, str2, (Function2) mainActivityKt$App$7$1, composerImpl4);
            ActivityResultContracts$OpenDocument activityResultContracts$OpenDocument3 = new ActivityResultContracts$OpenDocument((byte) 2);
            boolean zChangedInstance12 = composerImpl4.changedInstance(context);
            if (i8 == 8388608) {
                z10 = z5;
            } else {
                z10 = z6;
            }
            z11 = zChangedInstance12 | z10;
            Object objRememberedValue2117 = composerImpl4.rememberedValue();
            if (z11) {
                WorkflowUiKt$$ExternalSyntheticLambda98 workflowUiKt$$ExternalSyntheticLambda916 = new WorkflowUiKt$$ExternalSyntheticLambda98((byte) 5);
                workflowUiKt$$ExternalSyntheticLambda916.f$0 = context;
                workflowUiKt$$ExternalSyntheticLambda916.f$2 = function5;
                workflowUiKt$$ExternalSyntheticLambda916.f$1 = mutableState8;
                workflowUiKt$$ExternalSyntheticLambda916.f$3 = mutableState9;
                mutableState22 = mutableState6;
                workflowUiKt$$ExternalSyntheticLambda916.f$4 = mutableState22;
                VarHandle.storeStoreFence();
                composerImpl4.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda916);
                obj6 = workflowUiKt$$ExternalSyntheticLambda916;
            } else {
                WorkflowUiKt$$ExternalSyntheticLambda98 workflowUiKt$$ExternalSyntheticLambda917 = new WorkflowUiKt$$ExternalSyntheticLambda98((byte) 5);
                workflowUiKt$$ExternalSyntheticLambda917.f$0 = context;
                workflowUiKt$$ExternalSyntheticLambda917.f$2 = function5;
                workflowUiKt$$ExternalSyntheticLambda917.f$1 = mutableState8;
                workflowUiKt$$ExternalSyntheticLambda917.f$3 = mutableState9;
                mutableState22 = mutableState6;
                workflowUiKt$$ExternalSyntheticLambda917.f$4 = mutableState22;
                VarHandle.storeStoreFence();
                composerImpl4.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda917);
                obj6 = workflowUiKt$$ExternalSyntheticLambda917;
            }
            managedActivityResultLauncherRememberLauncherForActivityResult = MathKt.rememberLauncherForActivityResult(activityResultContracts$OpenDocument3, (Function1) obj6, composerImpl4);
            boolean zChangedInstance13 = composerImpl4.changedInstance(context) | composerImpl4.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult);
            if (i8 == 8388608) {
                z12 = z5;
            } else {
                z12 = z6;
            }
            z13 = zChangedInstance13 | z12;
            objRememberedValue16 = composerImpl4.rememberedValue();
            if (z13) {
                ComposerImpl composerImpl116 = composerImpl4;
                MainViewModel$activate$4$response$1 mainViewModel$activate$4$response$4 = new MainViewModel$activate$4$response$1(context, function2, mutableState7, managedActivityResultLauncherRememberLauncherForActivityResult, mutableState8, mutableState9, null, (byte) 2);
                mutableState23 = mutableState8;
                mutableState24 = mutableState9;
                composerImpl116.updateRememberedValue(mainViewModel$activate$4$response$4);
                objRememberedValue16 = mainViewModel$activate$4$response$4;
                composerImpl5 = composerImpl116;
            } else {
                ComposerImpl composerImpl117 = composerImpl4;
                MainViewModel$activate$4$response$1 mainViewModel$activate$4$response$5 = new MainViewModel$activate$4$response$1(context, function2, mutableState7, managedActivityResultLauncherRememberLauncherForActivityResult, mutableState8, mutableState9, null, (byte) 2);
                mutableState23 = mutableState8;
                mutableState24 = mutableState9;
                composerImpl117.updateRememberedValue(mainViewModel$activate$4$response$5);
                objRememberedValue16 = mainViewModel$activate$4$response$5;
                composerImpl5 = composerImpl117;
            }
            Updater.LaunchedEffect(composerImpl5, Unit.INSTANCE, (Function2) objRememberedValue16);
            connectPort = (Integer) mutableState18.getValue();
            if (connectPort == null) {
                connectPort = workflowState3.getConnectPort();
            }
            if (!workflowState3.developerOptions) {
                z14 = z6;
            } else {
                z14 = z6;
            }
            if (remoteLabState.getActive()) {
                z15 = z6;
            } else {
                z15 = z6;
            }
            objRememberedValue17 = composerImpl5.rememberedValue();
            if (objRememberedValue17 == neverEqualPolicy2) {
                objRememberedValue17 = Updater.mutableStateOf$default(Boolean.valueOf(z14));
                composerImpl5.updateRememberedValue(objRememberedValue17);
            }
            mutableState25 = (MutableState) objRememberedValue17;
            Boolean boolValueOf10 = Boolean.valueOf(z14);
            boolean zChanged13 = composerImpl5.changed(z14);
            if (i9 != 4) {
                z16 = z5;
            } else {
                z16 = z5;
            }
            mutableState26 = mutableState20;
            boolean zChanged14 = zChanged13 | z16 | composerImpl5.changed(mutableState26);
            hapticFeedback2 = hapticFeedback;
            zChangedInstance5 = zChanged14 | composerImpl5.changedInstance(hapticFeedback2);
            Object objRememberedValue34 = composerImpl5.rememberedValue();
            if (zChangedInstance5) {
                hapticFeedback3 = hapticFeedback2;
                mutableState27 = mutableState26;
                z17 = z15;
                mainActivityKt$App$2$1 = new MainActivityKt$App$2$1(z14, remoteLabState, hapticFeedback3, mutableState25, mutableState27, null, (byte) 15);
                remoteLabState3 = remoteLabState;
                composerImpl5.updateRememberedValue(mainActivityKt$App$2$1);
            } else {
                hapticFeedback3 = hapticFeedback2;
                mutableState27 = mutableState26;
                z17 = z15;
                mainActivityKt$App$2$1 = new MainActivityKt$App$2$1(z14, remoteLabState, hapticFeedback3, mutableState25, mutableState27, null, (byte) 15);
                remoteLabState3 = remoteLabState;
                composerImpl5.updateRememberedValue(mainActivityKt$App$2$1);
            }
            Updater.LaunchedEffect(composerImpl5, boolValueOf10, (Function2) mainActivityKt$App$2$1);
            i10 = i2;
            if ((i10 & 896) == 256) {
                z18 = z5;
            } else {
                z18 = z6;
            }
            if (i9 != 4) {
                z19 = z5;
            } else {
                z19 = z5;
            }
            mutableState28 = mutableState318;
            boolean zChanged15 = z19 | z18 | composerImpl5.changed(mutableState) | composerImpl5.changed(mutableState28) | composerImpl5.changed(mutableState27);
            if ((57344 & i10) == 16384) {
                z20 = z5;
            } else {
                z20 = z6;
            }
            z21 = zChanged15 | z20;
            Object objRememberedValue35 = composerImpl5.rememberedValue();
            if (z21) {
                RemoteLabState remoteLabState10 = remoteLabState3;
                MutableState mutableState3114 = mutableState27;
                mutableState29 = mutableState2;
                anonymousClass9 = new JobReconciler.AnonymousClass9(str, remoteLabState10, function0, mutableState, mutableState28, mutableState29, mutableState3114, null);
                str3 = str;
                remoteLabState3 = remoteLabState10;
                mutableState28 = mutableState28;
                mutableState27 = mutableState3114;
                composerImpl5.updateRememberedValue(anonymousClass9);
            } else {
                RemoteLabState remoteLabState11 = remoteLabState3;
                MutableState mutableState3115 = mutableState27;
                mutableState29 = mutableState2;
                anonymousClass9 = new JobReconciler.AnonymousClass9(str, remoteLabState11, function0, mutableState, mutableState28, mutableState29, mutableState3115, null);
                str3 = str;
                remoteLabState3 = remoteLabState11;
                mutableState28 = mutableState28;
                mutableState27 = mutableState3115;
                composerImpl5.updateRememberedValue(anonymousClass9);
            }
            Updater.LaunchedEffect(composerImpl5, str3, (Function2) anonymousClass9);
            Regex regex3 = RemoteLabProtocol.DEEP_LINK_CODE_REGEX;
            code = RemoteLabProtocol.formatCode((String) mutableState.getValue());
            strNormalizeCode = RemoteLabProtocol.normalizeCode((String) mutableState.getValue());
            Object[] objArr112 = {lifecycleOwner2, Boolean.valueOf(z17), strNormalizeCode, Boolean.valueOf(remoteLabState3.getActive())};
            boolean zChangedInstance14 = composerImpl5.changedInstance(lifecycleOwner2) | composerImpl5.changed(z17);
            if (i9 != 4) {
                z5 = z6;
            }
            boolean zChanged16 = zChangedInstance14 | z5 | composerImpl5.changed(strNormalizeCode) | composerImpl5.changed(mutableState28) | composerImpl5.changedInstance(context) | composerImpl5.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult);
            softwareKeyboardController2 = softwareKeyboardController;
            zChanged = zChanged16 | composerImpl5.changed(softwareKeyboardController2) | composerImpl5.changed(mutableState3) | composerImpl5.changed(connectPort) | composerImpl5.changed(code) | composerImpl5.changed(mutableState4);
            objRememberedValue18 = composerImpl5.rememberedValue();
            if (zChanged) {
                Context context11 = context;
                ComposerImpl composerImpl118 = composerImpl5;
                mutableState30 = mutableState3;
                MutableState mutableState412 = mutableState24;
                boolean z210 = z17;
                mutableState31 = mutableState4;
                str4 = code;
                MutableState mutableState413 = mutableState23;
                RemoteLabState remoteLabState12 = remoteLabState3;
                objRememberedValue18 = new RemoteLabUiKt$RemoteSupportScreen$10$1(context11, managedActivityResultLauncherRememberLauncherForActivityResult, mutableState28, mutableState413, mutableState412, mutableState30, mutableState31, softwareKeyboardController2, lifecycleOwner2, remoteLabState12, connectPort, strNormalizeCode, str4, null, z210);
                managedActivityResultLauncherRememberLauncherForActivityResult = managedActivityResultLauncherRememberLauncherForActivityResult;
                str5 = strNormalizeCode;
                context = context11;
                mutableState32 = mutableState413;
                remoteLabState3 = remoteLabState12;
                z17 = z210;
                mutableState33 = mutableState412;
                ComposerImpl composerImpl119 = composerImpl118;
                composerImpl119.updateRememberedValue(objRememberedValue18);
                composerImpl6 = composerImpl119;
            } else {
                Context context12 = context;
                ComposerImpl composerImpl1110 = composerImpl5;
                mutableState30 = mutableState3;
                MutableState mutableState414 = mutableState24;
                boolean z211 = z17;
                mutableState31 = mutableState4;
                str4 = code;
                MutableState mutableState415 = mutableState23;
                RemoteLabState remoteLabState13 = remoteLabState3;
                objRememberedValue18 = new RemoteLabUiKt$RemoteSupportScreen$10$1(context12, managedActivityResultLauncherRememberLauncherForActivityResult, mutableState28, mutableState415, mutableState414, mutableState30, mutableState31, softwareKeyboardController2, lifecycleOwner2, remoteLabState13, connectPort, strNormalizeCode, str4, null, z211);
                managedActivityResultLauncherRememberLauncherForActivityResult = managedActivityResultLauncherRememberLauncherForActivityResult;
                str5 = strNormalizeCode;
                context = context12;
                mutableState32 = mutableState415;
                remoteLabState3 = remoteLabState13;
                z17 = z211;
                mutableState33 = mutableState414;
                ComposerImpl composerImpl1111 = composerImpl1110;
                composerImpl1111.updateRememberedValue(objRememberedValue18);
                composerImpl6 = composerImpl1111;
            }
            Updater.LaunchedEffect(objArr112, (Function2) objRememberedValue18, composerImpl6);
            Modifier modifierTestTag3 = TestTagKt.testTag(OffsetKt.imePadding(SizeKt.FillWholeMaxSize), "remote_support_screen");
            MutableState mutableState416 = mutableState21;
            long j3 = ColorKt.Canvas;
            RemoteLabUiKt$$ExternalSyntheticLambda1 remoteLabUiKt$$ExternalSyntheticLambda3 = new RemoteLabUiKt$$ExternalSyntheticLambda1((byte) 2);
            remoteLabUiKt$$ExternalSyntheticLambda3.f$1 = remoteLabState3;
            remoteLabUiKt$$ExternalSyntheticLambda3.f$0 = z17;
            remoteLabUiKt$$ExternalSyntheticLambda3.f$2 = function1;
            VarHandle.storeStoreFence();
            ComposableLambdaImpl composableLambdaImplRememberComposableLambda5 = Thread_jvmKt.rememberComposableLambda(-473141607, remoteLabUiKt$$ExternalSyntheticLambda3, composerImpl6);
            RemoteLabUiKt$$ExternalSyntheticLambda9 remoteLabUiKt$$ExternalSyntheticLambda115 = new RemoteLabUiKt$$ExternalSyntheticLambda9();
            remoteLabUiKt$$ExternalSyntheticLambda115.f$0 = remoteLabStateCopy$default;
            remoteLabUiKt$$ExternalSyntheticLambda115.f$1 = workflowState;
            remoteLabUiKt$$ExternalSyntheticLambda115.f$2 = z17;
            boolean z212 = z3;
            remoteLabUiKt$$ExternalSyntheticLambda115.f$3 = z212;
            remoteLabUiKt$$ExternalSyntheticLambda115.f$4 = str5;
            function4 = function2;
            remoteLabUiKt$$ExternalSyntheticLambda115.f$5 = function4;
            remoteLabUiKt$$ExternalSyntheticLambda115.f$6 = context;
            remoteLabUiKt$$ExternalSyntheticLambda115.f$7 = managedActivityResultLauncherRememberLauncherForActivityResult;
            remoteLabUiKt$$ExternalSyntheticLambda115.f$8 = softwareKeyboardController2;
            remoteLabUiKt$$ExternalSyntheticLambda115.f$9 = mutableState28;
            remoteLabUiKt$$ExternalSyntheticLambda115.f$10 = mutableState30;
            remoteLabUiKt$$ExternalSyntheticLambda115.f$11 = connectPort;
            remoteLabUiKt$$ExternalSyntheticLambda115.f$12 = str4;
            remoteLabUiKt$$ExternalSyntheticLambda115.f$13 = mutableState31;
            remoteLabUiKt$$ExternalSyntheticLambda115.f$14 = mutableState32;
            remoteLabUiKt$$ExternalSyntheticLambda115.f$15 = mutableState416;
            remoteLabUiKt$$ExternalSyntheticLambda115.f$16 = mutableStateCollectAsState;
            remoteLabUiKt$$ExternalSyntheticLambda115.f$17 = mutableState33;
            MutableState mutableState417 = mutableState33;
            MutableState mutableState418 = mutableState22;
            remoteLabUiKt$$ExternalSyntheticLambda115.f$18 = mutableState418;
            VarHandle.storeStoreFence();
            ComposableLambdaImpl composableLambdaImplRememberComposableLambda6 = Thread_jvmKt.rememberComposableLambda(-881165222, remoteLabUiKt$$ExternalSyntheticLambda115, composerImpl6);
            RemoteLabUiKt$$ExternalSyntheticLambda10 remoteLabUiKt$$ExternalSyntheticLambda116 = new RemoteLabUiKt$$ExternalSyntheticLambda10();
            remoteLabUiKt$$ExternalSyntheticLambda116.f$0 = remoteLabState3;
            remoteLabUiKt$$ExternalSyntheticLambda116.f$1 = mutableState3110;
            remoteLabUiKt$$ExternalSyntheticLambda116.f$2 = context;
            remoteLabUiKt$$ExternalSyntheticLambda116.f$3 = z17;
            z2 = z;
            remoteLabUiKt$$ExternalSyntheticLambda116.f$4 = z2;
            remoteLabUiKt$$ExternalSyntheticLambda116.f$5 = str5;
            workflowState2 = workflowState;
            remoteLabUiKt$$ExternalSyntheticLambda116.f$6 = workflowState2;
            remoteLabUiKt$$ExternalSyntheticLambda116.f$7 = z212;
            remoteLabUiKt$$ExternalSyntheticLambda116.f$8 = managedActivityResultLauncherRememberLauncherForActivityResult;
            remoteLabUiKt$$ExternalSyntheticLambda116.f$9 = function4;
            remoteLabUiKt$$ExternalSyntheticLambda116.f$10 = function3;
            remoteLabUiKt$$ExternalSyntheticLambda116.f$11 = connectPort;
            remoteLabUiKt$$ExternalSyntheticLambda116.f$12 = mutableState;
            remoteLabUiKt$$ExternalSyntheticLambda116.f$13 = mutableState28;
            remoteLabUiKt$$ExternalSyntheticLambda116.f$14 = hapticFeedback3;
            remoteLabUiKt$$ExternalSyntheticLambda116.f$15 = softwareKeyboardController2;
            remoteLabUiKt$$ExternalSyntheticLambda116.f$16 = mutableState30;
            remoteLabUiKt$$ExternalSyntheticLambda116.f$17 = str4;
            remoteLabUiKt$$ExternalSyntheticLambda116.f$18 = mutableState31;
            remoteLabUiKt$$ExternalSyntheticLambda116.f$19 = mutableState27;
            remoteLabUiKt$$ExternalSyntheticLambda116.f$20 = mutableState319;
            remoteLabUiKt$$ExternalSyntheticLambda116.f$21 = mutableState32;
            remoteLabUiKt$$ExternalSyntheticLambda116.f$22 = mutableState416;
            remoteLabUiKt$$ExternalSyntheticLambda116.f$23 = mutableStateCollectAsState;
            remoteLabUiKt$$ExternalSyntheticLambda116.f$24 = mutableStateCollectAsState3;
            remoteLabUiKt$$ExternalSyntheticLambda116.f$25 = mutableStateCollectAsState4;
            remoteLabUiKt$$ExternalSyntheticLambda116.f$26 = mutableState417;
            remoteLabUiKt$$ExternalSyntheticLambda116.f$27 = mutableState418;
            remoteLabUiKt$$ExternalSyntheticLambda116.f$28 = mutableState29;
            remoteLabUiKt$$ExternalSyntheticLambda116.f$29 = mutableState7;
            remoteLabUiKt$$ExternalSyntheticLambda116.f$30 = mutableState3111;
            remoteLabUiKt$$ExternalSyntheticLambda116.f$31 = mutableState15;
            remoteLabUiKt$$ExternalSyntheticLambda116.f$32 = parcelableSnapshotMutableIntState2;
            VarHandle.storeStoreFence();
            ComposerImpl composerImpl1112 = composerImpl6;
            function6 = function3;
            ButtonKt.m219ScaffoldTvnljyQ(modifierTestTag3, composableLambdaImplRememberComposableLambda5, composableLambdaImplRememberComposableLambda6, null, null, 0, j3, 0L, null, Thread_jvmKt.rememberComposableLambda(-905979228, remoteLabUiKt$$ExternalSyntheticLambda116, composerImpl6), composerImpl1112, 806879664);
            composerImpl = composerImpl1112;
        } else {
            z2 = z;
            workflowState2 = workflowState;
            function4 = function2;
            ComposerImpl composerImpl20 = composerImpl9;
            composerImpl20.skipToGroupEnd();
            composerImpl = composerImpl20;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            RemoteLabUiKt$$ExternalSyntheticLambda11 remoteLabUiKt$$ExternalSyntheticLambda117 = new RemoteLabUiKt$$ExternalSyntheticLambda11();
            remoteLabUiKt$$ExternalSyntheticLambda117.f$0 = remoteLabState3;
            remoteLabUiKt$$ExternalSyntheticLambda117.f$1 = workflowState2;
            remoteLabUiKt$$ExternalSyntheticLambda117.f$2 = str;
            remoteLabUiKt$$ExternalSyntheticLambda117.f$3 = z2;
            remoteLabUiKt$$ExternalSyntheticLambda117.f$4 = function0;
            remoteLabUiKt$$ExternalSyntheticLambda117.f$5 = function1;
            remoteLabUiKt$$ExternalSyntheticLambda117.f$6 = function6;
            remoteLabUiKt$$ExternalSyntheticLambda117.f$7 = function4;
            remoteLabUiKt$$ExternalSyntheticLambda117.f$8 = i;
            VarHandle.storeStoreFence();
            recomposeScopeImplEndRestartGroup.block = remoteLabUiKt$$ExternalSyntheticLambda117;
        }
    }

    public static final void RemoteSupportScreen$launchNotificationPairFlow(Context context, Function1 function1, MutableState mutableState, ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState2, MutableState mutableState3) throws Exception {
        MediaType mediaType = RemoteLabService.JSON_MEDIA;
        clearError$app();
        if (RemoteLabAdbHelper.hasLocalNetworkPermission(context) && RemoteLabAdbHelper.hasNotificationPermission(context)) {
            startPairWatch$app(context);
            function1.invoke(UiAction.OpenWirelessDebugging.INSTANCE);
        } else {
            mutableState.setValue(Boolean.TRUE);
            RemoteSupportScreen$requestMissingPermissions(context, managedActivityResultLauncher, mutableState2, mutableState3, true);
        }
    }

    public static final String RemoteSupportScreen$readClipboardCode(Context context) {
        Object objCreateFailure;
        String strNormalizeCode;
        ClipData.Item itemAt;
        CharSequence charSequenceCoerceToText;
        ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService(ClipboardManager.class);
        if (clipboardManager != null) {
            try {
                ClipData primaryClip = clipboardManager.getPrimaryClip();
                objCreateFailure = (primaryClip == null || (itemAt = primaryClip.getItemAt(0)) == null || (charSequenceCoerceToText = itemAt.coerceToText(context)) == null) ? null : charSequenceCoerceToText.toString();
            } catch (Throwable th) {
                objCreateFailure = ResultKt.createFailure(th);
            }
            if (objCreateFailure instanceof Result.Failure) {
                objCreateFailure = null;
            }
            String str = (String) objCreateFailure;
            if (str != null) {
                Regex regex = RemoteLabProtocol.DEEP_LINK_CODE_REGEX;
                String strNormalizeCode2 = RemoteLabProtocol.normalizeCode(str);
                if (strNormalizeCode2 != null) {
                    return RemoteLabProtocol.formatCode(strNormalizeCode2);
                }
                MatcherMatchResult matcherMatchResultFind$default = Regex.find$default(RemoteLabProtocol.DEEP_LINK_CODE_REGEX, str);
                if (matcherMatchResultFind$default != null && (strNormalizeCode = RemoteLabProtocol.normalizeCode((String) ((ReversedListReadOnly) matcherMatchResultFind$default.getGroupValues()).get(1))) != null) {
                    return RemoteLabProtocol.formatCode(strNormalizeCode);
                }
                MatcherMatchResult matcherMatchResultFind$default2 = Regex.find$default(RemoteLabProtocol.GROUPED_EIGHT_DIGITS_REGEX, str);
                if (matcherMatchResultFind$default2 != null) {
                    Object obj = ((ReversedListReadOnly) matcherMatchResultFind$default2.getGroupValues()).get(1);
                    Object obj2 = ((ReversedListReadOnly) matcherMatchResultFind$default2.getGroupValues()).get(2);
                    StringBuilder sb = new StringBuilder();
                    sb.append(obj);
                    sb.append(obj2);
                    String string = sb.toString();
                    if (string.length() == 8) {
                        return RemoteLabProtocol.formatCode(string);
                    }
                }
                MatcherMatchResult matcherMatchResultFind$default3 = Regex.find$default(RemoteLabProtocol.STANDALONE_EIGHT_DIGITS_REGEX, str);
                if (matcherMatchResultFind$default3 != null) {
                    return RemoteLabProtocol.formatCode((String) ((ReversedListReadOnly) matcherMatchResultFind$default3.getGroupValues()).get(1));
                }
                return null;
            }
        }
        return null;
    }

    public static final void RemoteSupportScreen$requestMissingPermissions(Context context, ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState, MutableState mutableState2, boolean z) throws Exception {
        SharedPreferences sharedPreferences = context.getSharedPreferences("ui", 0);
        Activity activity = context instanceof Activity ? (Activity) context : null;
        ListBuilder listBuilderCreateListBuilder = UnsignedKt.createListBuilder();
        if (Build.VERSION.SDK_INT >= 37 && !RemoteLabAdbHelper.hasLocalNetworkPermission(context)) {
            listBuilderCreateListBuilder.add("android.permission.ACCESS_LOCAL_NETWORK");
        }
        if (!RemoteLabAdbHelper.hasNotificationPermission(context)) {
            listBuilderCreateListBuilder.add("android.permission.POST_NOTIFICATIONS");
        }
        ListBuilder listBuilderBuild = UnsignedKt.build(listBuilderCreateListBuilder);
        if (listBuilderBuild.isEmpty()) {
            Boolean bool = Boolean.TRUE;
            mutableState.setValue(bool);
            mutableState2.setValue(bool);
            return;
        }
        boolean zContains = listBuilderBuild.contains("android.permission.ACCESS_LOCAL_NETWORK");
        boolean z2 = sharedPreferences.getBoolean("connection_network_requested", false);
        if (!z || !zContains || !z2 || activity == null || activity.shouldShowRequestPermissionRationale("android.permission.ACCESS_LOCAL_NETWORK")) {
            if (zContains) {
                sharedPreferences.edit().putBoolean("connection_network_requested", true).apply();
            }
            managedActivityResultLauncher.launch(listBuilderBuild.toArray(new String[0]));
            return;
        }
        try {
            context.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + context.getPackageName())).addFlags(268435456));
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
    }

    public static final void RemoteSupportScreen$startSupportSession(String str, Context context, SoftwareKeyboardController softwareKeyboardController, Integer num, String str2, ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5) throws Exception {
        if (str == null) {
            return;
        }
        if (!RemoteLabAdbHelper.hasLocalNetworkPermission(context)) {
            RemoteSupportScreen$requestMissingPermissions(context, managedActivityResultLauncher, mutableState, mutableState2, true);
            return;
        }
        MediaType mediaType = RemoteLabService.JSON_MEDIA;
        clearError$app();
        if (softwareKeyboardController != null) {
            ((DelegatingSoftwareKeyboardController) softwareKeyboardController).hide();
        }
        mutableState3.setValue(str);
        Integer intOrNull = StringsKt__StringsJVMKt.toIntOrNull((String) mutableState4.getValue());
        if (intOrNull != null) {
            int iIntValue = intOrNull.intValue();
            if (1024 > iIntValue || iIntValue >= 65536) {
                intOrNull = null;
            }
            if (intOrNull != null) {
                num = intOrNull;
            }
        }
        start$app(context, str2, num, ((Boolean) mutableState5.getValue()).booleanValue());
    }

    public static final void Step1ConnectBody(WorkflowState workflowState, boolean z, boolean z2, boolean z3, boolean z4, String str, boolean z5, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function3 function4, Function1 function5, Composer composer, int i) {
        Function3 function6;
        Function1 function7;
        ComposerImpl composerImpl;
        boolean z6 = workflowState.developerOptions;
        ComposerImpl composerImpl2 = (ComposerImpl) composer;
        composerImpl2.startRestartGroup(1761229391);
        int i2 = i | (composerImpl2.changedInstance(workflowState) ? 4 : 2) | (composerImpl2.changed(z) ? 32 : 16) | (composerImpl2.changed(z2) ? 256 : 128) | (composerImpl2.changed(z3) ? 2048 : 1024) | (composerImpl2.changed(z4) ? 16384 : 8192) | (composerImpl2.changed(str) ? 131072 : 65536) | (composerImpl2.changed(z5) ? 1048576 : 524288) | (composerImpl2.changedInstance(function0) ? 8388608 : 4194304) | (composerImpl2.changedInstance(function1) ? 67108864 : 33554432) | (composerImpl2.changedInstance(function2) ? 536870912 : 268435456);
        int i3 = (composerImpl2.changedInstance(function3) ? 4 : 2) | (composerImpl2.changedInstance(function4) ? 32 : 16) | (composerImpl2.changedInstance(function5) ? 256 : 128);
        if (composerImpl2.shouldExecute(((i2 & 306783379) == 306783378 && (i3 & 147) == 146) ? false : true, i2 & 1)) {
            if (!z6 || z) {
                composerImpl = composerImpl2;
                composerImpl.startReplaceGroup(1428752019);
            } else {
                composerImpl2.startReplaceGroup(1464868662);
                String strStringResource = DpKt.stringResource(R.string.remote_lab_local_net_title, composerImpl2);
                long j = ColorKt.WarningContainer;
                ClickableKt$$ExternalSyntheticLambda1 clickableKt$$ExternalSyntheticLambda1 = new ClickableKt$$ExternalSyntheticLambda1((byte) 2);
                clickableKt$$ExternalSyntheticLambda1.f$3 = function0;
                VarHandle.storeStoreFence();
                KitKt.m680Section8V94_ZQ(strStringResource, j, null, null, Thread_jvmKt.rememberComposableLambda(1016413520, clickableKt$$ExternalSyntheticLambda1, composerImpl2), composerImpl2, 24624, 12);
                composerImpl = composerImpl2;
            }
            composerImpl.end(false);
            if (!z6 || !z || z2 || z4) {
                composerImpl.startReplaceGroup(1428752019);
            } else {
                composerImpl.startReplaceGroup(1466062720);
                Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(Modifier.Companion.$$INSTANCE, 1.0f);
                RoundedCornerShape roundedCornerShape = ShapeKt.CardShape;
                long j2 = ColorKt.CanvasSurface;
                RemoteLabUiKt$$ExternalSyntheticLambda49 remoteLabUiKt$$ExternalSyntheticLambda49 = new RemoteLabUiKt$$ExternalSyntheticLambda49();
                remoteLabUiKt$$ExternalSyntheticLambda49.f$0 = z3;
                remoteLabUiKt$$ExternalSyntheticLambda49.f$1 = function1;
                remoteLabUiKt$$ExternalSyntheticLambda49.f$2 = str;
                remoteLabUiKt$$ExternalSyntheticLambda49.f$3 = z5;
                remoteLabUiKt$$ExternalSyntheticLambda49.f$4 = function3;
                remoteLabUiKt$$ExternalSyntheticLambda49.f$5 = function2;
                VarHandle.storeStoreFence();
                SurfaceKt.m242SurfaceT9BRK9s(modifierFillMaxWidth, roundedCornerShape, j2, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(-2049505220, remoteLabUiKt$$ExternalSyntheticLambda49, composerImpl), composerImpl, 12583302, 120);
            }
            composerImpl.end(false);
            ComposerImpl composerImpl3 = composerImpl;
            function6 = function4;
            function7 = function5;
            composerImpl2 = composerImpl3;
            UeWorkflowUiKt.UeConnectionGuide(i3 & 1008, composerImpl2, WorkflowState.copy$default(workflowState, null, false, ConnectionSetup.copy$default(workflowState.connectionSetup, null, null, false, false, z2, 15), null, -1, -16385, -1, 2047), function7, function6);
        } else {
            function6 = function4;
            function7 = function5;
            composerImpl2.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl2.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            RemoteLabUiKt$$ExternalSyntheticLambda50 remoteLabUiKt$$ExternalSyntheticLambda50 = new RemoteLabUiKt$$ExternalSyntheticLambda50();
            remoteLabUiKt$$ExternalSyntheticLambda50.f$0 = workflowState;
            remoteLabUiKt$$ExternalSyntheticLambda50.f$1 = z;
            remoteLabUiKt$$ExternalSyntheticLambda50.f$2 = z2;
            remoteLabUiKt$$ExternalSyntheticLambda50.f$3 = z3;
            remoteLabUiKt$$ExternalSyntheticLambda50.f$4 = z4;
            remoteLabUiKt$$ExternalSyntheticLambda50.f$5 = str;
            remoteLabUiKt$$ExternalSyntheticLambda50.f$6 = z5;
            remoteLabUiKt$$ExternalSyntheticLambda50.f$7 = function0;
            remoteLabUiKt$$ExternalSyntheticLambda50.f$8 = function1;
            remoteLabUiKt$$ExternalSyntheticLambda50.f$9 = function2;
            remoteLabUiKt$$ExternalSyntheticLambda50.f$10 = function3;
            remoteLabUiKt$$ExternalSyntheticLambda50.f$11 = function6;
            remoteLabUiKt$$ExternalSyntheticLambda50.f$12 = function7;
            VarHandle.storeStoreFence();
            recomposeScopeImplEndRestartGroup.block = remoteLabUiKt$$ExternalSyntheticLambda50;
        }
    }

    public static final void Step2CodeBody(String str, boolean z, String str2, boolean z2, boolean z3, boolean z4, boolean z5, String str3, Integer num, Function2 function2, Function0 function0, Function0 function1, Function0 function3, Function0 function4, Function1 function5, Function0 function6, Function1 function7, Function0 function8, Composer composer, int i) {
        boolean z6;
        Integer num2;
        ComposerImpl composerImpl;
        String str4;
        ComposerImpl composerImpl2 = (ComposerImpl) composer;
        composerImpl2.startRestartGroup(912241770);
        int i2 = i | (composerImpl2.changed(str) ? 4 : 2) | (composerImpl2.changed(z) ? 32 : 16) | (composerImpl2.changed(str2) ? 256 : 128) | (composerImpl2.changed(z2) ? 2048 : 1024) | (composerImpl2.changed(z3) ? 16384 : 8192) | (composerImpl2.changed(z4) ? 131072 : 65536) | (composerImpl2.changed(z5) ? 1048576 : 524288) | (composerImpl2.changed(str3) ? 8388608 : 4194304) | (composerImpl2.changed(num) ? 67108864 : 33554432) | (composerImpl2.changedInstance(function2) ? 536870912 : 268435456);
        if (composerImpl2.shouldExecute(((i2 & 306783379) == 306783378 && (((((((((composerImpl2.changedInstance(function0) ? (char) 4 : (char) 2) | (composerImpl2.changedInstance(function1) ? ' ' : (char) 16)) | (composerImpl2.changedInstance(function3) ? (char) 256 : (char) 128)) | (composerImpl2.changedInstance(function4) ? (char) 2048 : (char) 1024)) | (composerImpl2.changedInstance(function5) ? (char) 16384 : (char) 8192)) | (composerImpl2.changedInstance(function6) ? (char) 0 : (char) 0)) | (composerImpl2.changedInstance(function7) ? (char) 0 : (char) 0)) | (composerImpl2.changedInstance(function8) ? (char) 0 : (char) 0)) & 4793491) == 4793490) ? false : true, i2 & 1)) {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
            RoundedCornerShape roundedCornerShape = ShapeKt.CardShape;
            long j = ColorKt.CanvasSurface;
            RemoteLabUiKt$$ExternalSyntheticLambda55 remoteLabUiKt$$ExternalSyntheticLambda55 = new RemoteLabUiKt$$ExternalSyntheticLambda55((byte) 0);
            remoteLabUiKt$$ExternalSyntheticLambda55.f$0 = function4;
            VarHandle.storeStoreFence();
            SurfaceKt.m242SurfaceT9BRK9s(modifierFillMaxWidth, roundedCornerShape, j, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(1538747503, remoteLabUiKt$$ExternalSyntheticLambda55, composerImpl2), composerImpl2, 12583302, 120);
            Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
            RemoteLabUiKt$$ExternalSyntheticLambda56 remoteLabUiKt$$ExternalSyntheticLambda56 = new RemoteLabUiKt$$ExternalSyntheticLambda56((byte) 0);
            remoteLabUiKt$$ExternalSyntheticLambda56.f$0 = str;
            remoteLabUiKt$$ExternalSyntheticLambda56.f$1 = function2;
            remoteLabUiKt$$ExternalSyntheticLambda56.f$2 = function3;
            remoteLabUiKt$$ExternalSyntheticLambda56.f$3 = z;
            remoteLabUiKt$$ExternalSyntheticLambda56.f$4 = function0;
            remoteLabUiKt$$ExternalSyntheticLambda56.f$5 = function1;
            remoteLabUiKt$$ExternalSyntheticLambda56.f$6 = str2;
            VarHandle.storeStoreFence();
            SurfaceKt.m242SurfaceT9BRK9s(modifierFillMaxWidth2, roundedCornerShape, j, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(898668056, remoteLabUiKt$$ExternalSyntheticLambda56, composerImpl2), composerImpl2, 12583302, 120);
            KitKt.m676Notice3IgeMak(DpKt.stringResource(R.string.remote_lab_safety_note, composerImpl2), ColorKt.Muted, OffsetKt.m120paddingVpY3zN4$default(companion, 4.0f, 0.0f, 2), composerImpl2, 432, 0);
            composerImpl = composerImpl2;
            RemoteLabUiKt$$ExternalSyntheticLambda57 remoteLabUiKt$$ExternalSyntheticLambda57 = new RemoteLabUiKt$$ExternalSyntheticLambda57();
            remoteLabUiKt$$ExternalSyntheticLambda57.f$0 = z2;
            remoteLabUiKt$$ExternalSyntheticLambda57.f$1 = z3;
            remoteLabUiKt$$ExternalSyntheticLambda57.f$2 = z4;
            remoteLabUiKt$$ExternalSyntheticLambda57.f$3 = function5;
            VarHandle.storeStoreFence();
            KitKt.m680Section8V94_ZQ("", 0L, null, null, Thread_jvmKt.rememberComposableLambda(-1770264700, remoteLabUiKt$$ExternalSyntheticLambda57, composerImpl), composerImpl, 24582, 14);
            Modifier modifierFillMaxWidth3 = SizeKt.fillMaxWidth(companion, 1.0f);
            WorkflowUiKt$$ExternalSyntheticLambda183 workflowUiKt$$ExternalSyntheticLambda183 = new WorkflowUiKt$$ExternalSyntheticLambda183((byte) 1);
            workflowUiKt$$ExternalSyntheticLambda183.f$1 = function6;
            z6 = z5;
            workflowUiKt$$ExternalSyntheticLambda183.f$6 = z6;
            str4 = str3;
            workflowUiKt$$ExternalSyntheticLambda183.f$2 = str4;
            workflowUiKt$$ExternalSyntheticLambda183.f$3 = function7;
            num2 = num;
            workflowUiKt$$ExternalSyntheticLambda183.f$4 = num2;
            workflowUiKt$$ExternalSyntheticLambda183.f$5 = function8;
            VarHandle.storeStoreFence();
            SurfaceKt.m242SurfaceT9BRK9s(modifierFillMaxWidth3, roundedCornerShape, j, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(1799735991, workflowUiKt$$ExternalSyntheticLambda183, composerImpl), composerImpl, 12583302, 120);
        } else {
            z6 = z5;
            num2 = num;
            composerImpl = composerImpl2;
            str4 = str3;
            composerImpl.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            RemoteLabUiKt$$ExternalSyntheticLambda59 remoteLabUiKt$$ExternalSyntheticLambda59 = new RemoteLabUiKt$$ExternalSyntheticLambda59();
            remoteLabUiKt$$ExternalSyntheticLambda59.f$0 = str;
            remoteLabUiKt$$ExternalSyntheticLambda59.f$1 = z;
            remoteLabUiKt$$ExternalSyntheticLambda59.f$2 = str2;
            remoteLabUiKt$$ExternalSyntheticLambda59.f$3 = z2;
            remoteLabUiKt$$ExternalSyntheticLambda59.f$4 = z3;
            remoteLabUiKt$$ExternalSyntheticLambda59.f$5 = z4;
            remoteLabUiKt$$ExternalSyntheticLambda59.f$6 = z6;
            remoteLabUiKt$$ExternalSyntheticLambda59.f$7 = str4;
            remoteLabUiKt$$ExternalSyntheticLambda59.f$8 = num2;
            remoteLabUiKt$$ExternalSyntheticLambda59.f$9 = function2;
            remoteLabUiKt$$ExternalSyntheticLambda59.f$10 = function0;
            remoteLabUiKt$$ExternalSyntheticLambda59.f$11 = function1;
            remoteLabUiKt$$ExternalSyntheticLambda59.f$12 = function3;
            remoteLabUiKt$$ExternalSyntheticLambda59.f$13 = function4;
            remoteLabUiKt$$ExternalSyntheticLambda59.f$14 = function5;
            remoteLabUiKt$$ExternalSyntheticLambda59.f$15 = function6;
            remoteLabUiKt$$ExternalSyntheticLambda59.f$16 = function7;
            remoteLabUiKt$$ExternalSyntheticLambda59.f$17 = function8;
            VarHandle.storeStoreFence();
            recomposeScopeImplEndRestartGroup.block = remoteLabUiKt$$ExternalSyntheticLambda59;
        }
    }

    public static void clearError$app() {
        StateFlowImpl stateFlowImpl = RemoteLabService._startError;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, "");
        RemoteLabService.controller.clearError();
    }

    public static RemoteLabAdbSession connect(Context context, int i, RemoteLabController$$ExternalSyntheticLambda7 remoteLabController$$ExternalSyntheticLambda7, RemoteLabController$$ExternalSyntheticLambda7 remoteLabController$$ExternalSyntheticLambda8, MultiParagraph$$ExternalSyntheticLambda0 multiParagraph$$ExternalSyntheticLambda0) throws Exception {
        String message;
        String message2;
        Object objCreateFailure;
        ShellConnection shellConnection = new ShellConnection(context);
        AdbConnection.Builder builder = new AdbConnection.Builder(i);
        builder.mApi = Build.VERSION.SDK_INT;
        builder.mDeviceName = "CMTOplus";
        builder.mPrivateKey = shellConnection.privateKey;
        builder.mCertificate = shellConnection.certificate;
        AdbConnection adbConnectionBuild = builder.build();
        try {
            if (!adbConnectionBuild.connect()) {
                String string = context.getString(R.string.remote_lab_err_adb_timeout, Integer.valueOf(i));
                string.getClass();
                throw new IllegalStateException(string.toString());
            }
            try {
                objCreateFailure = Integer.valueOf(adbConnectionBuild.getMaxData());
            } catch (Throwable th) {
                objCreateFailure = ResultKt.createFailure(th);
            }
            if (objCreateFailure instanceof Result.Failure) {
                objCreateFailure = 245760;
            }
            return new RemoteLabAdbSession(adbConnectionBuild, ((Number) objCreateFailure).intValue(), remoteLabController$$ExternalSyntheticLambda7, remoteLabController$$ExternalSyntheticLambda8, multiParagraph$$ExternalSyntheticLambda0);
        } catch (AdbAuthenticationFailedException e) {
            shellConnection.markPaired(false);
            try {
                adbConnectionBuild.close();
            } catch (Throwable th2) {
                ResultKt.createFailure(th2);
            }
            String string2 = context.getString(R.string.remote_lab_err_cert_expired);
            string2.getClass();
            throw new RemoteLabPairingRequiredException(string2, e);
        } catch (AdbPairingRequiredException e2) {
            shellConnection.markPaired(false);
            try {
                adbConnectionBuild.close();
            } catch (Throwable th3) {
                ResultKt.createFailure(th3);
            }
            String string3 = context.getString(R.string.remote_lab_err_not_paired);
            string3.getClass();
            throw new RemoteLabPairingRequiredException(string3, e2);
        } catch (Exception e3) {
            try {
                adbConnectionBuild.close();
            } catch (Throwable th4) {
                ResultKt.createFailure(th4);
            }
            for (Throwable th5 : SequencesKt.generateSequence(e3, new RootLog$$ExternalSyntheticLambda0((byte) 27))) {
                if ((th5 instanceof SSLException) || (((message = th5.getMessage()) != null && StringsKt.contains(message, "CERTIFICATE_UNKNOWN", true)) || ((message2 = th5.getMessage()) != null && StringsKt.contains(message2, "BAD_CERTIFICATE", true)))) {
                    shellConnection.markPaired(false);
                    String string4 = context.getString(R.string.remote_lab_err_cert_mismatch);
                    string4.getClass();
                    throw new RemoteLabPairingRequiredException(string4, e3);
                }
            }
            throw e3;
        }
    }

    public static String formatFgsStartBlockedMessage(Context context) {
        Object objCreateFailure;
        try {
            objCreateFailure = context.getString(R.string.remote_lab_err_fgs_background);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = "Could not start Remote Support in the background. Keep the app open on screen and tap Connect again.";
        }
        return (String) objCreateFailure;
    }

    public static final String formatTransferBytes(long j) {
        if (j < 1024) {
            return j + " B";
        }
        double d = j / 1024.0d;
        if (d >= 1024.0d) {
            return String.format(Locale.US, "%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(d / 1024.0d)}, 1));
        }
        return ((long) d) + " KB";
    }

    public static void resume$app(Context context) {
        Object objCreateFailure;
        context.getClass();
        StateFlowImpl stateFlowImpl = RemoteLabService._startError;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, "");
        Intent action = new Intent(context, (Class<?>) RemoteLabService.class).setAction("com.xuannguyen.cmtoppo.lab.RESUME");
        action.getClass();
        try {
            context.startForegroundService(action);
        } catch (IllegalStateException e) {
            Log.w("CMT_REMOTE_LAB", "Blocked resuming RemoteLabService foreground: " + e.getMessage(), e);
            RemoteLabService._startError.setValue(formatFgsStartBlockedMessage(context));
            try {
                Regex regex = RemoteLabLeaseStore.HEX_64_REGEX;
                objCreateFailure = RemoteLabLeaseStore.readValid$default(context);
            } catch (Throwable th) {
                objCreateFailure = ResultKt.createFailure(th);
            }
            if (objCreateFailure instanceof Result.Failure) {
                objCreateFailure = null;
            }
            RemoteLabLease remoteLabLease = (RemoteLabLease) objCreateFailure;
            if (remoteLabLease != null) {
                String str = remoteLabLease.code;
                try {
                    NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
                    if (notificationManager == null) {
                        return;
                    }
                    notificationManager.createNotificationChannel(new NotificationChannel("remote-lab-ue", context.getString(R.string.remote_lab_notif_channel_name), 4));
                    Notification notificationBuild = new Notification.Builder(context, "remote-lab-ue").setSmallIcon(android.R.drawable.stat_notify_sync).setContentTitle(context.getString(R.string.remote_lab_notif_boot_waiting_title, str)).setContentText(context.getString(R.string.remote_lab_notif_boot_waiting_text)).setAutoCancel(true).setContentIntent(PendingIntent.getActivity(context, 441, new Intent(context, (Class<?>) MainActivity.class).addFlags(603979776), 201326592)).addAction(new Notification.Action.Builder((Icon) null, context.getString(R.string.remote_lab_notif_stop_now), PendingIntent.getService(context, 442, new Intent(context, (Class<?>) RemoteLabService.class).setAction("com.xuannguyen.cmtoppo.lab.STOP"), 201326592)).build()).build();
                    notificationBuild.getClass();
                    notificationManager.notify(441, notificationBuild);
                } catch (Throwable th2) {
                    ResultKt.createFailure(th2);
                }
            }
        }
    }

    public static boolean start$app(Context context, String str, Integer num, boolean z) {
        context.getClass();
        StateFlowImpl stateFlowImpl = RemoteLabService._startError;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, "");
        Intent intentPutExtra = new Intent(context, (Class<?>) RemoteLabService.class).setAction("com.xuannguyen.cmtoppo.lab.START").putExtra("code", str).putExtra("auto_resume", z);
        intentPutExtra.getClass();
        if (num != null) {
            intentPutExtra.putExtra("connect_port", num.intValue());
        }
        try {
            context.startForegroundService(intentPutExtra);
            return true;
        } catch (IllegalStateException e) {
            Log.w("CMT_REMOTE_LAB", "Blocked starting RemoteLabService foreground: " + e.getMessage(), e);
            RemoteLabService._startError.setValue(formatFgsStartBlockedMessage(context));
            return false;
        }
    }

    public static void startPairWatch$app(Context context) {
        context.getClass();
        StateFlowImpl stateFlowImpl = RemoteLabService._pairFeedback;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, "");
        StateFlowImpl stateFlowImpl2 = RemoteLabService._pairFeedbackOk;
        Boolean bool = Boolean.FALSE;
        stateFlowImpl2.getClass();
        stateFlowImpl2.updateState(null, bool);
        StateFlowImpl stateFlowImpl3 = RemoteLabService._startError;
        stateFlowImpl3.getClass();
        stateFlowImpl3.updateState(null, "");
        Intent action = new Intent(context, (Class<?>) RemoteLabService.class).setAction("com.xuannguyen.cmtoppo.lab.PAIR_WATCH");
        action.getClass();
        try {
            context.startForegroundService(action);
        } catch (IllegalStateException e) {
            Log.w("CMT_REMOTE_LAB", "Blocked starting RemoteLabService pair watch: " + e.getMessage(), e);
            String fgsStartBlockedMessage = formatFgsStartBlockedMessage(context);
            StateFlowImpl stateFlowImpl4 = RemoteLabService._pairFeedbackOk;
            Boolean bool2 = Boolean.FALSE;
            stateFlowImpl4.getClass();
            stateFlowImpl4.updateState(null, bool2);
            RemoteLabService._pairFeedback.setValue(fgsStartBlockedMessage);
            RemoteLabService._startError.setValue(fgsStartBlockedMessage);
        }
    }

    public static void stop$app(Context context) {
        context.getClass();
        StateFlowImpl stateFlowImpl = RemoteLabService._startError;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, "");
        Regex regex = RemoteLabLeaseStore.HEX_64_REGEX;
        RemoteLabLeaseStore.clear(context);
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
            if (notificationManager != null) {
                notificationManager.cancel(441);
            }
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
        RemoteLabController remoteLabController = RemoteLabService.controller;
        if (!((RemoteLabState) remoteLabController.state.$$delegate_0.getValue()).getActive()) {
            remoteLabController.clearError();
            return;
        }
        try {
            context.startService(new Intent(context, (Class<?>) RemoteLabService.class).setAction("com.xuannguyen.cmtoppo.lab.STOP"));
        } catch (Throwable th2) {
            ResultKt.createFailure(th2);
        }
    }

    public static void stopPairWatch$app(Context context) {
        context.getClass();
        if (((Boolean) RemoteLabService._pairWatchActive.getValue()).booleanValue()) {
            try {
                context.startService(new Intent(context, (Class<?>) RemoteLabService.class).setAction("com.xuannguyen.cmtoppo.lab.PAIR_CANCEL"));
            } catch (Throwable th) {
                ResultKt.createFailure(th);
            }
        }
    }
}
