package com.xuannguyen.cmtoppo.lab;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RemoteLabUiKt$$ExternalSyntheticLambda45 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ boolean f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ RemoteLabUiKt$$ExternalSyntheticLambda45(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                ((Integer) obj2).getClass();
                RemoteLabUiKt.RemoteSupportHeader(this.f$0, this.f$1, (Function0) this.f$2, (Composer) obj, Updater.updateChangedFlags(1));
                break;
            default:
                boolean z = this.f$0;
                boolean z2 = this.f$1;
                String str = (String) this.f$2;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, 1 & iIntValue)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(Modifier.Companion.$$INSTANCE, 8.0f, 4.0f);
                    TextStyle textStyle = ((Typography) composerImpl.consume(TypographyKt.LocalTypography)).labelSmall;
                    FontWeight fontWeight = z ? FontWeight.SemiBold : FontWeight.Medium;
                    TextKt.m246TextNvy7gAk(str, modifierM119paddingVpY3zN4, z2 ? z ? ColorKt.Brand : ColorKt.Ink : ColorKt.Muted, 0L, fontWeight, null, 0L, null, 0L, 0, false, 1, 0, textStyle, composerImpl, 48, 27648, 106424);
                }
                break;
        }
        return unit;
    }
}
