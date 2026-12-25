package com.xuannguyen.cmtoppo;

import androidx.compose.ui.text.input.PartialGapBuffer;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.lab.RemoteLabController;
import com.xuannguyen.cmtoppo.lab.RemoteLabController$$ExternalSyntheticLambda2;
import com.xuannguyen.cmtoppo.lab.RemoteLabLease;
import com.xuannguyen.cmtoppo.lab.RemoteLabService$createAndroidEnvironment$1;
import com.xuannguyen.cmtoppo.lab.RemoteLabService$createAndroidEnvironment$1$$ExternalSyntheticLambda3;
import com.xuannguyen.cmtoppo.lab.RemoteLabState;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MainViewModel$importRom$2$2$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ long f$2;

    public /* synthetic */ MainViewModel$importRom$2$2$$ExternalSyntheticLambda3(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        PartialGapBuffer partialGapBuffer;
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                MainViewModel mainViewModel = (MainViewModel) this.f$0;
                Long l = (Long) this.f$1;
                long j = this.f$2;
                mainViewModel.setImportBytes(l);
                mainViewModel.startPrepStage(j, 1);
                return Unit.INSTANCE;
            case 1:
                RemoteLabController remoteLabController = (RemoteLabController) this.f$0;
                long j2 = this.f$2;
                RemoteLabService$createAndroidEnvironment$1 remoteLabService$createAndroidEnvironment$1 = (RemoteLabService$createAndroidEnvironment$1) this.f$1;
                Unit unit = Unit.INSTANCE;
                RemoteLabLease remoteLabLease = remoteLabController.activeLease;
                if (remoteLabLease != null && !remoteLabController.isStale(j2) && (((RemoteLabState) remoteLabController._state.getValue()).reconnecting || remoteLabController.wsHandle == null || (partialGapBuffer = remoteLabController.adbHandle) == null || !partialGapBuffer.isAlive())) {
                    remoteLabController.appendLog(remoteLabService$createAndroidEnvironment$1, remoteLabService$createAndroidEnvironment$1.strings.logWifiRestored);
                    try {
                        RemoteLabService$createAndroidEnvironment$1$$ExternalSyntheticLambda3 remoteLabService$createAndroidEnvironment$1$$ExternalSyntheticLambda3 = remoteLabController.reconnectTask;
                        if (remoteLabService$createAndroidEnvironment$1$$ExternalSyntheticLambda3 != null) {
                            remoteLabService$createAndroidEnvironment$1$$ExternalSyntheticLambda3.cancel();
                        }
                    } catch (Throwable th) {
                        ResultKt.createFailure(th);
                    }
                    RemoteLabController$$ExternalSyntheticLambda2 remoteLabController$$ExternalSyntheticLambda2 = new RemoteLabController$$ExternalSyntheticLambda2((byte) 3);
                    remoteLabController$$ExternalSyntheticLambda2.f$0 = remoteLabController;
                    remoteLabController$$ExternalSyntheticLambda2.f$1 = j2;
                    remoteLabController$$ExternalSyntheticLambda2.f$2 = remoteLabService$createAndroidEnvironment$1;
                    remoteLabController$$ExternalSyntheticLambda2.f$3 = remoteLabLease;
                    VarHandle.storeStoreFence();
                    remoteLabController.reconnectTask = remoteLabService$createAndroidEnvironment$1.scheduleOnce(1000L, remoteLabController$$ExternalSyntheticLambda2);
                    break;
                }
                return unit;
            default:
                RemoteLabController remoteLabController2 = (RemoteLabController) this.f$0;
                long j3 = this.f$2;
                RemoteLabService$createAndroidEnvironment$1 remoteLabService$createAndroidEnvironment$2 = (RemoteLabService$createAndroidEnvironment$1) this.f$1;
                if (!remoteLabController2.isStale(j3)) {
                    remoteLabController2.finishIdle(j3, remoteLabService$createAndroidEnvironment$2, remoteLabService$createAndroidEnvironment$2.strings.statusExpired, 4003, "SESSION_EXPIRED");
                }
                return Unit.INSTANCE;
        }
    }
}
