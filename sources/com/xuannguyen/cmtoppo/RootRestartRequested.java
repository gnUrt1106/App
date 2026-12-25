package com.xuannguyen.cmtoppo;

import androidx.compose.animation.core.internal.PlatformOptimizedCancellationException_jvmKt;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RootRestartRequested extends CancellationException {
    public final /* synthetic */ byte $r8$classId;

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        switch (this.$r8$classId) {
            case 1:
                setStackTrace(PlatformOptimizedCancellationException_jvmKt.EmptyStackTraceElements);
                return this;
            case 2:
                setStackTrace(new StackTraceElement[0]);
                return this;
            default:
                return super.fillInStackTrace();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RootRestartRequested(String str, byte b) {
        super(str);
        this.$r8$classId = b;
    }
}
