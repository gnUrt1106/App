package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda276 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Function1 f$1;

    public /* synthetic */ UeWorkflowUiKt$$ExternalSyntheticLambda276(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                boolean z = this.f$0;
                Function1 function1 = this.f$1;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    Modifier modifierM121paddingqDBjuR0 = OffsetKt.m121paddingqDBjuR0(companion, 8.0f, 3.0f, 3.0f, 3.0f);
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(2.0f), Alignment.Companion.CenterVertically, composerImpl, 54);
                    int iHashCode = Long.hashCode(composerImpl.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl, modifierM121paddingqDBjuR0);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl.useNode();
                    }
                    Updater.m259setimpl(composerImpl, rowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Updater.m257initimpl(composerImpl, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Updater.m258reconcileimpl(composerImpl, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                    Updater.m259setimpl(composerImpl, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_conn_settings_lang_prefix, composerImpl), OffsetKt.m122paddingqDBjuR0$default(companion, 0.0f, 0.0f, 2.0f, 0.0f, 11), ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((Typography) composerImpl.consume(TypographyKt.LocalTypography)).labelSmall, composerImpl, 432, 27648, 106488);
                    RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.CircleShape;
                    long j = !z ? ColorKt.CanvasSurface : Color.Transparent;
                    Modifier modifierTestTag = TestTagKt.testTag(companion, "guide_vi");
                    boolean zChanged = composerImpl.changed(function1);
                    Object objRememberedValue = composerImpl.rememberedValue();
                    NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                    Object obj3 = objRememberedValue;
                    if (zChanged || objRememberedValue == neverEqualPolicy) {
                        UeWorkflowUiKt$$ExternalSyntheticLambda8 ueWorkflowUiKt$$ExternalSyntheticLambda8 = new UeWorkflowUiKt$$ExternalSyntheticLambda8((byte) 19);
                        ueWorkflowUiKt$$ExternalSyntheticLambda8.f$0 = function1;
                        VarHandle.storeStoreFence();
                        composerImpl.updateRememberedValue(ueWorkflowUiKt$$ExternalSyntheticLambda8);
                        obj3 = ueWorkflowUiKt$$ExternalSyntheticLambda8;
                    }
                    WorkflowUiKt$$ExternalSyntheticLambda72 workflowUiKt$$ExternalSyntheticLambda72 = new WorkflowUiKt$$ExternalSyntheticLambda72((byte) 5);
                    workflowUiKt$$ExternalSyntheticLambda72.f$0 = z;
                    VarHandle.storeStoreFence();
                    SurfaceKt.m243Surfaceo_FOJdg((Function0) obj3, modifierTestTag, false, roundedCornerShape, j, 0L, 0.0f, null, null, Thread_jvmKt.rememberComposableLambda(1877459039, workflowUiKt$$ExternalSyntheticLambda72, composerImpl), composerImpl, 48, 996);
                    long j2 = z ? ColorKt.CanvasSurface : Color.Transparent;
                    Modifier modifierTestTag2 = TestTagKt.testTag(companion, "guide_en");
                    boolean zChanged2 = composerImpl.changed(function1);
                    Object objRememberedValue2 = composerImpl.rememberedValue();
                    Object obj4 = objRememberedValue2;
                    if (zChanged2 || objRememberedValue2 == neverEqualPolicy) {
                        UeWorkflowUiKt$$ExternalSyntheticLambda8 ueWorkflowUiKt$$ExternalSyntheticLambda9 = new UeWorkflowUiKt$$ExternalSyntheticLambda8((byte) 20);
                        ueWorkflowUiKt$$ExternalSyntheticLambda9.f$0 = function1;
                        VarHandle.storeStoreFence();
                        composerImpl.updateRememberedValue(ueWorkflowUiKt$$ExternalSyntheticLambda9);
                        obj4 = ueWorkflowUiKt$$ExternalSyntheticLambda9;
                    }
                    WorkflowUiKt$$ExternalSyntheticLambda72 workflowUiKt$$ExternalSyntheticLambda73 = new WorkflowUiKt$$ExternalSyntheticLambda72((byte) 6);
                    workflowUiKt$$ExternalSyntheticLambda73.f$0 = z;
                    VarHandle.storeStoreFence();
                    SurfaceKt.m243Surfaceo_FOJdg((Function0) obj4, modifierTestTag2, false, roundedCornerShape, j2, 0L, 0.0f, null, null, Thread_jvmKt.rememberComposableLambda(1839551638, workflowUiKt$$ExternalSyntheticLambda73, composerImpl), composerImpl, 48, 996);
                    composerImpl.end(true);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.UeSettingsLanguagePill(this.f$0, this.f$1, (Composer) obj, Updater.updateChangedFlags(1));
                break;
        }
        return unit;
    }
}
