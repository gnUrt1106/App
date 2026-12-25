package com.xuannguyen.cmtoppo.core;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShellBridge$$ExternalSyntheticLambda8 implements Function0 {
    public final /* synthetic */ byte $r8$classId = 1;
    public /* synthetic */ ShellBridge f$0;
    public /* synthetic */ String f$1;

    public /* synthetic */ ShellBridge$$ExternalSyntheticLambda8(ShellBridge shellBridge, String str) {
        this.f$0 = shellBridge;
        this.f$1 = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                return ShellBridge.deploy$lambda$54(this.f$0, this.f$1);
            default:
                return Boolean.valueOf(ShellBridge.$r8$lambda$WmBZ4fsZXn9fHzL392u6BQ4o8cc(this.f$0, this.f$1));
        }
    }

    public /* synthetic */ ShellBridge$$ExternalSyntheticLambda8() {
    }
}
