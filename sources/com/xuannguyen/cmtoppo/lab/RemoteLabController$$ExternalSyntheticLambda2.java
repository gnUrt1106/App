package com.xuannguyen.cmtoppo.lab;

import com.xuannguyen.cmtoppo.core.ShellDaemon;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RemoteLabController$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ RemoteLabController f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ RemoteLabService$createAndroidEnvironment$1 f$2;
    public /* synthetic */ RemoteLabLease f$3;

    public /* synthetic */ RemoteLabController$$ExternalSyntheticLambda2(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                this.f$0.runResumeAttempt(this.f$1, this.f$2, this.f$3, true);
                break;
            case 1:
                this.f$0.runResumeAttempt(this.f$1, this.f$2, this.f$3, false);
                break;
            case 2:
                RemoteLabController remoteLabController = this.f$0;
                long j = this.f$1;
                RemoteLabService$createAndroidEnvironment$1 remoteLabService$createAndroidEnvironment$1 = this.f$2;
                RemoteLabLease remoteLabLease = this.f$3;
                if (!remoteLabController.isStale(j)) {
                    RemoteLabController$$ExternalSyntheticLambda2 remoteLabController$$ExternalSyntheticLambda2 = new RemoteLabController$$ExternalSyntheticLambda2((byte) 1);
                    remoteLabController$$ExternalSyntheticLambda2.f$0 = remoteLabController;
                    remoteLabController$$ExternalSyntheticLambda2.f$1 = j;
                    remoteLabController$$ExternalSyntheticLambda2.f$2 = remoteLabService$createAndroidEnvironment$1;
                    remoteLabController$$ExternalSyntheticLambda2.f$3 = remoteLabLease;
                    VarHandle.storeStoreFence();
                    remoteLabService$createAndroidEnvironment$1.executeWork(remoteLabController$$ExternalSyntheticLambda2);
                }
                break;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                RemoteLabController remoteLabController2 = this.f$0;
                long j2 = this.f$1;
                RemoteLabService$createAndroidEnvironment$1 remoteLabService$createAndroidEnvironment$2 = this.f$2;
                RemoteLabLease remoteLabLease2 = this.f$3;
                if (!remoteLabController2.isStale(j2)) {
                    RemoteLabController$$ExternalSyntheticLambda2 remoteLabController$$ExternalSyntheticLambda3 = new RemoteLabController$$ExternalSyntheticLambda2((byte) 4);
                    remoteLabController$$ExternalSyntheticLambda3.f$0 = remoteLabController2;
                    remoteLabController$$ExternalSyntheticLambda3.f$1 = j2;
                    remoteLabController$$ExternalSyntheticLambda3.f$2 = remoteLabService$createAndroidEnvironment$2;
                    remoteLabController$$ExternalSyntheticLambda3.f$3 = remoteLabLease2;
                    VarHandle.storeStoreFence();
                    remoteLabService$createAndroidEnvironment$2.executeWork(remoteLabController$$ExternalSyntheticLambda3);
                }
                break;
            default:
                this.f$0.runResumeAttempt(this.f$1, this.f$2, this.f$3, false);
                break;
        }
        return unit;
    }
}
