package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Updater;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.VivoGnssQuickFixResult;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda21 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ VivoGnssQuickFixResult f$0;

    public /* synthetic */ UeWorkflowUiKt$$ExternalSyntheticLambda21(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        boolean z = false;
        VivoGnssQuickFixResult vivoGnssQuickFixResult = this.f$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                if (vivoGnssQuickFixResult != null && !vivoGnssQuickFixResult.getAllPassed()) {
                    z = true;
                }
                return Updater.mutableStateOf$default(Boolean.valueOf(z));
            default:
                if (vivoGnssQuickFixResult != null && !vivoGnssQuickFixResult.getAllPassed()) {
                    z = true;
                }
                return Updater.mutableStateOf$default(Boolean.valueOf(z));
        }
    }
}
