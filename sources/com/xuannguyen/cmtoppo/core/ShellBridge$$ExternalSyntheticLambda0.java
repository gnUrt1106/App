package com.xuannguyen.cmtoppo.core;

import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShellBridge$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ JSONObject f$0;

    public /* synthetic */ ShellBridge$$ExternalSyntheticLambda0(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.$r8$classId;
        JSONObject jSONObject = this.f$0;
        String str = (String) obj;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                return Boolean.valueOf(ShellBridge.$r8$lambda$2soCJTSlZl7mGwey4cImOepIiSk(str, jSONObject));
            default:
                return Boolean.valueOf(jSONObject.getInt(str) == 2);
        }
    }
}
