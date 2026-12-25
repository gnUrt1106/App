package com.xuannguyen.cmtoppo;

import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MainViewModel$importRom$2$2$$ExternalSyntheticLambda6 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ MainViewModel f$0;
    public /* synthetic */ long f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                MainViewModel mainViewModel = this.f$0;
                mainViewModel.startPrepStage(this.f$1, 2);
                mainViewModel.setProgress(0.5f);
                break;
            case 1:
                this.f$0.setRootSeconds(this.f$1);
                break;
            default:
                this.f$0.setRootSeconds(this.f$1);
                break;
        }
        return unit;
    }
}
