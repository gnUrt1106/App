package com.xuannguyen.cmtoppo.core;

import kotlin.jvm.functions.Function0;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShellBridge$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ ShellBridge f$0;

    public /* synthetic */ ShellBridge$$ExternalSyntheticLambda3(ShellBridge shellBridge, byte b) {
        this.$r8$classId = b;
        this.f$0 = shellBridge;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        ShellBridge shellBridge = this.f$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                return Boolean.valueOf(ShellBridge.deploy$lambda$49(shellBridge));
            case 1:
                return Boolean.valueOf(ShellBridge.deviceIsVivo_delegate$lambda$21(shellBridge));
            case 2:
                return Integer.valueOf(ShellBridge.readBootDiagnostic$lambda$227(shellBridge));
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                return ShellBridge.deploy$lambda$50(shellBridge);
            case 4:
                return Integer.valueOf(ShellBridge.deploy$lambda$52(shellBridge));
            default:
                return ShellBridge.deploy$lambda$53(shellBridge);
        }
    }

    public /* synthetic */ ShellBridge$$ExternalSyntheticLambda3(byte b) {
        this.$r8$classId = b;
    }
}
