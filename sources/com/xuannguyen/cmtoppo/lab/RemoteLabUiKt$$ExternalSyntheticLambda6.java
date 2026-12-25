package com.xuannguyen.cmtoppo.lab;

import androidx.compose.runtime.Updater;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.jvm.functions.Function0;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RemoteLabUiKt$$ExternalSyntheticLambda6 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ RemoteLabState f$0;

    public /* synthetic */ RemoteLabUiKt$$ExternalSyntheticLambda6(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str;
        byte b = this.$r8$classId;
        RemoteLabState remoteLabState = this.f$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                if (remoteLabState.getActive()) {
                    Regex regex = RemoteLabProtocol.DEEP_LINK_CODE_REGEX;
                    str = (String) RemoteLabProtocol.filterCodeChars(remoteLabState.code).first;
                } else {
                    str = "";
                }
                return Updater.mutableStateOf$default(str);
            default:
                return Updater.mutableStateOf$default(Boolean.valueOf(remoteLabState.autoResumeAfterReboot));
        }
    }
}
