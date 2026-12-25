package com.xuannguyen.cmtoppo;

import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainActivity$special$$inlined$viewModels$default$1 extends Lambda implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ MainActivity $this_viewModels;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainActivity$special$$inlined$viewModels$default$1(MainActivity mainActivity, byte b) {
        super(0);
        this.$r8$classId = b;
        this.$this_viewModels = mainActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        MainActivity mainActivity = this.$this_viewModels;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                return mainActivity.getDefaultViewModelProviderFactory();
            case 1:
                return mainActivity.getViewModelStore();
            default:
                return mainActivity.getDefaultViewModelCreationExtras();
        }
    }
}
