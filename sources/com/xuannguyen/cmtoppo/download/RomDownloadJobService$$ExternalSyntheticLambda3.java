package com.xuannguyen.cmtoppo.download;

import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RomDownloadJobService$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ RomDownloadJobService f$0;

    public /* synthetic */ RomDownloadJobService$$ExternalSyntheticLambda3(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        RomDownloadJobService romDownloadJobService = this.f$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                return Boolean.valueOf(Intrinsics.areEqual(romDownloadJobService.control, "download.cancel"));
            case 1:
                return Boolean.valueOf(romDownloadJobService.control.length() > 0 || romDownloadJobService.stoppedBySystem || romDownloadJobService.destroyed);
            default:
                return romDownloadJobService.state;
        }
    }
}
