package com.xuannguyen.cmtoppo;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.provider.Settings;
import androidx.compose.runtime.MutableState;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MainActivityKt$$ExternalSyntheticLambda30 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Context f$0;
    public /* synthetic */ MutableState f$1;

    public /* synthetic */ MainActivityKt$$ExternalSyntheticLambda30(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ClipData primaryClip;
        ClipData.Item itemAt;
        CharSequence charSequenceCoerceToText;
        String string;
        String string2;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                this.f$1.setValue(Boolean.valueOf(Settings.Global.getInt(this.f$0.getContentResolver(), "development_settings_enabled", 0) == 1));
                break;
            default:
                Context context = this.f$0;
                MutableState mutableState = this.f$1;
                ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService(ClipboardManager.class);
                String strTake = null;
                if (clipboardManager != null && (primaryClip = clipboardManager.getPrimaryClip()) != null) {
                    if (primaryClip.getItemCount() <= 0) {
                        primaryClip = null;
                    }
                    if (primaryClip != null && (itemAt = primaryClip.getItemAt(0)) != null && (charSequenceCoerceToText = itemAt.coerceToText(context)) != null && (string = charSequenceCoerceToText.toString()) != null && (string2 = StringsKt.trim(string).toString()) != null) {
                        StringBuilder sb = new StringBuilder();
                        for (int i = 0; i < string2.length(); i++) {
                            char cCharAt = string2.charAt(i);
                            if (!Character.isISOControl(cCharAt)) {
                                sb.append(cCharAt);
                            }
                        }
                        strTake = StringsKt.take(128, sb.toString());
                    }
                }
                if (strTake == null) {
                    strTake = "";
                }
                if (strTake.length() > 0) {
                    mutableState.setValue(strTake);
                }
                break;
        }
        return unit;
    }
}
