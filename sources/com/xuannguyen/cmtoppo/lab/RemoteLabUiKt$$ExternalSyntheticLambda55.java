package com.xuannguyen.cmtoppo.lab;

import android.os.Build;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ButtonKt;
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
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.ui.KitKt;
import com.xuannguyen.cmtoppo.ui.Status;
import com.xuannguyen.cmtoppo.ui.UeWorkflowUiKt;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RemoteLabUiKt$$ExternalSyntheticLambda55 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Function0 f$0;

    public /* synthetic */ RemoteLabUiKt$$ExternalSyntheticLambda55(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                Function0 function0 = this.f$0;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(SizeKt.fillMaxWidth(companion, 1.0f), 14.0f, 12.0f);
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
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
                    Updater.m259setimpl(composerImpl, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$2 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope, composeUiNode$Companion$SetModifier$2);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$3 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    Updater.m257initimpl(composerImpl, numValueOf, composeUiNode$Companion$SetModifier$3);
                    OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$1 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
                    Updater.m258reconcileimpl(composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$4 = ComposeUiNode.Companion.SetModifier;
                    Updater.m259setimpl(composerImpl, modifierMaterializeModifier, composeUiNode$Companion$SetModifier$4);
                    KitKt.m683StatusGlyphuFdPcIQ(Status.Ok, 22.0f, false, composerImpl, 54, 4);
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(2.0f), Alignment.Companion.Start, composerImpl, 6);
                    int iHashCode2 = Long.hashCode(composerImpl.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl, layoutWeightElement);
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl.useNode();
                    }
                    Updater.m259setimpl(composerImpl, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$2);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode2, composerImpl, composeUiNode$Companion$SetModifier$3, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    Updater.m259setimpl(composerImpl, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$4);
                    String strStringResource = DpKt.stringResource(R.string.remote_lab_phone_ready_title, composerImpl);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
                    TextKt.m246TextNvy7gAk(strStringResource, null, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).titleSmall, composerImpl, 384, 24960, 110586);
                    composerImpl.startReplaceGroup(-1594505105);
                    String strStringResource2 = Build.MODEL;
                    if (strStringResource2 == null) {
                        strStringResource2 = "";
                    }
                    if (StringsKt.isBlank(strStringResource2)) {
                        strStringResource2 = DpKt.stringResource(R.string.remote_lab_wireless_adb_connected, composerImpl);
                    }
                    composerImpl.end(false);
                    TextKt.m246TextNvy7gAk(strStringResource2, null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl, 384, 24960, 110586);
                    composerImpl.end(true);
                    ButtonKt.TextButton(function0, SizeKt.m128heightInVpY3zN4$default(companion, 48.0f, 0.0f, 2), false, null, null, OffsetKt.m111PaddingValuesYgX7TsA$default(6.0f, 2), RemoteLabUiKt.f29lambda$2033563056, composerImpl, 817889328, 380);
                    composerImpl.end(true);
                }
                break;
            case 1:
                Function0 function1 = this.f$0;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (!composerImpl2.shouldExecute((iIntValue2 & 3) != 2, 1 & iIntValue2)) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    ButtonKt.TextButton(function1, null, false, null, null, null, KitKt.f57lambda$2037612272, composerImpl2, 805306368, 510);
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.UeX9ProOtaEditionWarningSheet(this.f$0, (Composer) obj, Updater.updateChangedFlags(1));
                break;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                Function0 function2 = this.f$0;
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl3 = (ComposerImpl) composer3;
                if (!composerImpl3.shouldExecute((iIntValue3 & 3) != 2, 1 & iIntValue3)) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    KitKt.m675MenuRowZF1XI0o(DpKt.stringResource(R.string.ue_x9pro_ota_edition_title, composerImpl3), OffsetKt.m120paddingVpY3zN4$default(TestTagKt.testTag(companion, "ue_x9pro_ota_edition_card"), 16.0f, 0.0f, 2), false, DpKt.stringResource(R.string.ue_x9pro_ota_edition_coming_soon, composerImpl3), ColorKt.Warning, null, null, 0L, function2, composerImpl3, 24624, 228);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.UeX9ProOtaEditionComingSoonCard(this.f$0, (Composer) obj, Updater.updateChangedFlags(1));
                break;
        }
        return unit;
    }
}
