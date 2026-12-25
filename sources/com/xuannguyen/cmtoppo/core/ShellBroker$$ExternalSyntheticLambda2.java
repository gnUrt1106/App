package com.xuannguyen.cmtoppo.core;

import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShellBroker$$ExternalSyntheticLambda2 implements IBinder.DeathRecipient {
    public /* synthetic */ ShellBroker f$0;
    public /* synthetic */ IBinder f$1;

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        ShellBroker shellBroker = this.f$0;
        IBinder iBinder = this.f$1;
        IShellBridge iShellBridge = shellBroker.bridge;
        if ((iShellBridge != null ? iShellBridge.asBinder() : null) == iBinder) {
            shellBroker.bridge = null;
            shellBroker.deathRecipient = null;
        }
    }
}
