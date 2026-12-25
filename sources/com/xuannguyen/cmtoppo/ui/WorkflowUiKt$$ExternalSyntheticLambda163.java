package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda163 implements Function3 {
    public /* synthetic */ WorkflowState f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ Function0 f$10;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Function0 f$4;
    public /* synthetic */ Function1 f$5;
    public /* synthetic */ String f$6;
    public /* synthetic */ Function0 f$7;
    public /* synthetic */ boolean f$9;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        WorkflowState workflowState = this.f$0;
        Function0 function0 = this.f$1;
        Function1 function1 = this.f$2;
        boolean z = this.f$3;
        Function0 function2 = this.f$4;
        Function1 function3 = this.f$5;
        String str = this.f$6;
        Function0 function4 = this.f$7;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((ColumnScopeInstance) obj).getClass();
        ComposerImpl composerImpl = (ComposerImpl) composer;
        if (composerImpl.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierTestTag = TestTagKt.testTag(OffsetKt.m122paddingqDBjuR0$default(OffsetKt.m120paddingVpY3zN4$default(ImageKt.scroll$default(SizeKt.fillMaxWidth(companion, 1.0f), ImageKt.rememberScrollState(composerImpl), true), 16.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 24.0f, 7), "help_sheet");
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(16.0f), Alignment.Companion.Start, composerImpl, 6);
            int iHashCode = Long.hashCode(composerImpl.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl, modifierTestTag);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            Updater.m259setimpl(composerImpl, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            Updater.m257initimpl(composerImpl, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
            Updater.m258reconcileimpl(composerImpl, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
            Updater.m259setimpl(composerImpl, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
            String strStringResource = DpKt.stringResource(R.string.help_title, composerImpl);
            Modifier modifierM120paddingVpY3zN4$default = OffsetKt.m120paddingVpY3zN4$default(companion, 4.0f, 0.0f, 2);
            Object objRememberedValue = composerImpl.rememberedValue();
            if (objRememberedValue == Composer.Companion.Empty) {
                objRememberedValue = new WorkflowUiKt$$ExternalSyntheticLambda83((byte) 10);
                composerImpl.updateRememberedValue(objRememberedValue);
            }
            TextKt.m246TextNvy7gAk(strStringResource, SemanticsModifierKt.semantics(modifierM120paddingVpY3zN4$default, false, (Function1) objRememberedValue), ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(TypographyKt.LocalTypography)).headlineSmall, composerImpl, 384, 0, 131064);
            String strStringResource2 = DpKt.stringResource(R.string.help_group_people, composerImpl);
            WorkflowUiKt$$ExternalSyntheticLambda268 workflowUiKt$$ExternalSyntheticLambda268 = new WorkflowUiKt$$ExternalSyntheticLambda268();
            workflowUiKt$$ExternalSyntheticLambda268.f$0 = workflowState;
            workflowUiKt$$ExternalSyntheticLambda268.f$1 = function0;
            workflowUiKt$$ExternalSyntheticLambda268.f$2 = function1;
            workflowUiKt$$ExternalSyntheticLambda268.f$3 = z;
            workflowUiKt$$ExternalSyntheticLambda268.f$4 = function2;
            VarHandle.storeStoreFence();
            KitKt.MenuGroup(strStringResource2, Thread_jvmKt.rememberComposableLambda(1624413725, workflowUiKt$$ExternalSyntheticLambda268, composerImpl), composerImpl, 48);
            String strStringResource3 = DpKt.stringResource(R.string.help_group_order, composerImpl);
            WorkflowUiKt$$ExternalSyntheticLambda54 workflowUiKt$$ExternalSyntheticLambda54 = new WorkflowUiKt$$ExternalSyntheticLambda54((byte) 5);
            workflowUiKt$$ExternalSyntheticLambda54.f$0 = workflowState;
            workflowUiKt$$ExternalSyntheticLambda54.f$1 = function0;
            workflowUiKt$$ExternalSyntheticLambda54.f$2 = function1;
            workflowUiKt$$ExternalSyntheticLambda54.f$3 = function3;
            VarHandle.storeStoreFence();
            KitKt.MenuGroup(strStringResource3, Thread_jvmKt.rememberComposableLambda(-2017185900, workflowUiKt$$ExternalSyntheticLambda54, composerImpl), composerImpl, 48);
            String strStringResource4 = DpKt.stringResource(R.string.help_group_app, composerImpl);
            WorkflowUiKt$$ExternalSyntheticLambda270 workflowUiKt$$ExternalSyntheticLambda270 = new WorkflowUiKt$$ExternalSyntheticLambda270();
            workflowUiKt$$ExternalSyntheticLambda270.f$0 = workflowState;
            workflowUiKt$$ExternalSyntheticLambda270.f$1 = str;
            workflowUiKt$$ExternalSyntheticLambda270.f$2 = function0;
            workflowUiKt$$ExternalSyntheticLambda270.f$3 = function4;
            workflowUiKt$$ExternalSyntheticLambda270.f$4 = function3;
            workflowUiKt$$ExternalSyntheticLambda270.f$5 = function1;
            VarHandle.storeStoreFence();
            KitKt.MenuGroup(strStringResource4, Thread_jvmKt.rememberComposableLambda(-791520107, workflowUiKt$$ExternalSyntheticLambda270, composerImpl), composerImpl, 48);
            composerImpl.end(true);
        } else {
            composerImpl.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
