package com.xuannguyen.cmtoppo.lab;

import androidx.compose.ui.text.input.PartialGapBuffer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RemoteLabController$attachWebSocket$2$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ RemoteLabController f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ RemoteLabService$createAndroidEnvironment$1 f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ RemoteLabLease f$4;
    public /* synthetic */ PartialGapBuffer f$5;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        RemoteLabController remoteLabController = this.f$0;
        long j = this.f$1;
        RemoteLabService$createAndroidEnvironment$1 remoteLabService$createAndroidEnvironment$1 = this.f$2;
        String str = this.f$3;
        RemoteLabLease remoteLabLease = this.f$4;
        remoteLabController.claimAndAttach(j, remoteLabService$createAndroidEnvironment$1, str, remoteLabLease.code, remoteLabLease.autoResumeAfterReboot, this.f$5);
        return Unit.INSTANCE;
    }
}
