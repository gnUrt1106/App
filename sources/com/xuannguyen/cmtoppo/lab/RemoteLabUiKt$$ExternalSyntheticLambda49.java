package com.xuannguyen.cmtoppo.lab;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.ui.KitKt;
import com.xuannguyen.cmtoppo.ui.KitKt$$ExternalSyntheticLambda27;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RemoteLabUiKt$$ExternalSyntheticLambda49 implements Function2 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Function0 f$4;
    public /* synthetic */ Function0 f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        boolean z2 = this.f$0;
        Function0 function0 = this.f$1;
        String str = this.f$2;
        boolean z3 = this.f$3;
        Function0 function1 = this.f$4;
        Function0 function2 = this.f$5;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        ComposerImpl composerImpl = (ComposerImpl) composer;
        if (composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(companion, 16.0f, 14.0f);
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(10.0f), Alignment.Companion.Start, composerImpl, 6);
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
            Updater.m259setimpl(composerImpl, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$4);
            String strStringResource = DpKt.stringResource(R.string.remote_lab_quick_pair_title, composerImpl);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
            TextKt.m246TextNvy7gAk(strStringResource, OffsetKt.m122paddingqDBjuR0$default(new LayoutWeightElement(1.0f, true), 0.0f, 0.0f, 8.0f, 0.0f, 11), ColorKt.Ink, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).titleMedium, composerImpl, 384, 24960, 110584);
            String strStringResource2 = DpKt.stringResource(R.string.remote_lab_recommended, composerImpl);
            TextStyle textStyle = ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).labelSmall;
            long j = ColorKt.Success;
            TextKt.m246TextNvy7gAk(strStringResource2, OffsetKt.m119paddingVpY3zN4(ImageKt.m38backgroundbw27NRU(companion, ColorKt.SuccessContainer, RoundedCornerShapeKt.CircleShape), 8.0f, 3.0f), j, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, textStyle, composerImpl, 384, 27648, 106488);
            composerImpl.end(true);
            if (z2) {
                composerImpl.startReplaceGroup(2050431451);
                long j2 = ColorKt.BrandContainer;
                RoundedCornerShape roundedCornerShape = ShapeKt.ControlShape;
                Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
                KitKt$$ExternalSyntheticLambda27 kitKt$$ExternalSyntheticLambda27 = new KitKt$$ExternalSyntheticLambda27((byte) 19);
                kitKt$$ExternalSyntheticLambda27.f$0 = function1;
                kitKt$$ExternalSyntheticLambda27.f$1 = function2;
                VarHandle.storeStoreFence();
                SurfaceKt.m242SurfaceT9BRK9s(modifierFillMaxWidth2, roundedCornerShape, j2, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(-1742239472, kitKt$$ExternalSyntheticLambda27, composerImpl), composerImpl, 12583302, 120);
                z = false;
                composerImpl.end(false);
            } else {
                composerImpl.startReplaceGroup(2053467715);
                TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.remote_lab_quick_pair_desc, composerImpl), null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl, 384, 0, 131066);
                KitKt.m679SecondaryButtonfWhpE4E(DpKt.stringResource(R.string.remote_lab_quick_pair_cta, composerImpl), null, false, ColorKt.BrandContainer, null, function0, composerImpl, 3072, 22);
                z = false;
                composerImpl.end(false);
            }
            if (StringsKt.isBlank(str)) {
                composerImpl.startReplaceGroup(2011605532);
            } else {
                composerImpl.startReplaceGroup(2054004759);
                KitKt.m676Notice3IgeMak(str, z3 ? j : ColorKt.Danger, null, composerImpl, 0, 4);
                composerImpl = composerImpl;
            }
            composerImpl.end(z);
            composerImpl.end(true);
        } else {
            composerImpl.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
