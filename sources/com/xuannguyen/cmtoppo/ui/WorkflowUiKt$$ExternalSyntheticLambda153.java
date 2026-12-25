package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.foundation.layout.Arrangement$SpacedAligned;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.selection.SimpleLayoutKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.material3.MotionScheme$StandardMotionSchemeImpl;
import androidx.compose.material3.Shapes;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.service.ServiceReceipt;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import java.lang.invoke.VarHandle;
import java.time.Instant;
import java.time.format.DateTimeFormatter;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda153 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ Object f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ Object f$5;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda153(ServiceReceipt serviceReceipt, int i, String str, DateTimeFormatter dateTimeFormatter, WorkflowState workflowState, Function1 function1) {
        this.$r8$classId = (byte) 3;
        this.f$2 = serviceReceipt;
        this.f$4 = i;
        this.f$1 = str;
        this.f$3 = dateTimeFormatter;
        this.f$0 = workflowState;
        this.f$5 = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v24 */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ?? r3;
        boolean z;
        Object objCreateFailure;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                ((Integer) obj2).getClass();
                WorkflowUiKt.SupportRequestSheet((WorkflowState) this.f$0, (String) this.f$1, (String) this.f$2, (String) this.f$3, this.f$4, (Function3) this.f$5, (Composer) obj, Updater.updateChangedFlags(1));
                break;
            case 1:
                Transition transition = (Transition) this.f$0;
                Transition.TransitionAnimationState transitionAnimationState = (Transition.TransitionAnimationState) this.f$1;
                Object obj3 = this.f$2;
                Object obj4 = this.f$3;
                FiniteAnimationSpec finiteAnimationSpec = (FiniteAnimationSpec) this.f$5;
                int i = this.f$4;
                ((Integer) obj2).getClass();
                TransitionKt.UpdateInitialAndTargetValues(transition, transitionAnimationState, obj3, obj4, finiteAnimationSpec, (Composer) obj, Updater.updateChangedFlags(i | 1));
                break;
            case 2:
                ColorScheme colorScheme = (ColorScheme) this.f$0;
                MotionScheme$StandardMotionSchemeImpl motionScheme$StandardMotionSchemeImpl = (MotionScheme$StandardMotionSchemeImpl) this.f$1;
                Shapes shapes = (Shapes) this.f$2;
                Typography typography = (Typography) this.f$3;
                ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) this.f$5;
                int i2 = this.f$4;
                ((Integer) obj2).getClass();
                MaterialThemeKt.MaterialTheme(colorScheme, motionScheme$StandardMotionSchemeImpl, shapes, typography, composableLambdaImpl, (Composer) obj, Updater.updateChangedFlags(i2 | 1));
                break;
            default:
                ServiceReceipt serviceReceipt = (ServiceReceipt) this.f$2;
                int i3 = this.f$4;
                String str = (String) this.f$1;
                DateTimeFormatter dateTimeFormatter = (DateTimeFormatter) this.f$3;
                WorkflowState workflowState = (WorkflowState) this.f$0;
                Function1 function1 = (Function1) this.f$5;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    Modifier modifierM118padding3ABfNKs = OffsetKt.m118padding3ABfNKs(companion, 14.0f);
                    Arrangement$SpacedAligned arrangement$SpacedAlignedM123spacedBy0680j_4 = OffsetKt.m123spacedBy0680j_4(10.0f);
                    BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement$SpacedAlignedM123spacedBy0680j_4, horizontal, composerImpl, 6);
                    int iHashCode = Long.hashCode(composerImpl.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl, modifierM118padding3ABfNKs);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
                    Updater.m259setimpl(composerImpl, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$2 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope, composeUiNode$Companion$SetModifier$2);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$3 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    Updater.m257initimpl(composerImpl, numValueOf, composeUiNode$Companion$SetModifier$3);
                    OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$1 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
                    Updater.m258reconcileimpl(composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$4 = ComposeUiNode.Companion.SetModifier;
                    Updater.m259setimpl(composerImpl, modifierMaterializeModifier, composeUiNode$Companion$SetModifier$4);
                    Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.SpaceBetween, Alignment.Companion.CenterVertically, composerImpl, 54);
                    int iHashCode2 = Long.hashCode(composerImpl.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl, modifierFillMaxWidth);
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl.useNode();
                    }
                    Updater.m259setimpl(composerImpl, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$2);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode2, composerImpl, composeUiNode$Companion$SetModifier$3, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    Modifier modifierM122paddingqDBjuR0$default = OffsetKt.m122paddingqDBjuR0$default(ErrorCode$EnumUnboxingLocalUtility.m(composerImpl, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$4, 1.0f, true), 0.0f, 0.0f, 8.0f, 0.0f, 11);
                    ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(1.0f), horizontal, composerImpl, 6);
                    int iHashCode3 = Long.hashCode(composerImpl.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composerImpl.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(composerImpl, modifierM122paddingqDBjuR0$default);
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl.useNode();
                    }
                    Updater.m259setimpl(composerImpl, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
                    Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, composeUiNode$Companion$SetModifier$2);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode3, composerImpl, composeUiNode$Companion$SetModifier$3, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    Updater.m259setimpl(composerImpl, modifierMaterializeModifier3, composeUiNode$Companion$SetModifier$4);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.order_id, composerImpl), null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(TypographyKt.LocalTypography)).labelSmall, composerImpl, 384, 0, 131066);
                    UeWorkflowUiKt$$ExternalSyntheticLambda15 ueWorkflowUiKt$$ExternalSyntheticLambda15 = new UeWorkflowUiKt$$ExternalSyntheticLambda15((byte) 1);
                    ueWorkflowUiKt$$ExternalSyntheticLambda15.f$0 = serviceReceipt;
                    VarHandle.storeStoreFence();
                    SimpleLayoutKt.SelectionContainer(null, Thread_jvmKt.rememberComposableLambda(1333070695, ueWorkflowUiKt$$ExternalSyntheticLambda15, composerImpl), composerImpl, 48);
                    composerImpl.end(true);
                    String str2 = serviceReceipt.orderId;
                    String str3 = serviceReceipt.deviceCode;
                    String str4 = serviceReceipt.expiresAt;
                    UeWorkflowUiKt.UeCopyChip(str2, "copy_order_id_btn", false, composerImpl, 48, 4);
                    composerImpl.end(true);
                    if (StringsKt.isBlank(str3) || i3 != 0) {
                        r3 = 0;
                        composerImpl.startReplaceGroup(-789256904);
                    } else {
                        composerImpl.startReplaceGroup(-384056400);
                        r3 = 0;
                        KitKt.Hairline(null, composerImpl, 0);
                        KitKt.InfoRow(DpKt.stringResource(R.string.request_device_code, composerImpl), str3, composerImpl, 0);
                    }
                    composerImpl.end(r3);
                    KitKt.Hairline(null, composerImpl, r3);
                    KitKt.InfoRow(DpKt.stringResource(R.string.label_function, composerImpl), str, composerImpl, r3);
                    boolean zIsBlank = StringsKt.isBlank(str4);
                    Object obj5 = Composer.Companion.Empty;
                    if (zIsBlank) {
                        z = r3;
                        composerImpl.startReplaceGroup(-789256904);
                    } else {
                        composerImpl.startReplaceGroup(-383700458);
                        KitKt.Hairline(null, composerImpl, r3);
                        boolean zChanged = composerImpl.changed(str4) | composerImpl.changed(dateTimeFormatter);
                        Object objRememberedValue = composerImpl.rememberedValue();
                        if (zChanged || objRememberedValue == obj5) {
                            try {
                                objCreateFailure = dateTimeFormatter.format(Instant.parse(str4));
                            } catch (Throwable th) {
                                objCreateFailure = ResultKt.createFailure(th);
                            }
                            Object obj6 = str4;
                            if (!(objCreateFailure instanceof Result.Failure)) {
                                obj6 = objCreateFailure;
                            }
                            objRememberedValue = (String) obj6;
                            composerImpl.updateRememberedValue(objRememberedValue);
                        }
                        String str5 = (String) objRememberedValue;
                        String strStringResource = DpKt.stringResource(R.string.expires_at, composerImpl);
                        str5.getClass();
                        z = 0;
                        KitKt.InfoRow(strStringResource, str5, composerImpl, 0);
                    }
                    composerImpl.end(z);
                    String strStringResource2 = DpKt.stringResource(R.string.ue_act_save_recovery_btn, composerImpl);
                    Modifier modifierTestTag = TestTagKt.testTag(companion, "save_recovery_btn");
                    boolean z2 = (workflowState.getRunning() || workflowState.startedSession) ? z : true;
                    boolean zChanged2 = composerImpl.changed(function1);
                    Object objRememberedValue2 = composerImpl.rememberedValue();
                    Object obj7 = objRememberedValue2;
                    if (zChanged2 || objRememberedValue2 == obj5) {
                        UeWorkflowUiKt$$ExternalSyntheticLambda8 ueWorkflowUiKt$$ExternalSyntheticLambda8 = new UeWorkflowUiKt$$ExternalSyntheticLambda8((byte) 9);
                        ueWorkflowUiKt$$ExternalSyntheticLambda8.f$0 = function1;
                        VarHandle.storeStoreFence();
                        composerImpl.updateRememberedValue(ueWorkflowUiKt$$ExternalSyntheticLambda8);
                        obj7 = ueWorkflowUiKt$$ExternalSyntheticLambda8;
                    }
                    KitKt.m679SecondaryButtonfWhpE4E(strStringResource2, modifierTestTag, z2, 0L, null, (Function0) obj7, composerImpl, 48, 24);
                    composerImpl.end(true);
                }
                break;
        }
        return unit;
    }

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda153(byte b) {
        this.$r8$classId = b;
    }
}
