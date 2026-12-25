package com.xuannguyen.cmtoppo;

import com.xuannguyen.cmtoppo.core.IShellBridge;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MainViewModel$probeRoot$3$3$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ IShellBridge f$0;
    public /* synthetic */ File f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                String strInspectCompatibility = this.f$0.inspectCompatibility(this.f$1.getAbsolutePath());
                strInspectCompatibility.getClass();
                return strInspectCompatibility;
            default:
                this.f$0.rootOnce(this.f$1.getAbsolutePath());
                return Unit.INSTANCE;
        }
    }
}
