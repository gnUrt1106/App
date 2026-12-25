package com.xuannguyen.cmtoppo.core;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShellBridge$$ExternalSyntheticLambda10 implements Runnable {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Process f$0;
    public /* synthetic */ ShellBridge f$1;

    public /* synthetic */ ShellBridge$$ExternalSyntheticLambda10(byte b) {
        this.$r8$classId = b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                ShellBridge.observeEngineProgress$lambda$423$lambda$418(this.f$0, this.f$1);
                break;
            default:
                ShellBridge.observeEngineProgress$lambda$423$lambda$421(this.f$0, this.f$1);
                break;
        }
    }
}
