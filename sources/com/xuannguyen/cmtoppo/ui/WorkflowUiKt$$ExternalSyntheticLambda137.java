package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.SurfaceKt;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda137 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Cta f$0;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda137(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        byte b2 = 2;
        Cta cta = this.f$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, 1 & iIntValue)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    IconKt.m225Iconww6aTOc(MathKt.getArrowBackIos(), DpKt.stringResource(cta.label, composerImpl), SizeKt.m132size3ABfNKs(companion, 20.0f), ColorKt.Brand, composerImpl, 3456, 0);
                }
                break;
            case 1:
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (!composerImpl2.shouldExecute((iIntValue2 & 3) != 2, 1 & iIntValue2)) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    if (cta != null) {
                        composerImpl2.startReplaceGroup(147235232);
                        Function0 function0 = cta.onClick;
                        boolean z = cta.enabled;
                        RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.CircleShape;
                        long j = ColorKt.Canvas;
                        Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m128heightInVpY3zN4$default(companion, 48.0f, 0.0f, 2), "secondary_cta");
                        WorkflowUiKt$$ExternalSyntheticLambda137 workflowUiKt$$ExternalSyntheticLambda137 = new WorkflowUiKt$$ExternalSyntheticLambda137(b2);
                        workflowUiKt$$ExternalSyntheticLambda137.f$0 = cta;
                        VarHandle.storeStoreFence();
                        SurfaceKt.m243Surfaceo_FOJdg(function0, modifierTestTag, z, roundedCornerShape, j, 0L, 0.0f, null, null, Thread_jvmKt.rememberComposableLambda(-206069471, workflowUiKt$$ExternalSyntheticLambda137, composerImpl2), composerImpl2, 24624, 992);
                    } else {
                        composerImpl2.startReplaceGroup(-209378073);
                    }
                    composerImpl2.end(false);
                }
                break;
            default:
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl3 = (ComposerImpl) composer3;
                if (!composerImpl3.shouldExecute((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(companion, 12.0f, 6.0f);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                    int iHashCode = Long.hashCode(composerImpl3.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl3.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl3, modifierM119paddingVpY3zN4);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                    composerImpl3.startReusableNode();
                    if (composerImpl3.inserting) {
                        composerImpl3.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl3.useNode();
                    }
                    Updater.m259setimpl(composerImpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Updater.m257initimpl(composerImpl3, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Updater.m258reconcileimpl(composerImpl3, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                    Updater.m259setimpl(composerImpl3, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
                    String strStringResource = DpKt.stringResource(R.string.action_cancel, composerImpl3);
                    TextStyle textStyle = ((Typography) composerImpl3.consume(TypographyKt.LocalTypography)).labelMedium;
                    TextKt.m246TextNvy7gAk(strStringResource, null, cta.enabled ? ColorKt.Ink : ColorKt.Muted, 0L, FontWeight.SemiBold, null, 0L, null, 0L, 0, false, 1, 0, textStyle, composerImpl3, 1572864, 27648, 106426);
                    composerImpl3.end(true);
                }
                break;
        }
        return unit;
    }
}
