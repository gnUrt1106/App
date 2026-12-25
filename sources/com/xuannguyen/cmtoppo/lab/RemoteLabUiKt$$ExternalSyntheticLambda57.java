package com.xuannguyen.cmtoppo.lab;

import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.ui.KitKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RemoteLabUiKt$$ExternalSyntheticLambda57 implements Function3 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ Function1 f$3;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i;
        int i2;
        boolean z = this.f$0;
        boolean z2 = this.f$1;
        boolean z3 = this.f$2;
        Function1 function1 = this.f$3;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((ColumnScopeInstance) obj).getClass();
        ComposerImpl composerImpl = (ComposerImpl) composer;
        if (composerImpl.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (!z) {
                i = -417325001;
                i2 = R.string.remote_lab_auto_resume_off;
            } else if (z2 && !z3) {
                i = -417322083;
                i2 = R.string.remote_lab_auto_resume_handsfree;
            } else if (z2) {
                i = -417319526;
                i2 = R.string.remote_lab_auto_resume_unlock;
            } else {
                i = -417317123;
                i2 = R.string.remote_lab_auto_resume_bootstrap;
            }
            KitKt.m684SwitchRowcd68TDI(DpKt.stringResource(R.string.remote_lab_auto_resume_title, composerImpl), z, true, null, ErrorCode$EnumUnboxingLocalUtility.m(composerImpl, i, i2, composerImpl, false), 0L, function1, composerImpl, 384, 40);
        } else {
            composerImpl.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
