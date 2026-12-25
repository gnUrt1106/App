package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextStyle;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda320 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ String f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ Object f$3;
    public /* synthetic */ short f$4;
    public /* synthetic */ byte f$5;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda320(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                String str = this.f$0;
                TextStyle textStyle = (TextStyle) this.f$1;
                long j = this.f$2;
                Modifier modifier = (Modifier) this.f$3;
                short s = this.f$4;
                byte b2 = this.f$5;
                ((Integer) obj2).getClass();
                WorkflowUiKt.m689FadingTextcf5BqRc(str, textStyle, j, modifier, (Composer) obj, Updater.updateChangedFlags(s | 1), b2);
                break;
            default:
                String str2 = this.f$0;
                String str3 = (String) this.f$1;
                long j2 = this.f$2;
                Function0 function0 = (Function0) this.f$3;
                short s2 = this.f$4;
                byte b3 = this.f$5;
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.m688UeTextLinkcf5BqRc(str2, str3, j2, function0, (Composer) obj, Updater.updateChangedFlags(s2 | 1), b3);
                break;
        }
        return unit;
    }
}
