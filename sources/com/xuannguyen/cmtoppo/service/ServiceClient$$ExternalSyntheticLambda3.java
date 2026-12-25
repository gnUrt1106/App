package com.xuannguyen.cmtoppo.service;

import androidx.compose.material3.IconKt$$ExternalSyntheticLambda1;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ServiceClient$$ExternalSyntheticLambda3 implements Predicate {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Function1 f$0;

    public /* synthetic */ ServiceClient$$ExternalSyntheticLambda3(byte b) {
        this.$r8$classId = b;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        byte b = this.$r8$classId;
        IconKt$$ExternalSyntheticLambda1 iconKt$$ExternalSyntheticLambda1 = (IconKt$$ExternalSyntheticLambda1) this.f$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                break;
            case 1:
                break;
        }
        return ((Boolean) iconKt$$ExternalSyntheticLambda1.invoke(obj)).booleanValue();
    }
}
