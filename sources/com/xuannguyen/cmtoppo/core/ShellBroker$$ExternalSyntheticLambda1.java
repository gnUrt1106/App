package com.xuannguyen.cmtoppo.core;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShellBroker$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ ShellBroker f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        ShellBroker shellBroker = this.f$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                return new ShellConnection(shellBroker.context);
            default:
                return ((ConnectionSetup) shellBroker.setup.getValue()).connectPort;
        }
    }
}
