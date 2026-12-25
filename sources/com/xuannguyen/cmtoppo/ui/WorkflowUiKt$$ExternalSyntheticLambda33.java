package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.MutableState;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.conscrypt.FileClientSessionCache;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda33 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ MutableState f$0;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda33(MutableState mutableState, byte b) {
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
                mutableState.setValue(null);
                break;
            case 1:
                mutableState.setValue(Boolean.valueOf(!((Boolean) mutableState.getValue()).booleanValue()));
                break;
            case 2:
                mutableState.setValue(Boolean.valueOf(!((Boolean) mutableState.getValue()).booleanValue()));
                break;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                mutableState.setValue(Boolean.valueOf(!((Boolean) mutableState.getValue()).booleanValue()));
                break;
            case 4:
                mutableState.setValue(Boolean.valueOf(!((Boolean) mutableState.getValue()).booleanValue()));
                break;
            case 5:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 6:
                mutableState.setValue(Boolean.valueOf(!((Boolean) mutableState.getValue()).booleanValue()));
                break;
            case 7:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 8:
                mutableState.setValue(Boolean.valueOf(!((Boolean) mutableState.getValue()).booleanValue()));
                break;
            case 9:
                mutableState.setValue(Boolean.valueOf(!((Boolean) mutableState.getValue()).booleanValue()));
                break;
            case 10:
                mutableState.setValue(Boolean.valueOf(!((Boolean) mutableState.getValue()).booleanValue()));
                break;
            case 11:
                mutableState.setValue(Boolean.TRUE);
                break;
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                mutableState.setValue(null);
                break;
            case 13:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 14:
                mutableState.setValue(Boolean.valueOf(!((Boolean) mutableState.getValue()).booleanValue()));
                break;
            case 15:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 16:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 17:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 18:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 19:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 20:
                mutableState.setValue(Boolean.valueOf(!((Boolean) mutableState.getValue()).booleanValue()));
                break;
            case 21:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 22:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 23:
                mutableState.setValue("telegram");
                break;
            case 24:
                mutableState.setValue("app");
                break;
            case 25:
                mutableState.setValue("zalo");
                break;
            case 26:
                mutableState.setValue("recover");
                break;
            case 27:
                mutableState.setValue("update");
                break;
            case 28:
                mutableState.setValue(Boolean.valueOf(!((Boolean) mutableState.getValue()).booleanValue()));
                break;
            default:
                mutableState.setValue(null);
                break;
        }
        return unit;
    }
}
