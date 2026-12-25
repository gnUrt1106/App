package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.text.selection.OffsetProvider;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KitKt$$ExternalSyntheticLambda19 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ long f$5;
    public /* synthetic */ Object f$6;

    public /* synthetic */ KitKt$$ExternalSyntheticLambda19(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                ((Integer) obj2).getClass();
                KitKt.m682SelectRowcd68TDI((String) this.f$0, this.f$1, this.f$3, this.f$5, (Function0) this.f$6, (Composer) obj, Updater.updateChangedFlags(385));
                break;
            default:
                ViewConfiguration viewConfiguration = (ViewConfiguration) this.f$0;
                long j = this.f$5;
                boolean z = this.f$1;
                Modifier modifier = this.f$3;
                OffsetProvider offsetProvider = (OffsetProvider) this.f$6;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                byte b2 = 1;
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    ProvidedValue providedValueDefaultProvidedValue$runtime = CompositionLocalsKt.LocalViewConfiguration.defaultProvidedValue$runtime(viewConfiguration);
                    KitKt$$ExternalSyntheticLambda9 kitKt$$ExternalSyntheticLambda9 = new KitKt$$ExternalSyntheticLambda9(b2);
                    kitKt$$ExternalSyntheticLambda9.f$2 = j;
                    kitKt$$ExternalSyntheticLambda9.f$0 = z;
                    kitKt$$ExternalSyntheticLambda9.f$1 = modifier;
                    kitKt$$ExternalSyntheticLambda9.f$3 = offsetProvider;
                    VarHandle.storeStoreFence();
                    Updater.CompositionLocalProvider(providedValueDefaultProvidedValue$runtime, Thread_jvmKt.rememberComposableLambda(1260045569, kitKt$$ExternalSyntheticLambda9, composerImpl), composerImpl, 56);
                }
                break;
        }
        return unit;
    }
}
