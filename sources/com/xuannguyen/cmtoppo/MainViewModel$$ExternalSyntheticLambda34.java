package com.xuannguyen.cmtoppo;

import com.xuannguyen.cmtoppo.core.IShellBridge;
import com.xuannguyen.cmtoppo.core.JobStore;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MainViewModel$$ExternalSyntheticLambda34 implements Function1 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ File f$0;
    public /* synthetic */ MainViewModel f$1;

    public /* synthetic */ MainViewModel$$ExternalSyntheticLambda34(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws JSONException {
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                File file = this.f$0;
                MainViewModel mainViewModel = this.f$1;
                IShellBridge iShellBridge = (IShellBridge) obj;
                iShellBridge.getClass();
                return iShellBridge.retireKeepRootBeforeReboot(file.getAbsolutePath(), mainViewModel.getProfile().hash);
            default:
                JobStore.log$default(this.f$1.getStore(), this.f$0, (String) obj, null, 8);
                return Unit.INSTANCE;
        }
    }
}
