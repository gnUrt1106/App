package com.xuannguyen.cmtoppo;

import android.app.Activity;
import android.app.LocaleManager;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.LocaleList;
import android.provider.Settings;
import android.view.View;
import android.widget.Toast;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts$OpenDocument;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TooltipKt$$ExternalSyntheticLambda1;
import androidx.compose.material3.internal.AccessibilityUtilKt$$ExternalSyntheticLambda0;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Recomposer$$ExternalSyntheticLambda4;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda3;
import androidx.core.os.BundleKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.ConnectionSetup;
import com.xuannguyen.cmtoppo.core.DeviceIdentityResolver;
import com.xuannguyen.cmtoppo.core.EnginePackageKt;
import com.xuannguyen.cmtoppo.core.EngineResume;
import com.xuannguyen.cmtoppo.core.JobReconciler;
import com.xuannguyen.cmtoppo.core.JobStore$$ExternalSyntheticLambda4;
import com.xuannguyen.cmtoppo.core.KeepGate;
import com.xuannguyen.cmtoppo.core.ReversibleFlowSession;
import com.xuannguyen.cmtoppo.core.ReversibleFlowUi;
import com.xuannguyen.cmtoppo.core.RomImage;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.RomProfileKt;
import com.xuannguyen.cmtoppo.core.SessionDiskSnapshot;
import com.xuannguyen.cmtoppo.core.SessionProjection;
import com.xuannguyen.cmtoppo.core.SessionReceipt;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.SimLockState;
import com.xuannguyen.cmtoppo.core.UeCatalog;
import com.xuannguyen.cmtoppo.core.UeKernelMismatch;
import com.xuannguyen.cmtoppo.core.UpgradeHintPolicy;
import com.xuannguyen.cmtoppo.core.VivoDeviceNoticeFixResult;
import com.xuannguyen.cmtoppo.core.VivoRfPendingUserPrompt;
import com.xuannguyen.cmtoppo.core.VivoRfPostbootResult;
import com.xuannguyen.cmtoppo.core.VivoRfVerifySummary;
import com.xuannguyen.cmtoppo.core.VivoStage2PostbootResult;
import com.xuannguyen.cmtoppo.core.VivoZaloAudioFixResult;
import com.xuannguyen.cmtoppo.core.WorkerObservation;
import com.xuannguyen.cmtoppo.download.DownloadState;
import com.xuannguyen.cmtoppo.lab.RemoteLabPhase;
import com.xuannguyen.cmtoppo.lab.RemoteLabService;
import com.xuannguyen.cmtoppo.lab.RemoteLabState;
import com.xuannguyen.cmtoppo.lab.RemoteLabUiKt;
import com.xuannguyen.cmtoppo.service.Access;
import com.xuannguyen.cmtoppo.service.ApkInstaller;
import com.xuannguyen.cmtoppo.service.AppUpdate;
import com.xuannguyen.cmtoppo.service.DebugSessionView;
import com.xuannguyen.cmtoppo.service.RemoteLabInvite;
import com.xuannguyen.cmtoppo.service.ServiceClient$post$1;
import com.xuannguyen.cmtoppo.service.ServiceOffer;
import com.xuannguyen.cmtoppo.service.ServiceReceipt;
import com.xuannguyen.cmtoppo.service.SupportTicket;
import com.xuannguyen.cmtoppo.service.TicketCardState;
import com.xuannguyen.cmtoppo.service.TicketStatus;
import com.xuannguyen.cmtoppo.service.UpdateStage;
import com.xuannguyen.cmtoppo.ui.KitKt$$ExternalSyntheticLambda27;
import com.xuannguyen.cmtoppo.ui.UiAction;
import com.xuannguyen.cmtoppo.ui.VivoRfHistoryEligibility;
import com.xuannguyen.cmtoppo.ui.WorkflowState;
import com.xuannguyen.cmtoppo.ui.WorkflowUiKt;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Function;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlin.sequences.ConstrainedOnceSequence;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.conscrypt.PSKKeyManager;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class MainActivityKt {

    /* JADX INFO: renamed from: lambda$-517555389, reason: not valid java name */
    public static final ComposableLambdaImpl f25lambda$517555389 = new ComposableLambdaImpl(-517555389, new AccessibilityUtilKt$$ExternalSyntheticLambda0(5), false);
    public static final ComposableLambdaImpl lambda$425811988 = new ComposableLambdaImpl(425811988, new AccessibilityUtilKt$$ExternalSyntheticLambda0(6), false);

    /* JADX INFO: renamed from: lambda$-1418635345, reason: not valid java name */
    public static final ComposableLambdaImpl f24lambda$1418635345 = new ComposableLambdaImpl(-1418635345, new SaversKt$$ExternalSyntheticLambda3(21), false);

    /* JADX WARN: Code duplicated, block: B:277:0x096a A[PHI: r5
      0x096a: PHI (r5v55 ??) = (r5v51 ??), (r5v57 ??) binds: [B:281:0x0977, B:275:0x0967] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:278:0x096d  */
    /* JADX WARN: Code duplicated, block: B:280:0x0971  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [byte, int] */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r20v0, types: [androidx.compose.runtime.ComposerImpl] */
    /* JADX WARN: Type inference failed for: r20v1, types: [androidx.compose.runtime.ComposerImpl] */
    /* JADX WARN: Type inference failed for: r20v14, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference failed for: r20v17, types: [androidx.compose.runtime.ComposerImpl] */
    /* JADX WARN: Type inference failed for: r20v20 */
    /* JADX WARN: Type inference failed for: r20v21 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v50 */
    /* JADX WARN: Type inference failed for: r5v51, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v52, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r5v57 */
    /* JADX WARN: Type inference failed for: r5v58 */
    /* JADX WARN: Type inference failed for: r5v61 */
    /* JADX WARN: Type inference failed for: r5v63 */
    /* JADX WARN: Type inference failed for: r5v64, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v65 */
    /* JADX WARN: Type inference failed for: r5v72 */
    /* JADX WARN: Type inference failed for: r5v73 */
    /* JADX WARN: Type inference failed for: r8v1, types: [androidx.compose.runtime.Composer, androidx.compose.runtime.ComposerImpl] */
    /* JADX WARN: Type inference failed for: r8v18, types: [androidx.compose.runtime.Composer, androidx.compose.runtime.ComposerImpl] */
    /* JADX WARN: Type inference failed for: r8v19, types: [androidx.compose.runtime.Composer, androidx.compose.runtime.ComposerImpl] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r9v10, types: [androidx.compose.runtime.Composer, androidx.compose.runtime.ComposerImpl] */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v9, types: [androidx.compose.runtime.ComposerImpl] */
    public static final void App(MainViewModel mainViewModel, boolean z, String str, Function0 function0, Composer composer, int i) {
        MainViewModel mainViewModel2;
        ?? r20;
        Object obj;
        byte b;
        Object obj2;
        Lifecycle lifecycle;
        ManagedActivityResultLauncher managedActivityResultLauncher;
        int i2;
        Lifecycle lifecycle2;
        Context context;
        LifecycleOwner lifecycleOwner;
        Boolean bool;
        LocaleList localeList;
        NeverEqualPolicy neverEqualPolicy;
        MutableState mutableState;
        String str2;
        MutableState mutableState2;
        final MutableState mutableState3;
        Locale locale;
        ?? r9;
        Object obj3;
        Object serviceClient$post$1;
        Object obj4;
        WorkflowState workflowState;
        Function1 function1;
        NeverEqualPolicy neverEqualPolicy2;
        ?? r8;
        TicketCardState ticketCardState;
        ?? r5;
        ?? r6;
        NeverEqualPolicy neverEqualPolicy3;
        MainViewModel mainViewModel3 = mainViewModel;
        mainViewModel3.getClass();
        ?? r10 = (ComposerImpl) composer;
        r10.startRestartGroup(-926960870);
        int i3 = i | (r10.changedInstance(mainViewModel3) ? 4 : 2) | (r10.changed(z) ? 32 : 16) | (r10.changed(str) ? PSKKeyManager.MAX_KEY_LENGTH_BYTES : 128) | (r10.changedInstance(function0) ? 2048 : 1024);
        byte b2 = 1;
        byte b3 = 0;
        if (r10.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            Context context2 = (Context) r10.consume(AndroidCompositionLocals_androidKt.LocalContext);
            DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = AndroidCompositionLocals_androidKt.LocalConfiguration;
            r10.consume(dynamicProvidableCompositionLocal);
            LocaleManager localeManager = (LocaleManager) context2.getSystemService(LocaleManager.class);
            ActivityResultContracts$OpenDocument activityResultContracts$OpenDocument = new ActivityResultContracts$OpenDocument(b3);
            boolean zChangedInstance = r10.changedInstance(mainViewModel3);
            Object objRememberedValue = r10.rememberedValue();
            NeverEqualPolicy neverEqualPolicy4 = Composer.Companion.Empty;
            if (zChangedInstance || objRememberedValue == neverEqualPolicy4) {
                obj = objRememberedValue;
                MainViewModel$$ExternalSyntheticLambda8 mainViewModel$$ExternalSyntheticLambda8 = new MainViewModel$$ExternalSyntheticLambda8(b2);
                mainViewModel$$ExternalSyntheticLambda8.f$0 = mainViewModel3;
                VarHandle.storeStoreFence();
                r10.updateRememberedValue(mainViewModel$$ExternalSyntheticLambda8);
                obj = mainViewModel$$ExternalSyntheticLambda8;
            }
            ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult = MathKt.rememberLauncherForActivityResult(activityResultContracts$OpenDocument, (Function1) obj, r10);
            Object[] objArr = new Object[0];
            Object objRememberedValue2 = r10.rememberedValue();
            byte b4 = 6;
            if (objRememberedValue2 == neverEqualPolicy4) {
                objRememberedValue2 = new MainViewModel$$ExternalSyntheticLambda3(b4);
                r10.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState4 = (MutableState) SizeKt.rememberSaveable(objArr, (Function0) objRememberedValue2, (Composer) r10, 48);
            byte b5 = 3;
            ActivityResultContracts$OpenDocument activityResultContracts$OpenDocument2 = new ActivityResultContracts$OpenDocument(b5);
            boolean zChangedInstance2 = r10.changedInstance(mainViewModel3) | r10.changed(mutableState4);
            Object objRememberedValue3 = r10.rememberedValue();
            Object obj5 = objRememberedValue3;
            if (zChangedInstance2 || objRememberedValue3 == neverEqualPolicy4) {
                Recomposer$$ExternalSyntheticLambda4 recomposer$$ExternalSyntheticLambda4 = new Recomposer$$ExternalSyntheticLambda4((byte) 12);
                recomposer$$ExternalSyntheticLambda4.f$0 = mainViewModel3;
                recomposer$$ExternalSyntheticLambda4.f$1 = mutableState4;
                VarHandle.storeStoreFence();
                r10.updateRememberedValue(recomposer$$ExternalSyntheticLambda4);
                obj5 = recomposer$$ExternalSyntheticLambda4;
            }
            ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult2 = MathKt.rememberLauncherForActivityResult(activityResultContracts$OpenDocument2, (Function1) obj5, r10);
            ActivityResultContracts$OpenDocument activityResultContracts$OpenDocument3 = new ActivityResultContracts$OpenDocument(b5);
            boolean zChangedInstance3 = r10.changedInstance(mainViewModel3);
            Object objRememberedValue4 = r10.rememberedValue();
            Object obj6 = objRememberedValue4;
            if (zChangedInstance3 || objRememberedValue4 == neverEqualPolicy4) {
                MainViewModel$$ExternalSyntheticLambda8 mainViewModel$$ExternalSyntheticLambda9 = new MainViewModel$$ExternalSyntheticLambda8(b5);
                mainViewModel$$ExternalSyntheticLambda9.f$0 = mainViewModel3;
                VarHandle.storeStoreFence();
                r10.updateRememberedValue(mainViewModel$$ExternalSyntheticLambda9);
                obj6 = mainViewModel$$ExternalSyntheticLambda9;
            }
            ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult3 = MathKt.rememberLauncherForActivityResult(activityResultContracts$OpenDocument3, (Function1) obj6, r10);
            ActivityResultContracts$OpenDocument activityResultContracts$OpenDocument4 = new ActivityResultContracts$OpenDocument((byte) 1);
            boolean zChangedInstance4 = r10.changedInstance(mainViewModel3);
            Object objRememberedValue5 = r10.rememberedValue();
            if (zChangedInstance4 || objRememberedValue5 == neverEqualPolicy4) {
                b = 4;
                MainViewModel$$ExternalSyntheticLambda8 mainViewModel$$ExternalSyntheticLambda10 = new MainViewModel$$ExternalSyntheticLambda8(b);
                mainViewModel$$ExternalSyntheticLambda10.f$0 = mainViewModel3;
                VarHandle.storeStoreFence();
                r10.updateRememberedValue(mainViewModel$$ExternalSyntheticLambda10);
                obj2 = mainViewModel$$ExternalSyntheticLambda10;
            } else {
                b = 4;
                obj2 = objRememberedValue5;
            }
            ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult4 = MathKt.rememberLauncherForActivityResult(activityResultContracts$OpenDocument4, (Function1) obj2, r10);
            ActivityResultContracts$OpenDocument activityResultContracts$OpenDocument5 = new ActivityResultContracts$OpenDocument(b);
            boolean zChangedInstance5 = r10.changedInstance(context2) | r10.changedInstance(mainViewModel3);
            Object objRememberedValue6 = r10.rememberedValue();
            Object obj7 = objRememberedValue6;
            if (zChangedInstance5 || objRememberedValue6 == neverEqualPolicy4) {
                Recomposer$$ExternalSyntheticLambda4 recomposer$$ExternalSyntheticLambda5 = new Recomposer$$ExternalSyntheticLambda4((byte) 13);
                recomposer$$ExternalSyntheticLambda5.f$0 = context2;
                recomposer$$ExternalSyntheticLambda5.f$1 = mainViewModel3;
                VarHandle.storeStoreFence();
                r10.updateRememberedValue(recomposer$$ExternalSyntheticLambda5);
                obj7 = recomposer$$ExternalSyntheticLambda5;
            }
            ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult5 = MathKt.rememberLauncherForActivityResult(activityResultContracts$OpenDocument5, (Function1) obj7, r10);
            ActivityResultContracts$OpenDocument activityResultContracts$OpenDocument6 = new ActivityResultContracts$OpenDocument((byte) 4);
            boolean zChangedInstance6 = r10.changedInstance(context2);
            Object objRememberedValue7 = r10.rememberedValue();
            Object obj8 = objRememberedValue7;
            if (zChangedInstance6 || objRememberedValue7 == neverEqualPolicy4) {
                MainActivityKt$$ExternalSyntheticLambda29 mainActivityKt$$ExternalSyntheticLambda29 = new MainActivityKt$$ExternalSyntheticLambda29();
                mainActivityKt$$ExternalSyntheticLambda29.f$0 = context2;
                VarHandle.storeStoreFence();
                r10.updateRememberedValue(mainActivityKt$$ExternalSyntheticLambda29);
                obj8 = mainActivityKt$$ExternalSyntheticLambda29;
            }
            ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult6 = MathKt.rememberLauncherForActivityResult(activityResultContracts$OpenDocument6, (Function1) obj8, r10);
            Lifecycle lifecycle3 = ((LifecycleOwner) r10.consume(LocalLifecycleOwnerKt.LocalLifecycleOwner)).getLifecycle();
            boolean zChangedInstance7 = r10.changedInstance(lifecycle3) | r10.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult6) | r10.changedInstance(context2) | r10.changedInstance(mainViewModel3);
            Object objRememberedValue8 = r10.rememberedValue();
            if (zChangedInstance7 || objRememberedValue8 == neverEqualPolicy4) {
                lifecycle = lifecycle3;
                managedActivityResultLauncher = managedActivityResultLauncherRememberLauncherForActivityResult4;
                i2 = 0;
                objRememberedValue8 = new MainActivityKt$App$2$1((Object) lifecycle, (Object) managedActivityResultLauncherRememberLauncherForActivityResult6, (Object) context2, (Object) mainViewModel3, (Continuation) null, (byte) 0);
                mainViewModel3 = mainViewModel3;
                r10.updateRememberedValue(objRememberedValue8);
            } else {
                managedActivityResultLauncher = managedActivityResultLauncherRememberLauncherForActivityResult4;
                lifecycle = lifecycle3;
                i2 = 0;
            }
            Updater.LaunchedEffect((Composer) r10, lifecycle, (Function2) objRememberedValue8);
            boolean zChangedInstance8 = r10.changedInstance(lifecycle) | r10.changedInstance(mainViewModel3);
            Object objRememberedValue9 = r10.rememberedValue();
            Continuation continuation = null;
            if (zChangedInstance8 || objRememberedValue9 == neverEqualPolicy4) {
                objRememberedValue9 = new MainActivityKt$App$3$1(lifecycle, mainViewModel3, continuation, (byte) i2);
                r10.updateRememberedValue(objRememberedValue9);
            }
            Updater.LaunchedEffect((Composer) r10, lifecycle, (Function2) objRememberedValue9);
            String str3 = (String) mainViewModel3.pendingTier3UninstallUrl$delegate.getValue();
            boolean zChangedInstance9 = r10.changedInstance(mainViewModel3) | r10.changedInstance(lifecycle) | r10.changedInstance(context2);
            Object objRememberedValue10 = r10.rememberedValue();
            if (zChangedInstance9 || objRememberedValue10 == neverEqualPolicy4) {
                MainViewModel mainViewModel4 = mainViewModel3;
                Lifecycle lifecycle4 = lifecycle;
                MainActivityKt$App$4$1 mainActivityKt$App$4$1 = new MainActivityKt$App$4$1((Object) mainViewModel4, (Object) lifecycle4, (Object) context2, continuation, (byte) 0);
                lifecycle2 = lifecycle4;
                context = context2;
                lifecycleOwner = null;
                r10.updateRememberedValue(mainActivityKt$App$4$1);
                objRememberedValue10 = mainActivityKt$App$4$1;
            } else {
                context = context2;
                lifecycle2 = lifecycle;
                lifecycleOwner = null;
            }
            Updater.LaunchedEffect(str3, lifecycle2, (Function2) objRememberedValue10, r10);
            Object objRememberedValue11 = r10.rememberedValue();
            if (objRememberedValue11 == neverEqualPolicy4) {
                objRememberedValue11 = Updater.mutableStateOf$default(Boolean.valueOf((boolean) (Settings.Global.getInt(context.getContentResolver(), "development_settings_enabled", i2) == 1 ? 1 : i2)));
                r10.updateRememberedValue(objRememberedValue11);
            }
            MutableState mutableState5 = (MutableState) objRememberedValue11;
            Lifecycle.Event event = Lifecycle.Event.ON_RESUME;
            boolean zChangedInstance10 = r10.changedInstance(context);
            Object objRememberedValue12 = r10.rememberedValue();
            Object obj9 = objRememberedValue12;
            if (zChangedInstance10 || objRememberedValue12 == neverEqualPolicy4) {
                MainActivityKt$$ExternalSyntheticLambda30 mainActivityKt$$ExternalSyntheticLambda30 = new MainActivityKt$$ExternalSyntheticLambda30(i2);
                mainActivityKt$$ExternalSyntheticLambda30.f$0 = context;
                mainActivityKt$$ExternalSyntheticLambda30.f$1 = mutableState5;
                VarHandle.storeStoreFence();
                r10.updateRememberedValue(mainActivityKt$$ExternalSyntheticLambda30);
                obj9 = mainActivityKt$$ExternalSyntheticLambda30;
            }
            BundleKt.LifecycleEventEffect(event, lifecycleOwner, (Function0) obj9, r10, 6);
            boolean zChangedInstance11 = r10.changedInstance(context);
            Object objRememberedValue13 = r10.rememberedValue();
            Object obj10 = objRememberedValue13;
            if (zChangedInstance11 || objRememberedValue13 == neverEqualPolicy4) {
                Recomposer$$ExternalSyntheticLambda4 recomposer$$ExternalSyntheticLambda6 = new Recomposer$$ExternalSyntheticLambda4((byte) 14);
                recomposer$$ExternalSyntheticLambda6.f$0 = context;
                recomposer$$ExternalSyntheticLambda6.f$1 = mutableState5;
                VarHandle.storeStoreFence();
                r10.updateRememberedValue(recomposer$$ExternalSyntheticLambda6);
                obj10 = recomposer$$ExternalSyntheticLambda6;
            }
            Updater.DisposableEffect(context, (Function1) obj10, (Composer) r10);
            ?? r7 = ((!mainViewModel.getBusy() || mainViewModel.getDownloadPending()) && !mainViewModel.getWorkerRunning()) ? i2 : 1;
            Object[] objArr2 = new Object[i2];
            Object objRememberedValue14 = r10.rememberedValue();
            if (objRememberedValue14 == neverEqualPolicy4) {
                objRememberedValue14 = new MainViewModel$$ExternalSyntheticLambda3((byte) 7);
                r10.updateRememberedValue(objRememberedValue14);
            }
            MutableState mutableState6 = (MutableState) SizeKt.rememberSaveable(objArr2, (Function0) objRememberedValue14, (Composer) r10, 48);
            Object[] objArr3 = new Object[i2];
            Object objRememberedValue15 = r10.rememberedValue();
            byte b6 = 8;
            if (objRememberedValue15 == neverEqualPolicy4) {
                objRememberedValue15 = new MainViewModel$$ExternalSyntheticLambda3(b6);
                r10.updateRememberedValue(objRememberedValue15);
            }
            MutableState mutableState7 = (MutableState) SizeKt.rememberSaveable(objArr3, (Function0) objRememberedValue15, (Composer) r10, 48);
            Object[] objArr4 = new Object[0];
            Object objRememberedValue16 = r10.rememberedValue();
            byte b7 = 9;
            if (objRememberedValue16 == neverEqualPolicy4) {
                objRememberedValue16 = new MainViewModel$$ExternalSyntheticLambda3(b7);
                r10.updateRememberedValue(objRememberedValue16);
            }
            MutableState mutableState8 = (MutableState) SizeKt.rememberSaveable(objArr4, (Function0) objRememberedValue16, (Composer) r10, 48);
            Object[] objArr5 = new Object[0];
            Object objRememberedValue17 = r10.rememberedValue();
            if (objRememberedValue17 == neverEqualPolicy4) {
                objRememberedValue17 = new MainViewModel$$ExternalSyntheticLambda3((byte) 10);
                r10.updateRememberedValue(objRememberedValue17);
            }
            MutableState mutableState9 = (MutableState) SizeKt.rememberSaveable(objArr5, (Function0) objRememberedValue17, (Composer) r10, 48);
            Object[] objArr6 = new Object[0];
            Object objRememberedValue18 = r10.rememberedValue();
            byte b8 = 11;
            if (objRememberedValue18 == neverEqualPolicy4) {
                objRememberedValue18 = new MainViewModel$$ExternalSyntheticLambda3(b8);
                r10.updateRememberedValue(objRememberedValue18);
            }
            MutableState mutableState10 = (MutableState) SizeKt.rememberSaveable(objArr6, (Function0) objRememberedValue18, (Composer) r10, 48);
            Boolean boolValueOf = Boolean.valueOf(z);
            Context context3 = context;
            boolean zChanged = ((i3 & 112) == 32) | ((i3 & 896) == 256) | r10.changed(mutableState7) | r10.changed(mutableState8) | r10.changed(mutableState6) | ((i3 & 7168) == 2048);
            Object objRememberedValue19 = r10.rememberedValue();
            if (zChanged || objRememberedValue19 == neverEqualPolicy4) {
                bool = boolValueOf;
                localeList = null;
                neverEqualPolicy = neverEqualPolicy4;
                mutableState = mutableState8;
                MainActivityKt$App$7$1 mainActivityKt$App$7$1 = new MainActivityKt$App$7$1(z, str, function0, mutableState7, mutableState, mutableState6, null);
                str2 = str;
                r10.updateRememberedValue(mainActivityKt$App$7$1);
                objRememberedValue19 = mainActivityKt$App$7$1;
            } else {
                bool = boolValueOf;
                localeList = null;
                neverEqualPolicy = neverEqualPolicy4;
                mutableState = mutableState8;
                str2 = str;
            }
            Updater.LaunchedEffect(bool, str2, (Function2) objRememberedValue19, r10);
            MutableState mutableStateCollectAsState = Updater.collectAsState(RemoteLabService.controller.state, r10);
            MutableState mutableStateCollectAsState2 = Updater.collectAsState(RemoteLabService.pairWatchActive, r10);
            RemoteLabPhase remoteLabPhase = ((RemoteLabState) mutableStateCollectAsState.getValue()).phase;
            Boolean boolValueOf2 = Boolean.valueOf(((RemoteLabState) mutableStateCollectAsState.getValue()).needsRepairing);
            String str4 = (String) mutableState10.getValue();
            boolean zChanged2 = r10.changed(mutableState10) | r10.changed(mutableStateCollectAsState) | r10.changed(mutableState6) | r10.changed(mutableState7) | r10.changed(mutableState);
            Object objRememberedValue20 = r10.rememberedValue();
            if (zChanged2 || objRememberedValue20 == neverEqualPolicy) {
                objRememberedValue20 = new MainActivityKt$App$8$1(mutableState10, mutableStateCollectAsState, mutableState6, mutableState7, mutableState, (Continuation) null);
                mutableState2 = mutableState10;
                mutableState3 = mutableState6;
                r10.updateRememberedValue(objRememberedValue20);
            } else {
                mutableState3 = mutableState6;
                mutableState2 = mutableState10;
            }
            Updater.LaunchedEffect(remoteLabPhase, boolValueOf2, str4, (Function2) objRememberedValue20, r10);
            View view = (View) r10.consume(AndroidCompositionLocals_androidKt.LocalView);
            boolean zChangedInstance12 = r10.changedInstance(view) | r10.changed(r7) | r10.changedInstance(mainViewModel) | r10.changed(mutableState3) | r10.changed(mutableStateCollectAsState) | r10.changed(mutableStateCollectAsState2);
            Object objRememberedValue21 = r10.rememberedValue();
            Object obj11 = objRememberedValue21;
            if (zChangedInstance12 || objRememberedValue21 == neverEqualPolicy) {
                MainActivityKt$$ExternalSyntheticLambda8 mainActivityKt$$ExternalSyntheticLambda8 = new MainActivityKt$$ExternalSyntheticLambda8((byte) 0);
                mainActivityKt$$ExternalSyntheticLambda8.f$0 = view;
                mainActivityKt$$ExternalSyntheticLambda8.f$1 = r7;
                mainActivityKt$$ExternalSyntheticLambda8.f$2 = mainViewModel;
                mainActivityKt$$ExternalSyntheticLambda8.f$3 = mutableState3;
                mainActivityKt$$ExternalSyntheticLambda8.f$4 = mutableStateCollectAsState;
                mainActivityKt$$ExternalSyntheticLambda8.f$5 = mutableStateCollectAsState2;
                VarHandle.storeStoreFence();
                r10.updateRememberedValue(mainActivityKt$$ExternalSyntheticLambda8);
                obj11 = mainActivityKt$$ExternalSyntheticLambda8;
            }
            Updater.SideEffect((Function0) obj11, r10);
            boolean z2 = (mainViewModel.getScreen() == Screen.Home && r7 == 0) ? false : true;
            boolean zChanged3 = r10.changed(r7) | r10.changedInstance(context3) | r10.changedInstance(mainViewModel);
            Object objRememberedValue22 = r10.rememberedValue();
            Object obj12 = objRememberedValue22;
            if (zChanged3 || objRememberedValue22 == neverEqualPolicy) {
                JobStore$$ExternalSyntheticLambda4 jobStore$$ExternalSyntheticLambda4 = new JobStore$$ExternalSyntheticLambda4((byte) 1);
                jobStore$$ExternalSyntheticLambda4.f$2 = r7;
                jobStore$$ExternalSyntheticLambda4.f$0 = context3;
                jobStore$$ExternalSyntheticLambda4.f$1 = mainViewModel;
                VarHandle.storeStoreFence();
                r10.updateRememberedValue(jobStore$$ExternalSyntheticLambda4);
                obj12 = jobStore$$ExternalSyntheticLambda4;
            }
            SizeKt.BackHandler(z2, (Function0) obj12, r10, 0, 0);
            Configuration configuration = (Configuration) r10.consume(dynamicProvidableCompositionLocal);
            boolean zChanged4 = r10.changed(configuration);
            Object objRememberedValue23 = r10.rememberedValue();
            if (zChanged4 || objRememberedValue23 == neverEqualPolicy) {
                LocaleList locales = configuration.getLocales();
                if (locales.isEmpty()) {
                    locales = localeList;
                }
                String language = (locales == null || (locale = locales.get(0)) == null) ? localeList : locale.getLanguage();
                if (language == null) {
                    language = "";
                }
                objRememberedValue23 = language;
                r10.updateRememberedValue(objRememberedValue23);
            }
            String str5 = (String) objRememberedValue23;
            WorkflowState workflowStateCopy$default = WorkflowState.copy$default(uiSnapshot(mainViewModel, context3), null, ((Boolean) mutableState5.getValue()).booleanValue(), null, null, -1, -8193, -1, 2047);
            ManagedActivityResultLauncher managedActivityResultLauncher2 = managedActivityResultLauncher;
            boolean zChangedInstance13 = r10.changedInstance(mainViewModel) | r10.changedInstance(context3) | r10.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult5) | r10.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult3) | r10.changedInstance(managedActivityResultLauncher2) | r10.changed(mutableState) | r10.changed(mutableState3) | r10.changed(mutableState9) | r10.changedInstance(workflowStateCopy$default) | r10.changed(mutableState2) | r10.changed(mutableState7) | r10.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult) | r10.changed(mutableState4) | r10.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult2);
            Object objRememberedValue24 = r10.rememberedValue();
            if (zChangedInstance13 || objRememberedValue24 == neverEqualPolicy) {
                MainActivityKt$$ExternalSyntheticLambda10 mainActivityKt$$ExternalSyntheticLambda10 = new MainActivityKt$$ExternalSyntheticLambda10();
                mainActivityKt$$ExternalSyntheticLambda10.f$0 = mainViewModel;
                mainActivityKt$$ExternalSyntheticLambda10.f$1 = context3;
                mainActivityKt$$ExternalSyntheticLambda10.f$2 = managedActivityResultLauncherRememberLauncherForActivityResult3;
                mainActivityKt$$ExternalSyntheticLambda10.f$3 = managedActivityResultLauncher2;
                mainActivityKt$$ExternalSyntheticLambda10.f$4 = workflowStateCopy$default;
                mainActivityKt$$ExternalSyntheticLambda10.f$5 = managedActivityResultLauncherRememberLauncherForActivityResult;
                mainActivityKt$$ExternalSyntheticLambda10.f$6 = managedActivityResultLauncherRememberLauncherForActivityResult2;
                mainActivityKt$$ExternalSyntheticLambda10.f$7 = managedActivityResultLauncherRememberLauncherForActivityResult5;
                mainActivityKt$$ExternalSyntheticLambda10.f$8 = mutableState;
                mainActivityKt$$ExternalSyntheticLambda10.f$9 = mutableState3;
                mainActivityKt$$ExternalSyntheticLambda10.f$10 = mutableState9;
                mainActivityKt$$ExternalSyntheticLambda10.f$11 = mutableState5;
                mainActivityKt$$ExternalSyntheticLambda10.f$12 = mutableState2;
                mainActivityKt$$ExternalSyntheticLambda10.f$13 = mutableState7;
                mainActivityKt$$ExternalSyntheticLambda10.f$14 = mutableState4;
                VarHandle.storeStoreFence();
                ?? r11 = r10;
                r11.updateRememberedValue(mainActivityKt$$ExternalSyntheticLambda10);
                obj3 = mainActivityKt$$ExternalSyntheticLambda10;
                r9 = r11;
            } else {
                r9 = r10;
                obj3 = objRememberedValue24;
            }
            Function1 function2 = (Function1) obj3;
            FillElement fillElement = androidx.compose.foundation.layout.SizeKt.FillWholeMaxSize;
            BiasAlignment biasAlignment = Alignment.Companion.TopStart;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
            int iHashCode = Long.hashCode(r9.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = r9.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(r9, fillElement);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            r9.startReusableNode();
            if (r9.inserting) {
                r9.createNode(layoutNode$Companion$Constructor$1);
            } else {
                r9.useNode();
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
            Updater.m259setimpl(r9, measurePolicyMaybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$2 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            Updater.m259setimpl(r9, persistentCompositionLocalHashMapCurrentCompositionLocalScope, composeUiNode$Companion$SetModifier$2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$3 = ComposeUiNode.Companion.SetCompositeKeyHash;
            Updater.m257initimpl(r9, numValueOf, composeUiNode$Companion$SetModifier$3);
            OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$1 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
            Updater.m258reconcileimpl(r9, ownerSnapshotObserver$onCommitAffectingLayout$1);
            final MutableState mutableState11 = mutableState;
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$4 = ComposeUiNode.Companion.SetModifier;
            Updater.m259setimpl(r9, modifierMaterializeModifier, composeUiNode$Companion$SetModifier$4);
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, Alignment.Companion.Start, r9, 0);
            int iHashCode2 = Long.hashCode(r9.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = r9.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(r9, fillElement);
            r9.startReusableNode();
            if (r9.inserting) {
                r9.createNode(layoutNode$Companion$Constructor$1);
            } else {
                r9.useNode();
            }
            Updater.m259setimpl(r9, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            Updater.m259setimpl(r9, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$2);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode2, (ComposerImpl) r9, composeUiNode$Companion$SetModifier$3, (ComposerImpl) r9, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(r9, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$4);
            boolean z3 = ((RemoteLabState) mutableStateCollectAsState.getValue()).getActive() && !App$lambda$36(mutableState3);
            RemoteLabState remoteLabState = (RemoteLabState) mutableStateCollectAsState.getValue();
            boolean zChanged5 = r9.changed(mutableState3);
            Object objRememberedValue25 = r9.rememberedValue();
            Object obj13 = objRememberedValue25;
            if (zChanged5 || objRememberedValue25 == neverEqualPolicy) {
                TooltipKt$$ExternalSyntheticLambda1 tooltipKt$$ExternalSyntheticLambda1 = new TooltipKt$$ExternalSyntheticLambda1((byte) 8);
                tooltipKt$$ExternalSyntheticLambda1.f$0 = mutableState3;
                VarHandle.storeStoreFence();
                r9.updateRememberedValue(tooltipKt$$ExternalSyntheticLambda1);
                obj13 = tooltipKt$$ExternalSyntheticLambda1;
            }
            RemoteLabUiKt.RemoteLabTopBanner(z3, remoteLabState, (Function0) obj13, r9, 64);
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
            int iHashCode3 = Long.hashCode(r9.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = r9.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(r9, layoutWeightElement);
            r9.startReusableNode();
            if (r9.inserting) {
                r9.createNode(layoutNode$Companion$Constructor$1);
            } else {
                r9.useNode();
            }
            Updater.m259setimpl(r9, measurePolicyMaybeCachedBoxMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
            Updater.m259setimpl(r9, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, composeUiNode$Companion$SetModifier$2);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode3, (ComposerImpl) r9, composeUiNode$Companion$SetModifier$3, (ComposerImpl) r9, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(r9, modifierMaterializeModifier3, composeUiNode$Companion$SetModifier$4);
            boolean zChangedInstance14 = r9.changedInstance(mainViewModel);
            Object objRememberedValue26 = r9.rememberedValue();
            if (zChangedInstance14 || objRememberedValue26 == neverEqualPolicy) {
                MainActivityKt$App$11$8$1 mainActivityKt$App$11$8$1 = new MainActivityKt$App$11$8$1(3, mainViewModel, MainViewModel.class, "updateConnectionInput", "updateConnectionInput(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", 0, (byte) 1);
                r9.updateRememberedValue(mainActivityKt$App$11$8$1);
                objRememberedValue26 = mainActivityKt$App$11$8$1;
            }
            Function function = (FunctionReferenceImpl) objRememberedValue26;
            boolean zChangedInstance15 = r9.changedInstance(mainViewModel);
            Object objRememberedValue27 = r9.rememberedValue();
            if (zChangedInstance15 || objRememberedValue27 == neverEqualPolicy) {
                ServiceClient$post$1 serviceClient$post$2 = new ServiceClient$post$1(1, mainViewModel, MainViewModel.class, "selectProfile", "selectProfile(Lcom/xuannguyen/cmtoppo/core/RomProfile;)V", 0, (byte) 7);
                r9.updateRememberedValue(serviceClient$post$2);
                objRememberedValue27 = serviceClient$post$2;
            }
            Function function3 = (FunctionReferenceImpl) objRememberedValue27;
            boolean zChangedInstance16 = r9.changedInstance(mainViewModel);
            Object objRememberedValue28 = r9.rememberedValue();
            if (zChangedInstance16 || objRememberedValue28 == neverEqualPolicy) {
                ServiceClient$post$1 serviceClient$post$3 = new ServiceClient$post$1(1, mainViewModel, MainViewModel.class, "selectWipe", "selectWipe(Z)V", 0, (byte) 8);
                r9.updateRememberedValue(serviceClient$post$3);
                objRememberedValue28 = serviceClient$post$3;
            }
            Function function4 = (FunctionReferenceImpl) objRememberedValue28;
            boolean zChangedInstance17 = r9.changedInstance(mainViewModel);
            Object objRememberedValue29 = r9.rememberedValue();
            if (zChangedInstance17 || objRememberedValue29 == neverEqualPolicy) {
                ServiceClient$post$1 serviceClient$post$4 = new ServiceClient$post$1(1, mainViewModel, MainViewModel.class, "selectRescue", "selectRescue(Z)V", 0, (byte) 9);
                r9.updateRememberedValue(serviceClient$post$4);
                objRememberedValue29 = serviceClient$post$4;
            }
            Function function5 = (FunctionReferenceImpl) objRememberedValue29;
            boolean zChangedInstance18 = r9.changedInstance(mainViewModel);
            Object objRememberedValue30 = r9.rememberedValue();
            if (zChangedInstance18 || objRememberedValue30 == neverEqualPolicy) {
                ServiceClient$post$1 serviceClient$post$5 = new ServiceClient$post$1(1, mainViewModel, MainViewModel.class, "acceptWipe", "acceptWipe(Z)V", 0, (byte) 10);
                r9.updateRememberedValue(serviceClient$post$5);
                objRememberedValue30 = serviceClient$post$5;
            }
            Function function6 = (FunctionReferenceImpl) objRememberedValue30;
            boolean zChangedInstance19 = r9.changedInstance(mainViewModel);
            Object objRememberedValue31 = r9.rememberedValue();
            if (zChangedInstance19 || objRememberedValue31 == neverEqualPolicy) {
                MainActivityKt$App$11$1$2$6$1 mainActivityKt$App$11$1$2$6$1 = new MainActivityKt$App$11$1$2$6$1(0, mainViewModel, MainViewModel.class, "closeRecovery", "closeRecovery()V", 0, (byte) 0);
                r9.updateRememberedValue(mainActivityKt$App$11$1$2$6$1);
                objRememberedValue31 = mainActivityKt$App$11$1$2$6$1;
            }
            Function function7 = (FunctionReferenceImpl) objRememberedValue31;
            boolean zChangedInstance20 = r9.changedInstance(mainViewModel);
            Object objRememberedValue32 = r9.rememberedValue();
            if (zChangedInstance20 || objRememberedValue32 == neverEqualPolicy) {
                MainActivityKt$App$11$8$1 mainActivityKt$App$11$8$2 = new MainActivityKt$App$11$8$1(3, mainViewModel, MainViewModel.class, "sendSupportRequest", "sendSupportRequest(Ljava/lang/String;Ljava/lang/String;Z)V", 0, (byte) 2);
                r9.updateRememberedValue(mainActivityKt$App$11$8$2);
                objRememberedValue32 = mainActivityKt$App$11$8$2;
            }
            Function function8 = (FunctionReferenceImpl) objRememberedValue32;
            boolean zChangedInstance21 = r9.changedInstance(mainViewModel);
            Object objRememberedValue33 = r9.rememberedValue();
            if (zChangedInstance21 || objRememberedValue33 == neverEqualPolicy) {
                MainActivityKt$App$11$8$1 mainActivityKt$App$11$8$3 = new MainActivityKt$App$11$8$1(3, mainViewModel, MainViewModel.class, "sendSupportRequestChannel", "sendSupportRequestChannel(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", 0, (byte) 3);
                r9.updateRememberedValue(mainActivityKt$App$11$8$3);
                objRememberedValue33 = mainActivityKt$App$11$8$3;
            }
            Function function9 = (FunctionReferenceImpl) objRememberedValue33;
            boolean zChangedInstance22 = r9.changedInstance(mainViewModel);
            Object objRememberedValue34 = r9.rememberedValue();
            if (zChangedInstance22 || objRememberedValue34 == neverEqualPolicy) {
                ServiceClient$post$1 serviceClient$post$6 = new ServiceClient$post$1(1, mainViewModel, MainViewModel.class, "sendTicketReply", "sendTicketReply(Ljava/lang/String;)V", 0, (byte) 11);
                r9.updateRememberedValue(serviceClient$post$6);
                objRememberedValue34 = serviceClient$post$6;
            }
            Function function10 = (FunctionReferenceImpl) objRememberedValue34;
            boolean zChangedInstance23 = r9.changedInstance(mainViewModel);
            Object objRememberedValue35 = r9.rememberedValue();
            if (zChangedInstance23 || objRememberedValue35 == neverEqualPolicy) {
                ServiceClient$post$1 serviceClient$post$7 = new ServiceClient$post$1(1, mainViewModel, MainViewModel.class, "confirmVivoArb", "confirmVivoArb(Z)V", 0, (byte) 5);
                r9.updateRememberedValue(serviceClient$post$7);
                objRememberedValue35 = serviceClient$post$7;
            }
            Function function11 = (FunctionReferenceImpl) objRememberedValue35;
            boolean zChangedInstance24 = r9.changedInstance(mainViewModel);
            Object objRememberedValue36 = r9.rememberedValue();
            if (zChangedInstance24 || objRememberedValue36 == neverEqualPolicy) {
                serviceClient$post$1 = new ServiceClient$post$1(1, mainViewModel, MainViewModel.class, "confirmVivoSatelliteGps", "confirmVivoSatelliteGps(Z)V", 0, (byte) 6);
                r9.updateRememberedValue(serviceClient$post$1);
            } else {
                serviceClient$post$1 = objRememberedValue36;
            }
            Function function12 = (FunctionReferenceImpl) serviceClient$post$1;
            boolean active = ((RemoteLabState) mutableStateCollectAsState.getValue()).getActive();
            boolean z4 = ((RemoteLabState) mutableStateCollectAsState.getValue()).getActive() && !App$lambda$36(mutableState3);
            Function1 function13 = (Function1) function3;
            Function1 function14 = (Function1) function4;
            Function1 function15 = (Function1) function6;
            boolean zChangedInstance25 = r9.changedInstance(mainViewModel);
            Object objRememberedValue37 = r9.rememberedValue();
            Object obj14 = objRememberedValue37;
            if (zChangedInstance25 || objRememberedValue37 == neverEqualPolicy) {
                MainActivityKt$$ExternalSyntheticLambda12 mainActivityKt$$ExternalSyntheticLambda12 = new MainActivityKt$$ExternalSyntheticLambda12((byte) 0);
                mainActivityKt$$ExternalSyntheticLambda12.f$0 = mainViewModel;
                VarHandle.storeStoreFence();
                r9.updateRememberedValue(mainActivityKt$$ExternalSyntheticLambda12);
                obj14 = mainActivityKt$$ExternalSyntheticLambda12;
            }
            Function3 function16 = (Function3) obj14;
            Function0 function17 = (Function0) function7;
            Function3 function18 = (Function3) function;
            boolean zChangedInstance26 = r9.changedInstance(mainViewModel) | r9.changedInstance(localeManager);
            Object objRememberedValue38 = r9.rememberedValue();
            if (zChangedInstance26 || objRememberedValue38 == neverEqualPolicy) {
                Recomposer$$ExternalSyntheticLambda4 recomposer$$ExternalSyntheticLambda7 = new Recomposer$$ExternalSyntheticLambda4((byte) 11);
                recomposer$$ExternalSyntheticLambda7.f$0 = mainViewModel;
                recomposer$$ExternalSyntheticLambda7.f$1 = localeManager;
                VarHandle.storeStoreFence();
                r9.updateRememberedValue(recomposer$$ExternalSyntheticLambda7);
                obj4 = recomposer$$ExternalSyntheticLambda7;
            } else {
                obj4 = objRememberedValue38;
            }
            Function1 function19 = (Function1) obj4;
            Function1 function20 = (Function1) function5;
            boolean zChangedInstance27 = r9.changedInstance(mainViewModel);
            Object objRememberedValue39 = r9.rememberedValue();
            Object obj15 = objRememberedValue39;
            if (zChangedInstance27 || objRememberedValue39 == neverEqualPolicy) {
                MainViewModel$$ExternalSyntheticLambda8 mainViewModel$$ExternalSyntheticLambda11 = new MainViewModel$$ExternalSyntheticLambda8((byte) 2);
                mainViewModel$$ExternalSyntheticLambda11.f$0 = mainViewModel;
                VarHandle.storeStoreFence();
                r9.updateRememberedValue(mainViewModel$$ExternalSyntheticLambda11);
                obj15 = mainViewModel$$ExternalSyntheticLambda11;
            }
            Function1 function21 = (Function1) obj15;
            Function3 function22 = (Function3) function8;
            Function3 function23 = (Function3) function9;
            Function1 function24 = (Function1) function10;
            Function1 function25 = (Function1) function11;
            Function1 function26 = (Function1) function12;
            boolean zChanged6 = r9.changed(mutableState11) | r9.changed(mutableState3);
            Object objRememberedValue40 = r9.rememberedValue();
            if (zChanged6 || objRememberedValue40 == neverEqualPolicy) {
                final byte b9 = 0;
                objRememberedValue40 = new Function0() { // from class: com.xuannguyen.cmtoppo.MainActivityKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b10 = b9;
                        Unit unit = Unit.INSTANCE;
                        MutableState mutableState12 = mutableState3;
                        MutableState mutableState13 = mutableState11;
                        switch (b10) {
                            case ShellDaemon.$stable /* 0 */:
                                mutableState13.setValue(Boolean.valueOf(false));
                                mutableState12.setValue(Boolean.valueOf(true));
                                break;
                            default:
                                Boolean bool2 = Boolean.FALSE;
                                mutableState13.setValue(bool2);
                                mutableState12.setValue(bool2);
                                break;
                        }
                        return unit;
                    }
                };
                r9.updateRememberedValue(objRememberedValue40);
            }
            ?? r21 = r9;
            NeverEqualPolicy neverEqualPolicy5 = neverEqualPolicy;
            final MutableState mutableState12 = mutableState3;
            WorkflowUiKt.WorkflowContent(workflowStateCopy$default, function2, function13, function14, function15, function16, function17, function18, str5, function19, function20, function21, function22, function23, function24, function25, function26, (Function0) objRememberedValue40, active, z4, r21, 0);
            ?? r12 = r21;
            r12.end(true);
            r12.endNode();
            RemoteLabInvite remoteLabInvite = workflowStateCopy$default.remoteLabInvite;
            if (remoteLabInvite == null || ((RemoteLabState) mutableStateCollectAsState.getValue()).getActive() || App$lambda$36(mutableState12) || Intrinsics.areEqual((String) mutableState9.getValue(), remoteLabInvite.sessionId)) {
                workflowState = workflowStateCopy$default;
                function1 = function2;
                neverEqualPolicy2 = neverEqualPolicy5;
                r12.startReplaceGroup(1738889282);
                r8 = r12;
            } else {
                r12.startReplaceGroup(1769351060);
                DebugSessionView debugSessionView = workflowStateCopy$default.liveDebugSession;
                if (debugSessionView != null) {
                    String str6 = debugSessionView.code;
                    if (StringsKt.isBlank(str6)) {
                        r6 = str6;
                        r6 = localeList;
                    }
                    if (r6 == 0) {
                        ticketCardState = workflowStateCopy$default.ticket;
                        if (ticketCardState != null) {
                            r6 = ticketCardState.code;
                            if (!StringsKt.isBlank(r6)) {
                                r5 = r6;
                            }
                        }
                        r5 = localeList;
                    } else {
                        r5 = r6;
                    }
                } else {
                    ticketCardState = workflowStateCopy$default.ticket;
                    if (ticketCardState != null) {
                        r6 = ticketCardState.code;
                        if (!StringsKt.isBlank(r6)) {
                            r5 = r6;
                        }
                    }
                    r5 = localeList;
                }
                boolean zChanged7 = r12.changed(mutableState9) | r12.changed(remoteLabInvite);
                Object objRememberedValue41 = r12.rememberedValue();
                if (zChanged7) {
                    neverEqualPolicy3 = neverEqualPolicy5;
                } else {
                    neverEqualPolicy3 = neverEqualPolicy5;
                    if (objRememberedValue41 == neverEqualPolicy3) {
                    }
                    workflowState = workflowStateCopy$default;
                    function1 = function2;
                    neverEqualPolicy2 = neverEqualPolicy3;
                    ButtonKt.m216AlertDialogOix01E0((Function0) objRememberedValue41, Thread_jvmKt.rememberComposableLambda(242671923, new KitKt$$ExternalSyntheticLambda27(function2, remoteLabInvite, (byte) 16), r12), null, Thread_jvmKt.rememberComposableLambda(-587981711, new KitKt$$ExternalSyntheticLambda27(mutableState9, remoteLabInvite, (byte) 17), r12), f24lambda$1418635345, Thread_jvmKt.rememberComposableLambda(-1833962162, new MainViewModel$$ExternalSyntheticLambda31((String) r5), r12), null, 0L, 0L, 0L, 0L, null, r12, 1772592, 16276);
                    r8 = r12;
                }
                objRememberedValue41 = new MainActivityKt$$ExternalSyntheticLambda17(remoteLabInvite, mutableState9);
                r12.updateRememberedValue(objRememberedValue41);
                workflowState = workflowStateCopy$default;
                function1 = function2;
                neverEqualPolicy2 = neverEqualPolicy3;
                ButtonKt.m216AlertDialogOix01E0((Function0) objRememberedValue41, Thread_jvmKt.rememberComposableLambda(242671923, new KitKt$$ExternalSyntheticLambda27(function2, remoteLabInvite, (byte) 16), r12), null, Thread_jvmKt.rememberComposableLambda(-587981711, new KitKt$$ExternalSyntheticLambda27(mutableState9, remoteLabInvite, (byte) 17), r12), f24lambda$1418635345, Thread_jvmKt.rememberComposableLambda(-1833962162, new MainViewModel$$ExternalSyntheticLambda31((String) r5), r12), null, 0L, 0L, 0L, 0L, null, r12, 1772592, 16276);
                r8 = r12;
            }
            r8.endReplaceGroup();
            boolean zApp$lambda$36 = App$lambda$36(mutableState12);
            String str7 = (String) mutableState7.getValue();
            boolean zBooleanValue = ((Boolean) mutableState11.getValue()).booleanValue();
            boolean zChanged8 = r8.changed(mutableState7);
            Object objRememberedValue42 = r8.rememberedValue();
            NeverEqualPolicy neverEqualPolicy6 = neverEqualPolicy2;
            if (zChanged8 || objRememberedValue42 == neverEqualPolicy6) {
                objRememberedValue42 = new TooltipKt$$ExternalSyntheticLambda1(mutableState7, (byte) 9);
                r8.updateRememberedValue(objRememberedValue42);
            }
            Function0 function27 = (Function0) objRememberedValue42;
            boolean zChanged9 = r8.changed(mutableState12) | r8.changed(mutableState11);
            Object objRememberedValue43 = r8.rememberedValue();
            if (zChanged9 || objRememberedValue43 == neverEqualPolicy6) {
                final byte b10 = 1;
                objRememberedValue43 = new Function0() { // from class: com.xuannguyen.cmtoppo.MainActivityKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b11 = b10;
                        Unit unit = Unit.INSTANCE;
                        MutableState mutableState13 = mutableState11;
                        MutableState mutableState14 = mutableState12;
                        switch (b11) {
                            case ShellDaemon.$stable /* 0 */:
                                mutableState14.setValue(Boolean.valueOf(false));
                                mutableState13.setValue(Boolean.valueOf(true));
                                break;
                            default:
                                Boolean bool2 = Boolean.FALSE;
                                mutableState14.setValue(bool2);
                                mutableState13.setValue(bool2);
                                break;
                        }
                        return unit;
                    }
                };
                r8.updateRememberedValue(objRememberedValue43);
            }
            Function0 function28 = (Function0) objRememberedValue43;
            mainViewModel2 = mainViewModel;
            boolean zChangedInstance28 = r8.changedInstance(mainViewModel2);
            Object objRememberedValue44 = r8.rememberedValue();
            if (zChangedInstance28 || objRememberedValue44 == neverEqualPolicy6) {
                objRememberedValue44 = new MainActivityKt$App$11$8$1(mainViewModel2);
                r8.updateRememberedValue(objRememberedValue44);
            }
            RemoteLabUiKt.RemoteLabOverlay(zApp$lambda$36, workflowState, str7, zBooleanValue, function27, function28, (Function3) ((FunctionReferenceImpl) objRememberedValue44), function1, r8, 0);
            ?? r22 = r8;
            r22.endNode();
            r20 = r22;
        } else {
            mainViewModel2 = mainViewModel3;
            ?? r23 = r10;
            r23.skipToGroupEnd();
            r20 = r23;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = r20.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.updateScope(new MainActivityKt$$ExternalSyntheticLambda23(mainViewModel2, z, str, function0, i));
        }
    }

    public static final void App$connect(MainViewModel mainViewModel, UiAction uiAction) {
        if (Intrinsics.areEqual(uiAction, UiAction.PrepareConnection.INSTANCE)) {
            mainViewModel.prepareConnection();
            return;
        }
        if (Intrinsics.areEqual(uiAction, UiAction.ConnectPhone.INSTANCE)) {
            mainViewModel.requestConnection(false);
        } else if (Intrinsics.areEqual(uiAction, UiAction.PairPhone.INSTANCE)) {
            mainViewModel.requestConnection(true);
        } else {
            Util$$ExternalSyntheticLambda2.m$1("Unsupported connection action");
        }
    }

    public static final boolean App$lambda$36(MutableState mutableState) {
        return ((Boolean) mutableState.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void App$open(Context context, MainViewModel mainViewModel, Intent intent) {
        Object objCreateFailure;
        try {
            context.startActivity(intent);
            objCreateFailure = Unit.INSTANCE;
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        int i = 0;
        if (!(objCreateFailure instanceof Result.Failure)) {
            mainViewModel.externalError(new UiText(i, (List) null, (String) (0 == true ? 1 : 0), 15));
        }
        Throwable thM691exceptionOrNullimpl = Result.m691exceptionOrNullimpl(objCreateFailure);
        if (thM691exceptionOrNullimpl != null) {
            mainViewModel.externalError(UiText.copy$default(UiTextKt.text(R.string.external_open_failed, new Object[0]), 0, null, TuplesKt.stackTraceToString(thM691exceptionOrNullimpl), null, 11));
        }
    }

    public static final void App$openSettings(Context context, MainViewModel mainViewModel, Intent intent) {
        Activity activity = context instanceof Activity ? (Activity) context : null;
        Intent intentAddFlags = intent.addFlags((activity == null || !activity.isInMultiWindowMode()) ? 268468224 : 268472320);
        intentAddFlags.getClass();
        App$open(context, mainViewModel, intentAddFlags);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0100  */
    public static UiText fromJson(Context context, JSONObject jSONObject) throws JSONException {
        Map linkedHashMap;
        Collection collectionValues;
        Iterator it;
        int length;
        context.getClass();
        String strOptString = jSONObject.optString("key");
        strOptString.getClass();
        String strReplace$default = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(strOptString, "shizuku", "connection"), "connection_connection_", "connection_");
        int identifier = StringsKt.isBlank(strReplace$default) ? 0 : context.getResources().getIdentifier(strReplace$default, "string", context.getPackageName());
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("args");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        IntRange intRangeUntil = UnsignedKt.until(0, jSONArrayOptJSONArray.length());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
        Iterator it2 = intRangeUntil.iterator();
        while (true) {
            IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it2;
            if (!intProgressionIterator.hasNext) {
                break;
            }
            Object objFromJson = jSONArrayOptJSONArray.get(intProgressionIterator.nextInt());
            if (objFromJson instanceof JSONObject) {
                objFromJson = fromJson(context, (JSONObject) objFromJson);
            }
            arrayList.add(objFromJson);
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("translations");
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            itKeys.getClass();
            Sequence sequenceAsSequence = SequencesKt.asSequence(itKeys);
            linkedHashMap = new LinkedHashMap();
            for (Object obj : (ConstrainedOnceSequence) sequenceAsSequence) {
                linkedHashMap.put(obj, jSONObjectOptJSONObject.getString((String) obj));
            }
        } else {
            linkedHashMap = null;
        }
        if (linkedHashMap == null) {
            linkedHashMap = EmptyMap.INSTANCE;
        }
        Set setKeySet = linkedHashMap.keySet();
        if ((setKeySet instanceof Collection) && setKeySet.isEmpty()) {
            collectionValues = linkedHashMap.values();
            if (collectionValues instanceof Collection) {
            }
            it = collectionValues.iterator();
            while (it.hasNext()) {
                length = ((String) it.next()).length();
                if (1 <= length) {
                }
            }
            String strOptString2 = jSONObject.optString("raw");
            strOptString2.getClass();
            return new UiText(identifier, arrayList, strOptString2, linkedHashMap);
        }
        Iterator it3 = setKeySet.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            if (ArraysKt.toSet(new String[]{"vi", "en"}).contains((String) it3.next())) {
            }
        }
        collectionValues = linkedHashMap.values();
        if ((collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            it = collectionValues.iterator();
            while (it.hasNext()) {
                length = ((String) it.next()).length();
                if (1 <= length || length >= 513) {
                }
            }
        }
        String strOptString3 = jSONObject.optString("raw");
        strOptString3.getClass();
        return new UiText(identifier, arrayList, strOptString3, linkedHashMap);
        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
        return null;
    }

    public static final void openSupport(int i, Context context, String str) {
        Object objCreateFailure;
        str.getClass();
        if (!StringsKt.isBlank(str)) {
            ((ClipboardManager) context.getSystemService(ClipboardManager.class)).setPrimaryClip(ClipData.newPlainText("Support", str));
            Toast.makeText(context, i, 1).show();
        }
        try {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://zalo.me/0899813596")));
            objCreateFailure = Unit.INSTANCE;
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (Result.m691exceptionOrNullimpl(objCreateFailure) != null) {
            Toast.makeText(context, R.string.support_open_failed, 1).show();
        }
    }

    public static /* synthetic */ void openSupport$default(int i, Context context, String str) {
        if ((i & 2) != 0) {
            str = "";
        }
        openSupport(R.string.report_zalo_ready, context, str);
    }

    public static final void openTelegramSupport(int i, Context context, String str) {
        Object objCreateFailure;
        str.getClass();
        if (!StringsKt.isBlank(str)) {
            ((ClipboardManager) context.getSystemService(ClipboardManager.class)).setPrimaryClip(ClipData.newPlainText("Support", str));
            Toast.makeText(context, i, 1).show();
        }
        try {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/mitomtreem")));
            objCreateFailure = Unit.INSTANCE;
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (Result.m691exceptionOrNullimpl(objCreateFailure) != null) {
            if (StringsKt.isBlank(str)) {
                ((ClipboardManager) context.getSystemService(ClipboardManager.class)).setPrimaryClip(ClipData.newPlainText("Telegram", "@mitomtreem"));
            }
            Toast.makeText(context, R.string.support_telegram_open_failed, 1).show();
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01b6 A[PHI: r34
      0x01b6: PHI (r34v6 boolean) = (r34v5 boolean), (r34v5 boolean), (r34v5 boolean), (r34v5 boolean), (r34v7 boolean) binds: [B:95:0x019c, B:98:0x01a7, B:100:0x01b1, B:93:0x018e, B:88:0x017b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:104:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:111:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:113:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:116:0x0210 A[LOOP:0: B:114:0x020a->B:116:0x0210, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:117:0x021a  */
    /* JADX WARN: Code duplicated, block: B:121:0x0225  */
    /* JADX WARN: Code duplicated, block: B:123:0x0240  */
    /* JADX WARN: Code duplicated, block: B:124:0x0248  */
    /* JADX WARN: Code duplicated, block: B:129:0x0255  */
    /* JADX WARN: Code duplicated, block: B:131:0x026b  */
    /* JADX WARN: Code duplicated, block: B:132:0x026f  */
    /* JADX WARN: Code duplicated, block: B:135:0x0277  */
    /* JADX WARN: Code duplicated, block: B:137:0x027f  */
    /* JADX WARN: Code duplicated, block: B:140:0x029f A[LOOP:2: B:138:0x0299->B:140:0x029f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:141:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:143:0x02ac A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:15:0x0062  */
    /* JADX WARN: Code duplicated, block: B:166:0x0307  */
    /* JADX WARN: Code duplicated, block: B:169:0x0310  */
    /* JADX WARN: Code duplicated, block: B:172:0x031a  */
    /* JADX WARN: Code duplicated, block: B:174:0x031e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0071  */
    /* JADX WARN: Code duplicated, block: B:180:0x032f  */
    /* JADX WARN: Code duplicated, block: B:182:0x0333 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:190:0x034e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:194:0x0356  */
    /* JADX WARN: Code duplicated, block: B:199:0x0371  */
    /* JADX WARN: Code duplicated, block: B:19:0x007d  */
    /* JADX WARN: Code duplicated, block: B:203:0x0379  */
    /* JADX WARN: Code duplicated, block: B:206:0x0388  */
    /* JADX WARN: Code duplicated, block: B:213:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:215:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:217:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:220:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:222:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:225:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:227:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:22:0x008a  */
    /* JADX WARN: Code duplicated, block: B:231:0x03eb A[LOOP:4: B:229:0x03e5->B:231:0x03eb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:234:0x0466  */
    /* JADX WARN: Code duplicated, block: B:242:0x048a  */
    /* JADX WARN: Code duplicated, block: B:245:0x0510  */
    /* JADX WARN: Code duplicated, block: B:247:0x051a  */
    /* JADX WARN: Code duplicated, block: B:24:0x008d  */
    /* JADX WARN: Code duplicated, block: B:259:0x05df A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:262:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:265:0x0647  */
    /* JADX WARN: Code duplicated, block: B:266:0x064a  */
    /* JADX WARN: Code duplicated, block: B:269:0x0698  */
    /* JADX WARN: Code duplicated, block: B:26:0x009f  */
    /* JADX WARN: Code duplicated, block: B:272:0x06ce A[LOOP:5: B:270:0x06c8->B:272:0x06ce, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:276:0x06fc A[LOOP:6: B:274:0x06f6->B:276:0x06fc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:279:0x0720  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:281:0x072a  */
    /* JADX WARN: Code duplicated, block: B:283:0x0737  */
    /* JADX WARN: Code duplicated, block: B:284:0x073b  */
    /* JADX WARN: Code duplicated, block: B:287:0x0744  */
    /* JADX WARN: Code duplicated, block: B:288:0x0749  */
    /* JADX WARN: Code duplicated, block: B:291:0x0752  */
    /* JADX WARN: Code duplicated, block: B:292:0x0756  */
    /* JADX WARN: Code duplicated, block: B:295:0x075f  */
    /* JADX WARN: Code duplicated, block: B:296:0x0762  */
    /* JADX WARN: Code duplicated, block: B:299:0x076e  */
    /* JADX WARN: Code duplicated, block: B:302:0x0779  */
    /* JADX WARN: Code duplicated, block: B:305:0x0784 A[PHI: r18
      0x0784: PHI (r18v10 int) = (r18v6 int), (r18v12 int) binds: [B:303:0x0781, B:295:0x075f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:306:0x0794  */
    /* JADX WARN: Code duplicated, block: B:309:0x079f A[PHI: r18
      0x079f: PHI (r18v8 int) = (r18v5 int), (r18v9 int) binds: [B:307:0x079c, B:297:0x076a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:311:0x07a7  */
    /* JADX WARN: Code duplicated, block: B:314:0x07ae  */
    /* JADX WARN: Code duplicated, block: B:316:0x07b1  */
    /* JADX WARN: Code duplicated, block: B:317:0x07c1  */
    /* JADX WARN: Code duplicated, block: B:318:0x07d1  */
    /* JADX WARN: Code duplicated, block: B:31:0x00af  */
    /* JADX WARN: Code duplicated, block: B:320:0x07db A[PHI: r18
      0x07db: PHI (r18v19 int) = (r18v4 int), (r18v5 int), (r18v6 int), (r18v7 int), (r18v9 int), (r18v11 int), (r18v14 int), (r18v16 int), (r18v20 int) binds: [B:319:0x07d9, B:307:0x079c, B:303:0x0781, B:300:0x0776, B:297:0x076a, B:470:?, B:469:?, B:468:?, B:283:0x0737] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:321:0x07eb A[PHI: r18
      0x07eb: PHI (r18v13 int) = (r18v4 int), (r18v7 int), (r18v15 int) binds: [B:319:0x07d9, B:300:0x0776, B:291:0x0752] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:323:0x07fc  */
    /* JADX WARN: Code duplicated, block: B:329:0x0817  */
    /* JADX WARN: Code duplicated, block: B:330:0x0819  */
    /* JADX WARN: Code duplicated, block: B:333:0x0823 A[LOOP:8: B:331:0x081d->B:333:0x0823, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:336:0x083b  */
    /* JADX WARN: Code duplicated, block: B:337:0x0847  */
    /* JADX WARN: Code duplicated, block: B:340:0x086b  */
    /* JADX WARN: Code duplicated, block: B:342:0x0871 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:344:0x0876  */
    /* JADX WARN: Code duplicated, block: B:347:0x0988  */
    /* JADX WARN: Code duplicated, block: B:349:0x098d  */
    /* JADX WARN: Code duplicated, block: B:351:0x0991  */
    /* JADX WARN: Code duplicated, block: B:352:0x099c  */
    /* JADX WARN: Code duplicated, block: B:355:0x09b3  */
    /* JADX WARN: Code duplicated, block: B:356:0x09b8  */
    /* JADX WARN: Code duplicated, block: B:359:0x09c2  */
    /* JADX WARN: Code duplicated, block: B:362:0x0a0e  */
    /* JADX WARN: Code duplicated, block: B:364:0x0a1a  */
    /* JADX WARN: Code duplicated, block: B:365:0x0a21  */
    /* JADX WARN: Code duplicated, block: B:368:0x0a2d  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:372:0x0a46  */
    /* JADX WARN: Code duplicated, block: B:377:0x0a59  */
    /* JADX WARN: Code duplicated, block: B:380:0x0a71  */
    /* JADX WARN: Code duplicated, block: B:382:0x0a7d  */
    /* JADX WARN: Code duplicated, block: B:383:0x0a84  */
    /* JADX WARN: Code duplicated, block: B:386:0x0a90  */
    /* JADX WARN: Code duplicated, block: B:390:0x0aad  */
    /* JADX WARN: Code duplicated, block: B:395:0x0ac0  */
    /* JADX WARN: Code duplicated, block: B:398:0x0ad4  */
    /* JADX WARN: Code duplicated, block: B:399:0x0b26  */
    /* JADX WARN: Code duplicated, block: B:402:0x0b34  */
    /* JADX WARN: Code duplicated, block: B:404:0x0b38  */
    /* JADX WARN: Code duplicated, block: B:406:0x0b3e  */
    /* JADX WARN: Code duplicated, block: B:407:0x0b41  */
    /* JADX WARN: Code duplicated, block: B:409:0x0b44  */
    /* JADX WARN: Code duplicated, block: B:411:0x0b4c  */
    /* JADX WARN: Code duplicated, block: B:414:0x0b55  */
    /* JADX WARN: Code duplicated, block: B:417:0x0b5d  */
    /* JADX WARN: Code duplicated, block: B:420:0x0b6c  */
    /* JADX WARN: Code duplicated, block: B:422:0x0b6f  */
    /* JADX WARN: Code duplicated, block: B:423:0x0b76  */
    /* JADX WARN: Code duplicated, block: B:426:0x0b84  */
    /* JADX WARN: Code duplicated, block: B:427:0x0b87  */
    /* JADX WARN: Code duplicated, block: B:430:0x0ccd  */
    /* JADX WARN: Code duplicated, block: B:431:0x0cd0  */
    /* JADX WARN: Code duplicated, block: B:434:0x0d0c  */
    /* JADX WARN: Code duplicated, block: B:446:0x0d42  */
    /* JADX WARN: Code duplicated, block: B:450:0x0346 A[ADDED_TO_REGION, EDGE_INSN: B:450:0x0346->B:187:0x0346 BREAK  A[LOOP:1: B:119:0x021f->B:185:0x0338], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:453:0x0344 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:464:0x0807 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:466:0x07ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:468:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:469:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:470:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0116  */
    /* JADX WARN: Code duplicated, block: B:61:0x0118  */
    /* JADX WARN: Code duplicated, block: B:67:0x0124  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r104v0 */
    /* JADX WARN: Type inference failed for: r104v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r104v2 */
    /* JADX WARN: Type inference failed for: r182v0 */
    /* JADX WARN: Type inference failed for: r182v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r182v2 */
    /* JADX WARN: Type inference failed for: r2v151 */
    /* JADX WARN: Type inference failed for: r2v152 */
    /* JADX WARN: Type inference failed for: r5v84 */
    /* JADX WARN: Type inference failed for: r5v85 */
    /* JADX WARN: Type inference failed for: r60v0 */
    /* JADX WARN: Type inference failed for: r60v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r60v2 */
    /* JADX WARN: Type inference failed for: r80v0 */
    /* JADX WARN: Type inference failed for: r80v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r80v2 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.String, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.String, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r91v0 */
    /* JADX WARN: Type inference failed for: r91v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r91v2 */
    public static final WorkflowState uiSnapshot(MainViewModel mainViewModel, Context context) throws IOException {
        UiText uiText;
        RomProfile romProfile;
        String strDeviceByProject;
        int i;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState;
        boolean z;
        boolean z2;
        UeCatalog.UpgradeHint upgradeHint;
        SessionReceipt receipt;
        String str;
        SessionReceipt receipt2;
        String str2;
        SessionReceipt receipt3;
        List list;
        SessionReceipt receipt4;
        List list2;
        Iterator it;
        long j;
        String str3;
        boolean z3;
        ?? r60;
        boolean z4;
        boolean z5;
        ?? r91;
        ?? r104;
        JSONObject jSONObject;
        String str4;
        boolean z6;
        boolean z7;
        boolean z8;
        UiText uiText2;
        boolean z9;
        String strResolve;
        AppError current;
        ErrorSource errorSource;
        String strResolve2;
        ReportResult reportResult;
        int i2;
        ?? r8;
        int i3;
        UiText uiText3;
        ReportResult reportResult2;
        boolean z10;
        ReportResult reportResult3;
        int i4;
        ?? r9;
        int i5;
        UiText uiText4;
        ReportResult reportResult4;
        ?? r182;
        SupportTicket ticket;
        TicketCardState ticketCardState;
        DebugSessionView liveDebugSession;
        TicketStatus ticketStatus;
        RemoteLabInvite remoteLabInvite;
        RemoteLabInvite remoteLabInvite2;
        Pair keepRefusal;
        KeepGate.Result.Hidden hidden;
        boolean z11;
        boolean z12;
        int i6;
        int i7;
        ArrayList arrayList;
        Iterator it2;
        ArrayList arrayList2;
        Iterator it3;
        ArrayList arrayList3;
        int size;
        int i8;
        int i9;
        Iterator it4;
        Object next;
        Object obj;
        int i10;
        String str5;
        int i11;
        String str6;
        UiText uiTextText;
        List list3;
        int i12;
        int i13;
        UeCatalog.UpgradeHint upgradeHint2;
        Pair pairSourceRegionFamily;
        String upperCase;
        MatcherMatchResult matcherMatchResultFind$default;
        char c;
        ArrayList arrayList4;
        Iterator it5;
        Object obj2;
        char c2;
        UeCatalog.UpgradeHint upgradeHint3;
        String str7;
        List list4;
        String str8;
        String str9;
        String str10;
        String str11;
        DeviceInfo deviceInfo;
        int i14;
        int i15;
        int i16;
        MatcherMatchResult matcherMatchResultFind$default2;
        ArrayList arrayList5;
        int iCompare;
        Iterator it6;
        Iterator it7;
        String str12;
        mainViewModel.getClass();
        DerivedSnapshotState derivedSnapshotState = mainViewModel.ueKernelMismatch$delegate;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = mainViewModel.reportResult$delegate;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState3 = mainViewModel.exportResult$delegate;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState4 = mainViewModel.simLockState$delegate;
        JobReconciler jobReconciler = mainViewModel.jobReconciler;
        ReversibleFlowSession reversibleFlowSession = mainViewModel.reversibleFlowSession;
        ErrorState errorState = mainViewModel.errors;
        SessionProjection sessionProjectionCurrentSessionView$app = mainViewModel.currentSessionView$app();
        SessionDiskSnapshot sessionDiskSnapshot = sessionProjectionCurrentSessionView$app.disk;
        boolean z13 = sessionDiskSnapshot.awaitingArtRestart;
        boolean z14 = sessionDiskSnapshot.pendingWorker;
        boolean z15 = sessionDiskSnapshot.resumable;
        int i17 = 0;
        if (!z13) {
            AppError current2 = errorState.getCurrent();
            if (current2 == null || (uiText = current2.text) == null) {
                uiText = new UiText(i17, (List) null, (String) (0 == true ? 1 : 0), 15);
            }
            romProfile = (RomProfile) CollectionsKt.firstOrNull(mainViewModel.getAvailableProfiles());
            if (romProfile != null || (strDeviceByProject = romProfile.deviceId) == null) {
                String str13 = mainViewModel.getInfo().projectId;
                str13.getClass();
                strDeviceByProject = DeviceIdentityResolver.deviceByProject(str13);
                if (strDeviceByProject == null) {
                    strDeviceByProject = mainViewModel.getProfile().deviceId;
                    if (StringsKt.isBlank(strDeviceByProject) || StringsKt.isBlank(mainViewModel.getInfo().version)) {
                        strDeviceByProject = null;
                    }
                }
            }
            if (strDeviceByProject != null) {
                Regex regex = UeCatalog.HEX64;
                i = 0;
                UeCatalog.KernelRoot kernelRootResolveRoot = UeCatalog.resolveRoot(mainViewModel.getUeKernelRoots(), strDeviceByProject, mainViewModel.getInfo());
                String str14 = kernelRootResolveRoot != null ? kernelRootResolveRoot.id : null;
                if (mainViewModel.getUeCatalogLive() || (mainViewModel.getAvailableProfiles().isEmpty() && mainViewModel.getJob() == null)) {
                    parcelableSnapshotMutableState = parcelableSnapshotMutableState3;
                    z = z14;
                    z2 = z15;
                    upgradeHint = null;
                } else {
                    Set set = UpgradeHintPolicy.ROOT_PREPARE_FAILURE_RESOURCES;
                    Pair pair = mainViewModel.ueSingleFlowUpgradeHints;
                    if (pair != null) {
                        long jLongValue = ((Number) pair.first).longValue();
                        UeCatalog.Accepted ueRuntime = mainViewModel.getUeRuntime();
                        parcelableSnapshotMutableState = parcelableSnapshotMutableState3;
                        if (jLongValue < (ueRuntime != null ? ueRuntime.version : 0L)) {
                            pair = null;
                        }
                        if (pair == null || (list = (List) pair.second) == null) {
                        }
                        DeviceInfo info = mainViewModel.getInfo();
                        list3 = list;
                        if (((SimLockState) parcelableSnapshotMutableState4.getValue()) == SimLockState.Locked) {
                            i12 = 1;
                        } else {
                            i12 = i;
                        }
                        if (!z15 || z14) {
                            i13 = 1;
                        } else {
                            i13 = i;
                        }
                        int i18 = i12;
                        boolean z16 = sessionDiskSnapshot.installCommitted;
                        boolean wipeData = mainViewModel.getWipeData();
                        info.getClass();
                        String str15 = info.kernel;
                        String str16 = info.version;
                        String str17 = info.region;
                        if (!list3.isEmpty() || strDeviceByProject == null || StringsKt.isBlank(strDeviceByProject)) {
                            z = z14;
                        } else {
                            z = z14;
                            if (!info.unlocked && info.locked && info.green && i18 == 0 && i13 == 0 && !z16) {
                                if (info.isVivo()) {
                                    z2 = z15;
                                    if (StringsKt__StringsJVMKt.equals(info.vivoOverseas, "yes") || StringsKt__StringsJVMKt.equals(str17, "GLO")) {
                                        Regex regex2 = DeviceIdentityResolver.GETPROP_LINE_REGEX;
                                        String strNormalizeModelCode = DeviceIdentityResolver.normalizeModelCode(info.modelCode);
                                        if (strNormalizeModelCode.length() == 0 || !DeviceIdentityResolver.cnModelCodesFor(strDeviceByProject).contains(strNormalizeModelCode) || DeviceIdentityResolver.globalModelCodesFor(strDeviceByProject).contains(strNormalizeModelCode)) {
                                            pairSourceRegionFamily = EnginePackageKt.sourceRegionFamily(str16);
                                            if (pairSourceRegionFamily != null) {
                                                str17 = str12;
                                            }
                                            upperCase = StringsKt.trim(str17).toString().toUpperCase(Locale.ROOT);
                                            upperCase.getClass();
                                            if (ArraysKt.toSet(new String[]{"CN", "GLO"}).contains(upperCase)) {
                                                matcherMatchResultFind$default = Regex.find$default(RomProfileKt.FIRMWARE_VERSION_REGEX, str16);
                                                c = '.';
                                                if (matcherMatchResultFind$default != null) {
                                                    String value = matcherMatchResultFind$default.getValue();
                                                    char[] cArr = new char[1];
                                                    cArr[i] = '.';
                                                    List listSplit$default = StringsKt.split$default(value, cArr);
                                                    arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default));
                                                    it7 = listSplit$default.iterator();
                                                    while (it7.hasNext()) {
                                                        ErrorCode$EnumUnboxingLocalUtility.m((String) it7.next(), arrayList4);
                                                    }
                                                } else {
                                                    arrayList4 = null;
                                                }
                                                it5 = list3.iterator();
                                                while (true) {
                                                    if (!it5.hasNext()) {
                                                        obj2 = null;
                                                        break;
                                                    }
                                                    Object next2 = it5.next();
                                                    c2 = c;
                                                    upgradeHint3 = (UeCatalog.UpgradeHint) next2;
                                                    Iterator it8 = it5;
                                                    str7 = upgradeHint3.deviceId;
                                                    obj2 = next2;
                                                    list4 = upgradeHint3.products;
                                                    str8 = upgradeHint3.region;
                                                    if (!str7.equals(strDeviceByProject)) {
                                                        if (list4.isEmpty()) {
                                                            str9 = strDeviceByProject;
                                                            str10 = upperCase;
                                                        } else {
                                                            Regex regex3 = DeviceIdentityResolver.GETPROP_LINE_REGEX;
                                                            str9 = strDeviceByProject;
                                                            str10 = upperCase;
                                                            if (!DeviceIdentityResolver.matchesKernelRootProduct(str9, str8, list4, str10, info.fingerprint, info.projectId)) {
                                                                deviceInfo = info;
                                                            }
                                                        }
                                                        str11 = upgradeHint3.belowVersion;
                                                        if (str11 == null) {
                                                            deviceInfo = info;
                                                            i14 = i;
                                                        } else {
                                                            matcherMatchResultFind$default2 = Regex.find$default(RomProfileKt.FIRMWARE_VERSION_REGEX, str11);
                                                            if (matcherMatchResultFind$default2 != null) {
                                                                String value2 = matcherMatchResultFind$default2.getValue();
                                                                char[] cArr2 = new char[1];
                                                                cArr2[i] = c2;
                                                                List listSplit$default2 = StringsKt.split$default(value2, cArr2);
                                                                arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default2));
                                                                it6 = listSplit$default2.iterator();
                                                                while (it6.hasNext()) {
                                                                    ErrorCode$EnumUnboxingLocalUtility.m((String) it6.next(), arrayList5);
                                                                }
                                                            } else {
                                                                arrayList5 = null;
                                                            }
                                                            if (arrayList4 != null) {
                                                                deviceInfo = info;
                                                                i14 = i;
                                                            } else {
                                                                deviceInfo = info;
                                                                i14 = i;
                                                            }
                                                        }
                                                        if (str15.length() > 0) {
                                                            i15 = i;
                                                        } else {
                                                            i15 = i;
                                                        }
                                                        if (str14 == null) {
                                                            i16 = i;
                                                        } else {
                                                            i16 = i;
                                                        }
                                                        if (i14 == 0) {
                                                            break;
                                                        }
                                                        break;
                                                    }
                                                    str9 = strDeviceByProject;
                                                    deviceInfo = info;
                                                    str10 = upperCase;
                                                    strDeviceByProject = str9;
                                                    info = deviceInfo;
                                                    upperCase = str10;
                                                    c = c2;
                                                    it5 = it8;
                                                }
                                                upgradeHint2 = (UeCatalog.UpgradeHint) obj2;
                                                if (upgradeHint2 != null) {
                                                }
                                            }
                                        }
                                    } else {
                                        pairSourceRegionFamily = EnginePackageKt.sourceRegionFamily(str16);
                                        if (pairSourceRegionFamily != null) {
                                            str17 = str12;
                                        }
                                        upperCase = StringsKt.trim(str17).toString().toUpperCase(Locale.ROOT);
                                        upperCase.getClass();
                                        if (ArraysKt.toSet(new String[]{"CN", "GLO"}).contains(upperCase)) {
                                            matcherMatchResultFind$default = Regex.find$default(RomProfileKt.FIRMWARE_VERSION_REGEX, str16);
                                            c = '.';
                                            if (matcherMatchResultFind$default != null) {
                                                String value3 = matcherMatchResultFind$default.getValue();
                                                char[] cArr3 = new char[1];
                                                cArr3[i] = '.';
                                                List listSplit$default3 = StringsKt.split$default(value3, cArr3);
                                                arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default3));
                                                it7 = listSplit$default3.iterator();
                                                while (it7.hasNext()) {
                                                    ErrorCode$EnumUnboxingLocalUtility.m((String) it7.next(), arrayList4);
                                                }
                                            } else {
                                                arrayList4 = null;
                                            }
                                            it5 = list3.iterator();
                                            while (true) {
                                                if (!it5.hasNext()) {
                                                    obj2 = null;
                                                    break;
                                                }
                                                Object next3 = it5.next();
                                                c2 = c;
                                                upgradeHint3 = (UeCatalog.UpgradeHint) next3;
                                                Iterator it9 = it5;
                                                str7 = upgradeHint3.deviceId;
                                                obj2 = next3;
                                                list4 = upgradeHint3.products;
                                                str8 = upgradeHint3.region;
                                                if (!str7.equals(strDeviceByProject)) {
                                                    if (list4.isEmpty()) {
                                                        Regex regex4 = DeviceIdentityResolver.GETPROP_LINE_REGEX;
                                                        str9 = strDeviceByProject;
                                                        str10 = upperCase;
                                                        if (!DeviceIdentityResolver.matchesKernelRootProduct(str9, str8, list4, str10, info.fingerprint, info.projectId)) {
                                                            deviceInfo = info;
                                                        }
                                                    } else {
                                                        str9 = strDeviceByProject;
                                                        str10 = upperCase;
                                                    }
                                                    str11 = upgradeHint3.belowVersion;
                                                    if (str11 == null) {
                                                        deviceInfo = info;
                                                        i14 = i;
                                                    } else {
                                                        matcherMatchResultFind$default2 = Regex.find$default(RomProfileKt.FIRMWARE_VERSION_REGEX, str11);
                                                        if (matcherMatchResultFind$default2 != null) {
                                                            String value4 = matcherMatchResultFind$default2.getValue();
                                                            char[] cArr4 = new char[1];
                                                            cArr4[i] = c2;
                                                            List listSplit$default4 = StringsKt.split$default(value4, cArr4);
                                                            arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default4));
                                                            it6 = listSplit$default4.iterator();
                                                            while (it6.hasNext()) {
                                                                ErrorCode$EnumUnboxingLocalUtility.m((String) it6.next(), arrayList5);
                                                            }
                                                        } else {
                                                            arrayList5 = null;
                                                        }
                                                        if (arrayList4 != null) {
                                                            deviceInfo = info;
                                                            i14 = i;
                                                        } else {
                                                            deviceInfo = info;
                                                            i14 = i;
                                                        }
                                                    }
                                                    if (str15.length() > 0) {
                                                        i15 = i;
                                                    } else {
                                                        i15 = i;
                                                    }
                                                    if (str14 == null) {
                                                        i16 = i;
                                                    } else {
                                                        i16 = i;
                                                    }
                                                    if (i14 == 0) {
                                                        break;
                                                        break;
                                                    }
                                                    break;
                                                    break;
                                                }
                                                str9 = strDeviceByProject;
                                                deviceInfo = info;
                                                str10 = upperCase;
                                                strDeviceByProject = str9;
                                                info = deviceInfo;
                                                upperCase = str10;
                                                c = c2;
                                                it5 = it9;
                                            }
                                            upgradeHint2 = (UeCatalog.UpgradeHint) obj2;
                                            if (upgradeHint2 != null) {
                                            }
                                        }
                                    }
                                    upgradeHint = upgradeHint2;
                                } else {
                                    String str18 = info.fingerprint;
                                    z2 = z15;
                                    String str19 = info.projectId;
                                    str18.getClass();
                                    str19.getClass();
                                    if (!DeviceIdentityResolver.hasManifestMismatch(str18, str19)) {
                                        pairSourceRegionFamily = EnginePackageKt.sourceRegionFamily(str16);
                                        if (pairSourceRegionFamily != null && (str12 = (String) pairSourceRegionFamily.first) != null) {
                                            str17 = str12;
                                        }
                                        upperCase = StringsKt.trim(str17).toString().toUpperCase(Locale.ROOT);
                                        upperCase.getClass();
                                        if (ArraysKt.toSet(new String[]{"CN", "GLO"}).contains(upperCase)) {
                                            matcherMatchResultFind$default = Regex.find$default(RomProfileKt.FIRMWARE_VERSION_REGEX, str16);
                                            c = '.';
                                            if (matcherMatchResultFind$default != null) {
                                                String value5 = matcherMatchResultFind$default.getValue();
                                                char[] cArr5 = new char[1];
                                                cArr5[i] = '.';
                                                List listSplit$default5 = StringsKt.split$default(value5, cArr5);
                                                arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default5));
                                                it7 = listSplit$default5.iterator();
                                                while (it7.hasNext()) {
                                                    ErrorCode$EnumUnboxingLocalUtility.m((String) it7.next(), arrayList4);
                                                }
                                            } else {
                                                arrayList4 = null;
                                            }
                                            it5 = list3.iterator();
                                            while (true) {
                                                if (!it5.hasNext()) {
                                                    obj2 = null;
                                                    break;
                                                }
                                                Object next4 = it5.next();
                                                c2 = c;
                                                upgradeHint3 = (UeCatalog.UpgradeHint) next4;
                                                Iterator it10 = it5;
                                                str7 = upgradeHint3.deviceId;
                                                obj2 = next4;
                                                list4 = upgradeHint3.products;
                                                str8 = upgradeHint3.region;
                                                if (!str7.equals(strDeviceByProject) && str8.equalsIgnoreCase(upperCase)) {
                                                    if (list4.isEmpty()) {
                                                        Regex regex5 = DeviceIdentityResolver.GETPROP_LINE_REGEX;
                                                        str9 = strDeviceByProject;
                                                        str10 = upperCase;
                                                        if (!DeviceIdentityResolver.matchesKernelRootProduct(str9, str8, list4, str10, info.fingerprint, info.projectId)) {
                                                            deviceInfo = info;
                                                        }
                                                    } else {
                                                        str9 = strDeviceByProject;
                                                        str10 = upperCase;
                                                    }
                                                    str11 = upgradeHint3.belowVersion;
                                                    if (str11 == null) {
                                                        deviceInfo = info;
                                                        i14 = i;
                                                    } else {
                                                        matcherMatchResultFind$default2 = Regex.find$default(RomProfileKt.FIRMWARE_VERSION_REGEX, str11);
                                                        if (matcherMatchResultFind$default2 != null) {
                                                            String value6 = matcherMatchResultFind$default2.getValue();
                                                            char[] cArr6 = new char[1];
                                                            cArr6[i] = c2;
                                                            List listSplit$default6 = StringsKt.split$default(value6, cArr6);
                                                            arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default6));
                                                            it6 = listSplit$default6.iterator();
                                                            while (it6.hasNext()) {
                                                                ErrorCode$EnumUnboxingLocalUtility.m((String) it6.next(), arrayList5);
                                                            }
                                                        } else {
                                                            arrayList5 = null;
                                                        }
                                                        if (arrayList4 != null || arrayList5 == null) {
                                                            deviceInfo = info;
                                                        } else {
                                                            int iMax = Math.max(arrayList4.size(), arrayList5.size());
                                                            Integer numValueOf = Integer.valueOf(i);
                                                            int i19 = i;
                                                            while (true) {
                                                                if (i19 >= iMax) {
                                                                    deviceInfo = info;
                                                                    iCompare = i;
                                                                    break;
                                                                }
                                                                int i20 = iMax;
                                                                int iIntValue = ((Number) ((i19 < 0 || i19 >= arrayList4.size()) ? numValueOf : arrayList4.get(i19))).intValue();
                                                                deviceInfo = info;
                                                                int iIntValue2 = ((Number) ((i19 < 0 || i19 >= arrayList5.size()) ? numValueOf : arrayList5.get(i19))).intValue();
                                                                if (iIntValue != iIntValue2) {
                                                                    iCompare = Intrinsics.compare(iIntValue, iIntValue2);
                                                                    break;
                                                                }
                                                                i19++;
                                                                iMax = i20;
                                                                info = deviceInfo;
                                                            }
                                                            if (iCompare < 0) {
                                                                i14 = 1;
                                                            }
                                                        }
                                                        i14 = i;
                                                    }
                                                    if (str15.length() > 0 || !upgradeHint3.belowKernels.contains(str15)) {
                                                        i15 = i;
                                                    } else {
                                                        i15 = 1;
                                                    }
                                                    if (str14 == null && !StringsKt.isBlank(str14) && upgradeHint3.rootIds.contains(str14)) {
                                                        i16 = 1;
                                                    } else {
                                                        i16 = i;
                                                    }
                                                    if (i14 == 0 || i15 != 0 || i16 != 0) {
                                                        break;
                                                    }
                                                } else {
                                                    str9 = strDeviceByProject;
                                                    deviceInfo = info;
                                                    str10 = upperCase;
                                                }
                                                strDeviceByProject = str9;
                                                info = deviceInfo;
                                                upperCase = str10;
                                                c = c2;
                                                it5 = it10;
                                            }
                                            upgradeHint2 = (UeCatalog.UpgradeHint) obj2;
                                            if (upgradeHint2 != null || (!wipeData && !upgradeHint2.supportsKeep)) {
                                            }
                                        }
                                    }
                                    upgradeHint = upgradeHint2;
                                }
                            }
                            upgradeHint2 = null;
                            upgradeHint = upgradeHint2;
                        }
                        z2 = z15;
                        upgradeHint2 = null;
                        upgradeHint = upgradeHint2;
                    } else {
                        parcelableSnapshotMutableState = parcelableSnapshotMutableState3;
                    }
                    UeCatalog.Accepted ueRuntime2 = mainViewModel.getUeRuntime();
                    List list5 = ueRuntime2 != null ? ueRuntime2.upgradeHints : null;
                    if (list5 == null) {
                        list5 = EmptyList.INSTANCE;
                    }
                    DeviceInfo info2 = mainViewModel.getInfo();
                    list3 = list5;
                    if (((SimLockState) parcelableSnapshotMutableState4.getValue()) == SimLockState.Locked) {
                        i12 = 1;
                    } else {
                        i12 = i;
                    }
                    if (z15) {
                        i13 = 1;
                    } else {
                        i13 = 1;
                    }
                    int i110 = i12;
                    boolean z17 = sessionDiskSnapshot.installCommitted;
                    boolean wipeData2 = mainViewModel.getWipeData();
                    info2.getClass();
                    String str110 = info2.kernel;
                    String str111 = info2.version;
                    String str112 = info2.region;
                    if (list3.isEmpty()) {
                        z = z14;
                        z2 = z15;
                        upgradeHint2 = null;
                    } else {
                        z = z14;
                        z2 = z15;
                        upgradeHint2 = null;
                    }
                    upgradeHint = upgradeHint2;
                }
                DeviceInfo info3 = mainViewModel.getInfo();
                RomProfile profile = mainViewModel.getProfile();
                List availableProfiles = mainViewModel.getAvailableProfiles();
                receipt = mainViewModel.getReceipt();
                if (receipt != null || (str = receipt.sourceVersion) == null) {
                    str = mainViewModel.getInfo().version;
                }
                String str20 = str;
                if (!mainViewModel.getProfile().copiesDevice || mainViewModel.getProfile().getSimUpgrade() || mainViewModel.getProfile().getSuperSync()) {
                    receipt2 = mainViewModel.getReceipt();
                    if (receipt2 != null || (str2 = receipt2.sourceVersion) == null) {
                        str2 = mainViewModel.getInfo().version;
                    }
                } else {
                    str2 = mainViewModel.getProfile().targetVersion;
                }
                String str21 = str2;
                String str22 = sessionProjectionCurrentSessionView$app.sourceSlot;
                String str23 = sessionProjectionCurrentSessionView$app.targetSlot;
                receipt3 = mainViewModel.getReceipt();
                if (receipt3 != null || (list = receipt3.images) == null) {
                    list = mainViewModel.getProfile().images;
                }
                int size2 = list.size();
                receipt4 = mainViewModel.getReceipt();
                if (receipt4 != null || (list2 = receipt4.images) == null) {
                    list2 = mainViewModel.getProfile().images;
                }
                it = list2.iterator();
                j = 0;
                while (it.hasNext()) {
                    j += ((RomImage) it.next()).bytes;
                }
                Screen screen = mainViewModel.getScreen();
                str3 = sessionDiskSnapshot.jobName;
                z3 = sessionProjectionCurrentSessionView$app.preservationReviewPending;
                List checks = mainViewModel.getChecks();
                Access access = mainViewModel.getAccess();
                ServiceReceipt serviceReceipt = mainViewModel.getServiceReceipt();
                boolean activationBusy = mainViewModel.getActivationBusy();
                boolean zBooleanValue = ((Boolean) mainViewModel.activationPolling$delegate.getValue()).booleanValue();
                String str24 = (String) mainViewModel.recoveryDisplay$delegate.getValue();
                boolean zBooleanValue2 = ((Boolean) mainViewModel.accessRecoveryBlocked$delegate.getValue()).booleanValue();
                String strResolve3 = UiTextKt.customer((UiText) mainViewModel.accessRecoveryNotice$delegate.getValue()).resolve(context);
                String strResolve4 = UiTextKt.customer((UiText) mainViewModel.recoverySaveStatus$delegate.getValue()).resolve(context);
                ServiceOffer offer = mainViewModel.getOffer();
                List offers = mainViewModel.getOffers();
                if (!((Boolean) mainViewModel.catalogLoading$delegate.getValue()).booleanValue() || (((Boolean) mainViewModel.offersLoading$delegate.getValue()).booleanValue() && mainViewModel.getOffers().isEmpty() && mainViewModel.getScreen() != Screen.Home)) {
                    r60 = 1;
                } else {
                    r60 = i;
                }
                String strResolve5 = UiTextKt.customer((UiText) mainViewModel.catalogError$delegate.getValue()).resolve(context);
                AppUpdate appUpdate = (AppUpdate) mainViewModel.appUpdate$delegate.getValue();
                z4 = sessionProjectionCurrentSessionView$app.canUpdateApp;
                boolean zBooleanValue3 = ((Boolean) mainViewModel.updateChecking$delegate.getValue()).booleanValue();
                boolean updateDownloading = mainViewModel.getUpdateDownloading();
                boolean running = ApkInstaller.getRunning();
                String strResolve6 = UiTextKt.customer((UiText) mainViewModel.updateStatus$delegate.getValue()).resolve(context);
                UpdateStage updateStage = mainViewModel.getUpdateStage();
                long longValue = mainViewModel.updateDownloadedBytes$delegate.getLongValue();
                boolean canCancelUpdate = mainViewModel.getCanCancelUpdate();
                List list6 = (List) mainViewModel.basicChecks$delegate.getValue();
                long longValue2 = mainViewModel.downloadBytes$delegate.getLongValue();
                boolean checksBusy = mainViewModel.getChecksBusy();
                long longValue3 = mainViewModel.paymentCheckedAt$delegate.getLongValue();
                String strResolve7 = UiTextKt.customer(errorState.get(ErrorSource.Payment)).resolve(context);
                boolean deviceWritesEnabled = mainViewModel.getDeviceWritesEnabled();
                ?? r80 = ((!mainViewModel.getProfile().getKeepLab() || mainViewModel.getProfile().getN6Lab()) && mainViewModel.getProfile().runtime == null && mainViewModel.getProfile().ueLite == null && mainViewModel.getProfile().runtimeReady && mainViewModel.getAssetsJson().getBoolean("deviceWritesEnabled")) ? 1 : i;
                z5 = sessionProjectionCurrentSessionView$app.supported;
                boolean canChangeLanguage = mainViewModel.getCanChangeLanguage();
                String strResolve8 = UiTextKt.customer((UiText) mainViewModel.temporaryRootStatus$delegate.getValue()).resolve(context);
                boolean zBooleanValue4 = ((Boolean) mainViewModel.temporaryRootReady$delegate.getValue()).booleanValue();
                String strResolve9 = UiTextKt.customer((UiText) mainViewModel.photosAiLabelStatus$delegate.getValue()).resolve(context);
                boolean zBooleanValue5 = ((Boolean) mainViewModel.photosAiLabelReady$delegate.getValue()).booleanValue();
                boolean zBooleanValue6 = ((Boolean) mainViewModel.photosAiLabelApplied$delegate.getValue()).booleanValue();
                boolean zBooleanValue7 = ((Boolean) mainViewModel.photosAiLabelInstalled$delegate.getValue()).booleanValue();
                boolean zBooleanValue8 = ((Boolean) mainViewModel.photosAiLabelRootReady$delegate.getValue()).booleanValue();
                String str25 = (String) mainViewModel.photosAiLabelApproval$delegate.getValue();
                boolean z18 = !mainViewModel.getProfile().preparationOnly;
                boolean z19 = sessionProjectionCurrentSessionView$app.canReplace;
                boolean z20 = sessionProjectionCurrentSessionView$app.canRun;
                boolean allOk = mainViewModel.getAllOk();
                boolean busy = mainViewModel.getBusy();
                boolean workerRunning = mainViewModel.getWorkerRunning();
                WorkerObservation workerObservation = jobReconciler.getWorkerObservation();
                String strResolve10 = UiTextKt.customer((UiText) mainViewModel.workerCheckFeedback$delegate.getValue()).resolve(context);
                if (!z2 || z) {
                    r91 = 1;
                } else {
                    r91 = i;
                }
                boolean z21 = sessionProjectionCurrentSessionView$app.interruptedRoot;
                boolean z22 = sessionDiskSnapshot.completedSession;
                boolean z23 = sessionDiskSnapshot.snapshotCleanupAllowed;
                String strResolve11 = UiTextKt.customer((UiText) mainViewModel.bootDiagnosticStatus$delegate.getValue()).resolve(context);
                boolean z24 = sessionDiskSnapshot.bootDiagnosticAttempted;
                boolean z25 = sessionProjectionCurrentSessionView$app.workerAccessRecovery;
                CompletionBoot completionBoot = sessionProjectionCurrentSessionView$app.completionBoot;
                boolean z26 = sessionDiskSnapshot.installCommitted;
                EngineResume engineResume = sessionDiskSnapshot.engineResume;
                boolean z27 = sessionDiskSnapshot.engineCancelVisible;
                boolean z28 = sessionDiskSnapshot.keepDataVerified;
                List list7 = (List) mainViewModel.keepUsers$delegate.getValue();
                String str26 = (String) mainViewModel.keepArt$delegate.getValue();
                String str27 = (String) mainViewModel.keepRecovery$delegate.getValue();
                boolean packageReady = mainViewModel.getPackageReady();
                if (mainViewModel.getReceipt() != null) {
                    r104 = 1;
                } else {
                    r104 = i;
                }
                boolean wipeData3 = mainViewModel.getWipeData();
                boolean zBooleanValue9 = ((Boolean) mainViewModel.wipeAccepted$delegate.getValue()).booleanValue();
                boolean rescueEnabled = mainViewModel.getRescueEnabled();
                boolean z29 = sessionProjectionCurrentSessionView$app.rescueEditable;
                boolean z30 = mainViewModel.simFixDetected;
                boolean simLockConfirmed = mainViewModel.getSimLockConfirmed();
                SimLockState simLockState = (SimLockState) parcelableSnapshotMutableState4.getValue();
                boolean zBooleanValue10 = ((Boolean) mainViewModel.simLockChecking$delegate.getValue()).booleanValue();
                boolean zBooleanValue11 = ((Boolean) mainViewModel.simLockCheckFailed$delegate.getValue()).booleanValue();
                jSONObject = (JSONObject) mainViewModel.simPostboot$delegate.getValue();
                if (jSONObject != null) {
                    String strOptString = jSONObject.optString("simState");
                    strOptString.getClass();
                    str4 = str3;
                    String strOptString2 = jSONObject.optString("network");
                    strOptString2.getClass();
                    z6 = z3;
                    char[] cArr7 = new char[1];
                    cArr7[i] = ',';
                    List listSplit$default7 = StringsKt.split$default(strOptString2, cArr7);
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default7));
                    it2 = listSplit$default7.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(StringsKt.trim((String) it2.next()).toString());
                    }
                    char[] cArr8 = new char[1];
                    cArr8[i] = ',';
                    List listSplit$default8 = StringsKt.split$default(strOptString, cArr8);
                    arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default8));
                    it3 = listSplit$default8.iterator();
                    while (it3.hasNext()) {
                        arrayList2.add(StringsKt.trim((String) it3.next()).toString());
                    }
                    arrayList3 = new ArrayList();
                    size = arrayList2.size();
                    z7 = z4;
                    z8 = z5;
                    i8 = i;
                    i9 = i8;
                    while (i9 < size) {
                        obj = arrayList2.get(i9);
                        i9++;
                        i10 = i8 + 1;
                        if (i8 >= 0) {
                            UnsignedKt.throwIndexOverflow();
                            throw null;
                        }
                        ArrayList arrayList6 = arrayList2;
                        str5 = (String) obj;
                        switch (str5.hashCode()) {
                            case -2053932840:
                                i11 = size;
                                if (str5.equals("PUK_REQUIRED")) {
                                    uiTextText = UiTextKt.text(R.string.sim_card_checking, Integer.valueOf(i10));
                                } else {
                                    uiTextText = UiTextKt.text(R.string.sim_card_locked, Integer.valueOf(i10));
                                }
                                break;
                            case -2044189691:
                                i11 = size;
                                if (str5.equals("LOADED")) {
                                    uiTextText = UiTextKt.text(R.string.sim_card_checking, Integer.valueOf(i10));
                                } else {
                                    str6 = (String) CollectionsKt.getOrNull(i8, arrayList);
                                    if (str6 == null) {
                                        if (StringsKt.isBlank(str6)) {
                                            str6 = null;
                                        }
                                        if (str6 != null) {
                                            uiTextText = UiTextKt.text(R.string.sim_card_ready, Integer.valueOf(i10));
                                        } else {
                                            uiTextText = UiTextKt.text(R.string.sim_card_network, Integer.valueOf(i10), str6);
                                        }
                                    } else {
                                        uiTextText = UiTextKt.text(R.string.sim_card_ready, Integer.valueOf(i10));
                                    }
                                }
                                break;
                            case -1830845986:
                                i11 = size;
                                if (str5.equals("CARD_IO_ERROR")) {
                                    uiTextText = UiTextKt.text(R.string.sim_card_checking, Integer.valueOf(i10));
                                } else {
                                    uiTextText = UiTextKt.text(R.string.sim_card_error, Integer.valueOf(i10));
                                }
                                break;
                            case -1307708837:
                                i11 = size;
                                if (str5.equals("NETWORK_LOCKED")) {
                                    uiTextText = UiTextKt.text(R.string.sim_card_checking, Integer.valueOf(i10));
                                } else {
                                    uiTextText = UiTextKt.text(R.string.sim_card_locked, Integer.valueOf(i10));
                                }
                                break;
                            case 77848963:
                                i11 = size;
                                if (str5.equals("READY")) {
                                    uiTextText = UiTextKt.text(R.string.sim_card_checking, Integer.valueOf(i10));
                                } else {
                                    str6 = (String) CollectionsKt.getOrNull(i8, arrayList);
                                    if (str6 == null) {
                                        if (StringsKt.isBlank(str6)) {
                                            str6 = null;
                                        }
                                        if (str6 != null) {
                                            uiTextText = UiTextKt.text(R.string.sim_card_ready, Integer.valueOf(i10));
                                        } else {
                                            uiTextText = UiTextKt.text(R.string.sim_card_network, Integer.valueOf(i10), str6);
                                        }
                                    } else {
                                        uiTextText = UiTextKt.text(R.string.sim_card_ready, Integer.valueOf(i10));
                                    }
                                }
                                break;
                            case 1599753450:
                                if (str5.equals("CARD_RESTRICTED")) {
                                    i11 = size;
                                    uiTextText = UiTextKt.text(R.string.sim_card_checking, Integer.valueOf(i10));
                                } else {
                                    i11 = size;
                                    uiTextText = UiTextKt.text(R.string.sim_card_error, Integer.valueOf(i10));
                                }
                                break;
                            case 1740073769:
                                if (str5.equals("PIN_REQUIRED")) {
                                    i11 = size;
                                    uiTextText = UiTextKt.text(R.string.sim_card_checking, Integer.valueOf(i10));
                                } else {
                                    i11 = size;
                                    uiTextText = UiTextKt.text(R.string.sim_card_locked, Integer.valueOf(i10));
                                }
                                break;
                            case 1924388665:
                                if (str5.equals("ABSENT")) {
                                    i11 = size;
                                    uiTextText = UiTextKt.text(R.string.sim_card_checking, Integer.valueOf(i10));
                                } else {
                                    i11 = size;
                                    uiTextText = null;
                                }
                                break;
                            default:
                                i11 = size;
                                uiTextText = UiTextKt.text(R.string.sim_card_checking, Integer.valueOf(i10));
                                break;
                        }
                        if (uiTextText != null) {
                            arrayList3.add(uiTextText);
                        }
                        size = i11;
                        i8 = i10;
                        arrayList2 = arrayList6;
                    }
                    it4 = arrayList3.iterator();
                    if (it4.hasNext()) {
                        next = it4.next();
                        while (it4.hasNext()) {
                            next = UiTextKt.text(R.string.sim_card_lines, (UiText) next, (UiText) it4.next());
                        }
                    } else {
                        next = null;
                    }
                    uiText2 = (UiText) next;
                    if (uiText2 == null) {
                        uiText2 = UiTextKt.text(R.string.sim_no_card, new Object[i]);
                    }
                } else {
                    str4 = str3;
                    z6 = z3;
                    z7 = z4;
                    z8 = z5;
                    uiText2 = new UiText(i, (List) null, (String) (0 == true ? 1 : 0), 15);
                }
                String strResolve12 = UiTextKt.customer(uiText2).resolve(context);
                boolean connectionReady = mainViewModel.getConnectionReady();
                if (mainViewModel.getConnectionReady()) {
                    z9 = false;
                } else {
                    int i21 = mainViewModel.bootCount;
                    i7 = mainViewModel.connectedBoot;
                    if (i7 >= 0 || i7 >= i21) {
                        z9 = false;
                    } else {
                        z9 = true;
                    }
                }
                String strResolve13 = UiTextKt.customer((UiText) mainViewModel.connection$delegate.getValue()).resolve(context);
                String strResolve14 = UiTextKt.customer(errorState.get(ErrorSource.Connection)).resolve(context);
                String strResolve15 = UiTextKt.customer(errorState.get(ErrorSource.Permission)).resolve(context);
                ConnectionSetup connectionSetup = (ConnectionSetup) mainViewModel.connectionSetup$delegate.getValue();
                String str28 = (String) mainViewModel.connectionCode$delegate.getValue();
                String str29 = (String) mainViewModel.pairingPortInput$delegate.getValue();
                String connectPortInput = mainViewModel.getConnectPortInput();
                boolean connectionBusy = mainViewModel.getConnectionBusy();
                String strResolve16 = UiTextKt.customer((UiText) mainViewModel.connectionStatus$delegate.getValue()).resolve(context);
                boolean rootProbed = mainViewModel.getRootProbed();
                long j2 = sessionProjectionCurrentSessionView$app.bootWaitSeconds;
                boolean rootBusy = mainViewModel.getRootBusy();
                long longValue4 = mainViewModel.rootSeconds$delegate.getLongValue();
                String strResolve17 = UiTextKt.customer((UiText) mainViewModel.rootStatus$delegate.getValue()).resolve(context);
                List list8 = (List) mainViewModel.rootLines$delegate.getValue();
                float floatValue = mainViewModel.progress$delegate.getFloatValue();
                int intValue = mainViewModel.flashStep$delegate.getIntValue();
                String strResolve18 = UiTextKt.customer(mainViewModel.getStatus()).resolve(context);
                String strResolve19 = UiTextKt.customer((UiText) mainViewModel.progressDetail$delegate.getValue()).resolve(context);
                Float f = (Float) mainViewModel.phaseProgress$delegate.getValue();
                int intValue2 = mainViewModel.imagesDone$delegate.getIntValue();
                List list9 = (List) mainViewModel.phaseRemaining$delegate.getValue();
                Long l = (Long) mainViewModel.totalRemaining$delegate.getValue();
                long longValue5 = mainViewModel.flashElapsed$delegate.getLongValue();
                Integer ueInstallPercent = mainViewModel.getUeInstallPercent();
                DownloadState downloadState = mainViewModel.getDownloadState();
                int intValue3 = mainViewModel.prepStage$delegate.getIntValue();
                long longValue6 = mainViewModel.prepDone$delegate.getLongValue();
                long longValue7 = mainViewModel.prepTotal$delegate.getLongValue();
                long longValue8 = mainViewModel.prepStartedAt$delegate.getLongValue();
                boolean zBooleanValue12 = ((Boolean) mainViewModel.dryRunPassed$delegate.getValue()).booleanValue();
                if (uiText.isEmpty()) {
                    strResolve = "";
                } else if (uiText.resource == 0) {
                    strResolve = context.getString(R.string.error_generic);
                    strResolve.getClass();
                } else {
                    strResolve = UiTextKt.customer(uiText).resolve(context);
                }
                String str30 = strResolve;
                UiText uiTextCustomer = UiTextKt.customer(uiText);
                ErrorKind kind = uiText.getKind();
                current = errorState.getCurrent();
                if (current != null) {
                    errorSource = current.source;
                } else {
                    errorSource = null;
                }
                strResolve2 = uiText.raw;
                if (StringsKt.isBlank(strResolve2)) {
                    strResolve2 = uiText.resolve(context);
                }
                String str31 = strResolve2;
                String strResolve20 = UiTextKt.customer((UiText) mainViewModel.rebootStatus$delegate.getValue()).resolve(context);
                boolean zBooleanValue13 = ((Boolean) mainViewModel.receiptWarning$delegate.getValue()).booleanValue();
                boolean z31 = sessionProjectionCurrentSessionView$app.rebootPending;
                String str32 = (String) mainViewModel.importName$delegate.getValue();
                Long l2 = (Long) mainViewModel.importBytes$delegate.getValue();
                boolean zBooleanValue14 = ((Boolean) mainViewModel.exporting$delegate.getValue()).booleanValue();
                reportResult = (ReportResult) parcelableSnapshotMutableState.getValue();
                if (reportResult != null) {
                    if (Intrinsics.areEqual(reportResult.context, mainViewModel.getReportContext())) {
                        uiText3 = reportResult.message;
                        i2 = 15;
                        r8 = 0;
                        i3 = 0;
                    } else {
                        i2 = 15;
                        r8 = 0;
                        i3 = 0;
                        uiText3 = new UiText(i3, (List) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), i2);
                    }
                    if (uiText3 == null) {
                    }
                    String strResolve21 = UiTextKt.customer(uiText3).resolve(context);
                    reportResult2 = (ReportResult) parcelableSnapshotMutableState.getValue();
                    if (reportResult2 == null && Intrinsics.areEqual(reportResult2.context, mainViewModel.getReportContext()) && reportResult2.failed) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    List list10 = (List) jobReconciler.logs$delegate.getValue();
                    boolean reporting = mainViewModel.getReporting();
                    reportResult3 = (ReportResult) parcelableSnapshotMutableState2.getValue();
                    if (reportResult3 != null) {
                        if (Intrinsics.areEqual(reportResult3.context, mainViewModel.getReportContext())) {
                            uiText4 = reportResult3.message;
                            i4 = 15;
                            r9 = 0;
                            i5 = 0;
                        } else {
                            i4 = 15;
                            r9 = 0;
                            i5 = 0;
                            uiText4 = new UiText(i5, (List) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), i4);
                        }
                        if (uiText4 == null) {
                        }
                        String strResolve22 = UiTextKt.customer(uiText4).resolve(context);
                        String reportCode = mainViewModel.getReportCode();
                        reportResult4 = (ReportResult) parcelableSnapshotMutableState2.getValue();
                        if (reportResult4 == null && Intrinsics.areEqual(reportResult4.context, mainViewModel.getReportContext()) && reportResult4.failed) {
                            r182 = 1;
                        } else {
                            r182 = i5;
                        }
                        boolean zBooleanValue15 = ((Boolean) mainViewModel.reportContactPending$delegate.getValue()).booleanValue();
                        ticket = mainViewModel.getTicket();
                        if (ticket != null) {
                            String str33 = ticket.code;
                            boolean z32 = ticket.support;
                            TicketStatus ticketStatus2 = mainViewModel.getTicketStatus();
                            boolean zBooleanValue16 = ((Boolean) mainViewModel.ticketReplying$delegate.getValue()).booleanValue();
                            String strResolve23 = UiTextKt.customer((UiText) mainViewModel.ticketReplyError$delegate.getValue()).resolve(context);
                            boolean z33 = !Intrinsics.areEqual(ticket.token, StringsKt__StringsJVMKt.repeat(48, "0"));
                            strResolve23.getClass();
                            TicketCardState ticketCardState2 = new TicketCardState();
                            ticketCardState2.code = str33;
                            ticketCardState2.support = z32;
                            ticketCardState2.status = ticketStatus2;
                            ticketCardState2.replying = zBooleanValue16;
                            ticketCardState2.replyError = strResolve23;
                            ticketCardState2.canReply = z33;
                            VarHandle.storeStoreFence();
                            ticketCardState = ticketCardState2;
                        } else {
                            ticketCardState = null;
                        }
                        DebugSessionView liveDebugSession2 = mainViewModel.getLiveDebugSession();
                        liveDebugSession = mainViewModel.getLiveDebugSession();
                        if (liveDebugSession != null || (remoteLabInvite = liveDebugSession.remoteLabInvite) == null) {
                            ticketStatus = mainViewModel.getTicketStatus();
                            if (ticketStatus != null) {
                                remoteLabInvite = ticketStatus.remoteLabInvite;
                            } else {
                                remoteLabInvite = null;
                            }
                        }
                        if (remoteLabInvite != null) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            if (!remoteLabInvite.connected || remoteLabInvite.expiresAtMs <= jCurrentTimeMillis) {
                                remoteLabInvite2 = null;
                            } else {
                                remoteLabInvite2 = remoteLabInvite;
                            }
                        } else {
                            remoteLabInvite2 = null;
                        }
                        keepRefusal = mainViewModel.getKeepRefusal();
                        if (keepRefusal == null) {
                            hidden = null;
                        } else {
                            if (!Intrinsics.areEqual(keepRefusal.first, mainViewModel.getProfile().hash)) {
                                keepRefusal = null;
                            }
                            if (keepRefusal != null) {
                                hidden = (KeepGate.Result.Hidden) keepRefusal.second;
                            } else {
                                hidden = null;
                            }
                        }
                        Pair keepRefusal2 = mainViewModel.getKeepRefusal();
                        if (((UeKernelMismatch) derivedSnapshotState.getValue()) != null) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        UeKernelMismatch ueKernelMismatch = (UeKernelMismatch) derivedSnapshotState.getValue();
                        boolean ueCatalogLive = mainViewModel.getUeCatalogLive();
                        List ueKernelRoots = mainViewModel.getUeKernelRoots();
                        boolean vivoLiveFullRoot = mainViewModel.getVivoLiveFullRoot();
                        boolean zBooleanValue17 = ((Boolean) mainViewModel.keepCleanupDone$delegate.getValue()).booleanValue();
                        ReversibleFlowUi ui = reversibleFlowSession.getUi();
                        boolean z34 = sessionDiskSnapshot.vivoPostFixRetryable;
                        boolean zBooleanValue18 = ((Boolean) mainViewModel.vivoArbConfirmed$delegate.getValue()).booleanValue();
                        boolean vivoSatGpsConfirmed = mainViewModel.getVivoSatGpsConfirmed();
                        VivoStage2PostbootResult vivoStage2PostbootResult = (VivoStage2PostbootResult) mainViewModel.vivoStage2PostbootCheck$delegate.getValue();
                        boolean zBooleanValue19 = ((Boolean) mainViewModel.vivoStage2PostbootChecking$delegate.getValue()).booleanValue();
                        boolean zBooleanValue20 = ((Boolean) mainViewModel.vivoStage2Ea56Missing$delegate.getValue()).booleanValue();
                        String str34 = (String) mainViewModel.vivoRfUserSymptom$delegate.getValue();
                        Set set2 = (Set) mainViewModel.vivoRfOtaB28Models$delegate.getValue();
                        int rfAppliedRev = reversibleFlowSession.getRfAppliedRev();
                        boolean vivoRfAiDiagRunning = mainViewModel.getVivoRfAiDiagRunning();
                        String vivoRfAiDiagId = mainViewModel.getVivoRfAiDiagId();
                        String str35 = (String) mainViewModel.vivoRfAiDiagStatus$delegate.getValue();
                        int iIntValue3 = ((Number) mainViewModel.vivoRfAiDiagRound$delegate.getValue()).intValue();
                        boolean zBooleanValue21 = ((Boolean) mainViewModel.vivoRfVoiceCallConsent$delegate.getValue()).booleanValue();
                        String str36 = (String) mainViewModel.vivoRfAiDiagCategory$delegate.getValue();
                        String str37 = (String) mainViewModel.vivoRfAiDiagSummary$delegate.getValue();
                        boolean zBooleanValue22 = ((Boolean) mainViewModel.vivoRfEscalationRecommended$delegate.getValue()).booleanValue();
                        String strResolve24 = UiTextKt.customer((UiText) mainViewModel.vivoRfAiDiagError$delegate.getValue()).resolve(context);
                        List list11 = (List) mainViewModel.vivoRfLiveLogs$delegate.getValue();
                        List list12 = (List) mainViewModel.vivoRfChatMessages$delegate.getValue();
                        VivoRfPendingUserPrompt vivoRfPendingUserPrompt = (VivoRfPendingUserPrompt) mainViewModel.vivoRfPendingPrompt$delegate.getValue();
                        VivoRfVerifySummary vivoRfVerifySummary = (VivoRfVerifySummary) mainViewModel.vivoRfVerifySummary$delegate.getValue();
                        int iIntValue4 = ((Number) mainViewModel.vivoRfVerifyRemainingSec$delegate.getValue()).intValue();
                        boolean zBooleanValue23 = ((Boolean) mainViewModel.vivoRfQuickRecheckRunning$delegate.getValue()).booleanValue();
                        boolean vivoRfFollowUpBusy = mainViewModel.getVivoRfFollowUpBusy();
                        boolean vivoRfCanFollowUp = mainViewModel.getVivoRfCanFollowUp();
                        int iIntValue5 = ((Number) mainViewModel.vivoRfFollowUpRemaining$delegate.getValue()).intValue();
                        boolean zBooleanValue24 = ((Boolean) mainViewModel.vivoRfTelemetryDegraded$delegate.getValue()).booleanValue();
                        List list13 = (List) mainViewModel.vivoRfUnprovisionedVolteSims$delegate.getValue();
                        VivoRfPostbootResult vivoRfPostbootResult = (VivoRfPostbootResult) mainViewModel.vivoRfPostbootResult$delegate.getValue();
                        if (mainViewModel.getVivoRfPendingRecipe() != null) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        VivoRfHistoryEligibility vivoRfHistoryEligibility = mainViewModel.getVivoRfHistoryEligibility();
                        boolean zBooleanValue25 = ((Boolean) mainViewModel.vivoRfCandidateAvailable$delegate.getValue()).booleanValue();
                        VivoZaloAudioFixResult vivoZaloAudioFixResult = (VivoZaloAudioFixResult) mainViewModel.vivoZaloAudioResult$delegate.getValue();
                        VivoDeviceNoticeFixResult vivoDeviceNoticeFixResult = (VivoDeviceNoticeFixResult) mainViewModel.vivoDeviceNoticeResult$delegate.getValue();
                        String str38 = (String) mainViewModel.vivoDeviceNoticeInitMode$delegate.getValue();
                        ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState = mainViewModel.bootElapsedMillis$delegate;
                        if (!mainViewModel.getProfile().getVivoDeviceNotice() && mainViewModel.getScreen() == Screen.Done && mainViewModel.currentSessionView$app().completionBoot == CompletionBoot.StartingTarget) {
                            long longValue9 = parcelableSnapshotMutableLongState.getLongValue();
                            if (0 > longValue9 || longValue9 >= 65000) {
                                i6 = 0;
                            } else {
                                int longValue10 = (int) ((65999 - parcelableSnapshotMutableLongState.getLongValue()) / 1000);
                                i6 = longValue10 < 1 ? 1 : longValue10;
                            }
                        } else {
                            i6 = 0;
                        }
                        return new WorkflowState(info3, profile, availableProfiles, str20, str21, str22, str23, size2, j, screen, str4, z6, checks, access, serviceReceipt, activationBusy, zBooleanValue, str24, zBooleanValue2, strResolve3, strResolve4, offer, offers, r60, strResolve5, appUpdate, z7, zBooleanValue3, updateDownloading, running, updateStage, longValue, canCancelUpdate, strResolve6, list6, longValue2, checksBusy, longValue3, strResolve7, deviceWritesEnabled, r80, z18, z8, z19, z20, allOk, busy, workerRunning, workerObservation, strResolve10, z25, r91, z21, z22, z23, z26, engineResume, z27, z28, completionBoot, str27, str26, list7, packageReady, r104, wipeData3, zBooleanValue9, rescueEnabled, z29, simLockState, z30, simLockConfirmed, zBooleanValue10, zBooleanValue11, strResolve12, connectionReady, z9, true, connectionSetup, str28, str29, connectPortInput, connectionBusy, strResolve16, strResolve13, strResolve14, strResolve15, rootProbed, j2, rootBusy, longValue4, strResolve17, list8, floatValue, intValue, strResolve18, strResolve19, f, intValue2, list9, l, longValue5, ueInstallPercent, downloadState, intValue3, longValue6, longValue7, longValue8, zBooleanValue12, str30, uiTextCustomer, kind, errorSource, str31, canChangeLanguage, strResolve8, zBooleanValue4, strResolve9, zBooleanValue5, zBooleanValue6, zBooleanValue7, zBooleanValue8, str25, strResolve11, z24, strResolve20, zBooleanValue13, z31, str32, l2, zBooleanValue14, strResolve21, z10, reporting, strResolve22, reportCode, r182, zBooleanValue15, ticketCardState, liveDebugSession2, remoteLabInvite2, list10, hidden, keepRefusal2, z11, ueKernelMismatch, upgradeHint, ueCatalogLive, ueKernelRoots, vivoLiveFullRoot, zBooleanValue17, ui, z34, zBooleanValue18, vivoSatGpsConfirmed, vivoStage2PostbootResult, zBooleanValue19, zBooleanValue20, str34, set2, rfAppliedRev, vivoRfAiDiagRunning, vivoRfAiDiagId, str35, iIntValue3, zBooleanValue21, str36, str37, zBooleanValue22, strResolve24, list11, list12, vivoRfPendingUserPrompt, vivoRfVerifySummary, iIntValue4, zBooleanValue23, vivoRfFollowUpBusy, vivoRfCanFollowUp, iIntValue5, zBooleanValue24, list13, vivoRfPostbootResult, z12, vivoRfHistoryEligibility, zBooleanValue25, vivoZaloAudioFixResult, vivoDeviceNoticeFixResult, str38, i6, mainViewModel.getVivoGnssQuickFixResult(), ((Boolean) mainViewModel.vivoGnssQuickFixRunning$delegate.getValue()).booleanValue(), UiTextKt.customer((UiText) mainViewModel.vivoGnssQuickFixError$delegate.getValue()).resolve(context), reversibleFlowSession.getHasRfOriginRecord(), reversibleFlowSession.getUserRevertedToStock(), ((Boolean) mainViewModel.vivoGnssCardSelected$delegate.getValue()).booleanValue(), (String) mainViewModel.vivoGnssMethod$delegate.getValue(), ((Boolean) mainViewModel.vivoGnssColdReset$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoGnssIsolateCarGps$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoGnssDeepRevert$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoDeepGnssCandidateAvailable$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoDeepGnssStepAdvanceReady$delegate.getValue()).booleanValue());
                    }
                    i4 = 15;
                    r9 = 0;
                    i5 = 0;
                    uiText4 = new UiText(i5, (List) r9, (String) r9, i4);
                    String strResolve25 = UiTextKt.customer(uiText4).resolve(context);
                    String reportCode2 = mainViewModel.getReportCode();
                    reportResult4 = (ReportResult) parcelableSnapshotMutableState2.getValue();
                    if (reportResult4 == null) {
                        r182 = i5;
                    } else {
                        r182 = i5;
                    }
                    boolean zBooleanValue110 = ((Boolean) mainViewModel.reportContactPending$delegate.getValue()).booleanValue();
                    ticket = mainViewModel.getTicket();
                    if (ticket != null) {
                        String str39 = ticket.code;
                        boolean z35 = ticket.support;
                        TicketStatus ticketStatus3 = mainViewModel.getTicketStatus();
                        boolean zBooleanValue111 = ((Boolean) mainViewModel.ticketReplying$delegate.getValue()).booleanValue();
                        String strResolve26 = UiTextKt.customer((UiText) mainViewModel.ticketReplyError$delegate.getValue()).resolve(context);
                        boolean z36 = !Intrinsics.areEqual(ticket.token, StringsKt__StringsJVMKt.repeat(48, "0"));
                        strResolve26.getClass();
                        TicketCardState ticketCardState3 = new TicketCardState();
                        ticketCardState3.code = str39;
                        ticketCardState3.support = z35;
                        ticketCardState3.status = ticketStatus3;
                        ticketCardState3.replying = zBooleanValue111;
                        ticketCardState3.replyError = strResolve26;
                        ticketCardState3.canReply = z36;
                        VarHandle.storeStoreFence();
                        ticketCardState = ticketCardState3;
                    } else {
                        ticketCardState = null;
                    }
                    DebugSessionView liveDebugSession3 = mainViewModel.getLiveDebugSession();
                    liveDebugSession = mainViewModel.getLiveDebugSession();
                    if (liveDebugSession != null) {
                        ticketStatus = mainViewModel.getTicketStatus();
                        if (ticketStatus != null) {
                            remoteLabInvite = ticketStatus.remoteLabInvite;
                        } else {
                            remoteLabInvite = null;
                        }
                    } else {
                        ticketStatus = mainViewModel.getTicketStatus();
                        if (ticketStatus != null) {
                            remoteLabInvite = ticketStatus.remoteLabInvite;
                        } else {
                            remoteLabInvite = null;
                        }
                    }
                    if (remoteLabInvite != null) {
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        if (remoteLabInvite.connected) {
                            remoteLabInvite2 = null;
                        } else {
                            remoteLabInvite2 = null;
                        }
                    } else {
                        remoteLabInvite2 = null;
                    }
                    keepRefusal = mainViewModel.getKeepRefusal();
                    if (keepRefusal == null) {
                        hidden = null;
                    } else {
                        if (!Intrinsics.areEqual(keepRefusal.first, mainViewModel.getProfile().hash)) {
                            keepRefusal = null;
                        }
                        if (keepRefusal != null) {
                            hidden = (KeepGate.Result.Hidden) keepRefusal.second;
                        } else {
                            hidden = null;
                        }
                    }
                    Pair keepRefusal3 = mainViewModel.getKeepRefusal();
                    if (((UeKernelMismatch) derivedSnapshotState.getValue()) != null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    UeKernelMismatch ueKernelMismatch2 = (UeKernelMismatch) derivedSnapshotState.getValue();
                    boolean ueCatalogLive2 = mainViewModel.getUeCatalogLive();
                    List ueKernelRoots2 = mainViewModel.getUeKernelRoots();
                    boolean vivoLiveFullRoot2 = mainViewModel.getVivoLiveFullRoot();
                    boolean zBooleanValue112 = ((Boolean) mainViewModel.keepCleanupDone$delegate.getValue()).booleanValue();
                    ReversibleFlowUi ui2 = reversibleFlowSession.getUi();
                    boolean z37 = sessionDiskSnapshot.vivoPostFixRetryable;
                    boolean zBooleanValue113 = ((Boolean) mainViewModel.vivoArbConfirmed$delegate.getValue()).booleanValue();
                    boolean vivoSatGpsConfirmed2 = mainViewModel.getVivoSatGpsConfirmed();
                    VivoStage2PostbootResult vivoStage2PostbootResult2 = (VivoStage2PostbootResult) mainViewModel.vivoStage2PostbootCheck$delegate.getValue();
                    boolean zBooleanValue114 = ((Boolean) mainViewModel.vivoStage2PostbootChecking$delegate.getValue()).booleanValue();
                    boolean zBooleanValue26 = ((Boolean) mainViewModel.vivoStage2Ea56Missing$delegate.getValue()).booleanValue();
                    String str310 = (String) mainViewModel.vivoRfUserSymptom$delegate.getValue();
                    Set set3 = (Set) mainViewModel.vivoRfOtaB28Models$delegate.getValue();
                    int rfAppliedRev2 = reversibleFlowSession.getRfAppliedRev();
                    boolean vivoRfAiDiagRunning2 = mainViewModel.getVivoRfAiDiagRunning();
                    String vivoRfAiDiagId2 = mainViewModel.getVivoRfAiDiagId();
                    String str311 = (String) mainViewModel.vivoRfAiDiagStatus$delegate.getValue();
                    int iIntValue6 = ((Number) mainViewModel.vivoRfAiDiagRound$delegate.getValue()).intValue();
                    boolean zBooleanValue27 = ((Boolean) mainViewModel.vivoRfVoiceCallConsent$delegate.getValue()).booleanValue();
                    String str312 = (String) mainViewModel.vivoRfAiDiagCategory$delegate.getValue();
                    String str313 = (String) mainViewModel.vivoRfAiDiagSummary$delegate.getValue();
                    boolean zBooleanValue28 = ((Boolean) mainViewModel.vivoRfEscalationRecommended$delegate.getValue()).booleanValue();
                    String strResolve27 = UiTextKt.customer((UiText) mainViewModel.vivoRfAiDiagError$delegate.getValue()).resolve(context);
                    List list14 = (List) mainViewModel.vivoRfLiveLogs$delegate.getValue();
                    List list15 = (List) mainViewModel.vivoRfChatMessages$delegate.getValue();
                    VivoRfPendingUserPrompt vivoRfPendingUserPrompt2 = (VivoRfPendingUserPrompt) mainViewModel.vivoRfPendingPrompt$delegate.getValue();
                    VivoRfVerifySummary vivoRfVerifySummary2 = (VivoRfVerifySummary) mainViewModel.vivoRfVerifySummary$delegate.getValue();
                    int iIntValue7 = ((Number) mainViewModel.vivoRfVerifyRemainingSec$delegate.getValue()).intValue();
                    boolean zBooleanValue29 = ((Boolean) mainViewModel.vivoRfQuickRecheckRunning$delegate.getValue()).booleanValue();
                    boolean vivoRfFollowUpBusy2 = mainViewModel.getVivoRfFollowUpBusy();
                    boolean vivoRfCanFollowUp2 = mainViewModel.getVivoRfCanFollowUp();
                    int iIntValue8 = ((Number) mainViewModel.vivoRfFollowUpRemaining$delegate.getValue()).intValue();
                    boolean zBooleanValue210 = ((Boolean) mainViewModel.vivoRfTelemetryDegraded$delegate.getValue()).booleanValue();
                    List list16 = (List) mainViewModel.vivoRfUnprovisionedVolteSims$delegate.getValue();
                    VivoRfPostbootResult vivoRfPostbootResult2 = (VivoRfPostbootResult) mainViewModel.vivoRfPostbootResult$delegate.getValue();
                    if (mainViewModel.getVivoRfPendingRecipe() != null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    VivoRfHistoryEligibility vivoRfHistoryEligibility2 = mainViewModel.getVivoRfHistoryEligibility();
                    boolean zBooleanValue211 = ((Boolean) mainViewModel.vivoRfCandidateAvailable$delegate.getValue()).booleanValue();
                    VivoZaloAudioFixResult vivoZaloAudioFixResult2 = (VivoZaloAudioFixResult) mainViewModel.vivoZaloAudioResult$delegate.getValue();
                    VivoDeviceNoticeFixResult vivoDeviceNoticeFixResult2 = (VivoDeviceNoticeFixResult) mainViewModel.vivoDeviceNoticeResult$delegate.getValue();
                    String str314 = (String) mainViewModel.vivoDeviceNoticeInitMode$delegate.getValue();
                    ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState2 = mainViewModel.bootElapsedMillis$delegate;
                    if (!mainViewModel.getProfile().getVivoDeviceNotice()) {
                        i6 = 0;
                    } else {
                        i6 = 0;
                    }
                    return new WorkflowState(info3, profile, availableProfiles, str20, str21, str22, str23, size2, j, screen, str4, z6, checks, access, serviceReceipt, activationBusy, zBooleanValue, str24, zBooleanValue2, strResolve3, strResolve4, offer, offers, r60, strResolve5, appUpdate, z7, zBooleanValue3, updateDownloading, running, updateStage, longValue, canCancelUpdate, strResolve6, list6, longValue2, checksBusy, longValue3, strResolve7, deviceWritesEnabled, r80, z18, z8, z19, z20, allOk, busy, workerRunning, workerObservation, strResolve10, z25, r91, z21, z22, z23, z26, engineResume, z27, z28, completionBoot, str27, str26, list7, packageReady, r104, wipeData3, zBooleanValue9, rescueEnabled, z29, simLockState, z30, simLockConfirmed, zBooleanValue10, zBooleanValue11, strResolve12, connectionReady, z9, true, connectionSetup, str28, str29, connectPortInput, connectionBusy, strResolve16, strResolve13, strResolve14, strResolve15, rootProbed, j2, rootBusy, longValue4, strResolve17, list8, floatValue, intValue, strResolve18, strResolve19, f, intValue2, list9, l, longValue5, ueInstallPercent, downloadState, intValue3, longValue6, longValue7, longValue8, zBooleanValue12, str30, uiTextCustomer, kind, errorSource, str31, canChangeLanguage, strResolve8, zBooleanValue4, strResolve9, zBooleanValue5, zBooleanValue6, zBooleanValue7, zBooleanValue8, str25, strResolve11, z24, strResolve20, zBooleanValue13, z31, str32, l2, zBooleanValue14, strResolve21, z10, reporting, strResolve25, reportCode2, r182, zBooleanValue110, ticketCardState, liveDebugSession3, remoteLabInvite2, list10, hidden, keepRefusal3, z11, ueKernelMismatch2, upgradeHint, ueCatalogLive2, ueKernelRoots2, vivoLiveFullRoot2, zBooleanValue112, ui2, z37, zBooleanValue113, vivoSatGpsConfirmed2, vivoStage2PostbootResult2, zBooleanValue114, zBooleanValue26, str310, set3, rfAppliedRev2, vivoRfAiDiagRunning2, vivoRfAiDiagId2, str311, iIntValue6, zBooleanValue27, str312, str313, zBooleanValue28, strResolve27, list14, list15, vivoRfPendingUserPrompt2, vivoRfVerifySummary2, iIntValue7, zBooleanValue29, vivoRfFollowUpBusy2, vivoRfCanFollowUp2, iIntValue8, zBooleanValue210, list16, vivoRfPostbootResult2, z12, vivoRfHistoryEligibility2, zBooleanValue211, vivoZaloAudioFixResult2, vivoDeviceNoticeFixResult2, str314, i6, mainViewModel.getVivoGnssQuickFixResult(), ((Boolean) mainViewModel.vivoGnssQuickFixRunning$delegate.getValue()).booleanValue(), UiTextKt.customer((UiText) mainViewModel.vivoGnssQuickFixError$delegate.getValue()).resolve(context), reversibleFlowSession.getHasRfOriginRecord(), reversibleFlowSession.getUserRevertedToStock(), ((Boolean) mainViewModel.vivoGnssCardSelected$delegate.getValue()).booleanValue(), (String) mainViewModel.vivoGnssMethod$delegate.getValue(), ((Boolean) mainViewModel.vivoGnssColdReset$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoGnssIsolateCarGps$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoGnssDeepRevert$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoDeepGnssCandidateAvailable$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoDeepGnssStepAdvanceReady$delegate.getValue()).booleanValue());
                }
                i2 = 15;
                r8 = 0;
                i3 = 0;
                uiText3 = new UiText(i3, (List) r8, (String) r8, i2);
                String strResolve28 = UiTextKt.customer(uiText3).resolve(context);
                reportResult2 = (ReportResult) parcelableSnapshotMutableState.getValue();
                if (reportResult2 == null) {
                    z10 = false;
                } else {
                    z10 = false;
                }
                List list17 = (List) jobReconciler.logs$delegate.getValue();
                boolean reporting2 = mainViewModel.getReporting();
                reportResult3 = (ReportResult) parcelableSnapshotMutableState2.getValue();
                if (reportResult3 != null) {
                    if (Intrinsics.areEqual(reportResult3.context, mainViewModel.getReportContext())) {
                        uiText4 = reportResult3.message;
                        i4 = 15;
                        r9 = 0;
                        i5 = 0;
                    } else {
                        i4 = 15;
                        r9 = 0;
                        i5 = 0;
                        uiText4 = new UiText(i5, (List) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), i4);
                    }
                    if (uiText4 == null) {
                    }
                    String strResolve29 = UiTextKt.customer(uiText4).resolve(context);
                    String reportCode3 = mainViewModel.getReportCode();
                    reportResult4 = (ReportResult) parcelableSnapshotMutableState2.getValue();
                    if (reportResult4 == null) {
                        r182 = i5;
                    } else {
                        r182 = i5;
                    }
                    boolean zBooleanValue115 = ((Boolean) mainViewModel.reportContactPending$delegate.getValue()).booleanValue();
                    ticket = mainViewModel.getTicket();
                    if (ticket != null) {
                        String str315 = ticket.code;
                        boolean z38 = ticket.support;
                        TicketStatus ticketStatus4 = mainViewModel.getTicketStatus();
                        boolean zBooleanValue116 = ((Boolean) mainViewModel.ticketReplying$delegate.getValue()).booleanValue();
                        String strResolve210 = UiTextKt.customer((UiText) mainViewModel.ticketReplyError$delegate.getValue()).resolve(context);
                        boolean z39 = !Intrinsics.areEqual(ticket.token, StringsKt__StringsJVMKt.repeat(48, "0"));
                        strResolve210.getClass();
                        TicketCardState ticketCardState4 = new TicketCardState();
                        ticketCardState4.code = str315;
                        ticketCardState4.support = z38;
                        ticketCardState4.status = ticketStatus4;
                        ticketCardState4.replying = zBooleanValue116;
                        ticketCardState4.replyError = strResolve210;
                        ticketCardState4.canReply = z39;
                        VarHandle.storeStoreFence();
                        ticketCardState = ticketCardState4;
                    } else {
                        ticketCardState = null;
                    }
                    DebugSessionView liveDebugSession4 = mainViewModel.getLiveDebugSession();
                    liveDebugSession = mainViewModel.getLiveDebugSession();
                    if (liveDebugSession != null) {
                        ticketStatus = mainViewModel.getTicketStatus();
                        if (ticketStatus != null) {
                            remoteLabInvite = ticketStatus.remoteLabInvite;
                        } else {
                            remoteLabInvite = null;
                        }
                    } else {
                        ticketStatus = mainViewModel.getTicketStatus();
                        if (ticketStatus != null) {
                            remoteLabInvite = ticketStatus.remoteLabInvite;
                        } else {
                            remoteLabInvite = null;
                        }
                    }
                    if (remoteLabInvite != null) {
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        if (remoteLabInvite.connected) {
                            remoteLabInvite2 = null;
                        } else {
                            remoteLabInvite2 = null;
                        }
                    } else {
                        remoteLabInvite2 = null;
                    }
                    keepRefusal = mainViewModel.getKeepRefusal();
                    if (keepRefusal == null) {
                        hidden = null;
                    } else {
                        if (!Intrinsics.areEqual(keepRefusal.first, mainViewModel.getProfile().hash)) {
                            keepRefusal = null;
                        }
                        if (keepRefusal != null) {
                            hidden = (KeepGate.Result.Hidden) keepRefusal.second;
                        } else {
                            hidden = null;
                        }
                    }
                    Pair keepRefusal4 = mainViewModel.getKeepRefusal();
                    if (((UeKernelMismatch) derivedSnapshotState.getValue()) != null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    UeKernelMismatch ueKernelMismatch3 = (UeKernelMismatch) derivedSnapshotState.getValue();
                    boolean ueCatalogLive3 = mainViewModel.getUeCatalogLive();
                    List ueKernelRoots3 = mainViewModel.getUeKernelRoots();
                    boolean vivoLiveFullRoot3 = mainViewModel.getVivoLiveFullRoot();
                    boolean zBooleanValue117 = ((Boolean) mainViewModel.keepCleanupDone$delegate.getValue()).booleanValue();
                    ReversibleFlowUi ui3 = reversibleFlowSession.getUi();
                    boolean z310 = sessionDiskSnapshot.vivoPostFixRetryable;
                    boolean zBooleanValue118 = ((Boolean) mainViewModel.vivoArbConfirmed$delegate.getValue()).booleanValue();
                    boolean vivoSatGpsConfirmed3 = mainViewModel.getVivoSatGpsConfirmed();
                    VivoStage2PostbootResult vivoStage2PostbootResult3 = (VivoStage2PostbootResult) mainViewModel.vivoStage2PostbootCheck$delegate.getValue();
                    boolean zBooleanValue119 = ((Boolean) mainViewModel.vivoStage2PostbootChecking$delegate.getValue()).booleanValue();
                    boolean zBooleanValue212 = ((Boolean) mainViewModel.vivoStage2Ea56Missing$delegate.getValue()).booleanValue();
                    String str316 = (String) mainViewModel.vivoRfUserSymptom$delegate.getValue();
                    Set set4 = (Set) mainViewModel.vivoRfOtaB28Models$delegate.getValue();
                    int rfAppliedRev3 = reversibleFlowSession.getRfAppliedRev();
                    boolean vivoRfAiDiagRunning3 = mainViewModel.getVivoRfAiDiagRunning();
                    String vivoRfAiDiagId3 = mainViewModel.getVivoRfAiDiagId();
                    String str317 = (String) mainViewModel.vivoRfAiDiagStatus$delegate.getValue();
                    int iIntValue9 = ((Number) mainViewModel.vivoRfAiDiagRound$delegate.getValue()).intValue();
                    boolean zBooleanValue213 = ((Boolean) mainViewModel.vivoRfVoiceCallConsent$delegate.getValue()).booleanValue();
                    String str318 = (String) mainViewModel.vivoRfAiDiagCategory$delegate.getValue();
                    String str319 = (String) mainViewModel.vivoRfAiDiagSummary$delegate.getValue();
                    boolean zBooleanValue214 = ((Boolean) mainViewModel.vivoRfEscalationRecommended$delegate.getValue()).booleanValue();
                    String strResolve211 = UiTextKt.customer((UiText) mainViewModel.vivoRfAiDiagError$delegate.getValue()).resolve(context);
                    List list18 = (List) mainViewModel.vivoRfLiveLogs$delegate.getValue();
                    List list19 = (List) mainViewModel.vivoRfChatMessages$delegate.getValue();
                    VivoRfPendingUserPrompt vivoRfPendingUserPrompt3 = (VivoRfPendingUserPrompt) mainViewModel.vivoRfPendingPrompt$delegate.getValue();
                    VivoRfVerifySummary vivoRfVerifySummary3 = (VivoRfVerifySummary) mainViewModel.vivoRfVerifySummary$delegate.getValue();
                    int iIntValue10 = ((Number) mainViewModel.vivoRfVerifyRemainingSec$delegate.getValue()).intValue();
                    boolean zBooleanValue215 = ((Boolean) mainViewModel.vivoRfQuickRecheckRunning$delegate.getValue()).booleanValue();
                    boolean vivoRfFollowUpBusy3 = mainViewModel.getVivoRfFollowUpBusy();
                    boolean vivoRfCanFollowUp3 = mainViewModel.getVivoRfCanFollowUp();
                    int iIntValue11 = ((Number) mainViewModel.vivoRfFollowUpRemaining$delegate.getValue()).intValue();
                    boolean zBooleanValue216 = ((Boolean) mainViewModel.vivoRfTelemetryDegraded$delegate.getValue()).booleanValue();
                    List list110 = (List) mainViewModel.vivoRfUnprovisionedVolteSims$delegate.getValue();
                    VivoRfPostbootResult vivoRfPostbootResult3 = (VivoRfPostbootResult) mainViewModel.vivoRfPostbootResult$delegate.getValue();
                    if (mainViewModel.getVivoRfPendingRecipe() != null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    VivoRfHistoryEligibility vivoRfHistoryEligibility3 = mainViewModel.getVivoRfHistoryEligibility();
                    boolean zBooleanValue217 = ((Boolean) mainViewModel.vivoRfCandidateAvailable$delegate.getValue()).booleanValue();
                    VivoZaloAudioFixResult vivoZaloAudioFixResult3 = (VivoZaloAudioFixResult) mainViewModel.vivoZaloAudioResult$delegate.getValue();
                    VivoDeviceNoticeFixResult vivoDeviceNoticeFixResult3 = (VivoDeviceNoticeFixResult) mainViewModel.vivoDeviceNoticeResult$delegate.getValue();
                    String str3110 = (String) mainViewModel.vivoDeviceNoticeInitMode$delegate.getValue();
                    ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState3 = mainViewModel.bootElapsedMillis$delegate;
                    if (!mainViewModel.getProfile().getVivoDeviceNotice()) {
                        i6 = 0;
                    } else {
                        i6 = 0;
                    }
                    return new WorkflowState(info3, profile, availableProfiles, str20, str21, str22, str23, size2, j, screen, str4, z6, checks, access, serviceReceipt, activationBusy, zBooleanValue, str24, zBooleanValue2, strResolve3, strResolve4, offer, offers, r60, strResolve5, appUpdate, z7, zBooleanValue3, updateDownloading, running, updateStage, longValue, canCancelUpdate, strResolve6, list6, longValue2, checksBusy, longValue3, strResolve7, deviceWritesEnabled, r80, z18, z8, z19, z20, allOk, busy, workerRunning, workerObservation, strResolve10, z25, r91, z21, z22, z23, z26, engineResume, z27, z28, completionBoot, str27, str26, list7, packageReady, r104, wipeData3, zBooleanValue9, rescueEnabled, z29, simLockState, z30, simLockConfirmed, zBooleanValue10, zBooleanValue11, strResolve12, connectionReady, z9, true, connectionSetup, str28, str29, connectPortInput, connectionBusy, strResolve16, strResolve13, strResolve14, strResolve15, rootProbed, j2, rootBusy, longValue4, strResolve17, list8, floatValue, intValue, strResolve18, strResolve19, f, intValue2, list9, l, longValue5, ueInstallPercent, downloadState, intValue3, longValue6, longValue7, longValue8, zBooleanValue12, str30, uiTextCustomer, kind, errorSource, str31, canChangeLanguage, strResolve8, zBooleanValue4, strResolve9, zBooleanValue5, zBooleanValue6, zBooleanValue7, zBooleanValue8, str25, strResolve11, z24, strResolve20, zBooleanValue13, z31, str32, l2, zBooleanValue14, strResolve28, z10, reporting2, strResolve29, reportCode3, r182, zBooleanValue115, ticketCardState, liveDebugSession4, remoteLabInvite2, list17, hidden, keepRefusal4, z11, ueKernelMismatch3, upgradeHint, ueCatalogLive3, ueKernelRoots3, vivoLiveFullRoot3, zBooleanValue117, ui3, z310, zBooleanValue118, vivoSatGpsConfirmed3, vivoStage2PostbootResult3, zBooleanValue119, zBooleanValue212, str316, set4, rfAppliedRev3, vivoRfAiDiagRunning3, vivoRfAiDiagId3, str317, iIntValue9, zBooleanValue213, str318, str319, zBooleanValue214, strResolve211, list18, list19, vivoRfPendingUserPrompt3, vivoRfVerifySummary3, iIntValue10, zBooleanValue215, vivoRfFollowUpBusy3, vivoRfCanFollowUp3, iIntValue11, zBooleanValue216, list110, vivoRfPostbootResult3, z12, vivoRfHistoryEligibility3, zBooleanValue217, vivoZaloAudioFixResult3, vivoDeviceNoticeFixResult3, str3110, i6, mainViewModel.getVivoGnssQuickFixResult(), ((Boolean) mainViewModel.vivoGnssQuickFixRunning$delegate.getValue()).booleanValue(), UiTextKt.customer((UiText) mainViewModel.vivoGnssQuickFixError$delegate.getValue()).resolve(context), reversibleFlowSession.getHasRfOriginRecord(), reversibleFlowSession.getUserRevertedToStock(), ((Boolean) mainViewModel.vivoGnssCardSelected$delegate.getValue()).booleanValue(), (String) mainViewModel.vivoGnssMethod$delegate.getValue(), ((Boolean) mainViewModel.vivoGnssColdReset$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoGnssIsolateCarGps$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoGnssDeepRevert$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoDeepGnssCandidateAvailable$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoDeepGnssStepAdvanceReady$delegate.getValue()).booleanValue());
                }
                i4 = 15;
                r9 = 0;
                i5 = 0;
                uiText4 = new UiText(i5, (List) r9, (String) r9, i4);
                String strResolve212 = UiTextKt.customer(uiText4).resolve(context);
                String reportCode4 = mainViewModel.getReportCode();
                reportResult4 = (ReportResult) parcelableSnapshotMutableState2.getValue();
                if (reportResult4 == null) {
                    r182 = i5;
                } else {
                    r182 = i5;
                }
                boolean zBooleanValue1110 = ((Boolean) mainViewModel.reportContactPending$delegate.getValue()).booleanValue();
                ticket = mainViewModel.getTicket();
                if (ticket != null) {
                    String str3111 = ticket.code;
                    boolean z311 = ticket.support;
                    TicketStatus ticketStatus5 = mainViewModel.getTicketStatus();
                    boolean zBooleanValue1111 = ((Boolean) mainViewModel.ticketReplying$delegate.getValue()).booleanValue();
                    String strResolve213 = UiTextKt.customer((UiText) mainViewModel.ticketReplyError$delegate.getValue()).resolve(context);
                    boolean z312 = !Intrinsics.areEqual(ticket.token, StringsKt__StringsJVMKt.repeat(48, "0"));
                    strResolve213.getClass();
                    TicketCardState ticketCardState5 = new TicketCardState();
                    ticketCardState5.code = str3111;
                    ticketCardState5.support = z311;
                    ticketCardState5.status = ticketStatus5;
                    ticketCardState5.replying = zBooleanValue1111;
                    ticketCardState5.replyError = strResolve213;
                    ticketCardState5.canReply = z312;
                    VarHandle.storeStoreFence();
                    ticketCardState = ticketCardState5;
                } else {
                    ticketCardState = null;
                }
                DebugSessionView liveDebugSession5 = mainViewModel.getLiveDebugSession();
                liveDebugSession = mainViewModel.getLiveDebugSession();
                if (liveDebugSession != null) {
                    ticketStatus = mainViewModel.getTicketStatus();
                    if (ticketStatus != null) {
                        remoteLabInvite = ticketStatus.remoteLabInvite;
                    } else {
                        remoteLabInvite = null;
                    }
                } else {
                    ticketStatus = mainViewModel.getTicketStatus();
                    if (ticketStatus != null) {
                        remoteLabInvite = ticketStatus.remoteLabInvite;
                    } else {
                        remoteLabInvite = null;
                    }
                }
                if (remoteLabInvite != null) {
                    long jCurrentTimeMillis4 = System.currentTimeMillis();
                    if (remoteLabInvite.connected) {
                        remoteLabInvite2 = null;
                    } else {
                        remoteLabInvite2 = null;
                    }
                } else {
                    remoteLabInvite2 = null;
                }
                keepRefusal = mainViewModel.getKeepRefusal();
                if (keepRefusal == null) {
                    hidden = null;
                } else {
                    if (!Intrinsics.areEqual(keepRefusal.first, mainViewModel.getProfile().hash)) {
                        keepRefusal = null;
                    }
                    if (keepRefusal != null) {
                        hidden = (KeepGate.Result.Hidden) keepRefusal.second;
                    } else {
                        hidden = null;
                    }
                }
                Pair keepRefusal5 = mainViewModel.getKeepRefusal();
                if (((UeKernelMismatch) derivedSnapshotState.getValue()) != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                UeKernelMismatch ueKernelMismatch4 = (UeKernelMismatch) derivedSnapshotState.getValue();
                boolean ueCatalogLive4 = mainViewModel.getUeCatalogLive();
                List ueKernelRoots4 = mainViewModel.getUeKernelRoots();
                boolean vivoLiveFullRoot4 = mainViewModel.getVivoLiveFullRoot();
                boolean zBooleanValue1112 = ((Boolean) mainViewModel.keepCleanupDone$delegate.getValue()).booleanValue();
                ReversibleFlowUi ui4 = reversibleFlowSession.getUi();
                boolean z313 = sessionDiskSnapshot.vivoPostFixRetryable;
                boolean zBooleanValue1113 = ((Boolean) mainViewModel.vivoArbConfirmed$delegate.getValue()).booleanValue();
                boolean vivoSatGpsConfirmed4 = mainViewModel.getVivoSatGpsConfirmed();
                VivoStage2PostbootResult vivoStage2PostbootResult4 = (VivoStage2PostbootResult) mainViewModel.vivoStage2PostbootCheck$delegate.getValue();
                boolean zBooleanValue1114 = ((Boolean) mainViewModel.vivoStage2PostbootChecking$delegate.getValue()).booleanValue();
                boolean zBooleanValue218 = ((Boolean) mainViewModel.vivoStage2Ea56Missing$delegate.getValue()).booleanValue();
                String str3112 = (String) mainViewModel.vivoRfUserSymptom$delegate.getValue();
                Set set5 = (Set) mainViewModel.vivoRfOtaB28Models$delegate.getValue();
                int rfAppliedRev4 = reversibleFlowSession.getRfAppliedRev();
                boolean vivoRfAiDiagRunning4 = mainViewModel.getVivoRfAiDiagRunning();
                String vivoRfAiDiagId4 = mainViewModel.getVivoRfAiDiagId();
                String str3113 = (String) mainViewModel.vivoRfAiDiagStatus$delegate.getValue();
                int iIntValue12 = ((Number) mainViewModel.vivoRfAiDiagRound$delegate.getValue()).intValue();
                boolean zBooleanValue219 = ((Boolean) mainViewModel.vivoRfVoiceCallConsent$delegate.getValue()).booleanValue();
                String str3114 = (String) mainViewModel.vivoRfAiDiagCategory$delegate.getValue();
                String str3115 = (String) mainViewModel.vivoRfAiDiagSummary$delegate.getValue();
                boolean zBooleanValue2110 = ((Boolean) mainViewModel.vivoRfEscalationRecommended$delegate.getValue()).booleanValue();
                String strResolve214 = UiTextKt.customer((UiText) mainViewModel.vivoRfAiDiagError$delegate.getValue()).resolve(context);
                List list111 = (List) mainViewModel.vivoRfLiveLogs$delegate.getValue();
                List list112 = (List) mainViewModel.vivoRfChatMessages$delegate.getValue();
                VivoRfPendingUserPrompt vivoRfPendingUserPrompt4 = (VivoRfPendingUserPrompt) mainViewModel.vivoRfPendingPrompt$delegate.getValue();
                VivoRfVerifySummary vivoRfVerifySummary4 = (VivoRfVerifySummary) mainViewModel.vivoRfVerifySummary$delegate.getValue();
                int iIntValue13 = ((Number) mainViewModel.vivoRfVerifyRemainingSec$delegate.getValue()).intValue();
                boolean zBooleanValue2111 = ((Boolean) mainViewModel.vivoRfQuickRecheckRunning$delegate.getValue()).booleanValue();
                boolean vivoRfFollowUpBusy4 = mainViewModel.getVivoRfFollowUpBusy();
                boolean vivoRfCanFollowUp4 = mainViewModel.getVivoRfCanFollowUp();
                int iIntValue14 = ((Number) mainViewModel.vivoRfFollowUpRemaining$delegate.getValue()).intValue();
                boolean zBooleanValue2112 = ((Boolean) mainViewModel.vivoRfTelemetryDegraded$delegate.getValue()).booleanValue();
                List list113 = (List) mainViewModel.vivoRfUnprovisionedVolteSims$delegate.getValue();
                VivoRfPostbootResult vivoRfPostbootResult4 = (VivoRfPostbootResult) mainViewModel.vivoRfPostbootResult$delegate.getValue();
                if (mainViewModel.getVivoRfPendingRecipe() != null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                VivoRfHistoryEligibility vivoRfHistoryEligibility4 = mainViewModel.getVivoRfHistoryEligibility();
                boolean zBooleanValue2113 = ((Boolean) mainViewModel.vivoRfCandidateAvailable$delegate.getValue()).booleanValue();
                VivoZaloAudioFixResult vivoZaloAudioFixResult4 = (VivoZaloAudioFixResult) mainViewModel.vivoZaloAudioResult$delegate.getValue();
                VivoDeviceNoticeFixResult vivoDeviceNoticeFixResult4 = (VivoDeviceNoticeFixResult) mainViewModel.vivoDeviceNoticeResult$delegate.getValue();
                String str3116 = (String) mainViewModel.vivoDeviceNoticeInitMode$delegate.getValue();
                ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState4 = mainViewModel.bootElapsedMillis$delegate;
                if (!mainViewModel.getProfile().getVivoDeviceNotice()) {
                    i6 = 0;
                } else {
                    i6 = 0;
                }
                return new WorkflowState(info3, profile, availableProfiles, str20, str21, str22, str23, size2, j, screen, str4, z6, checks, access, serviceReceipt, activationBusy, zBooleanValue, str24, zBooleanValue2, strResolve3, strResolve4, offer, offers, r60, strResolve5, appUpdate, z7, zBooleanValue3, updateDownloading, running, updateStage, longValue, canCancelUpdate, strResolve6, list6, longValue2, checksBusy, longValue3, strResolve7, deviceWritesEnabled, r80, z18, z8, z19, z20, allOk, busy, workerRunning, workerObservation, strResolve10, z25, r91, z21, z22, z23, z26, engineResume, z27, z28, completionBoot, str27, str26, list7, packageReady, r104, wipeData3, zBooleanValue9, rescueEnabled, z29, simLockState, z30, simLockConfirmed, zBooleanValue10, zBooleanValue11, strResolve12, connectionReady, z9, true, connectionSetup, str28, str29, connectPortInput, connectionBusy, strResolve16, strResolve13, strResolve14, strResolve15, rootProbed, j2, rootBusy, longValue4, strResolve17, list8, floatValue, intValue, strResolve18, strResolve19, f, intValue2, list9, l, longValue5, ueInstallPercent, downloadState, intValue3, longValue6, longValue7, longValue8, zBooleanValue12, str30, uiTextCustomer, kind, errorSource, str31, canChangeLanguage, strResolve8, zBooleanValue4, strResolve9, zBooleanValue5, zBooleanValue6, zBooleanValue7, zBooleanValue8, str25, strResolve11, z24, strResolve20, zBooleanValue13, z31, str32, l2, zBooleanValue14, strResolve28, z10, reporting2, strResolve212, reportCode4, r182, zBooleanValue1110, ticketCardState, liveDebugSession5, remoteLabInvite2, list17, hidden, keepRefusal5, z11, ueKernelMismatch4, upgradeHint, ueCatalogLive4, ueKernelRoots4, vivoLiveFullRoot4, zBooleanValue1112, ui4, z313, zBooleanValue1113, vivoSatGpsConfirmed4, vivoStage2PostbootResult4, zBooleanValue1114, zBooleanValue218, str3112, set5, rfAppliedRev4, vivoRfAiDiagRunning4, vivoRfAiDiagId4, str3113, iIntValue12, zBooleanValue219, str3114, str3115, zBooleanValue2110, strResolve214, list111, list112, vivoRfPendingUserPrompt4, vivoRfVerifySummary4, iIntValue13, zBooleanValue2111, vivoRfFollowUpBusy4, vivoRfCanFollowUp4, iIntValue14, zBooleanValue2112, list113, vivoRfPostbootResult4, z12, vivoRfHistoryEligibility4, zBooleanValue2113, vivoZaloAudioFixResult4, vivoDeviceNoticeFixResult4, str3116, i6, mainViewModel.getVivoGnssQuickFixResult(), ((Boolean) mainViewModel.vivoGnssQuickFixRunning$delegate.getValue()).booleanValue(), UiTextKt.customer((UiText) mainViewModel.vivoGnssQuickFixError$delegate.getValue()).resolve(context), reversibleFlowSession.getHasRfOriginRecord(), reversibleFlowSession.getUserRevertedToStock(), ((Boolean) mainViewModel.vivoGnssCardSelected$delegate.getValue()).booleanValue(), (String) mainViewModel.vivoGnssMethod$delegate.getValue(), ((Boolean) mainViewModel.vivoGnssColdReset$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoGnssIsolateCarGps$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoGnssDeepRevert$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoDeepGnssCandidateAvailable$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoDeepGnssStepAdvanceReady$delegate.getValue()).booleanValue());
            }
            i = 0;
            if (mainViewModel.getUeCatalogLive()) {
                parcelableSnapshotMutableState = parcelableSnapshotMutableState3;
                z = z14;
                z2 = z15;
                upgradeHint = null;
            } else {
                parcelableSnapshotMutableState = parcelableSnapshotMutableState3;
                z = z14;
                z2 = z15;
                upgradeHint = null;
            }
            DeviceInfo info4 = mainViewModel.getInfo();
            RomProfile profile2 = mainViewModel.getProfile();
            List availableProfiles2 = mainViewModel.getAvailableProfiles();
            receipt = mainViewModel.getReceipt();
            if (receipt != null) {
                str = mainViewModel.getInfo().version;
            } else {
                str = mainViewModel.getInfo().version;
            }
            String str210 = str;
            if (mainViewModel.getProfile().copiesDevice) {
                receipt2 = mainViewModel.getReceipt();
                if (receipt2 != null) {
                    str2 = mainViewModel.getInfo().version;
                } else {
                    str2 = mainViewModel.getInfo().version;
                }
            } else {
                receipt2 = mainViewModel.getReceipt();
                if (receipt2 != null) {
                    str2 = mainViewModel.getInfo().version;
                } else {
                    str2 = mainViewModel.getInfo().version;
                }
            }
            String str211 = str2;
            String str212 = sessionProjectionCurrentSessionView$app.sourceSlot;
            String str213 = sessionProjectionCurrentSessionView$app.targetSlot;
            receipt3 = mainViewModel.getReceipt();
            if (receipt3 != null) {
                list = mainViewModel.getProfile().images;
            } else {
                list = mainViewModel.getProfile().images;
            }
            int size3 = list.size();
            receipt4 = mainViewModel.getReceipt();
            if (receipt4 != null) {
                list2 = mainViewModel.getProfile().images;
            } else {
                list2 = mainViewModel.getProfile().images;
            }
            it = list2.iterator();
            j = 0;
            while (it.hasNext()) {
                j += ((RomImage) it.next()).bytes;
            }
            Screen screen2 = mainViewModel.getScreen();
            str3 = sessionDiskSnapshot.jobName;
            z3 = sessionProjectionCurrentSessionView$app.preservationReviewPending;
            List checks2 = mainViewModel.getChecks();
            Access access2 = mainViewModel.getAccess();
            ServiceReceipt serviceReceipt2 = mainViewModel.getServiceReceipt();
            boolean activationBusy2 = mainViewModel.getActivationBusy();
            boolean zBooleanValue30 = ((Boolean) mainViewModel.activationPolling$delegate.getValue()).booleanValue();
            String str214 = (String) mainViewModel.recoveryDisplay$delegate.getValue();
            boolean zBooleanValue31 = ((Boolean) mainViewModel.accessRecoveryBlocked$delegate.getValue()).booleanValue();
            String strResolve30 = UiTextKt.customer((UiText) mainViewModel.accessRecoveryNotice$delegate.getValue()).resolve(context);
            String strResolve31 = UiTextKt.customer((UiText) mainViewModel.recoverySaveStatus$delegate.getValue()).resolve(context);
            ServiceOffer offer2 = mainViewModel.getOffer();
            List offers2 = mainViewModel.getOffers();
            if (((Boolean) mainViewModel.catalogLoading$delegate.getValue()).booleanValue()) {
                r60 = 1;
            } else {
                r60 = 1;
            }
            String strResolve32 = UiTextKt.customer((UiText) mainViewModel.catalogError$delegate.getValue()).resolve(context);
            AppUpdate appUpdate2 = (AppUpdate) mainViewModel.appUpdate$delegate.getValue();
            z4 = sessionProjectionCurrentSessionView$app.canUpdateApp;
            boolean zBooleanValue32 = ((Boolean) mainViewModel.updateChecking$delegate.getValue()).booleanValue();
            boolean updateDownloading2 = mainViewModel.getUpdateDownloading();
            boolean running2 = ApkInstaller.getRunning();
            String strResolve33 = UiTextKt.customer((UiText) mainViewModel.updateStatus$delegate.getValue()).resolve(context);
            UpdateStage updateStage2 = mainViewModel.getUpdateStage();
            long longValue11 = mainViewModel.updateDownloadedBytes$delegate.getLongValue();
            boolean canCancelUpdate2 = mainViewModel.getCanCancelUpdate();
            List list20 = (List) mainViewModel.basicChecks$delegate.getValue();
            long longValue12 = mainViewModel.downloadBytes$delegate.getLongValue();
            boolean checksBusy2 = mainViewModel.getChecksBusy();
            long longValue13 = mainViewModel.paymentCheckedAt$delegate.getLongValue();
            String strResolve34 = UiTextKt.customer(errorState.get(ErrorSource.Payment)).resolve(context);
            boolean deviceWritesEnabled2 = mainViewModel.getDeviceWritesEnabled();
            if (mainViewModel.getProfile().getKeepLab()) {
            }
            z5 = sessionProjectionCurrentSessionView$app.supported;
            boolean canChangeLanguage2 = mainViewModel.getCanChangeLanguage();
            String strResolve35 = UiTextKt.customer((UiText) mainViewModel.temporaryRootStatus$delegate.getValue()).resolve(context);
            boolean zBooleanValue33 = ((Boolean) mainViewModel.temporaryRootReady$delegate.getValue()).booleanValue();
            String strResolve36 = UiTextKt.customer((UiText) mainViewModel.photosAiLabelStatus$delegate.getValue()).resolve(context);
            boolean zBooleanValue34 = ((Boolean) mainViewModel.photosAiLabelReady$delegate.getValue()).booleanValue();
            boolean zBooleanValue35 = ((Boolean) mainViewModel.photosAiLabelApplied$delegate.getValue()).booleanValue();
            boolean zBooleanValue36 = ((Boolean) mainViewModel.photosAiLabelInstalled$delegate.getValue()).booleanValue();
            boolean zBooleanValue37 = ((Boolean) mainViewModel.photosAiLabelRootReady$delegate.getValue()).booleanValue();
            String str215 = (String) mainViewModel.photosAiLabelApproval$delegate.getValue();
            boolean z110 = !mainViewModel.getProfile().preparationOnly;
            boolean z111 = sessionProjectionCurrentSessionView$app.canReplace;
            boolean z210 = sessionProjectionCurrentSessionView$app.canRun;
            boolean allOk2 = mainViewModel.getAllOk();
            boolean busy2 = mainViewModel.getBusy();
            boolean workerRunning2 = mainViewModel.getWorkerRunning();
            WorkerObservation workerObservation2 = jobReconciler.getWorkerObservation();
            String strResolve110 = UiTextKt.customer((UiText) mainViewModel.workerCheckFeedback$delegate.getValue()).resolve(context);
            if (z2) {
                r91 = 1;
            } else {
                r91 = 1;
            }
            boolean z211 = sessionProjectionCurrentSessionView$app.interruptedRoot;
            boolean z212 = sessionDiskSnapshot.completedSession;
            boolean z213 = sessionDiskSnapshot.snapshotCleanupAllowed;
            String strResolve111 = UiTextKt.customer((UiText) mainViewModel.bootDiagnosticStatus$delegate.getValue()).resolve(context);
            boolean z214 = sessionDiskSnapshot.bootDiagnosticAttempted;
            boolean z215 = sessionProjectionCurrentSessionView$app.workerAccessRecovery;
            CompletionBoot completionBoot2 = sessionProjectionCurrentSessionView$app.completionBoot;
            boolean z216 = sessionDiskSnapshot.installCommitted;
            EngineResume engineResume2 = sessionDiskSnapshot.engineResume;
            boolean z217 = sessionDiskSnapshot.engineCancelVisible;
            boolean z218 = sessionDiskSnapshot.keepDataVerified;
            List list21 = (List) mainViewModel.keepUsers$delegate.getValue();
            String str216 = (String) mainViewModel.keepArt$delegate.getValue();
            String str217 = (String) mainViewModel.keepRecovery$delegate.getValue();
            boolean packageReady2 = mainViewModel.getPackageReady();
            if (mainViewModel.getReceipt() != null) {
                r104 = 1;
            } else {
                r104 = i;
            }
            boolean wipeData4 = mainViewModel.getWipeData();
            boolean zBooleanValue38 = ((Boolean) mainViewModel.wipeAccepted$delegate.getValue()).booleanValue();
            boolean rescueEnabled2 = mainViewModel.getRescueEnabled();
            boolean z219 = sessionProjectionCurrentSessionView$app.rescueEditable;
            boolean z314 = mainViewModel.simFixDetected;
            boolean simLockConfirmed2 = mainViewModel.getSimLockConfirmed();
            SimLockState simLockState2 = (SimLockState) parcelableSnapshotMutableState4.getValue();
            boolean zBooleanValue120 = ((Boolean) mainViewModel.simLockChecking$delegate.getValue()).booleanValue();
            boolean zBooleanValue121 = ((Boolean) mainViewModel.simLockCheckFailed$delegate.getValue()).booleanValue();
            jSONObject = (JSONObject) mainViewModel.simPostboot$delegate.getValue();
            if (jSONObject != null) {
                String strOptString3 = jSONObject.optString("simState");
                strOptString3.getClass();
                str4 = str3;
                String strOptString4 = jSONObject.optString("network");
                strOptString4.getClass();
                z6 = z3;
                char[] cArr9 = new char[1];
                cArr9[i] = ',';
                List listSplit$default9 = StringsKt.split$default(strOptString4, cArr9);
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default9));
                it2 = listSplit$default9.iterator();
                while (it2.hasNext()) {
                    arrayList.add(StringsKt.trim((String) it2.next()).toString());
                }
                char[] cArr10 = new char[1];
                cArr10[i] = ',';
                List listSplit$default10 = StringsKt.split$default(strOptString3, cArr10);
                arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default10));
                it3 = listSplit$default10.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(StringsKt.trim((String) it3.next()).toString());
                }
                arrayList3 = new ArrayList();
                size = arrayList2.size();
                z7 = z4;
                z8 = z5;
                i8 = i;
                i9 = i8;
                while (i9 < size) {
                    obj = arrayList2.get(i9);
                    i9++;
                    i10 = i8 + 1;
                    if (i8 >= 0) {
                        UnsignedKt.throwIndexOverflow();
                        throw null;
                    }
                    ArrayList arrayList7 = arrayList2;
                    str5 = (String) obj;
                    switch (str5.hashCode()) {
                        case -2053932840:
                            i11 = size;
                            if (str5.equals("PUK_REQUIRED")) {
                                uiTextText = UiTextKt.text(R.string.sim_card_locked, Integer.valueOf(i10));
                            } else {
                                uiTextText = UiTextKt.text(R.string.sim_card_checking, Integer.valueOf(i10));
                            }
                            break;
                        case -2044189691:
                            i11 = size;
                            if (str5.equals("LOADED")) {
                                str6 = (String) CollectionsKt.getOrNull(i8, arrayList);
                                if (str6 == null) {
                                    if (StringsKt.isBlank(str6)) {
                                        str6 = null;
                                    }
                                    if (str6 != null) {
                                        uiTextText = UiTextKt.text(R.string.sim_card_ready, Integer.valueOf(i10));
                                    } else {
                                        uiTextText = UiTextKt.text(R.string.sim_card_network, Integer.valueOf(i10), str6);
                                    }
                                } else {
                                    uiTextText = UiTextKt.text(R.string.sim_card_ready, Integer.valueOf(i10));
                                }
                            } else {
                                uiTextText = UiTextKt.text(R.string.sim_card_checking, Integer.valueOf(i10));
                            }
                            break;
                        case -1830845986:
                            i11 = size;
                            if (str5.equals("CARD_IO_ERROR")) {
                                uiTextText = UiTextKt.text(R.string.sim_card_error, Integer.valueOf(i10));
                            } else {
                                uiTextText = UiTextKt.text(R.string.sim_card_checking, Integer.valueOf(i10));
                            }
                            break;
                        case -1307708837:
                            i11 = size;
                            if (str5.equals("NETWORK_LOCKED")) {
                                uiTextText = UiTextKt.text(R.string.sim_card_locked, Integer.valueOf(i10));
                            } else {
                                uiTextText = UiTextKt.text(R.string.sim_card_checking, Integer.valueOf(i10));
                            }
                            break;
                        case 77848963:
                            i11 = size;
                            if (str5.equals("READY")) {
                                str6 = (String) CollectionsKt.getOrNull(i8, arrayList);
                                if (str6 == null) {
                                    if (StringsKt.isBlank(str6)) {
                                        str6 = null;
                                    }
                                    if (str6 != null) {
                                        uiTextText = UiTextKt.text(R.string.sim_card_ready, Integer.valueOf(i10));
                                    } else {
                                        uiTextText = UiTextKt.text(R.string.sim_card_network, Integer.valueOf(i10), str6);
                                    }
                                } else {
                                    uiTextText = UiTextKt.text(R.string.sim_card_ready, Integer.valueOf(i10));
                                }
                            } else {
                                uiTextText = UiTextKt.text(R.string.sim_card_checking, Integer.valueOf(i10));
                            }
                            break;
                        case 1599753450:
                            if (str5.equals("CARD_RESTRICTED")) {
                                i11 = size;
                                uiTextText = UiTextKt.text(R.string.sim_card_error, Integer.valueOf(i10));
                            } else {
                                i11 = size;
                                uiTextText = UiTextKt.text(R.string.sim_card_checking, Integer.valueOf(i10));
                            }
                            break;
                        case 1740073769:
                            if (str5.equals("PIN_REQUIRED")) {
                                i11 = size;
                                uiTextText = UiTextKt.text(R.string.sim_card_locked, Integer.valueOf(i10));
                            } else {
                                i11 = size;
                                uiTextText = UiTextKt.text(R.string.sim_card_checking, Integer.valueOf(i10));
                            }
                            break;
                        case 1924388665:
                            if (str5.equals("ABSENT")) {
                                i11 = size;
                                uiTextText = null;
                            } else {
                                i11 = size;
                                uiTextText = UiTextKt.text(R.string.sim_card_checking, Integer.valueOf(i10));
                            }
                            break;
                        default:
                            i11 = size;
                            uiTextText = UiTextKt.text(R.string.sim_card_checking, Integer.valueOf(i10));
                            break;
                    }
                    if (uiTextText != null) {
                        arrayList3.add(uiTextText);
                    }
                    size = i11;
                    i8 = i10;
                    arrayList2 = arrayList7;
                }
                it4 = arrayList3.iterator();
                if (it4.hasNext()) {
                    next = null;
                } else {
                    next = it4.next();
                    while (it4.hasNext()) {
                        next = UiTextKt.text(R.string.sim_card_lines, (UiText) next, (UiText) it4.next());
                    }
                }
                uiText2 = (UiText) next;
                if (uiText2 == null) {
                    uiText2 = UiTextKt.text(R.string.sim_no_card, new Object[i]);
                }
            } else {
                str4 = str3;
                z6 = z3;
                z7 = z4;
                z8 = z5;
                uiText2 = new UiText(i, (List) null, (String) (0 == true ? 1 : 0), 15);
            }
            String strResolve112 = UiTextKt.customer(uiText2).resolve(context);
            boolean connectionReady2 = mainViewModel.getConnectionReady();
            if (mainViewModel.getConnectionReady()) {
                int i22 = mainViewModel.bootCount;
                i7 = mainViewModel.connectedBoot;
                if (i7 >= 0) {
                    z9 = false;
                } else {
                    z9 = false;
                }
            } else {
                z9 = false;
            }
            String strResolve113 = UiTextKt.customer((UiText) mainViewModel.connection$delegate.getValue()).resolve(context);
            String strResolve114 = UiTextKt.customer(errorState.get(ErrorSource.Connection)).resolve(context);
            String strResolve115 = UiTextKt.customer(errorState.get(ErrorSource.Permission)).resolve(context);
            ConnectionSetup connectionSetup2 = (ConnectionSetup) mainViewModel.connectionSetup$delegate.getValue();
            String str218 = (String) mainViewModel.connectionCode$delegate.getValue();
            String str219 = (String) mainViewModel.pairingPortInput$delegate.getValue();
            String connectPortInput2 = mainViewModel.getConnectPortInput();
            boolean connectionBusy2 = mainViewModel.getConnectionBusy();
            String strResolve116 = UiTextKt.customer((UiText) mainViewModel.connectionStatus$delegate.getValue()).resolve(context);
            boolean rootProbed2 = mainViewModel.getRootProbed();
            long j3 = sessionProjectionCurrentSessionView$app.bootWaitSeconds;
            boolean rootBusy2 = mainViewModel.getRootBusy();
            long longValue14 = mainViewModel.rootSeconds$delegate.getLongValue();
            String strResolve117 = UiTextKt.customer((UiText) mainViewModel.rootStatus$delegate.getValue()).resolve(context);
            List list22 = (List) mainViewModel.rootLines$delegate.getValue();
            float floatValue2 = mainViewModel.progress$delegate.getFloatValue();
            int intValue4 = mainViewModel.flashStep$delegate.getIntValue();
            String strResolve118 = UiTextKt.customer(mainViewModel.getStatus()).resolve(context);
            String strResolve119 = UiTextKt.customer((UiText) mainViewModel.progressDetail$delegate.getValue()).resolve(context);
            Float f2 = (Float) mainViewModel.phaseProgress$delegate.getValue();
            int intValue5 = mainViewModel.imagesDone$delegate.getIntValue();
            List list23 = (List) mainViewModel.phaseRemaining$delegate.getValue();
            Long l3 = (Long) mainViewModel.totalRemaining$delegate.getValue();
            long longValue15 = mainViewModel.flashElapsed$delegate.getLongValue();
            Integer ueInstallPercent2 = mainViewModel.getUeInstallPercent();
            DownloadState downloadState2 = mainViewModel.getDownloadState();
            int intValue6 = mainViewModel.prepStage$delegate.getIntValue();
            long longValue16 = mainViewModel.prepDone$delegate.getLongValue();
            long longValue17 = mainViewModel.prepTotal$delegate.getLongValue();
            long longValue18 = mainViewModel.prepStartedAt$delegate.getLongValue();
            boolean zBooleanValue122 = ((Boolean) mainViewModel.dryRunPassed$delegate.getValue()).booleanValue();
            if (uiText.isEmpty()) {
                strResolve = "";
            } else if (uiText.resource == 0) {
                strResolve = context.getString(R.string.error_generic);
                strResolve.getClass();
            } else {
                strResolve = UiTextKt.customer(uiText).resolve(context);
            }
            String str320 = strResolve;
            UiText uiTextCustomer2 = UiTextKt.customer(uiText);
            ErrorKind kind2 = uiText.getKind();
            current = errorState.getCurrent();
            if (current != null) {
                errorSource = current.source;
            } else {
                errorSource = null;
            }
            strResolve2 = uiText.raw;
            if (StringsKt.isBlank(strResolve2)) {
                strResolve2 = uiText.resolve(context);
            }
            String str321 = strResolve2;
            String strResolve215 = UiTextKt.customer((UiText) mainViewModel.rebootStatus$delegate.getValue()).resolve(context);
            boolean zBooleanValue123 = ((Boolean) mainViewModel.receiptWarning$delegate.getValue()).booleanValue();
            boolean z315 = sessionProjectionCurrentSessionView$app.rebootPending;
            String str322 = (String) mainViewModel.importName$delegate.getValue();
            Long l4 = (Long) mainViewModel.importBytes$delegate.getValue();
            boolean zBooleanValue124 = ((Boolean) mainViewModel.exporting$delegate.getValue()).booleanValue();
            reportResult = (ReportResult) parcelableSnapshotMutableState.getValue();
            if (reportResult != null) {
                if (Intrinsics.areEqual(reportResult.context, mainViewModel.getReportContext())) {
                    uiText3 = reportResult.message;
                    i2 = 15;
                    r8 = 0;
                    i3 = 0;
                } else {
                    i2 = 15;
                    r8 = 0;
                    i3 = 0;
                    uiText3 = new UiText(i3, (List) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), i2);
                }
                if (uiText3 == null) {
                }
                String strResolve216 = UiTextKt.customer(uiText3).resolve(context);
                reportResult2 = (ReportResult) parcelableSnapshotMutableState.getValue();
                if (reportResult2 == null) {
                    z10 = false;
                } else {
                    z10 = false;
                }
                List list114 = (List) jobReconciler.logs$delegate.getValue();
                boolean reporting3 = mainViewModel.getReporting();
                reportResult3 = (ReportResult) parcelableSnapshotMutableState2.getValue();
                if (reportResult3 != null) {
                    if (Intrinsics.areEqual(reportResult3.context, mainViewModel.getReportContext())) {
                        uiText4 = reportResult3.message;
                        i4 = 15;
                        r9 = 0;
                        i5 = 0;
                    } else {
                        i4 = 15;
                        r9 = 0;
                        i5 = 0;
                        uiText4 = new UiText(i5, (List) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), i4);
                    }
                    if (uiText4 == null) {
                    }
                    String strResolve217 = UiTextKt.customer(uiText4).resolve(context);
                    String reportCode5 = mainViewModel.getReportCode();
                    reportResult4 = (ReportResult) parcelableSnapshotMutableState2.getValue();
                    if (reportResult4 == null) {
                        r182 = i5;
                    } else {
                        r182 = i5;
                    }
                    boolean zBooleanValue1115 = ((Boolean) mainViewModel.reportContactPending$delegate.getValue()).booleanValue();
                    ticket = mainViewModel.getTicket();
                    if (ticket != null) {
                        String str3117 = ticket.code;
                        boolean z316 = ticket.support;
                        TicketStatus ticketStatus6 = mainViewModel.getTicketStatus();
                        boolean zBooleanValue1116 = ((Boolean) mainViewModel.ticketReplying$delegate.getValue()).booleanValue();
                        String strResolve218 = UiTextKt.customer((UiText) mainViewModel.ticketReplyError$delegate.getValue()).resolve(context);
                        boolean z317 = !Intrinsics.areEqual(ticket.token, StringsKt__StringsJVMKt.repeat(48, "0"));
                        strResolve218.getClass();
                        TicketCardState ticketCardState6 = new TicketCardState();
                        ticketCardState6.code = str3117;
                        ticketCardState6.support = z316;
                        ticketCardState6.status = ticketStatus6;
                        ticketCardState6.replying = zBooleanValue1116;
                        ticketCardState6.replyError = strResolve218;
                        ticketCardState6.canReply = z317;
                        VarHandle.storeStoreFence();
                        ticketCardState = ticketCardState6;
                    } else {
                        ticketCardState = null;
                    }
                    DebugSessionView liveDebugSession6 = mainViewModel.getLiveDebugSession();
                    liveDebugSession = mainViewModel.getLiveDebugSession();
                    if (liveDebugSession != null) {
                        ticketStatus = mainViewModel.getTicketStatus();
                        if (ticketStatus != null) {
                            remoteLabInvite = ticketStatus.remoteLabInvite;
                        } else {
                            remoteLabInvite = null;
                        }
                    } else {
                        ticketStatus = mainViewModel.getTicketStatus();
                        if (ticketStatus != null) {
                            remoteLabInvite = ticketStatus.remoteLabInvite;
                        } else {
                            remoteLabInvite = null;
                        }
                    }
                    if (remoteLabInvite != null) {
                        long jCurrentTimeMillis5 = System.currentTimeMillis();
                        if (remoteLabInvite.connected) {
                            remoteLabInvite2 = null;
                        } else {
                            remoteLabInvite2 = null;
                        }
                    } else {
                        remoteLabInvite2 = null;
                    }
                    keepRefusal = mainViewModel.getKeepRefusal();
                    if (keepRefusal == null) {
                        hidden = null;
                    } else {
                        if (!Intrinsics.areEqual(keepRefusal.first, mainViewModel.getProfile().hash)) {
                            keepRefusal = null;
                        }
                        if (keepRefusal != null) {
                            hidden = (KeepGate.Result.Hidden) keepRefusal.second;
                        } else {
                            hidden = null;
                        }
                    }
                    Pair keepRefusal6 = mainViewModel.getKeepRefusal();
                    if (((UeKernelMismatch) derivedSnapshotState.getValue()) != null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    UeKernelMismatch ueKernelMismatch5 = (UeKernelMismatch) derivedSnapshotState.getValue();
                    boolean ueCatalogLive5 = mainViewModel.getUeCatalogLive();
                    List ueKernelRoots5 = mainViewModel.getUeKernelRoots();
                    boolean vivoLiveFullRoot5 = mainViewModel.getVivoLiveFullRoot();
                    boolean zBooleanValue1117 = ((Boolean) mainViewModel.keepCleanupDone$delegate.getValue()).booleanValue();
                    ReversibleFlowUi ui5 = reversibleFlowSession.getUi();
                    boolean z318 = sessionDiskSnapshot.vivoPostFixRetryable;
                    boolean zBooleanValue1118 = ((Boolean) mainViewModel.vivoArbConfirmed$delegate.getValue()).booleanValue();
                    boolean vivoSatGpsConfirmed5 = mainViewModel.getVivoSatGpsConfirmed();
                    VivoStage2PostbootResult vivoStage2PostbootResult5 = (VivoStage2PostbootResult) mainViewModel.vivoStage2PostbootCheck$delegate.getValue();
                    boolean zBooleanValue1119 = ((Boolean) mainViewModel.vivoStage2PostbootChecking$delegate.getValue()).booleanValue();
                    boolean zBooleanValue2114 = ((Boolean) mainViewModel.vivoStage2Ea56Missing$delegate.getValue()).booleanValue();
                    String str3118 = (String) mainViewModel.vivoRfUserSymptom$delegate.getValue();
                    Set set6 = (Set) mainViewModel.vivoRfOtaB28Models$delegate.getValue();
                    int rfAppliedRev5 = reversibleFlowSession.getRfAppliedRev();
                    boolean vivoRfAiDiagRunning5 = mainViewModel.getVivoRfAiDiagRunning();
                    String vivoRfAiDiagId5 = mainViewModel.getVivoRfAiDiagId();
                    String str3119 = (String) mainViewModel.vivoRfAiDiagStatus$delegate.getValue();
                    int iIntValue15 = ((Number) mainViewModel.vivoRfAiDiagRound$delegate.getValue()).intValue();
                    boolean zBooleanValue2115 = ((Boolean) mainViewModel.vivoRfVoiceCallConsent$delegate.getValue()).booleanValue();
                    String str31110 = (String) mainViewModel.vivoRfAiDiagCategory$delegate.getValue();
                    String str31111 = (String) mainViewModel.vivoRfAiDiagSummary$delegate.getValue();
                    boolean zBooleanValue2116 = ((Boolean) mainViewModel.vivoRfEscalationRecommended$delegate.getValue()).booleanValue();
                    String strResolve219 = UiTextKt.customer((UiText) mainViewModel.vivoRfAiDiagError$delegate.getValue()).resolve(context);
                    List list115 = (List) mainViewModel.vivoRfLiveLogs$delegate.getValue();
                    List list116 = (List) mainViewModel.vivoRfChatMessages$delegate.getValue();
                    VivoRfPendingUserPrompt vivoRfPendingUserPrompt5 = (VivoRfPendingUserPrompt) mainViewModel.vivoRfPendingPrompt$delegate.getValue();
                    VivoRfVerifySummary vivoRfVerifySummary5 = (VivoRfVerifySummary) mainViewModel.vivoRfVerifySummary$delegate.getValue();
                    int iIntValue16 = ((Number) mainViewModel.vivoRfVerifyRemainingSec$delegate.getValue()).intValue();
                    boolean zBooleanValue2117 = ((Boolean) mainViewModel.vivoRfQuickRecheckRunning$delegate.getValue()).booleanValue();
                    boolean vivoRfFollowUpBusy5 = mainViewModel.getVivoRfFollowUpBusy();
                    boolean vivoRfCanFollowUp5 = mainViewModel.getVivoRfCanFollowUp();
                    int iIntValue17 = ((Number) mainViewModel.vivoRfFollowUpRemaining$delegate.getValue()).intValue();
                    boolean zBooleanValue2118 = ((Boolean) mainViewModel.vivoRfTelemetryDegraded$delegate.getValue()).booleanValue();
                    List list117 = (List) mainViewModel.vivoRfUnprovisionedVolteSims$delegate.getValue();
                    VivoRfPostbootResult vivoRfPostbootResult5 = (VivoRfPostbootResult) mainViewModel.vivoRfPostbootResult$delegate.getValue();
                    if (mainViewModel.getVivoRfPendingRecipe() != null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    VivoRfHistoryEligibility vivoRfHistoryEligibility5 = mainViewModel.getVivoRfHistoryEligibility();
                    boolean zBooleanValue2119 = ((Boolean) mainViewModel.vivoRfCandidateAvailable$delegate.getValue()).booleanValue();
                    VivoZaloAudioFixResult vivoZaloAudioFixResult5 = (VivoZaloAudioFixResult) mainViewModel.vivoZaloAudioResult$delegate.getValue();
                    VivoDeviceNoticeFixResult vivoDeviceNoticeFixResult5 = (VivoDeviceNoticeFixResult) mainViewModel.vivoDeviceNoticeResult$delegate.getValue();
                    String str31112 = (String) mainViewModel.vivoDeviceNoticeInitMode$delegate.getValue();
                    ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState5 = mainViewModel.bootElapsedMillis$delegate;
                    if (!mainViewModel.getProfile().getVivoDeviceNotice()) {
                        i6 = 0;
                    } else {
                        i6 = 0;
                    }
                    return new WorkflowState(info4, profile2, availableProfiles2, str210, str211, str212, str213, size3, j, screen2, str4, z6, checks2, access2, serviceReceipt2, activationBusy2, zBooleanValue30, str214, zBooleanValue31, strResolve30, strResolve31, offer2, offers2, r60, strResolve32, appUpdate2, z7, zBooleanValue32, updateDownloading2, running2, updateStage2, longValue11, canCancelUpdate2, strResolve33, list20, longValue12, checksBusy2, longValue13, strResolve34, deviceWritesEnabled2, r80, z110, z8, z111, z210, allOk2, busy2, workerRunning2, workerObservation2, strResolve110, z215, r91, z211, z212, z213, z216, engineResume2, z217, z218, completionBoot2, str217, str216, list21, packageReady2, r104, wipeData4, zBooleanValue38, rescueEnabled2, z219, simLockState2, z314, simLockConfirmed2, zBooleanValue120, zBooleanValue121, strResolve112, connectionReady2, z9, true, connectionSetup2, str218, str219, connectPortInput2, connectionBusy2, strResolve116, strResolve113, strResolve114, strResolve115, rootProbed2, j3, rootBusy2, longValue14, strResolve117, list22, floatValue2, intValue4, strResolve118, strResolve119, f2, intValue5, list23, l3, longValue15, ueInstallPercent2, downloadState2, intValue6, longValue16, longValue17, longValue18, zBooleanValue122, str320, uiTextCustomer2, kind2, errorSource, str321, canChangeLanguage2, strResolve35, zBooleanValue33, strResolve36, zBooleanValue34, zBooleanValue35, zBooleanValue36, zBooleanValue37, str215, strResolve111, z214, strResolve215, zBooleanValue123, z315, str322, l4, zBooleanValue124, strResolve216, z10, reporting3, strResolve217, reportCode5, r182, zBooleanValue1115, ticketCardState, liveDebugSession6, remoteLabInvite2, list114, hidden, keepRefusal6, z11, ueKernelMismatch5, upgradeHint, ueCatalogLive5, ueKernelRoots5, vivoLiveFullRoot5, zBooleanValue1117, ui5, z318, zBooleanValue1118, vivoSatGpsConfirmed5, vivoStage2PostbootResult5, zBooleanValue1119, zBooleanValue2114, str3118, set6, rfAppliedRev5, vivoRfAiDiagRunning5, vivoRfAiDiagId5, str3119, iIntValue15, zBooleanValue2115, str31110, str31111, zBooleanValue2116, strResolve219, list115, list116, vivoRfPendingUserPrompt5, vivoRfVerifySummary5, iIntValue16, zBooleanValue2117, vivoRfFollowUpBusy5, vivoRfCanFollowUp5, iIntValue17, zBooleanValue2118, list117, vivoRfPostbootResult5, z12, vivoRfHistoryEligibility5, zBooleanValue2119, vivoZaloAudioFixResult5, vivoDeviceNoticeFixResult5, str31112, i6, mainViewModel.getVivoGnssQuickFixResult(), ((Boolean) mainViewModel.vivoGnssQuickFixRunning$delegate.getValue()).booleanValue(), UiTextKt.customer((UiText) mainViewModel.vivoGnssQuickFixError$delegate.getValue()).resolve(context), reversibleFlowSession.getHasRfOriginRecord(), reversibleFlowSession.getUserRevertedToStock(), ((Boolean) mainViewModel.vivoGnssCardSelected$delegate.getValue()).booleanValue(), (String) mainViewModel.vivoGnssMethod$delegate.getValue(), ((Boolean) mainViewModel.vivoGnssColdReset$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoGnssIsolateCarGps$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoGnssDeepRevert$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoDeepGnssCandidateAvailable$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoDeepGnssStepAdvanceReady$delegate.getValue()).booleanValue());
                }
                i4 = 15;
                r9 = 0;
                i5 = 0;
                uiText4 = new UiText(i5, (List) r9, (String) r9, i4);
                String strResolve2110 = UiTextKt.customer(uiText4).resolve(context);
                String reportCode6 = mainViewModel.getReportCode();
                reportResult4 = (ReportResult) parcelableSnapshotMutableState2.getValue();
                if (reportResult4 == null) {
                    r182 = i5;
                } else {
                    r182 = i5;
                }
                boolean zBooleanValue11110 = ((Boolean) mainViewModel.reportContactPending$delegate.getValue()).booleanValue();
                ticket = mainViewModel.getTicket();
                if (ticket != null) {
                    String str31113 = ticket.code;
                    boolean z319 = ticket.support;
                    TicketStatus ticketStatus7 = mainViewModel.getTicketStatus();
                    boolean zBooleanValue11111 = ((Boolean) mainViewModel.ticketReplying$delegate.getValue()).booleanValue();
                    String strResolve2111 = UiTextKt.customer((UiText) mainViewModel.ticketReplyError$delegate.getValue()).resolve(context);
                    boolean z3110 = !Intrinsics.areEqual(ticket.token, StringsKt__StringsJVMKt.repeat(48, "0"));
                    strResolve2111.getClass();
                    TicketCardState ticketCardState7 = new TicketCardState();
                    ticketCardState7.code = str31113;
                    ticketCardState7.support = z319;
                    ticketCardState7.status = ticketStatus7;
                    ticketCardState7.replying = zBooleanValue11111;
                    ticketCardState7.replyError = strResolve2111;
                    ticketCardState7.canReply = z3110;
                    VarHandle.storeStoreFence();
                    ticketCardState = ticketCardState7;
                } else {
                    ticketCardState = null;
                }
                DebugSessionView liveDebugSession7 = mainViewModel.getLiveDebugSession();
                liveDebugSession = mainViewModel.getLiveDebugSession();
                if (liveDebugSession != null) {
                    ticketStatus = mainViewModel.getTicketStatus();
                    if (ticketStatus != null) {
                        remoteLabInvite = ticketStatus.remoteLabInvite;
                    } else {
                        remoteLabInvite = null;
                    }
                } else {
                    ticketStatus = mainViewModel.getTicketStatus();
                    if (ticketStatus != null) {
                        remoteLabInvite = ticketStatus.remoteLabInvite;
                    } else {
                        remoteLabInvite = null;
                    }
                }
                if (remoteLabInvite != null) {
                    long jCurrentTimeMillis6 = System.currentTimeMillis();
                    if (remoteLabInvite.connected) {
                        remoteLabInvite2 = null;
                    } else {
                        remoteLabInvite2 = null;
                    }
                } else {
                    remoteLabInvite2 = null;
                }
                keepRefusal = mainViewModel.getKeepRefusal();
                if (keepRefusal == null) {
                    hidden = null;
                } else {
                    if (!Intrinsics.areEqual(keepRefusal.first, mainViewModel.getProfile().hash)) {
                        keepRefusal = null;
                    }
                    if (keepRefusal != null) {
                        hidden = (KeepGate.Result.Hidden) keepRefusal.second;
                    } else {
                        hidden = null;
                    }
                }
                Pair keepRefusal7 = mainViewModel.getKeepRefusal();
                if (((UeKernelMismatch) derivedSnapshotState.getValue()) != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                UeKernelMismatch ueKernelMismatch6 = (UeKernelMismatch) derivedSnapshotState.getValue();
                boolean ueCatalogLive6 = mainViewModel.getUeCatalogLive();
                List ueKernelRoots6 = mainViewModel.getUeKernelRoots();
                boolean vivoLiveFullRoot6 = mainViewModel.getVivoLiveFullRoot();
                boolean zBooleanValue11112 = ((Boolean) mainViewModel.keepCleanupDone$delegate.getValue()).booleanValue();
                ReversibleFlowUi ui6 = reversibleFlowSession.getUi();
                boolean z3111 = sessionDiskSnapshot.vivoPostFixRetryable;
                boolean zBooleanValue11113 = ((Boolean) mainViewModel.vivoArbConfirmed$delegate.getValue()).booleanValue();
                boolean vivoSatGpsConfirmed6 = mainViewModel.getVivoSatGpsConfirmed();
                VivoStage2PostbootResult vivoStage2PostbootResult6 = (VivoStage2PostbootResult) mainViewModel.vivoStage2PostbootCheck$delegate.getValue();
                boolean zBooleanValue11114 = ((Boolean) mainViewModel.vivoStage2PostbootChecking$delegate.getValue()).booleanValue();
                boolean zBooleanValue21110 = ((Boolean) mainViewModel.vivoStage2Ea56Missing$delegate.getValue()).booleanValue();
                String str31114 = (String) mainViewModel.vivoRfUserSymptom$delegate.getValue();
                Set set7 = (Set) mainViewModel.vivoRfOtaB28Models$delegate.getValue();
                int rfAppliedRev6 = reversibleFlowSession.getRfAppliedRev();
                boolean vivoRfAiDiagRunning6 = mainViewModel.getVivoRfAiDiagRunning();
                String vivoRfAiDiagId6 = mainViewModel.getVivoRfAiDiagId();
                String str31115 = (String) mainViewModel.vivoRfAiDiagStatus$delegate.getValue();
                int iIntValue18 = ((Number) mainViewModel.vivoRfAiDiagRound$delegate.getValue()).intValue();
                boolean zBooleanValue21111 = ((Boolean) mainViewModel.vivoRfVoiceCallConsent$delegate.getValue()).booleanValue();
                String str31116 = (String) mainViewModel.vivoRfAiDiagCategory$delegate.getValue();
                String str31117 = (String) mainViewModel.vivoRfAiDiagSummary$delegate.getValue();
                boolean zBooleanValue21112 = ((Boolean) mainViewModel.vivoRfEscalationRecommended$delegate.getValue()).booleanValue();
                String strResolve2112 = UiTextKt.customer((UiText) mainViewModel.vivoRfAiDiagError$delegate.getValue()).resolve(context);
                List list118 = (List) mainViewModel.vivoRfLiveLogs$delegate.getValue();
                List list119 = (List) mainViewModel.vivoRfChatMessages$delegate.getValue();
                VivoRfPendingUserPrompt vivoRfPendingUserPrompt6 = (VivoRfPendingUserPrompt) mainViewModel.vivoRfPendingPrompt$delegate.getValue();
                VivoRfVerifySummary vivoRfVerifySummary6 = (VivoRfVerifySummary) mainViewModel.vivoRfVerifySummary$delegate.getValue();
                int iIntValue19 = ((Number) mainViewModel.vivoRfVerifyRemainingSec$delegate.getValue()).intValue();
                boolean zBooleanValue21113 = ((Boolean) mainViewModel.vivoRfQuickRecheckRunning$delegate.getValue()).booleanValue();
                boolean vivoRfFollowUpBusy6 = mainViewModel.getVivoRfFollowUpBusy();
                boolean vivoRfCanFollowUp6 = mainViewModel.getVivoRfCanFollowUp();
                int iIntValue110 = ((Number) mainViewModel.vivoRfFollowUpRemaining$delegate.getValue()).intValue();
                boolean zBooleanValue21114 = ((Boolean) mainViewModel.vivoRfTelemetryDegraded$delegate.getValue()).booleanValue();
                List list1110 = (List) mainViewModel.vivoRfUnprovisionedVolteSims$delegate.getValue();
                VivoRfPostbootResult vivoRfPostbootResult6 = (VivoRfPostbootResult) mainViewModel.vivoRfPostbootResult$delegate.getValue();
                if (mainViewModel.getVivoRfPendingRecipe() != null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                VivoRfHistoryEligibility vivoRfHistoryEligibility6 = mainViewModel.getVivoRfHistoryEligibility();
                boolean zBooleanValue21115 = ((Boolean) mainViewModel.vivoRfCandidateAvailable$delegate.getValue()).booleanValue();
                VivoZaloAudioFixResult vivoZaloAudioFixResult6 = (VivoZaloAudioFixResult) mainViewModel.vivoZaloAudioResult$delegate.getValue();
                VivoDeviceNoticeFixResult vivoDeviceNoticeFixResult6 = (VivoDeviceNoticeFixResult) mainViewModel.vivoDeviceNoticeResult$delegate.getValue();
                String str31118 = (String) mainViewModel.vivoDeviceNoticeInitMode$delegate.getValue();
                ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState6 = mainViewModel.bootElapsedMillis$delegate;
                if (!mainViewModel.getProfile().getVivoDeviceNotice()) {
                    i6 = 0;
                } else {
                    i6 = 0;
                }
                return new WorkflowState(info4, profile2, availableProfiles2, str210, str211, str212, str213, size3, j, screen2, str4, z6, checks2, access2, serviceReceipt2, activationBusy2, zBooleanValue30, str214, zBooleanValue31, strResolve30, strResolve31, offer2, offers2, r60, strResolve32, appUpdate2, z7, zBooleanValue32, updateDownloading2, running2, updateStage2, longValue11, canCancelUpdate2, strResolve33, list20, longValue12, checksBusy2, longValue13, strResolve34, deviceWritesEnabled2, r80, z110, z8, z111, z210, allOk2, busy2, workerRunning2, workerObservation2, strResolve110, z215, r91, z211, z212, z213, z216, engineResume2, z217, z218, completionBoot2, str217, str216, list21, packageReady2, r104, wipeData4, zBooleanValue38, rescueEnabled2, z219, simLockState2, z314, simLockConfirmed2, zBooleanValue120, zBooleanValue121, strResolve112, connectionReady2, z9, true, connectionSetup2, str218, str219, connectPortInput2, connectionBusy2, strResolve116, strResolve113, strResolve114, strResolve115, rootProbed2, j3, rootBusy2, longValue14, strResolve117, list22, floatValue2, intValue4, strResolve118, strResolve119, f2, intValue5, list23, l3, longValue15, ueInstallPercent2, downloadState2, intValue6, longValue16, longValue17, longValue18, zBooleanValue122, str320, uiTextCustomer2, kind2, errorSource, str321, canChangeLanguage2, strResolve35, zBooleanValue33, strResolve36, zBooleanValue34, zBooleanValue35, zBooleanValue36, zBooleanValue37, str215, strResolve111, z214, strResolve215, zBooleanValue123, z315, str322, l4, zBooleanValue124, strResolve216, z10, reporting3, strResolve2110, reportCode6, r182, zBooleanValue11110, ticketCardState, liveDebugSession7, remoteLabInvite2, list114, hidden, keepRefusal7, z11, ueKernelMismatch6, upgradeHint, ueCatalogLive6, ueKernelRoots6, vivoLiveFullRoot6, zBooleanValue11112, ui6, z3111, zBooleanValue11113, vivoSatGpsConfirmed6, vivoStage2PostbootResult6, zBooleanValue11114, zBooleanValue21110, str31114, set7, rfAppliedRev6, vivoRfAiDiagRunning6, vivoRfAiDiagId6, str31115, iIntValue18, zBooleanValue21111, str31116, str31117, zBooleanValue21112, strResolve2112, list118, list119, vivoRfPendingUserPrompt6, vivoRfVerifySummary6, iIntValue19, zBooleanValue21113, vivoRfFollowUpBusy6, vivoRfCanFollowUp6, iIntValue110, zBooleanValue21114, list1110, vivoRfPostbootResult6, z12, vivoRfHistoryEligibility6, zBooleanValue21115, vivoZaloAudioFixResult6, vivoDeviceNoticeFixResult6, str31118, i6, mainViewModel.getVivoGnssQuickFixResult(), ((Boolean) mainViewModel.vivoGnssQuickFixRunning$delegate.getValue()).booleanValue(), UiTextKt.customer((UiText) mainViewModel.vivoGnssQuickFixError$delegate.getValue()).resolve(context), reversibleFlowSession.getHasRfOriginRecord(), reversibleFlowSession.getUserRevertedToStock(), ((Boolean) mainViewModel.vivoGnssCardSelected$delegate.getValue()).booleanValue(), (String) mainViewModel.vivoGnssMethod$delegate.getValue(), ((Boolean) mainViewModel.vivoGnssColdReset$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoGnssIsolateCarGps$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoGnssDeepRevert$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoDeepGnssCandidateAvailable$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoDeepGnssStepAdvanceReady$delegate.getValue()).booleanValue());
            }
            i2 = 15;
            r8 = 0;
            i3 = 0;
            uiText3 = new UiText(i3, (List) r8, (String) r8, i2);
            String strResolve2113 = UiTextKt.customer(uiText3).resolve(context);
            reportResult2 = (ReportResult) parcelableSnapshotMutableState.getValue();
            if (reportResult2 == null) {
                z10 = false;
            } else {
                z10 = false;
            }
            List list1111 = (List) jobReconciler.logs$delegate.getValue();
            boolean reporting4 = mainViewModel.getReporting();
            reportResult3 = (ReportResult) parcelableSnapshotMutableState2.getValue();
            if (reportResult3 != null) {
                if (Intrinsics.areEqual(reportResult3.context, mainViewModel.getReportContext())) {
                    uiText4 = reportResult3.message;
                    i4 = 15;
                    r9 = 0;
                    i5 = 0;
                } else {
                    i4 = 15;
                    r9 = 0;
                    i5 = 0;
                    uiText4 = new UiText(i5, (List) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), i4);
                }
                if (uiText4 == null) {
                }
                String strResolve2114 = UiTextKt.customer(uiText4).resolve(context);
                String reportCode7 = mainViewModel.getReportCode();
                reportResult4 = (ReportResult) parcelableSnapshotMutableState2.getValue();
                if (reportResult4 == null) {
                    r182 = i5;
                } else {
                    r182 = i5;
                }
                boolean zBooleanValue11115 = ((Boolean) mainViewModel.reportContactPending$delegate.getValue()).booleanValue();
                ticket = mainViewModel.getTicket();
                if (ticket != null) {
                    String str31119 = ticket.code;
                    boolean z3112 = ticket.support;
                    TicketStatus ticketStatus8 = mainViewModel.getTicketStatus();
                    boolean zBooleanValue11116 = ((Boolean) mainViewModel.ticketReplying$delegate.getValue()).booleanValue();
                    String strResolve2115 = UiTextKt.customer((UiText) mainViewModel.ticketReplyError$delegate.getValue()).resolve(context);
                    boolean z3113 = !Intrinsics.areEqual(ticket.token, StringsKt__StringsJVMKt.repeat(48, "0"));
                    strResolve2115.getClass();
                    TicketCardState ticketCardState8 = new TicketCardState();
                    ticketCardState8.code = str31119;
                    ticketCardState8.support = z3112;
                    ticketCardState8.status = ticketStatus8;
                    ticketCardState8.replying = zBooleanValue11116;
                    ticketCardState8.replyError = strResolve2115;
                    ticketCardState8.canReply = z3113;
                    VarHandle.storeStoreFence();
                    ticketCardState = ticketCardState8;
                } else {
                    ticketCardState = null;
                }
                DebugSessionView liveDebugSession8 = mainViewModel.getLiveDebugSession();
                liveDebugSession = mainViewModel.getLiveDebugSession();
                if (liveDebugSession != null) {
                    ticketStatus = mainViewModel.getTicketStatus();
                    if (ticketStatus != null) {
                        remoteLabInvite = ticketStatus.remoteLabInvite;
                    } else {
                        remoteLabInvite = null;
                    }
                } else {
                    ticketStatus = mainViewModel.getTicketStatus();
                    if (ticketStatus != null) {
                        remoteLabInvite = ticketStatus.remoteLabInvite;
                    } else {
                        remoteLabInvite = null;
                    }
                }
                if (remoteLabInvite != null) {
                    long jCurrentTimeMillis7 = System.currentTimeMillis();
                    if (remoteLabInvite.connected) {
                        remoteLabInvite2 = null;
                    } else {
                        remoteLabInvite2 = null;
                    }
                } else {
                    remoteLabInvite2 = null;
                }
                keepRefusal = mainViewModel.getKeepRefusal();
                if (keepRefusal == null) {
                    hidden = null;
                } else {
                    if (!Intrinsics.areEqual(keepRefusal.first, mainViewModel.getProfile().hash)) {
                        keepRefusal = null;
                    }
                    if (keepRefusal != null) {
                        hidden = (KeepGate.Result.Hidden) keepRefusal.second;
                    } else {
                        hidden = null;
                    }
                }
                Pair keepRefusal8 = mainViewModel.getKeepRefusal();
                if (((UeKernelMismatch) derivedSnapshotState.getValue()) != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                UeKernelMismatch ueKernelMismatch7 = (UeKernelMismatch) derivedSnapshotState.getValue();
                boolean ueCatalogLive7 = mainViewModel.getUeCatalogLive();
                List ueKernelRoots7 = mainViewModel.getUeKernelRoots();
                boolean vivoLiveFullRoot7 = mainViewModel.getVivoLiveFullRoot();
                boolean zBooleanValue11117 = ((Boolean) mainViewModel.keepCleanupDone$delegate.getValue()).booleanValue();
                ReversibleFlowUi ui7 = reversibleFlowSession.getUi();
                boolean z3114 = sessionDiskSnapshot.vivoPostFixRetryable;
                boolean zBooleanValue11118 = ((Boolean) mainViewModel.vivoArbConfirmed$delegate.getValue()).booleanValue();
                boolean vivoSatGpsConfirmed7 = mainViewModel.getVivoSatGpsConfirmed();
                VivoStage2PostbootResult vivoStage2PostbootResult7 = (VivoStage2PostbootResult) mainViewModel.vivoStage2PostbootCheck$delegate.getValue();
                boolean zBooleanValue11119 = ((Boolean) mainViewModel.vivoStage2PostbootChecking$delegate.getValue()).booleanValue();
                boolean zBooleanValue21116 = ((Boolean) mainViewModel.vivoStage2Ea56Missing$delegate.getValue()).booleanValue();
                String str311110 = (String) mainViewModel.vivoRfUserSymptom$delegate.getValue();
                Set set8 = (Set) mainViewModel.vivoRfOtaB28Models$delegate.getValue();
                int rfAppliedRev7 = reversibleFlowSession.getRfAppliedRev();
                boolean vivoRfAiDiagRunning7 = mainViewModel.getVivoRfAiDiagRunning();
                String vivoRfAiDiagId7 = mainViewModel.getVivoRfAiDiagId();
                String str311111 = (String) mainViewModel.vivoRfAiDiagStatus$delegate.getValue();
                int iIntValue111 = ((Number) mainViewModel.vivoRfAiDiagRound$delegate.getValue()).intValue();
                boolean zBooleanValue21117 = ((Boolean) mainViewModel.vivoRfVoiceCallConsent$delegate.getValue()).booleanValue();
                String str311112 = (String) mainViewModel.vivoRfAiDiagCategory$delegate.getValue();
                String str311113 = (String) mainViewModel.vivoRfAiDiagSummary$delegate.getValue();
                boolean zBooleanValue21118 = ((Boolean) mainViewModel.vivoRfEscalationRecommended$delegate.getValue()).booleanValue();
                String strResolve2116 = UiTextKt.customer((UiText) mainViewModel.vivoRfAiDiagError$delegate.getValue()).resolve(context);
                List list1112 = (List) mainViewModel.vivoRfLiveLogs$delegate.getValue();
                List list1113 = (List) mainViewModel.vivoRfChatMessages$delegate.getValue();
                VivoRfPendingUserPrompt vivoRfPendingUserPrompt7 = (VivoRfPendingUserPrompt) mainViewModel.vivoRfPendingPrompt$delegate.getValue();
                VivoRfVerifySummary vivoRfVerifySummary7 = (VivoRfVerifySummary) mainViewModel.vivoRfVerifySummary$delegate.getValue();
                int iIntValue112 = ((Number) mainViewModel.vivoRfVerifyRemainingSec$delegate.getValue()).intValue();
                boolean zBooleanValue21119 = ((Boolean) mainViewModel.vivoRfQuickRecheckRunning$delegate.getValue()).booleanValue();
                boolean vivoRfFollowUpBusy7 = mainViewModel.getVivoRfFollowUpBusy();
                boolean vivoRfCanFollowUp7 = mainViewModel.getVivoRfCanFollowUp();
                int iIntValue113 = ((Number) mainViewModel.vivoRfFollowUpRemaining$delegate.getValue()).intValue();
                boolean zBooleanValue211110 = ((Boolean) mainViewModel.vivoRfTelemetryDegraded$delegate.getValue()).booleanValue();
                List list1114 = (List) mainViewModel.vivoRfUnprovisionedVolteSims$delegate.getValue();
                VivoRfPostbootResult vivoRfPostbootResult7 = (VivoRfPostbootResult) mainViewModel.vivoRfPostbootResult$delegate.getValue();
                if (mainViewModel.getVivoRfPendingRecipe() != null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                VivoRfHistoryEligibility vivoRfHistoryEligibility7 = mainViewModel.getVivoRfHistoryEligibility();
                boolean zBooleanValue211111 = ((Boolean) mainViewModel.vivoRfCandidateAvailable$delegate.getValue()).booleanValue();
                VivoZaloAudioFixResult vivoZaloAudioFixResult7 = (VivoZaloAudioFixResult) mainViewModel.vivoZaloAudioResult$delegate.getValue();
                VivoDeviceNoticeFixResult vivoDeviceNoticeFixResult7 = (VivoDeviceNoticeFixResult) mainViewModel.vivoDeviceNoticeResult$delegate.getValue();
                String str311114 = (String) mainViewModel.vivoDeviceNoticeInitMode$delegate.getValue();
                ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState7 = mainViewModel.bootElapsedMillis$delegate;
                if (!mainViewModel.getProfile().getVivoDeviceNotice()) {
                    i6 = 0;
                } else {
                    i6 = 0;
                }
                return new WorkflowState(info4, profile2, availableProfiles2, str210, str211, str212, str213, size3, j, screen2, str4, z6, checks2, access2, serviceReceipt2, activationBusy2, zBooleanValue30, str214, zBooleanValue31, strResolve30, strResolve31, offer2, offers2, r60, strResolve32, appUpdate2, z7, zBooleanValue32, updateDownloading2, running2, updateStage2, longValue11, canCancelUpdate2, strResolve33, list20, longValue12, checksBusy2, longValue13, strResolve34, deviceWritesEnabled2, r80, z110, z8, z111, z210, allOk2, busy2, workerRunning2, workerObservation2, strResolve110, z215, r91, z211, z212, z213, z216, engineResume2, z217, z218, completionBoot2, str217, str216, list21, packageReady2, r104, wipeData4, zBooleanValue38, rescueEnabled2, z219, simLockState2, z314, simLockConfirmed2, zBooleanValue120, zBooleanValue121, strResolve112, connectionReady2, z9, true, connectionSetup2, str218, str219, connectPortInput2, connectionBusy2, strResolve116, strResolve113, strResolve114, strResolve115, rootProbed2, j3, rootBusy2, longValue14, strResolve117, list22, floatValue2, intValue4, strResolve118, strResolve119, f2, intValue5, list23, l3, longValue15, ueInstallPercent2, downloadState2, intValue6, longValue16, longValue17, longValue18, zBooleanValue122, str320, uiTextCustomer2, kind2, errorSource, str321, canChangeLanguage2, strResolve35, zBooleanValue33, strResolve36, zBooleanValue34, zBooleanValue35, zBooleanValue36, zBooleanValue37, str215, strResolve111, z214, strResolve215, zBooleanValue123, z315, str322, l4, zBooleanValue124, strResolve2113, z10, reporting4, strResolve2114, reportCode7, r182, zBooleanValue11115, ticketCardState, liveDebugSession8, remoteLabInvite2, list1111, hidden, keepRefusal8, z11, ueKernelMismatch7, upgradeHint, ueCatalogLive7, ueKernelRoots7, vivoLiveFullRoot7, zBooleanValue11117, ui7, z3114, zBooleanValue11118, vivoSatGpsConfirmed7, vivoStage2PostbootResult7, zBooleanValue11119, zBooleanValue21116, str311110, set8, rfAppliedRev7, vivoRfAiDiagRunning7, vivoRfAiDiagId7, str311111, iIntValue111, zBooleanValue21117, str311112, str311113, zBooleanValue21118, strResolve2116, list1112, list1113, vivoRfPendingUserPrompt7, vivoRfVerifySummary7, iIntValue112, zBooleanValue21119, vivoRfFollowUpBusy7, vivoRfCanFollowUp7, iIntValue113, zBooleanValue211110, list1114, vivoRfPostbootResult7, z12, vivoRfHistoryEligibility7, zBooleanValue211111, vivoZaloAudioFixResult7, vivoDeviceNoticeFixResult7, str311114, i6, mainViewModel.getVivoGnssQuickFixResult(), ((Boolean) mainViewModel.vivoGnssQuickFixRunning$delegate.getValue()).booleanValue(), UiTextKt.customer((UiText) mainViewModel.vivoGnssQuickFixError$delegate.getValue()).resolve(context), reversibleFlowSession.getHasRfOriginRecord(), reversibleFlowSession.getUserRevertedToStock(), ((Boolean) mainViewModel.vivoGnssCardSelected$delegate.getValue()).booleanValue(), (String) mainViewModel.vivoGnssMethod$delegate.getValue(), ((Boolean) mainViewModel.vivoGnssColdReset$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoGnssIsolateCarGps$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoGnssDeepRevert$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoDeepGnssCandidateAvailable$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoDeepGnssStepAdvanceReady$delegate.getValue()).booleanValue());
            }
            i4 = 15;
            r9 = 0;
            i5 = 0;
            uiText4 = new UiText(i5, (List) r9, (String) r9, i4);
            String strResolve2117 = UiTextKt.customer(uiText4).resolve(context);
            String reportCode8 = mainViewModel.getReportCode();
            reportResult4 = (ReportResult) parcelableSnapshotMutableState2.getValue();
            if (reportResult4 == null) {
                r182 = i5;
            } else {
                r182 = i5;
            }
            boolean zBooleanValue111110 = ((Boolean) mainViewModel.reportContactPending$delegate.getValue()).booleanValue();
            ticket = mainViewModel.getTicket();
            if (ticket != null) {
                String str311115 = ticket.code;
                boolean z3115 = ticket.support;
                TicketStatus ticketStatus9 = mainViewModel.getTicketStatus();
                boolean zBooleanValue111111 = ((Boolean) mainViewModel.ticketReplying$delegate.getValue()).booleanValue();
                String strResolve2118 = UiTextKt.customer((UiText) mainViewModel.ticketReplyError$delegate.getValue()).resolve(context);
                boolean z3116 = !Intrinsics.areEqual(ticket.token, StringsKt__StringsJVMKt.repeat(48, "0"));
                strResolve2118.getClass();
                TicketCardState ticketCardState9 = new TicketCardState();
                ticketCardState9.code = str311115;
                ticketCardState9.support = z3115;
                ticketCardState9.status = ticketStatus9;
                ticketCardState9.replying = zBooleanValue111111;
                ticketCardState9.replyError = strResolve2118;
                ticketCardState9.canReply = z3116;
                VarHandle.storeStoreFence();
                ticketCardState = ticketCardState9;
            } else {
                ticketCardState = null;
            }
            DebugSessionView liveDebugSession9 = mainViewModel.getLiveDebugSession();
            liveDebugSession = mainViewModel.getLiveDebugSession();
            if (liveDebugSession != null) {
                ticketStatus = mainViewModel.getTicketStatus();
                if (ticketStatus != null) {
                    remoteLabInvite = ticketStatus.remoteLabInvite;
                } else {
                    remoteLabInvite = null;
                }
            } else {
                ticketStatus = mainViewModel.getTicketStatus();
                if (ticketStatus != null) {
                    remoteLabInvite = ticketStatus.remoteLabInvite;
                } else {
                    remoteLabInvite = null;
                }
            }
            if (remoteLabInvite != null) {
                long jCurrentTimeMillis8 = System.currentTimeMillis();
                if (remoteLabInvite.connected) {
                    remoteLabInvite2 = null;
                } else {
                    remoteLabInvite2 = null;
                }
            } else {
                remoteLabInvite2 = null;
            }
            keepRefusal = mainViewModel.getKeepRefusal();
            if (keepRefusal == null) {
                hidden = null;
            } else {
                if (!Intrinsics.areEqual(keepRefusal.first, mainViewModel.getProfile().hash)) {
                    keepRefusal = null;
                }
                if (keepRefusal != null) {
                    hidden = (KeepGate.Result.Hidden) keepRefusal.second;
                } else {
                    hidden = null;
                }
            }
            Pair keepRefusal9 = mainViewModel.getKeepRefusal();
            if (((UeKernelMismatch) derivedSnapshotState.getValue()) != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            UeKernelMismatch ueKernelMismatch8 = (UeKernelMismatch) derivedSnapshotState.getValue();
            boolean ueCatalogLive8 = mainViewModel.getUeCatalogLive();
            List ueKernelRoots8 = mainViewModel.getUeKernelRoots();
            boolean vivoLiveFullRoot8 = mainViewModel.getVivoLiveFullRoot();
            boolean zBooleanValue111112 = ((Boolean) mainViewModel.keepCleanupDone$delegate.getValue()).booleanValue();
            ReversibleFlowUi ui8 = reversibleFlowSession.getUi();
            boolean z3117 = sessionDiskSnapshot.vivoPostFixRetryable;
            boolean zBooleanValue111113 = ((Boolean) mainViewModel.vivoArbConfirmed$delegate.getValue()).booleanValue();
            boolean vivoSatGpsConfirmed8 = mainViewModel.getVivoSatGpsConfirmed();
            VivoStage2PostbootResult vivoStage2PostbootResult8 = (VivoStage2PostbootResult) mainViewModel.vivoStage2PostbootCheck$delegate.getValue();
            boolean zBooleanValue111114 = ((Boolean) mainViewModel.vivoStage2PostbootChecking$delegate.getValue()).booleanValue();
            boolean zBooleanValue211112 = ((Boolean) mainViewModel.vivoStage2Ea56Missing$delegate.getValue()).booleanValue();
            String str311116 = (String) mainViewModel.vivoRfUserSymptom$delegate.getValue();
            Set set9 = (Set) mainViewModel.vivoRfOtaB28Models$delegate.getValue();
            int rfAppliedRev8 = reversibleFlowSession.getRfAppliedRev();
            boolean vivoRfAiDiagRunning8 = mainViewModel.getVivoRfAiDiagRunning();
            String vivoRfAiDiagId8 = mainViewModel.getVivoRfAiDiagId();
            String str311117 = (String) mainViewModel.vivoRfAiDiagStatus$delegate.getValue();
            int iIntValue114 = ((Number) mainViewModel.vivoRfAiDiagRound$delegate.getValue()).intValue();
            boolean zBooleanValue211113 = ((Boolean) mainViewModel.vivoRfVoiceCallConsent$delegate.getValue()).booleanValue();
            String str311118 = (String) mainViewModel.vivoRfAiDiagCategory$delegate.getValue();
            String str311119 = (String) mainViewModel.vivoRfAiDiagSummary$delegate.getValue();
            boolean zBooleanValue211114 = ((Boolean) mainViewModel.vivoRfEscalationRecommended$delegate.getValue()).booleanValue();
            String strResolve2119 = UiTextKt.customer((UiText) mainViewModel.vivoRfAiDiagError$delegate.getValue()).resolve(context);
            List list1115 = (List) mainViewModel.vivoRfLiveLogs$delegate.getValue();
            List list1116 = (List) mainViewModel.vivoRfChatMessages$delegate.getValue();
            VivoRfPendingUserPrompt vivoRfPendingUserPrompt8 = (VivoRfPendingUserPrompt) mainViewModel.vivoRfPendingPrompt$delegate.getValue();
            VivoRfVerifySummary vivoRfVerifySummary8 = (VivoRfVerifySummary) mainViewModel.vivoRfVerifySummary$delegate.getValue();
            int iIntValue115 = ((Number) mainViewModel.vivoRfVerifyRemainingSec$delegate.getValue()).intValue();
            boolean zBooleanValue211115 = ((Boolean) mainViewModel.vivoRfQuickRecheckRunning$delegate.getValue()).booleanValue();
            boolean vivoRfFollowUpBusy8 = mainViewModel.getVivoRfFollowUpBusy();
            boolean vivoRfCanFollowUp8 = mainViewModel.getVivoRfCanFollowUp();
            int iIntValue116 = ((Number) mainViewModel.vivoRfFollowUpRemaining$delegate.getValue()).intValue();
            boolean zBooleanValue211116 = ((Boolean) mainViewModel.vivoRfTelemetryDegraded$delegate.getValue()).booleanValue();
            List list1117 = (List) mainViewModel.vivoRfUnprovisionedVolteSims$delegate.getValue();
            VivoRfPostbootResult vivoRfPostbootResult8 = (VivoRfPostbootResult) mainViewModel.vivoRfPostbootResult$delegate.getValue();
            if (mainViewModel.getVivoRfPendingRecipe() != null) {
                z12 = true;
            } else {
                z12 = false;
            }
            VivoRfHistoryEligibility vivoRfHistoryEligibility8 = mainViewModel.getVivoRfHistoryEligibility();
            boolean zBooleanValue211117 = ((Boolean) mainViewModel.vivoRfCandidateAvailable$delegate.getValue()).booleanValue();
            VivoZaloAudioFixResult vivoZaloAudioFixResult8 = (VivoZaloAudioFixResult) mainViewModel.vivoZaloAudioResult$delegate.getValue();
            VivoDeviceNoticeFixResult vivoDeviceNoticeFixResult8 = (VivoDeviceNoticeFixResult) mainViewModel.vivoDeviceNoticeResult$delegate.getValue();
            String str3111110 = (String) mainViewModel.vivoDeviceNoticeInitMode$delegate.getValue();
            ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState8 = mainViewModel.bootElapsedMillis$delegate;
            if (!mainViewModel.getProfile().getVivoDeviceNotice()) {
                i6 = 0;
            } else {
                i6 = 0;
            }
            return new WorkflowState(info4, profile2, availableProfiles2, str210, str211, str212, str213, size3, j, screen2, str4, z6, checks2, access2, serviceReceipt2, activationBusy2, zBooleanValue30, str214, zBooleanValue31, strResolve30, strResolve31, offer2, offers2, r60, strResolve32, appUpdate2, z7, zBooleanValue32, updateDownloading2, running2, updateStage2, longValue11, canCancelUpdate2, strResolve33, list20, longValue12, checksBusy2, longValue13, strResolve34, deviceWritesEnabled2, r80, z110, z8, z111, z210, allOk2, busy2, workerRunning2, workerObservation2, strResolve110, z215, r91, z211, z212, z213, z216, engineResume2, z217, z218, completionBoot2, str217, str216, list21, packageReady2, r104, wipeData4, zBooleanValue38, rescueEnabled2, z219, simLockState2, z314, simLockConfirmed2, zBooleanValue120, zBooleanValue121, strResolve112, connectionReady2, z9, true, connectionSetup2, str218, str219, connectPortInput2, connectionBusy2, strResolve116, strResolve113, strResolve114, strResolve115, rootProbed2, j3, rootBusy2, longValue14, strResolve117, list22, floatValue2, intValue4, strResolve118, strResolve119, f2, intValue5, list23, l3, longValue15, ueInstallPercent2, downloadState2, intValue6, longValue16, longValue17, longValue18, zBooleanValue122, str320, uiTextCustomer2, kind2, errorSource, str321, canChangeLanguage2, strResolve35, zBooleanValue33, strResolve36, zBooleanValue34, zBooleanValue35, zBooleanValue36, zBooleanValue37, str215, strResolve111, z214, strResolve215, zBooleanValue123, z315, str322, l4, zBooleanValue124, strResolve2113, z10, reporting4, strResolve2117, reportCode8, r182, zBooleanValue111110, ticketCardState, liveDebugSession9, remoteLabInvite2, list1111, hidden, keepRefusal9, z11, ueKernelMismatch8, upgradeHint, ueCatalogLive8, ueKernelRoots8, vivoLiveFullRoot8, zBooleanValue111112, ui8, z3117, zBooleanValue111113, vivoSatGpsConfirmed8, vivoStage2PostbootResult8, zBooleanValue111114, zBooleanValue211112, str311116, set9, rfAppliedRev8, vivoRfAiDiagRunning8, vivoRfAiDiagId8, str311117, iIntValue114, zBooleanValue211113, str311118, str311119, zBooleanValue211114, strResolve2119, list1115, list1116, vivoRfPendingUserPrompt8, vivoRfVerifySummary8, iIntValue115, zBooleanValue211115, vivoRfFollowUpBusy8, vivoRfCanFollowUp8, iIntValue116, zBooleanValue211116, list1117, vivoRfPostbootResult8, z12, vivoRfHistoryEligibility8, zBooleanValue211117, vivoZaloAudioFixResult8, vivoDeviceNoticeFixResult8, str3111110, i6, mainViewModel.getVivoGnssQuickFixResult(), ((Boolean) mainViewModel.vivoGnssQuickFixRunning$delegate.getValue()).booleanValue(), UiTextKt.customer((UiText) mainViewModel.vivoGnssQuickFixError$delegate.getValue()).resolve(context), reversibleFlowSession.getHasRfOriginRecord(), reversibleFlowSession.getUserRevertedToStock(), ((Boolean) mainViewModel.vivoGnssCardSelected$delegate.getValue()).booleanValue(), (String) mainViewModel.vivoGnssMethod$delegate.getValue(), ((Boolean) mainViewModel.vivoGnssColdReset$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoGnssIsolateCarGps$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoGnssDeepRevert$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoDeepGnssCandidateAvailable$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoDeepGnssStepAdvanceReady$delegate.getValue()).booleanValue());
        }
        uiText = UiText.copy$default(UiTextKt.text(R.string.error_art_restart, new Object[0]), 0, null, "CMT_ERROR=ART_RESTORE_WAIT", null, 11);
        romProfile = (RomProfile) CollectionsKt.firstOrNull(mainViewModel.getAvailableProfiles());
        if (romProfile != null) {
            String str113 = mainViewModel.getInfo().projectId;
            str113.getClass();
            strDeviceByProject = DeviceIdentityResolver.deviceByProject(str113);
            if (strDeviceByProject == null) {
                strDeviceByProject = mainViewModel.getProfile().deviceId;
                if (StringsKt.isBlank(strDeviceByProject)) {
                    strDeviceByProject = null;
                } else {
                    strDeviceByProject = null;
                }
            }
        } else {
            String str114 = mainViewModel.getInfo().projectId;
            str114.getClass();
            strDeviceByProject = DeviceIdentityResolver.deviceByProject(str114);
            if (strDeviceByProject == null) {
                strDeviceByProject = mainViewModel.getProfile().deviceId;
                if (StringsKt.isBlank(strDeviceByProject)) {
                    strDeviceByProject = null;
                } else {
                    strDeviceByProject = null;
                }
            }
        }
        if (strDeviceByProject != null) {
            Regex regex6 = UeCatalog.HEX64;
            i = 0;
            UeCatalog.KernelRoot kernelRootResolveRoot2 = UeCatalog.resolveRoot(mainViewModel.getUeKernelRoots(), strDeviceByProject, mainViewModel.getInfo());
            if (kernelRootResolveRoot2 != null) {
            }
            if (mainViewModel.getUeCatalogLive()) {
                parcelableSnapshotMutableState = parcelableSnapshotMutableState3;
                z = z14;
                z2 = z15;
                upgradeHint = null;
            } else {
                parcelableSnapshotMutableState = parcelableSnapshotMutableState3;
                z = z14;
                z2 = z15;
                upgradeHint = null;
            }
            DeviceInfo info5 = mainViewModel.getInfo();
            RomProfile profile3 = mainViewModel.getProfile();
            List availableProfiles3 = mainViewModel.getAvailableProfiles();
            receipt = mainViewModel.getReceipt();
            if (receipt != null) {
                str = mainViewModel.getInfo().version;
            } else {
                str = mainViewModel.getInfo().version;
            }
            String str2110 = str;
            if (mainViewModel.getProfile().copiesDevice) {
                receipt2 = mainViewModel.getReceipt();
                if (receipt2 != null) {
                    str2 = mainViewModel.getInfo().version;
                } else {
                    str2 = mainViewModel.getInfo().version;
                }
            } else {
                receipt2 = mainViewModel.getReceipt();
                if (receipt2 != null) {
                    str2 = mainViewModel.getInfo().version;
                } else {
                    str2 = mainViewModel.getInfo().version;
                }
            }
            String str2111 = str2;
            String str2112 = sessionProjectionCurrentSessionView$app.sourceSlot;
            String str2113 = sessionProjectionCurrentSessionView$app.targetSlot;
            receipt3 = mainViewModel.getReceipt();
            if (receipt3 != null) {
                list = mainViewModel.getProfile().images;
            } else {
                list = mainViewModel.getProfile().images;
            }
            int size4 = list.size();
            receipt4 = mainViewModel.getReceipt();
            if (receipt4 != null) {
                list2 = mainViewModel.getProfile().images;
            } else {
                list2 = mainViewModel.getProfile().images;
            }
            it = list2.iterator();
            j = 0;
            while (it.hasNext()) {
                j += ((RomImage) it.next()).bytes;
            }
            Screen screen3 = mainViewModel.getScreen();
            str3 = sessionDiskSnapshot.jobName;
            z3 = sessionProjectionCurrentSessionView$app.preservationReviewPending;
            List checks3 = mainViewModel.getChecks();
            Access access3 = mainViewModel.getAccess();
            ServiceReceipt serviceReceipt3 = mainViewModel.getServiceReceipt();
            boolean activationBusy3 = mainViewModel.getActivationBusy();
            boolean zBooleanValue39 = ((Boolean) mainViewModel.activationPolling$delegate.getValue()).booleanValue();
            String str2114 = (String) mainViewModel.recoveryDisplay$delegate.getValue();
            boolean zBooleanValue310 = ((Boolean) mainViewModel.accessRecoveryBlocked$delegate.getValue()).booleanValue();
            String strResolve37 = UiTextKt.customer((UiText) mainViewModel.accessRecoveryNotice$delegate.getValue()).resolve(context);
            String strResolve38 = UiTextKt.customer((UiText) mainViewModel.recoverySaveStatus$delegate.getValue()).resolve(context);
            ServiceOffer offer3 = mainViewModel.getOffer();
            List offers3 = mainViewModel.getOffers();
            if (((Boolean) mainViewModel.catalogLoading$delegate.getValue()).booleanValue()) {
                r60 = 1;
            } else {
                r60 = 1;
            }
            String strResolve39 = UiTextKt.customer((UiText) mainViewModel.catalogError$delegate.getValue()).resolve(context);
            AppUpdate appUpdate3 = (AppUpdate) mainViewModel.appUpdate$delegate.getValue();
            z4 = sessionProjectionCurrentSessionView$app.canUpdateApp;
            boolean zBooleanValue311 = ((Boolean) mainViewModel.updateChecking$delegate.getValue()).booleanValue();
            boolean updateDownloading3 = mainViewModel.getUpdateDownloading();
            boolean running3 = ApkInstaller.getRunning();
            String strResolve310 = UiTextKt.customer((UiText) mainViewModel.updateStatus$delegate.getValue()).resolve(context);
            UpdateStage updateStage3 = mainViewModel.getUpdateStage();
            long longValue19 = mainViewModel.updateDownloadedBytes$delegate.getLongValue();
            boolean canCancelUpdate3 = mainViewModel.getCanCancelUpdate();
            List list24 = (List) mainViewModel.basicChecks$delegate.getValue();
            long longValue110 = mainViewModel.downloadBytes$delegate.getLongValue();
            boolean checksBusy3 = mainViewModel.getChecksBusy();
            long longValue111 = mainViewModel.paymentCheckedAt$delegate.getLongValue();
            String strResolve311 = UiTextKt.customer(errorState.get(ErrorSource.Payment)).resolve(context);
            boolean deviceWritesEnabled3 = mainViewModel.getDeviceWritesEnabled();
            if (mainViewModel.getProfile().getKeepLab()) {
            }
            z5 = sessionProjectionCurrentSessionView$app.supported;
            boolean canChangeLanguage3 = mainViewModel.getCanChangeLanguage();
            String strResolve312 = UiTextKt.customer((UiText) mainViewModel.temporaryRootStatus$delegate.getValue()).resolve(context);
            boolean zBooleanValue312 = ((Boolean) mainViewModel.temporaryRootReady$delegate.getValue()).booleanValue();
            String strResolve313 = UiTextKt.customer((UiText) mainViewModel.photosAiLabelStatus$delegate.getValue()).resolve(context);
            boolean zBooleanValue313 = ((Boolean) mainViewModel.photosAiLabelReady$delegate.getValue()).booleanValue();
            boolean zBooleanValue314 = ((Boolean) mainViewModel.photosAiLabelApplied$delegate.getValue()).booleanValue();
            boolean zBooleanValue315 = ((Boolean) mainViewModel.photosAiLabelInstalled$delegate.getValue()).booleanValue();
            boolean zBooleanValue316 = ((Boolean) mainViewModel.photosAiLabelRootReady$delegate.getValue()).booleanValue();
            String str2115 = (String) mainViewModel.photosAiLabelApproval$delegate.getValue();
            boolean z112 = !mainViewModel.getProfile().preparationOnly;
            boolean z113 = sessionProjectionCurrentSessionView$app.canReplace;
            boolean z2110 = sessionProjectionCurrentSessionView$app.canRun;
            boolean allOk3 = mainViewModel.getAllOk();
            boolean busy3 = mainViewModel.getBusy();
            boolean workerRunning3 = mainViewModel.getWorkerRunning();
            WorkerObservation workerObservation3 = jobReconciler.getWorkerObservation();
            String strResolve1110 = UiTextKt.customer((UiText) mainViewModel.workerCheckFeedback$delegate.getValue()).resolve(context);
            if (z2) {
                r91 = 1;
            } else {
                r91 = 1;
            }
            boolean z2111 = sessionProjectionCurrentSessionView$app.interruptedRoot;
            boolean z2112 = sessionDiskSnapshot.completedSession;
            boolean z2113 = sessionDiskSnapshot.snapshotCleanupAllowed;
            String strResolve1111 = UiTextKt.customer((UiText) mainViewModel.bootDiagnosticStatus$delegate.getValue()).resolve(context);
            boolean z2114 = sessionDiskSnapshot.bootDiagnosticAttempted;
            boolean z2115 = sessionProjectionCurrentSessionView$app.workerAccessRecovery;
            CompletionBoot completionBoot3 = sessionProjectionCurrentSessionView$app.completionBoot;
            boolean z2116 = sessionDiskSnapshot.installCommitted;
            EngineResume engineResume3 = sessionDiskSnapshot.engineResume;
            boolean z2117 = sessionDiskSnapshot.engineCancelVisible;
            boolean z2118 = sessionDiskSnapshot.keepDataVerified;
            List list25 = (List) mainViewModel.keepUsers$delegate.getValue();
            String str2116 = (String) mainViewModel.keepArt$delegate.getValue();
            String str2117 = (String) mainViewModel.keepRecovery$delegate.getValue();
            boolean packageReady3 = mainViewModel.getPackageReady();
            if (mainViewModel.getReceipt() != null) {
                r104 = 1;
            } else {
                r104 = i;
            }
            boolean wipeData5 = mainViewModel.getWipeData();
            boolean zBooleanValue317 = ((Boolean) mainViewModel.wipeAccepted$delegate.getValue()).booleanValue();
            boolean rescueEnabled3 = mainViewModel.getRescueEnabled();
            boolean z2119 = sessionProjectionCurrentSessionView$app.rescueEditable;
            boolean z3118 = mainViewModel.simFixDetected;
            boolean simLockConfirmed3 = mainViewModel.getSimLockConfirmed();
            SimLockState simLockState3 = (SimLockState) parcelableSnapshotMutableState4.getValue();
            boolean zBooleanValue125 = ((Boolean) mainViewModel.simLockChecking$delegate.getValue()).booleanValue();
            boolean zBooleanValue126 = ((Boolean) mainViewModel.simLockCheckFailed$delegate.getValue()).booleanValue();
            jSONObject = (JSONObject) mainViewModel.simPostboot$delegate.getValue();
            if (jSONObject != null) {
                String strOptString5 = jSONObject.optString("simState");
                strOptString5.getClass();
                str4 = str3;
                String strOptString6 = jSONObject.optString("network");
                strOptString6.getClass();
                z6 = z3;
                char[] cArr11 = new char[1];
                cArr11[i] = ',';
                List listSplit$default11 = StringsKt.split$default(strOptString6, cArr11);
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default11));
                it2 = listSplit$default11.iterator();
                while (it2.hasNext()) {
                    arrayList.add(StringsKt.trim((String) it2.next()).toString());
                }
                char[] cArr12 = new char[1];
                cArr12[i] = ',';
                List listSplit$default12 = StringsKt.split$default(strOptString5, cArr12);
                arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default12));
                it3 = listSplit$default12.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(StringsKt.trim((String) it3.next()).toString());
                }
                arrayList3 = new ArrayList();
                size = arrayList2.size();
                z7 = z4;
                z8 = z5;
                i8 = i;
                i9 = i8;
                while (i9 < size) {
                    obj = arrayList2.get(i9);
                    i9++;
                    i10 = i8 + 1;
                    if (i8 >= 0) {
                        UnsignedKt.throwIndexOverflow();
                        throw null;
                    }
                    ArrayList arrayList8 = arrayList2;
                    str5 = (String) obj;
                    switch (str5.hashCode()) {
                        case -2053932840:
                            i11 = size;
                            if (str5.equals("PUK_REQUIRED")) {
                                uiTextText = UiTextKt.text(R.string.sim_card_locked, Integer.valueOf(i10));
                            } else {
                                uiTextText = UiTextKt.text(R.string.sim_card_checking, Integer.valueOf(i10));
                            }
                            break;
                        case -2044189691:
                            i11 = size;
                            if (str5.equals("LOADED")) {
                                str6 = (String) CollectionsKt.getOrNull(i8, arrayList);
                                if (str6 == null) {
                                    if (StringsKt.isBlank(str6)) {
                                        str6 = null;
                                    }
                                    if (str6 != null) {
                                        uiTextText = UiTextKt.text(R.string.sim_card_ready, Integer.valueOf(i10));
                                    } else {
                                        uiTextText = UiTextKt.text(R.string.sim_card_network, Integer.valueOf(i10), str6);
                                    }
                                } else {
                                    uiTextText = UiTextKt.text(R.string.sim_card_ready, Integer.valueOf(i10));
                                }
                            } else {
                                uiTextText = UiTextKt.text(R.string.sim_card_checking, Integer.valueOf(i10));
                            }
                            break;
                        case -1830845986:
                            i11 = size;
                            if (str5.equals("CARD_IO_ERROR")) {
                                uiTextText = UiTextKt.text(R.string.sim_card_error, Integer.valueOf(i10));
                            } else {
                                uiTextText = UiTextKt.text(R.string.sim_card_checking, Integer.valueOf(i10));
                            }
                            break;
                        case -1307708837:
                            i11 = size;
                            if (str5.equals("NETWORK_LOCKED")) {
                                uiTextText = UiTextKt.text(R.string.sim_card_locked, Integer.valueOf(i10));
                            } else {
                                uiTextText = UiTextKt.text(R.string.sim_card_checking, Integer.valueOf(i10));
                            }
                            break;
                        case 77848963:
                            i11 = size;
                            if (str5.equals("READY")) {
                                str6 = (String) CollectionsKt.getOrNull(i8, arrayList);
                                if (str6 == null) {
                                    if (StringsKt.isBlank(str6)) {
                                        str6 = null;
                                    }
                                    if (str6 != null) {
                                        uiTextText = UiTextKt.text(R.string.sim_card_ready, Integer.valueOf(i10));
                                    } else {
                                        uiTextText = UiTextKt.text(R.string.sim_card_network, Integer.valueOf(i10), str6);
                                    }
                                } else {
                                    uiTextText = UiTextKt.text(R.string.sim_card_ready, Integer.valueOf(i10));
                                }
                            } else {
                                uiTextText = UiTextKt.text(R.string.sim_card_checking, Integer.valueOf(i10));
                            }
                            break;
                        case 1599753450:
                            if (str5.equals("CARD_RESTRICTED")) {
                                i11 = size;
                                uiTextText = UiTextKt.text(R.string.sim_card_error, Integer.valueOf(i10));
                            } else {
                                i11 = size;
                                uiTextText = UiTextKt.text(R.string.sim_card_checking, Integer.valueOf(i10));
                            }
                            break;
                        case 1740073769:
                            if (str5.equals("PIN_REQUIRED")) {
                                i11 = size;
                                uiTextText = UiTextKt.text(R.string.sim_card_locked, Integer.valueOf(i10));
                            } else {
                                i11 = size;
                                uiTextText = UiTextKt.text(R.string.sim_card_checking, Integer.valueOf(i10));
                            }
                            break;
                        case 1924388665:
                            if (str5.equals("ABSENT")) {
                                i11 = size;
                                uiTextText = null;
                            } else {
                                i11 = size;
                                uiTextText = UiTextKt.text(R.string.sim_card_checking, Integer.valueOf(i10));
                            }
                            break;
                        default:
                            i11 = size;
                            uiTextText = UiTextKt.text(R.string.sim_card_checking, Integer.valueOf(i10));
                            break;
                    }
                    if (uiTextText != null) {
                        arrayList3.add(uiTextText);
                    }
                    size = i11;
                    i8 = i10;
                    arrayList2 = arrayList8;
                }
                it4 = arrayList3.iterator();
                if (it4.hasNext()) {
                    next = null;
                } else {
                    next = it4.next();
                    while (it4.hasNext()) {
                        next = UiTextKt.text(R.string.sim_card_lines, (UiText) next, (UiText) it4.next());
                    }
                }
                uiText2 = (UiText) next;
                if (uiText2 == null) {
                    uiText2 = UiTextKt.text(R.string.sim_no_card, new Object[i]);
                }
            } else {
                str4 = str3;
                z6 = z3;
                z7 = z4;
                z8 = z5;
                uiText2 = new UiText(i, (List) null, (String) (0 == true ? 1 : 0), 15);
            }
            String strResolve1112 = UiTextKt.customer(uiText2).resolve(context);
            boolean connectionReady3 = mainViewModel.getConnectionReady();
            if (mainViewModel.getConnectionReady()) {
                int i23 = mainViewModel.bootCount;
                i7 = mainViewModel.connectedBoot;
                if (i7 >= 0) {
                    z9 = false;
                } else {
                    z9 = false;
                }
            } else {
                z9 = false;
            }
            String strResolve1113 = UiTextKt.customer((UiText) mainViewModel.connection$delegate.getValue()).resolve(context);
            String strResolve1114 = UiTextKt.customer(errorState.get(ErrorSource.Connection)).resolve(context);
            String strResolve1115 = UiTextKt.customer(errorState.get(ErrorSource.Permission)).resolve(context);
            ConnectionSetup connectionSetup3 = (ConnectionSetup) mainViewModel.connectionSetup$delegate.getValue();
            String str2118 = (String) mainViewModel.connectionCode$delegate.getValue();
            String str2119 = (String) mainViewModel.pairingPortInput$delegate.getValue();
            String connectPortInput3 = mainViewModel.getConnectPortInput();
            boolean connectionBusy3 = mainViewModel.getConnectionBusy();
            String strResolve1116 = UiTextKt.customer((UiText) mainViewModel.connectionStatus$delegate.getValue()).resolve(context);
            boolean rootProbed3 = mainViewModel.getRootProbed();
            long j4 = sessionProjectionCurrentSessionView$app.bootWaitSeconds;
            boolean rootBusy3 = mainViewModel.getRootBusy();
            long longValue112 = mainViewModel.rootSeconds$delegate.getLongValue();
            String strResolve1117 = UiTextKt.customer((UiText) mainViewModel.rootStatus$delegate.getValue()).resolve(context);
            List list26 = (List) mainViewModel.rootLines$delegate.getValue();
            float floatValue3 = mainViewModel.progress$delegate.getFloatValue();
            int intValue7 = mainViewModel.flashStep$delegate.getIntValue();
            String strResolve1118 = UiTextKt.customer(mainViewModel.getStatus()).resolve(context);
            String strResolve1119 = UiTextKt.customer((UiText) mainViewModel.progressDetail$delegate.getValue()).resolve(context);
            Float f3 = (Float) mainViewModel.phaseProgress$delegate.getValue();
            int intValue8 = mainViewModel.imagesDone$delegate.getIntValue();
            List list27 = (List) mainViewModel.phaseRemaining$delegate.getValue();
            Long l5 = (Long) mainViewModel.totalRemaining$delegate.getValue();
            long longValue113 = mainViewModel.flashElapsed$delegate.getLongValue();
            Integer ueInstallPercent3 = mainViewModel.getUeInstallPercent();
            DownloadState downloadState3 = mainViewModel.getDownloadState();
            int intValue9 = mainViewModel.prepStage$delegate.getIntValue();
            long longValue114 = mainViewModel.prepDone$delegate.getLongValue();
            long longValue115 = mainViewModel.prepTotal$delegate.getLongValue();
            long longValue116 = mainViewModel.prepStartedAt$delegate.getLongValue();
            boolean zBooleanValue127 = ((Boolean) mainViewModel.dryRunPassed$delegate.getValue()).booleanValue();
            if (uiText.isEmpty()) {
                strResolve = "";
            } else if (uiText.resource == 0) {
                strResolve = context.getString(R.string.error_generic);
                strResolve.getClass();
            } else {
                strResolve = UiTextKt.customer(uiText).resolve(context);
            }
            String str323 = strResolve;
            UiText uiTextCustomer3 = UiTextKt.customer(uiText);
            ErrorKind kind3 = uiText.getKind();
            current = errorState.getCurrent();
            if (current != null) {
                errorSource = current.source;
            } else {
                errorSource = null;
            }
            strResolve2 = uiText.raw;
            if (StringsKt.isBlank(strResolve2)) {
                strResolve2 = uiText.resolve(context);
            }
            String str324 = strResolve2;
            String strResolve2120 = UiTextKt.customer((UiText) mainViewModel.rebootStatus$delegate.getValue()).resolve(context);
            boolean zBooleanValue128 = ((Boolean) mainViewModel.receiptWarning$delegate.getValue()).booleanValue();
            boolean z3119 = sessionProjectionCurrentSessionView$app.rebootPending;
            String str325 = (String) mainViewModel.importName$delegate.getValue();
            Long l6 = (Long) mainViewModel.importBytes$delegate.getValue();
            boolean zBooleanValue129 = ((Boolean) mainViewModel.exporting$delegate.getValue()).booleanValue();
            reportResult = (ReportResult) parcelableSnapshotMutableState.getValue();
            if (reportResult != null) {
                if (Intrinsics.areEqual(reportResult.context, mainViewModel.getReportContext())) {
                    uiText3 = reportResult.message;
                    i2 = 15;
                    r8 = 0;
                    i3 = 0;
                } else {
                    i2 = 15;
                    r8 = 0;
                    i3 = 0;
                    uiText3 = new UiText(i3, (List) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), i2);
                }
                if (uiText3 == null) {
                }
                String strResolve21110 = UiTextKt.customer(uiText3).resolve(context);
                reportResult2 = (ReportResult) parcelableSnapshotMutableState.getValue();
                if (reportResult2 == null) {
                    z10 = false;
                } else {
                    z10 = false;
                }
                List list1118 = (List) jobReconciler.logs$delegate.getValue();
                boolean reporting5 = mainViewModel.getReporting();
                reportResult3 = (ReportResult) parcelableSnapshotMutableState2.getValue();
                if (reportResult3 != null) {
                    if (Intrinsics.areEqual(reportResult3.context, mainViewModel.getReportContext())) {
                        uiText4 = reportResult3.message;
                        i4 = 15;
                        r9 = 0;
                        i5 = 0;
                    } else {
                        i4 = 15;
                        r9 = 0;
                        i5 = 0;
                        uiText4 = new UiText(i5, (List) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), i4);
                    }
                    if (uiText4 == null) {
                    }
                    String strResolve21111 = UiTextKt.customer(uiText4).resolve(context);
                    String reportCode9 = mainViewModel.getReportCode();
                    reportResult4 = (ReportResult) parcelableSnapshotMutableState2.getValue();
                    if (reportResult4 == null) {
                        r182 = i5;
                    } else {
                        r182 = i5;
                    }
                    boolean zBooleanValue111115 = ((Boolean) mainViewModel.reportContactPending$delegate.getValue()).booleanValue();
                    ticket = mainViewModel.getTicket();
                    if (ticket != null) {
                        String str3111111 = ticket.code;
                        boolean z31110 = ticket.support;
                        TicketStatus ticketStatus10 = mainViewModel.getTicketStatus();
                        boolean zBooleanValue111116 = ((Boolean) mainViewModel.ticketReplying$delegate.getValue()).booleanValue();
                        String strResolve21112 = UiTextKt.customer((UiText) mainViewModel.ticketReplyError$delegate.getValue()).resolve(context);
                        boolean z31111 = !Intrinsics.areEqual(ticket.token, StringsKt__StringsJVMKt.repeat(48, "0"));
                        strResolve21112.getClass();
                        TicketCardState ticketCardState10 = new TicketCardState();
                        ticketCardState10.code = str3111111;
                        ticketCardState10.support = z31110;
                        ticketCardState10.status = ticketStatus10;
                        ticketCardState10.replying = zBooleanValue111116;
                        ticketCardState10.replyError = strResolve21112;
                        ticketCardState10.canReply = z31111;
                        VarHandle.storeStoreFence();
                        ticketCardState = ticketCardState10;
                    } else {
                        ticketCardState = null;
                    }
                    DebugSessionView liveDebugSession10 = mainViewModel.getLiveDebugSession();
                    liveDebugSession = mainViewModel.getLiveDebugSession();
                    if (liveDebugSession != null) {
                        ticketStatus = mainViewModel.getTicketStatus();
                        if (ticketStatus != null) {
                            remoteLabInvite = ticketStatus.remoteLabInvite;
                        } else {
                            remoteLabInvite = null;
                        }
                    } else {
                        ticketStatus = mainViewModel.getTicketStatus();
                        if (ticketStatus != null) {
                            remoteLabInvite = ticketStatus.remoteLabInvite;
                        } else {
                            remoteLabInvite = null;
                        }
                    }
                    if (remoteLabInvite != null) {
                        long jCurrentTimeMillis9 = System.currentTimeMillis();
                        if (remoteLabInvite.connected) {
                            remoteLabInvite2 = null;
                        } else {
                            remoteLabInvite2 = null;
                        }
                    } else {
                        remoteLabInvite2 = null;
                    }
                    keepRefusal = mainViewModel.getKeepRefusal();
                    if (keepRefusal == null) {
                        hidden = null;
                    } else {
                        if (!Intrinsics.areEqual(keepRefusal.first, mainViewModel.getProfile().hash)) {
                            keepRefusal = null;
                        }
                        if (keepRefusal != null) {
                            hidden = (KeepGate.Result.Hidden) keepRefusal.second;
                        } else {
                            hidden = null;
                        }
                    }
                    Pair keepRefusal10 = mainViewModel.getKeepRefusal();
                    if (((UeKernelMismatch) derivedSnapshotState.getValue()) != null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    UeKernelMismatch ueKernelMismatch9 = (UeKernelMismatch) derivedSnapshotState.getValue();
                    boolean ueCatalogLive9 = mainViewModel.getUeCatalogLive();
                    List ueKernelRoots9 = mainViewModel.getUeKernelRoots();
                    boolean vivoLiveFullRoot9 = mainViewModel.getVivoLiveFullRoot();
                    boolean zBooleanValue111117 = ((Boolean) mainViewModel.keepCleanupDone$delegate.getValue()).booleanValue();
                    ReversibleFlowUi ui9 = reversibleFlowSession.getUi();
                    boolean z31112 = sessionDiskSnapshot.vivoPostFixRetryable;
                    boolean zBooleanValue111118 = ((Boolean) mainViewModel.vivoArbConfirmed$delegate.getValue()).booleanValue();
                    boolean vivoSatGpsConfirmed9 = mainViewModel.getVivoSatGpsConfirmed();
                    VivoStage2PostbootResult vivoStage2PostbootResult9 = (VivoStage2PostbootResult) mainViewModel.vivoStage2PostbootCheck$delegate.getValue();
                    boolean zBooleanValue111119 = ((Boolean) mainViewModel.vivoStage2PostbootChecking$delegate.getValue()).booleanValue();
                    boolean zBooleanValue211118 = ((Boolean) mainViewModel.vivoStage2Ea56Missing$delegate.getValue()).booleanValue();
                    String str3111112 = (String) mainViewModel.vivoRfUserSymptom$delegate.getValue();
                    Set set10 = (Set) mainViewModel.vivoRfOtaB28Models$delegate.getValue();
                    int rfAppliedRev9 = reversibleFlowSession.getRfAppliedRev();
                    boolean vivoRfAiDiagRunning9 = mainViewModel.getVivoRfAiDiagRunning();
                    String vivoRfAiDiagId9 = mainViewModel.getVivoRfAiDiagId();
                    String str3111113 = (String) mainViewModel.vivoRfAiDiagStatus$delegate.getValue();
                    int iIntValue117 = ((Number) mainViewModel.vivoRfAiDiagRound$delegate.getValue()).intValue();
                    boolean zBooleanValue211119 = ((Boolean) mainViewModel.vivoRfVoiceCallConsent$delegate.getValue()).booleanValue();
                    String str3111114 = (String) mainViewModel.vivoRfAiDiagCategory$delegate.getValue();
                    String str3111115 = (String) mainViewModel.vivoRfAiDiagSummary$delegate.getValue();
                    boolean zBooleanValue2111110 = ((Boolean) mainViewModel.vivoRfEscalationRecommended$delegate.getValue()).booleanValue();
                    String strResolve21113 = UiTextKt.customer((UiText) mainViewModel.vivoRfAiDiagError$delegate.getValue()).resolve(context);
                    List list1119 = (List) mainViewModel.vivoRfLiveLogs$delegate.getValue();
                    List list11110 = (List) mainViewModel.vivoRfChatMessages$delegate.getValue();
                    VivoRfPendingUserPrompt vivoRfPendingUserPrompt9 = (VivoRfPendingUserPrompt) mainViewModel.vivoRfPendingPrompt$delegate.getValue();
                    VivoRfVerifySummary vivoRfVerifySummary9 = (VivoRfVerifySummary) mainViewModel.vivoRfVerifySummary$delegate.getValue();
                    int iIntValue118 = ((Number) mainViewModel.vivoRfVerifyRemainingSec$delegate.getValue()).intValue();
                    boolean zBooleanValue2111111 = ((Boolean) mainViewModel.vivoRfQuickRecheckRunning$delegate.getValue()).booleanValue();
                    boolean vivoRfFollowUpBusy9 = mainViewModel.getVivoRfFollowUpBusy();
                    boolean vivoRfCanFollowUp9 = mainViewModel.getVivoRfCanFollowUp();
                    int iIntValue119 = ((Number) mainViewModel.vivoRfFollowUpRemaining$delegate.getValue()).intValue();
                    boolean zBooleanValue2111112 = ((Boolean) mainViewModel.vivoRfTelemetryDegraded$delegate.getValue()).booleanValue();
                    List list11111 = (List) mainViewModel.vivoRfUnprovisionedVolteSims$delegate.getValue();
                    VivoRfPostbootResult vivoRfPostbootResult9 = (VivoRfPostbootResult) mainViewModel.vivoRfPostbootResult$delegate.getValue();
                    if (mainViewModel.getVivoRfPendingRecipe() != null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    VivoRfHistoryEligibility vivoRfHistoryEligibility9 = mainViewModel.getVivoRfHistoryEligibility();
                    boolean zBooleanValue2111113 = ((Boolean) mainViewModel.vivoRfCandidateAvailable$delegate.getValue()).booleanValue();
                    VivoZaloAudioFixResult vivoZaloAudioFixResult9 = (VivoZaloAudioFixResult) mainViewModel.vivoZaloAudioResult$delegate.getValue();
                    VivoDeviceNoticeFixResult vivoDeviceNoticeFixResult9 = (VivoDeviceNoticeFixResult) mainViewModel.vivoDeviceNoticeResult$delegate.getValue();
                    String str3111116 = (String) mainViewModel.vivoDeviceNoticeInitMode$delegate.getValue();
                    ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState9 = mainViewModel.bootElapsedMillis$delegate;
                    if (!mainViewModel.getProfile().getVivoDeviceNotice()) {
                        i6 = 0;
                    } else {
                        i6 = 0;
                    }
                    return new WorkflowState(info5, profile3, availableProfiles3, str2110, str2111, str2112, str2113, size4, j, screen3, str4, z6, checks3, access3, serviceReceipt3, activationBusy3, zBooleanValue39, str2114, zBooleanValue310, strResolve37, strResolve38, offer3, offers3, r60, strResolve39, appUpdate3, z7, zBooleanValue311, updateDownloading3, running3, updateStage3, longValue19, canCancelUpdate3, strResolve310, list24, longValue110, checksBusy3, longValue111, strResolve311, deviceWritesEnabled3, r80, z112, z8, z113, z2110, allOk3, busy3, workerRunning3, workerObservation3, strResolve1110, z2115, r91, z2111, z2112, z2113, z2116, engineResume3, z2117, z2118, completionBoot3, str2117, str2116, list25, packageReady3, r104, wipeData5, zBooleanValue317, rescueEnabled3, z2119, simLockState3, z3118, simLockConfirmed3, zBooleanValue125, zBooleanValue126, strResolve1112, connectionReady3, z9, true, connectionSetup3, str2118, str2119, connectPortInput3, connectionBusy3, strResolve1116, strResolve1113, strResolve1114, strResolve1115, rootProbed3, j4, rootBusy3, longValue112, strResolve1117, list26, floatValue3, intValue7, strResolve1118, strResolve1119, f3, intValue8, list27, l5, longValue113, ueInstallPercent3, downloadState3, intValue9, longValue114, longValue115, longValue116, zBooleanValue127, str323, uiTextCustomer3, kind3, errorSource, str324, canChangeLanguage3, strResolve312, zBooleanValue312, strResolve313, zBooleanValue313, zBooleanValue314, zBooleanValue315, zBooleanValue316, str2115, strResolve1111, z2114, strResolve2120, zBooleanValue128, z3119, str325, l6, zBooleanValue129, strResolve21110, z10, reporting5, strResolve21111, reportCode9, r182, zBooleanValue111115, ticketCardState, liveDebugSession10, remoteLabInvite2, list1118, hidden, keepRefusal10, z11, ueKernelMismatch9, upgradeHint, ueCatalogLive9, ueKernelRoots9, vivoLiveFullRoot9, zBooleanValue111117, ui9, z31112, zBooleanValue111118, vivoSatGpsConfirmed9, vivoStage2PostbootResult9, zBooleanValue111119, zBooleanValue211118, str3111112, set10, rfAppliedRev9, vivoRfAiDiagRunning9, vivoRfAiDiagId9, str3111113, iIntValue117, zBooleanValue211119, str3111114, str3111115, zBooleanValue2111110, strResolve21113, list1119, list11110, vivoRfPendingUserPrompt9, vivoRfVerifySummary9, iIntValue118, zBooleanValue2111111, vivoRfFollowUpBusy9, vivoRfCanFollowUp9, iIntValue119, zBooleanValue2111112, list11111, vivoRfPostbootResult9, z12, vivoRfHistoryEligibility9, zBooleanValue2111113, vivoZaloAudioFixResult9, vivoDeviceNoticeFixResult9, str3111116, i6, mainViewModel.getVivoGnssQuickFixResult(), ((Boolean) mainViewModel.vivoGnssQuickFixRunning$delegate.getValue()).booleanValue(), UiTextKt.customer((UiText) mainViewModel.vivoGnssQuickFixError$delegate.getValue()).resolve(context), reversibleFlowSession.getHasRfOriginRecord(), reversibleFlowSession.getUserRevertedToStock(), ((Boolean) mainViewModel.vivoGnssCardSelected$delegate.getValue()).booleanValue(), (String) mainViewModel.vivoGnssMethod$delegate.getValue(), ((Boolean) mainViewModel.vivoGnssColdReset$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoGnssIsolateCarGps$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoGnssDeepRevert$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoDeepGnssCandidateAvailable$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoDeepGnssStepAdvanceReady$delegate.getValue()).booleanValue());
                }
                i4 = 15;
                r9 = 0;
                i5 = 0;
                uiText4 = new UiText(i5, (List) r9, (String) r9, i4);
                String strResolve21114 = UiTextKt.customer(uiText4).resolve(context);
                String reportCode10 = mainViewModel.getReportCode();
                reportResult4 = (ReportResult) parcelableSnapshotMutableState2.getValue();
                if (reportResult4 == null) {
                    r182 = i5;
                } else {
                    r182 = i5;
                }
                boolean zBooleanValue1111110 = ((Boolean) mainViewModel.reportContactPending$delegate.getValue()).booleanValue();
                ticket = mainViewModel.getTicket();
                if (ticket != null) {
                    String str3111117 = ticket.code;
                    boolean z31113 = ticket.support;
                    TicketStatus ticketStatus11 = mainViewModel.getTicketStatus();
                    boolean zBooleanValue1111111 = ((Boolean) mainViewModel.ticketReplying$delegate.getValue()).booleanValue();
                    String strResolve21115 = UiTextKt.customer((UiText) mainViewModel.ticketReplyError$delegate.getValue()).resolve(context);
                    boolean z31114 = !Intrinsics.areEqual(ticket.token, StringsKt__StringsJVMKt.repeat(48, "0"));
                    strResolve21115.getClass();
                    TicketCardState ticketCardState11 = new TicketCardState();
                    ticketCardState11.code = str3111117;
                    ticketCardState11.support = z31113;
                    ticketCardState11.status = ticketStatus11;
                    ticketCardState11.replying = zBooleanValue1111111;
                    ticketCardState11.replyError = strResolve21115;
                    ticketCardState11.canReply = z31114;
                    VarHandle.storeStoreFence();
                    ticketCardState = ticketCardState11;
                } else {
                    ticketCardState = null;
                }
                DebugSessionView liveDebugSession11 = mainViewModel.getLiveDebugSession();
                liveDebugSession = mainViewModel.getLiveDebugSession();
                if (liveDebugSession != null) {
                    ticketStatus = mainViewModel.getTicketStatus();
                    if (ticketStatus != null) {
                        remoteLabInvite = ticketStatus.remoteLabInvite;
                    } else {
                        remoteLabInvite = null;
                    }
                } else {
                    ticketStatus = mainViewModel.getTicketStatus();
                    if (ticketStatus != null) {
                        remoteLabInvite = ticketStatus.remoteLabInvite;
                    } else {
                        remoteLabInvite = null;
                    }
                }
                if (remoteLabInvite != null) {
                    long jCurrentTimeMillis10 = System.currentTimeMillis();
                    if (remoteLabInvite.connected) {
                        remoteLabInvite2 = null;
                    } else {
                        remoteLabInvite2 = null;
                    }
                } else {
                    remoteLabInvite2 = null;
                }
                keepRefusal = mainViewModel.getKeepRefusal();
                if (keepRefusal == null) {
                    hidden = null;
                } else {
                    if (!Intrinsics.areEqual(keepRefusal.first, mainViewModel.getProfile().hash)) {
                        keepRefusal = null;
                    }
                    if (keepRefusal != null) {
                        hidden = (KeepGate.Result.Hidden) keepRefusal.second;
                    } else {
                        hidden = null;
                    }
                }
                Pair keepRefusal11 = mainViewModel.getKeepRefusal();
                if (((UeKernelMismatch) derivedSnapshotState.getValue()) != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                UeKernelMismatch ueKernelMismatch10 = (UeKernelMismatch) derivedSnapshotState.getValue();
                boolean ueCatalogLive10 = mainViewModel.getUeCatalogLive();
                List ueKernelRoots10 = mainViewModel.getUeKernelRoots();
                boolean vivoLiveFullRoot10 = mainViewModel.getVivoLiveFullRoot();
                boolean zBooleanValue1111112 = ((Boolean) mainViewModel.keepCleanupDone$delegate.getValue()).booleanValue();
                ReversibleFlowUi ui10 = reversibleFlowSession.getUi();
                boolean z31115 = sessionDiskSnapshot.vivoPostFixRetryable;
                boolean zBooleanValue1111113 = ((Boolean) mainViewModel.vivoArbConfirmed$delegate.getValue()).booleanValue();
                boolean vivoSatGpsConfirmed10 = mainViewModel.getVivoSatGpsConfirmed();
                VivoStage2PostbootResult vivoStage2PostbootResult10 = (VivoStage2PostbootResult) mainViewModel.vivoStage2PostbootCheck$delegate.getValue();
                boolean zBooleanValue1111114 = ((Boolean) mainViewModel.vivoStage2PostbootChecking$delegate.getValue()).booleanValue();
                boolean zBooleanValue2111114 = ((Boolean) mainViewModel.vivoStage2Ea56Missing$delegate.getValue()).booleanValue();
                String str3111118 = (String) mainViewModel.vivoRfUserSymptom$delegate.getValue();
                Set set11 = (Set) mainViewModel.vivoRfOtaB28Models$delegate.getValue();
                int rfAppliedRev10 = reversibleFlowSession.getRfAppliedRev();
                boolean vivoRfAiDiagRunning10 = mainViewModel.getVivoRfAiDiagRunning();
                String vivoRfAiDiagId10 = mainViewModel.getVivoRfAiDiagId();
                String str3111119 = (String) mainViewModel.vivoRfAiDiagStatus$delegate.getValue();
                int iIntValue1110 = ((Number) mainViewModel.vivoRfAiDiagRound$delegate.getValue()).intValue();
                boolean zBooleanValue2111115 = ((Boolean) mainViewModel.vivoRfVoiceCallConsent$delegate.getValue()).booleanValue();
                String str31111110 = (String) mainViewModel.vivoRfAiDiagCategory$delegate.getValue();
                String str31111111 = (String) mainViewModel.vivoRfAiDiagSummary$delegate.getValue();
                boolean zBooleanValue2111116 = ((Boolean) mainViewModel.vivoRfEscalationRecommended$delegate.getValue()).booleanValue();
                String strResolve21116 = UiTextKt.customer((UiText) mainViewModel.vivoRfAiDiagError$delegate.getValue()).resolve(context);
                List list11112 = (List) mainViewModel.vivoRfLiveLogs$delegate.getValue();
                List list11113 = (List) mainViewModel.vivoRfChatMessages$delegate.getValue();
                VivoRfPendingUserPrompt vivoRfPendingUserPrompt10 = (VivoRfPendingUserPrompt) mainViewModel.vivoRfPendingPrompt$delegate.getValue();
                VivoRfVerifySummary vivoRfVerifySummary10 = (VivoRfVerifySummary) mainViewModel.vivoRfVerifySummary$delegate.getValue();
                int iIntValue1111 = ((Number) mainViewModel.vivoRfVerifyRemainingSec$delegate.getValue()).intValue();
                boolean zBooleanValue2111117 = ((Boolean) mainViewModel.vivoRfQuickRecheckRunning$delegate.getValue()).booleanValue();
                boolean vivoRfFollowUpBusy10 = mainViewModel.getVivoRfFollowUpBusy();
                boolean vivoRfCanFollowUp10 = mainViewModel.getVivoRfCanFollowUp();
                int iIntValue1112 = ((Number) mainViewModel.vivoRfFollowUpRemaining$delegate.getValue()).intValue();
                boolean zBooleanValue2111118 = ((Boolean) mainViewModel.vivoRfTelemetryDegraded$delegate.getValue()).booleanValue();
                List list11114 = (List) mainViewModel.vivoRfUnprovisionedVolteSims$delegate.getValue();
                VivoRfPostbootResult vivoRfPostbootResult10 = (VivoRfPostbootResult) mainViewModel.vivoRfPostbootResult$delegate.getValue();
                if (mainViewModel.getVivoRfPendingRecipe() != null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                VivoRfHistoryEligibility vivoRfHistoryEligibility10 = mainViewModel.getVivoRfHistoryEligibility();
                boolean zBooleanValue2111119 = ((Boolean) mainViewModel.vivoRfCandidateAvailable$delegate.getValue()).booleanValue();
                VivoZaloAudioFixResult vivoZaloAudioFixResult10 = (VivoZaloAudioFixResult) mainViewModel.vivoZaloAudioResult$delegate.getValue();
                VivoDeviceNoticeFixResult vivoDeviceNoticeFixResult10 = (VivoDeviceNoticeFixResult) mainViewModel.vivoDeviceNoticeResult$delegate.getValue();
                String str31111112 = (String) mainViewModel.vivoDeviceNoticeInitMode$delegate.getValue();
                ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState10 = mainViewModel.bootElapsedMillis$delegate;
                if (!mainViewModel.getProfile().getVivoDeviceNotice()) {
                    i6 = 0;
                } else {
                    i6 = 0;
                }
                return new WorkflowState(info5, profile3, availableProfiles3, str2110, str2111, str2112, str2113, size4, j, screen3, str4, z6, checks3, access3, serviceReceipt3, activationBusy3, zBooleanValue39, str2114, zBooleanValue310, strResolve37, strResolve38, offer3, offers3, r60, strResolve39, appUpdate3, z7, zBooleanValue311, updateDownloading3, running3, updateStage3, longValue19, canCancelUpdate3, strResolve310, list24, longValue110, checksBusy3, longValue111, strResolve311, deviceWritesEnabled3, r80, z112, z8, z113, z2110, allOk3, busy3, workerRunning3, workerObservation3, strResolve1110, z2115, r91, z2111, z2112, z2113, z2116, engineResume3, z2117, z2118, completionBoot3, str2117, str2116, list25, packageReady3, r104, wipeData5, zBooleanValue317, rescueEnabled3, z2119, simLockState3, z3118, simLockConfirmed3, zBooleanValue125, zBooleanValue126, strResolve1112, connectionReady3, z9, true, connectionSetup3, str2118, str2119, connectPortInput3, connectionBusy3, strResolve1116, strResolve1113, strResolve1114, strResolve1115, rootProbed3, j4, rootBusy3, longValue112, strResolve1117, list26, floatValue3, intValue7, strResolve1118, strResolve1119, f3, intValue8, list27, l5, longValue113, ueInstallPercent3, downloadState3, intValue9, longValue114, longValue115, longValue116, zBooleanValue127, str323, uiTextCustomer3, kind3, errorSource, str324, canChangeLanguage3, strResolve312, zBooleanValue312, strResolve313, zBooleanValue313, zBooleanValue314, zBooleanValue315, zBooleanValue316, str2115, strResolve1111, z2114, strResolve2120, zBooleanValue128, z3119, str325, l6, zBooleanValue129, strResolve21110, z10, reporting5, strResolve21114, reportCode10, r182, zBooleanValue1111110, ticketCardState, liveDebugSession11, remoteLabInvite2, list1118, hidden, keepRefusal11, z11, ueKernelMismatch10, upgradeHint, ueCatalogLive10, ueKernelRoots10, vivoLiveFullRoot10, zBooleanValue1111112, ui10, z31115, zBooleanValue1111113, vivoSatGpsConfirmed10, vivoStage2PostbootResult10, zBooleanValue1111114, zBooleanValue2111114, str3111118, set11, rfAppliedRev10, vivoRfAiDiagRunning10, vivoRfAiDiagId10, str3111119, iIntValue1110, zBooleanValue2111115, str31111110, str31111111, zBooleanValue2111116, strResolve21116, list11112, list11113, vivoRfPendingUserPrompt10, vivoRfVerifySummary10, iIntValue1111, zBooleanValue2111117, vivoRfFollowUpBusy10, vivoRfCanFollowUp10, iIntValue1112, zBooleanValue2111118, list11114, vivoRfPostbootResult10, z12, vivoRfHistoryEligibility10, zBooleanValue2111119, vivoZaloAudioFixResult10, vivoDeviceNoticeFixResult10, str31111112, i6, mainViewModel.getVivoGnssQuickFixResult(), ((Boolean) mainViewModel.vivoGnssQuickFixRunning$delegate.getValue()).booleanValue(), UiTextKt.customer((UiText) mainViewModel.vivoGnssQuickFixError$delegate.getValue()).resolve(context), reversibleFlowSession.getHasRfOriginRecord(), reversibleFlowSession.getUserRevertedToStock(), ((Boolean) mainViewModel.vivoGnssCardSelected$delegate.getValue()).booleanValue(), (String) mainViewModel.vivoGnssMethod$delegate.getValue(), ((Boolean) mainViewModel.vivoGnssColdReset$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoGnssIsolateCarGps$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoGnssDeepRevert$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoDeepGnssCandidateAvailable$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoDeepGnssStepAdvanceReady$delegate.getValue()).booleanValue());
            }
            i2 = 15;
            r8 = 0;
            i3 = 0;
            uiText3 = new UiText(i3, (List) r8, (String) r8, i2);
            String strResolve21117 = UiTextKt.customer(uiText3).resolve(context);
            reportResult2 = (ReportResult) parcelableSnapshotMutableState.getValue();
            if (reportResult2 == null) {
                z10 = false;
            } else {
                z10 = false;
            }
            List list11115 = (List) jobReconciler.logs$delegate.getValue();
            boolean reporting6 = mainViewModel.getReporting();
            reportResult3 = (ReportResult) parcelableSnapshotMutableState2.getValue();
            if (reportResult3 != null) {
                if (Intrinsics.areEqual(reportResult3.context, mainViewModel.getReportContext())) {
                    uiText4 = reportResult3.message;
                    i4 = 15;
                    r9 = 0;
                    i5 = 0;
                } else {
                    i4 = 15;
                    r9 = 0;
                    i5 = 0;
                    uiText4 = new UiText(i5, (List) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), i4);
                }
                if (uiText4 == null) {
                }
                String strResolve21118 = UiTextKt.customer(uiText4).resolve(context);
                String reportCode11 = mainViewModel.getReportCode();
                reportResult4 = (ReportResult) parcelableSnapshotMutableState2.getValue();
                if (reportResult4 == null) {
                    r182 = i5;
                } else {
                    r182 = i5;
                }
                boolean zBooleanValue1111115 = ((Boolean) mainViewModel.reportContactPending$delegate.getValue()).booleanValue();
                ticket = mainViewModel.getTicket();
                if (ticket != null) {
                    String str31111113 = ticket.code;
                    boolean z31116 = ticket.support;
                    TicketStatus ticketStatus12 = mainViewModel.getTicketStatus();
                    boolean zBooleanValue1111116 = ((Boolean) mainViewModel.ticketReplying$delegate.getValue()).booleanValue();
                    String strResolve21119 = UiTextKt.customer((UiText) mainViewModel.ticketReplyError$delegate.getValue()).resolve(context);
                    boolean z31117 = !Intrinsics.areEqual(ticket.token, StringsKt__StringsJVMKt.repeat(48, "0"));
                    strResolve21119.getClass();
                    TicketCardState ticketCardState12 = new TicketCardState();
                    ticketCardState12.code = str31111113;
                    ticketCardState12.support = z31116;
                    ticketCardState12.status = ticketStatus12;
                    ticketCardState12.replying = zBooleanValue1111116;
                    ticketCardState12.replyError = strResolve21119;
                    ticketCardState12.canReply = z31117;
                    VarHandle.storeStoreFence();
                    ticketCardState = ticketCardState12;
                } else {
                    ticketCardState = null;
                }
                DebugSessionView liveDebugSession12 = mainViewModel.getLiveDebugSession();
                liveDebugSession = mainViewModel.getLiveDebugSession();
                if (liveDebugSession != null) {
                    ticketStatus = mainViewModel.getTicketStatus();
                    if (ticketStatus != null) {
                        remoteLabInvite = ticketStatus.remoteLabInvite;
                    } else {
                        remoteLabInvite = null;
                    }
                } else {
                    ticketStatus = mainViewModel.getTicketStatus();
                    if (ticketStatus != null) {
                        remoteLabInvite = ticketStatus.remoteLabInvite;
                    } else {
                        remoteLabInvite = null;
                    }
                }
                if (remoteLabInvite != null) {
                    long jCurrentTimeMillis11 = System.currentTimeMillis();
                    if (remoteLabInvite.connected) {
                        remoteLabInvite2 = null;
                    } else {
                        remoteLabInvite2 = null;
                    }
                } else {
                    remoteLabInvite2 = null;
                }
                keepRefusal = mainViewModel.getKeepRefusal();
                if (keepRefusal == null) {
                    hidden = null;
                } else {
                    if (!Intrinsics.areEqual(keepRefusal.first, mainViewModel.getProfile().hash)) {
                        keepRefusal = null;
                    }
                    if (keepRefusal != null) {
                        hidden = (KeepGate.Result.Hidden) keepRefusal.second;
                    } else {
                        hidden = null;
                    }
                }
                Pair keepRefusal12 = mainViewModel.getKeepRefusal();
                if (((UeKernelMismatch) derivedSnapshotState.getValue()) != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                UeKernelMismatch ueKernelMismatch11 = (UeKernelMismatch) derivedSnapshotState.getValue();
                boolean ueCatalogLive11 = mainViewModel.getUeCatalogLive();
                List ueKernelRoots11 = mainViewModel.getUeKernelRoots();
                boolean vivoLiveFullRoot11 = mainViewModel.getVivoLiveFullRoot();
                boolean zBooleanValue1111117 = ((Boolean) mainViewModel.keepCleanupDone$delegate.getValue()).booleanValue();
                ReversibleFlowUi ui11 = reversibleFlowSession.getUi();
                boolean z31118 = sessionDiskSnapshot.vivoPostFixRetryable;
                boolean zBooleanValue1111118 = ((Boolean) mainViewModel.vivoArbConfirmed$delegate.getValue()).booleanValue();
                boolean vivoSatGpsConfirmed11 = mainViewModel.getVivoSatGpsConfirmed();
                VivoStage2PostbootResult vivoStage2PostbootResult11 = (VivoStage2PostbootResult) mainViewModel.vivoStage2PostbootCheck$delegate.getValue();
                boolean zBooleanValue1111119 = ((Boolean) mainViewModel.vivoStage2PostbootChecking$delegate.getValue()).booleanValue();
                boolean zBooleanValue21111110 = ((Boolean) mainViewModel.vivoStage2Ea56Missing$delegate.getValue()).booleanValue();
                String str31111114 = (String) mainViewModel.vivoRfUserSymptom$delegate.getValue();
                Set set12 = (Set) mainViewModel.vivoRfOtaB28Models$delegate.getValue();
                int rfAppliedRev11 = reversibleFlowSession.getRfAppliedRev();
                boolean vivoRfAiDiagRunning11 = mainViewModel.getVivoRfAiDiagRunning();
                String vivoRfAiDiagId11 = mainViewModel.getVivoRfAiDiagId();
                String str31111115 = (String) mainViewModel.vivoRfAiDiagStatus$delegate.getValue();
                int iIntValue1113 = ((Number) mainViewModel.vivoRfAiDiagRound$delegate.getValue()).intValue();
                boolean zBooleanValue21111111 = ((Boolean) mainViewModel.vivoRfVoiceCallConsent$delegate.getValue()).booleanValue();
                String str31111116 = (String) mainViewModel.vivoRfAiDiagCategory$delegate.getValue();
                String str31111117 = (String) mainViewModel.vivoRfAiDiagSummary$delegate.getValue();
                boolean zBooleanValue21111112 = ((Boolean) mainViewModel.vivoRfEscalationRecommended$delegate.getValue()).booleanValue();
                String strResolve211110 = UiTextKt.customer((UiText) mainViewModel.vivoRfAiDiagError$delegate.getValue()).resolve(context);
                List list11116 = (List) mainViewModel.vivoRfLiveLogs$delegate.getValue();
                List list11117 = (List) mainViewModel.vivoRfChatMessages$delegate.getValue();
                VivoRfPendingUserPrompt vivoRfPendingUserPrompt11 = (VivoRfPendingUserPrompt) mainViewModel.vivoRfPendingPrompt$delegate.getValue();
                VivoRfVerifySummary vivoRfVerifySummary11 = (VivoRfVerifySummary) mainViewModel.vivoRfVerifySummary$delegate.getValue();
                int iIntValue1114 = ((Number) mainViewModel.vivoRfVerifyRemainingSec$delegate.getValue()).intValue();
                boolean zBooleanValue21111113 = ((Boolean) mainViewModel.vivoRfQuickRecheckRunning$delegate.getValue()).booleanValue();
                boolean vivoRfFollowUpBusy11 = mainViewModel.getVivoRfFollowUpBusy();
                boolean vivoRfCanFollowUp11 = mainViewModel.getVivoRfCanFollowUp();
                int iIntValue1115 = ((Number) mainViewModel.vivoRfFollowUpRemaining$delegate.getValue()).intValue();
                boolean zBooleanValue21111114 = ((Boolean) mainViewModel.vivoRfTelemetryDegraded$delegate.getValue()).booleanValue();
                List list11118 = (List) mainViewModel.vivoRfUnprovisionedVolteSims$delegate.getValue();
                VivoRfPostbootResult vivoRfPostbootResult11 = (VivoRfPostbootResult) mainViewModel.vivoRfPostbootResult$delegate.getValue();
                if (mainViewModel.getVivoRfPendingRecipe() != null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                VivoRfHistoryEligibility vivoRfHistoryEligibility11 = mainViewModel.getVivoRfHistoryEligibility();
                boolean zBooleanValue21111115 = ((Boolean) mainViewModel.vivoRfCandidateAvailable$delegate.getValue()).booleanValue();
                VivoZaloAudioFixResult vivoZaloAudioFixResult11 = (VivoZaloAudioFixResult) mainViewModel.vivoZaloAudioResult$delegate.getValue();
                VivoDeviceNoticeFixResult vivoDeviceNoticeFixResult11 = (VivoDeviceNoticeFixResult) mainViewModel.vivoDeviceNoticeResult$delegate.getValue();
                String str31111118 = (String) mainViewModel.vivoDeviceNoticeInitMode$delegate.getValue();
                ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState11 = mainViewModel.bootElapsedMillis$delegate;
                if (!mainViewModel.getProfile().getVivoDeviceNotice()) {
                    i6 = 0;
                } else {
                    i6 = 0;
                }
                return new WorkflowState(info5, profile3, availableProfiles3, str2110, str2111, str2112, str2113, size4, j, screen3, str4, z6, checks3, access3, serviceReceipt3, activationBusy3, zBooleanValue39, str2114, zBooleanValue310, strResolve37, strResolve38, offer3, offers3, r60, strResolve39, appUpdate3, z7, zBooleanValue311, updateDownloading3, running3, updateStage3, longValue19, canCancelUpdate3, strResolve310, list24, longValue110, checksBusy3, longValue111, strResolve311, deviceWritesEnabled3, r80, z112, z8, z113, z2110, allOk3, busy3, workerRunning3, workerObservation3, strResolve1110, z2115, r91, z2111, z2112, z2113, z2116, engineResume3, z2117, z2118, completionBoot3, str2117, str2116, list25, packageReady3, r104, wipeData5, zBooleanValue317, rescueEnabled3, z2119, simLockState3, z3118, simLockConfirmed3, zBooleanValue125, zBooleanValue126, strResolve1112, connectionReady3, z9, true, connectionSetup3, str2118, str2119, connectPortInput3, connectionBusy3, strResolve1116, strResolve1113, strResolve1114, strResolve1115, rootProbed3, j4, rootBusy3, longValue112, strResolve1117, list26, floatValue3, intValue7, strResolve1118, strResolve1119, f3, intValue8, list27, l5, longValue113, ueInstallPercent3, downloadState3, intValue9, longValue114, longValue115, longValue116, zBooleanValue127, str323, uiTextCustomer3, kind3, errorSource, str324, canChangeLanguage3, strResolve312, zBooleanValue312, strResolve313, zBooleanValue313, zBooleanValue314, zBooleanValue315, zBooleanValue316, str2115, strResolve1111, z2114, strResolve2120, zBooleanValue128, z3119, str325, l6, zBooleanValue129, strResolve21117, z10, reporting6, strResolve21118, reportCode11, r182, zBooleanValue1111115, ticketCardState, liveDebugSession12, remoteLabInvite2, list11115, hidden, keepRefusal12, z11, ueKernelMismatch11, upgradeHint, ueCatalogLive11, ueKernelRoots11, vivoLiveFullRoot11, zBooleanValue1111117, ui11, z31118, zBooleanValue1111118, vivoSatGpsConfirmed11, vivoStage2PostbootResult11, zBooleanValue1111119, zBooleanValue21111110, str31111114, set12, rfAppliedRev11, vivoRfAiDiagRunning11, vivoRfAiDiagId11, str31111115, iIntValue1113, zBooleanValue21111111, str31111116, str31111117, zBooleanValue21111112, strResolve211110, list11116, list11117, vivoRfPendingUserPrompt11, vivoRfVerifySummary11, iIntValue1114, zBooleanValue21111113, vivoRfFollowUpBusy11, vivoRfCanFollowUp11, iIntValue1115, zBooleanValue21111114, list11118, vivoRfPostbootResult11, z12, vivoRfHistoryEligibility11, zBooleanValue21111115, vivoZaloAudioFixResult11, vivoDeviceNoticeFixResult11, str31111118, i6, mainViewModel.getVivoGnssQuickFixResult(), ((Boolean) mainViewModel.vivoGnssQuickFixRunning$delegate.getValue()).booleanValue(), UiTextKt.customer((UiText) mainViewModel.vivoGnssQuickFixError$delegate.getValue()).resolve(context), reversibleFlowSession.getHasRfOriginRecord(), reversibleFlowSession.getUserRevertedToStock(), ((Boolean) mainViewModel.vivoGnssCardSelected$delegate.getValue()).booleanValue(), (String) mainViewModel.vivoGnssMethod$delegate.getValue(), ((Boolean) mainViewModel.vivoGnssColdReset$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoGnssIsolateCarGps$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoGnssDeepRevert$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoDeepGnssCandidateAvailable$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoDeepGnssStepAdvanceReady$delegate.getValue()).booleanValue());
            }
            i4 = 15;
            r9 = 0;
            i5 = 0;
            uiText4 = new UiText(i5, (List) r9, (String) r9, i4);
            String strResolve211111 = UiTextKt.customer(uiText4).resolve(context);
            String reportCode12 = mainViewModel.getReportCode();
            reportResult4 = (ReportResult) parcelableSnapshotMutableState2.getValue();
            if (reportResult4 == null) {
                r182 = i5;
            } else {
                r182 = i5;
            }
            boolean zBooleanValue11111110 = ((Boolean) mainViewModel.reportContactPending$delegate.getValue()).booleanValue();
            ticket = mainViewModel.getTicket();
            if (ticket != null) {
                String str31111119 = ticket.code;
                boolean z31119 = ticket.support;
                TicketStatus ticketStatus13 = mainViewModel.getTicketStatus();
                boolean zBooleanValue11111111 = ((Boolean) mainViewModel.ticketReplying$delegate.getValue()).booleanValue();
                String strResolve211112 = UiTextKt.customer((UiText) mainViewModel.ticketReplyError$delegate.getValue()).resolve(context);
                boolean z311110 = !Intrinsics.areEqual(ticket.token, StringsKt__StringsJVMKt.repeat(48, "0"));
                strResolve211112.getClass();
                TicketCardState ticketCardState13 = new TicketCardState();
                ticketCardState13.code = str31111119;
                ticketCardState13.support = z31119;
                ticketCardState13.status = ticketStatus13;
                ticketCardState13.replying = zBooleanValue11111111;
                ticketCardState13.replyError = strResolve211112;
                ticketCardState13.canReply = z311110;
                VarHandle.storeStoreFence();
                ticketCardState = ticketCardState13;
            } else {
                ticketCardState = null;
            }
            DebugSessionView liveDebugSession13 = mainViewModel.getLiveDebugSession();
            liveDebugSession = mainViewModel.getLiveDebugSession();
            if (liveDebugSession != null) {
                ticketStatus = mainViewModel.getTicketStatus();
                if (ticketStatus != null) {
                    remoteLabInvite = ticketStatus.remoteLabInvite;
                } else {
                    remoteLabInvite = null;
                }
            } else {
                ticketStatus = mainViewModel.getTicketStatus();
                if (ticketStatus != null) {
                    remoteLabInvite = ticketStatus.remoteLabInvite;
                } else {
                    remoteLabInvite = null;
                }
            }
            if (remoteLabInvite != null) {
                long jCurrentTimeMillis12 = System.currentTimeMillis();
                if (remoteLabInvite.connected) {
                    remoteLabInvite2 = null;
                } else {
                    remoteLabInvite2 = null;
                }
            } else {
                remoteLabInvite2 = null;
            }
            keepRefusal = mainViewModel.getKeepRefusal();
            if (keepRefusal == null) {
                hidden = null;
            } else {
                if (!Intrinsics.areEqual(keepRefusal.first, mainViewModel.getProfile().hash)) {
                    keepRefusal = null;
                }
                if (keepRefusal != null) {
                    hidden = (KeepGate.Result.Hidden) keepRefusal.second;
                } else {
                    hidden = null;
                }
            }
            Pair keepRefusal13 = mainViewModel.getKeepRefusal();
            if (((UeKernelMismatch) derivedSnapshotState.getValue()) != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            UeKernelMismatch ueKernelMismatch12 = (UeKernelMismatch) derivedSnapshotState.getValue();
            boolean ueCatalogLive12 = mainViewModel.getUeCatalogLive();
            List ueKernelRoots12 = mainViewModel.getUeKernelRoots();
            boolean vivoLiveFullRoot12 = mainViewModel.getVivoLiveFullRoot();
            boolean zBooleanValue11111112 = ((Boolean) mainViewModel.keepCleanupDone$delegate.getValue()).booleanValue();
            ReversibleFlowUi ui12 = reversibleFlowSession.getUi();
            boolean z311111 = sessionDiskSnapshot.vivoPostFixRetryable;
            boolean zBooleanValue11111113 = ((Boolean) mainViewModel.vivoArbConfirmed$delegate.getValue()).booleanValue();
            boolean vivoSatGpsConfirmed12 = mainViewModel.getVivoSatGpsConfirmed();
            VivoStage2PostbootResult vivoStage2PostbootResult12 = (VivoStage2PostbootResult) mainViewModel.vivoStage2PostbootCheck$delegate.getValue();
            boolean zBooleanValue11111114 = ((Boolean) mainViewModel.vivoStage2PostbootChecking$delegate.getValue()).booleanValue();
            boolean zBooleanValue21111116 = ((Boolean) mainViewModel.vivoStage2Ea56Missing$delegate.getValue()).booleanValue();
            String str311111110 = (String) mainViewModel.vivoRfUserSymptom$delegate.getValue();
            Set set13 = (Set) mainViewModel.vivoRfOtaB28Models$delegate.getValue();
            int rfAppliedRev12 = reversibleFlowSession.getRfAppliedRev();
            boolean vivoRfAiDiagRunning12 = mainViewModel.getVivoRfAiDiagRunning();
            String vivoRfAiDiagId12 = mainViewModel.getVivoRfAiDiagId();
            String str311111111 = (String) mainViewModel.vivoRfAiDiagStatus$delegate.getValue();
            int iIntValue1116 = ((Number) mainViewModel.vivoRfAiDiagRound$delegate.getValue()).intValue();
            boolean zBooleanValue21111117 = ((Boolean) mainViewModel.vivoRfVoiceCallConsent$delegate.getValue()).booleanValue();
            String str311111112 = (String) mainViewModel.vivoRfAiDiagCategory$delegate.getValue();
            String str311111113 = (String) mainViewModel.vivoRfAiDiagSummary$delegate.getValue();
            boolean zBooleanValue21111118 = ((Boolean) mainViewModel.vivoRfEscalationRecommended$delegate.getValue()).booleanValue();
            String strResolve211113 = UiTextKt.customer((UiText) mainViewModel.vivoRfAiDiagError$delegate.getValue()).resolve(context);
            List list11119 = (List) mainViewModel.vivoRfLiveLogs$delegate.getValue();
            List list111110 = (List) mainViewModel.vivoRfChatMessages$delegate.getValue();
            VivoRfPendingUserPrompt vivoRfPendingUserPrompt12 = (VivoRfPendingUserPrompt) mainViewModel.vivoRfPendingPrompt$delegate.getValue();
            VivoRfVerifySummary vivoRfVerifySummary12 = (VivoRfVerifySummary) mainViewModel.vivoRfVerifySummary$delegate.getValue();
            int iIntValue1117 = ((Number) mainViewModel.vivoRfVerifyRemainingSec$delegate.getValue()).intValue();
            boolean zBooleanValue21111119 = ((Boolean) mainViewModel.vivoRfQuickRecheckRunning$delegate.getValue()).booleanValue();
            boolean vivoRfFollowUpBusy12 = mainViewModel.getVivoRfFollowUpBusy();
            boolean vivoRfCanFollowUp12 = mainViewModel.getVivoRfCanFollowUp();
            int iIntValue1118 = ((Number) mainViewModel.vivoRfFollowUpRemaining$delegate.getValue()).intValue();
            boolean zBooleanValue211111110 = ((Boolean) mainViewModel.vivoRfTelemetryDegraded$delegate.getValue()).booleanValue();
            List list111111 = (List) mainViewModel.vivoRfUnprovisionedVolteSims$delegate.getValue();
            VivoRfPostbootResult vivoRfPostbootResult12 = (VivoRfPostbootResult) mainViewModel.vivoRfPostbootResult$delegate.getValue();
            if (mainViewModel.getVivoRfPendingRecipe() != null) {
                z12 = true;
            } else {
                z12 = false;
            }
            VivoRfHistoryEligibility vivoRfHistoryEligibility12 = mainViewModel.getVivoRfHistoryEligibility();
            boolean zBooleanValue211111111 = ((Boolean) mainViewModel.vivoRfCandidateAvailable$delegate.getValue()).booleanValue();
            VivoZaloAudioFixResult vivoZaloAudioFixResult12 = (VivoZaloAudioFixResult) mainViewModel.vivoZaloAudioResult$delegate.getValue();
            VivoDeviceNoticeFixResult vivoDeviceNoticeFixResult12 = (VivoDeviceNoticeFixResult) mainViewModel.vivoDeviceNoticeResult$delegate.getValue();
            String str311111114 = (String) mainViewModel.vivoDeviceNoticeInitMode$delegate.getValue();
            ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState12 = mainViewModel.bootElapsedMillis$delegate;
            if (!mainViewModel.getProfile().getVivoDeviceNotice()) {
                i6 = 0;
            } else {
                i6 = 0;
            }
            return new WorkflowState(info5, profile3, availableProfiles3, str2110, str2111, str2112, str2113, size4, j, screen3, str4, z6, checks3, access3, serviceReceipt3, activationBusy3, zBooleanValue39, str2114, zBooleanValue310, strResolve37, strResolve38, offer3, offers3, r60, strResolve39, appUpdate3, z7, zBooleanValue311, updateDownloading3, running3, updateStage3, longValue19, canCancelUpdate3, strResolve310, list24, longValue110, checksBusy3, longValue111, strResolve311, deviceWritesEnabled3, r80, z112, z8, z113, z2110, allOk3, busy3, workerRunning3, workerObservation3, strResolve1110, z2115, r91, z2111, z2112, z2113, z2116, engineResume3, z2117, z2118, completionBoot3, str2117, str2116, list25, packageReady3, r104, wipeData5, zBooleanValue317, rescueEnabled3, z2119, simLockState3, z3118, simLockConfirmed3, zBooleanValue125, zBooleanValue126, strResolve1112, connectionReady3, z9, true, connectionSetup3, str2118, str2119, connectPortInput3, connectionBusy3, strResolve1116, strResolve1113, strResolve1114, strResolve1115, rootProbed3, j4, rootBusy3, longValue112, strResolve1117, list26, floatValue3, intValue7, strResolve1118, strResolve1119, f3, intValue8, list27, l5, longValue113, ueInstallPercent3, downloadState3, intValue9, longValue114, longValue115, longValue116, zBooleanValue127, str323, uiTextCustomer3, kind3, errorSource, str324, canChangeLanguage3, strResolve312, zBooleanValue312, strResolve313, zBooleanValue313, zBooleanValue314, zBooleanValue315, zBooleanValue316, str2115, strResolve1111, z2114, strResolve2120, zBooleanValue128, z3119, str325, l6, zBooleanValue129, strResolve21117, z10, reporting6, strResolve211111, reportCode12, r182, zBooleanValue11111110, ticketCardState, liveDebugSession13, remoteLabInvite2, list11115, hidden, keepRefusal13, z11, ueKernelMismatch12, upgradeHint, ueCatalogLive12, ueKernelRoots12, vivoLiveFullRoot12, zBooleanValue11111112, ui12, z311111, zBooleanValue11111113, vivoSatGpsConfirmed12, vivoStage2PostbootResult12, zBooleanValue11111114, zBooleanValue21111116, str311111110, set13, rfAppliedRev12, vivoRfAiDiagRunning12, vivoRfAiDiagId12, str311111111, iIntValue1116, zBooleanValue21111117, str311111112, str311111113, zBooleanValue21111118, strResolve211113, list11119, list111110, vivoRfPendingUserPrompt12, vivoRfVerifySummary12, iIntValue1117, zBooleanValue21111119, vivoRfFollowUpBusy12, vivoRfCanFollowUp12, iIntValue1118, zBooleanValue211111110, list111111, vivoRfPostbootResult12, z12, vivoRfHistoryEligibility12, zBooleanValue211111111, vivoZaloAudioFixResult12, vivoDeviceNoticeFixResult12, str311111114, i6, mainViewModel.getVivoGnssQuickFixResult(), ((Boolean) mainViewModel.vivoGnssQuickFixRunning$delegate.getValue()).booleanValue(), UiTextKt.customer((UiText) mainViewModel.vivoGnssQuickFixError$delegate.getValue()).resolve(context), reversibleFlowSession.getHasRfOriginRecord(), reversibleFlowSession.getUserRevertedToStock(), ((Boolean) mainViewModel.vivoGnssCardSelected$delegate.getValue()).booleanValue(), (String) mainViewModel.vivoGnssMethod$delegate.getValue(), ((Boolean) mainViewModel.vivoGnssColdReset$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoGnssIsolateCarGps$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoGnssDeepRevert$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoDeepGnssCandidateAvailable$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoDeepGnssStepAdvanceReady$delegate.getValue()).booleanValue());
        }
        i = 0;
        if (mainViewModel.getUeCatalogLive()) {
            parcelableSnapshotMutableState = parcelableSnapshotMutableState3;
            z = z14;
            z2 = z15;
            upgradeHint = null;
        } else {
            parcelableSnapshotMutableState = parcelableSnapshotMutableState3;
            z = z14;
            z2 = z15;
            upgradeHint = null;
        }
        DeviceInfo info6 = mainViewModel.getInfo();
        RomProfile profile4 = mainViewModel.getProfile();
        List availableProfiles4 = mainViewModel.getAvailableProfiles();
        receipt = mainViewModel.getReceipt();
        if (receipt != null) {
            str = mainViewModel.getInfo().version;
        } else {
            str = mainViewModel.getInfo().version;
        }
        String str21110 = str;
        if (mainViewModel.getProfile().copiesDevice) {
            receipt2 = mainViewModel.getReceipt();
            if (receipt2 != null) {
                str2 = mainViewModel.getInfo().version;
            } else {
                str2 = mainViewModel.getInfo().version;
            }
        } else {
            receipt2 = mainViewModel.getReceipt();
            if (receipt2 != null) {
                str2 = mainViewModel.getInfo().version;
            } else {
                str2 = mainViewModel.getInfo().version;
            }
        }
        String str21111 = str2;
        String str21112 = sessionProjectionCurrentSessionView$app.sourceSlot;
        String str21113 = sessionProjectionCurrentSessionView$app.targetSlot;
        receipt3 = mainViewModel.getReceipt();
        if (receipt3 != null) {
            list = mainViewModel.getProfile().images;
        } else {
            list = mainViewModel.getProfile().images;
        }
        int size5 = list.size();
        receipt4 = mainViewModel.getReceipt();
        if (receipt4 != null) {
            list2 = mainViewModel.getProfile().images;
        } else {
            list2 = mainViewModel.getProfile().images;
        }
        it = list2.iterator();
        j = 0;
        while (it.hasNext()) {
            j += ((RomImage) it.next()).bytes;
        }
        Screen screen4 = mainViewModel.getScreen();
        str3 = sessionDiskSnapshot.jobName;
        z3 = sessionProjectionCurrentSessionView$app.preservationReviewPending;
        List checks4 = mainViewModel.getChecks();
        Access access4 = mainViewModel.getAccess();
        ServiceReceipt serviceReceipt4 = mainViewModel.getServiceReceipt();
        boolean activationBusy4 = mainViewModel.getActivationBusy();
        boolean zBooleanValue318 = ((Boolean) mainViewModel.activationPolling$delegate.getValue()).booleanValue();
        String str21114 = (String) mainViewModel.recoveryDisplay$delegate.getValue();
        boolean zBooleanValue319 = ((Boolean) mainViewModel.accessRecoveryBlocked$delegate.getValue()).booleanValue();
        String strResolve314 = UiTextKt.customer((UiText) mainViewModel.accessRecoveryNotice$delegate.getValue()).resolve(context);
        String strResolve315 = UiTextKt.customer((UiText) mainViewModel.recoverySaveStatus$delegate.getValue()).resolve(context);
        ServiceOffer offer4 = mainViewModel.getOffer();
        List offers4 = mainViewModel.getOffers();
        if (((Boolean) mainViewModel.catalogLoading$delegate.getValue()).booleanValue()) {
            r60 = 1;
        } else {
            r60 = 1;
        }
        String strResolve316 = UiTextKt.customer((UiText) mainViewModel.catalogError$delegate.getValue()).resolve(context);
        AppUpdate appUpdate4 = (AppUpdate) mainViewModel.appUpdate$delegate.getValue();
        z4 = sessionProjectionCurrentSessionView$app.canUpdateApp;
        boolean zBooleanValue3110 = ((Boolean) mainViewModel.updateChecking$delegate.getValue()).booleanValue();
        boolean updateDownloading4 = mainViewModel.getUpdateDownloading();
        boolean running4 = ApkInstaller.getRunning();
        String strResolve317 = UiTextKt.customer((UiText) mainViewModel.updateStatus$delegate.getValue()).resolve(context);
        UpdateStage updateStage4 = mainViewModel.getUpdateStage();
        long longValue117 = mainViewModel.updateDownloadedBytes$delegate.getLongValue();
        boolean canCancelUpdate4 = mainViewModel.getCanCancelUpdate();
        List list28 = (List) mainViewModel.basicChecks$delegate.getValue();
        long longValue118 = mainViewModel.downloadBytes$delegate.getLongValue();
        boolean checksBusy4 = mainViewModel.getChecksBusy();
        long longValue119 = mainViewModel.paymentCheckedAt$delegate.getLongValue();
        String strResolve318 = UiTextKt.customer(errorState.get(ErrorSource.Payment)).resolve(context);
        boolean deviceWritesEnabled4 = mainViewModel.getDeviceWritesEnabled();
        if (mainViewModel.getProfile().getKeepLab()) {
        }
        z5 = sessionProjectionCurrentSessionView$app.supported;
        boolean canChangeLanguage4 = mainViewModel.getCanChangeLanguage();
        String strResolve319 = UiTextKt.customer((UiText) mainViewModel.temporaryRootStatus$delegate.getValue()).resolve(context);
        boolean zBooleanValue3111 = ((Boolean) mainViewModel.temporaryRootReady$delegate.getValue()).booleanValue();
        String strResolve3110 = UiTextKt.customer((UiText) mainViewModel.photosAiLabelStatus$delegate.getValue()).resolve(context);
        boolean zBooleanValue3112 = ((Boolean) mainViewModel.photosAiLabelReady$delegate.getValue()).booleanValue();
        boolean zBooleanValue3113 = ((Boolean) mainViewModel.photosAiLabelApplied$delegate.getValue()).booleanValue();
        boolean zBooleanValue3114 = ((Boolean) mainViewModel.photosAiLabelInstalled$delegate.getValue()).booleanValue();
        boolean zBooleanValue3115 = ((Boolean) mainViewModel.photosAiLabelRootReady$delegate.getValue()).booleanValue();
        String str21115 = (String) mainViewModel.photosAiLabelApproval$delegate.getValue();
        boolean z114 = !mainViewModel.getProfile().preparationOnly;
        boolean z115 = sessionProjectionCurrentSessionView$app.canReplace;
        boolean z21110 = sessionProjectionCurrentSessionView$app.canRun;
        boolean allOk4 = mainViewModel.getAllOk();
        boolean busy4 = mainViewModel.getBusy();
        boolean workerRunning4 = mainViewModel.getWorkerRunning();
        WorkerObservation workerObservation4 = jobReconciler.getWorkerObservation();
        String strResolve11110 = UiTextKt.customer((UiText) mainViewModel.workerCheckFeedback$delegate.getValue()).resolve(context);
        if (z2) {
            r91 = 1;
        } else {
            r91 = 1;
        }
        boolean z21111 = sessionProjectionCurrentSessionView$app.interruptedRoot;
        boolean z21112 = sessionDiskSnapshot.completedSession;
        boolean z21113 = sessionDiskSnapshot.snapshotCleanupAllowed;
        String strResolve11111 = UiTextKt.customer((UiText) mainViewModel.bootDiagnosticStatus$delegate.getValue()).resolve(context);
        boolean z21114 = sessionDiskSnapshot.bootDiagnosticAttempted;
        boolean z21115 = sessionProjectionCurrentSessionView$app.workerAccessRecovery;
        CompletionBoot completionBoot4 = sessionProjectionCurrentSessionView$app.completionBoot;
        boolean z21116 = sessionDiskSnapshot.installCommitted;
        EngineResume engineResume4 = sessionDiskSnapshot.engineResume;
        boolean z21117 = sessionDiskSnapshot.engineCancelVisible;
        boolean z21118 = sessionDiskSnapshot.keepDataVerified;
        List list29 = (List) mainViewModel.keepUsers$delegate.getValue();
        String str21116 = (String) mainViewModel.keepArt$delegate.getValue();
        String str21117 = (String) mainViewModel.keepRecovery$delegate.getValue();
        boolean packageReady4 = mainViewModel.getPackageReady();
        if (mainViewModel.getReceipt() != null) {
            r104 = 1;
        } else {
            r104 = i;
        }
        boolean wipeData6 = mainViewModel.getWipeData();
        boolean zBooleanValue3116 = ((Boolean) mainViewModel.wipeAccepted$delegate.getValue()).booleanValue();
        boolean rescueEnabled4 = mainViewModel.getRescueEnabled();
        boolean z21119 = sessionProjectionCurrentSessionView$app.rescueEditable;
        boolean z31120 = mainViewModel.simFixDetected;
        boolean simLockConfirmed4 = mainViewModel.getSimLockConfirmed();
        SimLockState simLockState4 = (SimLockState) parcelableSnapshotMutableState4.getValue();
        boolean zBooleanValue1210 = ((Boolean) mainViewModel.simLockChecking$delegate.getValue()).booleanValue();
        boolean zBooleanValue1211 = ((Boolean) mainViewModel.simLockCheckFailed$delegate.getValue()).booleanValue();
        jSONObject = (JSONObject) mainViewModel.simPostboot$delegate.getValue();
        if (jSONObject != null) {
            String strOptString7 = jSONObject.optString("simState");
            strOptString7.getClass();
            str4 = str3;
            String strOptString8 = jSONObject.optString("network");
            strOptString8.getClass();
            z6 = z3;
            char[] cArr13 = new char[1];
            cArr13[i] = ',';
            List listSplit$default13 = StringsKt.split$default(strOptString8, cArr13);
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default13));
            it2 = listSplit$default13.iterator();
            while (it2.hasNext()) {
                arrayList.add(StringsKt.trim((String) it2.next()).toString());
            }
            char[] cArr14 = new char[1];
            cArr14[i] = ',';
            List listSplit$default14 = StringsKt.split$default(strOptString7, cArr14);
            arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default14));
            it3 = listSplit$default14.iterator();
            while (it3.hasNext()) {
                arrayList2.add(StringsKt.trim((String) it3.next()).toString());
            }
            arrayList3 = new ArrayList();
            size = arrayList2.size();
            z7 = z4;
            z8 = z5;
            i8 = i;
            i9 = i8;
            while (i9 < size) {
                obj = arrayList2.get(i9);
                i9++;
                i10 = i8 + 1;
                if (i8 >= 0) {
                    UnsignedKt.throwIndexOverflow();
                    throw null;
                }
                ArrayList arrayList9 = arrayList2;
                str5 = (String) obj;
                switch (str5.hashCode()) {
                    case -2053932840:
                        i11 = size;
                        if (str5.equals("PUK_REQUIRED")) {
                            uiTextText = UiTextKt.text(R.string.sim_card_locked, Integer.valueOf(i10));
                        } else {
                            uiTextText = UiTextKt.text(R.string.sim_card_checking, Integer.valueOf(i10));
                        }
                        break;
                    case -2044189691:
                        i11 = size;
                        if (str5.equals("LOADED")) {
                            str6 = (String) CollectionsKt.getOrNull(i8, arrayList);
                            if (str6 == null) {
                                if (StringsKt.isBlank(str6)) {
                                    str6 = null;
                                }
                                if (str6 != null) {
                                    uiTextText = UiTextKt.text(R.string.sim_card_ready, Integer.valueOf(i10));
                                } else {
                                    uiTextText = UiTextKt.text(R.string.sim_card_network, Integer.valueOf(i10), str6);
                                }
                            } else {
                                uiTextText = UiTextKt.text(R.string.sim_card_ready, Integer.valueOf(i10));
                            }
                        } else {
                            uiTextText = UiTextKt.text(R.string.sim_card_checking, Integer.valueOf(i10));
                        }
                        break;
                    case -1830845986:
                        i11 = size;
                        if (str5.equals("CARD_IO_ERROR")) {
                            uiTextText = UiTextKt.text(R.string.sim_card_error, Integer.valueOf(i10));
                        } else {
                            uiTextText = UiTextKt.text(R.string.sim_card_checking, Integer.valueOf(i10));
                        }
                        break;
                    case -1307708837:
                        i11 = size;
                        if (str5.equals("NETWORK_LOCKED")) {
                            uiTextText = UiTextKt.text(R.string.sim_card_locked, Integer.valueOf(i10));
                        } else {
                            uiTextText = UiTextKt.text(R.string.sim_card_checking, Integer.valueOf(i10));
                        }
                        break;
                    case 77848963:
                        i11 = size;
                        if (str5.equals("READY")) {
                            str6 = (String) CollectionsKt.getOrNull(i8, arrayList);
                            if (str6 == null) {
                                if (StringsKt.isBlank(str6)) {
                                    str6 = null;
                                }
                                if (str6 != null) {
                                    uiTextText = UiTextKt.text(R.string.sim_card_ready, Integer.valueOf(i10));
                                } else {
                                    uiTextText = UiTextKt.text(R.string.sim_card_network, Integer.valueOf(i10), str6);
                                }
                            } else {
                                uiTextText = UiTextKt.text(R.string.sim_card_ready, Integer.valueOf(i10));
                            }
                        } else {
                            uiTextText = UiTextKt.text(R.string.sim_card_checking, Integer.valueOf(i10));
                        }
                        break;
                    case 1599753450:
                        if (str5.equals("CARD_RESTRICTED")) {
                            i11 = size;
                            uiTextText = UiTextKt.text(R.string.sim_card_error, Integer.valueOf(i10));
                        } else {
                            i11 = size;
                            uiTextText = UiTextKt.text(R.string.sim_card_checking, Integer.valueOf(i10));
                        }
                        break;
                    case 1740073769:
                        if (str5.equals("PIN_REQUIRED")) {
                            i11 = size;
                            uiTextText = UiTextKt.text(R.string.sim_card_locked, Integer.valueOf(i10));
                        } else {
                            i11 = size;
                            uiTextText = UiTextKt.text(R.string.sim_card_checking, Integer.valueOf(i10));
                        }
                        break;
                    case 1924388665:
                        if (str5.equals("ABSENT")) {
                            i11 = size;
                            uiTextText = null;
                        } else {
                            i11 = size;
                            uiTextText = UiTextKt.text(R.string.sim_card_checking, Integer.valueOf(i10));
                        }
                        break;
                    default:
                        i11 = size;
                        uiTextText = UiTextKt.text(R.string.sim_card_checking, Integer.valueOf(i10));
                        break;
                }
                if (uiTextText != null) {
                    arrayList3.add(uiTextText);
                }
                size = i11;
                i8 = i10;
                arrayList2 = arrayList9;
            }
            it4 = arrayList3.iterator();
            if (it4.hasNext()) {
                next = null;
            } else {
                next = it4.next();
                while (it4.hasNext()) {
                    next = UiTextKt.text(R.string.sim_card_lines, (UiText) next, (UiText) it4.next());
                }
            }
            uiText2 = (UiText) next;
            if (uiText2 == null) {
                uiText2 = UiTextKt.text(R.string.sim_no_card, new Object[i]);
            }
        } else {
            str4 = str3;
            z6 = z3;
            z7 = z4;
            z8 = z5;
            uiText2 = new UiText(i, (List) null, (String) (0 == true ? 1 : 0), 15);
        }
        String strResolve11112 = UiTextKt.customer(uiText2).resolve(context);
        boolean connectionReady4 = mainViewModel.getConnectionReady();
        if (mainViewModel.getConnectionReady()) {
            int i24 = mainViewModel.bootCount;
            i7 = mainViewModel.connectedBoot;
            if (i7 >= 0) {
                z9 = false;
            } else {
                z9 = false;
            }
        } else {
            z9 = false;
        }
        String strResolve11113 = UiTextKt.customer((UiText) mainViewModel.connection$delegate.getValue()).resolve(context);
        String strResolve11114 = UiTextKt.customer(errorState.get(ErrorSource.Connection)).resolve(context);
        String strResolve11115 = UiTextKt.customer(errorState.get(ErrorSource.Permission)).resolve(context);
        ConnectionSetup connectionSetup4 = (ConnectionSetup) mainViewModel.connectionSetup$delegate.getValue();
        String str21118 = (String) mainViewModel.connectionCode$delegate.getValue();
        String str21119 = (String) mainViewModel.pairingPortInput$delegate.getValue();
        String connectPortInput4 = mainViewModel.getConnectPortInput();
        boolean connectionBusy4 = mainViewModel.getConnectionBusy();
        String strResolve11116 = UiTextKt.customer((UiText) mainViewModel.connectionStatus$delegate.getValue()).resolve(context);
        boolean rootProbed4 = mainViewModel.getRootProbed();
        long j5 = sessionProjectionCurrentSessionView$app.bootWaitSeconds;
        boolean rootBusy4 = mainViewModel.getRootBusy();
        long longValue1110 = mainViewModel.rootSeconds$delegate.getLongValue();
        String strResolve11117 = UiTextKt.customer((UiText) mainViewModel.rootStatus$delegate.getValue()).resolve(context);
        List list210 = (List) mainViewModel.rootLines$delegate.getValue();
        float floatValue4 = mainViewModel.progress$delegate.getFloatValue();
        int intValue10 = mainViewModel.flashStep$delegate.getIntValue();
        String strResolve11118 = UiTextKt.customer(mainViewModel.getStatus()).resolve(context);
        String strResolve11119 = UiTextKt.customer((UiText) mainViewModel.progressDetail$delegate.getValue()).resolve(context);
        Float f4 = (Float) mainViewModel.phaseProgress$delegate.getValue();
        int intValue11 = mainViewModel.imagesDone$delegate.getIntValue();
        List list211 = (List) mainViewModel.phaseRemaining$delegate.getValue();
        Long l7 = (Long) mainViewModel.totalRemaining$delegate.getValue();
        long longValue1111 = mainViewModel.flashElapsed$delegate.getLongValue();
        Integer ueInstallPercent4 = mainViewModel.getUeInstallPercent();
        DownloadState downloadState4 = mainViewModel.getDownloadState();
        int intValue12 = mainViewModel.prepStage$delegate.getIntValue();
        long longValue1112 = mainViewModel.prepDone$delegate.getLongValue();
        long longValue1113 = mainViewModel.prepTotal$delegate.getLongValue();
        long longValue1114 = mainViewModel.prepStartedAt$delegate.getLongValue();
        boolean zBooleanValue1212 = ((Boolean) mainViewModel.dryRunPassed$delegate.getValue()).booleanValue();
        if (uiText.isEmpty()) {
            strResolve = "";
        } else if (uiText.resource == 0) {
            strResolve = context.getString(R.string.error_generic);
            strResolve.getClass();
        } else {
            strResolve = UiTextKt.customer(uiText).resolve(context);
        }
        String str326 = strResolve;
        UiText uiTextCustomer4 = UiTextKt.customer(uiText);
        ErrorKind kind4 = uiText.getKind();
        current = errorState.getCurrent();
        if (current != null) {
            errorSource = current.source;
        } else {
            errorSource = null;
        }
        strResolve2 = uiText.raw;
        if (StringsKt.isBlank(strResolve2)) {
            strResolve2 = uiText.resolve(context);
        }
        String str327 = strResolve2;
        String strResolve2121 = UiTextKt.customer((UiText) mainViewModel.rebootStatus$delegate.getValue()).resolve(context);
        boolean zBooleanValue1213 = ((Boolean) mainViewModel.receiptWarning$delegate.getValue()).booleanValue();
        boolean z31121 = sessionProjectionCurrentSessionView$app.rebootPending;
        String str328 = (String) mainViewModel.importName$delegate.getValue();
        Long l8 = (Long) mainViewModel.importBytes$delegate.getValue();
        boolean zBooleanValue1214 = ((Boolean) mainViewModel.exporting$delegate.getValue()).booleanValue();
        reportResult = (ReportResult) parcelableSnapshotMutableState.getValue();
        if (reportResult != null) {
            if (Intrinsics.areEqual(reportResult.context, mainViewModel.getReportContext())) {
                uiText3 = reportResult.message;
                i2 = 15;
                r8 = 0;
                i3 = 0;
            } else {
                i2 = 15;
                r8 = 0;
                i3 = 0;
                uiText3 = new UiText(i3, (List) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), i2);
            }
            if (uiText3 == null) {
            }
            String strResolve211114 = UiTextKt.customer(uiText3).resolve(context);
            reportResult2 = (ReportResult) parcelableSnapshotMutableState.getValue();
            if (reportResult2 == null) {
                z10 = false;
            } else {
                z10 = false;
            }
            List list111112 = (List) jobReconciler.logs$delegate.getValue();
            boolean reporting7 = mainViewModel.getReporting();
            reportResult3 = (ReportResult) parcelableSnapshotMutableState2.getValue();
            if (reportResult3 != null) {
                if (Intrinsics.areEqual(reportResult3.context, mainViewModel.getReportContext())) {
                    uiText4 = reportResult3.message;
                    i4 = 15;
                    r9 = 0;
                    i5 = 0;
                } else {
                    i4 = 15;
                    r9 = 0;
                    i5 = 0;
                    uiText4 = new UiText(i5, (List) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), i4);
                }
                if (uiText4 == null) {
                }
                String strResolve211115 = UiTextKt.customer(uiText4).resolve(context);
                String reportCode13 = mainViewModel.getReportCode();
                reportResult4 = (ReportResult) parcelableSnapshotMutableState2.getValue();
                if (reportResult4 == null) {
                    r182 = i5;
                } else {
                    r182 = i5;
                }
                boolean zBooleanValue11111115 = ((Boolean) mainViewModel.reportContactPending$delegate.getValue()).booleanValue();
                ticket = mainViewModel.getTicket();
                if (ticket != null) {
                    String str311111115 = ticket.code;
                    boolean z311112 = ticket.support;
                    TicketStatus ticketStatus14 = mainViewModel.getTicketStatus();
                    boolean zBooleanValue11111116 = ((Boolean) mainViewModel.ticketReplying$delegate.getValue()).booleanValue();
                    String strResolve211116 = UiTextKt.customer((UiText) mainViewModel.ticketReplyError$delegate.getValue()).resolve(context);
                    boolean z311113 = !Intrinsics.areEqual(ticket.token, StringsKt__StringsJVMKt.repeat(48, "0"));
                    strResolve211116.getClass();
                    TicketCardState ticketCardState14 = new TicketCardState();
                    ticketCardState14.code = str311111115;
                    ticketCardState14.support = z311112;
                    ticketCardState14.status = ticketStatus14;
                    ticketCardState14.replying = zBooleanValue11111116;
                    ticketCardState14.replyError = strResolve211116;
                    ticketCardState14.canReply = z311113;
                    VarHandle.storeStoreFence();
                    ticketCardState = ticketCardState14;
                } else {
                    ticketCardState = null;
                }
                DebugSessionView liveDebugSession14 = mainViewModel.getLiveDebugSession();
                liveDebugSession = mainViewModel.getLiveDebugSession();
                if (liveDebugSession != null) {
                    ticketStatus = mainViewModel.getTicketStatus();
                    if (ticketStatus != null) {
                        remoteLabInvite = ticketStatus.remoteLabInvite;
                    } else {
                        remoteLabInvite = null;
                    }
                } else {
                    ticketStatus = mainViewModel.getTicketStatus();
                    if (ticketStatus != null) {
                        remoteLabInvite = ticketStatus.remoteLabInvite;
                    } else {
                        remoteLabInvite = null;
                    }
                }
                if (remoteLabInvite != null) {
                    long jCurrentTimeMillis13 = System.currentTimeMillis();
                    if (remoteLabInvite.connected) {
                        remoteLabInvite2 = null;
                    } else {
                        remoteLabInvite2 = null;
                    }
                } else {
                    remoteLabInvite2 = null;
                }
                keepRefusal = mainViewModel.getKeepRefusal();
                if (keepRefusal == null) {
                    hidden = null;
                } else {
                    if (!Intrinsics.areEqual(keepRefusal.first, mainViewModel.getProfile().hash)) {
                        keepRefusal = null;
                    }
                    if (keepRefusal != null) {
                        hidden = (KeepGate.Result.Hidden) keepRefusal.second;
                    } else {
                        hidden = null;
                    }
                }
                Pair keepRefusal14 = mainViewModel.getKeepRefusal();
                if (((UeKernelMismatch) derivedSnapshotState.getValue()) != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                UeKernelMismatch ueKernelMismatch13 = (UeKernelMismatch) derivedSnapshotState.getValue();
                boolean ueCatalogLive13 = mainViewModel.getUeCatalogLive();
                List ueKernelRoots13 = mainViewModel.getUeKernelRoots();
                boolean vivoLiveFullRoot13 = mainViewModel.getVivoLiveFullRoot();
                boolean zBooleanValue11111117 = ((Boolean) mainViewModel.keepCleanupDone$delegate.getValue()).booleanValue();
                ReversibleFlowUi ui13 = reversibleFlowSession.getUi();
                boolean z311114 = sessionDiskSnapshot.vivoPostFixRetryable;
                boolean zBooleanValue11111118 = ((Boolean) mainViewModel.vivoArbConfirmed$delegate.getValue()).booleanValue();
                boolean vivoSatGpsConfirmed13 = mainViewModel.getVivoSatGpsConfirmed();
                VivoStage2PostbootResult vivoStage2PostbootResult13 = (VivoStage2PostbootResult) mainViewModel.vivoStage2PostbootCheck$delegate.getValue();
                boolean zBooleanValue11111119 = ((Boolean) mainViewModel.vivoStage2PostbootChecking$delegate.getValue()).booleanValue();
                boolean zBooleanValue211111112 = ((Boolean) mainViewModel.vivoStage2Ea56Missing$delegate.getValue()).booleanValue();
                String str311111116 = (String) mainViewModel.vivoRfUserSymptom$delegate.getValue();
                Set set14 = (Set) mainViewModel.vivoRfOtaB28Models$delegate.getValue();
                int rfAppliedRev13 = reversibleFlowSession.getRfAppliedRev();
                boolean vivoRfAiDiagRunning13 = mainViewModel.getVivoRfAiDiagRunning();
                String vivoRfAiDiagId13 = mainViewModel.getVivoRfAiDiagId();
                String str311111117 = (String) mainViewModel.vivoRfAiDiagStatus$delegate.getValue();
                int iIntValue1119 = ((Number) mainViewModel.vivoRfAiDiagRound$delegate.getValue()).intValue();
                boolean zBooleanValue211111113 = ((Boolean) mainViewModel.vivoRfVoiceCallConsent$delegate.getValue()).booleanValue();
                String str311111118 = (String) mainViewModel.vivoRfAiDiagCategory$delegate.getValue();
                String str311111119 = (String) mainViewModel.vivoRfAiDiagSummary$delegate.getValue();
                boolean zBooleanValue211111114 = ((Boolean) mainViewModel.vivoRfEscalationRecommended$delegate.getValue()).booleanValue();
                String strResolve211117 = UiTextKt.customer((UiText) mainViewModel.vivoRfAiDiagError$delegate.getValue()).resolve(context);
                List list111113 = (List) mainViewModel.vivoRfLiveLogs$delegate.getValue();
                List list111114 = (List) mainViewModel.vivoRfChatMessages$delegate.getValue();
                VivoRfPendingUserPrompt vivoRfPendingUserPrompt13 = (VivoRfPendingUserPrompt) mainViewModel.vivoRfPendingPrompt$delegate.getValue();
                VivoRfVerifySummary vivoRfVerifySummary13 = (VivoRfVerifySummary) mainViewModel.vivoRfVerifySummary$delegate.getValue();
                int iIntValue11110 = ((Number) mainViewModel.vivoRfVerifyRemainingSec$delegate.getValue()).intValue();
                boolean zBooleanValue211111115 = ((Boolean) mainViewModel.vivoRfQuickRecheckRunning$delegate.getValue()).booleanValue();
                boolean vivoRfFollowUpBusy13 = mainViewModel.getVivoRfFollowUpBusy();
                boolean vivoRfCanFollowUp13 = mainViewModel.getVivoRfCanFollowUp();
                int iIntValue11111 = ((Number) mainViewModel.vivoRfFollowUpRemaining$delegate.getValue()).intValue();
                boolean zBooleanValue211111116 = ((Boolean) mainViewModel.vivoRfTelemetryDegraded$delegate.getValue()).booleanValue();
                List list111115 = (List) mainViewModel.vivoRfUnprovisionedVolteSims$delegate.getValue();
                VivoRfPostbootResult vivoRfPostbootResult13 = (VivoRfPostbootResult) mainViewModel.vivoRfPostbootResult$delegate.getValue();
                if (mainViewModel.getVivoRfPendingRecipe() != null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                VivoRfHistoryEligibility vivoRfHistoryEligibility13 = mainViewModel.getVivoRfHistoryEligibility();
                boolean zBooleanValue211111117 = ((Boolean) mainViewModel.vivoRfCandidateAvailable$delegate.getValue()).booleanValue();
                VivoZaloAudioFixResult vivoZaloAudioFixResult13 = (VivoZaloAudioFixResult) mainViewModel.vivoZaloAudioResult$delegate.getValue();
                VivoDeviceNoticeFixResult vivoDeviceNoticeFixResult13 = (VivoDeviceNoticeFixResult) mainViewModel.vivoDeviceNoticeResult$delegate.getValue();
                String str3111111110 = (String) mainViewModel.vivoDeviceNoticeInitMode$delegate.getValue();
                ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState13 = mainViewModel.bootElapsedMillis$delegate;
                if (!mainViewModel.getProfile().getVivoDeviceNotice()) {
                    i6 = 0;
                } else {
                    i6 = 0;
                }
                return new WorkflowState(info6, profile4, availableProfiles4, str21110, str21111, str21112, str21113, size5, j, screen4, str4, z6, checks4, access4, serviceReceipt4, activationBusy4, zBooleanValue318, str21114, zBooleanValue319, strResolve314, strResolve315, offer4, offers4, r60, strResolve316, appUpdate4, z7, zBooleanValue3110, updateDownloading4, running4, updateStage4, longValue117, canCancelUpdate4, strResolve317, list28, longValue118, checksBusy4, longValue119, strResolve318, deviceWritesEnabled4, r80, z114, z8, z115, z21110, allOk4, busy4, workerRunning4, workerObservation4, strResolve11110, z21115, r91, z21111, z21112, z21113, z21116, engineResume4, z21117, z21118, completionBoot4, str21117, str21116, list29, packageReady4, r104, wipeData6, zBooleanValue3116, rescueEnabled4, z21119, simLockState4, z31120, simLockConfirmed4, zBooleanValue1210, zBooleanValue1211, strResolve11112, connectionReady4, z9, true, connectionSetup4, str21118, str21119, connectPortInput4, connectionBusy4, strResolve11116, strResolve11113, strResolve11114, strResolve11115, rootProbed4, j5, rootBusy4, longValue1110, strResolve11117, list210, floatValue4, intValue10, strResolve11118, strResolve11119, f4, intValue11, list211, l7, longValue1111, ueInstallPercent4, downloadState4, intValue12, longValue1112, longValue1113, longValue1114, zBooleanValue1212, str326, uiTextCustomer4, kind4, errorSource, str327, canChangeLanguage4, strResolve319, zBooleanValue3111, strResolve3110, zBooleanValue3112, zBooleanValue3113, zBooleanValue3114, zBooleanValue3115, str21115, strResolve11111, z21114, strResolve2121, zBooleanValue1213, z31121, str328, l8, zBooleanValue1214, strResolve211114, z10, reporting7, strResolve211115, reportCode13, r182, zBooleanValue11111115, ticketCardState, liveDebugSession14, remoteLabInvite2, list111112, hidden, keepRefusal14, z11, ueKernelMismatch13, upgradeHint, ueCatalogLive13, ueKernelRoots13, vivoLiveFullRoot13, zBooleanValue11111117, ui13, z311114, zBooleanValue11111118, vivoSatGpsConfirmed13, vivoStage2PostbootResult13, zBooleanValue11111119, zBooleanValue211111112, str311111116, set14, rfAppliedRev13, vivoRfAiDiagRunning13, vivoRfAiDiagId13, str311111117, iIntValue1119, zBooleanValue211111113, str311111118, str311111119, zBooleanValue211111114, strResolve211117, list111113, list111114, vivoRfPendingUserPrompt13, vivoRfVerifySummary13, iIntValue11110, zBooleanValue211111115, vivoRfFollowUpBusy13, vivoRfCanFollowUp13, iIntValue11111, zBooleanValue211111116, list111115, vivoRfPostbootResult13, z12, vivoRfHistoryEligibility13, zBooleanValue211111117, vivoZaloAudioFixResult13, vivoDeviceNoticeFixResult13, str3111111110, i6, mainViewModel.getVivoGnssQuickFixResult(), ((Boolean) mainViewModel.vivoGnssQuickFixRunning$delegate.getValue()).booleanValue(), UiTextKt.customer((UiText) mainViewModel.vivoGnssQuickFixError$delegate.getValue()).resolve(context), reversibleFlowSession.getHasRfOriginRecord(), reversibleFlowSession.getUserRevertedToStock(), ((Boolean) mainViewModel.vivoGnssCardSelected$delegate.getValue()).booleanValue(), (String) mainViewModel.vivoGnssMethod$delegate.getValue(), ((Boolean) mainViewModel.vivoGnssColdReset$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoGnssIsolateCarGps$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoGnssDeepRevert$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoDeepGnssCandidateAvailable$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoDeepGnssStepAdvanceReady$delegate.getValue()).booleanValue());
            }
            i4 = 15;
            r9 = 0;
            i5 = 0;
            uiText4 = new UiText(i5, (List) r9, (String) r9, i4);
            String strResolve211118 = UiTextKt.customer(uiText4).resolve(context);
            String reportCode14 = mainViewModel.getReportCode();
            reportResult4 = (ReportResult) parcelableSnapshotMutableState2.getValue();
            if (reportResult4 == null) {
                r182 = i5;
            } else {
                r182 = i5;
            }
            boolean zBooleanValue111111110 = ((Boolean) mainViewModel.reportContactPending$delegate.getValue()).booleanValue();
            ticket = mainViewModel.getTicket();
            if (ticket != null) {
                String str3111111111 = ticket.code;
                boolean z311115 = ticket.support;
                TicketStatus ticketStatus15 = mainViewModel.getTicketStatus();
                boolean zBooleanValue111111111 = ((Boolean) mainViewModel.ticketReplying$delegate.getValue()).booleanValue();
                String strResolve211119 = UiTextKt.customer((UiText) mainViewModel.ticketReplyError$delegate.getValue()).resolve(context);
                boolean z311116 = !Intrinsics.areEqual(ticket.token, StringsKt__StringsJVMKt.repeat(48, "0"));
                strResolve211119.getClass();
                TicketCardState ticketCardState15 = new TicketCardState();
                ticketCardState15.code = str3111111111;
                ticketCardState15.support = z311115;
                ticketCardState15.status = ticketStatus15;
                ticketCardState15.replying = zBooleanValue111111111;
                ticketCardState15.replyError = strResolve211119;
                ticketCardState15.canReply = z311116;
                VarHandle.storeStoreFence();
                ticketCardState = ticketCardState15;
            } else {
                ticketCardState = null;
            }
            DebugSessionView liveDebugSession15 = mainViewModel.getLiveDebugSession();
            liveDebugSession = mainViewModel.getLiveDebugSession();
            if (liveDebugSession != null) {
                ticketStatus = mainViewModel.getTicketStatus();
                if (ticketStatus != null) {
                    remoteLabInvite = ticketStatus.remoteLabInvite;
                } else {
                    remoteLabInvite = null;
                }
            } else {
                ticketStatus = mainViewModel.getTicketStatus();
                if (ticketStatus != null) {
                    remoteLabInvite = ticketStatus.remoteLabInvite;
                } else {
                    remoteLabInvite = null;
                }
            }
            if (remoteLabInvite != null) {
                long jCurrentTimeMillis14 = System.currentTimeMillis();
                if (remoteLabInvite.connected) {
                    remoteLabInvite2 = null;
                } else {
                    remoteLabInvite2 = null;
                }
            } else {
                remoteLabInvite2 = null;
            }
            keepRefusal = mainViewModel.getKeepRefusal();
            if (keepRefusal == null) {
                hidden = null;
            } else {
                if (!Intrinsics.areEqual(keepRefusal.first, mainViewModel.getProfile().hash)) {
                    keepRefusal = null;
                }
                if (keepRefusal != null) {
                    hidden = (KeepGate.Result.Hidden) keepRefusal.second;
                } else {
                    hidden = null;
                }
            }
            Pair keepRefusal15 = mainViewModel.getKeepRefusal();
            if (((UeKernelMismatch) derivedSnapshotState.getValue()) != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            UeKernelMismatch ueKernelMismatch14 = (UeKernelMismatch) derivedSnapshotState.getValue();
            boolean ueCatalogLive14 = mainViewModel.getUeCatalogLive();
            List ueKernelRoots14 = mainViewModel.getUeKernelRoots();
            boolean vivoLiveFullRoot14 = mainViewModel.getVivoLiveFullRoot();
            boolean zBooleanValue111111112 = ((Boolean) mainViewModel.keepCleanupDone$delegate.getValue()).booleanValue();
            ReversibleFlowUi ui14 = reversibleFlowSession.getUi();
            boolean z311117 = sessionDiskSnapshot.vivoPostFixRetryable;
            boolean zBooleanValue111111113 = ((Boolean) mainViewModel.vivoArbConfirmed$delegate.getValue()).booleanValue();
            boolean vivoSatGpsConfirmed14 = mainViewModel.getVivoSatGpsConfirmed();
            VivoStage2PostbootResult vivoStage2PostbootResult14 = (VivoStage2PostbootResult) mainViewModel.vivoStage2PostbootCheck$delegate.getValue();
            boolean zBooleanValue111111114 = ((Boolean) mainViewModel.vivoStage2PostbootChecking$delegate.getValue()).booleanValue();
            boolean zBooleanValue211111118 = ((Boolean) mainViewModel.vivoStage2Ea56Missing$delegate.getValue()).booleanValue();
            String str3111111112 = (String) mainViewModel.vivoRfUserSymptom$delegate.getValue();
            Set set15 = (Set) mainViewModel.vivoRfOtaB28Models$delegate.getValue();
            int rfAppliedRev14 = reversibleFlowSession.getRfAppliedRev();
            boolean vivoRfAiDiagRunning14 = mainViewModel.getVivoRfAiDiagRunning();
            String vivoRfAiDiagId14 = mainViewModel.getVivoRfAiDiagId();
            String str3111111113 = (String) mainViewModel.vivoRfAiDiagStatus$delegate.getValue();
            int iIntValue11112 = ((Number) mainViewModel.vivoRfAiDiagRound$delegate.getValue()).intValue();
            boolean zBooleanValue211111119 = ((Boolean) mainViewModel.vivoRfVoiceCallConsent$delegate.getValue()).booleanValue();
            String str3111111114 = (String) mainViewModel.vivoRfAiDiagCategory$delegate.getValue();
            String str3111111115 = (String) mainViewModel.vivoRfAiDiagSummary$delegate.getValue();
            boolean zBooleanValue2111111110 = ((Boolean) mainViewModel.vivoRfEscalationRecommended$delegate.getValue()).booleanValue();
            String strResolve2111110 = UiTextKt.customer((UiText) mainViewModel.vivoRfAiDiagError$delegate.getValue()).resolve(context);
            List list111116 = (List) mainViewModel.vivoRfLiveLogs$delegate.getValue();
            List list111117 = (List) mainViewModel.vivoRfChatMessages$delegate.getValue();
            VivoRfPendingUserPrompt vivoRfPendingUserPrompt14 = (VivoRfPendingUserPrompt) mainViewModel.vivoRfPendingPrompt$delegate.getValue();
            VivoRfVerifySummary vivoRfVerifySummary14 = (VivoRfVerifySummary) mainViewModel.vivoRfVerifySummary$delegate.getValue();
            int iIntValue11113 = ((Number) mainViewModel.vivoRfVerifyRemainingSec$delegate.getValue()).intValue();
            boolean zBooleanValue2111111111 = ((Boolean) mainViewModel.vivoRfQuickRecheckRunning$delegate.getValue()).booleanValue();
            boolean vivoRfFollowUpBusy14 = mainViewModel.getVivoRfFollowUpBusy();
            boolean vivoRfCanFollowUp14 = mainViewModel.getVivoRfCanFollowUp();
            int iIntValue11114 = ((Number) mainViewModel.vivoRfFollowUpRemaining$delegate.getValue()).intValue();
            boolean zBooleanValue2111111112 = ((Boolean) mainViewModel.vivoRfTelemetryDegraded$delegate.getValue()).booleanValue();
            List list111118 = (List) mainViewModel.vivoRfUnprovisionedVolteSims$delegate.getValue();
            VivoRfPostbootResult vivoRfPostbootResult14 = (VivoRfPostbootResult) mainViewModel.vivoRfPostbootResult$delegate.getValue();
            if (mainViewModel.getVivoRfPendingRecipe() != null) {
                z12 = true;
            } else {
                z12 = false;
            }
            VivoRfHistoryEligibility vivoRfHistoryEligibility14 = mainViewModel.getVivoRfHistoryEligibility();
            boolean zBooleanValue2111111113 = ((Boolean) mainViewModel.vivoRfCandidateAvailable$delegate.getValue()).booleanValue();
            VivoZaloAudioFixResult vivoZaloAudioFixResult14 = (VivoZaloAudioFixResult) mainViewModel.vivoZaloAudioResult$delegate.getValue();
            VivoDeviceNoticeFixResult vivoDeviceNoticeFixResult14 = (VivoDeviceNoticeFixResult) mainViewModel.vivoDeviceNoticeResult$delegate.getValue();
            String str3111111116 = (String) mainViewModel.vivoDeviceNoticeInitMode$delegate.getValue();
            ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState14 = mainViewModel.bootElapsedMillis$delegate;
            if (!mainViewModel.getProfile().getVivoDeviceNotice()) {
                i6 = 0;
            } else {
                i6 = 0;
            }
            return new WorkflowState(info6, profile4, availableProfiles4, str21110, str21111, str21112, str21113, size5, j, screen4, str4, z6, checks4, access4, serviceReceipt4, activationBusy4, zBooleanValue318, str21114, zBooleanValue319, strResolve314, strResolve315, offer4, offers4, r60, strResolve316, appUpdate4, z7, zBooleanValue3110, updateDownloading4, running4, updateStage4, longValue117, canCancelUpdate4, strResolve317, list28, longValue118, checksBusy4, longValue119, strResolve318, deviceWritesEnabled4, r80, z114, z8, z115, z21110, allOk4, busy4, workerRunning4, workerObservation4, strResolve11110, z21115, r91, z21111, z21112, z21113, z21116, engineResume4, z21117, z21118, completionBoot4, str21117, str21116, list29, packageReady4, r104, wipeData6, zBooleanValue3116, rescueEnabled4, z21119, simLockState4, z31120, simLockConfirmed4, zBooleanValue1210, zBooleanValue1211, strResolve11112, connectionReady4, z9, true, connectionSetup4, str21118, str21119, connectPortInput4, connectionBusy4, strResolve11116, strResolve11113, strResolve11114, strResolve11115, rootProbed4, j5, rootBusy4, longValue1110, strResolve11117, list210, floatValue4, intValue10, strResolve11118, strResolve11119, f4, intValue11, list211, l7, longValue1111, ueInstallPercent4, downloadState4, intValue12, longValue1112, longValue1113, longValue1114, zBooleanValue1212, str326, uiTextCustomer4, kind4, errorSource, str327, canChangeLanguage4, strResolve319, zBooleanValue3111, strResolve3110, zBooleanValue3112, zBooleanValue3113, zBooleanValue3114, zBooleanValue3115, str21115, strResolve11111, z21114, strResolve2121, zBooleanValue1213, z31121, str328, l8, zBooleanValue1214, strResolve211114, z10, reporting7, strResolve211118, reportCode14, r182, zBooleanValue111111110, ticketCardState, liveDebugSession15, remoteLabInvite2, list111112, hidden, keepRefusal15, z11, ueKernelMismatch14, upgradeHint, ueCatalogLive14, ueKernelRoots14, vivoLiveFullRoot14, zBooleanValue111111112, ui14, z311117, zBooleanValue111111113, vivoSatGpsConfirmed14, vivoStage2PostbootResult14, zBooleanValue111111114, zBooleanValue211111118, str3111111112, set15, rfAppliedRev14, vivoRfAiDiagRunning14, vivoRfAiDiagId14, str3111111113, iIntValue11112, zBooleanValue211111119, str3111111114, str3111111115, zBooleanValue2111111110, strResolve2111110, list111116, list111117, vivoRfPendingUserPrompt14, vivoRfVerifySummary14, iIntValue11113, zBooleanValue2111111111, vivoRfFollowUpBusy14, vivoRfCanFollowUp14, iIntValue11114, zBooleanValue2111111112, list111118, vivoRfPostbootResult14, z12, vivoRfHistoryEligibility14, zBooleanValue2111111113, vivoZaloAudioFixResult14, vivoDeviceNoticeFixResult14, str3111111116, i6, mainViewModel.getVivoGnssQuickFixResult(), ((Boolean) mainViewModel.vivoGnssQuickFixRunning$delegate.getValue()).booleanValue(), UiTextKt.customer((UiText) mainViewModel.vivoGnssQuickFixError$delegate.getValue()).resolve(context), reversibleFlowSession.getHasRfOriginRecord(), reversibleFlowSession.getUserRevertedToStock(), ((Boolean) mainViewModel.vivoGnssCardSelected$delegate.getValue()).booleanValue(), (String) mainViewModel.vivoGnssMethod$delegate.getValue(), ((Boolean) mainViewModel.vivoGnssColdReset$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoGnssIsolateCarGps$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoGnssDeepRevert$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoDeepGnssCandidateAvailable$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoDeepGnssStepAdvanceReady$delegate.getValue()).booleanValue());
        }
        i2 = 15;
        r8 = 0;
        i3 = 0;
        uiText3 = new UiText(i3, (List) r8, (String) r8, i2);
        String strResolve2111111 = UiTextKt.customer(uiText3).resolve(context);
        reportResult2 = (ReportResult) parcelableSnapshotMutableState.getValue();
        if (reportResult2 == null) {
            z10 = false;
        } else {
            z10 = false;
        }
        List list111119 = (List) jobReconciler.logs$delegate.getValue();
        boolean reporting8 = mainViewModel.getReporting();
        reportResult3 = (ReportResult) parcelableSnapshotMutableState2.getValue();
        if (reportResult3 != null) {
            if (Intrinsics.areEqual(reportResult3.context, mainViewModel.getReportContext())) {
                uiText4 = reportResult3.message;
                i4 = 15;
                r9 = 0;
                i5 = 0;
            } else {
                i4 = 15;
                r9 = 0;
                i5 = 0;
                uiText4 = new UiText(i5, (List) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), i4);
            }
            if (uiText4 == null) {
            }
            String strResolve2111112 = UiTextKt.customer(uiText4).resolve(context);
            String reportCode15 = mainViewModel.getReportCode();
            reportResult4 = (ReportResult) parcelableSnapshotMutableState2.getValue();
            if (reportResult4 == null) {
                r182 = i5;
            } else {
                r182 = i5;
            }
            boolean zBooleanValue111111115 = ((Boolean) mainViewModel.reportContactPending$delegate.getValue()).booleanValue();
            ticket = mainViewModel.getTicket();
            if (ticket != null) {
                String str3111111117 = ticket.code;
                boolean z311118 = ticket.support;
                TicketStatus ticketStatus16 = mainViewModel.getTicketStatus();
                boolean zBooleanValue111111116 = ((Boolean) mainViewModel.ticketReplying$delegate.getValue()).booleanValue();
                String strResolve2111113 = UiTextKt.customer((UiText) mainViewModel.ticketReplyError$delegate.getValue()).resolve(context);
                boolean z311119 = !Intrinsics.areEqual(ticket.token, StringsKt__StringsJVMKt.repeat(48, "0"));
                strResolve2111113.getClass();
                TicketCardState ticketCardState16 = new TicketCardState();
                ticketCardState16.code = str3111111117;
                ticketCardState16.support = z311118;
                ticketCardState16.status = ticketStatus16;
                ticketCardState16.replying = zBooleanValue111111116;
                ticketCardState16.replyError = strResolve2111113;
                ticketCardState16.canReply = z311119;
                VarHandle.storeStoreFence();
                ticketCardState = ticketCardState16;
            } else {
                ticketCardState = null;
            }
            DebugSessionView liveDebugSession16 = mainViewModel.getLiveDebugSession();
            liveDebugSession = mainViewModel.getLiveDebugSession();
            if (liveDebugSession != null) {
                ticketStatus = mainViewModel.getTicketStatus();
                if (ticketStatus != null) {
                    remoteLabInvite = ticketStatus.remoteLabInvite;
                } else {
                    remoteLabInvite = null;
                }
            } else {
                ticketStatus = mainViewModel.getTicketStatus();
                if (ticketStatus != null) {
                    remoteLabInvite = ticketStatus.remoteLabInvite;
                } else {
                    remoteLabInvite = null;
                }
            }
            if (remoteLabInvite != null) {
                long jCurrentTimeMillis15 = System.currentTimeMillis();
                if (remoteLabInvite.connected) {
                    remoteLabInvite2 = null;
                } else {
                    remoteLabInvite2 = null;
                }
            } else {
                remoteLabInvite2 = null;
            }
            keepRefusal = mainViewModel.getKeepRefusal();
            if (keepRefusal == null) {
                hidden = null;
            } else {
                if (!Intrinsics.areEqual(keepRefusal.first, mainViewModel.getProfile().hash)) {
                    keepRefusal = null;
                }
                if (keepRefusal != null) {
                    hidden = (KeepGate.Result.Hidden) keepRefusal.second;
                } else {
                    hidden = null;
                }
            }
            Pair keepRefusal16 = mainViewModel.getKeepRefusal();
            if (((UeKernelMismatch) derivedSnapshotState.getValue()) != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            UeKernelMismatch ueKernelMismatch15 = (UeKernelMismatch) derivedSnapshotState.getValue();
            boolean ueCatalogLive15 = mainViewModel.getUeCatalogLive();
            List ueKernelRoots15 = mainViewModel.getUeKernelRoots();
            boolean vivoLiveFullRoot15 = mainViewModel.getVivoLiveFullRoot();
            boolean zBooleanValue111111117 = ((Boolean) mainViewModel.keepCleanupDone$delegate.getValue()).booleanValue();
            ReversibleFlowUi ui15 = reversibleFlowSession.getUi();
            boolean z3111110 = sessionDiskSnapshot.vivoPostFixRetryable;
            boolean zBooleanValue111111118 = ((Boolean) mainViewModel.vivoArbConfirmed$delegate.getValue()).booleanValue();
            boolean vivoSatGpsConfirmed15 = mainViewModel.getVivoSatGpsConfirmed();
            VivoStage2PostbootResult vivoStage2PostbootResult15 = (VivoStage2PostbootResult) mainViewModel.vivoStage2PostbootCheck$delegate.getValue();
            boolean zBooleanValue111111119 = ((Boolean) mainViewModel.vivoStage2PostbootChecking$delegate.getValue()).booleanValue();
            boolean zBooleanValue2111111114 = ((Boolean) mainViewModel.vivoStage2Ea56Missing$delegate.getValue()).booleanValue();
            String str3111111118 = (String) mainViewModel.vivoRfUserSymptom$delegate.getValue();
            Set set16 = (Set) mainViewModel.vivoRfOtaB28Models$delegate.getValue();
            int rfAppliedRev15 = reversibleFlowSession.getRfAppliedRev();
            boolean vivoRfAiDiagRunning15 = mainViewModel.getVivoRfAiDiagRunning();
            String vivoRfAiDiagId15 = mainViewModel.getVivoRfAiDiagId();
            String str3111111119 = (String) mainViewModel.vivoRfAiDiagStatus$delegate.getValue();
            int iIntValue11115 = ((Number) mainViewModel.vivoRfAiDiagRound$delegate.getValue()).intValue();
            boolean zBooleanValue2111111115 = ((Boolean) mainViewModel.vivoRfVoiceCallConsent$delegate.getValue()).booleanValue();
            String str31111111110 = (String) mainViewModel.vivoRfAiDiagCategory$delegate.getValue();
            String str31111111111 = (String) mainViewModel.vivoRfAiDiagSummary$delegate.getValue();
            boolean zBooleanValue2111111116 = ((Boolean) mainViewModel.vivoRfEscalationRecommended$delegate.getValue()).booleanValue();
            String strResolve2111114 = UiTextKt.customer((UiText) mainViewModel.vivoRfAiDiagError$delegate.getValue()).resolve(context);
            List list1111110 = (List) mainViewModel.vivoRfLiveLogs$delegate.getValue();
            List list1111111 = (List) mainViewModel.vivoRfChatMessages$delegate.getValue();
            VivoRfPendingUserPrompt vivoRfPendingUserPrompt15 = (VivoRfPendingUserPrompt) mainViewModel.vivoRfPendingPrompt$delegate.getValue();
            VivoRfVerifySummary vivoRfVerifySummary15 = (VivoRfVerifySummary) mainViewModel.vivoRfVerifySummary$delegate.getValue();
            int iIntValue11116 = ((Number) mainViewModel.vivoRfVerifyRemainingSec$delegate.getValue()).intValue();
            boolean zBooleanValue2111111117 = ((Boolean) mainViewModel.vivoRfQuickRecheckRunning$delegate.getValue()).booleanValue();
            boolean vivoRfFollowUpBusy15 = mainViewModel.getVivoRfFollowUpBusy();
            boolean vivoRfCanFollowUp15 = mainViewModel.getVivoRfCanFollowUp();
            int iIntValue11117 = ((Number) mainViewModel.vivoRfFollowUpRemaining$delegate.getValue()).intValue();
            boolean zBooleanValue2111111118 = ((Boolean) mainViewModel.vivoRfTelemetryDegraded$delegate.getValue()).booleanValue();
            List list1111112 = (List) mainViewModel.vivoRfUnprovisionedVolteSims$delegate.getValue();
            VivoRfPostbootResult vivoRfPostbootResult15 = (VivoRfPostbootResult) mainViewModel.vivoRfPostbootResult$delegate.getValue();
            if (mainViewModel.getVivoRfPendingRecipe() != null) {
                z12 = true;
            } else {
                z12 = false;
            }
            VivoRfHistoryEligibility vivoRfHistoryEligibility15 = mainViewModel.getVivoRfHistoryEligibility();
            boolean zBooleanValue2111111119 = ((Boolean) mainViewModel.vivoRfCandidateAvailable$delegate.getValue()).booleanValue();
            VivoZaloAudioFixResult vivoZaloAudioFixResult15 = (VivoZaloAudioFixResult) mainViewModel.vivoZaloAudioResult$delegate.getValue();
            VivoDeviceNoticeFixResult vivoDeviceNoticeFixResult15 = (VivoDeviceNoticeFixResult) mainViewModel.vivoDeviceNoticeResult$delegate.getValue();
            String str31111111112 = (String) mainViewModel.vivoDeviceNoticeInitMode$delegate.getValue();
            ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState15 = mainViewModel.bootElapsedMillis$delegate;
            if (!mainViewModel.getProfile().getVivoDeviceNotice()) {
                i6 = 0;
            } else {
                i6 = 0;
            }
            return new WorkflowState(info6, profile4, availableProfiles4, str21110, str21111, str21112, str21113, size5, j, screen4, str4, z6, checks4, access4, serviceReceipt4, activationBusy4, zBooleanValue318, str21114, zBooleanValue319, strResolve314, strResolve315, offer4, offers4, r60, strResolve316, appUpdate4, z7, zBooleanValue3110, updateDownloading4, running4, updateStage4, longValue117, canCancelUpdate4, strResolve317, list28, longValue118, checksBusy4, longValue119, strResolve318, deviceWritesEnabled4, r80, z114, z8, z115, z21110, allOk4, busy4, workerRunning4, workerObservation4, strResolve11110, z21115, r91, z21111, z21112, z21113, z21116, engineResume4, z21117, z21118, completionBoot4, str21117, str21116, list29, packageReady4, r104, wipeData6, zBooleanValue3116, rescueEnabled4, z21119, simLockState4, z31120, simLockConfirmed4, zBooleanValue1210, zBooleanValue1211, strResolve11112, connectionReady4, z9, true, connectionSetup4, str21118, str21119, connectPortInput4, connectionBusy4, strResolve11116, strResolve11113, strResolve11114, strResolve11115, rootProbed4, j5, rootBusy4, longValue1110, strResolve11117, list210, floatValue4, intValue10, strResolve11118, strResolve11119, f4, intValue11, list211, l7, longValue1111, ueInstallPercent4, downloadState4, intValue12, longValue1112, longValue1113, longValue1114, zBooleanValue1212, str326, uiTextCustomer4, kind4, errorSource, str327, canChangeLanguage4, strResolve319, zBooleanValue3111, strResolve3110, zBooleanValue3112, zBooleanValue3113, zBooleanValue3114, zBooleanValue3115, str21115, strResolve11111, z21114, strResolve2121, zBooleanValue1213, z31121, str328, l8, zBooleanValue1214, strResolve2111111, z10, reporting8, strResolve2111112, reportCode15, r182, zBooleanValue111111115, ticketCardState, liveDebugSession16, remoteLabInvite2, list111119, hidden, keepRefusal16, z11, ueKernelMismatch15, upgradeHint, ueCatalogLive15, ueKernelRoots15, vivoLiveFullRoot15, zBooleanValue111111117, ui15, z3111110, zBooleanValue111111118, vivoSatGpsConfirmed15, vivoStage2PostbootResult15, zBooleanValue111111119, zBooleanValue2111111114, str3111111118, set16, rfAppliedRev15, vivoRfAiDiagRunning15, vivoRfAiDiagId15, str3111111119, iIntValue11115, zBooleanValue2111111115, str31111111110, str31111111111, zBooleanValue2111111116, strResolve2111114, list1111110, list1111111, vivoRfPendingUserPrompt15, vivoRfVerifySummary15, iIntValue11116, zBooleanValue2111111117, vivoRfFollowUpBusy15, vivoRfCanFollowUp15, iIntValue11117, zBooleanValue2111111118, list1111112, vivoRfPostbootResult15, z12, vivoRfHistoryEligibility15, zBooleanValue2111111119, vivoZaloAudioFixResult15, vivoDeviceNoticeFixResult15, str31111111112, i6, mainViewModel.getVivoGnssQuickFixResult(), ((Boolean) mainViewModel.vivoGnssQuickFixRunning$delegate.getValue()).booleanValue(), UiTextKt.customer((UiText) mainViewModel.vivoGnssQuickFixError$delegate.getValue()).resolve(context), reversibleFlowSession.getHasRfOriginRecord(), reversibleFlowSession.getUserRevertedToStock(), ((Boolean) mainViewModel.vivoGnssCardSelected$delegate.getValue()).booleanValue(), (String) mainViewModel.vivoGnssMethod$delegate.getValue(), ((Boolean) mainViewModel.vivoGnssColdReset$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoGnssIsolateCarGps$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoGnssDeepRevert$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoDeepGnssCandidateAvailable$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoDeepGnssStepAdvanceReady$delegate.getValue()).booleanValue());
        }
        i4 = 15;
        r9 = 0;
        i5 = 0;
        uiText4 = new UiText(i5, (List) r9, (String) r9, i4);
        String strResolve2111115 = UiTextKt.customer(uiText4).resolve(context);
        String reportCode16 = mainViewModel.getReportCode();
        reportResult4 = (ReportResult) parcelableSnapshotMutableState2.getValue();
        if (reportResult4 == null) {
            r182 = i5;
        } else {
            r182 = i5;
        }
        boolean zBooleanValue1111111110 = ((Boolean) mainViewModel.reportContactPending$delegate.getValue()).booleanValue();
        ticket = mainViewModel.getTicket();
        if (ticket != null) {
            String str31111111113 = ticket.code;
            boolean z3111111 = ticket.support;
            TicketStatus ticketStatus17 = mainViewModel.getTicketStatus();
            boolean zBooleanValue1111111111 = ((Boolean) mainViewModel.ticketReplying$delegate.getValue()).booleanValue();
            String strResolve2111116 = UiTextKt.customer((UiText) mainViewModel.ticketReplyError$delegate.getValue()).resolve(context);
            boolean z3111112 = !Intrinsics.areEqual(ticket.token, StringsKt__StringsJVMKt.repeat(48, "0"));
            strResolve2111116.getClass();
            TicketCardState ticketCardState17 = new TicketCardState();
            ticketCardState17.code = str31111111113;
            ticketCardState17.support = z3111111;
            ticketCardState17.status = ticketStatus17;
            ticketCardState17.replying = zBooleanValue1111111111;
            ticketCardState17.replyError = strResolve2111116;
            ticketCardState17.canReply = z3111112;
            VarHandle.storeStoreFence();
            ticketCardState = ticketCardState17;
        } else {
            ticketCardState = null;
        }
        DebugSessionView liveDebugSession17 = mainViewModel.getLiveDebugSession();
        liveDebugSession = mainViewModel.getLiveDebugSession();
        if (liveDebugSession != null) {
            ticketStatus = mainViewModel.getTicketStatus();
            if (ticketStatus != null) {
                remoteLabInvite = ticketStatus.remoteLabInvite;
            } else {
                remoteLabInvite = null;
            }
        } else {
            ticketStatus = mainViewModel.getTicketStatus();
            if (ticketStatus != null) {
                remoteLabInvite = ticketStatus.remoteLabInvite;
            } else {
                remoteLabInvite = null;
            }
        }
        if (remoteLabInvite != null) {
            long jCurrentTimeMillis16 = System.currentTimeMillis();
            if (remoteLabInvite.connected) {
                remoteLabInvite2 = null;
            } else {
                remoteLabInvite2 = null;
            }
        } else {
            remoteLabInvite2 = null;
        }
        keepRefusal = mainViewModel.getKeepRefusal();
        if (keepRefusal == null) {
            hidden = null;
        } else {
            if (!Intrinsics.areEqual(keepRefusal.first, mainViewModel.getProfile().hash)) {
                keepRefusal = null;
            }
            if (keepRefusal != null) {
                hidden = (KeepGate.Result.Hidden) keepRefusal.second;
            } else {
                hidden = null;
            }
        }
        Pair keepRefusal17 = mainViewModel.getKeepRefusal();
        if (((UeKernelMismatch) derivedSnapshotState.getValue()) != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        UeKernelMismatch ueKernelMismatch16 = (UeKernelMismatch) derivedSnapshotState.getValue();
        boolean ueCatalogLive16 = mainViewModel.getUeCatalogLive();
        List ueKernelRoots16 = mainViewModel.getUeKernelRoots();
        boolean vivoLiveFullRoot16 = mainViewModel.getVivoLiveFullRoot();
        boolean zBooleanValue1111111112 = ((Boolean) mainViewModel.keepCleanupDone$delegate.getValue()).booleanValue();
        ReversibleFlowUi ui16 = reversibleFlowSession.getUi();
        boolean z3111113 = sessionDiskSnapshot.vivoPostFixRetryable;
        boolean zBooleanValue1111111113 = ((Boolean) mainViewModel.vivoArbConfirmed$delegate.getValue()).booleanValue();
        boolean vivoSatGpsConfirmed16 = mainViewModel.getVivoSatGpsConfirmed();
        VivoStage2PostbootResult vivoStage2PostbootResult16 = (VivoStage2PostbootResult) mainViewModel.vivoStage2PostbootCheck$delegate.getValue();
        boolean zBooleanValue1111111114 = ((Boolean) mainViewModel.vivoStage2PostbootChecking$delegate.getValue()).booleanValue();
        boolean zBooleanValue21111111110 = ((Boolean) mainViewModel.vivoStage2Ea56Missing$delegate.getValue()).booleanValue();
        String str31111111114 = (String) mainViewModel.vivoRfUserSymptom$delegate.getValue();
        Set set17 = (Set) mainViewModel.vivoRfOtaB28Models$delegate.getValue();
        int rfAppliedRev16 = reversibleFlowSession.getRfAppliedRev();
        boolean vivoRfAiDiagRunning16 = mainViewModel.getVivoRfAiDiagRunning();
        String vivoRfAiDiagId16 = mainViewModel.getVivoRfAiDiagId();
        String str31111111115 = (String) mainViewModel.vivoRfAiDiagStatus$delegate.getValue();
        int iIntValue11118 = ((Number) mainViewModel.vivoRfAiDiagRound$delegate.getValue()).intValue();
        boolean zBooleanValue21111111111 = ((Boolean) mainViewModel.vivoRfVoiceCallConsent$delegate.getValue()).booleanValue();
        String str31111111116 = (String) mainViewModel.vivoRfAiDiagCategory$delegate.getValue();
        String str31111111117 = (String) mainViewModel.vivoRfAiDiagSummary$delegate.getValue();
        boolean zBooleanValue21111111112 = ((Boolean) mainViewModel.vivoRfEscalationRecommended$delegate.getValue()).booleanValue();
        String strResolve2111117 = UiTextKt.customer((UiText) mainViewModel.vivoRfAiDiagError$delegate.getValue()).resolve(context);
        List list1111113 = (List) mainViewModel.vivoRfLiveLogs$delegate.getValue();
        List list1111114 = (List) mainViewModel.vivoRfChatMessages$delegate.getValue();
        VivoRfPendingUserPrompt vivoRfPendingUserPrompt16 = (VivoRfPendingUserPrompt) mainViewModel.vivoRfPendingPrompt$delegate.getValue();
        VivoRfVerifySummary vivoRfVerifySummary16 = (VivoRfVerifySummary) mainViewModel.vivoRfVerifySummary$delegate.getValue();
        int iIntValue11119 = ((Number) mainViewModel.vivoRfVerifyRemainingSec$delegate.getValue()).intValue();
        boolean zBooleanValue21111111113 = ((Boolean) mainViewModel.vivoRfQuickRecheckRunning$delegate.getValue()).booleanValue();
        boolean vivoRfFollowUpBusy16 = mainViewModel.getVivoRfFollowUpBusy();
        boolean vivoRfCanFollowUp16 = mainViewModel.getVivoRfCanFollowUp();
        int iIntValue111110 = ((Number) mainViewModel.vivoRfFollowUpRemaining$delegate.getValue()).intValue();
        boolean zBooleanValue21111111114 = ((Boolean) mainViewModel.vivoRfTelemetryDegraded$delegate.getValue()).booleanValue();
        List list1111115 = (List) mainViewModel.vivoRfUnprovisionedVolteSims$delegate.getValue();
        VivoRfPostbootResult vivoRfPostbootResult16 = (VivoRfPostbootResult) mainViewModel.vivoRfPostbootResult$delegate.getValue();
        if (mainViewModel.getVivoRfPendingRecipe() != null) {
            z12 = true;
        } else {
            z12 = false;
        }
        VivoRfHistoryEligibility vivoRfHistoryEligibility16 = mainViewModel.getVivoRfHistoryEligibility();
        boolean zBooleanValue21111111115 = ((Boolean) mainViewModel.vivoRfCandidateAvailable$delegate.getValue()).booleanValue();
        VivoZaloAudioFixResult vivoZaloAudioFixResult16 = (VivoZaloAudioFixResult) mainViewModel.vivoZaloAudioResult$delegate.getValue();
        VivoDeviceNoticeFixResult vivoDeviceNoticeFixResult16 = (VivoDeviceNoticeFixResult) mainViewModel.vivoDeviceNoticeResult$delegate.getValue();
        String str31111111118 = (String) mainViewModel.vivoDeviceNoticeInitMode$delegate.getValue();
        ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState16 = mainViewModel.bootElapsedMillis$delegate;
        if (!mainViewModel.getProfile().getVivoDeviceNotice()) {
            i6 = 0;
        } else {
            i6 = 0;
        }
        return new WorkflowState(info6, profile4, availableProfiles4, str21110, str21111, str21112, str21113, size5, j, screen4, str4, z6, checks4, access4, serviceReceipt4, activationBusy4, zBooleanValue318, str21114, zBooleanValue319, strResolve314, strResolve315, offer4, offers4, r60, strResolve316, appUpdate4, z7, zBooleanValue3110, updateDownloading4, running4, updateStage4, longValue117, canCancelUpdate4, strResolve317, list28, longValue118, checksBusy4, longValue119, strResolve318, deviceWritesEnabled4, r80, z114, z8, z115, z21110, allOk4, busy4, workerRunning4, workerObservation4, strResolve11110, z21115, r91, z21111, z21112, z21113, z21116, engineResume4, z21117, z21118, completionBoot4, str21117, str21116, list29, packageReady4, r104, wipeData6, zBooleanValue3116, rescueEnabled4, z21119, simLockState4, z31120, simLockConfirmed4, zBooleanValue1210, zBooleanValue1211, strResolve11112, connectionReady4, z9, true, connectionSetup4, str21118, str21119, connectPortInput4, connectionBusy4, strResolve11116, strResolve11113, strResolve11114, strResolve11115, rootProbed4, j5, rootBusy4, longValue1110, strResolve11117, list210, floatValue4, intValue10, strResolve11118, strResolve11119, f4, intValue11, list211, l7, longValue1111, ueInstallPercent4, downloadState4, intValue12, longValue1112, longValue1113, longValue1114, zBooleanValue1212, str326, uiTextCustomer4, kind4, errorSource, str327, canChangeLanguage4, strResolve319, zBooleanValue3111, strResolve3110, zBooleanValue3112, zBooleanValue3113, zBooleanValue3114, zBooleanValue3115, str21115, strResolve11111, z21114, strResolve2121, zBooleanValue1213, z31121, str328, l8, zBooleanValue1214, strResolve2111111, z10, reporting8, strResolve2111115, reportCode16, r182, zBooleanValue1111111110, ticketCardState, liveDebugSession17, remoteLabInvite2, list111119, hidden, keepRefusal17, z11, ueKernelMismatch16, upgradeHint, ueCatalogLive16, ueKernelRoots16, vivoLiveFullRoot16, zBooleanValue1111111112, ui16, z3111113, zBooleanValue1111111113, vivoSatGpsConfirmed16, vivoStage2PostbootResult16, zBooleanValue1111111114, zBooleanValue21111111110, str31111111114, set17, rfAppliedRev16, vivoRfAiDiagRunning16, vivoRfAiDiagId16, str31111111115, iIntValue11118, zBooleanValue21111111111, str31111111116, str31111111117, zBooleanValue21111111112, strResolve2111117, list1111113, list1111114, vivoRfPendingUserPrompt16, vivoRfVerifySummary16, iIntValue11119, zBooleanValue21111111113, vivoRfFollowUpBusy16, vivoRfCanFollowUp16, iIntValue111110, zBooleanValue21111111114, list1111115, vivoRfPostbootResult16, z12, vivoRfHistoryEligibility16, zBooleanValue21111111115, vivoZaloAudioFixResult16, vivoDeviceNoticeFixResult16, str31111111118, i6, mainViewModel.getVivoGnssQuickFixResult(), ((Boolean) mainViewModel.vivoGnssQuickFixRunning$delegate.getValue()).booleanValue(), UiTextKt.customer((UiText) mainViewModel.vivoGnssQuickFixError$delegate.getValue()).resolve(context), reversibleFlowSession.getHasRfOriginRecord(), reversibleFlowSession.getUserRevertedToStock(), ((Boolean) mainViewModel.vivoGnssCardSelected$delegate.getValue()).booleanValue(), (String) mainViewModel.vivoGnssMethod$delegate.getValue(), ((Boolean) mainViewModel.vivoGnssColdReset$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoGnssIsolateCarGps$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoGnssDeepRevert$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoDeepGnssCandidateAvailable$delegate.getValue()).booleanValue(), ((Boolean) mainViewModel.vivoDeepGnssStepAdvanceReady$delegate.getValue()).booleanValue());
    }
}
