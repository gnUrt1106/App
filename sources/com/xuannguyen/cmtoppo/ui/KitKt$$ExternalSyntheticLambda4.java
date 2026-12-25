package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KitKt$$ExternalSyntheticLambda4 implements Function3 {
    public final /* synthetic */ byte $r8$classId = 0;
    public /* synthetic */ String f$0;

    public /* synthetic */ KitKt$$ExternalSyntheticLambda4(String str) {
        this.f$0 = str;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        String str = this.f$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((RowScope) obj).getClass();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk(str, null, 0L, 0L, null, null, 0L, TextAlign.m582boximpl(3), 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(TypographyKt.LocalTypography)).titleSmall, composerImpl, 0, 0, 130046);
                }
                break;
            default:
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (!composerImpl2.shouldExecute((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_unsupported_brand_body, new Object[]{str}, composerImpl2), null, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl2.consume(TypographyKt.LocalTypography)).bodyMedium, composerImpl2, 384, 0, 131066);
                }
                break;
        }
        return unit;
    }

    public /* synthetic */ KitKt$$ExternalSyntheticLambda4() {
    }
}
