package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda60 implements Function3 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Function1 f$0;

    public /* synthetic */ UeWorkflowUiKt$$ExternalSyntheticLambda60(Function1 function1, byte b) {
        this.$r8$classId = b;
        this.f$0 = function1;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z;
        Object obj4;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                Function1 function1 = this.f$0;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                z = (iIntValue & 17) != 16;
                int i = iIntValue & 1;
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute(z, i)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_keep_refused_banner_body, composerImpl), null, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(TypographyKt.LocalTypography)).bodySmall, composerImpl, 384, 0, 131066);
                    UeWorkflowUiKt.UeSupportChannelsRow(function1, null, false, 0, composerImpl, 0, 14);
                }
                break;
            case 1:
                Function1 function2 = this.f$0;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (!composerImpl2.shouldExecute((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_low_space_body, composerImpl2), null, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl2.consume(TypographyKt.LocalTypography)).bodyMedium, composerImpl2, 384, 0, 131066);
                    String strStringResource = DpKt.stringResource(R.string.storage_open, composerImpl2);
                    long j = ColorKt.CanvasSurface;
                    boolean zChanged = composerImpl2.changed(function2);
                    Object objRememberedValue = composerImpl2.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.Companion.Empty) {
                        obj4 = objRememberedValue;
                        UeWorkflowUiKt$$ExternalSyntheticLambda8 ueWorkflowUiKt$$ExternalSyntheticLambda8 = new UeWorkflowUiKt$$ExternalSyntheticLambda8((byte) 8);
                        ueWorkflowUiKt$$ExternalSyntheticLambda8.f$0 = function2;
                        VarHandle.storeStoreFence();
                        composerImpl2.updateRememberedValue(ueWorkflowUiKt$$ExternalSyntheticLambda8);
                        obj4 = ueWorkflowUiKt$$ExternalSyntheticLambda8;
                    }
                    obj4 = objRememberedValue;
                    KitKt.m679SecondaryButtonfWhpE4E(strStringResource, null, false, j, null, (Function0) obj4, composerImpl2, 3072, 22);
                }
                break;
            case 2:
                Function1 function3 = this.f$0;
                Composer composer3 = (Composer) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                z = (iIntValue3 & 17) != 16;
                int i2 = iIntValue3 & 1;
                ComposerImpl composerImpl3 = (ComposerImpl) composer3;
                if (!composerImpl3.shouldExecute(z, i2)) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_catalog_retry_body, composerImpl3), null, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl3.consume(TypographyKt.LocalTypography)).bodyMedium, composerImpl3, 384, 0, 131066);
                    UeWorkflowUiKt.UeSupportChannelsRow(function3, null, false, 0, composerImpl3, 0, 14);
                }
                break;
            default:
                Function1 function4 = this.f$0;
                Composer composer4 = (Composer) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl4 = (ComposerImpl) composer4;
                if (!composerImpl4.shouldExecute((iIntValue4 & 17) != 16, iIntValue4 & 1)) {
                    composerImpl4.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_vivo_rf_already_compatible_body, composerImpl4), null, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl4.consume(TypographyKt.LocalTypography)).bodyMedium, composerImpl4, 384, 0, 131066);
                    UeWorkflowUiKt.UeSupportChannelsRow(function4, null, false, 0, composerImpl4, 0, 14);
                }
                break;
        }
        return unit;
    }

    public /* synthetic */ UeWorkflowUiKt$$ExternalSyntheticLambda60() {
        this.$r8$classId = (byte) 1;
    }
}
