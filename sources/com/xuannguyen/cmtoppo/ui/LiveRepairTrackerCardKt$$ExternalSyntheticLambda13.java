package com.xuannguyen.cmtoppo.ui;

import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.service.DebugSessionView;
import com.xuannguyen.cmtoppo.service.TicketCardState;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LiveRepairTrackerCardKt$$ExternalSyntheticLambda13 implements Function3 {
    public /* synthetic */ String f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Function1 f$10;
    public /* synthetic */ long f$11;
    public /* synthetic */ Function1 f$12;
    public /* synthetic */ long f$2;
    public /* synthetic */ WorkflowState f$3;
    public /* synthetic */ TicketCardState f$4;
    public /* synthetic */ DebugSessionView f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ List f$7;
    public /* synthetic */ MutableState f$8;
    public /* synthetic */ Function1 f$9;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String str;
        Composer composer;
        boolean z;
        boolean z2;
        ComposerImpl composerImpl;
        Object obj4;
        int i;
        long j;
        LiveRepairTrackerCardKt$$ExternalSyntheticLambda13 liveRepairTrackerCardKt$$ExternalSyntheticLambda13 = this;
        Composer composer2 = (Composer) obj2;
        ((Integer) obj3).getClass();
        ((AnimatedVisibilityScope) obj).getClass();
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        Modifier modifierTestTag = TestTagKt.testTag(OffsetKt.m122paddingqDBjuR0$default(SizeKt.fillMaxWidth(companion, 1.0f), 14.0f, 0.0f, 14.0f, 14.0f, 2), "repair_accordion_content");
        ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(12.0f), Alignment.Companion.Start, composer2, 6);
        ComposerImpl composerImpl2 = (ComposerImpl) composer2;
        int iHashCode = Long.hashCode(composerImpl2.compositeKeyHashCode);
        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl2.currentCompositionLocalScope();
        Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composer2, modifierTestTag);
        ComposeUiNode.Companion.getClass();
        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
        ComposerImpl composerImpl3 = (ComposerImpl) composer2;
        composerImpl3.startReusableNode();
        if (composerImpl3.inserting) {
            composerImpl3.createNode(layoutNode$Companion$Constructor$1);
        } else {
            composerImpl3.useNode();
        }
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
        Updater.m259setimpl(composer2, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$2 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
        Updater.m259setimpl(composer2, persistentCompositionLocalHashMapCurrentCompositionLocalScope, composeUiNode$Companion$SetModifier$2);
        Integer numValueOf = Integer.valueOf(iHashCode);
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$3 = ComposeUiNode.Companion.SetCompositeKeyHash;
        Updater.m257initimpl(composer2, numValueOf, composeUiNode$Companion$SetModifier$3);
        OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$1 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
        Updater.m258reconcileimpl(composer2, ownerSnapshotObserver$onCommitAffectingLayout$1);
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$4 = ComposeUiNode.Companion.SetModifier;
        Updater.m259setimpl(composer2, modifierMaterializeModifier, composeUiNode$Companion$SetModifier$4);
        KitKt.Hairline(null, composer2, 0);
        String str2 = liveRepairTrackerCardKt$$ExternalSyntheticLambda13.f$0;
        if (StringsKt.isBlank(str2)) {
            str = str2;
            ComposerImpl composerImpl4 = composerImpl3;
            composer = composer2;
            z = false;
            z2 = true;
            composerImpl4.startReplaceGroup(1740755357);
            composerImpl = composerImpl4;
        } else {
            composerImpl3.startReplaceGroup(1763798742);
            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
            float f = 4.0f;
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(4.0f), Alignment.Companion.Top, composer2, 6);
            int iHashCode2 = Long.hashCode(composerImpl3.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl3.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composer2, modifierFillMaxWidth);
            composerImpl3.startReusableNode();
            if (composerImpl3.inserting) {
                composerImpl3.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl3.useNode();
            }
            Updater.m259setimpl(composer2, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            Updater.m259setimpl(composer2, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$2);
            Updater.m257initimpl(composer2, Integer.valueOf(iHashCode2), composeUiNode$Companion$SetModifier$3);
            Updater.m258reconcileimpl(composer2, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(composer2, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$4);
            composerImpl3.startReplaceGroup(2078565827);
            int i2 = 0;
            while (true) {
                i = this.f$1;
                j = this.f$2;
                if (i2 >= 4) {
                    break;
                }
                float f2 = f;
                Modifier modifierClip = ClipKt.clip(SizeKt.m126height3ABfNKs(new LayoutWeightElement(1.0f, true), f2), RoundedCornerShapeKt.CircleShape);
                if (i2 > i) {
                    j = ColorKt.Separator;
                }
                BoxKt.Box(ImageKt.m38backgroundbw27NRU(modifierClip, j, androidx.compose.ui.graphics.ColorKt.RectangleShape), composer2, 0);
                i2++;
                f = f2;
            }
            composerImpl3.end(false);
            composerImpl3.end(true);
            KitKt.m678RepairStageLabelsRPmYEkk(i, j, composer2, 0);
            Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
            RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(OffsetKt.SpaceBetween, Alignment.Companion.CenterVertically, composer2, 54);
            int iHashCode3 = Long.hashCode(composerImpl3.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composerImpl3.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(composer2, modifierFillMaxWidth2);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$2 = ComposeUiNode.Companion.Constructor;
            composerImpl3.startReusableNode();
            if (composerImpl3.inserting) {
                composerImpl3.createNode(layoutNode$Companion$Constructor$2);
            } else {
                composerImpl3.useNode();
            }
            Updater.m259setimpl(composer2, rowMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
            Updater.m259setimpl(composer2, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            Updater.m257initimpl(composer2, Integer.valueOf(iHashCode3), ComposeUiNode.Companion.SetCompositeKeyHash);
            Updater.m258reconcileimpl(composer2, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
            Updater.m259setimpl(composer2, modifierMaterializeModifier3, ComposeUiNode.Companion.SetModifier);
            composer = composer2;
            liveRepairTrackerCardKt$$ExternalSyntheticLambda13 = this;
            ComposerImpl composerImpl5 = composerImpl3;
            TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_support_short_label, composer2), OffsetKt.m122paddingqDBjuR0$default(new LayoutWeightElement(1.0f, true), 0.0f, 0.0f, 8.0f, 0.0f, 11), ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl3.consume(TypographyKt.LocalTypography)).bodySmall, composer, 384, 0, 131064);
            str = str2;
            KitKt.m677RepairCopyCodeChipRIQooxk(str, liveRepairTrackerCardKt$$ExternalSyntheticLambda13.f$11, j, liveRepairTrackerCardKt$$ExternalSyntheticLambda13.f$12, composer, 0);
            z2 = true;
            composerImpl5.end(true);
            z = false;
            composerImpl = composerImpl5;
        }
        composerImpl.end(z);
        MutableState mutableState = liveRepairTrackerCardKt$$ExternalSyntheticLambda13.f$8;
        String str3 = (String) mutableState.getValue();
        boolean zChanged = composerImpl.changed(mutableState);
        Object objRememberedValue = composerImpl.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.Empty) {
            obj4 = objRememberedValue;
            WorkflowUiKt$$ExternalSyntheticLambda94 workflowUiKt$$ExternalSyntheticLambda94 = new WorkflowUiKt$$ExternalSyntheticLambda94((byte) 13);
            workflowUiKt$$ExternalSyntheticLambda94.f$0 = mutableState;
            VarHandle.storeStoreFence();
            composerImpl.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda94);
            obj4 = workflowUiKt$$ExternalSyntheticLambda94;
        }
        obj4 = objRememberedValue;
        KitKt.RepairTimelineAndFooter(liveRepairTrackerCardKt$$ExternalSyntheticLambda13.f$3, liveRepairTrackerCardKt$$ExternalSyntheticLambda13.f$4, liveRepairTrackerCardKt$$ExternalSyntheticLambda13.f$5, str, liveRepairTrackerCardKt$$ExternalSyntheticLambda13.f$6, liveRepairTrackerCardKt$$ExternalSyntheticLambda13.f$7, str3, (Function1) obj4, liveRepairTrackerCardKt$$ExternalSyntheticLambda13.f$9, liveRepairTrackerCardKt$$ExternalSyntheticLambda13.f$10, composer, 64);
        composerImpl.end(z2);
        return Unit.INSTANCE;
    }
}
