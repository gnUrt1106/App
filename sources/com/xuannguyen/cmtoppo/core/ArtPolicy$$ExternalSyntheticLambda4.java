package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.tracing.Trace;
import kotlin.SynchronizedLazyImpl;
import kotlin.jvm.functions.Function1;
import org.conscrypt.ct.CTConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ArtPolicy$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ ArtPolicy$$ExternalSyntheticLambda4(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                String str = (String) obj;
                String strQuote = JSONObject.quote(str);
                SynchronizedLazyImpl synchronizedLazyImpl = ArtPolicy.glo16UprobestatsAnchors$delegate;
                return strQuote + ":" + ArtPolicy.canonical(((JSONObject) obj2).get(str));
            case 1:
                ((Integer) obj).getClass();
                return obj2;
            case 2:
                int iIntValue = ((Integer) obj).intValue();
                SynchronizedLazyImpl synchronizedLazyImpl2 = ArtPolicy.glo16UprobestatsAnchors$delegate;
                return ArtPolicy.canonical(((JSONArray) obj2).get(iIntValue));
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                String str2 = (String) obj;
                str2.getClass();
                return ObjectListKt$$ExternalSyntheticOutline0.m(Trace.string(str2), ":", Trace.value(((JSONObject) obj2).get(str2)));
            default:
                return Trace.value(((JSONArray) obj2).get(((Integer) obj).intValue()));
        }
    }
}
