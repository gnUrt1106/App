package com.xuannguyen.cmtoppo.core;

import kotlin.jvm.functions.Function1;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShellBridge$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ ShellBridge f$0;

    public /* synthetic */ ShellBridge$$ExternalSyntheticLambda1(ShellBridge shellBridge, byte b) {
        this.$r8$classId = b;
        this.f$0 = shellBridge;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.$r8$classId;
        ShellBridge shellBridge = this.f$0;
        String str = (String) obj;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                return ShellBridge.enginePackageProbe$lambda$23(shellBridge, str);
            case 1:
                return ShellBridge.diagnostics$lambda$199$lambda$198(shellBridge, str);
            case 2:
                return ShellBridge.diagnostics$lambda$209(shellBridge, str);
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                return ShellBridge.diagnostics$lambda$211(shellBridge, str);
            default:
                return ShellBridge.enginePackageProbe$lambda$25(shellBridge, str);
        }
    }

    public /* synthetic */ ShellBridge$$ExternalSyntheticLambda1(byte b) {
        this.$r8$classId = b;
    }
}
