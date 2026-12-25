package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.text.font.FontWeight;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LiveRepairTrackerCardKt$$ExternalSyntheticLambda17 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ String f$0;
    public /* synthetic */ long f$1;

    public /* synthetic */ LiveRepairTrackerCardKt$$ExternalSyntheticLambda17(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                String str = this.f$0;
                long j = this.f$1;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk(str, OffsetKt.m119paddingVpY3zN4(companion, 7.0f, 2.0f), j, 0L, FontWeight.SemiBold, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(TypographyKt.LocalTypography)).labelSmall.merge(WorkflowUiKt.Tabular), composerImpl, 1572912, 0, 131000);
                }
                break;
            default:
                String str2 = this.f$0;
                long j2 = this.f$1;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (!composerImpl2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(companion, 8.0f, 4.0f);
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(4.0f), Alignment.Companion.CenterVertically, composerImpl2, 54);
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
                    Updater.m259setimpl(composerImpl2, rowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Updater.m257initimpl(composerImpl2, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Updater.m258reconcileimpl(composerImpl2, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                    Updater.m259setimpl(composerImpl2, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
                    TextKt.m246TextNvy7gAk(str2, null, j2, 0L, FontWeight.SemiBold, null, 0L, null, 0L, 0, false, 1, 0, ((Typography) composerImpl2.consume(TypographyKt.LocalTypography)).labelMedium.merge(WorkflowUiKt.Tabular), composerImpl2, 1572864, 27648, 106426);
                    IconKt.m225Iconww6aTOc(MathKt.getContentCopy(), null, SizeKt.m132size3ABfNKs(companion, 13.0f), j2, composerImpl2, 432, 0);
                    composerImpl2.end(true);
                }
                break;
        }
        return unit;
    }
}
