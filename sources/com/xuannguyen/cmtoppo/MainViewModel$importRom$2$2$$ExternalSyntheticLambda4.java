package com.xuannguyen.cmtoppo;

import com.devsync.app.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MainViewModel$importRom$2$2$$ExternalSyntheticLambda4 implements Function0 {
    public /* synthetic */ MainViewModel f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ long f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MainViewModel mainViewModel = this.f$0;
        long j = this.f$1;
        long j2 = this.f$2;
        mainViewModel.setStatus(UiTextKt.text(R.string.status_copy, Long.valueOf(j / 1000000)));
        mainViewModel.prepDone$delegate.setLongValue(j);
        mainViewModel.setProgress((j * 0.5f) / j2);
        return Unit.INSTANCE;
    }
}
