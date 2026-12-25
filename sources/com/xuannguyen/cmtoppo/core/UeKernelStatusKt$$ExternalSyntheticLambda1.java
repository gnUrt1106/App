package com.xuannguyen.cmtoppo.core;

import androidx.compose.runtime.ComposerKt$$ExternalSyntheticLambda1;
import androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda3;
import java.util.Comparator;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeKernelStatusKt$$ExternalSyntheticLambda1 implements Comparator {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ UeKernelStatusKt$$ExternalSyntheticLambda1(byte b) {
        this.$r8$classId = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Object obj3 = this.f$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                return ((Number) ((SaversKt$$ExternalSyntheticLambda3) obj3).invoke(obj, obj2)).intValue();
            case 1:
                return ((Number) ((ComposerKt$$ExternalSyntheticLambda1) obj3).invoke(obj, obj2)).intValue();
            case 2:
                return ((Number) ((Function2) obj3).invoke(obj, obj2)).intValue();
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                return ((Number) ((SaversKt$$ExternalSyntheticLambda3) obj3).invoke(obj, obj2)).intValue();
            default:
                Function1[] function1Arr = (Function1[]) obj3;
                int length = function1Arr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        return 0;
                    }
                    Function1 function1 = function1Arr[i];
                    int iCompareValues = ResultKt.compareValues((Comparable) function1.invoke(obj), (Comparable) function1.invoke(obj2));
                    if (iCompareValues != 0) {
                        return iCompareValues;
                    }
                    i++;
                }
                break;
        }
    }
}
