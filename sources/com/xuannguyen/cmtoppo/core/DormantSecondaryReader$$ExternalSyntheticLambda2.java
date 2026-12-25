package com.xuannguyen.cmtoppo.core;

import androidx.compose.ui.unit.DpKt;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DormantSecondaryReader$$ExternalSyntheticLambda2 implements DormantSecondaryReader$Observation {
    public /* synthetic */ Class f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ JSONObject f$3;
    public /* synthetic */ JSONObject f$4;

    @Override // com.xuannguyen.cmtoppo.core.DormantSecondaryReader$Observation
    public final Object read() {
        Class cls = this.f$0;
        Object obj = this.f$1;
        int i = this.f$2;
        JSONObject jSONObject = this.f$3;
        JSONObject jSONObject2 = this.f$4;
        Class cls2 = Integer.TYPE;
        return Boolean.valueOf(jSONObject.toString().equals(DpKt.userIdentity(cls.getMethod("getUserInfo", cls2).invoke(obj, Integer.valueOf(i))).toString()) && Objects.equals(jSONObject2.get("running"), cls.getMethod("isUserRunning", cls2).invoke(obj, Integer.valueOf(i))) && Objects.equals(jSONObject2.get("unlocked"), cls.getMethod("isUserUnlocked", cls2).invoke(obj, Integer.valueOf(i))));
    }
}
