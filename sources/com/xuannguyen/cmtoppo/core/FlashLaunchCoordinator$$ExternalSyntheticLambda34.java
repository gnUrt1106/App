package com.xuannguyen.cmtoppo.core;

import java.io.File;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FlashLaunchCoordinator$$ExternalSyntheticLambda34 implements Function1 {
    public /* synthetic */ File f$0;
    public /* synthetic */ boolean f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        File file = this.f$0;
        boolean z = this.f$1;
        IShellBridge iShellBridge = (IShellBridge) obj;
        iShellBridge.getClass();
        return iShellBridge.runVivoZaloAudioFix(file.getAbsolutePath(), z);
    }
}
