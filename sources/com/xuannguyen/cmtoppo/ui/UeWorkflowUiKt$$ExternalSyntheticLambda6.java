package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.Modifier;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.VivoRfChatBubble;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda6 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ VivoRfChatBubble f$0;
    public /* synthetic */ boolean f$1;

    public /* synthetic */ UeWorkflowUiKt$$ExternalSyntheticLambda6(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                VivoRfChatBubble vivoRfChatBubble = this.f$0;
                boolean z = this.f$1;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk(vivoRfChatBubble.textVi, OffsetKt.m119paddingVpY3zN4(companion, 11.0f, 8.0f), z ? ColorKt.OnBrand : ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(TypographyKt.LocalTypography)).bodySmall, composerImpl, 48, 0, 131064);
                }
                break;
            default:
                VivoRfChatBubble vivoRfChatBubble2 = this.f$0;
                boolean z2 = this.f$1;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (!composerImpl2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk(vivoRfChatBubble2.textVi, OffsetKt.m119paddingVpY3zN4(companion, 10.0f, 7.0f), z2 ? ColorKt.OnBrand : ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl2.consume(TypographyKt.LocalTypography)).bodySmall, composerImpl2, 48, 0, 131064);
                }
                break;
        }
        return unit;
    }
}
