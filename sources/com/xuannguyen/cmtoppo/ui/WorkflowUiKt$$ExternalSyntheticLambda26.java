package com.xuannguyen.cmtoppo.ui;

import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.conscrypt.FileClientSessionCache;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda26 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Function0 f$0;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda26(Function0 function0) {
        this.$r8$classId = (byte) 0;
        this.f$0 = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Function0 function0 = this.f$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                if (function0 != null) {
                    function0.invoke();
                }
                return unit;
            case 1:
                function0.invoke();
                break;
            case 2:
                function0.invoke();
                break;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                float fFloatValue = ((Number) function0.invoke()).floatValue();
                if (fFloatValue < 0.0f) {
                    fFloatValue = 0.0f;
                }
                if (fFloatValue > 1.0f) {
                    fFloatValue = 1.0f;
                }
                return Float.valueOf(fFloatValue);
            case 4:
                function0.invoke();
                return unit;
            case 5:
                function0.invoke();
                return unit;
            case 6:
                function0.invoke();
                return unit;
            case 7:
                function0.invoke();
                return unit;
            case 8:
                function0.invoke();
                return unit;
            case 9:
                function0.invoke();
                return unit;
            case 10:
                function0.invoke();
                return unit;
            case 11:
                function0.invoke();
                return unit;
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                function0.invoke();
                return unit;
            default:
                function0.invoke();
                return unit;
        }
        return Boolean.TRUE;
    }
}
