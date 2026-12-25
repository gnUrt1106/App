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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.math.MathKt;
import okhttp3.Headers;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KitKt$$ExternalSyntheticLambda7 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ String f$0;
    public /* synthetic */ String f$1;

    public /* synthetic */ KitKt$$ExternalSyntheticLambda7(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String strM;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                ((Integer) obj2).getClass();
                KitKt.InfoRow(this.f$0, this.f$1, (Composer) obj, Updater.updateChangedFlags(1));
                break;
            case 1:
                String str = this.f$0;
                String str2 = this.f$1;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(companion, 12.0f, 8.0f);
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(6.0f), Alignment.Companion.CenterVertically, composerImpl, 54);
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
                    ImageVector imageVectorBuild = MathKt._contentPaste;
                    if (imageVectorBuild == null) {
                        ImageVector.Builder builder = new ImageVector.Builder("Rounded.ContentPaste", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i = VectorKt.$r8$clinit;
                        SolidColor solidColor = new SolidColor(Color.Black);
                        Headers.Builder builder2 = new Headers.Builder((byte) 1);
                        builder2.moveTo(19.0f, 2.0f);
                        builder2.horizontalLineToRelative(-4.18f);
                        builder2.curveTo(14.4f, 0.84f, 13.3f, 0.0f, 12.0f, 0.0f);
                        builder2.reflectiveCurveTo(9.6f, 0.84f, 9.18f, 2.0f);
                        builder2.lineTo(5.0f, 2.0f);
                        builder2.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                        builder2.verticalLineToRelative(16.0f);
                        builder2.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                        builder2.horizontalLineToRelative(14.0f);
                        builder2.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                        builder2.lineTo(21.0f, 4.0f);
                        builder2.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                        builder2.close();
                        builder2.moveTo(12.0f, 2.0f);
                        builder2.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                        builder2.reflectiveCurveToRelative(-0.45f, 1.0f, -1.0f, 1.0f);
                        builder2.reflectiveCurveToRelative(-1.0f, -0.45f, -1.0f, -1.0f);
                        builder2.reflectiveCurveToRelative(0.45f, -1.0f, 1.0f, -1.0f);
                        builder2.close();
                        builder2.moveTo(18.0f, 20.0f);
                        builder2.lineTo(6.0f, 20.0f);
                        builder2.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                        builder2.lineTo(5.0f, 5.0f);
                        builder2.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
                        builder2.horizontalLineToRelative(1.0f);
                        builder2.verticalLineToRelative(1.0f);
                        builder2.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                        builder2.horizontalLineToRelative(6.0f);
                        builder2.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                        builder2.lineTo(17.0f, 4.0f);
                        builder2.horizontalLineToRelative(1.0f);
                        builder2.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                        builder2.verticalLineToRelative(14.0f);
                        builder2.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
                        builder2.close();
                        builder.m416addPathoIyEayM(builder2.namesAndValues, 0, "", solidColor, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f);
                        imageVectorBuild = builder.build();
                        MathKt._contentPaste = imageVectorBuild;
                    }
                    ImageVector imageVector = imageVectorBuild;
                    long j = ColorKt.Brand;
                    IconKt.m225Iconww6aTOc(imageVector, null, SizeKt.m132size3ABfNKs(companion, 16.0f), j, composerImpl, 3504, 0);
                    if (str == null || str2.length() != 0) {
                        strM = ErrorCode$EnumUnboxingLocalUtility.m(composerImpl, 2056075891, R.string.remote_lab_paste_code, composerImpl, false);
                    } else {
                        composerImpl.startReplaceGroup(2055935833);
                        strM = DpKt.stringResource(R.string.remote_lab_paste_code_with_value, new Object[]{str}, composerImpl);
                        composerImpl.end(false);
                    }
                    TextKt.m246TextNvy7gAk(strM, null, j, 0L, FontWeight.SemiBold, null, 0L, null, 0L, 0, false, 1, 0, ((Typography) composerImpl.consume(TypographyKt.LocalTypography)).labelMedium, composerImpl, 1573248, 27648, 106426);
                    composerImpl.end(true);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.UeCardNote(this.f$0, this.f$1, (Composer) obj, Updater.updateChangedFlags(49));
                break;
        }
        return unit;
    }
}
