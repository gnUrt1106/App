package com.xuannguyen.cmtoppo.core;

import com.xuannguyen.cmtoppo.DeviceInfo;
import java.io.File;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import okhttp3.Dispatcher;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1 extends ContinuationImpl {
    public int I$0;
    public File L$0;
    public File L$1;
    public SimUpgrade L$11;
    public DeviceInfo L$2;
    public VivoRfLaunchSpec L$3;
    public InstallCompletion.VivoRfUpgradeEvidence L$4;
    public Dispatcher L$5;
    public RomProfile L$6;
    public FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1 L$7;
    public String L$9;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1(FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1 flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.captureFreshDiagnosticSnapshot(false, this);
    }
}
