package com.xuannguyen.cmtoppo.core;

import androidx.compose.runtime.Recomposer$$ExternalSyntheticLambda6;
import androidx.compose.ui.unit.DpKt;
import java.io.File;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.ZipFile;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RomArchive$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ ZipFile f$0;
    public /* synthetic */ RomImage f$1;
    public /* synthetic */ AtomicReference f$10;
    public /* synthetic */ File f$2;
    public /* synthetic */ long f$3;
    public /* synthetic */ long f$4;
    public /* synthetic */ AtomicLong f$5;
    public /* synthetic */ Function0 f$6;
    public /* synthetic */ Recomposer$$ExternalSyntheticLambda6 f$7;
    public /* synthetic */ Function1 f$8;
    public /* synthetic */ Function3 f$9;

    @Override // java.lang.Runnable
    public final void run() {
        ZipFile zipFile = this.f$0;
        RomImage romImage = this.f$1;
        File file = this.f$2;
        long j = this.f$3;
        long j2 = this.f$4;
        AtomicLong atomicLong = this.f$5;
        Function0 function0 = this.f$6;
        Recomposer$$ExternalSyntheticLambda6 recomposer$$ExternalSyntheticLambda6 = this.f$7;
        Function1 function1 = this.f$8;
        Function3 function3 = this.f$9;
        AtomicReference atomicReference = this.f$10;
        try {
            DpKt.extractImage(zipFile, romImage, file, j, j2, atomicLong, function0, recomposer$$ExternalSyntheticLambda6, function1, function3);
        } catch (Throwable th) {
            atomicReference.compareAndSet(null, th);
        }
    }
}
