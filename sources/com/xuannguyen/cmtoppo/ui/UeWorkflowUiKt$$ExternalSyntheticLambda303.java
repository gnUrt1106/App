package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.lazy.LazyListItemProviderImpl;
import androidx.compose.foundation.lazy.layout.IntervalList$Interval;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda303 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ int f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ UeWorkflowUiKt$$ExternalSyntheticLambda303(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                int i = this.f$0;
                MutableState mutableState = (MutableState) this.f$1;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(companion, 12.0f, 6.0f);
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(10.0f), Alignment.Companion.CenterVertically, composerImpl, 54);
                    int iHashCode = Long.hashCode(composerImpl.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl, modifierM119paddingVpY3zN4);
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
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_stage2_auto_reboot_countdown, new Object[]{Integer.valueOf(i)}, composerImpl), null, ColorKt.Brand, 0L, FontWeight.SemiBold, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(TypographyKt.LocalTypography)).labelMedium.merge(WorkflowUiKt.Tabular), composerImpl, 1573248, 0, 131002);
                    boolean zChanged = composerImpl.changed(mutableState);
                    Object objRememberedValue = composerImpl.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.Companion.Empty) {
                        obj3 = objRememberedValue;
                        WorkflowUiKt$$ExternalSyntheticLambda33 workflowUiKt$$ExternalSyntheticLambda33 = new WorkflowUiKt$$ExternalSyntheticLambda33((byte) 5);
                        workflowUiKt$$ExternalSyntheticLambda33.f$0 = mutableState;
                        VarHandle.storeStoreFence();
                        composerImpl.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda33);
                        obj3 = workflowUiKt$$ExternalSyntheticLambda33;
                    }
                    obj3 = objRememberedValue;
                    ButtonKt.TextButton((Function0) obj3, TestTagKt.testTag(companion, "ue_stage2_auto_reboot_cancel"), false, null, null, new PaddingValuesImpl(8.0f, 2.0f, 8.0f, 2.0f), KitKt.f45lambda$1659551418, composerImpl, 817889328, 380);
                    composerImpl.end(true);
                }
                break;
            default:
                LazyListItemProviderImpl lazyListItemProviderImpl = (LazyListItemProviderImpl) this.f$1;
                int i2 = this.f$0;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (!composerImpl2.shouldExecute((iIntValue2 & 3) != 2, 1 & iIntValue2)) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    IntervalList$Interval intervalList$Interval = lazyListItemProviderImpl.intervalContent.intervals.get(i2);
                    ((ComposableLambdaImpl) intervalList$Interval.value.referenceQueue).invoke((Object) lazyListItemProviderImpl.itemScope, (Object) Integer.valueOf(i2 - intervalList$Interval.startIndex), (Object) composerImpl2, (Object) 0);
                }
                break;
        }
        return unit;
    }
}
