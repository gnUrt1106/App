package com.xuannguyen.cmtoppo.download;

import android.os.SystemClock;
import com.xuannguyen.cmtoppo.UiText;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RomDownloadService$execute$7 extends FunctionReferenceImpl implements Function4 {
    public final /* synthetic */ byte $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RomDownloadService$execute$7(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        DownloadState downloadState;
        DownloadState downloadState2;
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                String str = (String) obj;
                long jLongValue = ((Number) obj2).longValue();
                long jLongValue2 = ((Number) obj3).longValue();
                UiText uiText = (UiText) obj4;
                str.getClass();
                RomDownloadService romDownloadService = (RomDownloadService) this.receiver;
                AtomicBoolean atomicBoolean = RomDownloadService.running;
                synchronized (romDownloadService) {
                    try {
                        romDownloadService.checkStopped();
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        if ((jElapsedRealtime - romDownloadService.progressAt >= 500 || jLongValue == jLongValue2) && (downloadState = romDownloadService.state) != null) {
                            if (!downloadState.stage.equals(str) || jLongValue < downloadState.done) {
                                ((ArrayDeque) romDownloadService.transferRate.delegate).clear();
                            }
                            long jSample = str.equals("downloading") ? romDownloadService.transferRate.sample(jElapsedRealtime, jLongValue) : 0L;
                            romDownloadService.progressAt = jElapsedRealtime;
                            romDownloadService.update(DownloadState.copy$default(downloadState, str, jLongValue, jLongValue2, jSample < 0 ? 0L : jSample, uiText, 3655));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return Unit.INSTANCE;
            default:
                String str2 = (String) obj;
                long jLongValue3 = ((Number) obj2).longValue();
                long jLongValue4 = ((Number) obj3).longValue();
                UiText uiText2 = (UiText) obj4;
                str2.getClass();
                RomDownloadJobService romDownloadJobService = (RomDownloadJobService) this.receiver;
                AtomicBoolean atomicBoolean2 = RomDownloadJobService.running;
                synchronized (romDownloadJobService) {
                    try {
                        romDownloadJobService.checkStopped();
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                        if ((jElapsedRealtime2 - romDownloadJobService.progressAt >= 500 || jLongValue3 == jLongValue4) && (downloadState2 = romDownloadJobService.state) != null) {
                            if (!downloadState2.stage.equals(str2) || jLongValue3 < downloadState2.done) {
                                ((ArrayDeque) romDownloadJobService.transferRate.delegate).clear();
                            }
                            long jSample2 = str2.equals("downloading") ? romDownloadJobService.transferRate.sample(jElapsedRealtime2, jLongValue3) : 0L;
                            romDownloadJobService.progressAt = jElapsedRealtime2;
                            romDownloadJobService.update(DownloadState.copy$default(downloadState2, str2, jLongValue3, jLongValue4, jSample2 < 0 ? 0L : jSample2, uiText2, 3655));
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return Unit.INSTANCE;
        }
    }
}
