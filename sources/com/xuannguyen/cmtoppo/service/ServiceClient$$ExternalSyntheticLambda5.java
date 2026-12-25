package com.xuannguyen.cmtoppo.service;

import com.xuannguyen.cmtoppo.core.RomArchive$$ExternalSyntheticLambda2;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.ui.KitKt$$ExternalSyntheticLambda0;
import java.util.function.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ServiceClient$$ExternalSyntheticLambda5 implements Function {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Function1 f$0;

    public /* synthetic */ ServiceClient$$ExternalSyntheticLambda5(byte b) {
        this.$r8$classId = b;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        byte b = this.$r8$classId;
        Function1 function1 = this.f$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                return ((KitKt$$ExternalSyntheticLambda0) function1).invoke(obj);
            default:
                return ((RomArchive$$ExternalSyntheticLambda2) function1).invoke(obj);
        }
    }
}
