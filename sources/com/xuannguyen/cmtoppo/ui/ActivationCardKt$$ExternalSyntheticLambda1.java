package com.xuannguyen.cmtoppo.ui;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.PersistableBundle;
import androidx.compose.runtime.MutableState;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ActivationCardKt$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ String f$0;
    public /* synthetic */ Context f$1;
    public /* synthetic */ MutableState f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                String str = this.f$0;
                Context context = this.f$1;
                MutableState mutableState = this.f$2;
                ClipData clipDataNewPlainText = ClipData.newPlainText("CMTOppo", str);
                ClipDescription description = clipDataNewPlainText.getDescription();
                PersistableBundle persistableBundle = new PersistableBundle();
                persistableBundle.putBoolean("android.content.extra.IS_SENSITIVE", true);
                description.setExtras(persistableBundle);
                ((ClipboardManager) context.getSystemService(ClipboardManager.class)).setPrimaryClip(clipDataNewPlainText);
                mutableState.setValue(Boolean.TRUE);
                break;
            default:
                Context context2 = this.f$1;
                String str2 = this.f$0;
                MutableState mutableState2 = this.f$2;
                KitKt.copyText(context2, str2);
                mutableState2.setValue(Boolean.TRUE);
                break;
        }
        return unit;
    }
}
