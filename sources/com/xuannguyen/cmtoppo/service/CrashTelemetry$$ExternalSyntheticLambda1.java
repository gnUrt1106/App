package com.xuannguyen.cmtoppo.service;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CrashTelemetry$$ExternalSyntheticLambda1 implements Thread.UncaughtExceptionHandler {
    public /* synthetic */ String f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ File f$4;
    public /* synthetic */ Thread.UncaughtExceptionHandler f$5;

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        String str = this.f$1;
        String str2 = this.f$2;
        int i = this.f$3;
        File file = this.f$4;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f$5;
        try {
            AtomicBoolean atomicBoolean = CrashTelemetry.installed;
            th.getClass();
            CrashTelemetry.persistRecord$app(new File(file, "pending-crash.json"), CrashTelemetry.buildCrashRecord$app(th, str, str2, i));
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
        } catch (Throwable unused) {
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
        }
    }
}
