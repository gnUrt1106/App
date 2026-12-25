package com.xuannguyen.cmtoppo.lab;

import androidx.compose.ui.text.input.PartialGapBuffer;
import androidx.startup.StartupException;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RemoteLabController$$ExternalSyntheticLambda4 implements Function0 {
    public /* synthetic */ RemoteLabController f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ RemoteLabService$createAndroidEnvironment$1 f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ String f$4;
    public /* synthetic */ Integer f$5;
    public /* synthetic */ boolean f$6;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        PostbootReadiness postbootReadinessBootstrapPostboot;
        Object value;
        RemoteLabLease unexpired;
        Object value2;
        RemoteLabState remoteLabStateCopy$default;
        RemoteLabController remoteLabController = this.f$0;
        long j = this.f$1;
        RemoteLabService$createAndroidEnvironment$1 remoteLabService$createAndroidEnvironment$1 = this.f$2;
        String str = this.f$3;
        String str2 = this.f$4;
        Integer num = this.f$5;
        boolean z = this.f$6;
        if (!remoteLabController.isStale(j)) {
            try {
                PartialGapBuffer partialGapBufferOpenAdbForGeneration = remoteLabController.openAdbForGeneration(j, remoteLabService$createAndroidEnvironment$1, str2, num, 0L);
                if (partialGapBufferOpenAdbForGeneration != null) {
                    remoteLabController.appendLog(remoteLabService$createAndroidEnvironment$1, (String) remoteLabService$createAndroidEnvironment$1.strings.logAdbOk.invoke(Integer.valueOf(partialGapBufferOpenAdbForGeneration.bufStart), Integer.valueOf(partialGapBufferOpenAdbForGeneration.bufEnd)));
                    if (z) {
                        StateFlowImpl stateFlowImpl = remoteLabController._state;
                        do {
                            value2 = stateFlowImpl.getValue();
                            remoteLabStateCopy$default = (RemoteLabState) value2;
                            if (!remoteLabController.isStale(j)) {
                                remoteLabStateCopy$default = RemoteLabState.copy$default(remoteLabStateCopy$default, null, null, null, null, 0L, 0, 0L, 0L, false, null, false, false, remoteLabService$createAndroidEnvironment$1.strings.statusPreparingPostboot, null, null, 28671);
                            }
                        } while (!stateFlowImpl.compareAndSet(value2, remoteLabStateCopy$default));
                        postbootReadinessBootstrapPostboot = partialGapBufferOpenAdbForGeneration.bootstrapPostboot();
                        int iOrdinal = postbootReadinessBootstrapPostboot.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal == 1) {
                                remoteLabController.appendLog(remoteLabService$createAndroidEnvironment$1, remoteLabService$createAndroidEnvironment$1.strings.logPostbootHandsfree);
                            } else if (iOrdinal == 2) {
                                remoteLabController.appendLog(remoteLabService$createAndroidEnvironment$1, remoteLabService$createAndroidEnvironment$1.strings.logPostbootUnlock);
                            } else {
                                if (iOrdinal != 3) {
                                    throw new StartupException();
                                }
                                remoteLabController.appendLog(remoteLabService$createAndroidEnvironment$1, remoteLabService$createAndroidEnvironment$1.strings.logPostbootPermOff);
                            }
                        }
                    } else {
                        postbootReadinessBootstrapPostboot = PostbootReadiness.Disabled;
                    }
                    PostbootReadiness postbootReadiness = postbootReadinessBootstrapPostboot;
                    if (remoteLabController.isStale(j)) {
                        partialGapBufferOpenAdbForGeneration.closeQuietly();
                    } else {
                        StateFlowImpl stateFlowImpl2 = remoteLabController._state;
                        do {
                            value = stateFlowImpl2.getValue();
                        } while (!stateFlowImpl2.compareAndSet(value, RemoteLabState.copy$default((RemoteLabState) value, null, null, null, null, 0L, 0, 0L, 0L, false, postbootReadiness, false, false, null, null, null, 32255)));
                        Regex regex = RemoteLabLeaseStore.HEX_64_REGEX;
                        RemoteLabService remoteLabService = remoteLabService$createAndroidEnvironment$1.this$0;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Regex regex2 = RemoteLabProtocol.DEEP_LINK_CODE_REGEX;
                        String strNormalizeCode = RemoteLabProtocol.normalizeCode(str2);
                        if (strNormalizeCode == null || (unexpired = RemoteLabLeaseStore.readUnexpired(remoteLabService, jCurrentTimeMillis)) == null || !Intrinsics.areEqual(RemoteLabProtocol.normalizeCode(unexpired.code), strNormalizeCode)) {
                            unexpired = null;
                        }
                        if (unexpired == null || unexpired.expiresAtMs - System.currentTimeMillis() <= 5000) {
                            remoteLabController.claimAndAttach(j, remoteLabService$createAndroidEnvironment$1, str, str2, z, partialGapBufferOpenAdbForGeneration);
                        } else {
                            ExecutorService executorService = RemoteLabAdbHelper.nsdExecutor;
                            RemoteLabLease remoteLabLeaseCopy$default = RemoteLabLease.copy$default(unexpired, z, RemoteLabAdbHelper.currentBootCount(remoteLabService$createAndroidEnvironment$1.this$0), 31);
                            remoteLabController.activeLease = remoteLabLeaseCopy$default;
                            remoteLabService$createAndroidEnvironment$1.saveLease(remoteLabLeaseCopy$default);
                            remoteLabController.attachWebSocket(j, remoteLabService$createAndroidEnvironment$1, remoteLabLeaseCopy$default, partialGapBufferOpenAdbForGeneration, true, str);
                        }
                    }
                }
            } catch (Exception e) {
                if (!remoteLabController.isStale(j)) {
                    boolean z2 = e instanceof RemoteLabPairingRequiredException;
                    String message = e.getMessage();
                    if (message == null) {
                        message = e.getClass().getSimpleName();
                    }
                    remoteLabController.fail(j, remoteLabService$createAndroidEnvironment$1, message, false, z2);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
