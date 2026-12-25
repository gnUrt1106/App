package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.AndroidCursorHandle_androidKt;
import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.material3.IconKt;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.VivoRfPromptOptionUi;
import com.xuannguyen.cmtoppo.lab.RemoteLabState;
import com.xuannguyen.cmtoppo.lab.RemoteLabUiKt$$ExternalSyntheticLambda60;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import okhttp3.Headers;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda218 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda218(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String strStringResource;
        boolean z;
        byte b = this.$r8$classId;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        Unit unit = Unit.INSTANCE;
        byte b2 = 1;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                boolean z2 = this.f$0;
                String str = (String) this.f$1;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk(str, OffsetKt.m119paddingVpY3zN4(companion, 12.0f, 7.0f), ColorKt.Ink, 0L, z2 ? FontWeight.SemiBold : FontWeight.Normal, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(TypographyKt.LocalTypography)).bodySmall, composerImpl, 432, 0, 131000);
                }
                break;
            case 1:
                Modifier modifier = (Modifier) this.f$1;
                boolean z3 = this.f$0;
                ((Integer) obj2).getClass();
                AndroidCursorHandle_androidKt.DefaultCursorHandle(modifier, (Composer) obj, Updater.updateChangedFlags(1), z3 ? 1 : 0);
                break;
            case 2:
                ((Integer) obj2).getClass();
                BasicTextKt.SelectionToolbarAndHandles((TextFieldSelectionManager) this.f$1, this.f$0, (Composer) obj, Updater.updateChangedFlags(1));
                break;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                boolean z4 = this.f$0;
                RemoteLabState remoteLabState = (RemoteLabState) this.f$1;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (!composerImpl2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(SizeKt.fillMaxWidth(companion, 1.0f), 16.0f, 22.0f);
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(10.0f), Alignment.Companion.CenterHorizontally, composerImpl2, 54);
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
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
                    Updater.m259setimpl(composerImpl2, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$2 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope, composeUiNode$Companion$SetModifier$2);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$3 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    Updater.m257initimpl(composerImpl2, numValueOf, composeUiNode$Companion$SetModifier$3);
                    OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$1 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
                    Updater.m258reconcileimpl(composerImpl2, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$4 = ComposeUiNode.Companion.SetModifier;
                    Updater.m259setimpl(composerImpl2, modifierMaterializeModifier, composeUiNode$Companion$SetModifier$4);
                    Modifier modifierM38backgroundbw27NRU = ImageKt.m38backgroundbw27NRU(SizeKt.m132size3ABfNKs(companion, 64.0f), z4 ? ColorKt.SuccessContainer : ColorKt.WarningContainer, RoundedCornerShapeKt.CircleShape);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                    int iHashCode2 = Long.hashCode(composerImpl2.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl2.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl2, modifierM38backgroundbw27NRU);
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl2.useNode();
                    }
                    Updater.m259setimpl(composerImpl2, measurePolicyMaybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$2);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode2, composerImpl2, composeUiNode$Companion$SetModifier$3, composerImpl2, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    Updater.m259setimpl(composerImpl2, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$4);
                    ImageVector imageVectorBuild = MathKt._link;
                    if (imageVectorBuild == null) {
                        ImageVector.Builder builder = new ImageVector.Builder("Rounded.Link", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i = VectorKt.$r8$clinit;
                        SolidColor solidColor = new SolidColor(Color.Black);
                        Headers.Builder builder2 = new Headers.Builder((byte) 1);
                        builder2.moveTo(17.0f, 7.0f);
                        builder2.horizontalLineToRelative(-3.0f);
                        builder2.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                        builder2.reflectiveCurveToRelative(0.45f, 1.0f, 1.0f, 1.0f);
                        builder2.horizontalLineToRelative(3.0f);
                        builder2.curveToRelative(1.65f, 0.0f, 3.0f, 1.35f, 3.0f, 3.0f);
                        builder2.reflectiveCurveToRelative(-1.35f, 3.0f, -3.0f, 3.0f);
                        builder2.horizontalLineToRelative(-3.0f);
                        builder2.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                        builder2.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                        builder2.horizontalLineToRelative(3.0f);
                        builder2.curveToRelative(2.76f, 0.0f, 5.0f, -2.24f, 5.0f, -5.0f);
                        builder2.reflectiveCurveTo(19.76f, 7.0f, 17.0f, 7.0f);
                        builder2.close();
                        builder2.moveTo(8.0f, 12.0f);
                        builder2.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                        builder2.horizontalLineToRelative(6.0f);
                        builder2.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                        builder2.reflectiveCurveToRelative(-0.45f, -1.0f, -1.0f, -1.0f);
                        builder2.horizontalLineTo(9.0f);
                        builder2.curveTo(8.45f, 11.0f, 8.0f, 11.45f, 8.0f, 12.0f);
                        builder2.close();
                        builder2.moveTo(10.0f, 15.0f);
                        builder2.horizontalLineTo(7.0f);
                        builder2.curveToRelative(-1.65f, 0.0f, -3.0f, -1.35f, -3.0f, -3.0f);
                        builder2.reflectiveCurveToRelative(1.35f, -3.0f, 3.0f, -3.0f);
                        builder2.horizontalLineToRelative(3.0f);
                        builder2.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                        builder2.reflectiveCurveToRelative(-0.45f, -1.0f, -1.0f, -1.0f);
                        builder2.horizontalLineTo(7.0f);
                        builder2.curveToRelative(-2.76f, 0.0f, -5.0f, 2.24f, -5.0f, 5.0f);
                        builder2.reflectiveCurveToRelative(2.24f, 5.0f, 5.0f, 5.0f);
                        builder2.horizontalLineToRelative(3.0f);
                        builder2.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                        builder2.curveTo(11.0f, 15.45f, 10.55f, 15.0f, 10.0f, 15.0f);
                        builder2.close();
                        builder.m416addPathoIyEayM(builder2.namesAndValues, 0, "", solidColor, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f);
                        imageVectorBuild = builder.build();
                        MathKt._link = imageVectorBuild;
                    }
                    IconKt.m225Iconww6aTOc(imageVectorBuild, null, SizeKt.m132size3ABfNKs(companion, 30.0f), z4 ? ColorKt.Success : ColorKt.Warning, composerImpl2, 432, 0);
                    composerImpl2.end(true);
                    String strStringResource2 = DpKt.stringResource(z4 ? R.string.remote_lab_active_hero_connected : R.string.remote_lab_active_hero_reconnecting, composerImpl2);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
                    TextKt.m246TextNvy7gAk(strStringResource2, null, ColorKt.Ink, 0L, null, null, 0L, TextAlign.m582boximpl(3), 0L, 0, false, 0, 0, ((Typography) composerImpl2.consume(staticProvidableCompositionLocal)).titleLarge, composerImpl2, 384, 0, 130042);
                    if (z4) {
                        strStringResource = ErrorCode$EnumUnboxingLocalUtility.m(composerImpl2, 1992219300, R.string.remote_lab_active_body_connected, composerImpl2, false);
                    } else {
                        composerImpl2.startReplaceGroup(1992322561);
                        strStringResource = remoteLabState.statusMessage;
                        if (StringsKt.isBlank(strStringResource)) {
                            strStringResource = DpKt.stringResource(R.string.remote_lab_active_body_reconnecting, composerImpl2);
                        }
                        composerImpl2.end(false);
                    }
                    TextKt.m246TextNvy7gAk(strStringResource, null, ColorKt.Muted, 0L, null, null, 0L, TextAlign.m582boximpl(3), 0L, 0, false, 0, 0, ((Typography) composerImpl2.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl2, 384, 0, 130042);
                    if (StringsKt.isBlank(remoteLabState.code)) {
                        z = false;
                        composerImpl2.startReplaceGroup(1932719109);
                    } else {
                        composerImpl2.startReplaceGroup(1992660864);
                        long j = ColorKt.Canvas;
                        RoundedCornerShape roundedCornerShape = ShapeKt.ControlShape;
                        RemoteLabUiKt$$ExternalSyntheticLambda60 remoteLabUiKt$$ExternalSyntheticLambda60 = new RemoteLabUiKt$$ExternalSyntheticLambda60(b2);
                        remoteLabUiKt$$ExternalSyntheticLambda60.f$0 = remoteLabState;
                        VarHandle.storeStoreFence();
                        SurfaceKt.m242SurfaceT9BRK9s(null, roundedCornerShape, j, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(-1770541165, remoteLabUiKt$$ExternalSyntheticLambda60, composerImpl2), composerImpl2, 12583296, 121);
                        z = false;
                    }
                    composerImpl2.end(z);
                    composerImpl2.end(true);
                }
                break;
            case 4:
                VivoRfPromptOptionUi vivoRfPromptOptionUi = (VivoRfPromptOptionUi) this.f$1;
                boolean z5 = this.f$0;
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl3 = (ComposerImpl) composer3;
                if (!composerImpl3.shouldExecute((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    String str2 = vivoRfPromptOptionUi.labelVi;
                    Modifier modifierM119paddingVpY3zN5 = OffsetKt.m119paddingVpY3zN4(companion, 12.0f, 10.0f);
                    TextStyle textStyle = ((Typography) composerImpl3.consume(TypographyKt.LocalTypography)).labelLarge;
                    TextKt.m246TextNvy7gAk(str2, modifierM119paddingVpY3zN5, z5 ? ColorKt.OnBrand : ColorKt.Ink, 0L, z5 ? FontWeight.Bold : FontWeight.SemiBold, null, 0L, null, 0L, 0, false, 0, 0, textStyle, composerImpl3, 48, 0, 131000);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.UeVivoRfLiveLogFeed((List) this.f$1, this.f$0, (Composer) obj, Updater.updateChangedFlags(1));
                break;
        }
        return unit;
    }
}
