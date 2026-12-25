package com.xuannguyen.cmtoppo.lab;

import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontWeight;
import androidx.tracing.Trace;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.ui.KitKt;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RemoteLabUiKt$$ExternalSyntheticLambda60 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ RemoteLabState f$0;

    public /* synthetic */ RemoteLabUiKt$$ExternalSyntheticLambda60(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        RemoteLabState remoteLabState = this.f$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    KitKt.m676Notice3IgeMak(remoteLabState.errorMessage, ColorKt.Danger, OffsetKt.m118padding3ABfNKs(companion, 12.0f), composerImpl, 432, 0);
                }
                break;
            case 1:
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (!composerImpl2.shouldExecute((iIntValue2 & 3) != 2, 1 & iIntValue2)) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk(remoteLabState.code, OffsetKt.m119paddingVpY3zN4(companion, 16.0f, 8.0f), ColorKt.Ink, Trace.getSp(18), FontWeight.Bold, FontFamily.Monospace, Trace.getSp(2), null, 0L, 0, false, 1, 0, null, composerImpl2, 102261168, 24576, 245288);
                }
                break;
            default:
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl3 = (ComposerImpl) composer3;
                if (!composerImpl3.shouldExecute((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk(CollectionsKt.joinToString$default(remoteLabState.logs, "\n", null, null, null, 62), ImageKt.scroll$default(OffsetKt.m118padding3ABfNKs(companion, 10.0f), ImageKt.rememberScrollState(composerImpl3), true), ColorKt.Canvas, Trace.getSp(11), null, FontFamily.Monospace, 0L, null, Trace.getSp(15), 0, false, 0, 0, null, composerImpl3, 24960, 48, 259944);
                }
                break;
        }
        return unit;
    }
}
