package com.xuannguyen.cmtoppo.core;

import androidx.compose.ui.unit.DpKt;
import java.lang.reflect.InvocationTargetException;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DormantSecondaryReader$$ExternalSyntheticLambda3 implements DormantSecondaryReader$Observation {
    public /* synthetic */ int f$0;
    public /* synthetic */ JSONObject f$1;

    @Override // com.xuannguyen.cmtoppo.core.DormantSecondaryReader$Observation
    public final Object read() throws IllegalAccessException, ClassNotFoundException, InvocationTargetException {
        String str;
        int i = this.f$0;
        JSONObject jSONObject = this.f$1;
        Object objInvoke = Class.forName("com.android.internal.widget.ILockSettings").getMethod("getCredentialType", Integer.TYPE).invoke(DpKt.service("lock_settings", "com.android.internal.widget.ILockSettings"), Integer.valueOf(i));
        Class<?> cls = Class.forName("com.android.internal.widget.LockPatternUtils");
        Object obj = cls.getField("CREDENTIAL_TYPE_NONE").get(null);
        if (!(objInvoke instanceof Number) || !(obj instanceof Number)) {
            return ErrorCode$EnumUnboxingLocalUtility.m724m("state", "UNOBSERVED");
        }
        String[] strArr = {"NONE", "PATTERN", "PIN", "PASSWORD", "PASSWORD_OR_PIN"};
        int i2 = 0;
        while (true) {
            if (i2 >= 5) {
                str = "UNRECOGNIZED";
                break;
            }
            str = strArr[i2];
            try {
                if (objInvoke.equals(cls.getField("CREDENTIAL_TYPE_" + str).get(null))) {
                    break;
                }
                i2++;
            } catch (ReflectiveOperationException unused) {
            }
        }
        Object objOpt = jSONObject.opt("credentialAbsent");
        return ErrorCode$EnumUnboxingLocalUtility.m724m("state", "OBSERVED").put("code", ((Number) objInvoke).intValue()).put("noneCode", ((Number) obj).intValue()).put("kind", str).put("valueType", objInvoke.getClass().getSimpleName()).put("noneType", obj.getClass().getSimpleName()).put("absenceMatches", objOpt instanceof Boolean ? Boolean.valueOf(objOpt.equals(Boolean.valueOf(objInvoke.equals(obj)))) : "UNOBSERVED");
    }
}
