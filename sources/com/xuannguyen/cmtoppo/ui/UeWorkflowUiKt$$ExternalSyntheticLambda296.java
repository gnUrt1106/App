package com.xuannguyen.cmtoppo.ui;

import android.content.Context;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.lab.RemoteLabUiKt$$ExternalSyntheticLambda2;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda296 implements Function2 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Context f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        boolean z = this.f$0;
        int i = this.f$1;
        Context context = this.f$2;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        ComposerImpl composerImpl = (ComposerImpl) composer;
        if (composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(companion, 16.0f, 14.0f);
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(7.0f), Alignment.Companion.Start, composerImpl, 6);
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
            Updater.m259setimpl(composerImpl, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            Updater.m257initimpl(composerImpl, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
            Updater.m258reconcileimpl(composerImpl, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
            Updater.m259setimpl(composerImpl, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
            String strStringResource = DpKt.stringResource(z ? R.string.ue_vivo_done_notice_stage2_preload_title : R.string.ue_vivo_done_notice_stage2_sm31_title, composerImpl);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
            TextKt.m246TextNvy7gAk(strStringResource, null, ColorKt.Brand, 0L, FontWeight.Bold, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).titleSmall, composerImpl, 1573248, 0, 131002);
            TextKt.m246TextNvy7gAk(DpKt.stringResource(i, composerImpl), null, ColorKt.Ink, 0L, FontWeight.SemiBold, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl, 1573248, 0, 131002);
            composerImpl.startReplaceGroup(1615109609);
            Iterator it = (z ? UnsignedKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.string.ue_vivo_done_notice_stage2_preload_step1), Integer.valueOf(R.string.ue_vivo_done_notice_stage2_preload_step2), Integer.valueOf(R.string.ue_vivo_done_notice_stage2_preload_step3), Integer.valueOf(R.string.ue_vivo_done_notice_stage2_preload_step4)}) : UnsignedKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.string.ue_vivo_done_notice_stage2_sm31_step1), Integer.valueOf(R.string.ue_vivo_done_notice_stage2_sm31_step2), Integer.valueOf(R.string.ue_vivo_done_notice_stage2_sm31_step3), Integer.valueOf(R.string.ue_vivo_done_notice_stage2_sm31_step4)})).iterator();
            while (it.hasNext()) {
                TextKt.m246TextNvy7gAk(DpKt.stringResource(((Number) it.next()).intValue(), composerImpl), null, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(TypographyKt.LocalTypography)).bodySmall, composerImpl, 384, 0, 131066);
            }
            composerImpl.end(false);
            Modifier modifierTestTag = TestTagKt.testTag(OffsetKt.m122paddingqDBjuR0$default(SizeKt.fillMaxWidth(companion, 1.0f), 0.0f, 4.0f, 0.0f, 0.0f, 13), "ue_vivo_done_notice_stage2_zalo");
            boolean zChangedInstance = composerImpl.changedInstance(context);
            Object objRememberedValue = composerImpl.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.Companion.Empty) {
                obj3 = objRememberedValue;
                RemoteLabUiKt$$ExternalSyntheticLambda2 remoteLabUiKt$$ExternalSyntheticLambda2 = new RemoteLabUiKt$$ExternalSyntheticLambda2((byte) 5);
                remoteLabUiKt$$ExternalSyntheticLambda2.f$0 = context;
                VarHandle.storeStoreFence();
                composerImpl.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda2);
                obj3 = remoteLabUiKt$$ExternalSyntheticLambda2;
            }
            obj3 = objRememberedValue;
            Modifier modifierM44clickableoSLSa3U$default = ImageKt.m44clickableoSLSa3U$default(modifierTestTag, false, null, null, (Function0) obj3, 15);
            RoundedCornerShape roundedCornerShape = ShapeKt.ControlShape;
            long j = ColorKt.CanvasSurface;
            long j2 = ColorKt.Brand;
            SurfaceKt.m242SurfaceT9BRK9s(modifierM44clickableoSLSa3U$default, roundedCornerShape, j, 0L, 0.0f, ImageKt.m36BorderStrokecXLIe8U(1.0f, androidx.compose.ui.graphics.ColorKt.Color(Color.m352getRedimpl(j2), Color.m351getGreenimpl(j2), Color.m349getBlueimpl(j2), 0.32f, Color.m350getColorSpaceimpl(j2))), KitKt.f49lambda$1747917442, composerImpl, 12583296, 56);
            composerImpl.end(true);
        } else {
            composerImpl.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
