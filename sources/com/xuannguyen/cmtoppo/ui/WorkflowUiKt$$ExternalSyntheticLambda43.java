package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.MutableState;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.conscrypt.FileClientSessionCache;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda43 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ MutableState f$0;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda43(MutableState mutableState, byte b) {
        this.$r8$classId = b;
        this.f$0 = mutableState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        MutableState mutableState = this.f$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 1:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 2:
                mutableState.setValue(Boolean.FALSE);
                break;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 4:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 5:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 6:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 7:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 8:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 9:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 10:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 11:
                mutableState.setValue(Boolean.TRUE);
                break;
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                mutableState.setValue(Boolean.FALSE);
                break;
            default:
                mutableState.setValue(Boolean.FALSE);
                break;
        }
        return unit;
    }
}
