package com.xuannguyen.cmtoppo.core;

import androidx.core.os.BundleKt;
import java.io.IOException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShellBridge$$ExternalSyntheticLambda12 implements Function1 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ RomProfile f$0;
    public /* synthetic */ String f$1;

    public /* synthetic */ ShellBridge$$ExternalSyntheticLambda12(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws InterruptedException, IOException {
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                return ShellBridge.resolveFactoryIdentity$lambda$255(this.f$0, this.f$1, ((Integer) obj).intValue());
            default:
                String str = this.f$1;
                RomProfile romProfile = this.f$0;
                IShellBridge iShellBridge = (IShellBridge) obj;
                iShellBridge.getClass();
                if (str.length() > 0) {
                    BundleKt.trustUeCatalogEnvelope(iShellBridge, str);
                }
                RuntimePackage runtimePackage = romProfile.runtime;
                String str2 = runtimePackage != null ? runtimePackage.envelope : null;
                if (str2 == null) {
                    str2 = "";
                }
                BundleKt.trustRuntimeEnvelope(iShellBridge, str2);
                return iShellBridge.deviceBinding();
        }
    }
}
