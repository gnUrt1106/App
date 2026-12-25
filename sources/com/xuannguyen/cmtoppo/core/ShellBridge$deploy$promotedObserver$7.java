package com.xuannguyen.cmtoppo.core;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.scrollcapture.ScrollCaptureCandidate;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShellBridge$deploy$promotedObserver$7 extends AdaptedFunctionReference implements Function1 {
    public final /* synthetic */ byte $r8$classId = 1;

    public ShellBridge$deploy$promotedObserver$7(ShellBridge shellBridge) {
        super(1, shellBridge, ShellBridge.class, "retainedLeasePrefix", "retainedLeasePrefix(Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/RuntimePackage;)Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.$r8$classId;
        Object obj2 = this.receiver;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                String str = (String) obj;
                str.getClass();
                return ShellBridge.retainedLeasePrefix$default((ShellBridge) obj2, str, null, 2, null);
            default:
                ((MutableVector) obj2).add((ScrollCaptureCandidate) obj);
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ ShellBridge$deploy$promotedObserver$7(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(i, obj, cls, str, str2, i2);
    }
}
