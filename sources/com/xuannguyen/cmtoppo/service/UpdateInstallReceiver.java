package com.xuannguyen.cmtoppo.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class UpdateInstallReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String stringExtra;
        context.getClass();
        intent.getClass();
        ApkInstaller.attached = true;
        int intExtra = intent.getIntExtra("android.content.pm.extra.STATUS", 1);
        if (intExtra == -1) {
            ApkInstaller.confirmation$delegate.setValue((Intent) intent.getParcelableExtra("android.intent.extra.INTENT", Intent.class));
            ApkInstaller.running$delegate.setValue(Boolean.TRUE);
        } else {
            if (intExtra == 0) {
                ApkInstaller.confirmation$delegate.setValue(null);
                ApkInstaller.refresh(context);
                return;
            }
            ApkInstaller.confirmation$delegate.setValue(null);
            if (intExtra == 3) {
                stringExtra = "";
            } else {
                stringExtra = intent.getStringExtra("android.content.pm.extra.STATUS_MESSAGE");
                if (stringExtra == null) {
                    stringExtra = "INSTALL_FAILED";
                }
            }
            ApkInstaller.failure$delegate.setValue(stringExtra);
            ApkInstaller.refresh(context);
        }
    }
}
