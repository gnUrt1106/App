package com.xuannguyen.cmtoppo.core;

import androidx.compose.ui.unit.DpKt;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DormantSecondaryReader$$ExternalSyntheticLambda0 implements DormantSecondaryReader$Observation {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ int f$0;

    @Override // com.xuannguyen.cmtoppo.core.DormantSecondaryReader$Observation
    public final Object read() throws IllegalAccessException, ClassNotFoundException, InvocationTargetException {
        byte b = this.$r8$classId;
        Class cls = Integer.TYPE;
        int i = this.f$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                Class<?> cls2 = Class.forName("com.oplus.multiuser.OplusMultiUserManager");
                Object objInvoke = cls2.getMethod("getInstance", null).invoke(null, null);
                return new JSONObject().put("user", cls2.getMethod("getMultiSystemUserId", null).invoke(objInvoke, null)).put("confirmed", cls2.getMethod("isMultiSystemUserId", cls).invoke(objInvoke, Integer.valueOf(i)));
            default:
                return Boolean.valueOf(Class.forName("com.android.internal.widget.ILockSettings").getMethod("getCredentialType", cls).invoke(DpKt.service("lock_settings", "com.android.internal.widget.ILockSettings"), Integer.valueOf(i)).equals(Class.forName("com.android.internal.widget.LockPatternUtils").getField("CREDENTIAL_TYPE_NONE").get(null)));
        }
    }
}
