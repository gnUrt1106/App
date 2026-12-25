package com.xuannguyen.cmtoppo;

import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MainViewModel$downloadAppUpdate$1$1$2 extends FunctionReferenceImpl implements Function0 {
    public final /* synthetic */ CoroutineContext $context;
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ MainViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$downloadAppUpdate$1$1$2(CoroutineContext coroutineContext, MainViewModel mainViewModel, byte b) {
        super(0, Intrinsics.Kotlin.class, "checkUpdate", "invokeSuspend$checkUpdate(Lkotlin/coroutines/CoroutineContext;Lcom/xuannguyen/cmtoppo/MainViewModel;)V", 0);
        this.$r8$classId = b;
        switch (b) {
            case 1:
                this.$context = coroutineContext;
                this.this$0 = mainViewModel;
                super(0, Intrinsics.Kotlin.class, "checkUpdate", "invokeSuspend$checkUpdate(Lkotlin/coroutines/CoroutineContext;Lcom/xuannguyen/cmtoppo/MainViewModel;)V", 0);
                break;
            default:
                this.$context = coroutineContext;
                this.this$0 = mainViewModel;
                break;
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        MainViewModel mainViewModel = this.this$0;
        CoroutineContext coroutineContext = this.$context;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                MainViewModel.C00261.invokeSuspend$checkUpdate(coroutineContext, mainViewModel);
                break;
            default:
                MainViewModel.C00261.invokeSuspend$checkUpdate(coroutineContext, mainViewModel);
                break;
        }
        return unit;
    }
}
