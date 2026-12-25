package com.xuannguyen.cmtoppo.service;

import com.xuannguyen.cmtoppo.core.JobStore;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.SimUpgrade;
import java.io.File;
import java.security.Key;
import java.security.PrivateKey;
import java.security.Signature;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ServiceClient$$ExternalSyntheticLambda9 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ File f$1;
    public /* synthetic */ String f$2;

    public /* synthetic */ ServiceClient$$ExternalSyntheticLambda9(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                File file = this.f$1;
                String str = this.f$2;
                try {
                    SimUpgrade simUpgrade = JobStore.Companion;
                    SimUpgrade.log(file, "DEPLOY_CONNECTION_LOST phase=" + str + " reconnect=once", true, null);
                    break;
                } catch (Throwable th) {
                    ResultKt.createFailure(th);
                }
                return Unit.INSTANCE;
            default:
                File file2 = this.f$1;
                String str2 = this.f$2;
                Signature signature = Signature.getInstance("SHA256withRSA");
                Key key = ServiceClient.getKeys().getKey(ServiceClient.alias(file2), null);
                key.getClass();
                signature.initSign((PrivateKey) key);
                byte[] bytes = str2.getBytes(Charsets.UTF_8);
                bytes.getClass();
                signature.update(bytes);
                return signature.sign();
        }
    }
}
