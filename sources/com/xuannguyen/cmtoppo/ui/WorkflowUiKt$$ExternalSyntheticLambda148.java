package com.xuannguyen.cmtoppo.ui;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.gestures.ScrollingLogic;
import androidx.compose.foundation.gestures.ScrollingLogic$nestedScrollScope$1;
import androidx.compose.foundation.layout.Arrangement$SpacedAligned;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TooltipKt$$ExternalSyntheticLambda1;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.RulerKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.DpKt;
import androidx.core.os.BundleKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.viewmodel.internal.CloseableCoroutineScope;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.MainActivityKt$$ExternalSyntheticLambda30;
import com.xuannguyen.cmtoppo.MainViewModel;
import com.xuannguyen.cmtoppo.MainViewModel$bridge$16$1;
import com.xuannguyen.cmtoppo.UiText;
import com.xuannguyen.cmtoppo.core.FlashLaunchCoordinator;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.VivoNvBackup;
import com.xuannguyen.cmtoppo.core.VivoSessionLicenseProof;
import com.xuannguyen.cmtoppo.lab.RemoteLabService;
import com.xuannguyen.cmtoppo.lab.RemoteLabUiKt;
import com.xuannguyen.cmtoppo.lab.RemoteLabUiKt$$ExternalSyntheticLambda22;
import com.xuannguyen.cmtoppo.service.AppUpdate;
import com.xuannguyen.cmtoppo.service.DebugActiveFix;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import java.io.File;
import java.lang.invoke.VarHandle;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.math.MathKt;
import kotlin.text.Regex$$ExternalSyntheticLambda0;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.MediaType;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.conscrypt.FileClientSessionCache;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda148 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda148(Object obj, Object obj2, Object obj3, byte b) {
        this.$r8$classId = b;
        this.f$0 = obj;
        this.f$2 = obj2;
        this.f$1 = obj3;
    }

    private final Object invoke$com$xuannguyen$cmtoppo$ui$WorkflowUiKt$$ExternalSyntheticLambda190(Object obj, Object obj2) {
        WorkflowState workflowState = (WorkflowState) this.f$0;
        FlashStepSlice flashStepSlice = (FlashStepSlice) this.f$2;
        ElapsedTimerSlice elapsedTimerSlice = (ElapsedTimerSlice) this.f$1;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        ComposerImpl composerImpl = (ComposerImpl) composer;
        if (composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (workflowState.profile.getUsesUeFlowUi()) {
                composerImpl.startReplaceGroup(-1959478128);
                UeWorkflowUiKt.UePrepareInstallCard(workflowState, composerImpl, 0);
            } else {
                composerImpl.startReplaceGroup(-1959477067);
                WorkflowUiKt.RootWait(flashStepSlice, elapsedTimerSlice, composerImpl, 0);
            }
            composerImpl.end(false);
        } else {
            composerImpl.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:194:0x09af  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        Object objCreateFailure;
        boolean z;
        boolean z2;
        Object obj4;
        Object obj5;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        Object obj6;
        Object obj7;
        byte b = this.$r8$classId;
        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                ((Integer) obj2).getClass();
                WorkflowUiKt.ActionBar((Cta) this.f$0, (UiText) this.f$1, (Cta) this.f$2, (Composer) obj, Updater.updateChangedFlags(65));
                return unit;
            case 1:
                Ref$FloatRef ref$FloatRef = (Ref$FloatRef) this.f$0;
                ScrollingLogic scrollingLogic = (ScrollingLogic) this.f$2;
                ScrollingLogic$nestedScrollScope$1 scrollingLogic$nestedScrollScope$1 = (ScrollingLogic$nestedScrollScope$1) this.f$1;
                float fFloatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                long jM91toOffsettuRUvjQ = scrollingLogic.m91toOffsettuRUvjQ(scrollingLogic.reverseIfNeeded(fFloatValue - ref$FloatRef.element));
                ScrollingLogic scrollingLogic2 = scrollingLogic$nestedScrollScope$1.this$0;
                ref$FloatRef.element += scrollingLogic.reverseIfNeeded(scrollingLogic.m90toFloatk4lQ0M(scrollingLogic2.m88performScroll3eAAhYA(scrollingLogic2.outerStateScope, jM91toOffsettuRUvjQ, 1)));
                return unit;
            case 2:
                ((Integer) obj2).getClass();
                OffsetKt.BoxWithConstraints((Modifier) this.f$0, (Alignment) this.f$2, (ComposableLambdaImpl) this.f$1, (Composer) obj, Updater.updateChangedFlags(3073));
                return unit;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                ((Integer) obj2).getClass();
                BasicTextKt.CoreTextFieldRootBox((Modifier) this.f$0, (TextFieldSelectionManager) this.f$2, (ComposableLambdaImpl) this.f$1, (Composer) obj, Updater.updateChangedFlags(385));
                return unit;
            case 4:
                Modifier modifier = (Modifier) this.f$0;
                MutableState mutableState = (MutableState) this.f$2;
                ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) this.f$1;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    Object objRememberedValue = composerImpl.rememberedValue();
                    if (objRememberedValue == neverEqualPolicy) {
                        obj3 = objRememberedValue;
                        WorkflowUiKt$$ExternalSyntheticLambda94 workflowUiKt$$ExternalSyntheticLambda94 = new WorkflowUiKt$$ExternalSyntheticLambda94((byte) 5);
                        workflowUiKt$$ExternalSyntheticLambda94.f$0 = mutableState;
                        VarHandle.storeStoreFence();
                        composerImpl.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda94);
                        obj3 = workflowUiKt$$ExternalSyntheticLambda94;
                    }
                    obj3 = objRememberedValue;
                    Modifier modifierOnGloballyPositioned = RulerKt.onGloballyPositioned(modifier, (Function1) obj3);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, true);
                    int iHashCode = Long.hashCode(composerImpl.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl, modifierOnGloballyPositioned);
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
                    composableLambdaImpl.invoke((Object) composerImpl, (Object) 0);
                    composerImpl.end(true);
                } else {
                    composerImpl.skipToGroupEnd();
                }
                return unit;
            case 5:
                ((Integer) obj2).getClass();
                BundleKt.LifecycleEventEffect((Lifecycle.Event) this.f$0, (LifecycleOwner) this.f$2, (Function0) this.f$1, (Composer) obj, Updater.updateChangedFlags(7));
                return unit;
            case 6:
                FlashLaunchCoordinator flashLaunchCoordinator = (FlashLaunchCoordinator) this.f$0;
                File file = (File) this.f$2;
                File file2 = (File) this.f$1;
                String str = (String) obj;
                String str2 = (String) obj2;
                if (str != null && !StringsKt.isBlank(str)) {
                    try {
                        VivoNvBackup vivoNvBackup = VivoNvBackup.INSTANCE;
                        VivoNvBackup.writeVivoRfOriginState$default(file, str, null, null, 0, null, 44);
                    } catch (Throwable th) {
                        ResultKt.createFailure(th);
                    }
                    break;
                }
                if (str2 != null && !StringsKt.isBlank(str2)) {
                    try {
                        VivoNvBackup vivoNvBackup2 = VivoNvBackup.INSTANCE;
                        objCreateFailure = VivoNvBackup.readSessionLicenseProof(file2);
                    } catch (Throwable th2) {
                        objCreateFailure = ResultKt.createFailure(th2);
                    }
                    Continuation continuation = null;
                    if (objCreateFailure instanceof Result.Failure) {
                        objCreateFailure = null;
                    }
                    VivoSessionLicenseProof vivoSessionLicenseProof = (VivoSessionLicenseProof) objCreateFailure;
                    if (vivoSessionLicenseProof != null) {
                        MainViewModel mainViewModel = flashLaunchCoordinator.vault.this$0;
                        CloseableCoroutineScope viewModelScope = ViewModelKt.getViewModelScope(mainViewModel);
                        DefaultScheduler defaultScheduler = Dispatchers.Default;
                        DelayKt.launch$default(viewModelScope, DefaultIoScheduler.INSTANCE, new MainViewModel$bridge$16$1((Object) mainViewModel, (Object) str2, (Object) vivoSessionLicenseProof, continuation, (byte) 5), 2);
                    }
                    break;
                }
                return unit;
            case 7:
                MutableState mutableState2 = (MutableState) this.f$0;
                MutableState mutableState3 = (MutableState) this.f$2;
                MutableState mutableState4 = (MutableState) this.f$1;
                String str3 = (String) obj;
                Boolean bool = (Boolean) obj2;
                bool.booleanValue();
                str3.getClass();
                MediaType mediaType = RemoteLabService.JSON_MEDIA;
                RemoteLabUiKt.clearError$app();
                StateFlowImpl stateFlowImpl = RemoteLabService._pairFeedback;
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, "");
                StateFlowImpl stateFlowImpl2 = RemoteLabService._pairFeedbackOk;
                Boolean bool2 = Boolean.FALSE;
                stateFlowImpl2.getClass();
                stateFlowImpl2.updateState(null, bool2);
                if (!str3.equals((String) mutableState2.getValue())) {
                    mutableState3.setValue(null);
                }
                mutableState2.setValue(str3);
                mutableState4.setValue(bool);
                return unit;
            case 8:
                ((Integer) obj2).getClass();
                RemoteLabUiKt.RemoteCodeEightSlotField((String) this.f$0, (Function2) this.f$2, (Function0) this.f$1, (Composer) obj, Updater.updateChangedFlags(1));
                return unit;
            case 9:
                DebugActiveFix debugActiveFix = (DebugActiveFix) this.f$0;
                WorkflowState workflowState = (WorkflowState) this.f$2;
                Function1 function1 = (Function1) this.f$1;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (composerImpl2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    Modifier modifierM118padding3ABfNKs = OffsetKt.m118padding3ABfNKs(companion, 12.0f);
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(8.0f), Alignment.Companion.Start, composerImpl2, 6);
                    int iHashCode2 = Long.hashCode(composerImpl2.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl2.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl2, modifierM118padding3ABfNKs);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$2 = ComposeUiNode.Companion.Constructor;
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(layoutNode$Companion$Constructor$2);
                    } else {
                        composerImpl2.useNode();
                    }
                    Updater.m259setimpl(composerImpl2, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Updater.m257initimpl(composerImpl2, Integer.valueOf(iHashCode2), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Updater.m258reconcileimpl(composerImpl2, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                    Updater.m259setimpl(composerImpl2, modifierMaterializeModifier2, ComposeUiNode.Companion.SetModifier);
                    String str4 = debugActiveFix.summaryVi;
                    AppUpdate appUpdate = debugActiveFix.apkRelease;
                    if (StringsKt.isBlank(str4)) {
                        z = false;
                        composerImpl2.startReplaceGroup(-1494452457);
                    } else {
                        composerImpl2.startReplaceGroup(-1449672461);
                        TextKt.m246TextNvy7gAk(debugActiveFix.summaryVi, null, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl2.consume(TypographyKt.LocalTypography)).bodySmall, composerImpl2, 384, 0, 131066);
                        z = false;
                    }
                    composerImpl2.end(z);
                    String str5 = debugActiveFix.tier;
                    int iHashCode3 = str5.hashCode();
                    if (iHashCode3 != -1442845734) {
                        if (iHashCode3 != 205873704) {
                            if (iHashCode3 == 1856556013 && str5.equals("tier2_apk")) {
                                composerImpl2.startReplaceGroup(-1448758705);
                                if (((appUpdate != null ? Long.valueOf(appUpdate.versionCode) : null) == null || 709 < appUpdate.versionCode) && !(appUpdate == null && workflowState.appUpdate == null)) {
                                    composerImpl2.startReplaceGroup(-1447699652);
                                    if (workflowState.updateDownloading) {
                                        composerImpl2.startReplaceGroup(-1447648905);
                                        ProgressIndicatorKt.m235LinearProgressIndicatorrIrjwxo(SizeKt.fillMaxWidth(companion, 1.0f), 0L, 0L, 0, 0.0f, composerImpl2, 6, 30);
                                        z3 = false;
                                    } else {
                                        z3 = false;
                                        composerImpl2.startReplaceGroup(-1494452457);
                                    }
                                    composerImpl2.end(z3);
                                    String strStringResource = DpKt.stringResource(R.string.repair_cta_tier2, composerImpl2);
                                    boolean z8 = (workflowState.updateDownloading || workflowState.updateInstalling) ? false : true;
                                    Modifier modifierTestTag = TestTagKt.testTag(companion, "repair_apply_tier2");
                                    boolean zChanged = composerImpl2.changed(function1);
                                    Object objRememberedValue2 = composerImpl2.rememberedValue();
                                    Object obj8 = objRememberedValue2;
                                    if (zChanged || objRememberedValue2 == neverEqualPolicy) {
                                        RemoteLabUiKt$$ExternalSyntheticLambda22 remoteLabUiKt$$ExternalSyntheticLambda22 = new RemoteLabUiKt$$ExternalSyntheticLambda22((byte) 24);
                                        remoteLabUiKt$$ExternalSyntheticLambda22.f$0 = function1;
                                        VarHandle.storeStoreFence();
                                        composerImpl2.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda22);
                                        obj8 = remoteLabUiKt$$ExternalSyntheticLambda22;
                                    }
                                    KitKt.PrimaryButton(strStringResource, z8, modifierTestTag, false, (Function0) obj8, composerImpl2, 384, 8);
                                    z4 = false;
                                    composerImpl2.end(false);
                                } else {
                                    composerImpl2.startReplaceGroup(-1448451805);
                                    String strStringResource2 = DpKt.stringResource(R.string.repair_cta_tier1, composerImpl2);
                                    boolean z9 = !workflowState.getRunning();
                                    Modifier modifierTestTag2 = TestTagKt.testTag(companion, "repair_apply_tier1");
                                    boolean zChangedInstance = composerImpl2.changedInstance(workflowState) | composerImpl2.changed(function1);
                                    Object objRememberedValue3 = composerImpl2.rememberedValue();
                                    Object obj9 = objRememberedValue3;
                                    if (zChangedInstance || objRememberedValue3 == neverEqualPolicy) {
                                        WorkflowUiKt$$ExternalSyntheticLambda17 workflowUiKt$$ExternalSyntheticLambda17 = new WorkflowUiKt$$ExternalSyntheticLambda17((byte) 3);
                                        workflowUiKt$$ExternalSyntheticLambda17.f$1 = workflowState;
                                        workflowUiKt$$ExternalSyntheticLambda17.f$0 = function1;
                                        VarHandle.storeStoreFence();
                                        composerImpl2.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda17);
                                        obj9 = workflowUiKt$$ExternalSyntheticLambda17;
                                    }
                                    KitKt.PrimaryButton(strStringResource2, z9, modifierTestTag2, false, (Function0) obj9, composerImpl2, 384, 8);
                                    z4 = false;
                                    composerImpl2.end(false);
                                }
                                composerImpl2.end(z4);
                            } else {
                                z2 = false;
                            }
                        } else if (str5.equals("tier1_runtime")) {
                            composerImpl2.startReplaceGroup(-1293682041);
                            String strStringResource3 = DpKt.stringResource(R.string.repair_cta_tier1, composerImpl2);
                            boolean z10 = !workflowState.getRunning();
                            Modifier modifierTestTag3 = TestTagKt.testTag(companion, "repair_apply_tier1");
                            boolean zChangedInstance2 = composerImpl2.changedInstance(workflowState) | composerImpl2.changed(function1);
                            Object objRememberedValue4 = composerImpl2.rememberedValue();
                            if (zChangedInstance2 || objRememberedValue4 == neverEqualPolicy) {
                                obj5 = objRememberedValue4;
                                WorkflowUiKt$$ExternalSyntheticLambda17 workflowUiKt$$ExternalSyntheticLambda18 = new WorkflowUiKt$$ExternalSyntheticLambda17((byte) 2);
                                workflowUiKt$$ExternalSyntheticLambda18.f$1 = workflowState;
                                workflowUiKt$$ExternalSyntheticLambda18.f$0 = function1;
                                VarHandle.storeStoreFence();
                                composerImpl2.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda18);
                                obj5 = workflowUiKt$$ExternalSyntheticLambda18;
                            }
                            KitKt.PrimaryButton(strStringResource3, z10, modifierTestTag3, false, (Function0) obj5, composerImpl2, 384, 8);
                            composerImpl2.end(false);
                        } else {
                            z2 = false;
                        }
                        composerImpl2.end(true);
                    } else {
                        z2 = false;
                        if (str5.equals("tier3_reinstall")) {
                            composerImpl2.startReplaceGroup(-1293603437);
                            String strStringResource4 = DpKt.stringResource(R.string.repair_cta_tier3, composerImpl2);
                            Modifier modifierTestTag4 = TestTagKt.testTag(companion, "repair_apply_tier3");
                            boolean zChanged2 = composerImpl2.changed(function1);
                            Object objRememberedValue5 = composerImpl2.rememberedValue();
                            if (zChanged2 || objRememberedValue5 == neverEqualPolicy) {
                                obj4 = objRememberedValue5;
                                RemoteLabUiKt$$ExternalSyntheticLambda22 remoteLabUiKt$$ExternalSyntheticLambda23 = new RemoteLabUiKt$$ExternalSyntheticLambda22((byte) 25);
                                remoteLabUiKt$$ExternalSyntheticLambda23.f$0 = function1;
                                VarHandle.storeStoreFence();
                                composerImpl2.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda23);
                                obj4 = remoteLabUiKt$$ExternalSyntheticLambda23;
                            }
                            KitKt.PrimaryButton(strStringResource4, true, modifierTestTag4, false, (Function0) obj4, composerImpl2, 432, 8);
                            z2 = false;
                        }
                        composerImpl2.end(z2);
                        composerImpl2.end(true);
                    }
                    composerImpl2.startReplaceGroup(-1494452457);
                    composerImpl2.end(z2);
                    composerImpl2.end(true);
                } else {
                    composerImpl2.skipToGroupEnd();
                }
                return unit;
            case 10:
                UeDevGuideSpec ueDevGuideSpec = (UeDevGuideSpec) this.f$0;
                MutableState mutableState5 = (MutableState) this.f$2;
                MutableState mutableState6 = (MutableState) this.f$1;
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl3 = (ComposerImpl) composer3;
                if (composerImpl3.shouldExecute((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                    Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(companion, 16.0f, 14.0f);
                    Arrangement$SpacedAligned arrangement$SpacedAlignedM123spacedBy0680j_4 = OffsetKt.m123spacedBy0680j_4(10.0f);
                    BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
                    ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement$SpacedAlignedM123spacedBy0680j_4, horizontal, composerImpl3, 6);
                    int iHashCode4 = Long.hashCode(composerImpl3.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composerImpl3.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(composerImpl3, modifierM119paddingVpY3zN4);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$3 = ComposeUiNode.Companion.Constructor;
                    composerImpl3.startReusableNode();
                    if (composerImpl3.inserting) {
                        composerImpl3.createNode(layoutNode$Companion$Constructor$3);
                    } else {
                        composerImpl3.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
                    Updater.m259setimpl(composerImpl3, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$2 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, composeUiNode$Companion$SetModifier$2);
                    Integer numValueOf = Integer.valueOf(iHashCode4);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$3 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    Updater.m257initimpl(composerImpl3, numValueOf, composeUiNode$Companion$SetModifier$3);
                    OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$1 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
                    Updater.m258reconcileimpl(composerImpl3, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$4 = ComposeUiNode.Companion.SetModifier;
                    Updater.m259setimpl(composerImpl3, modifierMaterializeModifier3, composeUiNode$Companion$SetModifier$4);
                    Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.SpaceBetween, Alignment.Companion.CenterVertically, composerImpl3, 54);
                    int iHashCode5 = Long.hashCode(composerImpl3.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = composerImpl3.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier4 = AbsoluteAlignment.materializeModifier(composerImpl3, modifierFillMaxWidth);
                    composerImpl3.startReusableNode();
                    if (composerImpl3.inserting) {
                        composerImpl3.createNode(layoutNode$Companion$Constructor$3);
                    } else {
                        composerImpl3.useNode();
                    }
                    Updater.m259setimpl(composerImpl3, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, composeUiNode$Companion$SetModifier$2);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode5, composerImpl3, composeUiNode$Companion$SetModifier$3, composerImpl3, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    Updater.m259setimpl(composerImpl3, modifierMaterializeModifier4, composeUiNode$Companion$SetModifier$4);
                    String strStringResource5 = DpKt.stringResource(R.string.ue_conn_dev_title, composerImpl3);
                    Modifier modifierM122paddingqDBjuR0$default = OffsetKt.m122paddingqDBjuR0$default(new LayoutWeightElement(1.0f, true), 0.0f, 0.0f, 8.0f, 0.0f, 11);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
                    TextKt.m246TextNvy7gAk(strStringResource5, modifierM122paddingqDBjuR0$default, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl3.consume(staticProvidableCompositionLocal)).titleMedium, composerImpl3, 384, 0, 131064);
                    boolean zBooleanValue = ((Boolean) mutableState6.getValue()).booleanValue();
                    boolean zChanged3 = composerImpl3.changed(mutableState6);
                    Object objRememberedValue6 = composerImpl3.rememberedValue();
                    Object obj10 = objRememberedValue6;
                    if (zChanged3 || objRememberedValue6 == neverEqualPolicy) {
                        WorkflowUiKt$$ExternalSyntheticLambda94 workflowUiKt$$ExternalSyntheticLambda95 = new WorkflowUiKt$$ExternalSyntheticLambda94((byte) 19);
                        workflowUiKt$$ExternalSyntheticLambda95.f$0 = mutableState6;
                        VarHandle.storeStoreFence();
                        composerImpl3.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda95);
                        obj10 = workflowUiKt$$ExternalSyntheticLambda95;
                    }
                    UeWorkflowUiKt.UeSettingsLanguagePill(zBooleanValue, (Function1) obj10, composerImpl3, 0);
                    composerImpl3.end(true);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_conn_dev_badge, composerImpl3), OffsetKt.m119paddingVpY3zN4(ImageKt.m38backgroundbw27NRU(companion, ColorKt.SuccessContainer, RoundedCornerShapeKt.CircleShape), 10.0f, 4.0f), ColorKt.Success, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl3.consume(staticProvidableCompositionLocal)).labelSmall, composerImpl3, 384, 0, 131064);
                    UeWorkflowUiKt.UeNumberedStepRow(1, DpKt.stringResource(ueDevGuideSpec.s1Title, composerImpl3), DpKt.stringResource(ueDevGuideSpec.s1Body, composerImpl3), composerImpl3, 6);
                    UeWorkflowUiKt.UeNumberedStepRow(2, DpKt.stringResource(ueDevGuideSpec.s2Title, composerImpl3), DpKt.stringResource(ueDevGuideSpec.s2Body, composerImpl3), composerImpl3, 6);
                    UeWorkflowUiKt.UeNumberedStepRow(3, DpKt.stringResource(R.string.ue_conn_dev_s3_title, composerImpl3), DpKt.stringResource(R.string.ue_conn_dev_s3_body, composerImpl3), composerImpl3, 6);
                    if (ueDevGuideSpec.showColorOsPhotos) {
                        composerImpl3.startReplaceGroup(-1237738072);
                        KitKt.Hairline(null, composerImpl3, 0);
                        String strStringResource6 = DpKt.stringResource(((Boolean) mutableState5.getValue()).booleanValue() ? R.string.ue_conn_photos_hide : R.string.ue_conn_photos_show, composerImpl3);
                        boolean zChanged4 = composerImpl3.changed(mutableState5);
                        Object objRememberedValue7 = composerImpl3.rememberedValue();
                        Object obj11 = objRememberedValue7;
                        if (zChanged4 || objRememberedValue7 == neverEqualPolicy) {
                            TooltipKt$$ExternalSyntheticLambda1 tooltipKt$$ExternalSyntheticLambda1 = new TooltipKt$$ExternalSyntheticLambda1((byte) 26);
                            tooltipKt$$ExternalSyntheticLambda1.f$0 = mutableState5;
                            VarHandle.storeStoreFence();
                            composerImpl3.updateRememberedValue(tooltipKt$$ExternalSyntheticLambda1);
                            obj11 = tooltipKt$$ExternalSyntheticLambda1;
                        }
                        UeWorkflowUiKt.m688UeTextLinkcf5BqRc(strStringResource6, "toggle_dev_photos", 0L, (Function0) obj11, composerImpl3, 48, 4);
                        if (((Boolean) mutableState5.getValue()).booleanValue()) {
                            composerImpl3.startReplaceGroup(-1237479284);
                            ColumnMeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(12.0f), horizontal, composerImpl3, 6);
                            int iHashCode6 = Long.hashCode(composerImpl3.compositeKeyHashCode);
                            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope5 = composerImpl3.currentCompositionLocalScope();
                            Modifier modifierMaterializeModifier5 = AbsoluteAlignment.materializeModifier(composerImpl3, companion);
                            composerImpl3.startReusableNode();
                            if (composerImpl3.inserting) {
                                composerImpl3.createNode(layoutNode$Companion$Constructor$3);
                            } else {
                                composerImpl3.useNode();
                            }
                            Updater.m259setimpl(composerImpl3, columnMeasurePolicy3, composeUiNode$Companion$SetModifier$1);
                            Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope5, composeUiNode$Companion$SetModifier$2);
                            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode6, composerImpl3, composeUiNode$Companion$SetModifier$3, composerImpl3, ownerSnapshotObserver$onCommitAffectingLayout$1);
                            Updater.m259setimpl(composerImpl3, modifierMaterializeModifier5, composeUiNode$Companion$SetModifier$4);
                            UeWorkflowUiKt.UeAnnotatedGuidePhoto(((Boolean) mutableState6.getValue()).booleanValue() ? R.drawable.guide_version_entry_en : R.drawable.guide_version_entry_vi, DpKt.stringResource(R.string.ue_conn_dev_photo_1, composerImpl3), false, composerImpl3, 0, 12);
                            UeWorkflowUiKt.UeAnnotatedGuidePhoto(((Boolean) mutableState6.getValue()).booleanValue() ? R.drawable.guide_build_number_en : R.drawable.guide_build_number_vi, DpKt.stringResource(R.string.ue_conn_dev_photo_2, composerImpl3), false, composerImpl3, 0, 12);
                            TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.guide_photo_note, composerImpl3), null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl3.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl3, 384, 0, 131066);
                            z5 = true;
                            composerImpl3.end(true);
                            z6 = false;
                        } else {
                            z5 = true;
                            z6 = false;
                            composerImpl3.startReplaceGroup(-1578704902);
                        }
                        composerImpl3.end(z6);
                    } else {
                        z5 = true;
                        z6 = false;
                        composerImpl3.startReplaceGroup(-1578704902);
                    }
                    composerImpl3.end(z6);
                    composerImpl3.end(z5);
                } else {
                    composerImpl3.skipToGroupEnd();
                }
                return unit;
            case 11:
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.UePreparationCard((WorkflowState) this.f$2, (Cta) this.f$0, (Function1) this.f$1, (Composer) obj, Updater.updateChangedFlags(1));
                return unit;
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                ComposableLambdaImpl composableLambdaImpl2 = (ComposableLambdaImpl) this.f$0;
                WorkflowState workflowState2 = (WorkflowState) this.f$2;
                String str6 = (String) this.f$1;
                Composer composer4 = (Composer) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl4 = (ComposerImpl) composer4;
                if (composerImpl4.shouldExecute((iIntValue4 & 3) != 2, iIntValue4 & 1)) {
                    Modifier modifierM119paddingVpY3zN5 = OffsetKt.m119paddingVpY3zN4(companion, 14.0f, 12.0f);
                    RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(OffsetKt.SpaceBetween, Alignment.Companion.CenterVertically, composerImpl4, 54);
                    int iHashCode7 = Long.hashCode(composerImpl4.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope6 = composerImpl4.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier6 = AbsoluteAlignment.materializeModifier(composerImpl4, modifierM119paddingVpY3zN5);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$4 = ComposeUiNode.Companion.Constructor;
                    composerImpl4.startReusableNode();
                    if (composerImpl4.inserting) {
                        composerImpl4.createNode(layoutNode$Companion$Constructor$4);
                    } else {
                        composerImpl4.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$5 = ComposeUiNode.Companion.SetMeasurePolicy;
                    Updater.m259setimpl(composerImpl4, rowMeasurePolicy2, composeUiNode$Companion$SetModifier$5);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$6 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    Updater.m259setimpl(composerImpl4, persistentCompositionLocalHashMapCurrentCompositionLocalScope6, composeUiNode$Companion$SetModifier$6);
                    Integer numValueOf2 = Integer.valueOf(iHashCode7);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$7 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    Updater.m257initimpl(composerImpl4, numValueOf2, composeUiNode$Companion$SetModifier$7);
                    OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$2 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
                    Updater.m258reconcileimpl(composerImpl4, ownerSnapshotObserver$onCommitAffectingLayout$2);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$8 = ComposeUiNode.Companion.SetModifier;
                    Modifier modifierM122paddingqDBjuR0$default2 = OffsetKt.m122paddingqDBjuR0$default(ErrorCode$EnumUnboxingLocalUtility.m(composerImpl4, modifierMaterializeModifier6, composeUiNode$Companion$SetModifier$8, 1.0f, true), 0.0f, 0.0f, 10.0f, 0.0f, 11);
                    ColumnMeasurePolicy columnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(2.0f), Alignment.Companion.Start, composerImpl4, 6);
                    int iHashCode8 = Long.hashCode(composerImpl4.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope7 = composerImpl4.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier7 = AbsoluteAlignment.materializeModifier(composerImpl4, modifierM122paddingqDBjuR0$default2);
                    composerImpl4.startReusableNode();
                    if (composerImpl4.inserting) {
                        composerImpl4.createNode(layoutNode$Companion$Constructor$4);
                    } else {
                        composerImpl4.useNode();
                    }
                    Updater.m259setimpl(composerImpl4, columnMeasurePolicy4, composeUiNode$Companion$SetModifier$5);
                    Updater.m259setimpl(composerImpl4, persistentCompositionLocalHashMapCurrentCompositionLocalScope7, composeUiNode$Companion$SetModifier$6);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode8, composerImpl4, composeUiNode$Companion$SetModifier$7, composerImpl4, ownerSnapshotObserver$onCommitAffectingLayout$2);
                    Updater.m259setimpl(composerImpl4, modifierMaterializeModifier7, composeUiNode$Companion$SetModifier$8);
                    String strUeCleanTitle = UeWorkflowUiKt.ueCleanTitle(workflowState2.profile, workflowState2.device.vivoCnCameraInstalled, workflowState2.getVivoCnCameraMode().equals("rollback"), composerImpl4, 0);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = TypographyKt.LocalTypography;
                    TextStyle textStyle = ((Typography) composerImpl4.consume(staticProvidableCompositionLocal2)).titleSmall;
                    TextStyle textStyle2 = WorkflowUiKt.Tabular;
                    TextKt.m246TextNvy7gAk(strUeCleanTitle, null, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, textStyle.merge(textStyle2), composerImpl4, 384, 0, 131066);
                    TextKt.m246TextNvy7gAk(str6, null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl4.consume(staticProvidableCompositionLocal2)).bodySmall.merge(textStyle2), composerImpl4, 384, 0, 131066);
                    composerImpl4.end(true);
                    composableLambdaImpl2.invoke((Object) composerImpl4, (Object) 0);
                    composerImpl4.end(true);
                } else {
                    composerImpl4.skipToGroupEnd();
                }
                return unit;
            case 13:
                UeCompletionSpec ueCompletionSpec = (UeCompletionSpec) this.f$0;
                WorkflowState workflowState3 = (WorkflowState) this.f$2;
                Function1 function2 = (Function1) this.f$1;
                Composer composer5 = (Composer) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl5 = (ComposerImpl) composer5;
                if (composerImpl5.shouldExecute((iIntValue5 & 3) != 2, iIntValue5 & 1)) {
                    Modifier modifierM119paddingVpY3zN6 = OffsetKt.m119paddingVpY3zN4(companion, 16.0f, 16.0f);
                    ColumnMeasurePolicy columnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(12.0f), Alignment.Companion.Start, composerImpl5, 6);
                    int iHashCode9 = Long.hashCode(composerImpl5.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope8 = composerImpl5.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier8 = AbsoluteAlignment.materializeModifier(composerImpl5, modifierM119paddingVpY3zN6);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$5 = ComposeUiNode.Companion.Constructor;
                    composerImpl5.startReusableNode();
                    if (composerImpl5.inserting) {
                        composerImpl5.createNode(layoutNode$Companion$Constructor$5);
                    } else {
                        composerImpl5.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$9 = ComposeUiNode.Companion.SetMeasurePolicy;
                    Updater.m259setimpl(composerImpl5, columnMeasurePolicy5, composeUiNode$Companion$SetModifier$9);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$10 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    Updater.m259setimpl(composerImpl5, persistentCompositionLocalHashMapCurrentCompositionLocalScope8, composeUiNode$Companion$SetModifier$10);
                    Integer numValueOf3 = Integer.valueOf(iHashCode9);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$11 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    Updater.m257initimpl(composerImpl5, numValueOf3, composeUiNode$Companion$SetModifier$11);
                    OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$3 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
                    Updater.m258reconcileimpl(composerImpl5, ownerSnapshotObserver$onCommitAffectingLayout$3);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetModifier;
                    Updater.m259setimpl(composerImpl5, modifierMaterializeModifier8, composeUiNode$Companion$SetModifier$12);
                    RowMeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(11.0f), Alignment.Companion.CenterVertically, composerImpl5, 54);
                    int iHashCode10 = Long.hashCode(composerImpl5.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope9 = composerImpl5.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier9 = AbsoluteAlignment.materializeModifier(composerImpl5, companion);
                    composerImpl5.startReusableNode();
                    if (composerImpl5.inserting) {
                        composerImpl5.createNode(layoutNode$Companion$Constructor$5);
                    } else {
                        composerImpl5.useNode();
                    }
                    Updater.m259setimpl(composerImpl5, rowMeasurePolicy3, composeUiNode$Companion$SetModifier$9);
                    Updater.m259setimpl(composerImpl5, persistentCompositionLocalHashMapCurrentCompositionLocalScope9, composeUiNode$Companion$SetModifier$10);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode10, composerImpl5, composeUiNode$Companion$SetModifier$11, composerImpl5, ownerSnapshotObserver$onCommitAffectingLayout$3);
                    Updater.m259setimpl(composerImpl5, modifierMaterializeModifier9, composeUiNode$Companion$SetModifier$12);
                    Modifier modifierM38backgroundbw27NRU = ImageKt.m38backgroundbw27NRU(SizeKt.m132size3ABfNKs(companion, 32.0f), ColorKt.WarningContainer, ShapeKt.TagShape);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                    int iHashCode11 = Long.hashCode(composerImpl5.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope10 = composerImpl5.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier10 = AbsoluteAlignment.materializeModifier(composerImpl5, modifierM38backgroundbw27NRU);
                    composerImpl5.startReusableNode();
                    if (composerImpl5.inserting) {
                        composerImpl5.createNode(layoutNode$Companion$Constructor$5);
                    } else {
                        composerImpl5.useNode();
                    }
                    Updater.m259setimpl(composerImpl5, measurePolicyMaybeCachedBoxMeasurePolicy2, composeUiNode$Companion$SetModifier$9);
                    Updater.m259setimpl(composerImpl5, persistentCompositionLocalHashMapCurrentCompositionLocalScope10, composeUiNode$Companion$SetModifier$10);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode11, composerImpl5, composeUiNode$Companion$SetModifier$11, composerImpl5, ownerSnapshotObserver$onCommitAffectingLayout$3);
                    Updater.m259setimpl(composerImpl5, modifierMaterializeModifier10, composeUiNode$Companion$SetModifier$12);
                    IconKt.m225Iconww6aTOc(MathKt.getErrorOutline(), null, SizeKt.m132size3ABfNKs(companion, 18.0f), ColorKt.Warning, composerImpl5, 3504, 0);
                    composerImpl5.end(true);
                    String strStringResource7 = DpKt.stringResource(ueCompletionSpec.titleRes.intValue(), composerImpl5);
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal3 = TypographyKt.LocalTypography;
                    TextStyle textStyle3 = ((Typography) composerImpl5.consume(staticProvidableCompositionLocal3)).titleMedium;
                    FontWeight fontWeight = FontWeight.Bold;
                    long j = ColorKt.Ink;
                    TextKt.m246TextNvy7gAk(strStringResource7, layoutWeightElement, j, 0L, fontWeight, null, 0L, null, 0L, 0, false, 0, 0, textStyle3, composerImpl5, 1573248, 0, 131000);
                    composerImpl5.end(true);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(ueCompletionSpec.bodyRes, composerImpl5), null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl5.consume(staticProvidableCompositionLocal3)).bodyMedium, composerImpl5, 384, 0, 131066);
                    if (ueCompletionSpec.supportBox) {
                        composerImpl5.startReplaceGroup(2113821534);
                        z7 = false;
                        UeWorkflowUiKt.UeSupportSessionBox(workflowState3.sessionId, function2, composerImpl5, 0);
                    } else {
                        z7 = false;
                        composerImpl5.startReplaceGroup(822479666);
                    }
                    composerImpl5.end(z7);
                    composerImpl5.end(true);
                } else {
                    composerImpl5.skipToGroupEnd();
                }
                return unit;
            case 14:
                String str7 = (String) this.f$0;
                Bitmap bitmap = (Bitmap) this.f$2;
                String str8 = (String) this.f$1;
                Composer composer6 = (Composer) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl6 = (ComposerImpl) composer6;
                if (composerImpl6.shouldExecute((iIntValue6 & 3) != 2, iIntValue6 & 1)) {
                    Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
                    ColumnMeasurePolicy columnMeasurePolicy6 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(10.0f), Alignment.Companion.CenterHorizontally, composerImpl6, 54);
                    int iHashCode12 = Long.hashCode(composerImpl6.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope11 = composerImpl6.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier11 = AbsoluteAlignment.materializeModifier(composerImpl6, modifierFillMaxWidth2);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$6 = ComposeUiNode.Companion.Constructor;
                    composerImpl6.startReusableNode();
                    if (composerImpl6.inserting) {
                        composerImpl6.createNode(layoutNode$Companion$Constructor$6);
                    } else {
                        composerImpl6.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetMeasurePolicy;
                    Updater.m259setimpl(composerImpl6, columnMeasurePolicy6, composeUiNode$Companion$SetModifier$13);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    Updater.m259setimpl(composerImpl6, persistentCompositionLocalHashMapCurrentCompositionLocalScope11, composeUiNode$Companion$SetModifier$14);
                    Integer numValueOf4 = Integer.valueOf(iHashCode12);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    Updater.m257initimpl(composerImpl6, numValueOf4, composeUiNode$Companion$SetModifier$15);
                    OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$4 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
                    Updater.m258reconcileimpl(composerImpl6, ownerSnapshotObserver$onCommitAffectingLayout$4);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$16 = ComposeUiNode.Companion.SetModifier;
                    Updater.m259setimpl(composerImpl6, modifierMaterializeModifier11, composeUiNode$Companion$SetModifier$16);
                    Modifier modifierM132size3ABfNKs = SizeKt.m132size3ABfNKs(companion, 260.0f);
                    long j2 = ColorKt.CanvasSurface;
                    RoundedCornerShape roundedCornerShape = ShapeKt.CardShape;
                    Modifier modifierM118padding3ABfNKs2 = OffsetKt.m118padding3ABfNKs(ImageKt.m39borderxT4_qwU(ImageKt.m38backgroundbw27NRU(modifierM132size3ABfNKs, j2, roundedCornerShape), 1.0f, ColorKt.Separator, roundedCornerShape), 12.0f);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                    int iHashCode13 = Long.hashCode(composerImpl6.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope12 = composerImpl6.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier12 = AbsoluteAlignment.materializeModifier(composerImpl6, modifierM118padding3ABfNKs2);
                    composerImpl6.startReusableNode();
                    if (composerImpl6.inserting) {
                        composerImpl6.createNode(layoutNode$Companion$Constructor$6);
                    } else {
                        composerImpl6.useNode();
                    }
                    Updater.m259setimpl(composerImpl6, measurePolicyMaybeCachedBoxMeasurePolicy3, composeUiNode$Companion$SetModifier$13);
                    Updater.m259setimpl(composerImpl6, persistentCompositionLocalHashMapCurrentCompositionLocalScope12, composeUiNode$Companion$SetModifier$14);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode13, composerImpl6, composeUiNode$Companion$SetModifier$15, composerImpl6, ownerSnapshotObserver$onCommitAffectingLayout$4);
                    Updater.m259setimpl(composerImpl6, modifierMaterializeModifier12, composeUiNode$Companion$SetModifier$16);
                    ImageKt.m37Image5hnEew(new AndroidImageBitmap(bitmap), str8, SizeKt.FillWholeMaxSize, composerImpl6, 384);
                    composerImpl6.end(true);
                    if (StringsKt.isBlank(str7)) {
                        composerImpl6.startReplaceGroup(1869239344);
                    } else {
                        composerImpl6.startReplaceGroup(-2055913328);
                        TextKt.m246TextNvy7gAk(str7, null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl6.consume(TypographyKt.LocalTypography)).bodySmall.merge(WorkflowUiKt.Tabular), composerImpl6, 384, 0, 131066);
                    }
                    composerImpl6.end(false);
                    composerImpl6.end(true);
                } else {
                    composerImpl6.skipToGroupEnd();
                }
                return unit;
            case 15:
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.UeVivoPhaseRow((String) this.f$0, (String) this.f$2, (String) this.f$1, (Composer) obj, Updater.updateChangedFlags(7));
                return unit;
            case 16:
                WorkflowState workflowState4 = (WorkflowState) this.f$0;
                Context context = (Context) this.f$2;
                MutableState mutableState7 = (MutableState) this.f$1;
                Composer composer7 = (Composer) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl7 = (ComposerImpl) composer7;
                if (composerImpl7.shouldExecute((iIntValue7 & 3) != 2, iIntValue7 & 1)) {
                    boolean z11 = !workflowState4.getRunning();
                    Modifier modifierTestTag5 = TestTagKt.testTag(companion, "usdt_paste_txid");
                    PaddingValuesImpl paddingValuesImpl = new PaddingValuesImpl(10.0f, 4.0f, 10.0f, 4.0f);
                    boolean zChangedInstance3 = composerImpl7.changedInstance(context) | composerImpl7.changed(mutableState7);
                    Object objRememberedValue8 = composerImpl7.rememberedValue();
                    if (zChangedInstance3 || objRememberedValue8 == neverEqualPolicy) {
                        obj6 = objRememberedValue8;
                        MainActivityKt$$ExternalSyntheticLambda30 mainActivityKt$$ExternalSyntheticLambda30 = new MainActivityKt$$ExternalSyntheticLambda30((byte) 1);
                        mainActivityKt$$ExternalSyntheticLambda30.f$0 = context;
                        mainActivityKt$$ExternalSyntheticLambda30.f$1 = mutableState7;
                        VarHandle.storeStoreFence();
                        composerImpl7.updateRememberedValue(mainActivityKt$$ExternalSyntheticLambda30);
                        obj6 = mainActivityKt$$ExternalSyntheticLambda30;
                    }
                    ButtonKt.TextButton((Function0) obj6, modifierTestTag5, z11, null, null, paddingValuesImpl, KitKt.lambda$2001475719, composerImpl7, 817889328, 376);
                } else {
                    composerImpl7.skipToGroupEnd();
                }
                return unit;
            case 17:
                WorkflowState workflowState5 = (WorkflowState) this.f$0;
                Function1 function3 = (Function1) this.f$2;
                Function1 function4 = (Function1) this.f$1;
                Composer composer8 = (Composer) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl8 = (ComposerImpl) composer8;
                if (composerImpl8.shouldExecute((iIntValue8 & 3) != 2, iIntValue8 & 1)) {
                    Modifier modifierFillMaxWidth3 = SizeKt.fillMaxWidth(companion, 1.0f);
                    ColumnMeasurePolicy columnMeasurePolicy7 = ColumnKt.columnMeasurePolicy(OffsetKt.Top, Alignment.Companion.Start, composerImpl8, 0);
                    int iHashCode14 = Long.hashCode(composerImpl8.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope13 = composerImpl8.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier13 = AbsoluteAlignment.materializeModifier(composerImpl8, modifierFillMaxWidth3);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$7 = ComposeUiNode.Companion.Constructor;
                    composerImpl8.startReusableNode();
                    if (composerImpl8.inserting) {
                        composerImpl8.createNode(layoutNode$Companion$Constructor$7);
                    } else {
                        composerImpl8.useNode();
                    }
                    Updater.m259setimpl(composerImpl8, columnMeasurePolicy7, ComposeUiNode.Companion.SetMeasurePolicy);
                    Updater.m259setimpl(composerImpl8, persistentCompositionLocalHashMapCurrentCompositionLocalScope13, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Updater.m257initimpl(composerImpl8, Integer.valueOf(iHashCode14), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Updater.m258reconcileimpl(composerImpl8, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                    Updater.m259setimpl(composerImpl8, modifierMaterializeModifier13, ComposeUiNode.Companion.SetModifier);
                    KitKt.LiveRepairTrackerCard(workflowState5, function3, function4, true, RepairCardDisplayMode.COLLAPSED_BELOW, true, composerImpl8, 224256, 0);
                    composerImpl8.end(true);
                } else {
                    composerImpl8.skipToGroupEnd();
                }
                return unit;
            case 18:
                return invoke$com$xuannguyen$cmtoppo$ui$WorkflowUiKt$$ExternalSyntheticLambda190(obj, obj2);
            default:
                AppUpdate appUpdate2 = (AppUpdate) this.f$0;
                MutableState mutableState8 = (MutableState) this.f$2;
                ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState = (ParcelableSnapshotMutableLongState) this.f$1;
                Composer composer9 = (Composer) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl9 = (ComposerImpl) composer9;
                if (composerImpl9.shouldExecute((iIntValue9 & 3) != 2, iIntValue9 & 1)) {
                    String str9 = appUpdate2.versionName;
                    boolean zChanged5 = composerImpl9.changed(mutableState8);
                    Object objRememberedValue9 = composerImpl9.rememberedValue();
                    if (zChanged5 || objRememberedValue9 == neverEqualPolicy) {
                        obj7 = objRememberedValue9;
                        WorkflowUiKt$$ExternalSyntheticLambda33 workflowUiKt$$ExternalSyntheticLambda33 = new WorkflowUiKt$$ExternalSyntheticLambda33((byte) 27);
                        workflowUiKt$$ExternalSyntheticLambda33.f$0 = mutableState8;
                        VarHandle.storeStoreFence();
                        composerImpl9.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda33);
                        obj7 = workflowUiKt$$ExternalSyntheticLambda33;
                    }
                    Function0 function0 = (Function0) obj7;
                    boolean zChanged6 = composerImpl9.changed(parcelableSnapshotMutableLongState) | composerImpl9.changed(appUpdate2);
                    Object objRememberedValue10 = composerImpl9.rememberedValue();
                    Object obj12 = objRememberedValue10;
                    if (zChanged6 || objRememberedValue10 == neverEqualPolicy) {
                        Regex$$ExternalSyntheticLambda0 regex$$ExternalSyntheticLambda0 = new Regex$$ExternalSyntheticLambda0((byte) 4);
                        regex$$ExternalSyntheticLambda0.f$0 = appUpdate2;
                        regex$$ExternalSyntheticLambda0.f$1 = parcelableSnapshotMutableLongState;
                        VarHandle.storeStoreFence();
                        composerImpl9.updateRememberedValue(regex$$ExternalSyntheticLambda0);
                        obj12 = regex$$ExternalSyntheticLambda0;
                    }
                    WorkflowUiKt.HomeAppUpdateBanner(str9, function0, (Function0) obj12, composerImpl9, 0);
                } else {
                    composerImpl9.skipToGroupEnd();
                }
                return unit;
        }
    }

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda148(byte b) {
        this.$r8$classId = b;
    }
}
