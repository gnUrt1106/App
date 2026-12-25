package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LiveRepairTrackerCardKt$$ExternalSyntheticLambda65 implements Function3 {
    public /* synthetic */ int f$0;
    public /* synthetic */ MutableState f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String strStringResource;
        int i = this.f$0;
        MutableState mutableState = this.f$1;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((RowScope) obj).getClass();
        ComposerImpl composerImpl = (ComposerImpl) composer;
        if (composerImpl.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (((Boolean) mutableState.getValue()).booleanValue()) {
                strStringResource = ErrorCode$EnumUnboxingLocalUtility.m(composerImpl, -2143309373, R.string.repair_timeline_show_less, composerImpl, false);
            } else {
                composerImpl.startReplaceGroup(-2143306800);
                strStringResource = DpKt.stringResource(R.string.repair_timeline_show_more, new Object[]{Integer.valueOf(i)}, composerImpl);
                composerImpl.end(false);
            }
            String str = strStringResource;
            TextKt.m246TextNvy7gAk(str, null, ColorKt.Brand, 0L, FontWeight.SemiBold, null, 0L, null, 0L, 0, false, 1, 0, ((Typography) composerImpl.consume(TypographyKt.LocalTypography)).labelSmall, composerImpl, 1573248, 27648, 106426);
        } else {
            composerImpl.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
