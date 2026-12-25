package com.xuannguyen.cmtoppo.download;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MirrorSnapshot {
    public int consecutiveFailures;
    public boolean inCooldown;
    public int index;
    public String lastError;
    public int totalFailures;
    public int totalSuccesses;
    public String url;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MirrorSnapshot)) {
            return false;
        }
        MirrorSnapshot mirrorSnapshot = (MirrorSnapshot) obj;
        return this.index == mirrorSnapshot.index && Intrinsics.areEqual(this.url, mirrorSnapshot.url) && this.consecutiveFailures == mirrorSnapshot.consecutiveFailures && this.totalFailures == mirrorSnapshot.totalFailures && this.totalSuccesses == mirrorSnapshot.totalSuccesses && this.inCooldown == mirrorSnapshot.inCooldown && Intrinsics.areEqual(this.lastError, mirrorSnapshot.lastError);
    }

    public final int hashCode() {
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.totalSuccesses, ObjectListKt$$ExternalSyntheticOutline0.m(this.totalFailures, ObjectListKt$$ExternalSyntheticOutline0.m(this.consecutiveFailures, ObjectListKt$$ExternalSyntheticOutline0.m(Integer.hashCode(this.index) * 31, 31, this.url), 31), 31), 31), 31, this.inCooldown);
        String str = this.lastError;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        int i = this.index;
        String str = this.url;
        int i2 = this.consecutiveFailures;
        int i3 = this.totalFailures;
        int i4 = this.totalSuccesses;
        boolean z = this.inCooldown;
        String str2 = this.lastError;
        StringBuilder sb = new StringBuilder("MirrorSnapshot(index=");
        sb.append(i);
        sb.append(", url=");
        sb.append(str);
        sb.append(", consecutiveFailures=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, i2, ", totalFailures=", i3, ", totalSuccesses=");
        sb.append(i4);
        sb.append(", inCooldown=");
        sb.append(z);
        sb.append(", lastError=");
        return ObjectListKt$$ExternalSyntheticOutline0.m(sb, str2, ")");
    }
}
