package com.xuannguyen.cmtoppo.lab;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.Updater;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RemoteLabUiKt$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ boolean f$0;
    public /* synthetic */ RemoteLabState f$1;
    public /* synthetic */ Function0 f$2;

    public /* synthetic */ RemoteLabUiKt$$ExternalSyntheticLambda1(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                ((Integer) obj2).getClass();
                RemoteLabUiKt.RemoteLabTopBanner(this.f$0, this.f$1, this.f$2, (Composer) obj, Updater.updateChangedFlags(65));
                break;
            case 1:
                ((Integer) obj2).getClass();
                RemoteLabUiKt.RemoteLabTopBanner(this.f$0, this.f$1, this.f$2, (Composer) obj, Updater.updateChangedFlags(65));
                break;
            default:
                RemoteLabState remoteLabState = this.f$1;
                boolean z = this.f$0;
                Function0 function0 = this.f$2;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    RemoteLabUiKt.RemoteSupportHeader(remoteLabState.getActive(), z, function0, composerImpl, 0);
                }
                break;
        }
        return unit;
    }
}
