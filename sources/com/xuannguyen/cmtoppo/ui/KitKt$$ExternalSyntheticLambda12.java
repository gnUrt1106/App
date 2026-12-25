package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowRowScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutKt;
import androidx.compose.material3.AlertDialogKt;
import androidx.compose.material3.SheetDefaultsKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KitKt$$ExternalSyntheticLambda12 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ ComposableLambdaImpl f$0;

    public /* synthetic */ KitKt$$ExternalSyntheticLambda12(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        ComposableLambdaImpl composableLambdaImpl = this.f$0;
        Composer composer = (Composer) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                int iIntValue = num.intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    Modifier modifierM120paddingVpY3zN4$default = OffsetKt.m120paddingVpY3zN4$default(Modifier.Companion.$$INSTANCE, 16.0f, 0.0f, 2);
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, Alignment.Companion.Start, composerImpl, 0);
                    int iHashCode = Long.hashCode(composerImpl.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl, modifierM120paddingVpY3zN4$default);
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
                    composableLambdaImpl.invoke((Object) ColumnScopeInstance.INSTANCE, (Object) composerImpl, (Object) 6);
                    composerImpl.end(true);
                }
                break;
            case 1:
                int iIntValue2 = num.intValue();
                ComposerImpl composerImpl2 = (ComposerImpl) composer;
                if (!composerImpl2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    composableLambdaImpl.invoke((Object) FlowRowScopeInstance.INSTANCE, (Object) composerImpl2, (Object) 6);
                }
                break;
            case 2:
                num.getClass();
                LazyLayoutKt.LazySaveableStateHolderProvider(composableLambdaImpl, composer, Updater.updateChangedFlags(7));
                break;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                num.getClass();
                AlertDialogKt.m212AlertDialogFlowRowixp7dh8(composableLambdaImpl, composer, Updater.updateChangedFlags(439));
                break;
            case 4:
                num.getClass();
                SheetDefaultsKt.DragHandleWithTooltip(composableLambdaImpl, composer, Updater.updateChangedFlags(55));
                break;
            default:
                num.getClass();
                TuplesKt.CMTOppoTheme(composableLambdaImpl, composer, Updater.updateChangedFlags(7));
                break;
        }
        return unit;
    }
}
