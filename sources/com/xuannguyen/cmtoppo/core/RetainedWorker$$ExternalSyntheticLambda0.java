package com.xuannguyen.cmtoppo.core;

import androidx.tracing.Trace;
import java.io.File;
import kotlin.jvm.functions.Function0;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RetainedWorker$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ IShellBridge f$0;
    public /* synthetic */ File f$1;
    public /* synthetic */ RuntimePackage f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        IShellBridge iShellBridge = this.f$0;
        File file = this.f$1;
        RuntimePackage runtimePackage = this.f$2;
        String str = this.f$3;
        int i = this.f$4;
        String absolutePath = file.getAbsolutePath();
        Regex regex = RuntimePackage.RELEASE_LABEL;
        String strObserveRetainedWorker = iShellBridge.observeRetainedWorker(absolutePath, Trace.ipc(runtimePackage.envelope), str, i);
        strObserveRetainedWorker.getClass();
        return strObserveRetainedWorker;
    }
}
