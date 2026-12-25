package com.xuannguyen.cmtoppo;

import com.xuannguyen.cmtoppo.core.ShellDaemon;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MainActivityKt$$ExternalSyntheticLambda12 implements Function3 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ MainViewModel f$0;

    public /* synthetic */ MainActivityKt$$ExternalSyntheticLambda12(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) throws JSONException, IOException {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                MainViewModel mainViewModel = this.f$0;
                String str = (String) obj;
                String str2 = (String) obj2;
                Function0 function0 = (Function0) obj3;
                str.getClass();
                str2.getClass();
                function0.getClass();
                MainViewModel.activate$default(mainViewModel, "claim", str, str2, null, null, function0, 56);
                break;
            default:
                MainViewModel mainViewModel2 = this.f$0;
                long jLongValue = ((Long) obj2).longValue();
                long jLongValue2 = ((Long) obj3).longValue();
                MainViewModel$importRom$2$2$$ExternalSyntheticLambda11 mainViewModel$importRom$2$2$$ExternalSyntheticLambda11 = new MainViewModel$importRom$2$2$$ExternalSyntheticLambda11();
                mainViewModel$importRom$2$2$$ExternalSyntheticLambda11.f$0 = mainViewModel2;
                mainViewModel$importRom$2$2$$ExternalSyntheticLambda11.f$1 = (String) obj;
                mainViewModel$importRom$2$2$$ExternalSyntheticLambda11.f$2 = jLongValue;
                mainViewModel$importRom$2$2$$ExternalSyntheticLambda11.f$3 = jLongValue2;
                VarHandle.storeStoreFence();
                mainViewModel2.postMain(mainViewModel$importRom$2$2$$ExternalSyntheticLambda11);
                break;
        }
        return unit;
    }
}
