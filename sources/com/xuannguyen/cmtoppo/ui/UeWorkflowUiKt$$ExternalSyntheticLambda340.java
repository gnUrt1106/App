package com.xuannguyen.cmtoppo.ui;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.widget.Toast;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda340 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Context f$0;
    public /* synthetic */ String f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                Context context = this.f$0;
                ((ClipboardManager) context.getSystemService(ClipboardManager.class)).setPrimaryClip(ClipData.newPlainText("CMT session", this.f$1));
                Toast.makeText(context, R.string.action_copied, 0).show();
                break;
            default:
                Context context2 = this.f$0;
                ((ClipboardManager) context2.getSystemService(ClipboardManager.class)).setPrimaryClip(ClipData.newPlainText("CMT RF Diagnosis", this.f$1));
                Toast.makeText(context2, R.string.action_copied, 0).show();
                break;
        }
        return unit;
    }
}
